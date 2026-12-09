# Changelog

## v1.2.0 (2026-12-09)

**撤销/重做换了实现；长任务真的知道后台保护开没开；空间与超时按真实临时文件算**

versionCode 7, minSdk 24 / targetSdk 34。本次只发 arm64-v8a。

### Added

- **编辑器的撤销与重做**（`EditHistory`）：每次修改前把删除区间压一份完整快照，撤销/重做恢复整份状态，与区间怎么合并无关；历史上限 100 步，新改动会截断重做链。1.1.0 的撤销是 `deleted.removeAt(last)` —— 两段删除被 `Timeline.merge` 合并成一段后，撤销一次就把两步全抹掉（先删 10s–20s 再删 30s–40s 立即暴露）。
- `Timeline.add()`：在已有删除集合上追加区间，自动裁到 `[0, durationMs]` 并合并，返回新列表不改入参（撤销栈里存的是旧状态，必须是独立的）。
- `Timeline.keepOnly()`：「只留这段」把选区左右两侧一次算完，因此只占一步历史；以前连调两次 `addDeleted`，既记两步，也会先清空再逐段加。
- `Storage.pcmBytes()` / `Storage.aacBytes()`：按真实参数估临时体积 —— PCM 是 8 kHz / 16 bit / 单声道（16,000 字节/秒 ≈ 57.6 MB/小时），抽出的 m4a 按 AAC 192 kbps 算。
- `tools/build-ffmpeg-android.sh` 纳入仓库。
- 单测：`EditHistoryTest` 8 例（重叠/相邻删除的撤销、只留选区算一步、连续撤销、重做顺序、新编辑截断重做、历史上限、快照不与活列表共享引用）；Python 侧新增 `test_progress.py`、`test_media_integration.py`。

### Fixed

- **前台服务没起来，界面照样写「后台保护已开启」**：`WorkService.start()` 不再吞异常，`startForeground` 的成功/失败通过回调把真实结果交回调用方，文案按结果分「已开启」和「没能开启，请保持前台」；`startForeground` 失败时 `stopSelf`，不留一个假的前台服务。连续两次 start（导入刚完又点导出）用队列让两边各拿各的结果，`onDestroy` 清理未决回调。
- **API 34 上 `startForeground` 不带类型会直接抛异常**：API 29+ 显式传 `FOREGROUND_SERVICE_TYPE_DATA_SYNC`。
- **长素材被看门狗误杀**：超时从固定 1,800,000 ms（30 分钟）改为「4×时长 + 2 分钟」并封顶 6 小时，时长未知时兜底 30 分钟 —— 原上限意味着素材超过约 7 分钟就必撞顶，精确剪在慢设备上会被判成「文件可能损坏」。
- **导入时空间检查放行、写到一半 ENOSPC**：改为按「源文件 + 抽出的 m4a + PCM 波形」预留；以前只按「源文件 + 50 MB」，一小时音频源才十几 MB 而 PCM 波形有 57 MB。时长读不出来时按 2×源文件或 +32 MB 估上限。
- **换素材时旧播放器没释放**，旧音频文件一直占着导致缓存删不掉：导入前先 `releasePlayer()`；导入失败或页面已关闭时清工作目录（只碰 App 自己的 cacheDir，用户文件走 SAF Uri，不在这里）。
- **导出失败/中断留下半截文件**：`finally` 里删掉临时输出（成功时 `Output.publish` 已把内容复制到 Download）。
- **37 小时以上的 PCM 会让采样数溢出 Int**：截到 `Int.MAX_VALUE`，只少算末尾一点包络，不会崩。
- **读输出流异常时 `waitFor` 可能挂死**：异常分支 `destroy()` 进程，并显式关闭两条管道，批量导出时不再靠 GC 回收 fd。
- Python：`normalize_format()`、`verify_output()`、`watchdog_seconds()`、`resolve_range()`、`arg_path()` 等抽出与重构，`clip.py`、`extract.py`、`ffmpeg_tool.py`、`media_info.py`、`utils.py` 相应调整。

### Changed

- `pyproject.toml`：version 1.2.0、`setuptools>=68`、补 `authors`，readme 指向 `README.zh-CN.md`。
- `tools/smoke.sh`、`tools/make-fixtures.sh`、`.github/workflows/ci.yml`、`android/JNILIBS*.md`、`TimelineTest` 同步更新。
- 1.2.0 只出 arm64-v8a 包（8.5 MB）；1.1.0 的全量版（4 ABI）不再提供，需要 32 位时仍可下 1.1.0。

---

## v1.1.0 (2026-10-22)

**可靠性版本：快速剪不再挑容器、长任务不再被系统回收、补上自动化回归**

versionCode 6, minSdk 24 / targetSdk 34。

### Fixed

- **快速剪在三种常见素材上 100% 失败**：copy 模式用 `-map 0` 把字幕/数据轨也搬进写死的 `.mp4`，`mkv+字幕`、`mkv+opus 音轨`、`wav` 全部报 `Could not find tag for codec ...`。现在 copy 模式**沿用源容器**，并只映射首条视频/音频（`-map 0:v:0? -map 0:a:0?`）。
- **任务跑完时页面已关闭会崩溃**：`AlertDialog` 在已 destroy 的 Activity 上抛 `BadTokenException`。现在所有收尾都先看 `isFinishing/isDestroyed`。
- **逗号小数点地区剪片段必失败**：`"%.3f".format()` 用默认 Locale，德语/法语等地区把 `-ss 30.000` 写成 `30,000`。所有 ffmpeg 时间参数改用 `Locale.US`。
- **波形分析进度假死、长素材必超时**：解码时总时长传了 0，进度永不回调，看门狗固定 5 分钟。现在把已知时长传进去，进度和超时都按素材长度走。
- **保存后的提示路径可能不存在**：MediaStore 遇重名会自动改名（`xxx (1).m4a`），现在回读 `DISPLAY_NAME`。
- **时间输入越界被静默接受**：`1:70` 会被算成 130 秒，用户以为输错了地方却没提示。分段现在严格校验（除第一段外都必须 < 60），越界直接判非法。
- **任务失败后按钮仍要空等冷却**：冷却计时不看结果，失败一次也得等。现在只有成功才进冷却。
- **Python**：`run()` 的异常只带 stderr 末 12 行，`ffprobe` 兜底解析因此拿不到 `Duration`（多音轨文件必现）；`run_with_progress()` 只读 stdout，另一条 PIPE 写满会死锁，且没有超时。

### Added

- **前台服务**（`WorkService`，`dataSync` 类型）：长任务期间切后台/锁屏不再被当缓存进程回收 —— 以前四分钟的精确剪可能只剩半截文件。
- **可单测的核心逻辑**：`FfmpegArgs`（参数拼装）、`Fmt`（时间/尺寸）、`Names`（文件名）、`Timeline`（区间运算）全部与 Android API 解耦，配 31 条 JVM 单测。测试期依赖只有 JUnit，**不进 APK**。
- `tools/make-fixtures.sh` + `tools/smoke.sh`：用 lavfi 合成"最容易翻车"的素材（带字幕 mkv / opus mkv / wav / 多音轨），把 App 里的参数原样跑一遍，**不需要真机**就能回归容器与编码组合。
- `.github/workflows/ci.yml`：Android 编译 + 单测、Python 单测 + ffmpeg 参数回归。
- 剪辑器导入前预检可用空间（和主页共用 `Storage.requireFree`）。

### Changed

- 剪辑器临时文件从 `filesDir` 挪到 `cacheDir`：前者系统永不回收，导入一个 4 GB 视频就能把内部存储塞满，且只能卸载 App 才清掉。
- `MainActivity` 加 `launchMode="singleTop"`：二次分享复用同一实例（`onNewIntent()` 以前基本不会触发）。
- 权限收窄：删掉没用到的 `READ_EXTERNAL_STORAGE`，删掉在 targetSdk 34 下已失效的 `requestLegacyExternalStorage`。
- `lint.abortOnError` 改为 `true` —— `String.format` 不带 Locale 这类问题正是它抓的。
- 去掉两处冗余的 `-strict -2`（这个构建的 native AAC 编码器不需要，实测无 `-strict -2` 也能编码）。
- Python 输出目录默认从 `<安装目录>/output` 改为 `~/mediakit-output`（`pip install` 后安装目录是只读的），新增 `pyproject.toml` 与 `mediakit` 命令。
- 批量扫描不再把路径里任何叫 `output` 的目录一律跳过（以前 `/home/me/output/movies` 会被误杀）。

---

## v1.0.3 (2026-10-20)

**Release signing, dark mode, long-job warning, and the audio editor**

| File | ABI | Size |
|---|---|---|
| `shengying-gongfang-1.0.3-arm64.apk` | arm64-v8a | 8.7 MB |
| `shengying-gongfang-1.0.3-full.apk` | arm64-v8a / armeabi-v7a / x86 / x86_64 | 33.7 MB |

versionCode 5, minSdk 24 / targetSdk 34.

### Added

- **Audio editor** — waveform timeline, two-handle selection, multi-range deletion, keep-only-selection, audition, stitch-on-export. Import audio directly, or import a video and the audio track is extracted first.
- **Dark mode** — colours moved to `values/colors.xml` + `values-night/colors.xml`, follows the system; the duplicated system ActionBar is gone.
- **Adaptive icon** — layered foreground/background plus a themed monochrome icon for Android 13, with five PNG fallbacks.
- **Long-job warning** — for media ≥ 60 s or ≥ 150 MB the app warns you to keep it in the foreground and holds `FLAG_KEEP_SCREEN_ON` until the job ends. Wired into five entry points: extract audio, quick cut, precise cut, editor import, editor export.
- **Predictive back** — `enableOnBackInvokedCallback="true"`, gesture-back animation on Android 13+.
- **Configurable ABIs** — `-Pabi=...`, defaults to arm64-v8a.

### Changed

- **Switched to a release key** — RSA 4096, valid until 2056, V2 + V3 signature schemes. **Incompatible** with the debug signature used by 1.0.0–1.0.2, so older installs must be uninstalled first.
- Results are saved through MediaStore straight to `Download/` — no "all files access" permission is requested.

---

## v1.0.1

**"Open folder" fix and vendor file-manager support**

- Fixed `Output.openFolder()`: `setData()` and `setType()` cleared each other, leaving an Intent with no targets, so the button silently did nothing. Now uses `setDataAndType(uri, type)`.
- "Open folder" tries the vendor file manager first (Xiaomi / OPPO / OnePlus / vivo / Huawei / Honor / Samsung / Meizu / Lenovo), then DocumentsUI, then copies the path to the clipboard with a toast.
- Added `<queries>` to the manifest — without it, Android 11+ package visibility makes every vendor probe return null.

---

## v1.0.0

First usable release:

- Extract audio: m4a lossless (`-c:a copy`) / mp3 192k / flac / wav / aac / opus / ogg
- Cut clips: quick cut (`-c copy`, keyframe-aligned) / precise cut (libx264 re-encode)
- Share-sheet entry: send video/audio in from other apps
- Results in `Download/`, duplicate names get a counter
- Bundled ffmpeg static binary, no `INTERNET` permission

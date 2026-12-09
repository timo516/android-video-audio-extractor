# Changelog

## v1.2.0 (2026-11-21)

**输入校验、撤销历史、存储估算、后台服务真实状态、FFmpeg 许可**

versionCode 7, minSdk 24 / targetSdk 34。逐条修复说明见 `docs/1.2.0-修复说明.md`。

### Fixed

- **Python 时间参数全部放行非法值**：`parse_time()` 接受负数、NaN、Infinity、`1:70`、`1:` 和空串，
  非法值一路拼进 ffmpeg 命令。现在数值统一过 `math.isfinite()`，负数 / NaN / Infinity / 格式错误
  直接 `ValueError`；新增 `resolve_range()` 统一校验「起点 < 终点」「起点、终点不超时长」，
  校验发生在 `build_args()` 之前，非法输入不会生成命令。`probe()` 把 `"N/A"` / NaN 时长归零
  （NaN 参与比较恒为 False，会让所有区间检查静默失效）。
- **剪辑器撤销删错区间**：旧实现是 `deleted.removeAt(last)`，多段删除被合并成一段后，撤销一次会把
  整段合并结果抹掉。新增 `EditHistory` 快照栈 + `Timeline.add/keepOnly`，撤销/重做都恢复整份状态；
  「只留这段」一次操作只占一步历史；新增**重做**按钮；支持连续撤销。
- **PCM 临时文件把内部存储写满**：导入前只按源文件大小 + 50MB 预估，而 8kHz/16bit/单声道波形 PCM
  约 57.6MB/小时。现在先 probe 拿时长，按「源文件 + 抽出的 m4a + PCM」估算后再复制；导入失败、
  页面销毁、导出失败都会清理临时文件；导入前释放旧播放器；用户原始文件（SAF Uri）不受影响。
- **Python 导出格式对不上扩展名**：`_ENCODERS.get(fmt, ["-c:a", "copy"])` 会对未知格式做流复制。
  现在有明确白名单（m4a/mp3/aac/flac/wav/opus/ogg），不支持直接报错；编码器按格式查表；
  导出后用 ffprobe 核对真实编码与容器，不符就删产物并报错。
- **后台保护明明没开启却提示成功**：`WorkService.start()` 空 catch 吞异常，界面照写「已开后台保护」。
  现在 `start()` 通过回调返回真实成功/失败（含 `startForeground` 异常），失败时 `stopSelf`；
  API 29+ 显式带 `FOREGROUND_SERVICE_TYPE_DATA_SYNC`；界面按真实结果写「已开启」或
  「⚠️ 没能开启，请保持前台」。
- **smoke.sh 的版本相关误报**：`wav 用 -map 0 塞进 .mp4` 在 ffmpeg 6.1 上实际会成功，旧脚本判失败。
  现在脚本先打印版本与编码器能力，反例按实际能力判定：该版本允许 → 记「跳过（环境差异）」并打印原因，
  不允许 → 记通过。缺编码器/缺素材同样记跳过。**没有删除任何测试**。
- **（1.1.0 遗留）看门狗 30 分钟硬顶会误杀正常任务**：`时长×4+2分钟` 被 cap 在 30 分钟，素材超过
  约 7 分钟就一定撞顶；精确剪在慢设备上跑 10 分钟以上的片子会被强制杀掉并报「文件可能损坏」。
  已知时长改为 `4×时长+2分钟`、上限 6 小时；probe 失败（时长未知）的兜底从 5 分钟放宽到 30 分钟。

### Changed

- **FFmpeg 换成 GPL 6.1.2 构建（旧二进制不可再分发）**：1.1.0 内置的是 ffmpeg 3.3.2（2018），
  配置含 `--enable-gpl --enable-nonfree --enable-libfdk-aac`，属于**不可再分发**的构建。
  本版新增 `tools/build-ffmpeg-android.sh` 并**实际重编替换**了 `jniLibs/arm64-v8a/libffmpeg.so`：
  FFmpeg 6.1.2、GPL、无 `--enable-nonfree`、无 fdk-aac（AAC 用内置编码器）、保留 x264 / mp3lame /
  opus / vorbis，AArch64 PIE，16.2 MB。新二进制已在本机真机上跑通 App 的全部命令行
  （提取/快速剪/精确剪/波形 PCM/单段导出/多段 concat 共 9 类 + 7 种目标格式），产物编码经 `ffprobe` 复核。
  审计与再分发义务见 `docs/FFMPEG-构建与许可.md`。App 代码本来就不依赖 fdk-aac（见 `FfmpegArgs`）。
- **临时文件与进程释放**：Python `run_with_progress()` 显式关闭 stdout/stderr 并在取消时先杀进程；
  Android `Ffmpeg.run()` 读流异常时 `destroy()`，结束时关闭两条管道。
- **参数注入防护**：Python 侧所有 ffmpeg 路径参数过 `arg_path()`，`-x.mp4` 这种相对路径不会被当成选项。
- **大文件/PCM 边界**：波形样本数增加 Int 溢出防御（37 小时以上的 8kHz PCM）。
- **测试**：Python 单测新增真实 ffmpeg 集成用例（时间校验、格式白名单、导出编码核对）；
  Android 新增 `EditHistoryTest` 与 `Timeline.add/keepOnly` 用例。

### Added

- **补上 v1.1.0 就宣称但实际缺失的两个文件**：`pyproject.toml`（`mediakit` 命令入口）
  与 `.github/workflows/ci.yml`（Android 编译+单测+lint、Python 单测+ffmpeg 参数回归）。
  本版起 CI 真实存在，CHANGELOG 的宣称与仓库内容对齐。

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


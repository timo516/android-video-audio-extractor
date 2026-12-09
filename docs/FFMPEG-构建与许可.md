# FFmpeg 构建与许可审计（1.2.0）

本文记录内置 `libffmpeg.so` 的许可状况、风险、以及 1.2.0 的处置。
所有结论都基于实际检查（`strings` 提取二进制里的 configure 参数、对比 App 代码用法），不是凭印象。

---

## 1. 现状（1.1.0 及以前）

| 项目 | 值 |
|---|---|
| 版本 | FFmpeg **3.3.2**（2018-07-31） |
| 来源 | `Khang-NT/ffmpeg-binary-android` release 2018-07-31，NDK r15c，PIE，API 21+ |
| 文件 | `android/app/src/main/jniLibs/arm64-v8a/libffmpeg.so`（17 MB，静态链接的 ffmpeg 可执行文件改名） |
| 许可状态 | **不可再分发** |

从二进制里提取出的真实编译参数：

```
--enable-gpl
--enable-nonfree
--enable-libfdk-aac
--enable-libx264
--enable-libmp3lame
--enable-libopus
--enable-libvorbis
--enable-libshine
--enable-libfreetype
--enable-libfontconfig
--enable-openssl
--enable-zlib
--enable-static --enable-small --enable-cross-compile --enable-pic
```

### 风险点

1. **`--enable-nonfree` + `libfdk-aac`**：FDK AAC 的许可与 GPL 不兼容，FFmpeg 官方对
   `--enable-nonfree` 的说明是「结果不可再分发」。这一条不是“风格问题”，它直接决定
   **带这个 so 的 APK 能不能分发**。
2. **GPL 义务**：`--enable-gpl` + `libx264`（GPLv2）意味着分发时必须提供对应源码、
   保留许可文本、并说明修改情况。
3. **3.3.2 已 EOL**：2018 年的分支不再有安全修复；新版 FFmpeg 在容器/编码器上的修复
   （如 mkv/opus/mp4 组合）也不会回流。
4. **体积与功能错配**：为「full」包链接了 freetype/fontconfig/openssl/shine，
   App 一样都没用到（不联网、不烧字幕、不用 shine 的 mp3 编码器）。

### App 到底用了哪些编码器（代码核对）

`FfmpegArgs.kt` 里的全部编码调用：

| 用途 | 参数 | 依赖 |
|---|---|---|
| 抽音频无损 | `-c:a copy` | 无编码器 |
| 抽音频转码 | `-c:a aac` / `libmp3lame` / `flac` / `pcm_s16le` | 内置 AAC / libmp3lame / 内置 flac、pcm |
| 精确剪 | `libx264` + `aac` | libx264 + 内置 AAC |
| 剪辑器导出 | `libmp3lame` / `flac` / `pcm_s16le` / `libopus` / `libvorbis` / `aac` | 对应库 |

**`libfdk_aac` 从未被使用**（1.1.0 已把 AAC 统一到内置编码器，并去掉了 `-strict -2`）。
也就是说：nonfree 组件对功能没有贡献，只带来分发限制。

---

## 2. 1.2.0 的处置

### 2.1 代码侧

- 已核对：App 不依赖 fdk-aac / shine / freetype / fontconfig / openssl（见上表）。
- 不新增任何 nonfree 依赖。

### 2.2 构建侧：`tools/build-ffmpeg-android.sh`

新增可复现的交叉编译脚本，目标 **FFmpeg 6.1.2**（受维护的 6.1 分支，2024-04 发布）：

```
--enable-gpl
--enable-libx264 --enable-libmp3lame --enable-libopus --enable-libvorbis
（无 --enable-nonfree，无 --enable-libfdk-aac，AAC 用内置编码器）
--enable-small --disable-network --disable-doc --disable-avdevice --disable-postproc
```

依赖与许可：

| 组件 | 版本 | 许可 | 用途 |
|---|---|---|---|
| FFmpeg | 6.1.2 | LGPL 2.1+ / GPL 2（启用 GPL 组件后整体按 GPL 分发） | 主程序 |
| x264 | stable | GPL 2 | 精确剪视频编码 |
| lame | 3.100 | LGPL 2.1 | mp3 导出 |
| libogg | 1.3.5 | BSD | 容器 |
| libvorbis | 1.3.7 | BSD | ogg 导出 |
| opus | 1.4 | BSD | opus 导出 |

用法：

```bash
export ANDROID_NDK_HOME=/path/to/android-ndk-r26d
./tools/build-ffmpeg-android.sh arm64-v8a
# 产物 out/ffmpeg-android/arm64-v8a/libffmpeg.so
# 覆盖 android/app/src/main/jniLibs/arm64-v8a/libffmpeg.so 后重新打包
```

> 脚本不裁剪 codec/demuxer：App 的输入格式很杂（mkv+字幕、opus 音轨、多音轨、wav、rmvb…），
> 裁掉任何一个 demuxer 都会变成「某个文件导不进来」的线上 bug。

### 2.3 升级到受维护版本的兼容性

App 只用 ffmpeg 的 CLI 参数（`-ss/-t/-map/-c copy/-filter_complex atrim+concat`），
不使用 libav* API，所以大版本升级的 ABI 变化不影响 App。
本机用 **ffmpeg 6.1.1** 把 `tools/smoke.sh` 的全部参数回归跑通（12 通过 / 0 失败 / 1 项版本差异跳过），
说明 6.x 的命令行行为与 App 的用法一致。

更进一步：重编出来的 **6.1.2 Android 二进制已在本机真机环境下跑通**
（用 `/system/bin/linker64` 直接执行，等价于 App 里 `ProcessBuilder` 调它的方式），
App `FfmpegArgs` 拼出的 9 类命令与 7 种目标格式编码全部成功，产物编码用 `ffprobe` 复核正确。
详细清单见 `1.2.0-修复说明.md` 的“验证状态”。

---

## 3. 分发合规清单（换成 GPL 构建之后）

1. APK 内附本构建的 FFmpeg / x264 / lame / opus / vorbis 源码或可获取地址（GPLv2 §3）。
2. 保留 `COPYING.GPLv2`、`COPYING.LGPLv2.1` 与各第三方库的许可文本。
3. 不使用 `--enable-nonfree` 组件（本脚本已保证）。
4. 若修改了 FFmpeg/x264 源码，需在文档中说明修改内容并同样以 GPL 提供。
5. 提供书面要约：至少 3 年内有效（可通过仓库 release 提供源码包）。

> 注意：**仅删掉 configure 里的 `--enable-nonfree` 并不等于已经合规** ——
> 已经构建出来的旧二进制仍然是 nonfree 产物。必须真的重新编译并替换 `libffmpeg.so`，
> 然后用 `strings libffmpeg.so | grep -- '--enable-'` 复核新二进制的配置。

---

## 4. 结论与当前状态（1.2.0 已实际替换）

- 旧二进制（3.3.2 + `--enable-nonfree` + `--enable-libfdk-aac`）：**许可问题确认存在**，
  且不能靠改配置消除；它只保留在 1.1.0 及更早的发布包里。
- **1.2.0 已经真的重编并替换**：`android/app/src/main/jniLibs/arm64-v8a/libffmpeg.so`
  现在是 `tools/build-ffmpeg-android.sh` 产出的 FFmpeg 6.1.2 GPL 构建
  （`--enable-gpl`，无 `--enable-nonfree`，无 fdk-aac，AAC 用内置编码器，AArch64 PIE，16.2 MB）。
- 复核方式与结果：
  - `strings <apk 内 libffmpeg.so> | grep -c 'enable-nonfree'` → **0**
  - 真机执行 `-version`，配置行里没有 nonfree / fdk，版本号为 6.1.2
  - APK 内该文件与新编译产物 SHA-256 一致（`820b2494…5768`），不存在“文档说换了、包里还是旧的”这种情况。
- 于是 **1.2.0 的 APK 可以再分发**，义务按上面第 3 节清单履行：
  本仓库以 GPL 提供 `tools/build-ffmpeg-android.sh` 及各依赖的源码地址/版本，
  再分发时保留 `COPYING.GPLv2`、`COPYING.LGPLv2.1` 与第三方许可文本。
- 仍需注意：**1.1.0 及更早的 APK 依旧不可再分发**；要合规就得重新发布基于 1.2.0 的包。
- 本轮没有产出 4 ABI 全量包（只有 arm64-v8a）；其他 ABI 需要各自交叉编译后再按同一流程替换。

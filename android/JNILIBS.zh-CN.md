# 内置 ffmpeg 二进制

`libffmpeg.so` 不是真正的共享库，而是**静态链接的 ffmpeg 可执行文件**改名而来。这么命名的唯一目的，是让 Gradle 把它当 native 库打进 APK 的 `lib/<abi>/`；装到手机上之后它落在 `nativeLibraryDir`，那是 Android 唯一允许执行文件的目录。

## 来源

**1.2.0 起（仓库里当前这一份）**：自建。源码取自 <https://ffmpeg.org/releases/ffmpeg-6.1.2.tar.xz>，用 `tools/build-ffmpeg-android.sh` 交叉编译（NDK r26d，`aarch64-linux-android24`，静态、PIE），产物就是本目录下的 `libffmpeg.so`（16,977,160 B）。配置里 `--enable-gpl`、`--disable-network`，启用 libx264 / libmp3lame / libopus / libvorbis，AAC 走 ffmpeg 内置编码器 —— **不含 `--enable-nonfree`、不含 libfdk-aac、不含 openssl**。

**1.1.0 及更早**：取自 https://github.com/Khang-NT/ffmpeg-binary-android
release：`2018-07-31`（ffmpeg 3.3.2，NDK r15c 构建，API 21+，PIE），启用 libx264 / libmp3lame / libfdk-aac / libopus / libvorbis / openssl，全静态。这一份**不可再分发**（见下方许可说明）。

| ABI | 压缩包（仅 1.1.0 的全量包用） | 大小 |
|---|---|---|
| arm64-v8a | `arm64-v8a-full.tar.bz2` | 17.8 MB |
| armeabi-v7a | `armv7-a-full.tar.bz2` | 16.5 MB |
| x86 | `i686-full.tar.bz2` | 19.9 MB |
| x86_64 | `x86_64-full.tar.bz2` | 20.6 MB |

## 为什么仓库里只放 arm64

四份加起来约 75 MB，clone 会非常痛苦。仓库只带 arm64-v8a，近几年手机都够用。要打全量包，把另外三个解压进对应的 `jniLibs/<abi>/`，再执行：

```bash
gradle assembleRelease -Pabi=arm64-v8a,armeabi-v7a,x86,x86_64
```

Release 里的 `full` 包就是这么来的。

## 替换 / 升级

找一个目标 ABI 的 PIE 静态 ffmpeg，改名为 `libffmpeg.so`，覆盖对应目录里的文件，路径和文件名都不要改，然后重新构建。

1.2.0 起仓库自带 `tools/build-ffmpeg-android.sh`，可以自己编一份**合规**的：

```bash
export ANDROID_NDK_HOME=/path/to/android-ndk-r26d
./tools/build-ffmpeg-android.sh arm64-v8a
cp build-ffmpeg/out/arm64-v8a/libffmpeg.so android/app/src/main/jniLibs/arm64-v8a/
```

目标版本 FFmpeg 6.1.2，`--enable-gpl` + libx264/libmp3lame/libopus/libvorbis，
**不含 `--enable-nonfree`、不含 libfdk-aac**（AAC 用内置编码器 —— App 本来就这么用）。

## 许可说明

FFmpeg 本身是 GPL/LGPL。1.1.0 及更早随包分发的旧二进制用 `--enable-nonfree` 链接了 libfdk-aac（许可与 GPL 不兼容），**那一份不可再分发**；1.2.0 起换成自建的 6.1.2（无 nonfree、无 fdk-aac），仓库里现在这一份是可再分发的 GPL 构建 —— 但 GPL 有源码提供义务：再分发包含它的 APK 时，需一并提供对应 FFmpeg 源码与完整构建配置（`tools/build-ffmpeg-android.sh` 记录了版本、依赖与 configure 参数）。

审计结论、升级方案、分发合规清单见 `docs/FFMPEG-构建与许可.md`；1.2.0 的逐条改动见 `docs/1.2.0-修复说明.md`。

本仓库的 Kotlin 代码是 MIT，内置二进制的许可独立存在。

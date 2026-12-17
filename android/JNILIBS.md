# Bundled ffmpeg binaries

`libffmpeg.so` is not a real shared library — it is a **statically linked ffmpeg executable** that has been renamed. The name exists only so Gradle packages it into the APK's `lib/<abi>/` directory; after install it lands in `nativeLibraryDir`, the only location Android allows executing files from.

## Source

https://github.com/Khang-NT/ffmpeg-binary-android
release tag: `2018-07-31` (ffmpeg 3.3.2, built with NDK r15c, API 21+, PIE)

| ABI | Archive | Size |
|---|---|---|
| arm64-v8a | `arm64-v8a-full.tar.bz2` | 17.8 MB |
| armeabi-v7a | `armv7-a-full.tar.bz2` | 16.5 MB |
| x86 | `i686-full.tar.bz2` | 19.9 MB |
| x86_64 | `x86_64-full.tar.bz2` | 20.6 MB |

Configured with libx264 / libmp3lame / libfdk-aac / libopus / libvorbis / openssl, fully static.

## Why only arm64 is in the repo

All four add up to roughly 75 MB, which makes cloning painful. The repo ships arm64-v8a only — enough for any recent phone. For a full build, extract the other three archives into the matching `jniLibs/<abi>/` directories and run:

```bash
gradle assembleRelease -Pabi=arm64-v8a,armeabi-v7a,x86,x86_64
```

That is exactly how the `full` APK in Releases is produced.

## Replacing / upgrading

Find a PIE static ffmpeg build for the target ABI, rename it to `libffmpeg.so`, overwrite the file in the matching directory, keep the path and name unchanged, then rebuild.

Since 1.2.0 the repo ships `tools/build-ffmpeg-android.sh`, which builds a **license-compliant** binary:

```bash
export ANDROID_NDK_HOME=/path/to/android-ndk-r26d
./tools/build-ffmpeg-android.sh arm64-v8a
cp build-ffmpeg/out/arm64-v8a/libffmpeg.so android/app/src/main/jniLibs/arm64-v8a/
```

Target: FFmpeg 6.1.2 with `--enable-gpl` + libx264/libmp3lame/libopus/libvorbis,
**no `--enable-nonfree`, no libfdk-aac** (AAC uses the native encoder — which is what the app already uses).

## License note

ffmpeg itself is GPL/LGPL, but the old build in this repo was produced with `--enable-nonfree` so that
libfdk-aac could be linked in (libfdk-aac's license is not GPL-compatible). The practical consequence:
**the resulting binary — and therefore an APK containing it — is not redistributable.**
Removing `--enable-nonfree` from a configure line does not fix anything by itself: the binary has to be
rebuilt and replaced.

See `文档/FFMPEG-构建与许可.md` for the audit, the upgrade plan, and the distribution checklist.

The Kotlin code in this repo is MIT; the bundled binary keeps its own license.

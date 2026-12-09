# Bundled ffmpeg binaries

`libffmpeg.so` is not a real shared library — it is a **statically linked ffmpeg executable** that has been renamed. The name exists only so Gradle packages it into the APK's `lib/<abi>/` directory; after install it lands in `nativeLibraryDir`, the only location Android allows executing files from.

## Source

**Since 1.2.0 (the binary currently in this repo)** — self-built. Source tarball: <https://ffmpeg.org/releases/ffmpeg-6.1.2.tar.xz>, cross-compiled with `tools/build-ffmpeg-android.sh` (NDK r26d, `aarch64-linux-android24`, static, PIE). The result is the `libffmpeg.so` in this directory (16,977,160 B). Configured with `--enable-gpl` and `--disable-network`, enabling libx264 / libmp3lame / libopus / libvorbis; AAC uses ffmpeg's built-in encoder — **no `--enable-nonfree`, no libfdk-aac, no openssl**.

**1.1.0 and earlier** — https://github.com/Khang-NT/ffmpeg-binary-android
release tag: `2018-07-31` (ffmpeg 3.3.2, built with NDK r15c, API 21+, PIE), configured with libx264 / libmp3lame / libfdk-aac / libopus / libvorbis / openssl, fully static. That build is **not redistributable** (see the license note below).

| ABI | Archive (only used by the 1.1.0 full build) | Size |
|---|---|---|
| arm64-v8a | `arm64-v8a-full.tar.bz2` | 17.8 MB |
| armeabi-v7a | `armv7-a-full.tar.bz2` | 16.5 MB |
| x86 | `i686-full.tar.bz2` | 19.9 MB |
| x86_64 | `x86_64-full.tar.bz2` | 20.6 MB |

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

ffmpeg itself is GPL/LGPL. The binary shipped up to 1.1.0 was produced with `--enable-nonfree` so that
libfdk-aac could be linked in (libfdk-aac's license is not GPL-compatible): **that binary — and therefore
any APK containing it — is not redistributable.**

Since 1.2.0 the shipped binary is the self-built 6.1.2 (no nonfree, no fdk-aac), which is a redistributable
GPL build. GPL still means the usual obligation: if you redistribute an APK containing it, provide the
corresponding FFmpeg sources and the exact build configuration (`tools/build-ffmpeg-android.sh` records the
version, the dependencies and the configure line).

See `docs/FFMPEG-构建与许可.md` for the audit, the upgrade plan and the distribution checklist;
`docs/1.2.0-修复说明.md` lists the 1.2.0 changes item by item (both in Chinese).

The Kotlin code in this repo is MIT; the bundled binary keeps its own license.

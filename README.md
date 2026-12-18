# ShengYing GongFang

English | [中文说明](README.zh-CN.md)

**An offline audio & video toolkit for Android. ffmpeg is bundled inside the APK, so it works the moment you install it: fully local, no network permission, no ads, no sign-in.**

![Platform](https://img.shields.io/badge/Android-7.0%2B%20(API%2024)-3DDC84)
![No Internet](https://img.shields.io/badge/INTERNET-permission%20not%20declared-critical)
![License](https://img.shields.io/badge/license-MIT-blue)
![Version](https://img.shields.io/badge/version-1.5.0%20(versionCode%208)-blue)

Extract the audio track from a video (lossless m4a stream copy / mp3 / flac / wav), cut a clip by timestamp, or load a file into a waveform editor and delete the parts you don't want before stitching the rest back together. Everything runs on the phone using an **ffmpeg static binary shipped inside the APK**. The manifest does **not declare the `INTERNET` permission** — it is not a promise to stay offline; the app physically cannot reach the network.

| | |
|---|---|
| App name | 声影工坊 (ShengYing GongFang) |
| Package | `com.mediakit.app` |
| Version | 1.5.0 (versionCode 8) |
| Min / target SDK | 24 (Android 7.0) / 34 (Android 14) |
| ABI | arm64-v8a (bundled `libffmpeg.so`) |
| Engine | FFmpeg 6.1.2 static build (GPL, see license notes below) |
| APK | `release/声影工坊-1.5.0-release.apk` (8.6 MB, signed with v2/v3) |

---

## Repository layout

```text
.
├── android/                 Android app source (Java, Gradle 8.7 / AGP 8.5.2 / JDK 17)
│   ├── app/src/main/java/com/mediakit/app/   17 Java source files
│   ├── app/src/main/res/                     all resources (layouts, drawables, icons)
│   ├── app/src/main/jniLibs/arm64-v8a/libffmpeg.so   bundled FFmpeg binary (17 MB)
│   └── legacy-tests-1.2.0/                   1.2.0 Kotlin unit tests (reference only, not built)
├── mediakit/                Python CLI source (ffmpeg wrapper: extract / clip / batch)
├── tests/                   Python unit tests
├── tools/                   Build & regression scripts (build-ffmpeg-android.sh / smoke.sh / make-fixtures.sh)
├── python/                  Python CLI documentation (README.zh-CN.md)
├── main.py / run.sh         Python CLI entry points
├── release/                 Signed 1.5.0 APK + build & verification report
├── web/                     Web-version notes & disclaimer (single-file HTML is a Release asset only)
├── docs/                    CHANGELOG, 1.5.0 source notes, change notes, FFmpeg build & license, SECURITY, 2.0 plan
│   └── screenshots/         UI screenshots & promo poster
└── .github/workflows/ci.yml Android build/unit test/lint + Python unit test & ffmpeg regression
```

---

## Download & install

1. Download [`release/声影工坊-1.5.0-release.apk`](release/声影工坊-1.5.0-release.apk) (or grab it from the Releases page).
2. Install on an Android 7.0+ arm64 phone.
3. Checksums (same as `release/构建与检查报告.md`):
   - SHA-256: `eff9756fb6dbbd9ba6912bd2ecd24a0833359b7227a7747e6c52f8a0a1a58f3c5`
   - Signing certificate SHA-256: `ef4ca47706017abe4a192c11527b0c7d6cb9a2b8d670a1876667d26413ed399e` (RSA 4096, same release key as earlier releases, so it upgrades in place)

---

## Build Android from source

Requires JDK 17, Gradle 8.7, Android SDK Platform 34 / Build-Tools 34.0.0.

```bash
export ANDROID_HOME=/path/to/android-sdk
gradle -p android :app:assembleRelease
```

- Signing: put `keystore.properties` under `android/` (format in `android/keystore.properties.example`) and the `.jks` in `keystore/`. Without it the build still produces an unsigned APK.
- Other ABIs: drop the matching `libffmpeg.so` into `jniLibs/<abi>/` and run `gradle -p android :app:assembleRelease -Pabi=arm64-v8a,armeabi-v7a`.
- arm64 only is the default.

See `android/BUILD.md` and `android/JNILIBS.md` for details.

## Python CLI

```bash
python3 -m venv .venv && . .venv/bin/activate
pip install -e .
mediakit --help        # or: sh run.sh
python -m unittest discover -s tests -v
```

---

## Web version (single-file HTML)

The web version is a standalone single-file HTML (CSS / JS / ffmpeg.wasm 0.12.10 inlined, ~41 MB) that runs entirely in the browser with no network requests. **The HTML itself is not kept in the repository** (to keep clones light); download it from Releases:

- [`shengying-gongfang-web-2.0.html`](https://github.com/timo516/android-video-audio-extractor/releases/download/v1.5.0/shengying-gongfang-web-2.0.html)

See [`web/README.md`](web/README.md) for usage and [`web/DISCLAIMER.md`](web/DISCLAIMER.md) for the terms.

## Screenshots

**Home - Audio editor (dark)**

<p align="center">
  <img src="docs/screenshots/home-dark.png" width="300" alt="Home - dark theme">
  <img src="docs/screenshots/editor-dark.png" width="300" alt="Audio editor - dark theme">
</p>

**Promo posters**

<p align="center">
  <img src="docs/screenshots/promo-home.png" width="420" alt="ShengYing GongFang 1.5.0 promo poster - home">
  <img src="docs/screenshots/promo-editor.png" width="420" alt="ShengYing GongFang 1.5.0 promo poster - editor">
</p>

## Notes on the source

- **The 1.5.0 Android source is decompiled Java.** The original Kotlin project was not kept; `android/` was reconstructed with jadx from the final 1.5.0 APK, with the broken decompiled blocks repaired by hand, and verified with `javac` against Android API 34 + kotlin-stdlib 1.9.24. See `docs/1.5.0-源码说明.md`.
- The Python side (`mediakit/`, `tests/`, `tools/`, `main.py`) was not changed in 1.5.0 (the 1.5.0 APK does not touch it).
- 1.5.0 changes (theme-switch crash fix, queued rapid-toggle animation, button style updates) are listed in `docs/本次修改说明.md`; history is in `docs/CHANGELOG.md`.

## About FFmpeg

- **The official FFmpeg 6.1.2 source tree is not in this repository** (it is large). Fetch it from [ffmpeg.org](https://ffmpeg.org/releases/ffmpeg-6.1.2.tar.xz) if needed; `tools/build-ffmpeg-android.sh` pins the version and build flags.
- Only the compiled `android/app/src/main/jniLibs/arm64-v8a/libffmpeg.so` (required to build the APK) is stored here; its SHA-256 is in `release/构建与检查报告.md`.
- Licensing: this repository's code is MIT; the bundled FFmpeg is a GPL build (libx264 / libmp3lame / libopus / libvorbis, no `--enable-nonfree`). Redistributing the APK must comply with the GPL — see `docs/FFMPEG-构建与许可.md`.

## Documentation

- [`docs/本次修改说明.md`](docs/本次修改说明.md) — 1.5.0 change notes (Chinese)
- [`docs/1.5.0-修复说明.md`](docs/1.5.0-修复说明.md) — infinite-loop bug root cause & fixed build verification (Chinese)
- [`docs/1.5.0-源码说明.md`](docs/1.5.0-源码说明.md) — 1.5.0 source provenance & verification (Chinese)
- [`release/构建与检查报告.md`](release/构建与检查报告.md) — 1.5.0 APK build & verification report (Chinese)
- [`docs/CHANGELOG.md`](docs/CHANGELOG.md) — changelog (Chinese)
- [`docs/FFMPEG-构建与许可.md`](docs/FFMPEG-构建与许可.md) — FFmpeg build flags & license (Chinese)
- [`docs/SECURITY.md`](docs/SECURITY.md) — security & privacy (Chinese)
- [`docs/声影工坊2.0-改造计划.md`](docs/声影工坊2.0-改造计划.md) — 2.0 roadmap (Chinese)

## License

Project code is licensed under the [MIT License](LICENSE).

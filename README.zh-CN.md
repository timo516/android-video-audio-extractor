# 声影工坊（ShengYing GongFang）

[English](README.md) | 中文说明

**Android 本地音视频提取 / 剪辑工具。内置 ffmpeg 静态二进制，装完即用：完全离线、无网络权限、无广告、无登录。**

![Platform](https://img.shields.io/badge/Android-7.0%2B%20(API%2024)-3DDC84)
![No Internet](https://img.shields.io/badge/INTERNET-permission%20not%20declared-critical)
![License](https://img.shields.io/badge/license-MIT-blue)
![Version](https://img.shields.io/badge/version-1.5.0%20(versionCode%208)-blue)

从视频里把音频抽出来（m4a 无损直拷 / mp3 / flac / wav）、按时间段精确剪辑、在波形编辑器里删掉不要的片段再拼接导出。所有处理都在手机本地完成，App 清单里**没有声明 `INTERNET` 权限** —— 不是"承诺不联网"，而是系统层面它就没有联网的能力。

| 项 | 值 |
|---|---|
| 应用名 | 声影工坊 |
| 包名 | `com.mediakit.app` |
| 版本 | 1.5.0（versionCode 8） |
| 最低 / 目标 SDK | 24（Android 7.0）/ 34（Android 14） |
| ABI | arm64-v8a（内置 `libffmpeg.so`） |
| 内置引擎 | FFmpeg 6.1.2 静态构建（GPL，见下文许可说明） |
| 安装包 | `release/声影工坊-1.5.0-release.apk`（8.6 MB，v2/v3 已签名） |

---

## 目录结构

```text
.
├── android/                 Android 应用源码（Java，Gradle 8.7 / AGP 8.5.2 / JDK 17）
│   ├── app/src/main/java/com/mediakit/app/   17 个 Java 源文件
│   ├── app/src/main/res/                     全部资源（布局、drawable、图标）
│   ├── app/src/main/jniLibs/arm64-v8a/libffmpeg.so   内置 FFmpeg 二进制（17 MB）
│   └── legacy-tests-1.2.0/                   1.2.0 时期的 Kotlin 单测（仅作历史参考，不参与构建）
├── mediakit/                Python 命令行工具源码（ffmpeg 封装：提取 / 剪辑 / 批处理）
├── tests/                   Python 单元测试
├── tools/                   构建与回归脚本（build-ffmpeg-android.sh / smoke.sh / make-fixtures.sh）
├── python/                  Python 版使用说明（README.zh-CN.md）
├── main.py / run.sh         Python CLI 入口
├── release/                 1.5.0 已签名 APK + 构建与检查报告
├── web/                     网页版说明与声明（单文件 HTML 不入库，只作 Release 附件）
├── docs/                    CHANGELOG、1.5.0 源码说明、本次修改说明、FFMPEG 构建与许可、SECURITY、2.0 改造计划等
│   └── screenshots/         界面截图与宣传图
└── .github/workflows/ci.yml Android 编译/单测/lint + Python 单测与 ffmpeg 参数回归
```

---

## 下载与安装

1. 下载 [`release/声影工坊-1.5.0-release.apk`](release/声影工坊-1.5.0-release.apk)（或到 Releases 页面获取）。
2. 安装到 Android 7.0+ 的 arm64 手机。
3. 校验信息（与 `release/构建与检查报告.md` 一致）：
   - SHA-256：`eff9756fb6dbbd9ba6912bd2ecd24a0833359b7227a7747e6c52f8a0a1a58f3c5`
   - 证书 SHA-256：`ef4ca47706017abe4a192c11527b0c7d6cb9a2b8d670a1876667d26413ed399e`（RSA 4096，沿用既有正式签名密钥，可直接覆盖升级）

---

## 从源码构建 Android

需要 JDK 17、Gradle 8.7、Android SDK Platform 34 / Build-Tools 34.0.0。

```bash
export ANDROID_HOME=/path/to/android-sdk
gradle -p android :app:assembleRelease
```

- 签名：在 `android/` 下放置 `keystore.properties`（格式见 `android/keystore.properties.example`），并把 `.jks` 放到 `keystore/`。没有签名配置也能编出 unsigned 包。
- 其他 ABI：把对应 `libffmpeg.so` 放进 `jniLibs/<abi>/`，再 `-Pabi=arm64-v8a,armeabi-v7a`。
- 只打 arm64：默认值。

详细构建说明见 `android/BUILD.zh-CN.md`、`android/JNILIBS.zh-CN.md`。

## Python 命令行工具

```bash
python3 -m venv .venv && . .venv/bin/activate
pip install -e .
mediakit --help        # 或 sh run.sh
python -m unittest discover -s tests -v
```

---

## 网页版（浏览器单文件）

网页版是独立的单文件 HTML（内联 CSS / JS / ffmpeg.wasm 0.12.10，约 41 MB），浏览器直接打开、全程本地处理、不发网络请求。**HTML 本体不入库**（避免 clone 拉 41 MB），从 Releases 下载：

- [`shengying-gongfang-web-2.0.html`](https://github.com/timo516/android-video-audio-extractor/releases/download/v1.5.0/shengying-gongfang-web-2.0.html)

用法见 [`web/README.md`](web/README.md)，使用条款见 [`web/DISCLAIMER.md`](web/DISCLAIMER.md)。

## 截图

**主界面 · 音频剪辑器（深色）**

<p align="center">
  <img src="docs/screenshots/home-dark.png" width="300" alt="主界面 · 深色模式">
  <img src="docs/screenshots/editor-dark.png" width="300" alt="音频剪辑器 · 深色模式">
</p>

**宣传图**

<p align="center">
  <img src="docs/screenshots/promo-home.png" width="420" alt="声影工坊 1.5.0 宣传图 · 主界面">
  <img src="docs/screenshots/promo-editor.png" width="420" alt="声影工坊 1.5.0 宣传图 · 音频剪辑器">
</p>

## 源码说明（重要）

- **1.5.0 的 Android 源码是反编译还原的 Java**：原始 Kotlin 工程未保留，`android/` 下的 Java 源码由 jadx 从 1.5.0 最终 APK 还原，并手工修复了反编译丢失的代码块，已通过 `javac` 对 Android API 34 + kotlin-stdlib 1.9.24 的编译检查。详见 `docs/1.5.0-源码说明.md`。
- `mediakit/`、`tests/`、`tools/`、`main.py` 等 Python 侧代码在 1.5.0 未改动（1.5.0 APK 未改这部分）。
- 1.5.0 的改动（主题切换闪退修复、连续点击动画排队、按钮样式调整等）见 `docs/本次修改说明.md`；历史变更见 `docs/CHANGELOG.md`。

## 关于 FFmpeg

- **FFmpeg 6.1.2 官方源码不入库**（体积大），需要时从 [ffmpeg.org](https://ffmpeg.org/releases/ffmpeg-6.1.2.tar.xz) 获取，构建脚本 `tools/build-ffmpeg-android.sh` 会按固定版本和固定参数交叉编译。
- 仓库只包含编译好的 `android/app/src/main/jniLibs/arm64-v8a/libffmpeg.so`（构建 APK 必需），其 SHA-256 见 `release/构建与检查报告.md`。
- 许可：本仓库代码为 MIT；内置 FFmpeg 为 GPL 构建（libx264 / libmp3lame / libopus / libvorbis，不含 `--enable-nonfree`），再分发 APK 时须遵守 GPL，详见 `docs/FFMPEG-构建与许可.md`。

## 文档

- [`docs/本次修改说明.md`](docs/本次修改说明.md) — 1.5.0 修改记录
- [`docs/1.5.0-修复说明.md`](docs/1.5.0-修复说明.md) — 死循环 bug 根因与修复版验证（2026-12-18）
- [`docs/1.5.0-源码说明.md`](docs/1.5.0-源码说明.md) — 1.5.0 源码来源与验证
- [`release/构建与检查报告.md`](release/构建与检查报告.md) — 1.5.0 APK 构建与检查报告
- [`docs/CHANGELOG.md`](docs/CHANGELOG.md) — 版本变更记录
- [`docs/FFMPEG-构建与许可.md`](docs/FFMPEG-构建与许可.md) — FFmpeg 构建参数与许可说明
- [`docs/SECURITY.md`](docs/SECURITY.md) — 安全与隐私说明
- [`docs/声影工坊2.0-改造计划.md`](docs/声影工坊2.0-改造计划.md) — 后续规划

## 许可

项目代码采用 [MIT License](LICENSE)。

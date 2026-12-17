#!/usr/bin/env bash
# 交叉编译 Android 用的 ffmpeg（GPL 合规构建：不含 --enable-nonfree / libfdk-aac）
#
# 为什么需要这个脚本：仓库里原有的 libffmpeg.so 是 2018 年的 ffmpeg 3.3.2，
# 配置里同时开了 --enable-gpl 和 --enable-nonfree（libfdk-aac），
# 这种产物按 FFmpeg 的许可说明属于「不可再分发」。要合规只有一个办法：
# 重新编译一份去掉 nonfree 组件的二进制。
#
# 用法：
#   export ANDROID_NDK_HOME=/path/to/android-ndk-r26d
#   ./tools/build-ffmpeg-android.sh [arm64-v8a]
#
# 产物：out/ffmpeg-android/<abi>/libffmpeg.so（直接覆盖 jniLibs 里的同名文件）
#
# 保留的编码能力（与 App 的 FfmpegArgs 用法一一对应）：
#   libx264   —— 精确剪 / 视频重编码
#   libmp3lame—— 抽音频导出 mp3
#   libopus   —— 导出 opus
#   libvorbis —— 导出 ogg
#   aac       —— FFmpeg 内置 AAC 编码器（替代 nonfree 的 libfdk_aac）
set -euo pipefail

ABI="${1:-arm64-v8a}"
NDK="${ANDROID_NDK_HOME:-${ANDROID_NDK_ROOT:-}}"
[ -n "$NDK" ] && [ -d "$NDK" ] || { echo "请先设置 ANDROID_NDK_HOME 指向 NDK 目录"; exit 1; }

API=24
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
WORK="${FFMPEG_BUILD_DIR:-$ROOT/build-ffmpeg}"
OUT="$WORK/out"
SRC="$WORK/src"
mkdir -p "$SRC" "$OUT"

case "$ABI" in
  # ARCH 是 ffmpeg 的 --arch（aarch64/arm/x86_64/x86），
  # CPU 是 --cpu（传给编译器 -mcpu，必须写 armv8-a 这类真实名字，不能写 arm64）
  arm64-v8a)   TRIPLE=aarch64-linux-android;     ARCH=aarch64; CPU=armv8-a ;;
  armeabi-v7a) TRIPLE=armv7a-linux-androideabi;  ARCH=arm;     CPU=armv7-a ;;
  x86_64)      TRIPLE=x86_64-linux-android;      ARCH=x86_64;  CPU=x86-64  ;;
  x86)         TRIPLE=i686-linux-android;        ARCH=x86;     CPU=i686    ;;
  *) echo "不支持的 ABI：$ABI"; exit 1 ;;
esac

TOOLCHAIN="$NDK/toolchains/llvm/prebuilt/linux-x86_64"
[ -d "$TOOLCHAIN" ] || TOOLCHAIN="$NDK/toolchains/llvm/prebuilt/linux-aarch64"
# 默认用 NDK 自带的 clang；主机架构和 NDK 预编译包不一致时（例如 aarch64 主机上
# 跑官方 x86_64 NDK），可以用 FFMPEG_CC 等环境变量换成"宿主 clang + NDK sysroot"的 wrapper。
CC="${FFMPEG_CC:-$TOOLCHAIN/bin/${TRIPLE}${API}-clang}"
CXX="${FFMPEG_CXX:-$TOOLCHAIN/bin/${TRIPLE}${API}-clang++}"
AR="${FFMPEG_AR:-$TOOLCHAIN/bin/llvm-ar}"
RANLIB="${FFMPEG_RANLIB:-$TOOLCHAIN/bin/llvm-ranlib}"
NM="${FFMPEG_NM:-$TOOLCHAIN/bin/llvm-nm}"
STRIP="${FFMPEG_STRIP:-$TOOLCHAIN/bin/llvm-strip}"
SYSROOT="$TOOLCHAIN/sysroot"
CROSS_PREFIX="${FFMPEG_CROSS_PREFIX:-$TOOLCHAIN/bin/llvm-}"
JOBS="${FFMPEG_JOBS:-$(nproc)}"
PREFIX="$OUT/$ABI"
mkdir -p "$PREFIX"

# 交叉编译时 FFmpeg 默认把 pkg-config 当成 "false"（禁用），必须显式指定；
# 不指定的话 --enable-libopus 这类依赖会直接报 "opus not found using pkg-config"。
export PKG_CONFIG_PATH="$PREFIX/lib/pkgconfig:$PREFIX/share/pkgconfig"
export PKG_CONFIG_LIBDIR="$PREFIX/lib/pkgconfig:$PREFIX/share/pkgconfig"

echo "→ ABI=$ABI NDK=$NDK"
echo "→ CC=$CC"

# ---------- 依赖源码 ----------
fetch() {  # fetch <目录> <url>
  local dir="$1" url="$2"
  if [ ! -d "$SRC/$dir" ]; then
    echo "→ 下载 $dir"
    curl -sSL "$url" -o "$SRC/$dir.tar.gz"
    mkdir -p "$SRC/$dir"
    tar -xf "$SRC/$dir.tar.gz" -C "$SRC/$dir" --strip-components=1
  fi
}

fetch x264   "https://code.videolan.org/videolan/x264/-/archive/stable/x264-stable.tar.gz"
fetch lame   "https://downloads.sourceforge.net/project/lame/lame/3.100/lame-3.100.tar.gz"
fetch ogg    "https://downloads.xiph.org/releases/ogg/libogg-1.3.5.tar.gz"
fetch vorbis "https://downloads.xiph.org/releases/vorbis/libvorbis-1.3.7.tar.gz"
fetch opus   "https://downloads.xiph.org/releases/opus/opus-1.4.tar.gz"
fetch ffmpeg "https://ffmpeg.org/releases/ffmpeg-6.1.2.tar.xz"

# ---------- x264（GPL） ----------
if [ ! -f "$PREFIX/lib/libx264.a" ]; then
  echo "→ 编译 x264"
  (
    cd "$SRC/x264"
    # x264 的 configure 不认 --cc=，编译器的指定方式就是 CC 环境变量
    CC="$CC" CXX="$CXX" AR="$AR" RANLIB="$RANLIB" \
      ./configure --prefix="$PREFIX" --host="$TRIPLE" --cross-prefix="$CROSS_PREFIX" \
      --sysroot="$SYSROOT" --enable-static --enable-pic --disable-cli --disable-opencl
    make -j"$JOBS" && make install
  )
fi

# ---------- lame（LGPL，mp3） ----------
if [ ! -f "$PREFIX/lib/libmp3lame.a" ]; then
  echo "→ 编译 lame"
  (
    cd "$SRC/lame"
    ./configure --prefix="$PREFIX" --host="$TRIPLE" --enable-static --disable-shared \
      --disable-frontend --disable-decoder \
      CC="$CC" CXX="$CXX" AR="$AR" RANLIB="$RANLIB" \
      CFLAGS="-fPIC -O2" LDFLAGS="-L$PREFIX/lib"
    make -j"$JOBS" && make install
  )
fi

# ---------- libogg / libvorbis / opus（BSD / LGPL，ogg/opus 导出） ----------
for dep in ogg vorbis opus; do
  lib="$PREFIX/lib/lib${dep}.a"
  [ -f "$lib" ] && continue
  echo "→ 编译 $dep"
  (
    cd "$SRC/$dep"
    if [ "$dep" = ogg ]; then
      ./configure --prefix="$PREFIX" --host="$TRIPLE" --enable-static --disable-shared \
        CC="$CC" AR="$AR" RANLIB="$RANLIB" CFLAGS="-fPIC -O2"
    elif [ "$dep" = vorbis ]; then
      ./configure --prefix="$PREFIX" --host="$TRIPLE" --enable-static --disable-shared \
        --with-ogg="$PREFIX" CC="$CC" AR="$AR" RANLIB="$RANLIB" \
        CFLAGS="-fPIC -O2 -I$PREFIX/include" LDFLAGS="-L$PREFIX/lib"
    else
      ./configure --prefix="$PREFIX" --host="$TRIPLE" --enable-static --disable-shared \
        --disable-doc --disable-extra-programs \
        CC="$CC" AR="$AR" RANLIB="$RANLIB" CFLAGS="-fPIC -O2"
    fi
    make -j"$JOBS" && make install
  )
done

# ---------- ffmpeg ----------
echo "→ 编译 ffmpeg（GPL，不含 nonfree / fdk-aac）"
(
  cd "$SRC/ffmpeg"
  make distclean >/dev/null 2>&1 || true
  # 不裁剪 codec/format：App 的输入五花八门（mkv/opus/wav/字幕流/多音轨），
  # 裁掉任何一个 demuxer 都会变成「某个文件导不进来」的线上 bug。
  ./configure \
    --prefix="$PREFIX" \
    --target-os=android --arch="$ARCH" --cpu="$CPU" \
    --cross-prefix="$CROSS_PREFIX" \
    --cc="$CC" --cxx="$CXX" --ar="$AR" --ranlib="$RANLIB" --nm="$NM" --strip="$STRIP" \
    --sysroot="$SYSROOT" \
    --enable-cross-compile --enable-pic --enable-static --disable-shared \
    --enable-ffmpeg --disable-ffplay --disable-ffprobe \
    --disable-doc --disable-avdevice --disable-postproc --disable-network --enable-small \
    --enable-gpl \
    --enable-libx264 --enable-libmp3lame --enable-libopus --enable-libvorbis \
    --pkg-config=pkg-config \
    --extra-cflags="-I$PREFIX/include -O2 -fPIC" \
    --extra-ldflags="-L$PREFIX/lib" \
    --extra-libs="-lm -lz -lvorbisenc -lvorbis -logg"
  make -j"$JOBS"
  make install
)

BIN="$PREFIX/bin/ffmpeg"
[ -f "$BIN" ] || { echo "没产出 ffmpeg 可执行文件"; exit 1; }
"$STRIP" --strip-all "$BIN" || true
cp "$BIN" "$OUT/$ABI/libffmpeg.so"
ls -lh "$OUT/$ABI/libffmpeg.so"
echo "→ 完成：$OUT/$ABI/libffmpeg.so（复制到 android/app/src/main/jniLibs/$ABI/ 即可）"

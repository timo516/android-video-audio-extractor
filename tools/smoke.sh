#!/usr/bin/env bash
# 用「App 里完全相同的参数」跑一遍回归。不需要真机、不需要 Android SDK，只要有 ffmpeg。
#
#   ./tools/make-fixtures.sh      # 先造素材
#   ./tools/smoke.sh [ffmpeg]     # 再跑
#
# 为什么值得有这个东西：1.0.3 的「快速剪」在 mkv+字幕 / opus / wav 上 100% 失败，
# 而这种 bug 在命令行里就能复现，完全不用装机手点。
#
# 1.2.0 起区分「环境差异」和「真错误」：
#   ✓ 通过   ✗ 失败（真实程序错误，退出码非 0）   - 跳过（这个 FFmpeg 构建/版本没有该能力，
#   或该版本行为不同、反例不再成立）。跳过一定打印原因，不静默删测试。
set -uo pipefail

FF="${1:-${FFMPEG_BIN:-ffmpeg}}"
HERE="$(cd "$(dirname "$0")" && pwd)"
FX="$HERE/fixtures"
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT

if ! command -v "$FF" >/dev/null 2>&1 && [ ! -x "$FF" ]; then
  echo "找不到 ffmpeg：$FF（可用 FFMPEG_BIN 指定）"
  exit 1
fi
[ -d "$FX" ] || { echo "先跑 ./tools/make-fixtures.sh"; exit 1; }

FFVER="$("$FF" -version 2>/dev/null | head -n1)"
FFMAJOR="$(printf '%s' "$FFVER" | sed -n 's/.*version[[:space:]]*\([0-9][0-9]*\)\..*/\1/p')"
[ -n "$FFMAJOR" ] || FFMAJOR=0

has_encoder() { "$FF" -hide_banner -encoders 2>/dev/null | awk 'NR>6 {print $2}' | grep -qx "$1"; }

pass=0
fail=0
skip=0
ok()      { printf '  \033[32m✓\033[0m %s\n' "$1"; pass=$((pass + 1)); }
bad()     { printf '  \033[31m✗\033[0m %s\n' "$1"; fail=$((fail + 1)); }
skipped() { printf '  \033[33m-\033[0m %s\n' "$1"; skip=$((skip + 1)); }
section() { printf '\n%s\n' "$1"; }

run() { "$FF" -hide_banner -nostats -loglevel error "$@" >/dev/null 2>&1; }

# 期望成功
expect_ok() {
  local desc="$1"; shift
  if run "$@"; then ok "$desc"; else bad "$desc"; fi
}

# 期望失败（证明"反例"确实是错的）
expect_fail() {
  local desc="$1"; shift
  if run "$@"; then bad "$desc —— 本该失败却成功了"; else ok "$desc"; fi
}

# 需要某个编码器才能跑：缺了算环境差异，不算失败
expect_ok_with_encoder() {
  local enc="$1" desc="$2"; shift 2
  if ! has_encoder "$enc"; then
    skipped "$desc —— 这个构建没有 $enc 编码器"
    return
  fi
  if run "$@"; then ok "$desc"; else bad "$desc"; fi
}

# 反例的期望取决于版本能力：该版本允许这种写法时，这条回归不再适用（跳过并说明）
expect_fail_if_unsupported() {
  local desc="$1" reason="$2"; shift 2
  if run "$@"; then
    skipped "$desc —— 这个 FFmpeg（$FFMAJOR.x）允许该写法：$reason"
  else
    ok "$desc"
  fi
}

need_fixture() {
  [ -f "$FX/$1" ] || { skipped "缺素材 $1（先跑 make-fixtures.sh）"; return 1; }
  return 0
}

printf 'ffmpeg 版本：%s\n' "${FFVER:-未知}"
printf '主版本：%s ｜ 编码器：libx264=%s libmp3lame=%s libopus=%s libvorbis=%s\n' \
  "$FFMAJOR" \
  "$(has_encoder libx264 && echo yes || echo no)" \
  "$(has_encoder libmp3lame && echo yes || echo no)" \
  "$(has_encoder libopus && echo yes || echo no)" \
  "$(has_encoder libvorbis && echo yes || echo no)"

section "① 快速剪：沿用源容器 + 只映射首条视频/音频（1.1.0 的修法）"
if need_fixture with-sub.mkv; then
  expect_ok "mkv+字幕 -> mkv" -y -ss 0.500 -i "$FX/with-sub.mkv" -t 2 \
    -c copy -map 0:v:0? -map 0:a:0? "$TMP/a.mkv"
fi
if need_fixture opus.mkv; then
  expect_ok "mkv+opus -> mkv" -y -i "$FX/opus.mkv" -t 2 \
    -c copy -map 0:v:0? -map 0:a:0? "$TMP/b.mkv"
fi
if need_fixture plain.wav; then
  expect_ok "wav -> wav" -y -i "$FX/plain.wav" -t 2 \
    -c copy -map 0:v:0? -map 0:a:0? "$TMP/c.wav"
fi
if need_fixture plain.mp4; then
  expect_ok "mp4 -> mp4" -y -i "$FX/plain.mp4" -t 2 \
    -c copy -map 0:v:0? -map 0:a:0? "$TMP/d.mp4"
fi

section "② 反例：1.0.3 的写法（版本相关，按实际能力判定）"
if need_fixture with-sub.mkv; then
  # ffmpeg 6.x 的 mp4 muxer 仍不接受 subrip 流复制；个别构建/版本允许时算环境差异
  expect_fail_if_unsupported "mkv+字幕 用 -map 0 塞进 .mp4" \
    "mp4 muxer 接受该字幕流" \
    -y -i "$FX/with-sub.mkv" -t 2 -c copy -map 0 "$TMP/e.mp4"
fi
if need_fixture plain.wav; then
  expect_fail_if_unsupported "wav 用 -map 0 塞进 .mp4" \
    "mp4 muxer 接受 PCM 流" \
    -y -i "$FX/plain.wav" -t 2 -c copy -map 0 "$TMP/f.mp4"
  expect_fail_if_unsupported "wav 转 mp3 塞进 .m4a（ipod muxer 不收 mp3）" \
    "ipod muxer 接受 mp3" \
    -y -i "$FX/plain.wav" -t 2 -c:a libmp3lame "$TMP/g.m4a"
fi

section "③ 精确剪：重编码进 mp4"
if need_fixture with-sub.mkv; then
  expect_ok_with_encoder libx264 "mkv -> mp4" -y -ss 0.500 -i "$FX/with-sub.mkv" -t 2 \
    -c:v libx264 -preset veryfast -crf 20 -pix_fmt yuv420p -c:a aac -b:a 192k \
    -movflags +faststart "$TMP/h.mp4"
fi

section "④ 抽音频"
if need_fixture plain.mp4; then
  expect_ok "mp4 -> m4a（copy）" -y -i "$FX/plain.mp4" -vn -c:a copy "$TMP/i.m4a"
fi
if need_fixture plain.wav; then
  expect_ok_with_encoder aac "wav -> m4a（转码）" -y -i "$FX/plain.wav" -vn -c:a aac -b:a 192k "$TMP/j.m4a"
  expect_ok_with_encoder libmp3lame "wav -> mp3" -y -i "$FX/plain.wav" -vn -c:a libmp3lame -b:a 192k "$TMP/k.mp3"
fi

section "⑤ 波形解码（8kHz 单声道 PCM）"
if need_fixture long-30s.mp3; then
  expect_ok "pcm 解码" -y -i "$FX/long-30s.mp3" -vn -ac 1 -ar 8000 -f s16le "$TMP/l.raw"
fi

section "⑥ 拼接导出（atrim + concat）"
if need_fixture plain.mp4; then
  FILTER="[0:a]atrim=start=0.000:end=1.000,asetpts=PTS-STARTPTS[a0];[0:a]atrim=start=2.000:end=3.000,asetpts=PTS-STARTPTS[a1];[a0][a1]concat=n=2:v=0:a=1[out]"
  expect_ok_with_encoder aac "两段拼接" -y -i "$FX/plain.mp4" -filter_complex "$FILTER" -map "[out]" -vn \
    -c:a aac -b:a 192k "$TMP/m.m4a"
fi

printf '\n通过 %d 项，失败 %d 项，跳过 %d 项（跳过都是环境差异，已打印原因）\n' "$pass" "$fail" "$skip"
[ "$fail" -eq 0 ]

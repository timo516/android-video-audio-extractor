"""从视频/音频里提取音频轨。

核心思路：能 copy 就 copy。
-c:a copy 是字节级搬运，不解码不编码 —— 秒出、音质和源文件一模一样。
只有目标格式和源编码不兼容时（比如源是 AAC 你要 MP3），才真正转码。
"""

from __future__ import annotations

from pathlib import Path
from typing import Callable, List, Optional, Tuple

from . import config
from . import ffmpeg_tool as ft
from .media_info import probe
from .utils import arg_path, format_time, resolve_range, safe_name, unique_path

ProgressFn = Optional[Callable[[float, float], None]]

# 支持的目标格式白名单。不在这个集合里的格式一律报错 ——
# 以前 build_args 用 _ENCODERS.get(fmt, ["-c:a", "copy"]) 兜底，
# 传个 "xyz" 就会走音频流复制，产出一个扩展名和真实编码不匹配的文件。
SUPPORTED_FORMATS = ("m4a", "mp3", "aac", "flac", "wav", "opus", "ogg")

# 目标格式 -> 导出文件里允许出现的音频编码（用于导出后校验）
_TARGET_CODECS = {
    "m4a": {"aac", "alac"},
    "mp3": {"mp3"},
    "aac": {"aac"},
    "flac": {"flac"},
    "wav": {"pcm_s16le", "pcm_s24le", "pcm_s32le", "pcm_f32le", "pcm_s16be",
            "pcm_s24be", "pcm_s32be", "pcm_u8"},
    "opus": {"opus"},
    "ogg": {"vorbis", "opus"},
}

# 目标格式 -> 期望的 ffprobe container_name 片段
_TARGET_CONTAINERS = {
    "m4a": ("mp4", "mov"),
    "mp3": ("mp3",),
    "aac": ("aac", "adts"),
    "flac": ("flac",),
    "wav": ("wav",),
    "opus": ("ogg", "opus"),
    "ogg": ("ogg",),
}

# 目标格式 -> (是否可直接 copy, 需要的源编码)
_COPY_OK = {
    "m4a": {"aac", "alac"},
    "mp3": {"mp3"},
    "opus": {"opus"},
    "ogg": {"vorbis"},
    "flac": {"flac"},
    "wav": {"pcm_s16le", "pcm_s24le", "pcm_s32le", "pcm_f32le"},
}

_ENCODERS = {
    "mp3": ["-c:a", "libmp3lame"],
    "aac": ["-c:a", "aac"],
    "m4a": ["-c:a", "aac"],          # 源不是 AAC 时，转成 AAC 塞进 m4a
    "flac": ["-c:a", "flac"],
    "opus": ["-c:a", "libopus"],
    "wav": ["-c:a", "pcm_s16le"],
    "ogg": ["-c:a", "libvorbis"],
}


def default_ext_for(codec: str) -> str:
    return config.COPY_CONTAINER.get(codec, ".mka")


def normalize_format(fmt) -> str:
    """校验目标格式，返回小写规范名；不支持的直接报错。"""
    f = str(fmt or "").strip().lower().lstrip(".")
    if f not in SUPPORTED_FORMATS:
        raise ValueError(
            f"不支持的音频格式：{fmt}（支持：{' / '.join(SUPPORTED_FORMATS)}）"
        )
    return f


def verify_output(dst: Path, fmt: str) -> None:
    """核对导出文件的真实容器和编码，扩展名必须和内容对得上。

    probe 拿不到任何信息时（没有 ffprobe、兜底解析也没匹配上）不算失败 ——
    文件非空这一条已经由调用方检查过，这里只抓「确实是别的格式」这种硬错。
    """
    try:
        info = probe(dst)
    except Exception:
        return
    if not info.audio:
        return

    codec = info.audio[0].codec
    allowed = _TARGET_CODECS.get(fmt)
    if allowed and codec not in allowed:
        raise ft.FFmpegError(
            f"导出文件的编码不对：要的是 {fmt}（{'/'.join(sorted(allowed))}），"
            f"实际是 {codec}。已删除这个文件，避免留下扩展名骗人的结果"
        )

    container = (info.container or "").lower()
    if container:
        expect = _TARGET_CONTAINERS.get(fmt, ())
        if expect and not any(e in container for e in expect):
            raise ft.FFmpegError(
                f"导出文件的容器不对：要的是 {fmt}，实际是 {info.container}。已删除这个文件"
            )


def build_args(
    src: Path,
    dst: Path,
    fmt: str,
    bitrate: str = config.DEFAULT_MP3_BITRATE,
    start: float = 0.0,
    end: Optional[float] = None,
    src_codec: str = "",
) -> Tuple[List[str], bool]:
    """拼出 ffmpeg 参数，并返回是否走了无损 copy。

    src_codec 由调用方传入（它已经 probe 过了）。以前这里自己又 probe 一次，
    同一文件跑两遍 ffprobe，批量处理时纯属浪费。

    fmt 必须是 SUPPORTED_FORMATS 之一，否则抛 ValueError；编码器按格式查表，
    不再有「查不到就 copy」这种会把扩展名写错的兜底。
    """
    fmt = normalize_format(fmt)
    lossless = fmt in _COPY_OK and src_codec in _COPY_OK.get(fmt, set())

    args = [ft.ffmpeg(), "-hide_banner", "-y"]
    if start and start > 0:
        args += ["-ss", f"{start:.3f}"]
    args += ["-i", arg_path(src), "-vn"]                 # -vn 扔掉所有画面
    if end is not None and end > start:
        args += ["-t", f"{end - start:.3f}"]

    if lossless:
        args += ["-c:a", "copy"]
    else:
        args += _ENCODERS[fmt]
        if fmt in ("mp3", "aac", "m4a", "opus", "ogg"):
            args += ["-b:a", str(bitrate)]

    args += ["-map_metadata", "0", arg_path(dst)]
    return args, lossless


def extract_audio(
    src,
    out_dir=None,
    fmt: str = config.DEFAULT_AUDIO_FORMAT,
    bitrate: str = config.DEFAULT_MP3_BITRATE,
    filename: Optional[str] = None,
    start=None,
    end=None,
    on_progress: ProgressFn = None,
    overwrite: bool = False,
) -> Path:
    """抽音频，返回输出文件路径。

    fmt: m4a / mp3 / aac / flac / wav / opus / ogg
    start/end: 只导出这一段（可选）
    """
    fmt = normalize_format(fmt)

    src = Path(src)
    out_dir = Path(out_dir or config.DEFAULT_OUTPUT_DIR)
    out_dir.mkdir(parents=True, exist_ok=True)

    info = probe(src)
    if not info.has_audio:
        raise ValueError(f"{src.name} 里没有音轨，抽不了")

    # 时间区间一次性校验：负数 / NaN / Infinity / 非法格式 / 超时长 / 起点≥终点
    s, e = resolve_range(start if start is not None else 0, end, info.duration)

    # 决定后缀：无损 copy 时用源编码的真实容器，避免出现「假 m4a」
    src_codec = info.audio[0].codec
    if fmt in _COPY_OK and src_codec in _COPY_OK.get(fmt, set()):
        suffix = default_ext_for(src_codec)
    else:
        suffix = "." + fmt

    base = safe_name(filename) if filename else safe_name(src.stem)
    if s > 0 or e is not None:
        base += f"_{format_time(s).replace(':', '-')}"
    dst = out_dir / (base + suffix)
    if not overwrite:
        dst = unique_path(dst)

    args, lossless = build_args(src, dst, fmt, bitrate, s, e, src_codec)

    total = (e - s) if e is not None else ((info.duration - s) if info.duration else 0)
    if on_progress:
        on_progress(0, total)
    ft.run_with_progress(args, total, on_progress)

    if not dst.exists() or dst.stat().st_size == 0:
        raise ft.FFmpegError("输出文件为空，可能源音轨有问题")
    try:
        verify_output(dst, fmt)
    except ft.FFmpegError:
        # 扩展名和内容对不上的半成品不能留给用户
        try:
            dst.unlink()
        except OSError:
            pass
        raise
    return dst

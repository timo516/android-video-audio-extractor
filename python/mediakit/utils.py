"""通用小工具：时间格式互转、文件大小、文件名清洗。"""

from pathlib import Path
import math
import re

_INVALID = re.compile(r'[\\/:*?"<>|\x00-\x1f]')

# 单个时间段的合法写法：整数或小数，不含符号/指数/空白
_TIME_PART = re.compile(r"^\d+(?:\.\d+)?$")


def _finite_seconds(value: float, raw) -> float:
    """时间必须是有限、非负的实数。NaN/Infinity/负数一律拒绝。"""
    if not math.isfinite(value):
        raise ValueError(f"时间必须是有限的数字：{raw}")
    if value < 0:
        raise ValueError(f"时间不能是负数：{raw}")
    return value


def parse_time(text) -> float:
    """把 '90' / '1:30' / '00:01:30.500' 统一解析成秒。

    也接受纯数字（秒，可带小数）和 '90s' 这种带单位写法。1.2.0 起严格校验：
    - 负数、NaN、Infinity 直接报错（以前会带着 -5 / nan 一路走到 ffmpeg）
    - 空串、非数字、超过三段、分/秒 ≥ 60、非末段带小数，全部报错
    - None 表示「没给」，仍返回 0.0（调用方用它表达「从头开始」）
    """
    if text is None:
        return 0.0
    if isinstance(text, bool):
        # bool 是 int 的子类，True 会被当成 1 秒，属于误用
        raise ValueError(f"时间格式看不懂：{text}")
    if isinstance(text, (int, float)):
        return _finite_seconds(float(text), text)

    s = str(text).strip()
    if not s:
        raise ValueError("时间不能为空")

    # 允许 90s / 90.5s 这种写法
    if s.lower().endswith("s") and ":" not in s:
        s = s[:-1].strip()

    parts = s.split(":")
    if len(parts) > 3:
        raise ValueError(f"时间格式看不懂：{text}（最多 时:分:秒）")

    total = 0.0
    last = len(parts) - 1
    for i, p in enumerate(parts):
        p = p.strip()
        if not _TIME_PART.match(p):
            raise ValueError(f"时间格式看不懂：{text}")
        v = float(p)
        if i > 0 and v >= 60:
            raise ValueError(f"时间格式看不懂：{text}（分、秒必须小于 60）")
        if i < last and v != int(v):
            raise ValueError(f"时间格式看不懂：{text}（除最后一段外必须是整数）")
        total = total * 60 + v
    return _finite_seconds(total, text)


def resolve_range(start, end, duration: float = 0.0):
    """校验并归一化一个时间区间，返回 (start, end)；end 为 None 表示到结尾。

    规则（非法输入直接抛 ValueError，绝不继续去拼 ffmpeg 命令）：
    - start / end 必须是有限非负数字
    - 已知时长时，start、end 都不得超出时长
    - start 必须小于 end

    duration <= 0 表示时长未知，此时只做前两条能做的检查。
    """
    s = parse_time(start)
    e = parse_time(end) if end is not None else None

    if duration and duration > 0:
        if s >= duration:
            raise ValueError(f"开始时间 {format_time(s)} 超出了文件总长 {format_time(duration)}")
        if e is not None and e > duration:
            raise ValueError(
                f"结束时间 {format_time(e)} 超出了文件总长 {format_time(duration)}"
            )

    if e is None and duration and duration > 0:
        e = duration
    if e is not None and e <= s:
        raise ValueError("结束时间必须大于开始时间")
    return s, e


def format_time(seconds: float) -> str:
    """秒 -> '01:23:45.6' 或 '03:45.6'"""
    if seconds is None:
        return "00:00.0"
    seconds = float(seconds)
    if not math.isfinite(seconds) or seconds < 0:
        return "00:00.0"
    h = int(seconds // 3600)
    m = int((seconds % 3600) // 60)
    s = seconds % 60
    if h:
        return f"{h:02d}:{m:02d}:{s:04.1f}"
    return f"{m:02d}:{s:04.1f}"


def human_size(num_bytes) -> str:
    n = float(num_bytes or 0)
    for unit in ("B", "KB", "MB", "GB", "TB"):
        if n < 1024 or unit == "TB":
            return f"{n:.1f}{unit}" if unit != "B" else f"{int(n)}B"
        n /= 1024
    return f"{n:.1f}TB"


def arg_path(p) -> str:
    """路径转成不会被 ffmpeg 误当成选项的写法。

    ffmpeg 不认 `--`，一个以 `-` 开头的相对路径会被解析成未知选项。
    build_args 里所有输入/输出路径都要过这里。
    """
    s = str(p)
    return "./" + s if s.startswith("-") else s


def safe_name(name: str, max_len: int = 120) -> str:
    """清洗成合法的文件名（去掉路径分隔符和系统保留字符）。"""
    name = _INVALID.sub("_", str(name)).strip().strip(".")
    return (name or "output")[:max_len]


def unique_path(path: Path) -> Path:
    """若文件已存在，自动加 (1) (2) 后缀，绝不覆盖。"""
    path = Path(path)
    if not path.exists():
        return path
    stem, suffix, parent = path.stem, path.suffix, path.parent
    i = 1
    while True:
        candidate = parent / f"{stem} ({i}){suffix}"
        if not candidate.exists():
            return candidate
        i += 1

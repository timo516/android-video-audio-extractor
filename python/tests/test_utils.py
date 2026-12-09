"""纯函数单测：不碰 ffmpeg、不碰网络。

    cd python && python3 -m unittest discover -s tests -v
"""

import tempfile
import unittest
from pathlib import Path

from mediakit.utils import (
    arg_path,
    format_time,
    human_size,
    parse_time,
    resolve_range,
    safe_name,
    unique_path,
)


class ParseTimeTest(unittest.TestCase):
    def test_plain_seconds(self):
        self.assertEqual(parse_time("90"), 90.0)
        self.assertEqual(parse_time(90), 90.0)
        self.assertEqual(parse_time("90.5"), 90.5)

    def test_mm_ss(self):
        self.assertEqual(parse_time("1:30"), 90.0)
        self.assertEqual(parse_time("00:01:30.500"), 90.5)

    def test_seconds_suffix(self):
        self.assertEqual(parse_time("90s"), 90.0)

    def test_trailing_colon_raises(self):
        # 1.2.0 起 "1:" 不再被当成 60 秒：缺一段就是非法格式
        with self.assertRaises(ValueError):
            parse_time("1:")

    def test_none_is_zero_but_empty_string_raises(self):
        self.assertEqual(parse_time(None), 0.0)
        with self.assertRaises(ValueError):
            parse_time("")
        with self.assertRaises(ValueError):
            parse_time("   ")

    def test_garbage_raises(self):
        with self.assertRaises(ValueError):
            parse_time("abc")
        with self.assertRaises(ValueError):
            parse_time("1:2:3:4")

    def test_negative_raises(self):
        for v in ("-1", -1, -0.5, "-0:30"):
            with self.assertRaises(ValueError, msg=f"应当拒绝负数：{v!r}"):
                parse_time(v)

    def test_nan_and_infinity_raise(self):
        for v in (float("nan"), float("inf"), float("-inf"), "nan", "inf", "Infinity"):
            with self.assertRaises(ValueError, msg=f"应当拒绝 {v!r}"):
                parse_time(v)

    def test_sixty_and_above_in_minute_second_raise(self):
        for v in ("1:70", "0:90", "1:2:99"):
            with self.assertRaises(ValueError, msg=f"应当拒绝 {v!r}"):
                parse_time(v)

    def test_fraction_only_in_last_segment(self):
        with self.assertRaises(ValueError):
            parse_time("1.5:30")
        self.assertEqual(parse_time("1:30.5"), 90.5)

    def test_bool_raises(self):
        with self.assertRaises(ValueError):
            parse_time(True)


class ResolveRangeTest(unittest.TestCase):
    def test_end_defaults_to_duration(self):
        self.assertEqual(resolve_range(0, None, 60.0), (0.0, 60.0))

    def test_normal_range(self):
        self.assertEqual(resolve_range("1:00", "1:30", 120.0), (60.0, 90.0))

    def test_start_beyond_duration_raises(self):
        with self.assertRaises(ValueError):
            resolve_range(70, None, 60.0)

    def test_end_beyond_duration_raises(self):
        # 1.2.0 起不再「宽容掐到结尾」：超时长直接报错，由用户改
        with self.assertRaises(ValueError):
            resolve_range(0, 90, 60.0)

    def test_start_must_be_less_than_end(self):
        with self.assertRaises(ValueError):
            resolve_range(30, 30, 60.0)
        with self.assertRaises(ValueError):
            resolve_range(40, 30, 60.0)

    def test_negative_start_raises(self):
        with self.assertRaises(ValueError):
            resolve_range(-1, 10, 60.0)

    def test_nan_raises(self):
        with self.assertRaises(ValueError):
            resolve_range(float("nan"), 10, 60.0)
        with self.assertRaises(ValueError):
            resolve_range(0, float("inf"), 60.0)

    def test_unknown_duration_still_checks_order(self):
        self.assertEqual(resolve_range(5, None, 0.0), (5.0, None))
        with self.assertRaises(ValueError):
            resolve_range(5, 4, 0.0)


class ArgPathTest(unittest.TestCase):
    def test_dash_prefixed_path_is_neutralized(self):
        self.assertEqual(arg_path("-x.mp4"), "./-x.mp4")
        self.assertEqual(arg_path(Path("a.mp4")), "a.mp4")
        self.assertEqual(arg_path(Path("/tmp/-a.mp4")), "/tmp/-a.mp4")


class FormatTest(unittest.TestCase):
    def test_format_time(self):
        self.assertEqual(format_time(90.5), "01:30.5")
        self.assertEqual(format_time(3661.0), "01:01:01.0")
        self.assertEqual(format_time(-1), "00:00.0")

    def test_human_size(self):
        self.assertEqual(human_size(0), "0B")
        self.assertEqual(human_size(1024), "1.0KB")
        self.assertEqual(human_size(1536), "1.5KB")


class NameTest(unittest.TestCase):
    def test_safe_name_strips_path_chars(self):
        self.assertEqual(safe_name("a/b:c?.mp4"), "a_b_c_.mp4")

    def test_safe_name_never_empty(self):
        self.assertEqual(safe_name("..."), "output")

    def test_safe_name_truncates(self):
        self.assertEqual(len(safe_name("a" * 300, max_len=20)), 20)


class UniquePathTest(unittest.TestCase):
    def test_adds_counter(self):
        with tempfile.TemporaryDirectory() as d:
            p = Path(d) / "a.mp4"
            self.assertEqual(unique_path(p), p)
            p.write_text("x")
            self.assertEqual(unique_path(p).name, "a (1).mp4")

    def test_keeps_extension(self):
        with tempfile.TemporaryDirectory() as d:
            p = Path(d) / "a.b.mkv"
            p.write_text("x")
            n = unique_path(p)
            self.assertEqual(n.suffix, ".mkv")
            self.assertEqual(n.name, "a.b (1).mkv")


if __name__ == "__main__":
    unittest.main()

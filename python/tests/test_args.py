"""参数拼装单测：只拼字符串，不真跑 ffmpeg（所以能在任何机器上跑）。

回归的是"能 copy 就 copy"这条主线和 1.0.3 里那几个 ffmpeg 坑
（-avoid_negative_ts、音频 copy 的 -ss 位置）。
"""

import os
import sys
import unittest
from pathlib import Path

from mediakit import ffmpeg_tool as _ft                              # noqa: E402
from mediakit.clip import build_args as clip_args                     # noqa: E402
from mediakit.extract import build_args as extract_args              # noqa: E402

# build_args 里会拿 ft.ffmpeg() 当 args[0]，这里指到一个一定存在的可执行文件上，
# 免得测试依赖"机器上装了 ffmpeg"。
# 注意只在模块测试期间生效：以前用模块级 setdefault 会把 FFMPEG_BIN 泄漏给
# tests/test_media_integration.py，那个文件里的真实 ffmpeg 调用会变成「跑了一次 python」，
# 表现是「输出文件为空」。
_PREV_FFMPEG_BIN = None


def setUpModule():
    global _PREV_FFMPEG_BIN
    _PREV_FFMPEG_BIN = os.environ.get("FFMPEG_BIN")
    os.environ["FFMPEG_BIN"] = sys.executable
    _ft._ff = None


def tearDownModule():
    if _PREV_FFMPEG_BIN is None:
        os.environ.pop("FFMPEG_BIN", None)
    else:
        os.environ["FFMPEG_BIN"] = _PREV_FFMPEG_BIN
    _ft._ff = None


class ExtractArgsTest(unittest.TestCase):
    def test_lossless_copy_when_codec_matches(self):
        args, lossless = extract_args(Path("a.mp4"), Path("o.m4a"), "m4a", src_codec="aac")
        self.assertTrue(lossless)
        self.assertIn("copy", args)

    def test_transcode_when_codec_mismatch(self):
        args, lossless = extract_args(Path("a.mp4"), Path("o.mp3"), "mp3", src_codec="aac")
        self.assertFalse(lossless)
        self.assertIn("libmp3lame", args)
        self.assertIn("192k", args)

    def test_video_track_is_always_dropped(self):
        args, _ = extract_args(Path("a.mp4"), Path("o.m4a"), "m4a", src_codec="aac")
        self.assertIn("-vn", args)

    def test_time_window(self):
        args, _ = extract_args(
            Path("a.mp4"), Path("o.m4a"), "m4a", start=10.0, end=20.0, src_codec="aac"
        )
        self.assertEqual(args[args.index("-ss") + 1], "10.000")
        self.assertEqual(args[args.index("-t") + 1], "10.000")

    def test_unsupported_format_raises(self):
        # 1.2.0 起不再「查不到编码器就 copy」——那会产出扩展名和内容不一致的文件
        with self.assertRaises(ValueError):
            extract_args(Path("a.mp4"), Path("o.xyz"), "xyz", src_codec="aac")
        with self.assertRaises(ValueError):
            extract_args(Path("a.mp4"), Path("o.mp3"), "", src_codec="aac")

    def test_every_supported_format_has_an_encoder(self):
        # 白名单里的每个格式都必须映射到编码器参数，不允许落到 copy
        for fmt in ("m4a", "mp3", "aac", "flac", "wav", "opus", "ogg"):
            args, _ = extract_args(Path("a.mp4"), Path(f"o.{fmt}"), fmt, src_codec="")
            self.assertIn("-c:a", args, msg=fmt)
            self.assertNotIn("copy", args, msg=fmt)

    def test_dash_prefixed_paths_are_neutralized(self):
        args, _ = extract_args(Path("-a.mp4"), Path("-o.mp3"), "mp3", src_codec="aac")
        self.assertIn("./-a.mp4", args)
        self.assertIn("./-o.mp3", args)


class ClipArgsTest(unittest.TestCase):
    def test_copy_mode_maps_all_tracks(self):
        args = clip_args(Path("a.mkv"), Path("o.mkv"), 1.0, 2.0, copy_mode=True, audio_only=False)
        self.assertIn("copy", args)
        self.assertIn("-map", args)

    def test_no_avoid_negative_ts(self):
        # 加了它会让 mp4 的 edit list 保留原始偏移，剪出来时长报错，这是实测过的坑
        args = clip_args(Path("a.mp4"), Path("o.mp4"), 1.0, 2.0, copy_mode=True, audio_only=False)
        self.assertNotIn("-avoid_negative_ts", args)

    def test_audio_copy_seeks_after_input(self):
        # 音频 copy + 输入定位会让开头多出编码器延迟，必须把 -ss 放到 -i 后面
        args = clip_args(Path("a.mp4"), Path("o.m4a"), 1.0, 2.0, copy_mode=True, audio_only=True)
        self.assertLess(args.index("-i"), args.index("-ss"))

    def test_precise_mode_re_encodes(self):
        args = clip_args(Path("a.mp4"), Path("o.mp4"), 0.0, 3.0, copy_mode=False, audio_only=False)
        self.assertIn("libx264", args)
        self.assertIn("+faststart", args)
        self.assertNotIn("copy", args)


if __name__ == "__main__":
    unittest.main()

"""真实 ffmpeg 集成测试：时间区间校验、格式白名单、导出文件格式核对。

跟 test_utils / test_args 不同，这里真的会解码、编码，所以没装 ffmpeg 的机器自动跳过。

    cd python && python3 -m unittest discover -s tests -v
"""

import os
import shutil
import subprocess
import tempfile
import unittest
from pathlib import Path

from mediakit import ffmpeg_tool as ft
from mediakit.clip import clip
from mediakit.extract import extract_audio, verify_output
from mediakit.media_info import probe

HAVE_FFMPEG = shutil.which("ffmpeg") is not None and shutil.which("ffprobe") is not None


def _make(src: Path, args) -> None:
    subprocess.run(
        ["ffmpeg", "-hide_banner", "-loglevel", "error", "-y"] + list(args) + [str(src)],
        check=True,
    )


@unittest.skipUnless(HAVE_FFMPEG, "机器上没有 ffmpeg / ffprobe")
class MediaIntegrationTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.tmp = tempfile.TemporaryDirectory()
        cls.dir = Path(cls.tmp.name)
        cls.wav = cls.dir / "tone.wav"
        cls.mp4 = cls.dir / "tone.mp4"
        _make(cls.wav, ["-f", "lavfi", "-i", "sine=d=3", "-c:a", "pcm_s16le"])
        _make(cls.mp4, [
            "-f", "lavfi", "-i", "testsrc=d=3:s=160x120:r=10",
            "-f", "lavfi", "-i", "sine=d=3",
            "-c:v", "libx264", "-preset", "ultrafast", "-pix_fmt", "yuv420p",
            "-c:a", "aac", "-shortest",
        ])
        cls.out = cls.dir / "out"
        cls.out.mkdir()
        cls.prev_out = os.environ.get("MEDIAKIT_OUT")
        os.environ["MEDIAKIT_OUT"] = str(cls.out)

    @classmethod
    def tearDownClass(cls):
        if cls.prev_out is None:
            os.environ.pop("MEDIAKIT_OUT", None)
        else:
            os.environ["MEDIAKIT_OUT"] = cls.prev_out
        cls.tmp.cleanup()

    def test_probe_reads_duration(self):
        info = probe(self.mp4)
        self.assertTrue(info.has_audio)
        self.assertGreater(info.duration, 2.5)

    def test_extract_wav_to_mp3_matches_extension(self):
        dst = extract_audio(self.wav, out_dir=self.out, fmt="mp3", filename="w2m")
        info = probe(dst)
        self.assertEqual(dst.suffix, ".mp3")
        self.assertEqual(info.audio[0].codec, "mp3")
        self.assertIn("mp3", info.container)

    def test_extract_mp4_to_m4a_is_lossless_copy(self):
        dst = extract_audio(self.mp4, out_dir=self.out, fmt="m4a", filename="m2a")
        info = probe(dst)
        self.assertEqual(info.audio[0].codec, "aac")
        self.assertEqual(dst.suffix, ".m4a")

    def test_extract_unsupported_format_raises_before_running_ffmpeg(self):
        with self.assertRaises(ValueError):
            extract_audio(self.wav, out_dir=self.out, fmt="xyz", filename="bad")
        self.assertFalse((self.out / "bad.xyz").exists())

    def test_extract_negative_start_raises(self):
        with self.assertRaises(ValueError):
            extract_audio(self.wav, out_dir=self.out, fmt="mp3", start=-1, filename="neg")

    def test_extract_end_beyond_duration_raises(self):
        with self.assertRaises(ValueError):
            extract_audio(self.wav, out_dir=self.out, fmt="mp3", start=0, end=99, filename="over")

    def test_extract_nan_start_raises(self):
        with self.assertRaises(ValueError):
            extract_audio(self.wav, out_dir=self.out, fmt="mp3", start=float("nan"), filename="nan")

    def test_extract_window(self):
        dst = extract_audio(self.wav, out_dir=self.out, fmt="mp3",
                            start=1.0, end=2.0, filename="win")
        info = probe(dst)
        self.assertAlmostEqual(info.duration, 1.0, delta=0.25)

    def test_clip_rejects_start_at_or_after_end(self):
        with self.assertRaises(ValueError):
            clip(self.mp4, out_dir=self.out, start=2, end=2)

    def test_clip_rejects_start_beyond_duration(self):
        with self.assertRaises(ValueError):
            clip(self.mp4, out_dir=self.out, start=99)

    def test_clip_rejects_end_beyond_duration(self):
        with self.assertRaises(ValueError):
            clip(self.mp4, out_dir=self.out, start=0, end=99)

    def test_clip_rejects_nan(self):
        with self.assertRaises(ValueError):
            clip(self.mp4, out_dir=self.out, start=0, end=float("inf"))

    def test_clip_copy_mode_produces_playable_output(self):
        dst = clip(self.mp4, out_dir=self.out, start=0.5, end=1.5,
                   copy_mode=True, filename="cut")
        info = probe(dst)
        self.assertGreater(info.duration, 0)
        self.assertEqual(dst.suffix, ".mp4")

    def test_verify_output_catches_extension_lie(self):
        # 把 mp3 直接改名成 .m4a：扩展名和真实编码对不上，必须被抓出来
        real_mp3 = extract_audio(self.wav, out_dir=self.out, fmt="mp3", filename="lie-src")
        lie = self.out / "lie.m4a"
        shutil.copyfile(real_mp3, lie)
        with self.assertRaises(ft.FFmpegError):
            verify_output(lie, "m4a")

    def test_verify_output_accepts_correct_file(self):
        ok = extract_audio(self.wav, out_dir=self.out, fmt="flac", filename="ok")
        verify_output(ok, "flac")  # 不抛异常即通过


if __name__ == "__main__":
    unittest.main()

"""run_with_progress 的超时看门狗回归。

背景：1.1.0 声称"补了超时"，但超时只挂在 finally 的 proc.wait(timeout) 上 ——
真卡死时 stdout 永远不 EOF，for 循环出不来，finally 根本执行不到，参数是死代码。
这里用一个"卡住不吐输出"的假 ffmpeg 验证：到点必须被 kill 掉并抛超时异常。

    python3 -m unittest discover -s tests -v
"""

import sys
import time
import unittest

from mediakit.ffmpeg_tool import FFmpegError, run_with_progress, watchdog_seconds


class WatchdogSecondsTest(unittest.TestCase):
    """口径必须和 Android 端 Ffmpeg.run 一致：4×时长+120s，夹在 180..21600。"""

    def test_scales_with_duration(self):
        self.assertEqual(watchdog_seconds(60), 360)          # 4*60+120
        self.assertEqual(watchdog_seconds(10), 180)          # 4*10+120=160 → 下限 180

    def test_clamped(self):
        self.assertEqual(watchdog_seconds(0.1), 180)         # 下限
        self.assertEqual(watchdog_seconds(10 ** 6), 21600)   # 上限 6 小时

    def test_unknown_duration_fallback(self):
        # 时长未知（probe 失败）给 30 分钟，不是以前的 5 分钟
        self.assertEqual(watchdog_seconds(0), 1800)
        self.assertEqual(watchdog_seconds(None), 1800)


class TimeoutKillTest(unittest.TestCase):
    def test_hanging_process_is_killed(self):
        # 假 ffmpeg：启动后 sleep 60s、不往 stdout 写任何东西 —— 复现"真卡死"。
        # -progress pipe:1 等追加参数会被 python 当成脚本参数收下，不影响 sleep。
        args = [
            sys.executable,
            "-c",
            "import time; time.sleep(60)",
            "-progress", "pipe:1", "-nostats", "-loglevel", "error",
        ]
        t0 = time.monotonic()
        with self.assertRaises(FFmpegError) as cm:
            run_with_progress(args, total_seconds=10, timeout=1.5)
        elapsed = time.monotonic() - t0
        self.assertIn("超时", str(cm.exception))
        # 必须在超时点附近被杀掉，而不是睡满 60 秒
        self.assertLess(elapsed, 10, f"看门狗没起作用，等了 {elapsed:.1f}s")


if __name__ == "__main__":
    unittest.main()

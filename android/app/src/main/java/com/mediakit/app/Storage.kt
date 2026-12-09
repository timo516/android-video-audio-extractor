package com.mediakit.app

import android.content.Context
import android.os.StatFs
import java.io.File

/** 磁盘相关：空间预检、临时工作目录。 */
object Storage {

    /** 留一点余量，别把盘刚好写满（写满后系统级异常很难看） */
    private const val HEADROOM = 50L * 1024 * 1024

    /**
     * 写之前先看空间。源文件大小拿不到（返回 0）时跳过检查。
     * @throws IllegalStateException 空间不够，消息可以直接给用户看
     */
    fun requireFree(dir: File, needBytes: Long) {
        if (needBytes <= 0L) return
        val free = try {
            StatFs(dir.absolutePath).availableBytes
        } catch (_: Throwable) {
            return
        }
        if (free < needBytes + HEADROOM) {
            throw IllegalStateException(
                "空间不够：这次需要约 ${Fmt.humanSize(needBytes)}（含临时文件余量 " +
                    "${Fmt.humanSize(HEADROOM)}），可用只有 ${Fmt.humanSize(free)}。清点空间再试。"
            )
        }
    }

    /**
     * 波形解码出来的 PCM 体积。
     *
     * 参数固定是 decodeToPcm 里的 8kHz / 16bit / 单声道：
     * 8000 × 2 字节 = 16000 字节/秒 ≈ 57.6MB/小时。
     * 以前导入前只按「源文件大小 + 50MB」估，小时的音频源才十几 MB，
     * PCM 却有 57MB，检查放行后写到一半才 ENOSPC。
     */
    fun pcmBytes(durationMs: Long): Long {
        if (durationMs <= 0L) return 0L
        return durationMs * 16L
    }

    /** 视频抽出音轨后的 m4a 体积（AAC 192kbps = 24000 字节/秒），用于预留空间 */
    fun aacBytes(durationMs: Long): Long {
        if (durationMs <= 0L) return 0L
        return durationMs * 24L
    }

    /**
     * 剪辑器的临时工作目录。
     * 用 cacheDir 而不是 filesDir：filesDir 系统永远不清，用户也看不见，
     * 导入一个大视频就能把内部存储塞满，而且只能靠卸载 App 清掉。
     */
    fun workDir(ctx: Context): File {
        val d = File(ctx.cacheDir, "audio_work")
        if (!d.exists() && !d.mkdirs()) throw IllegalStateException("无法创建临时目录")
        return d
    }

    fun clearWorkDir(ctx: Context) {
        try {
            File(ctx.cacheDir, "audio_work").deleteRecursively()
        } catch (_: Throwable) {
        }
    }
}

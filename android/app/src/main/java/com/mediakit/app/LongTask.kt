package com.mediakit.app

import android.app.Activity
import android.view.WindowManager
import android.widget.Toast

/**
 * 长任务保障。
 *
 * 1.0.3 只有「提示 + 屏幕常亮」，代价是用户切后台后进程随时可能被当缓存回收，
 * 跑了几分钟的活回来只剩半截文件。1.1.0 起改成：
 *   1) 前台服务（[WorkService]）—— 切后台/锁屏也不回收；
 *   2) FLAG_KEEP_SCREEN_ON —— 屏幕不会自己熄灭（熄屏是后台冻结最常见的起点）；
 *   3) 开跑前一条明确提示。
 */
object LongTask {

    /** 预计处理时长 ≥ 60 秒算长任务 */
    const val THRESHOLD_MS = 60_000L

    /** 素材 ≥ 150MB 也按长任务处理（复制、解码本身就要一会儿） */
    const val THRESHOLD_BYTES = 150L * 1024 * 1024

    fun isLong(ms: Long): Boolean = ms >= THRESHOLD_MS

    fun isLongBytes(bytes: Long): Boolean = bytes >= THRESHOLD_BYTES

    /**
     * 开长任务保护。
     *
     * @param onResult 真实结果回调（主线程）：只有 ok=true 才是真的开了。
     *                 调用方必须按这个结果写状态文案，不许一律报「后台保护已开启」。
     */
    fun start(
        activity: Activity,
        title: String = "处理中",
        onResult: ((Boolean, String?) -> Unit)? = null
    ) {
        try {
            activity.window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        } catch (_: Throwable) {
        }
        WorkService.start(activity.applicationContext, title) { ok, err ->
            val text = if (ok) {
                "⏳ 长任务：后台保护已开启，切走也不会被系统中断（别手动划掉本应用）"
            } else {
                "⚠️ 后台保护没能开启" + (if (err.isNullOrBlank()) "" else "：$err") +
                    "。请保持本页在前台"
            }
            try {
                Toast.makeText(activity.applicationContext, text, Toast.LENGTH_LONG).show()
            } catch (_: Throwable) {
            }
            onResult?.invoke(ok, err)
        }
    }

    /** 任务结束（成功或失败都调），撤掉常亮和前台服务 */
    fun stop(activity: Activity) {
        try {
            activity.window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        } catch (_: Throwable) {
        }
        WorkService.stop(activity.applicationContext)
    }
}

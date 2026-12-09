package com.mediakit.app

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import java.util.ArrayDeque

/**
 * 长任务期间的前台服务。
 *
 * 只解决一件事：用户切到后台/锁屏时，进程别被系统当缓存进程回收掉。
 * 不做这件事的代价是——跑了四分钟的精确剪，回来发现输出只剩半截。
 *
 * 1.2.0 起 [start] 不再吞掉异常：启动失败会通过回调把真实结果交回调用方，
 * 界面据此决定说「后台保护已开启」还是「没能开启，请保持前台」。
 * 以前 catch 掉异常只留一句 UI 提示，服务其实没起来，界面照样报「已开后台保护」。
 *
 * 注意：Android 13+ 没给 POST_NOTIFICATIONS 的话这条通知可能不显示，
 * 但服务本身照跑（系统会在"正在运行的应用"里列出来），所以故意不申请那个权限。
 */
class WorkService : Service() {

    companion object {
        private const val CHANNEL = "work"
        private const val NOTIF_ID = 1
        const val EXTRA_TITLE = "title"

        /**
         * 每次 start 登记一个回调，onStartCommand 里 startForeground 成功/失败时回调。
         * 用队列而不是单个变量：连续两次 start（导入刚结束又点导出）时两边都能拿到结果。
         */
        private val pending = ArrayDeque<(Boolean, String?) -> Unit>()

        /**
         * 请求启动前台服务。
         *
         * @param onResult 回调 (是否真的起来了, 失败原因)。同步返回 false 表示
         *                 连启动请求都没发出去，回调已经在此之前触发过。
         */
        fun start(ctx: Context, title: String, onResult: (Boolean, String?) -> Unit): Boolean {
            val i = Intent(ctx, WorkService::class.java).putExtra(EXTRA_TITLE, title)
            synchronized(pending) {
                if (pending.size >= 8) pending.pollFirst()   // 异常堆积的兜底，正常不会到 8
                pending.addLast(onResult)
            }
            return try {
                if (Build.VERSION.SDK_INT >= 26) ctx.startForegroundService(i) else ctx.startService(i)
                true
            } catch (t: Throwable) {
                // API 31+ 从后台启动 FGS 会直接抛 ForegroundServiceStartNotAllowedException；
                // 服务被禁用、通知权限被拒也可能走到这里 —— 这次后台保护确实没开起来
                val cb = synchronized(pending) { pending.pollLast() }
                cb?.invoke(false, t.message ?: t.javaClass.simpleName)
                false
            }
        }

        fun stop(ctx: Context) {
            try {
                ctx.stopService(Intent(ctx, WorkService::class.java))
            } catch (_: Throwable) {
            }
        }

        private fun takeCallback(): ((Boolean, String?) -> Unit)? =
            synchronized(pending) { pending.pollFirst() }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val cb = takeCallback()
        val title = intent?.getStringExtra(EXTRA_TITLE) ?: "处理中"
        return try {
            startForegroundCompat(title)
            cb?.invoke(true, null)
            START_NOT_STICKY
        } catch (t: Throwable) {
            // startForeground 本身就失败（类型不允许、通知被系统拒绝等）：
            // 如实回报，并立刻把自己停掉，别留一个假的前台服务
            cb?.invoke(false, t.message ?: t.javaClass.simpleName)
            stopSelf(startId)
            START_NOT_STICKY
        }
    }

    private fun startForegroundCompat(title: String) {
        val nm = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= 26 && nm.getNotificationChannel(CHANNEL) == null) {
            nm.createNotificationChannel(
                NotificationChannel(CHANNEL, "处理任务", NotificationManager.IMPORTANCE_LOW)
            )
        }
        val builder = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(this, CHANNEL)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(this)
        }
        val n = builder
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle(title)
            .setContentText("处理中，请保持本页在前台")
            .setOngoing(true)
            .build()
        if (Build.VERSION.SDK_INT >= 29) {
            // 显式带上 manifest 里声明的类型：API 34 起不带类型会直接抛异常
            startForeground(NOTIF_ID, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        } else {
            startForeground(NOTIF_ID, n)
        }
    }

    override fun onDestroy() {
        // 服务结束（任务完成 / 用户停掉）：清掉没等到结果的回调，
        // 免得下一次 start 拿到一个早已过期的回调
        synchronized(pending) { pending.clear() }
        super.onDestroy()
    }
}

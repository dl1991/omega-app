package com.omega.app.features

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import java.io.File

/**
 * 闹钟到点发通知。POST_NOTIFICATIONS 运行时权限由 UI 申请，
 * 这里只负责 notify，权限没给时静默失败（try-catch），不崩。
 *
 * 注册闹钟请走 [schedule]（与 [BootReceiver] 开机重注册共用同一套
 * PendingIntent 身份，避免重复响），并把一行 `id|atMillis|title`
 * 追加进 filesDir/omega-home/schedules.txt（title 里不能有 `|` 和换行）。
 */
class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val title = intent?.getStringExtra(EXTRA_TITLE)?.takeIf { it.isNotBlank() }
            ?: "提醒时间到"
        val id = intent?.getStringExtra(EXTRA_ID).orEmpty()
        try {
            val manager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            ensureChannel(manager)
            val launch = context.packageManager
                .getLaunchIntentForPackage(context.packageName)
                ?.apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP }
            val contentIntent = launch?.let {
                PendingIntent.getActivity(
                    context, requestCodeOf(id), it,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
            }
            val notification = Notification.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle("Omega 提醒")
                .setContentText(title)
                .setStyle(Notification.BigTextStyle().bigText(title))
                .setCategory(Notification.CATEGORY_REMINDER)
                .setAutoCancel(true)
                .apply { contentIntent?.let { setContentIntent(it) } }
                .build()
            // 同 id 覆盖旧通知；无 id 时用时间戳避免互相覆盖。
            val notifyId = if (id.isNotBlank()) requestCodeOf(id)
            else (System.currentTimeMillis() % Int.MAX_VALUE).toInt()
            manager.notify(notifyId, notification)
        } catch (_: Exception) {
            // 没通知权限（Android 13+ 未授权）等情况：静默，不崩接收器。
        }
    }

    companion object {
        const val CHANNEL_ID = "omega"
        const val EXTRA_TITLE = "title"
        const val EXTRA_ID = "id"
        const val ACTION_ALARM = "com.omega.app.action.ALARM"

        internal fun ensureChannel(manager: NotificationManager) {
            if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                manager.createNotificationChannel(
                    NotificationChannel(
                        CHANNEL_ID, "Omega 提醒", NotificationManager.IMPORTANCE_HIGH
                    ).apply { description = "Omega 定时提醒" }
                )
            }
        }

        internal fun requestCodeOf(id: String): Int =
            id.toIntOrNull() ?: id.hashCode()

        private fun pendingIntent(context: Context, id: String, title: String): PendingIntent {
            val intent = Intent(context, AlarmReceiver::class.java).apply {
                action = ACTION_ALARM
                // data 参与 PendingIntent 身份区分，extras 不参与。
                data = Uri.parse("omega://alarm/${Uri.encode(id)}")
                putExtra(EXTRA_ID, id)
                putExtra(EXTRA_TITLE, title)
            }
            return PendingIntent.getBroadcast(
                context, requestCodeOf(id), intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }

        /**
         * 注册一个闹钟。能精确就精确（Android 12+ 需已授予精确闹钟权限，
         * 否则自动降级为非精确的 setAndAllowWhileIdle，不抛异常）。
         * 返回 false 表示时间已过或注册失败。
         */
        fun schedule(context: Context, id: String, atMillis: Long, title: String): Boolean {
            if (atMillis <= System.currentTimeMillis()) return false
            return try {
                val alarms =
                    context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
                val pi = pendingIntent(context, id, title)
                val canExact = Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
                    alarms.canScheduleExactAlarms()
                if (canExact) {
                    alarms.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP, atMillis, pi
                    )
                } else {
                    alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, atMillis, pi)
                }
                true
            } catch (_: Exception) {
                false
            }
        }

        /** 取消一个已注册闹钟（title 不影响身份，传空即可）。 */
        fun cancel(context: Context, id: String) {
            try {
                val alarms =
                    context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
                alarms.cancel(pendingIntent(context, id, ""))
            } catch (_: Exception) {
                // 取消失败无事可做。
            }
        }
    }
}

/**
 * 开机重注册：读 filesDir/omega-home/schedules.txt，
 * 每行 `id|atMillis|title`（title 无 `|`），只重注册未来时间的。
 * 过期行跳过、不改文件（清理交给写文件的一方，避免竞态）。
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action != Intent.ACTION_BOOT_COMPLETED &&
            action != Intent.ACTION_MY_PACKAGE_REPLACED &&
            action != "android.intent.action.QUICKBOOT_POWERON"
        ) return
        try {
            val home = File(context.filesDir, "omega-home")
            // 开机恢复主动引擎保活（开关开着才起）
            try {
                if (ProactiveStore(home).config().enabled) OmegaForegroundService.start(context)
            } catch (e: Exception) {}
            val file = File(home, "schedules.txt")
            if (!file.isFile) return
            val now = System.currentTimeMillis()
            file.readLines(Charsets.UTF_8).forEach { line ->
                val parts = line.trim().split("|", limit = 3)
                if (parts.size < 3) return@forEach
                val id = parts[0].trim()
                val atMillis = parts[1].trim().toLongOrNull() ?: return@forEach
                val title = parts[2].trim()
                if (id.isEmpty() || atMillis <= now) return@forEach
                AlarmReceiver.schedule(context, id, atMillis, title)
            }
        } catch (_: Exception) {
            // 文件损坏/无权限时静默，绝不让开机广播崩。
        }
    }
}

package com.omegabot.next.voice

// 【新增】息屏保活辅助：开机提醒 + ColorOS/OPPO 后台设置直达 + 电池优化豁免检测。
// ColorOS 的“应用耗电管理 / 自启动 / 睡眠待机优化”没有公开 API，只能引导用户手动开；
// 下面的 Intent 在 ColorOS 13~15 上按顺序尝试，全失败时退回系统“应用详情”页 —— 都是公开跳转，不越权。

import android.annotation.SuppressLint
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.PowerManager
import android.provider.Settings
import androidx.core.app.NotificationCompat
import com.omegabot.next.R

object VoiceKeepAlive {

    fun isIgnoringBatteryOptimizations(ctx: Context): Boolean =
        (ctx.getSystemService(Context.POWER_SERVICE) as PowerManager).isIgnoringBatteryOptimizations(ctx.packageName)

    @SuppressLint("BatteryLife")   // 语音唤醒属于“需要持续后台运行”的核心功能，符合豁免场景
    fun requestIgnoreBatteryOptimizations(ctx: Context) {
        ctx.startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:${ctx.packageName}"))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    /** ColorOS 后台设置候选页（按顺序尝试）。 */
    private val COLOROS_TARGETS = listOf(
        ComponentName("com.oplus.battery", "com.oplus.powermanager.fuelgaue.PowerUsageModelActivity"),
        ComponentName("com.coloros.oppoguardelf", "com.coloros.powermanager.fuelgaue.PowerUsageModelActivity"),
        ComponentName("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity"),
        ComponentName("com.oplus.safecenter", "com.oplus.safecenter.startupapp.StartupAppListActivity"),
    )

    fun openOemBackgroundSettings(ctx: Context): Boolean {
        for (cn in COLOROS_TARGETS) {
            val i = Intent().setComponent(cn).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            if (runCatching { ctx.startActivity(i); true }.getOrDefault(false)) return true
        }
        ctx.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${ctx.packageName}"))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        return false
    }

    val isOppoFamily: Boolean get() = android.os.Build.MANUFACTURER.lowercase().let { it.contains("oppo") || it.contains("oneplus") || it.contains("realme") }

    /** 开机/后台被拉起时不能开麦（Android 14+ 限制）→ 只发一条“点一下恢复”的通知。 */
    fun postResumeHint(ctx: Context) {
        OmegaVoiceService.ensureChannel(ctx)
        val open = ctx.packageManager.getLaunchIntentForPackage(ctx.packageName)?.putExtra(EXTRA_RESUME_VOICE, true)
        val pi = PendingIntent.getActivity(ctx, 3, open, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val n = NotificationCompat.Builder(ctx, OmegaVoiceService.CHANNEL)
            .setSmallIcon(R.drawable.ic_omega_voice_line)
            .setContentTitle("Omega 语音唤醒已暂停")
            .setContentText("系统重启后需要点一下恢复“小欧小欧/皖皖”唤醒")
            .setContentIntent(pi).setAutoCancel(true).setSilent(true).build()
        (ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).notify(OmegaVoiceService.NOTIF_ID + 1, n)
    }

    const val EXTRA_RESUME_VOICE = "omega.resume_voice"
}

package com.omegabot.next.voice

// 【新增】语音前台服务：息屏唤醒监听不断。
//
// 前台服务类型：microphone | mediaPlayback（Manifest 见 next/src/main/AndroidManifest.xml）。
//  • Android 14+：microphone 类型属于 “while-in-use” 权限，必须在 App 处于前台时 startForeground，
//    之后息屏/切后台仍可持续录音。开机自启（BOOT_COMPLETED）不能直接拉起 microphone 前台服务 ——
//    这是系统硬限制，不是 bug。处理：开机只发一条低打扰通知“点一下恢复语音唤醒”，点击进 App 即恢复。
//  • PARTIAL_WAKE_LOCK：只在“唤醒待机已开启”期间持有；息屏时 CPU 不睡，AudioRecord 不被挂起。
//    不加 timeout 会被 Play 政策/ColorOS 标“异常耗电”，所以每 10 分钟续一次（acquire(10min)）。
//  • 被杀恢复：onStartCommand 返回 START_STICKY；进程重建后若用户开关=开 且 App 在前台才重启采集，
//    后台被重建时只恢复通知、不开麦（避免 14+ 抛 ForegroundServiceStartNotAllowedException）。
//  • 不注册任何 VoiceInteractionService / RecognitionService / TextToSpeechService，不申请 ROLE_ASSISTANT。

import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.omegabot.next.R
import com.omegabot.next.voice.models.ModelStore
import kotlinx.coroutines.launch

class OmegaVoiceService : LifecycleService() {

    private var controller: DuplexVoiceController? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private val handler = Handler(Looper.getMainLooper())
    private val renewWake = object : Runnable {
        override fun run() { wakeLock?.acquire(WAKE_RENEW_MS); handler.postDelayed(this, WAKE_RENEW_MS - 30_000) }
    }

    override fun onCreate() {
        super.onCreate()
        ensureChannel(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        super.onStartCommand(intent, flags, startId)
        when (intent?.action) {
            ACTION_STOP -> { shutdown(); return START_NOT_STICKY }
            ACTION_TALK -> { controller?.talkNow(); return START_STICKY }
        }
        val type = if (Build.VERSION.SDK_INT >= 30)
            ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE or ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK else 0
        try {
            ServiceCompat.startForeground(this, NOTIF_ID, buildNotif("语音唤醒待机中 · 说“小欧小欧”或“皖皖”"), type)
        } catch (t: Throwable) {
            // Android 14+ 后台被拉起：不允许 microphone 前台服务 → 降级为提醒通知，等用户点开
            VoiceKeepAlive.postResumeHint(this); stopSelf(); return START_NOT_STICKY
        }
        if (controller == null) startPipeline()
        return START_STICKY
    }

    private fun startPipeline() {
        val c = DuplexVoiceController(applicationContext, SherpaEngines(applicationContext, ModelStore(applicationContext)), VoiceBrainRegistry.brain)
        val missing = c.prepare()
        if (missing != null) { updateNotif(missing); VoiceBrainRegistry.lastProblem = missing; return }
        controller = c
        VoiceBrainRegistry.controller = c
        acquireWake()
        c.enable()
        lifecycleScope.launch {
            c.ui.collect { ui ->
                updateNotif(when (ui.phase) {
                    DuplexPhase.STANDBY -> "语音唤醒待机中 · 说“小欧小欧”或“皖皖”"
                    DuplexPhase.LISTENING -> "在听… ${ui.partial}".trimEnd()
                    DuplexPhase.THINKING -> "思考中…"
                    DuplexPhase.SPEAKING -> "播报中 · 直接说话即可打断"
                    DuplexPhase.YIELDED -> ui.note ?: "麦克风被其他应用占用，已让出"
                    DuplexPhase.OFF -> "语音已关闭"
                })
            }
        }
    }

    private fun acquireWake() {
        if (wakeLock != null) return
        val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
        wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, VoiceConfig.STANDBY_WAKELOCK_TAG).apply { setReferenceCounted(false) }
        renewWake.run()
    }

    private fun shutdown() {
        handler.removeCallbacks(renewWake)
        wakeLock?.let { if (it.isHeld) it.release() }; wakeLock = null
        controller?.release(); controller = null; VoiceBrainRegistry.controller = null
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onDestroy() { shutdown(); super.onDestroy() }

    private fun buildNotif(text: String): Notification {
        val open = packageManager.getLaunchIntentForPackage(packageName)
        val pi = PendingIntent.getActivity(this, 0, open, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val stop = PendingIntent.getService(this, 1, Intent(this, OmegaVoiceService::class.java).setAction(ACTION_STOP), PendingIntent.FLAG_IMMUTABLE)
        val talk = PendingIntent.getService(this, 2, Intent(this, OmegaVoiceService::class.java).setAction(ACTION_TALK), PendingIntent.FLAG_IMMUTABLE)
        return NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(R.drawable.ic_omega_voice_line)
            .setContentTitle("Omega 语音")
            .setContentText(text)
            .setOngoing(true).setSilent(true)
            .setCategory(NotificationCompat.CATEGORY_SERVICE)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .setContentIntent(pi)
            .addAction(0, "说话", talk)
            .addAction(0, "关闭语音", stop)
            .build()
    }

    private fun updateNotif(text: String) =
        (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).notify(NOTIF_ID, buildNotif(text))

    companion object {
        const val CHANNEL = "omega_voice"
        const val NOTIF_ID = 0x0E6A
        const val ACTION_STOP = "com.omegabot.next.voice.STOP"
        const val ACTION_TALK = "com.omegabot.next.voice.TALK"
        private const val WAKE_RENEW_MS = 10 * 60_000L

        fun ensureChannel(ctx: Context) {
            val nm = ctx.getSystemService(NotificationManager::class.java)
            if (nm.getNotificationChannel(CHANNEL) == null)
                nm.createNotificationChannel(NotificationChannel(CHANNEL, "语音唤醒", NotificationManager.IMPORTANCE_LOW).apply {
                    setShowBadge(false); setSound(null, null)
                })
        }

        /** 只能在 App 前台（Activity 可见）时调用 —— 宿主“语音唤醒”开关 / 进入 App 时调用。 */
        fun start(ctx: Context) = androidx.core.content.ContextCompat.startForegroundService(ctx, Intent(ctx, OmegaVoiceService::class.java))
        fun stop(ctx: Context) = ctx.startService(Intent(ctx, OmegaVoiceService::class.java).setAction(ACTION_STOP))
    }
}

/** 宿主在 Application.onCreate 注入 brain（见 hooks H-VOICE-2）。 */
object VoiceBrainRegistry {
    @Volatile var brain: VoiceBrain = VoiceBrain { "语音大脑未接入：请在宿主 Application 里设置 VoiceBrainRegistry.brain" }
    @Volatile var controller: DuplexVoiceController? = null
    @Volatile var lastProblem: String? = null
}

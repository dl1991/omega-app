package com.omegabot.next.voice.models

// 【新增】模型下载跑在 WorkManager（被杀/重启自动续），前台 dataSync 通知显示进度。
// 约束：联网；默认 UNMETERED（流量下需用户在语音页点“用流量下载”→ enqueue(metered = true)）。
// 下载完成 → 发广播给 OmegaVoiceService 自动重建引擎（patched52 “下载完成自动迁移引擎”）。

import android.content.Context
import android.content.pm.ServiceInfo
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.*
import com.omegabot.next.R
import com.omegabot.next.voice.OmegaVoiceService

class ModelDownloadWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {

    override suspend fun doWork(): Result {
        val store = ModelStore(applicationContext)
        var failed: String? = null
        for ((i, spec) in ModelCatalog.ALL.withIndex()) {
            store.ensure(spec) { p ->
                val text = when (p) {
                    is ModelProgress.Downloading -> "${spec.title} ${p.pct}%"
                    ModelProgress.Verifying -> "${spec.title} 校验中"
                    ModelProgress.Extracting -> "${spec.title} 解包中"
                    ModelProgress.Ready -> "${spec.title} 就绪"
                    is ModelProgress.Failed -> { failed = p.reason; "${spec.title} 失败：${p.reason}" }
                }
                setProgressAsync(workDataOf("index" to i, "text" to text))
                runCatching { setForegroundAsync(info(text)) }
            }
            if (failed != null) return if (runAttemptCount < 5) Result.retry() else Result.failure(workDataOf("reason" to failed))
        }
        applicationContext.sendBroadcast(android.content.Intent(ACTION_MODELS_READY).setPackage(applicationContext.packageName))
        return Result.success()
    }

    override suspend fun getForegroundInfo(): ForegroundInfo = info("准备下载语音模型")

    private fun info(text: String): ForegroundInfo {
        OmegaVoiceService.ensureChannel(applicationContext)
        val n = NotificationCompat.Builder(applicationContext, OmegaVoiceService.CHANNEL)
            .setSmallIcon(R.drawable.ic_omega_voice_line).setContentTitle("下载语音模型").setContentText(text)
            .setOngoing(true).setSilent(true).build()
        return if (Build.VERSION.SDK_INT >= 29) ForegroundInfo(NOTIF, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC) else ForegroundInfo(NOTIF, n)
    }

    companion object {
        const val UNIQUE = "omega-voice-models"
        const val ACTION_MODELS_READY = "com.omegabot.next.voice.MODELS_READY"
        private const val NOTIF = 0x0E6C

        fun enqueue(ctx: Context, allowMetered: Boolean = false) {
            val req = OneTimeWorkRequestBuilder<ModelDownloadWorker>()
                .setConstraints(Constraints.Builder()
                    .setRequiredNetworkType(if (allowMetered) NetworkType.CONNECTED else NetworkType.UNMETERED)
                    .setRequiresStorageNotLow(true).build())
                .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, WorkRequest.MIN_BACKOFF_MILLIS, java.util.concurrent.TimeUnit.MILLISECONDS)
                .setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST)
                .build()
            WorkManager.getInstance(ctx).enqueueUniqueWork(UNIQUE, ExistingWorkPolicy.KEEP, req)
        }
    }
}

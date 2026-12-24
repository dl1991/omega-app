package com.omegabot.next.connect

// 【新增】探活策略：
//  • 后台：WorkManager 周期任务 30min（联网约束），逐号 probe，失效的号自动重登。
//  • 前台：App 回到前台（ProcessLifecycleOwner ON_START）→ 超过 10min 未验证的号立即补验。
//  • 手动：列表下拉 / 管理弹窗“立即验证”。
//  • 退避：同一号连续 Transient 失败，下次间隔 ×2（上限 4h），避免服务端故障时狂刷。
// 宿主在 Application.onCreate 设置 ConnectRegistry.broker / ledger（H-CONN-2）。

import android.content.Context
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.work.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

object ConnectRegistry {
    @Volatile var ledger: AccountLedger? = null
    @Volatile var broker: TokenBroker? = null
}

class ProbeWorker(ctx: Context, p: WorkerParameters) : CoroutineWorker(ctx, p) {
    override suspend fun doWork(): Result {
        val ledger = ConnectRegistry.ledger ?: return Result.retry()
        val broker = ConnectRegistry.broker ?: return Result.retry()
        val now = System.currentTimeMillis()
        for (a in ledger.accounts()) {
            val s = ledger.session(a.id)
            if (s.state == ConnState.LEDGER_ONLY || s.state == ConnState.FAILED) continue   // 没连过 / 等人处理的不打扰
            if (now - s.lastProbeAt < backoff(s)) continue
            runCatching { broker.probe(a) }
        }
        return Result.success()
    }

    private fun backoff(s: SessionInfo): Long =
        if (s.failReason != null && s.state != ConnState.EXPIRED) minOf(ConnPolicy.PROBE_INTERVAL_MS * 2, 4 * 3_600_000L)
        else ConnPolicy.PROBE_INTERVAL_MS - 60_000L
}

object ProbeScheduler {
    private const val UNIQUE = "omega-connect-probe"
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun install(ctx: Context) {
        val req = PeriodicWorkRequestBuilder<ProbeWorker>(ConnPolicy.PROBE_INTERVAL_MS, TimeUnit.MILLISECONDS)
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 5, TimeUnit.MINUTES)
            .build()
        WorkManager.getInstance(ctx).enqueueUniquePeriodicWork(UNIQUE, ExistingPeriodicWorkPolicy.KEEP, req)
        ProcessLifecycleOwner.get().lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onStart(owner: LifecycleOwner) { probeStale() }
        })
    }

    fun probeStale() = scope.launch {
        val ledger = ConnectRegistry.ledger ?: return@launch
        val broker = ConnectRegistry.broker ?: return@launch
        val now = System.currentTimeMillis()
        ledger.accounts().filter {
            val s = ledger.session(it.id)
            s.state != ConnState.LEDGER_ONLY && s.state != ConnState.FAILED && now - s.lastProbeAt > ConnPolicy.FOREGROUND_STALE_MS
        }.forEach { launch { runCatching { broker.probe(it) } } }
    }

    fun probeNow(account: ServiceAccount) = scope.launch { ConnectRegistry.broker?.probe(account) }
}

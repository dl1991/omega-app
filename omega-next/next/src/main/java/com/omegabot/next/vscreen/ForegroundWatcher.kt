package com.omegabot.next.vscreen

// 【新增】前台 App 判定（决定胶囊隐藏/恢复）。
// 主路：宿主 MinisAccessibilityService 的 TYPE_WINDOW_STATE_CHANGED（只看主屏 displayId=0）转发进来
//       → ForegroundWatcher.onWindowChanged(pkg, displayId)。零轮询、零耗电。
// 兜底：无障碍未开时，悬浮层可见期间每 1s 用 UsageStatsManager.queryEvents 取最近 ACTIVITY_RESUMED
//       （PACKAGE_USAGE_STATS 实包已声明）；悬浮层不可见时停止轮询。
// 注意：虚拟屏（displayId≠0）里的 App 切换不能算“用户切走”，否则 agent 一操作就把自己藏了。

import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ForegroundWatcher(private val context: Context) {
    private val _fg = MutableStateFlow(Foreground.OMEGA)
    val fg: StateFlow<Foreground> = _fg
    private val launchers: Set<String> by lazy {
        context.packageManager.queryIntentActivities(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME), 0)
            .map { it.activityInfo.packageName }.toSet()
    }
    private var poll: Job? = null
    @Volatile var a11yActive = false

    private val ignore = setOf("com.android.systemui", "com.oplus.systemui", "com.coloros.smartsidebar")   // 下拉/侧边栏不算切 App

    fun onWindowChanged(pkg: String?, displayId: Int) {
        if (displayId != 0 || pkg == null || pkg in ignore) return
        a11yActive = true
        _fg.value = classify(pkg)
    }

    private fun classify(pkg: String) = when {
        pkg == context.packageName -> Foreground.OMEGA
        pkg in launchers -> Foreground.LAUNCHER
        else -> Foreground.OTHER_APP
    }

    fun startFallbackPolling(scope: CoroutineScope) {
        if (a11yActive || poll?.isActive == true) return
        val usm = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        poll = scope.launch(Dispatchers.Default) {
            while (isActive) {
                val now = System.currentTimeMillis()
                val ev = usm.queryEvents(now - 5_000, now); val e = UsageEvents.Event(); var last: String? = null
                while (ev.hasNextEvent()) { ev.getNextEvent(e); if (e.eventType == UsageEvents.Event.ACTIVITY_RESUMED) last = e.packageName }
                if (last != null && last !in ignore) _fg.value = classify(last)
                delay(1_000)
            }
        }
    }

    fun stopFallbackPolling() { poll?.cancel(); poll = null }
}

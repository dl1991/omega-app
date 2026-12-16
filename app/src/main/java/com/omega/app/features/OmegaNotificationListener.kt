package com.omega.app.features

import android.app.Notification
import android.app.RemoteInput
import android.content.Intent
import android.os.Bundle
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * 通知监听：把最近通知（包名 + 标题 + 正文，脱敏截断后）放进 [recent]，
 * 并保留最近一条可回复通知的 RemoteInput 动作，供 [replyLatest] 直接回复。
 *
 * 使用前主人须在系统设置里给 Omega 开「通知使用权」
 * （Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS），manifest 注册见交付说明。
 * 原文不落盘、不进日志；[recent] 里只有脱敏截断后的单行文本。
 */
class OmegaNotificationListener : NotificationListenerService() {

    /** 最近一条可回复通知的动作；通知被移除时清空。 */
    @Volatile
    private var latestReply: ReplyTarget? = null

    private data class ReplyTarget(
        val key: String,
        val action: Notification.Action,
        val remoteInputs: List<RemoteInput>
    )

    override fun onListenerConnected() {
        super.onListenerConnected()
        instance = this
        // 连接时把当前还挂着的通知补进列表（最新在前）。
        try {
            val active = activeNotifications?.sortedByDescending { it.postTime }.orEmpty()
            // active 已按新到旧排好，顺序追加即保持最新在前。
            active.forEach { sbn -> record(sbn, prepend = false) }
            active.firstOrNull { replyTargetOf(it) != null }?.let { latestReply = replyTargetOf(it) }
        } catch (_: Exception) {
            // 拿不到现存通知不影响后续 onNotificationPosted。
        }
    }

    override fun onListenerDisconnected() {
        if (instance === this) instance = null
        latestReply = null
        super.onListenerDisconnected()
    }

    override fun onDestroy() {
        if (instance === this) instance = null
        latestReply = null
        super.onDestroy()
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        sbn ?: return
        record(sbn, prepend = true)
        replyTargetOf(sbn)?.let { latestReply = it }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        sbn ?: return
        if (latestReply?.key == sbn.key) latestReply = null
    }

    private fun record(sbn: StatusBarNotification, prepend: Boolean) {
        val line = describe(sbn) ?: return
        _recent.update { old ->
            val rest = old.filterNot { it == line }
            (if (prepend) listOf(line) + rest else rest + line).take(MAX_RECENT)
        }
    }

    /** 包名 | 标题 | 正文，脱敏 + 截断 + 压成单行；全空返回 null。 */
    private fun describe(sbn: StatusBarNotification): String? {
        val extras = sbn.notification?.extras ?: return null
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
        val text = sequenceOf(
            extras.getCharSequence(Notification.EXTRA_BIG_TEXT),
            extras.getCharSequence(Notification.EXTRA_TEXT),
            extras.getCharSequenceArray(Notification.EXTRA_TEXT_LINES)
                ?.joinToString(" ") { it.toString() }
        ).firstOrNull { !it.isNullOrBlank() }?.toString().orEmpty()
        if (title.isBlank() && text.isBlank()) return null
        return "${sbn.packageName} | ${scrub(title).take(MAX_TITLE)} | ${scrub(text).take(MAX_TEXT)}"
            .trimEnd(' ', '|')
    }

    private fun replyTargetOf(sbn: StatusBarNotification): ReplyTarget? {
        val actions = sbn.notification?.actions ?: return null
        for (action in actions) {
            val inputs = action.remoteInputs?.filter { it.allowFreeFormInput }.orEmpty()
            if (inputs.isNotEmpty() && action.actionIntent != null) {
                return ReplyTarget(sbn.key, action, inputs)
            }
        }
        return null
    }

    /**
     * 用 RemoteInput 回复最近一条可回复通知。
     * 没有可回复通知、或发送被系统拒绝时返回 false。
     */
    fun replyLatest(text: String): Boolean {
        if (text.isBlank()) return false
        val target = latestReply ?: return false
        return try {
            val results = Bundle().apply {
                target.remoteInputs.forEach { putCharSequence(it.resultKey, text) }
            }
            val intent = Intent().apply {
                RemoteInput.addResultsToIntent(
                    target.remoteInputs.toTypedArray(), this, results
                )
            }
            target.action.actionIntent.send(this, 0, intent)
            true
        } catch (_: Exception) {
            false
        }
    }

    companion object {
        private const val MAX_RECENT = 30
        private const val MAX_TITLE = 80
        private const val MAX_TEXT = 240

        /** 服务实例；未授权/未连接时为 null。 */
        @Volatile
        var instance: OmegaNotificationListener? = null
            private set

        private val _recent = MutableStateFlow<List<String>>(emptyList())

        /**
         * 最近通知，最新在前，每条格式：`包名 | 标题 | 正文`（已脱敏截断）。
         * UI 直接 collect 这个流即可，不依赖服务实例是否存在。
         */
        val recent: StateFlow<List<String>> = _recent.asStateFlow()

        /** 便捷入口：等价于 instance?.replyLatest(text) ?: false。 */
        fun replyLatest(text: String): Boolean = instance?.replyLatest(text) ?: false

        /**
         * 脱敏：邮箱、手机号、6 位以上连续数字（验证码/卡号等）、
         * 带查询串的链接一律打码；空白压成单空格。
         */
        internal fun scrub(raw: String): String {
            var s = raw.replace(Regex("\\s+"), " ").trim()
            s = s.replace(Regex("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}"), "***@***")
            s = s.replace(Regex("https?://\\S+\\?\\S+"), "[链接]")
            s = s.replace(Regex("\\b1[3-9]\\d{9}\\b"), "***********")
            s = s.replace(Regex("\\d{6,}")) { "*".repeat(it.value.length.coerceAtMost(8)) }
            return s
        }
    }
}

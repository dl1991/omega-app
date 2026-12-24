package com.omegabot.next.vscreen

// 【新增】多开编排：状态机 + 悬浮层 + 帧预览 + 前台判定 粘在一起。
// 宿主挂点（H-VD-1..3）：
//   • phone_app 操控闸真正开始在虚拟屏执行时 → onPhoneTaskStarted(displayId, 任务名, 账号分区, frames, png)
//     （聊天/shell/思考 不调用 → 胶囊不出现，规则 R1）
//   • 虚拟屏里前台 App 变化 → onVdAppChanged(displayId, pkg)（取真名）
//   • 宿主 sensitive latch → onSensitive(displayId, true/false)
//   • 任务结束/停止 → onPhoneTaskEnded(displayId)
// 每窗独立任务与账号分区：VWindow.partition 由宿主按任务所用账号传入，WebView/Cookie 走 connect.WebPartition，
//   虚拟屏里的原生 App 账号隔离靠“每窗一个 App 实例 + 系统多用户/双开”（见 docs，系统层能力，App 内无法伪造）。

import android.content.Context
import android.graphics.Bitmap
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.omegabot.next.design.OmegaNextTheme
import com.omegabot.next.vscreen.ui.CapsuleView
import com.omegabot.next.vscreen.ui.ExpandedWindow

class VirtualWindowManager(private val context: Context) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val overlay = OverlayHost(context)
    val watcher = ForegroundWatcher(context)
    private val _board = MutableStateFlow(CapsuleBoard())
    val board: StateFlow<CapsuleBoard> = _board.asStateFlow()
    private val previews = mutableMapOf<Int, FramePreview>()
    val tiers = mutableMapOf<Int, MutableStateFlow<PreviewTier>>()

    /** 接管/收缩回调由宿主提供（接管 = 把该虚拟屏切到主屏手动操作，宿主已有 HandoverActivity）。 */
    var onTakeover: (displayId: Int) -> Unit = {}
    var onStopTask: (displayId: Int) -> Unit = {}

    init {
        scope.launch { watcher.fg.collect { dispatch(CapsuleEvent.ForegroundChanged(it)) } }
    }

    fun onPhoneTaskStarted(displayId: Int, title: String, partition: String, frames: StateFlow<Bitmap?>?, png: (() -> ByteArray?)?) {
        previews[displayId] = FramePreview(frames, png)
        tiers[displayId] = MutableStateFlow(PreviewTier.THUMB)
        dispatch(CapsuleEvent.TaskStarted(VWindow(displayId, title, partition = partition, startedAt = System.currentTimeMillis())))
    }

    fun onVdAppChanged(displayId: Int, pkg: String) {
        val label = runCatching {
            val pm = context.packageManager
            pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString()
        }.getOrDefault(pkg)
        dispatch(CapsuleEvent.TaskUpdated(displayId, label, null))
    }

    fun onSensitive(displayId: Int, on: Boolean) = dispatch(CapsuleEvent.TaskUpdated(displayId, null, on))

    fun onPhoneTaskEnded(displayId: Int) {
        previews.remove(displayId); tiers.remove(displayId)
        dispatch(CapsuleEvent.TaskEnded(displayId))
    }

    fun dispatch(e: CapsuleEvent) {
        val next = CapsuleReducer.reduce(_board.value, e)
        _board.value = next
        render(next)
    }

    private fun render(b: CapsuleBoard) {
        // 帧率档位：展开的那块 LIVE，其余 THUMB；不可见全部 OFF
        val vis = CapsuleReducer.visible(b)
        tiers.forEach { (id, t) ->
            t.value = when {
                !vis -> PreviewTier.OFF
                b.mode == CapsuleMode.EXPANDED && b.focusedId == id -> PreviewTier.LIVE
                else -> PreviewTier.THUMB
            }
        }
        if (!vis) { overlay.hideAll(); watcher.stopFallbackPolling(); return }
        watcher.startFallbackPolling(scope)
        overlay.showCapsule {
            OmegaNextTheme { CapsuleView(board, previews, tiers) { id -> dispatch(CapsuleEvent.UserTapCapsule(id)) } }
        }
        if (b.mode == CapsuleMode.EXPANDED) {
            overlay.showExpanded(onOutside = { dispatch(CapsuleEvent.UserCollapse) }) {
                OmegaNextTheme {
                    ExpandedWindow(board, previews, tiers,
                        onCollapse = { dispatch(CapsuleEvent.UserCollapse) },
                        onSwitch = { dispatch(CapsuleEvent.UserSwitch(it)) },
                        onClose = { onStopTask(it); dispatch(CapsuleEvent.UserClose(it)) },
                        onTakeover = { onTakeover(it); dispatch(CapsuleEvent.UserCollapse) })
                }
            }
        } else overlay.hideExpanded()
    }

    fun release() { overlay.hideAll(); scope.cancel() }
}

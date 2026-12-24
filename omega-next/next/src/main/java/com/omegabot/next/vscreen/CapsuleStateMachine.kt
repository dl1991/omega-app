package com.omegabot.next.vscreen

// 【新增】虚拟窗胶囊状态机（纯 Kotlin，单测 test/CapsuleStateMachineTest.kt）。
// 定死的规则（交Hark详细需求 四）：
//  R1 只有“真操控手机”（phone_app 工具进入执行、虚拟屏有任务）才出现；聊天/shell/思考 永不出现。
//  R2 默认是小胶囊；只有用户点胶囊才展开；任何自动逻辑都不得进入 EXPANDED。
//  R3 用户切到其他 App（非 omega、非桌面）→ 全部隐藏（不挡切换、不抢焦点）。
//  R4 回到 omega/桌面 → 恢复为胶囊，绝不自动展开（哪怕离开前是展开的）。
//  R5 任务结束 → 该窗消失；所有任务结束 → 全部消失。
//  R6 敏感页（支付/密码，宿主 sensitive latch 已有）→ 强制收起为胶囊并打码预览。

enum class CapsuleMode { HIDDEN, CAPSULE, EXPANDED }

enum class Foreground { OMEGA, LAUNCHER, OTHER_APP }

data class VWindow(
    val id: Int,                    // = displayId
    val taskTitle: String,
    val appLabel: String = "",      // 虚拟屏里当前 App 真名（PackageManager 解析）
    val partition: String,          // 账号分区（与 connect.ServiceAccount.partition 同名空间）
    val startedAt: Long,
    val sensitive: Boolean = false,
)

data class CapsuleBoard(
    val windows: List<VWindow> = emptyList(),
    val mode: CapsuleMode = CapsuleMode.HIDDEN,
    val focusedId: Int? = null,     // 展开时显示哪个窗；胶囊上显示窗数
    val fg: Foreground = Foreground.OMEGA,
)

sealed interface CapsuleEvent {
    data class TaskStarted(val w: VWindow) : CapsuleEvent
    data class TaskUpdated(val id: Int, val appLabel: String?, val sensitive: Boolean?) : CapsuleEvent
    data class TaskEnded(val id: Int) : CapsuleEvent
    data class UserTapCapsule(val id: Int?) : CapsuleEvent
    data object UserCollapse : CapsuleEvent
    data class UserClose(val id: Int) : CapsuleEvent
    data class UserSwitch(val id: Int) : CapsuleEvent
    data class ForegroundChanged(val fg: Foreground) : CapsuleEvent
}

object CapsuleReducer {
    fun reduce(b: CapsuleBoard, e: CapsuleEvent): CapsuleBoard {
        val next = when (e) {
            is CapsuleEvent.TaskStarted -> b.copy(windows = b.windows.filterNot { it.id == e.w.id } + e.w,
                mode = if (b.mode == CapsuleMode.HIDDEN) CapsuleMode.CAPSULE else b.mode)          // R1/R2：出现只会是胶囊
            is CapsuleEvent.TaskUpdated -> b.copy(windows = b.windows.map {
                if (it.id == e.id) it.copy(appLabel = e.appLabel ?: it.appLabel, sensitive = e.sensitive ?: it.sensitive) else it })
            is CapsuleEvent.TaskEnded, is CapsuleEvent.UserClose -> {
                val id = if (e is CapsuleEvent.TaskEnded) e.id else (e as CapsuleEvent.UserClose).id
                val rest = b.windows.filterNot { it.id == id }
                b.copy(windows = rest, focusedId = if (b.focusedId == id) rest.lastOrNull()?.id else b.focusedId,
                    mode = if (rest.isEmpty()) CapsuleMode.HIDDEN else b.mode)                      // R5
            }
            is CapsuleEvent.UserTapCapsule -> if (b.windows.isEmpty()) b
                else b.copy(mode = CapsuleMode.EXPANDED, focusedId = e.id ?: b.focusedId ?: b.windows.last().id)  // R2 唯一入口
            CapsuleEvent.UserCollapse -> if (b.mode == CapsuleMode.EXPANDED) b.copy(mode = CapsuleMode.CAPSULE) else b
            is CapsuleEvent.UserSwitch -> if (b.windows.any { it.id == e.id }) b.copy(focusedId = e.id) else b
            is CapsuleEvent.ForegroundChanged -> b.copy(fg = e.fg,
                // R4：回来只恢复胶囊；EXPANDED 在离开时已降级
                mode = if (b.windows.isEmpty()) CapsuleMode.HIDDEN
                       else if (e.fg == Foreground.OTHER_APP) b.mode.let { if (it == CapsuleMode.EXPANDED) CapsuleMode.CAPSULE else it }
                       else if (b.mode == CapsuleMode.HIDDEN) CapsuleMode.CAPSULE else b.mode)
        }
        // R6：当前展开的窗进入敏感页 → 强制收起
        val focused = next.windows.firstOrNull { it.id == next.focusedId }
        return if (next.mode == CapsuleMode.EXPANDED && focused?.sensitive == true) next.copy(mode = CapsuleMode.CAPSULE) else next
    }

    /** 真正要不要把视图挂到 WindowManager 上（R3：其他 App 前台时一律不挂）。 */
    fun visible(b: CapsuleBoard) = b.mode != CapsuleMode.HIDDEN && b.fg != Foreground.OTHER_APP && b.windows.isNotEmpty()
}

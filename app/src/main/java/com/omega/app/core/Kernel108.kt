package com.omega.app.core

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * 内核移植自 omega 1.0.8 源码（com.omegabot.core.OmegaActivityFeed / OmegaEngine / Plan）。
 * 完整度边界：反编译源码可读、真逻辑基本齐，但非原工程；此处按其语义重写为 Kotlin，
 * 不是把反编译 Java 原样塞入。native .so 与混淆类不在此列。
 */
object OmegaActivityFeed {
    enum class State { RUNNING, OK, FAILED, CANCELLED }
    enum class Outcome { OK, ERROR, TIMEOUT, CANCELLED }

    data class Step(
        val id: Long, val sessionId: String, val tool: String, val title: String,
        val startedAt: Long, val endedAt: Long? = null, val state: State = State.RUNNING,
        val appName: String = "", val verify: String = "",
    ) {
        val seconds: Long get() = (((endedAt ?: System.currentTimeMillis()) - startedAt) / 1000).coerceAtLeast(0)
    }

    private const val MAX = 40 // 1.0.8 原值
    private var seq = 0L
    private val _steps = MutableStateFlow<List<Step>>(emptyList())
    val steps: StateFlow<List<Step>> = _steps.asStateFlow()

    /**
     * outcome=null 表示开始；同工具同会话运行中重复事件去重（1.0.8 语义）。
     * appName/verify 可选：过程卡文字三件用，旧调用不传保持兼容；
     * 结束事件带了就写入，重复开始事件带了就补进正在跑的那步。
     */
    @Synchronized
    fun onEvent(
        sid: String, tool: String, title: String, outcome: Outcome? = null,
        appName: String = "", verify: String = "",
    ) {
        val now = System.currentTimeMillis()
        _steps.update { list ->
            if (outcome == null) {
                val last = list.lastOrNull()
                if (last != null && last.state == State.RUNNING && last.tool == tool &&
                    last.sessionId == sid && last.title == title) {
                    if (appName.isBlank() && verify.isBlank()) list
                    else list.dropLast(1) + last.copy(
                        appName = appName.ifBlank { last.appName },
                        verify = verify.ifBlank { last.verify },
                    )
                } else (list + Step(++seq, sid, tool, title, now, appName = appName, verify = verify)).takeLast(MAX)
            } else {
                val idx = list.indexOfLast { it.state == State.RUNNING && it.tool == tool }
                if (idx < 0) list else list.mapIndexed { i, s ->
                    if (i != idx) s else s.copy(
                        endedAt = now,
                        appName = appName.ifBlank { s.appName },
                        verify = verify.ifBlank { s.verify },
                        state = when (outcome) {
                            Outcome.OK -> State.OK
                            Outcome.ERROR, Outcome.TIMEOUT -> State.FAILED
                            Outcome.CANCELLED -> State.CANCELLED
                        },
                    )
                }
            }
        }
    }

    @Synchronized fun closeAll(state: State) {
        val now = System.currentTimeMillis()
        _steps.update { list -> list.map { if (it.state == State.RUNNING) it.copy(endedAt = now, state = state) else it } }
    }

    @Synchronized fun clear() { _steps.value = emptyList() }
}

/** 1.0.8 OmegaEngine.Snapshot 字段移植：状态/自治/运行/模型/今日动作/待办。 */
object OmegaEngine {
    enum class Status(val label: String) { IDLE("待命"), RUNNING("运行中"), PAUSED("已暂停"), FAILED("没跑通") }
    data class Snapshot(
        val status: Status = Status.IDLE, val autonomy: Int = 1, val running: Boolean = false,
        val paused: Boolean = false, val modelOk: Boolean = false, val todayActions: Int = 0,
        val pending: Int = 0, val runningSince: Long? = null, val unread: Int = 0,
        val doing: String = "", val task: String = "",
    )
    private val _state = MutableStateFlow(Snapshot())
    val state: StateFlow<Snapshot> = _state.asStateFlow()
    fun update(f: (Snapshot) -> Snapshot) = _state.update(f)
}

/** 1.0.8 Plan/PlanStep 结构移植。 */
enum class StepStatus { TODO, RUNNING, DONE, FAILED }
data class PlanStep(val title: String, val status: StepStatus = StepStatus.TODO)
data class Plan(val title: String, val steps: List<PlanStep> = emptyList()) {
    val doneCount get() = steps.count { it.status == StepStatus.DONE }
    val progress get() = if (steps.isEmpty()) 0f else doneCount.toFloat() / steps.size
}

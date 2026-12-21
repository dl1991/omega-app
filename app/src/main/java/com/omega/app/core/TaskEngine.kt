package com.omega.app.core

/** 任务闭环：排队、规划、执行、验证、重试、审批、记忆。一次一任务。 */
enum class TaskState { QUEUED, PLANNING, RUNNING, PAUSED, WAITING_APPROVAL, DONE, FAILED, CANCELLED }

data class OmegaTask(
    val id: String,
    val title: String,
    val role: String,
    var state: TaskState = TaskState.QUEUED,
    var result: String = "",
    var retries: Int = 0,
    /** 跟进闭环已试过的换路策略（FollowUpPolicy），按顺序记录，不重复。 */
    val strategiesTried: MutableList<String> = mutableListOf(),
    /** 主人接管中：模型停手，只许读屏/截图（工具闸门）。 */
    var takeover: Boolean = false,
    /** 敏感页暂停：等主人明确确认才恢复，单点胶囊不恢复。 */
    var sensitivePaused: Boolean = false,
    var stateBeforePause: TaskState? = null,
)

class TaskEngine(private val maxRetries: Int = 2) {
    private val queue = ArrayDeque<OmegaTask>()
    val history = mutableListOf<OmegaTask>()

    fun submit(title: String): OmegaTask {
        val task = OmegaTask(
            id = System.currentTimeMillis().toString(36),
            title = title,
            role = OmegaCore.pickRole(title),
            state = if (OmegaCore.isHighRisk(title)) TaskState.WAITING_APPROVAL else TaskState.QUEUED,
        )
        queue.addLast(task)
        return task
    }

    fun next(): OmegaTask? = queue.firstOrNull { it.state == TaskState.QUEUED }

    fun complete(task: OmegaTask, result: String) {
        task.state = TaskState.DONE
        task.takeover = false
        task.sensitivePaused = false
        task.result = result
        queue.remove(task)
        history.add(task)
    }

    /** 失败重试，超限熔断进历史，不拖垮核心。 */
    fun fail(task: OmegaTask, error: String): Boolean {
        task.retries++
        return if (task.retries <= maxRetries) {
            task.state = TaskState.QUEUED
            true
        } else {
            task.state = TaskState.FAILED
            task.takeover = false
            task.sensitivePaused = false
            task.result = error
            queue.remove(task)
            history.add(task)
            false
        }
    }

    fun approve(task: OmegaTask) { task.state = TaskState.QUEUED }
    fun cancel(task: OmegaTask) {
        task.state = TaskState.CANCELLED
        task.takeover = false
        task.sensitivePaused = false
        queue.remove(task)
        history.add(task)
    }

    // ---------- 暂停 / 继续 / 接管 / 交还（虚拟屏三态互锁的任务侧） ----------

    /** 暂停真停：记住暂停前状态，工具闸门随即只许读。已结束的任务不暂停。 */
    fun pause(task: OmegaTask): Boolean {
        if (task.state !in listOf(TaskState.RUNNING, TaskState.PLANNING, TaskState.QUEUED)) return false
        task.stateBeforePause = task.state
        task.state = TaskState.PAUSED
        return true
    }

    /** 继续：只从 PAUSED 恢复；接管/敏感暂停没解除时不许靠 resume 绕过。 */
    fun resume(task: OmegaTask): Boolean {
        if (task.state != TaskState.PAUSED || task.takeover || task.sensitivePaused) return false
        task.state = task.stateBeforePause ?: TaskState.RUNNING
        task.stateBeforePause = null
        return true
    }

    /** 主人接管：等于自动暂停模型，任务停在 PAUSED 等交还。 */
    fun takeover(task: OmegaTask): Boolean {
        if (task.state in listOf(TaskState.DONE, TaskState.FAILED, TaskState.CANCELLED)) return false
        if (task.state != TaskState.PAUSED) {
            task.stateBeforePause = task.state
            task.state = TaskState.PAUSED
        }
        task.takeover = true
        return true
    }

    /** 交还给 Omega：解除接管并恢复运行；调用方须先读屏换新快照再动作。 */
    fun handBack(task: OmegaTask): Boolean {
        if (!task.takeover) return false
        task.takeover = false
        if (!task.sensitivePaused && task.state == TaskState.PAUSED) {
            task.state = task.stateBeforePause ?: TaskState.RUNNING
            task.stateBeforePause = null
        }
        return true
    }

    /** 敏感页命中：暂停并等明确确认（confirmSensitive），resume 绕不过。 */
    fun sensitivePause(task: OmegaTask): Boolean {
        if (task.state in listOf(TaskState.DONE, TaskState.FAILED, TaskState.CANCELLED)) return false
        if (task.state != TaskState.PAUSED) {
            task.stateBeforePause = task.state
            task.state = TaskState.PAUSED
        }
        task.sensitivePaused = true
        return true
    }

    fun confirmSensitive(task: OmegaTask): Boolean {
        if (!task.sensitivePaused) return false
        task.sensitivePaused = false
        if (!task.takeover && task.state == TaskState.PAUSED) {
            task.state = task.stateBeforePause ?: TaskState.RUNNING
            task.stateBeforePause = null
        }
        return true
    }

    // ---------- 工具闸门查询 ----------

    /** 任务状态映射到三态 runState，供 ToolGate 与过程卡共用一套说法。 */
    fun displayRunState(task: OmegaTask): DisplayRunState = when {
        task.sensitivePaused -> DisplayRunState.SENSITIVE_PAUSED
        task.takeover -> DisplayRunState.TAKEOVER
        task.state == TaskState.PAUSED -> DisplayRunState.PAUSED
        task.state == TaskState.RUNNING || task.state == TaskState.PLANNING -> DisplayRunState.RUNNING
        task.state == TaskState.DONE -> DisplayRunState.DONE
        task.state == TaskState.FAILED || task.state == TaskState.CANCELLED -> DisplayRunState.FAILED
        else -> DisplayRunState.IDLE
    }

    /** 工具执行前查：暂停/接管/敏感暂停时模型只许 READ/SCREENSHOT。 */
    fun canModelAct(task: OmegaTask, action: ToolActionKind): Boolean =
        ToolGate.canModelAct(displayRunState(task), action)

    // ---------- 跟进换路记录 ----------

    /** 记录第 attempt 次换路策略并返回它；超出上限返回 null（换路用尽）。 */
    fun recordStrategy(task: OmegaTask, attempt: Int): String? {
        val s = FollowUpPolicy.strategyFor(attempt) ?: return null
        if (s !in task.strategiesTried) task.strategiesTried.add(s)
        return s
    }

    /** 按已试次数取下一条换路策略并记录；用尽返回 null。 */
    fun nextStrategy(task: OmegaTask): String? =
        recordStrategy(task, task.strategiesTried.size + 1)
}

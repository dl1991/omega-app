package com.omega.app.core

/** 任务闭环：排队、规划、执行、验证、重试、审批、记忆。一次一任务。 */
enum class TaskState { QUEUED, PLANNING, RUNNING, WAITING_APPROVAL, DONE, FAILED, CANCELLED }

data class OmegaTask(
    val id: String,
    val title: String,
    val role: String,
    var state: TaskState = TaskState.QUEUED,
    var result: String = "",
    var retries: Int = 0,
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
            task.result = error
            queue.remove(task)
            history.add(task)
            false
        }
    }

    fun approve(task: OmegaTask) { task.state = TaskState.QUEUED }
    fun cancel(task: OmegaTask) {
        task.state = TaskState.CANCELLED
        queue.remove(task)
        history.add(task)
    }
}

package com.omegabot.next.background

// 【新增】后台任务不中断：断点存档 + 被杀恢复 + 进度主动报。
//
// 前台服务类型选择（Android 14/15 规则）：
//  • 长任务（agent 多步执行）→ specialUse（宿主 OmegaProactiveService 已是 specialUse，复用同一服务，
//    PROPERTY_SPECIAL_USE_FGS_SUBTYPE 写“用户发起的长时自动化任务”）。
//    不再用 mediaPlayback 冒充（AgentForegroundService 现状），也不用 dataSync（Android 15 每 24h 上限 6h，长任务会被掐）。
//  • 语音唤醒 → microphone（OmegaVoiceService）；模型下载 → WorkManager dataSync。
//  • WakeLock：只在“有任务在跑且息屏”时持 PARTIAL，带超时并续期；任务空闲立即释放。
// 被杀恢复：每完成一步写 checkpoint（原子写），进程重建时 TaskResumer 扫 RUNNING 的存档：
//  • App 在前台 → 直接恢复执行（从 nextStep 开始，已完成步骤带证据不重做）。
//  • App 在后台 → 用 WorkManager expedited 拉起（不直接起 FGS，避免 14+ 后台启动 FGS 异常），
//    Worker 内 setForeground(specialUse) 后继续跑。
// 合规：所有保活手段都需用户在“后台运行”页主动开启，通知常驻可见、可一键停止。

import android.content.Context
import androidx.work.*
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

enum class TaskRunState { RUNNING, PAUSED, DONE, FAILED }

data class TaskCheckpoint(
    val taskId: String,
    val title: String,
    val state: TaskRunState,
    val stepIndex: Int,                  // 下一步要做的序号
    val steps: List<String>,             // 计划步骤（人话）
    val outputs: List<String>,           // 已产出（文件路径/链接/结论），= “产出几件”的证据
    val blocker: String?,                // 卡在哪
    val updatedAt: Long,
    val partition: String? = null,       // 该任务用的账号分区（多开隔离）
) {
    fun report(): String = buildString {
        append("「$title」")
        append("做到第 ${minOf(stepIndex, steps.size)}/${steps.size} 步")
        steps.getOrNull(stepIndex)?.let { append("，正在：$it") }
        append("；已产出 ${outputs.size} 件")
        val left = steps.size - stepIndex
        if (left > 0) append("；还差 $left 步")
        blocker?.let { append("；卡在：$it") }
        if (state == TaskRunState.DONE) append("。已完成")
    }

    fun toJson(): JSONObject = JSONObject().put("taskId", taskId).put("title", title).put("state", state.name)
        .put("stepIndex", stepIndex).put("steps", JSONArray(steps)).put("outputs", JSONArray(outputs))
        .put("blocker", blocker).put("updatedAt", updatedAt).put("partition", partition)

    companion object {
        fun fromJson(o: JSONObject) = TaskCheckpoint(
            o.getString("taskId"), o.getString("title"), TaskRunState.valueOf(o.getString("state")),
            o.getInt("stepIndex"),
            o.getJSONArray("steps").let { a -> List(a.length()) { a.getString(it) } },
            o.getJSONArray("outputs").let { a -> List(a.length()) { a.getString(it) } },
            o.optString("blocker").takeIf { it.isNotEmpty() && it != "null" },
            o.getLong("updatedAt"), o.optString("partition").takeIf { it.isNotEmpty() && it != "null" })
    }
}

class CheckpointStore(context: Context) {
    private val dir = File(context.filesDir, "task-checkpoints").apply { mkdirs() }

    @Synchronized fun save(c: TaskCheckpoint) {
        val tmp = File(dir, "${c.taskId}.json.tmp"); tmp.writeText(c.toJson().toString())
        tmp.renameTo(File(dir, "${c.taskId}.json"))       // 原子替换：被杀在写一半也不会留下坏档
    }

    fun load(id: String): TaskCheckpoint? = File(dir, "$id.json").takeIf { it.exists() }
        ?.let { runCatching { TaskCheckpoint.fromJson(JSONObject(it.readText())) }.getOrNull() }

    fun running(): List<TaskCheckpoint> = dir.listFiles { f -> f.name.endsWith(".json") }.orEmpty()
        .mapNotNull { runCatching { TaskCheckpoint.fromJson(JSONObject(it.readText())) }.getOrNull() }
        .filter { it.state == TaskRunState.RUNNING }

    fun remove(id: String) { File(dir, "$id.json").delete() }
}

/** 宿主实现：从断点继续执行某任务（接 AgentLoop / OmegaPlanner）。 */
fun interface TaskRunner { suspend fun resume(cp: TaskCheckpoint, ctx: Context) }

object TaskResumeRegistry { @Volatile var runner: TaskRunner? = null }

class TaskResumeWorker(ctx: Context, p: WorkerParameters) : CoroutineWorker(ctx, p) {
    override suspend fun doWork(): Result {
        val id = inputData.getString("taskId") ?: return Result.failure()
        val cp = CheckpointStore(applicationContext).load(id) ?: return Result.success()
        if (cp.state != TaskRunState.RUNNING) return Result.success()
        val runner = TaskResumeRegistry.runner ?: return Result.retry()
        runner.resume(cp, applicationContext)
        return Result.success()
    }

    companion object {
        /** Application.onCreate 调用：把被杀前在跑的任务一个个排回来。 */
        fun resumeAll(ctx: Context) {
            for (cp in CheckpointStore(ctx).running()) {
                val req = OneTimeWorkRequestBuilder<TaskResumeWorker>()
                    .setInputData(workDataOf("taskId" to cp.taskId))
                    .setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST)
                    .build()
                WorkManager.getInstance(ctx).enqueueUniqueWork("resume-${cp.taskId}", ExistingWorkPolicy.KEEP, req)
            }
        }
    }
}

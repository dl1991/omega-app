package com.omegabot.next.team

// 【新增】编排运行时：协调者拆单 → DAG 并行调度 → 依赖等待 → 成员执行（隔离上下文）→ 失败重试/换人 → 汇总。
// 线程：一个房间一个 SupervisorJob；每张进行中的单一个子协程；成员执行走宿主 AgentRunner（现有 AgentLoop，
//       按成员配置不同系统提示词/工具子集/模型）。并行上限 = 空闲成员数（≤4）。
// 与 omega 现有能力配合：
//  • 过程卡：room 状态流 → TeamBoard（谁在干什么/进度/卡点）；单成员时退化为原过程卡。
//  • 虚拟屏：PHONE 类单启动时宿主在 VirtualWindowManager 开一块虚拟屏，partition = 成员+单号，
//            胶囊/多开 chips 上显示成员头像；多个 PHONE 单 = 多窗并行。
//  • 主人确认：成员上报 needsUser → 单进 WAITING_USER，协调者在群里 @主人，主人点了才继续。

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

/** 成员执行结果。 */
sealed interface RunOutcome {
    data class Done(val result: String, val artifacts: List<String> = emptyList()) : RunOutcome
    data class Failed(val reason: String) : RunOutcome
    data class NeedsUser(val question: String) : RunOutcome
}

/** 宿主实现：用成员身份跑一张单。ctx 只含工作单说明 + 依赖产出摘要 + 共享目录路径（上下文隔离）。 */
interface AgentRunner {
    suspend fun run(member: Member, order: WorkOrder, ctx: String, sharedDir: String,
                    onProgress: (step: String, progress: Float) -> Unit, supplements: () -> List<String>): RunOutcome
    /** 协调者调用模型：拆单（返回 JSON 计划）/ 汇总。 */
    suspend fun coordinator(prompt: String): String
}

sealed interface RoomMessage {
    data class FromUser(val text: String) : RoomMessage
    data class FromMember(val memberId: String, val text: String, val orderId: String? = null) : RoomMessage
}

class Orchestrator(private val runner: AgentRunner, private val sharedDir: String, members: List<Member> = DefaultTeam.ALL) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val _room = MutableStateFlow(Room("room-" + System.currentTimeMillis(), members.take(TeamPolicy.MAX_MEMBERS)))
    val room: StateFlow<Room> = _room.asStateFlow()
    private val _messages = MutableStateFlow<List<RoomMessage>>(emptyList())
    val messages: StateFlow<List<RoomMessage>> = _messages.asStateFlow()
    private val jobs = mutableMapOf<String, Job>()
    private val coordinator get() = _room.value.members.first { it.isCoordinator }

    private fun post(m: RoomMessage) { _messages.value = _messages.value + m }
    @Synchronized private fun mutate(f: (Room) -> Room) { _room.value = f(_room.value) }

    fun submit(goal: String) = scope.launch {
        post(RoomMessage.FromUser(goal))
        mutate { it.copy(goal = goal, summary = null) }
        val plan = runCatching { parsePlan(runner.coordinator(planPrompt(goal, _room.value.members))) }.getOrElse {
            post(RoomMessage.FromMember(coordinator.id, "拆单失败：${it.message}，我自己直接做。")); listOf(WorkOrder("o1", goal, goal, Skill.PLAN))
        }
        TeamLogic.validatePlan(plan)?.let { err -> post(RoomMessage.FromMember(coordinator.id, "计划不合法（$err），改为单人执行。")); mutate { r -> r.copy(orders = listOf(WorkOrder("o1", goal, goal, Skill.PLAN, epoch = r.epoch))) } }
            ?: mutate { r -> r.copy(orders = plan.map { it.copy(epoch = r.epoch) }) }
        post(RoomMessage.FromMember(coordinator.id, "拆成 ${_room.value.orders.size} 张单：" +
            _room.value.orders.joinToString("；") { "${it.title}" }))
        pump()
    }

    /** 调度泵：每次有单结束都再跑一遍，直到全部终态 → 汇总。 */
    @Synchronized private fun pump() {
        val r = _room.value
        if (TeamLogic.finished(r)) { scope.launch { summarize() }; return }
        for ((o, m) in TeamLogic.dispatch(r)) launchOrder(o, m)
    }

    private fun launchOrder(o: WorkOrder, m: Member) {
        val epoch = _room.value.epoch
        mutate { r -> r.copy(orders = r.orders.map { if (it.id == o.id) it.copy(status = OrderStatus.RUNNING, assignee = m.id,
            attempts = it.attempts + 1, triedBy = it.triedBy + m.id, step = "开始", blocker = null) else it }) }
        post(RoomMessage.FromMember(coordinator.id, "@${m.name} 接「${o.title}」", o.id))
        jobs[o.id] = scope.launch {
            val ctx = buildContext(o)
            val outcome = try {
                runner.run(m, o, ctx, sharedDir,
                    onProgress = { step, p -> if (_room.value.epoch == epoch) mutate { r -> r.copy(orders = r.orders.map { if (it.id == o.id) it.copy(step = step, progress = p) else it }) } },
                    supplements = { _room.value.orders.first { it.id == o.id }.supplements })
            } catch (c: CancellationException) { throw c } catch (t: Throwable) { RunOutcome.Failed(t.message ?: "异常") }
            if (_room.value.epoch != epoch) return@launch          // 停止/清空后的迟到结果：不叫醒
            when (outcome) {
                is RunOutcome.Done -> { mutate { TeamLogic.acceptResult(it, o.id, epoch, outcome.result, outcome.artifacts) }
                    post(RoomMessage.FromMember(m.id, "「${o.title}」完成：${outcome.result.take(80)}", o.id)) }
                is RunOutcome.Failed -> { mutate { TeamLogic.onFailed(it, o.id, outcome.reason) }
                    post(RoomMessage.FromMember(m.id, "「${o.title}」失败：${outcome.reason}", o.id)) }
                is RunOutcome.NeedsUser -> { mutate { r -> r.copy(orders = r.orders.map { if (it.id == o.id) it.copy(status = OrderStatus.WAITING_USER, blocker = outcome.question) else it }) }
                    post(RoomMessage.FromMember(coordinator.id, "@主人 ${m.name} 需要你确认：${outcome.question}", o.id)); return@launch }
            }
            pump()
        }
    }

    /** 主人回答等待中的单：把回答作为补充插进该单，重新进入调度（同一成员继续）。 */
    fun answer(orderId: String, text: String) {
        mutate { r -> r.copy(orders = r.orders.map { if (it.id == orderId && it.status == OrderStatus.WAITING_USER)
            it.copy(status = OrderStatus.PENDING, supplements = it.supplements + "主人：$text", blocker = null,
                triedBy = it.triedBy.dropLast(1), attempts = it.attempts - 1) else it }) }
        pump()
    }

    /** 往进行中的单插话（催/改方向），成员在下一步读取 supplements。 */
    fun insert(orderId: String, text: String) = mutate { r -> r.copy(orders = r.orders.map { if (it.id == orderId) it.copy(supplements = it.supplements + text) else it }) }

    fun stop() { jobs.values.forEach { it.cancel() }; jobs.clear(); mutate(TeamLogic::stopAll); post(RoomMessage.FromMember(coordinator.id, "已停止，进行中的单全部取消。")) }

    /** 成员上下文 = 工作单说明 + 验收标准 + 依赖单产出摘要（不给整间群记录）。 */
    private fun buildContext(o: WorkOrder): String = buildString {
        appendLine("你的工作单：${o.title}"); appendLine(o.brief)
        if (o.acceptance.isNotBlank()) appendLine("验收标准：${o.acceptance}")
        val deps = _room.value.orders.filter { it.id in o.dependsOn }
        if (deps.isNotEmpty()) { appendLine("上游产出："); deps.forEach { appendLine("- ${it.title}：${it.result?.take(600)}；文件：${it.artifacts}") } }
        appendLine("共享目录：$sharedDir（成品放这里，过程稿放你自己的目录）")
    }

    private suspend fun summarize() {
        val r = _room.value
        val text = runCatching { runner.coordinator(summaryPrompt(r)) }.getOrElse { r.orders.joinToString("\n") { "${it.title}：${it.status} ${it.result ?: it.blocker ?: ""}" } }
        mutate { it.copy(summary = text) }
        post(RoomMessage.FromMember(coordinator.id, text))
    }

    companion object {
        fun planPrompt(goal: String, members: List<Member>) = """
你是协调者。把目标拆成最少的工作单（通常 2~5 张），能并行的不要串行。只输出 JSON 数组，每项：
{"id":"o1","title":"一句话","brief":"给成员的完整说明，成员看不到别的上下文","needs":"PLAN|RESEARCH|PHONE|BROWSER|CODE|VERIFY|LEDGER","dependsOn":["..."],"acceptance":"怎样算做完"}
可用成员：${members.joinToString("；") { "${it.name}（${it.role}，能力 ${it.skills}）" }}
目标：$goal
""".trimIndent()

        fun summaryPrompt(r: Room) = "你是协调者，给主人汇总结果：先一句结论，再逐单列出谁做的、产出/证据、失败原因与下一步。\n目标：${r.goal}\n" +
            r.orders.joinToString("\n") { "- ${it.title} [${it.status}] by ${it.assignee}：${it.result ?: it.blocker ?: ""} 文件：${it.artifacts}" }

        fun parsePlan(json: String): List<WorkOrder> {
            val start = json.indexOf('['); val end = json.lastIndexOf(']')
            val arr = JSONArray(json.substring(start, end + 1))
            return (0 until arr.length()).map { i -> arr.getJSONObject(i).let { o: JSONObject ->
                WorkOrder(o.getString("id"), o.getString("title"), o.optString("brief", o.getString("title")),
                    runCatching { Skill.valueOf(o.optString("needs", "PLAN")) }.getOrDefault(Skill.PLAN),
                    o.optJSONArray("dependsOn")?.let { a -> List(a.length()) { a.getString(it) } } ?: emptyList(),
                    o.optString("acceptance")) } }
        }
    }
}

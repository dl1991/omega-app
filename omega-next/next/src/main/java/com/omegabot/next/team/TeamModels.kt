package com.omegabot.next.team

// 【新增】智能体群聊编排 —— 数据与纯逻辑（单测 test/TeamTests.kt）。
//
// 借鉴 AgentUp（MorvanZhou/agentup，MIT）的群聊设计，只借思路不搬代码（它是桌面 TS 应用）：
//  ① “一间房一个执掌者”：用户的话只到协调者，协调者拆活、派单、收口；成员不互相抢答。
//  ② 派活 = 工作单：成员看不到整间群记录，只看协调者写进单子的说明 + 依赖单的产出摘要（上下文隔离、省 token）。
//  ③ 同一成员同时只挂一张进行中的单；催/补充 = 往这张单里插话（supplements），不另开一摊。
//  ④ 文件落群共享目录（shared/），成品对所有成员可见，过程稿留在各自目录。
//  ⑤ 停止 = 取消执掌者名下所有进行中的单；清空 = epoch+1，之后才回来的旧结果不叫醒、不入新对话。
//  ⑥ 需要主人拍板的事（不可逆/付费/私人信息出手机）卡在“等待”，协调者不代答。
// 自己写的部分：依赖图（DAG）调度、并行上限、失败重试→换人、进度/卡点上报、与 omega 过程卡/虚拟屏联动。

enum class MemberStatus(val zh: String) { IDLE("空闲"), WORKING("工作中"), WAITING("等待"), DONE("完成"), FAILED("失败") }

/** 能力标签：派单时按标签匹配成员；换人时找同标签的其他人，找不到由协调者自己兜。 */
enum class Skill { PLAN, RESEARCH, PHONE, BROWSER, CODE, VERIFY, LEDGER }

data class Member(
    val id: String,
    val name: String,
    val role: String,
    val skills: Set<Skill>,
    val hue: String,                 // AvatarHue 名：Lilac/Aqua/Amber/Mint（同一流光核造型）
    val isCoordinator: Boolean = false,
    val model: String? = null,       // 可给协调者配强模型、成员配便宜模型（AgentUp 同思路）
)

enum class OrderStatus { PENDING, READY, RUNNING, WAITING_USER, DONE, FAILED, CANCELLED }

data class WorkOrder(
    val id: String,
    val title: String,
    val brief: String,               // 协调者写给成员的完整说明（成员唯一能看到的“群上下文”）
    val needs: Skill,
    val dependsOn: List<String> = emptyList(),
    val acceptance: String = "",     // 验收标准：成员交回时自检，协调者收口时核对
    val assignee: String? = null,
    val status: OrderStatus = OrderStatus.PENDING,
    val attempts: Int = 0,
    val triedBy: List<String> = emptyList(),
    val progress: Float = 0f,
    val step: String = "",           // 正在做什么（过程卡显示）
    val blocker: String? = null,     // 卡在哪
    val result: String? = null,      // 产出摘要（给下游与汇总）
    val artifacts: List<String> = emptyList(),   // shared/ 下的文件
    val supplements: List<String> = emptyList(), // 进行中插入的新要求
    val epoch: Int = 0,
)

data class Room(
    val id: String,
    val members: List<Member>,
    val orders: List<WorkOrder> = emptyList(),
    val epoch: Int = 0,
    val goal: String = "",
    val summary: String? = null,
)

object TeamPolicy {
    const val MAX_MEMBERS = 4            // 少数几个，不堆数量（含协调者）
    const val MAX_ATTEMPTS_SAME = 2      // 同一成员最多试 2 次
    const val MAX_TOTAL_ATTEMPTS = 3     // 一张单总共最多 3 次（含换人）
}

object TeamLogic {
    /** 校验协调者给的计划：id 唯一、依赖存在、无环。返回 null = 合法。 */
    fun validatePlan(orders: List<WorkOrder>): String? {
        val ids = orders.map { it.id }
        if (ids.toSet().size != ids.size) return "工作单 id 重复"
        orders.forEach { o -> o.dependsOn.forEach { if (it !in ids) return "工作单 ${o.id} 依赖不存在的 $it" } }
        val state = mutableMapOf<String, Int>()   // 0 未访问 1 访问中 2 完成
        val byId = orders.associateBy { it.id }
        fun dfs(id: String): Boolean {
            when (state[id]) { 1 -> return false; 2 -> return true }
            state[id] = 1
            for (d in byId[id]!!.dependsOn) if (!dfs(d)) return false
            state[id] = 2; return true
        }
        return if (ids.all { dfs(it) }) null else "工作单依赖成环"
    }

    /** 本轮可派的单：依赖全 DONE 且自己 PENDING/READY；同一成员只能挂一张进行中的单。 */
    fun dispatch(room: Room): List<Pair<WorkOrder, Member>> {
        val done = room.orders.filter { it.status == OrderStatus.DONE }.map { it.id }.toSet()
        val busy = room.orders.filter { it.status == OrderStatus.RUNNING || it.status == OrderStatus.WAITING_USER }.mapNotNull { it.assignee }.toMutableSet()
        val out = mutableListOf<Pair<WorkOrder, Member>>()
        for (o in room.orders) {
            if (o.status != OrderStatus.PENDING && o.status != OrderStatus.READY) continue
            if (!o.dependsOn.all { it in done }) continue
            val m = pick(room.members, o, busy) ?: continue
            busy += m.id; out += o to m
        }
        return out
    }

    /** 选人（重试优先换人）：① 没试过的、技能匹配的成员 → ② 没试过的协调者兜底 → ③ 原成员再试（每人最多 2 次）。 */
    fun pick(members: List<Member>, o: WorkOrder, busy: Set<String>): Member? {
        val free = members.filter { it.id !in busy }
        val tooMany = o.triedBy.groupingBy { it }.eachCount().filterValues { it >= TeamPolicy.MAX_ATTEMPTS_SAME }.keys
        return free.firstOrNull { !it.isCoordinator && o.needs in it.skills && it.id !in o.triedBy }
            ?: free.firstOrNull { it.isCoordinator && (o.triedBy.isNotEmpty() || o.needs in it.skills) && it.id !in o.triedBy }
            ?: free.firstOrNull { o.needs in it.skills && it.id !in tooMany }
            ?: free.firstOrNull { it.isCoordinator && it.id !in tooMany }
    }

    /** 失败处理：没到总上限 → 回 PENDING 等重派（pick 会优先换人）；到上限 → FAILED，下游全部 CANCELLED。 */
    fun onFailed(room: Room, orderId: String, reason: String): Room {
        val o = room.orders.first { it.id == orderId }
        val retry = o.attempts < TeamPolicy.MAX_TOTAL_ATTEMPTS
        var orders = room.orders.map {
            if (it.id != orderId) it else it.copy(status = if (retry) OrderStatus.PENDING else OrderStatus.FAILED,
                blocker = reason, assignee = if (retry) null else it.assignee)
        }
        if (!retry) {
            val dead = downstream(orders, orderId)
            orders = orders.map { if (it.id in dead) it.copy(status = OrderStatus.CANCELLED, blocker = "上游「${o.title}」失败") else it }
        }
        return room.copy(orders = orders)
    }

    fun downstream(orders: List<WorkOrder>, id: String): Set<String> {
        val out = mutableSetOf<String>(); var frontier = setOf(id)
        while (frontier.isNotEmpty()) {
            frontier = orders.filter { o -> o.dependsOn.any { it in frontier } && o.id !in out }.map { it.id }.toSet()
            out += frontier
        }
        return out
    }

    /** 回来的结果：旧 epoch（停止/清空之后才回来）一律丢弃。 */
    fun acceptResult(room: Room, orderId: String, epoch: Int, result: String, artifacts: List<String>): Room {
        if (epoch != room.epoch) return room
        return room.copy(orders = room.orders.map {
            if (it.id == orderId && it.status == OrderStatus.RUNNING) it.copy(status = OrderStatus.DONE, progress = 1f, result = result, artifacts = artifacts, blocker = null) else it })
    }

    fun stopAll(room: Room): Room = room.copy(epoch = room.epoch + 1, orders = room.orders.map {
        if (it.status in setOf(OrderStatus.DONE, OrderStatus.FAILED)) it else it.copy(status = OrderStatus.CANCELLED, blocker = "主人已停止") })

    fun memberStatus(room: Room, m: Member): MemberStatus {
        val mine = room.orders.filter { it.assignee == m.id }
        return when {
            mine.any { it.status == OrderStatus.RUNNING } -> MemberStatus.WORKING
            mine.any { it.status == OrderStatus.WAITING_USER } -> MemberStatus.WAITING
            mine.isNotEmpty() && mine.last().status == OrderStatus.FAILED -> MemberStatus.FAILED
            mine.isNotEmpty() && mine.all { it.status == OrderStatus.DONE || it.status == OrderStatus.CANCELLED } -> MemberStatus.DONE
            else -> MemberStatus.IDLE
        }
    }

    fun finished(room: Room) = room.orders.isNotEmpty() && room.orders.all { it.status in setOf(OrderStatus.DONE, OrderStatus.FAILED, OrderStatus.CANCELLED) }
}

/** 默认小队（4 人含协调者）。名字/角色主人可改；头像同一流光核，只换色相。 */
object DefaultTeam {
    val COORDINATOR = Member("omega", "小欧", "协调者 · 拆活派单收口", setOf(Skill.PLAN, Skill.VERIFY), "Lilac", isCoordinator = true)
    val SCOUT = Member("scout", "寻", "调研 · 搜索与比对", setOf(Skill.RESEARCH, Skill.BROWSER), "Aqua")
    val HAND = Member("hand", "行", "执行 · 操控手机与网页", setOf(Skill.PHONE, Skill.BROWSER, Skill.CODE), "Amber")
    val CHECK = Member("check", "校", "核验 · 证据与台账", setOf(Skill.VERIFY, Skill.LEDGER), "Mint")
    val ALL = listOf(COORDINATOR, SCOUT, HAND, CHECK)
}

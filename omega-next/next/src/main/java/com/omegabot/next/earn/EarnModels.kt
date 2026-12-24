package com.omegabot.next.earn

// 【新增】赚钱引擎 —— 数据模型与纯逻辑（单测 test/EarnTests.kt）。
// 原则（主人定）：不预设路线，模型自主发现；五问评估、提现优先；小成本实验；只认真实提现到账；
// 全程台账；定期复盘，失败换路；大目标自动算账；零成本优先；单账号；私人信息不外泄；
// 收款/提现入口主人自填存本地（AccountKeyVault），代码里不写任何平台、账号、收款信息。
// 不包含：为躲平台风控而设计的“随机节奏/伪装人类”逻辑。实验节奏只由目标缺口、实验结果和平台公开的规则/限额决定；
// 五问里“封号风险”高的机会直接淘汰，因为封号 = 唯一账号归零。

enum class Verdict { GO, SMALL_TEST, REJECT }

/** 五问。每问都要有依据（来源链接/规则原文/实测），没有依据的一律按最坏情况打分。 */
data class FiveQ(
    val canWithdraw: Boolean?,          // 1 能不能提现到主人自己的收款入口（不能 = 积分/账面，直接淘汰）
    val thresholdCents: Long?,          // 2a 提现门槛（分）
    val cycleDays: Int?,                // 2b 提现周期（天）
    val costCents: Long,                // 3 需要投入的钱（分）；时间成本写在 timeHours
    val timeHours: Double,
    val banRisk: Int,                   // 4 风险/封号 0~3（3 = 违反平台条款或需要规避风控）
    val reusable: Boolean,              // 5 能否复用放大
    val evidence: List<String>,         // 依据：规则页链接、条款原文摘录、他人提现记录
)

data class Opportunity(
    val id: String,
    val title: String,
    val howItPays: String,              // 模型自己写：钱从哪来、谁付、怎么到账
    val discoveredBy: String,           // 群聊成员 id
    val q: FiveQ? = null,
    val verdict: Verdict? = null,
    val score: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis(),
    val retired: String? = null,        // 被淘汰/换路原因
)

enum class ExpStatus { PLANNED, RUNNING, WITHDRAW_PENDING, SUCCEEDED, FAILED, STOPPED }

data class Experiment(
    val id: String,
    val oppId: String,
    val hypothesis: String,             // “做 X 次 Y，预计 Z 天内可提现 W 元”
    val budgetCents: Long,              // 本次最多投入（零成本优先：默认 0）
    val deadline: Long,
    val status: ExpStatus = ExpStatus.PLANNED,
    val failReason: String? = null,
)

enum class EntryType { INVEST, ACCRUED, WITHDRAW_REQUESTED, WITHDRAW_ARRIVED, WITHDRAW_REJECTED, FAIL_NOTE }

/** 台账（只追加）。ACCRUED = 账面/积分，永不计入“已赚”；只有 WITHDRAW_ARRIVED 计入。 */
data class LedgerEntry(
    val id: String,
    val at: Long,
    val type: EntryType,
    val amountCents: Long,
    val oppId: String?,
    val expId: String?,
    val note: String,
    val evidence: List<String> = emptyList(),   // 到账证据（见 ArrivalProof）
)

/** 真实到账证据：三件齐才算。全部只存本机。 */
data class ArrivalProof(
    val withdrawRequestId: String,     // 对应的 WITHDRAW_REQUESTED 台账 id
    val amountCents: Long,
    val arrivedAt: Long,
    val source: String,                // "收款端通知" / "收款端账单截图" / "主人确认"
    val receiptRef: String,            // 本机加密存的截图/通知摘要的引用（不出手机）
)

data class Goal(val targetCents: Long, val startAt: Long, val deadline: Long)

data class GoalMath(
    val targetCents: Long, val withdrawnCents: Long, val pct: Double, val gapCents: Long,
    val daysLeft: Double, val dailyNeededCents: Long, val investedCents: Long, val netCents: Long,
)

object EarnLogic {
    /** 五问打分：提现优先。返回 (verdict, score)。 */
    fun evaluate(q: FiveQ): Pair<Verdict, Double> {
        if (q.canWithdraw != true) return Verdict.REJECT to 0.0            // 不能提现 = 不是钱
        if (q.banRisk >= 3) return Verdict.REJECT to 0.0                   // 封号/违规 = 单账号归零
        if (q.evidence.isEmpty()) return Verdict.SMALL_TEST to 0.1          // 没依据只配小试
        var s = 1.0
        s -= (q.thresholdCents ?: 10_000L).coerceAtMost(10_000L) / 20_000.0     // 门槛高扣分（≥100 元扣 0.5）
        s -= ((q.cycleDays ?: 30).coerceAtMost(30)) / 60.0                  // 周期长扣分（≥30 天扣 0.5）
        s -= (q.costCents.coerceAtMost(10_000L)) / 10_000.0                 // 要花钱扣分（零成本优先）
        s -= q.banRisk * 0.2
        if (q.reusable) s += 0.3
        s = s.coerceIn(0.0, 1.5)
        val v = when { s >= 0.8 && q.costCents == 0L -> Verdict.GO; s >= 0.3 -> Verdict.SMALL_TEST; else -> Verdict.REJECT }
        return v to s
    }

    fun goalMath(goal: Goal, ledger: List<LedgerEntry>, now: Long): GoalMath {
        val withdrawn = ledger.filter { it.type == EntryType.WITHDRAW_ARRIVED }.sumOf { it.amountCents }
        val invested = ledger.filter { it.type == EntryType.INVEST }.sumOf { it.amountCents }
        val gap = (goal.targetCents - withdrawn).coerceAtLeast(0)
        val daysLeft = ((goal.deadline - now) / 86_400_000.0).coerceAtLeast(0.0)
        val daily = if (daysLeft <= 0.0) gap else kotlin.math.ceil(gap / daysLeft).toLong()
        return GoalMath(goal.targetCents, withdrawn, if (goal.targetCents == 0L) 0.0 else withdrawn * 100.0 / goal.targetCents,
            gap, daysLeft, daily, invested, withdrawn - invested)
    }

    /**
     * 实验节奏：按“缺口/所需日均”和已验证路线的日均到账决定同时跑几个实验、多久复盘一次。
     * 没有任何“随机化以躲检测”的逻辑；每条路线各自遵守平台公开的频次/限额（写在机会的 evidence 里）。
     */
    data class Pace(val parallelExperiments: Int, val retroEveryHours: Int, val note: String)

    fun pace(m: GoalMath, provenDailyCents: Long): Pace = when {
        m.gapCents == 0L -> Pace(0, 72, "目标已达成，只维护已验证路线")
        provenDailyCents >= m.dailyNeededCents -> Pace(1, 48, "已验证路线日均够用：放大它，少开新实验")
        provenDailyCents * 2 >= m.dailyNeededCents -> Pace(2, 24, "差一半：放大现有 + 1 个新实验")
        else -> Pace(3, 12, "缺口大：并行 3 个零成本小实验，12 小时复盘一次")
    }

    /** 复盘：到期没提现到账、或连续失败 → 停掉换路（不恋战）。 */
    fun shouldKill(e: Experiment, ledger: List<LedgerEntry>, now: Long): String? {
        val mine = ledger.filter { it.expId == e.id }
        if (mine.any { it.type == EntryType.WITHDRAW_REJECTED }) return "提现被拒"
        if (now > e.deadline && mine.none { it.type == EntryType.WITHDRAW_ARRIVED }) return "到期未提现到账"
        val spent = mine.filter { it.type == EntryType.INVEST }.sumOf { it.amountCents }
        if (spent > e.budgetCents) return "投入超预算"
        return null
    }

    /** 到账判定：必须能对上一笔提现申请、金额一致（允许平台手续费 ≤5%）、时间在申请之后。 */
    fun verifyArrival(p: ArrivalProof, ledger: List<LedgerEntry>): String? {
        val req = ledger.firstOrNull { it.id == p.withdrawRequestId && it.type == EntryType.WITHDRAW_REQUESTED } ?: return "找不到对应的提现申请"
        if (p.arrivedAt < req.at) return "到账时间早于申请"
        if (p.amountCents > req.amountCents || p.amountCents < req.amountCents * 95 / 100) return "金额对不上（申请 ${req.amountCents}，到账 ${p.amountCents}）"
        if (p.receiptRef.isBlank()) return "缺少收款端凭证"
        if (ledger.any { it.type == EntryType.WITHDRAW_ARRIVED && it.evidence.contains(p.withdrawRequestId) }) return "这笔提现已入账过"
        return null
    }
}

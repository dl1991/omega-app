package com.omegabot.next.earn

// 【新增】赚钱引擎运行时：台账存储 + 收款入口 + 提示词 + 群聊分工循环。
// 分工（复用 team.Orchestrator，不另起一套）：寻=发现机会，小欧=五问评估与派实验，行=执行实验，校=记账/核验到账/复盘。
// 所有“花钱”(INVEST>0) 与“填收款信息/发起提现”动作 → 工作单进 WAITING_USER，主人点了才做（不可逆先问）。
// 存储：filesDir/earn/ledger.jsonl（只追加）、opps.json、exps.json、goal.json；收款入口用 AccountKeyVault 加密。

import android.content.Context
import com.omegabot.next.connect.AccountKeyVault
import com.omegabot.next.connect.SecretKind
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

class EarnStore(context: Context) {
    private val dir = File(context.filesDir, "earn").apply { mkdirs() }
    private val ledgerFile = File(dir, "ledger.jsonl")

    @Synchronized fun append(e: LedgerEntry) {
        ledgerFile.appendText(JSONObject().put("id", e.id).put("at", e.at).put("type", e.type.name).put("amount", e.amountCents)
            .put("opp", e.oppId).put("exp", e.expId).put("note", e.note).put("evidence", JSONArray(e.evidence)).toString() + "\n")
    }

    fun ledger(): List<LedgerEntry> = if (!ledgerFile.exists()) emptyList() else ledgerFile.readLines().mapNotNull { l ->
        runCatching { JSONObject(l).let { o -> LedgerEntry(o.getString("id"), o.getLong("at"), EntryType.valueOf(o.getString("type")),
            o.getLong("amount"), o.optString("opp").ifEmpty { null }, o.optString("exp").ifEmpty { null }, o.optString("note"),
            o.optJSONArray("evidence")?.let { a -> List(a.length()) { a.getString(it) } } ?: emptyList()) } }.getOrNull() }

    fun saveGoal(g: Goal) = File(dir, "goal.json").writeText(JSONObject().put("target", g.targetCents).put("start", g.startAt).put("deadline", g.deadline).toString())
    fun goal(): Goal? = File(dir, "goal.json").takeIf { it.exists() }?.readText()?.let { JSONObject(it) }?.let { Goal(it.getLong("target"), it.getLong("start"), it.getLong("deadline")) }

    /** 收款/提现入口：主人自填（如“某钱包 · 尾号 ****”），加密存本机，模型只看到脱敏标签。 */
    fun savePayout(label: String, detail: String) {
        File(dir, "payout.label").writeText(label)
        File(dir, "payout.enc").writeText(AccountKeyVault.seal("earn.payout", SecretKind.API_KEY, detail))
    }
    fun payoutLabel(): String? = File(dir, "payout.label").takeIf { it.exists() }?.readText()
    fun payoutDetailForUserAction(): String? = File(dir, "payout.enc").takeIf { it.exists() }?.readText()?.let { AccountKeyVault.reveal("earn.payout", SecretKind.API_KEY, it) }
}

/** 提示词：只给方法和约束，不给路线。 */
object EarnPrompts {
    fun discover(goal: GoalMath, retired: List<Opportunity>, proven: List<Opportunity>) = """
你负责“发现能真实提现的赚钱机会”。不要套用任何预设清单，自己从公开信息里找，并写清钱从哪来、谁付钱、怎么到主人自己的收款入口。
约束：零成本优先；只用主人的一个账号；不泄露主人任何私人信息；不碰需要违反平台条款或规避风控的做法（单账号被封 = 归零）。
目标：还差 ${goal.gapCents / 100.0} 元，剩 ${"%.1f".format(goal.daysLeft)} 天，需日均 ${goal.dailyNeededCents / 100.0} 元。
已验证有效（优先放大）：${proven.joinToString { it.title }.ifEmpty { "无" }}
已淘汰（不要再提，除非条件变了并说明变在哪）：${retired.joinToString { "${it.title}（${it.retired}）" }.ifEmpty { "无" }}
输出 JSON 数组，最多 5 个：{"title","howItPays","evidence":[来源链接或规则原文]}
""".trimIndent()

    fun fiveQ(o: Opportunity) = """
对这个机会做五问评估，每问给依据（链接/条款原文/实测），查不到就写 null，不要猜：
机会：${o.title} —— ${o.howItPays}
输出 JSON：{"canWithdraw":true|false|null,"thresholdCents":数字|null,"cycleDays":数字|null,"costCents":数字,"timeHours":数字,
"banRisk":0~3（3=违反条款或需规避风控）,"reusable":true|false,"evidence":["..."]}
""".trimIndent()

    fun experiment(o: Opportunity, q: FiveQ) = """
为“${o.title}”设计一个最小实验：零成本优先（预算上限写 budgetCents），目标是尽快完成第一次真实提现到账，而不是攒账面。
写清：假设、步骤（每步可在手机/网页上执行）、截止时间、成功判据（= 收款端到账）、何时放弃。
已知：门槛 ${q.thresholdCents} 分，周期 ${q.cycleDays} 天，风险 ${q.banRisk}。
输出 JSON：{"hypothesis","steps":[...],"budgetCents","deadlineDays","killIf"}
""".trimIndent()

    fun retro(m: GoalMath, ledger: List<LedgerEntry>) = """
复盘：只看真实到账（WITHDRAW_ARRIVED），账面/积分不算。
目标进度 ${"%.1f".format(m.pct)}%，缺口 ${m.gapCents / 100.0} 元，净收益 ${m.netCents / 100.0} 元。
最近台账：${ledger.takeLast(30).joinToString("\n") { "${it.type} ${it.amountCents} ${it.note}" }}
回答：哪条路线该放大、哪条该停（给原因）、下一轮开几个实验、学到了什么（写成一句可复用的经验）。
""".trimIndent()
}

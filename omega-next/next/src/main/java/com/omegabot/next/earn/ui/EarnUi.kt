package com.omegabot.next.earn.ui

// 【新增】赚钱页：大目标算账卡（目标/已提现/占比/缺口/剩余天数/所需日均/净收益）+ 节奏建议 + 机会五问卡 + 台账。
// “已提现”只算 WITHDRAW_ARRIVED；账面/积分单独灰字显示且标注“不计入”。

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.omegabot.next.design.*
import com.omegabot.next.earn.*

private fun yuan(c: Long) = "¥" + "%.2f".format(c / 100.0)

@Composable
fun GoalCard(m: GoalMath, pace: EarnLogic.Pace, accruedCents: Long) {
    val p = LocalOmegaPalette.current
    Column(Modifier.padding(OmegaSpace.m).fillMaxWidth().omegaGroupCard(OmegaCorner.large).padding(OmegaSpace.m)) {
        ProcessCardHeader("大目标 ${yuan(m.targetCents)}", "剩 ${"%.0f".format(m.daysLeft)} 天", m.gapCents == 0L)
        Spacer(Modifier.height(OmegaSpace.xs))
        Text(yuan(m.withdrawnCents), color = p.ink, fontSize = 32.sp, fontWeight = FontWeight.SemiBold)
        Text("已真实提现到账 · ${"%.1f".format(m.pct)}%", color = p.ink2, fontSize = OmegaType.caption)
        Box(Modifier.padding(vertical = OmegaSpace.xs).fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)).background(p.surface2)) {
            Box(Modifier.fillMaxWidth((m.pct / 100).toFloat().coerceIn(0f, 1f)).fillMaxHeight().background(p.ok))
        }
        Text("缺口 ${yuan(m.gapCents)} · 需日均 ${yuan(m.dailyNeededCents)} · 净收益 ${yuan(m.netCents)}", color = p.ink3, fontSize = OmegaType.rowSub)
        Text("账面/积分 ${yuan(accruedCents)}（不计入）", color = p.ink2, fontSize = OmegaType.caption)
        Spacer(Modifier.height(OmegaSpace.xs))
        Text("节奏：${pace.note}", color = p.ink2, fontSize = OmegaType.caption)
    }
}

@Composable
fun OpportunityCard(o: Opportunity) {
    val p = LocalOmegaPalette.current
    val q = o.q
    Column(Modifier.padding(horizontal = OmegaSpace.m, vertical = 6.dp).fillMaxWidth().omegaGroupCard(OmegaCorner.card).padding(OmegaSpace.s)) {
        Text(o.title, color = p.ink, fontSize = OmegaType.rowTitle)
        Text(o.howItPays, color = p.ink2, fontSize = OmegaType.caption, maxLines = 2)
        if (q != null) {
            Spacer(Modifier.height(6.dp))
            listOf(
                "能提现" to (q.canWithdraw?.let { if (it) "能" else "不能" } ?: "未查到"),
                "门槛/周期" to "${q.thresholdCents?.let(::yuan) ?: "?"} / ${q.cycleDays ?: "?"} 天",
                "成本" to "${yuan(q.costCents)} · ${q.timeHours}h",
                "风险" to listOf("低", "中", "较高", "淘汰")[q.banRisk.coerceIn(0, 3)],
                "可放大" to if (q.reusable) "是" else "否",
            ).forEach { (k, v) -> Row { Text(k, color = p.ink2, fontSize = OmegaType.caption, modifier = Modifier.width(72.dp)); Text(v, color = p.ink3, fontSize = OmegaType.caption) } }
        }
        o.verdict?.let { v -> Spacer(Modifier.height(6.dp)); OmegaPill(when (v) { Verdict.GO -> "直接做"; Verdict.SMALL_TEST -> "小成本实验"; Verdict.REJECT -> "淘汰" },
            if (v == Verdict.REJECT) PillKind.Danger else PillKind.Secondary) {} }
    }
}

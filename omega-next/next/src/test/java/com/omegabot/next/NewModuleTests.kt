package com.omegabot.next

import com.omegabot.next.earn.*
import com.omegabot.next.plugins.*
import com.omegabot.next.screen.LocalCommands
import com.omegabot.next.screen.PhoneAction
import com.omegabot.next.team.*
import org.junit.Assert.*
import org.junit.Test

class TeamTests {
    private val m = DefaultTeam.ALL
    private fun room(vararg o: WorkOrder) = Room("r", m, o.toList())

    @Test fun cycleRejected() {
        assertNotNull(TeamLogic.validatePlan(listOf(WorkOrder("a", "A", "", Skill.RESEARCH, listOf("b")), WorkOrder("b", "B", "", Skill.RESEARCH, listOf("a")))))
        assertNull(TeamLogic.validatePlan(listOf(WorkOrder("a", "A", "", Skill.RESEARCH), WorkOrder("b", "B", "", Skill.PHONE, listOf("a")))))
    }
    @Test fun parallelIndependentOrdersGoToDifferentMembers() {
        val d = TeamLogic.dispatch(room(WorkOrder("a", "A", "", Skill.RESEARCH), WorkOrder("b", "B", "", Skill.PHONE), WorkOrder("c", "C", "", Skill.VERIFY, listOf("a", "b"))))
        assertEquals(setOf("a", "b"), d.map { it.first.id }.toSet())                   // c 等依赖
        assertEquals(2, d.map { it.second.id }.toSet().size)                             // 两个不同成员并行
    }
    @Test fun oneOrderPerMember() {
        val d = TeamLogic.dispatch(room(WorkOrder("a", "A", "", Skill.LEDGER), WorkOrder("b", "B", "", Skill.LEDGER)))
        assertEquals(2, d.size); assertNotEquals(d[0].second.id, d[1].second.id)       // 第二张交给协调者兜底，而不是同一人挂两张
    }
    @Test fun retryThenReassignThenFailCascades() {
        var r = room(WorkOrder("a", "A", "", Skill.RESEARCH, attempts = 1, triedBy = listOf("scout"), status = OrderStatus.RUNNING, assignee = "scout"),
            WorkOrder("b", "B", "", Skill.VERIFY, listOf("a")))
        r = TeamLogic.onFailed(r, "a", "x"); assertEquals(OrderStatus.PENDING, r.orders[0].status)
        val next = TeamLogic.pick(m, r.orders[0], emptySet())!!; assertNotEquals("scout", next.id)   // 换人
        r = r.copy(orders = r.orders.map { if (it.id == "a") it.copy(attempts = 3) else it })
        r = TeamLogic.onFailed(r, "a", "y")
        assertEquals(OrderStatus.FAILED, r.orders[0].status); assertEquals(OrderStatus.CANCELLED, r.orders[1].status)
    }
    @Test fun lateResultAfterStopIgnored() {
        var r = room(WorkOrder("a", "A", "", Skill.RESEARCH, status = OrderStatus.RUNNING, assignee = "scout"))
        r = TeamLogic.stopAll(r)
        r = TeamLogic.acceptResult(r, "a", 0, "late", emptyList())
        assertEquals(OrderStatus.CANCELLED, r.orders[0].status)
    }
    @Test fun planParse() {
        val p = Orchestrator.parsePlan("好的：[{\"id\":\"o1\",\"title\":\"查\",\"needs\":\"RESEARCH\"},{\"id\":\"o2\",\"title\":\"做\",\"needs\":\"PHONE\",\"dependsOn\":[\"o1\"]}]")
        assertEquals(2, p.size); assertEquals(listOf("o1"), p[1].dependsOn)
    }
}

class EarnTests {
    private fun q(w: Boolean? = true, risk: Int = 0, cost: Long = 0, ev: List<String> = listOf("规则页")) =
        FiveQ(w, 1_000, 3, cost, 2.0, risk, true, ev)

    @Test fun noWithdrawOrHighRiskRejected() {
        assertEquals(Verdict.REJECT, EarnLogic.evaluate(q(w = false)).first)
        assertEquals(Verdict.REJECT, EarnLogic.evaluate(q(w = null)).first)
        assertEquals(Verdict.REJECT, EarnLogic.evaluate(q(risk = 3)).first)
        assertEquals(Verdict.SMALL_TEST, EarnLogic.evaluate(q(ev = emptyList())).first)
        assertEquals(Verdict.GO, EarnLogic.evaluate(q()).first)
    }
    @Test fun onlyArrivedCounts() {
        val l = listOf(LedgerEntry("1", 0, EntryType.ACCRUED, 50_000, null, null, ""),
            LedgerEntry("2", 0, EntryType.WITHDRAW_REQUESTED, 3_000, null, null, ""),
            LedgerEntry("3", 0, EntryType.WITHDRAW_ARRIVED, 2_900, null, null, "", listOf("2")),
            LedgerEntry("4", 0, EntryType.INVEST, 500, null, null, ""))
        val g = EarnLogic.goalMath(Goal(100_000, 0, 10 * 86_400_000L), l, 0)
        assertEquals(2_900, g.withdrawnCents); assertEquals(97_100, g.gapCents); assertEquals(9_710, g.dailyNeededCents); assertEquals(2_400, g.netCents)
    }
    @Test fun arrivalVerification() {
        val l = listOf(LedgerEntry("w1", 100, EntryType.WITHDRAW_REQUESTED, 3_000, null, "e", ""))
        assertNull(EarnLogic.verifyArrival(ArrivalProof("w1", 2_900, 200, "收款端通知", "ref"), l))
        assertNotNull(EarnLogic.verifyArrival(ArrivalProof("w1", 1_000, 200, "收款端通知", "ref"), l))   // 金额对不上
        assertNotNull(EarnLogic.verifyArrival(ArrivalProof("w1", 3_000, 50, "收款端通知", "ref"), l))    // 早于申请
        assertNotNull(EarnLogic.verifyArrival(ArrivalProof("w9", 3_000, 200, "收款端通知", "ref"), l))   // 无申请
    }
    @Test fun killWhenDeadlinePassedWithoutArrival() {
        assertEquals("到期未提现到账", EarnLogic.shouldKill(Experiment("e", "o", "h", 0, 100), emptyList(), 200))
    }
    @Test fun paceScalesWithGap() {
        val g = GoalMath(100_00, 0, 0.0, 100_00, 10.0, 1_000, 0, 0)
        assertEquals(3, EarnLogic.pace(g, 0).parallelExperiments)
        assertEquals(1, EarnLogic.pace(g, 1_000).parallelExperiments)
    }
}

class PluginTests {
    @Test fun installChecks() {
        assertNull(PluginPolicy.checkInstallable(BuiltinCatalog.CLOUD_CHROME))
        assertNotNull(PluginPolicy.checkInstallable(BuiltinCatalog.CLOUD_CHROME.copy(entry = "http://x")))
        assertNotNull(PluginPolicy.checkInstallable(PluginManifest("x", "X", "1.0", PluginKind.DSH, 3, emptySet(), "index.js")))
        assertNotNull(PluginPolicy.checkInstallable(PluginManifest("dsh-a", "A", "1.0.0", PluginKind.DSH, 9, emptySet(), "index.js")))
    }
    @Test fun lifecycleAndQuarantine() {
        var r = PluginRuntime(BuiltinCatalog.CLOUD_CHROME, PluginState.NOT_INSTALLED)
        r = PluginReducer.reduce(r, PluginEvent.Installed(BuiltinCatalog.CLOUD_CHROME))
        r = PluginReducer.reduce(r, PluginEvent.Enable(setOf(PluginPermission.NETWORK)))
        assertEquals(setOf(PluginPermission.NETWORK), r.granted)
        r = PluginReducer.reduce(r, PluginEvent.Start); r = PluginReducer.reduce(r, PluginEvent.Ready(38))
        assertEquals(PluginState.RUNNING, r.state)
        r = PluginReducer.reduce(r, PluginEvent.Crashed(1_000, "x")); assertEquals(PluginState.CRASHED, r.state)
        r = PluginReducer.reduce(r, PluginEvent.Crashed(2_000, "x")); r = PluginReducer.reduce(r, PluginEvent.Crashed(3_000, "x"))
        assertEquals(PluginState.QUARANTINED, r.state)
        r = PluginReducer.reduce(r, PluginEvent.Restore); assertEquals(PluginState.ENABLED, r.state)
        assertEquals(setOf(PluginPermission.UPLOAD_LOCAL_FILES), PluginPolicy.deniedTools(r.manifest.permissions, r.granted))
    }
}

class LocalCommandTests {
    @Test fun localCommandsSkipModel() {
        assertEquals(PhoneAction.Scroll(PhoneAction.Dir.DOWN), LocalCommands.match("向下滚动"))
        assertEquals(PhoneAction.Back, LocalCommands.match("返回"))
        assertNull(LocalCommands.match("帮我把这条消息转发给妈妈"))
    }
}

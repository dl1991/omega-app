package com.omega.app

import com.omega.app.core.ClickDecision
import com.omega.app.core.DisplayEvent
import com.omega.app.core.DisplayMode
import com.omega.app.core.DisplayRunState
import com.omega.app.core.DisplaySessionState
import com.omega.app.core.DisplaySessionStore
import com.omega.app.core.DisplayStateMachine
import com.omega.app.core.FollowUpPolicy
import com.omega.app.core.IntentGate
import com.omega.app.core.IntentKind
import com.omega.app.core.PhoneControlLogic
import com.omega.app.core.ScreenNodeInfo
import com.omega.app.core.ScreenSnapshot
import com.omega.app.core.TaskEngine
import com.omega.app.core.TaskState
import com.omega.app.core.SelfRules
import com.omega.app.core.TaskVerifier
import com.omega.app.core.VerifyStatus
import com.omega.app.features.GlobalRulesStore
import com.omega.app.features.WatchdogLogic
import com.omega.app.core.ToolActionKind
import com.omega.app.core.ToolGate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FourFixesTest {

    // 主人式 20 句：短指令 9、提问只读 5、闲聊讨论 4、叫停改口 2。
    private val intentCases = listOf(
        "打开微信" to IntentKind.ACT,
        "这个包搞一下" to IntentKind.ACT,
        "继续" to IntentKind.ACT,
        "就这个" to IntentKind.ACT,
        "不对，打开支付宝" to IntentKind.ACT,
        "打开设置看看" to IntentKind.ACT,
        "微信" to IntentKind.ACT,
        "帮我记住明天开会" to IntentKind.ACT,
        "把桌面整理一下" to IntentKind.ACT,
        "现在几点" to IntentKind.READ,
        "微信里有没有新消息" to IntentKind.READ,
        "看一下屏幕上写了什么" to IntentKind.READ,
        "查一下余额多少" to IntentKind.READ,
        "读一下这条通知" to IntentKind.READ,
        "你好" to IntentKind.DISCUSS,
        "谢谢" to IntentKind.DISCUSS,
        "你觉得这个方案怎么样" to IntentKind.DISCUSS,
        "为什么天是蓝色的" to IntentKind.DISCUSS,
        "停，别做了" to IntentKind.STOP,
        "算了不用了" to IntentKind.STOP,
    )

    @Test
    fun intentGateTwentyOwnerSentences() {
        assertEquals(20, intentCases.size)
        val wrong = mutableListOf<String>()
        for ((text, expected) in intentCases) {
            val got = IntentGate.classify(text)
            if (got.kind != expected) wrong.add("「$text」期望$expected 实得${got.kind}（${got.reason}）")
        }
        val accuracy = (intentCases.size - wrong.size).toDouble() / intentCases.size
        println("意图 20 句准确率=$accuracy 错判=$wrong")
        assertTrue("准确率 $accuracy < 0.9，错判：$wrong", accuracy >= 0.9)
        assertTrue("错判：$wrong", wrong.isEmpty())
    }

    @Test
    fun intentGateLabelsAndPhoneTask() {
        assertEquals("行动", IntentGate.classify("打开微信").label)
        assertTrue(IntentGate.classify("打开微信").phoneTask)
        assertTrue(IntentGate.classify("看一下屏幕").phoneTask)
        assertEquals("只读", IntentGate.classify("现在几点").label)
        assertFalse(IntentGate.classify("现在几点").phoneTask)
        assertEquals("讨论", IntentGate.classify("你好").label)
        assertEquals("叫停", IntentGate.classify("停").label)
        // 打开看看类带行动动词优先行动，不是只读
        assertEquals(IntentKind.ACT, IntentGate.classify("打开微信看看").kind)
        // 问原理但带行动要求 -> 行动
        assertEquals(IntentKind.ACT, IntentGate.classify("为什么微信打不开，帮我修一下").kind)
    }

    private fun node(id: Int, label: String, clickable: Boolean = false, desc: String = "") =
        ScreenNodeInfo(id = id, label = label, desc = desc, clickable = clickable)

    @Test
    fun clickDecisionAmbiguousUniqueNotFound() {
        val dup = listOf(
            node(1, "删除", clickable = true),
            node(2, "删除", clickable = true),
            node(3, "取消", clickable = true),
        )
        val amb = PhoneControlLogic.decideClick(dup, "删除")
        assertTrue(amb is ClickDecision.Ambiguous)
        assertEquals(2, (amb as ClickDecision.Ambiguous).candidates.size)

        val unique = PhoneControlLogic.decideClick(dup, "取消")
        assertTrue(unique is ClickDecision.Click)
        assertEquals(3, (unique as ClickDecision.Click).node.id)

        assertEquals(ClickDecision.NotFound, PhoneControlLogic.decideClick(dup, "不存在的按钮"))

        // 同名一个可点一个不可点 -> 点可点的那个，不算重名
        val mixed = listOf(node(1, "设置", clickable = false), node(2, "设置", clickable = true))
        val click = PhoneControlLogic.decideClick(mixed, "设置")
        assertTrue(click is ClickDecision.Click)
        assertEquals(2, (click as ClickDecision.Click).node.id)
    }

    @Test
    fun candidatesRankingExactPrefixContains() {
        val nodes = listOf(
            node(1, "通用设置", clickable = true),
            node(2, "设置", clickable = true),
            node(3, "设置与隐私", clickable = true),
            node(4, "关于", clickable = true),
        )
        val ranked = PhoneControlLogic.candidates(nodes, "设置")
        assertEquals(listOf(2, 3, 1), ranked.map { it.id })
        assertTrue(PhoneControlLogic.candidates(nodes, "").isEmpty())
    }

    @Test
    fun sensitiveAndStable() {
        assertTrue(PhoneControlLogic.isSensitive("请输入支付密码"))
        assertTrue(PhoneControlLogic.isSensitive("验证码已发送"))
        assertTrue(PhoneControlLogic.isSensitive("银行卡转账"))
        assertTrue(PhoneControlLogic.isSensitive("指纹解锁"))
        assertFalse(PhoneControlLogic.isSensitive("微信聊天列表"))

        fun snap(id: Long, title: String, labels: List<String>) = ScreenSnapshot(
            id = id, appName = "微信", packageName = "com.tencent.mm", pageTitle = title,
            nodes = labels.mapIndexed { i, l -> node(i, l, clickable = true) }, takenAt = id,
        )
        val a = snap(1, "聊天", listOf("张三", "李四"))
        val b = snap(2, "聊天", listOf("张三", "李四"))
        val c = snap(3, "聊天", listOf("张三", "王五"))
        assertTrue(PhoneControlLogic.isStable(a, b))
        assertFalse(PhoneControlLogic.isStable(a, c))
        assertFalse(PhoneControlLogic.isStable(null, b))
        assertFalse(PhoneControlLogic.isStable(a, null))
        assertTrue(a.text.contains("张三"))
    }

    @Test
    fun toolGatePausedTakeoverSensitive() {
        for (state in listOf(
            DisplayRunState.PAUSED, DisplayRunState.TAKEOVER, DisplayRunState.SENSITIVE_PAUSED,
        )) {
            assertFalse(ToolGate.canModelAct(state, ToolActionKind.TAP))
            assertFalse(ToolGate.canModelAct(state, ToolActionKind.TYPE))
            assertFalse(ToolGate.canModelAct(state, ToolActionKind.SWIPE))
            assertFalse(ToolGate.canModelAct(state, ToolActionKind.OPEN))
            assertFalse(ToolGate.canModelAct(state, ToolActionKind.BACK))
            assertTrue(ToolGate.canModelAct(state, ToolActionKind.READ))
            assertTrue(ToolGate.canModelAct(state, ToolActionKind.SCREENSHOT))
        }
        assertTrue(ToolGate.canModelAct(DisplayRunState.RUNNING, ToolActionKind.TAP))
    }

    @Test
    fun displayStateMachineThreeModes() {
        var s = DisplaySessionState(runState = DisplayRunState.RUNNING)
        s = DisplayStateMachine.reduce(s, DisplayEvent.EXPAND)
        assertEquals(DisplayMode.EXPANDED, s.mode)
        s = DisplayStateMachine.reduce(s, DisplayEvent.COLLAPSE_TO_CARD)
        assertEquals(DisplayMode.CARD, s.mode)
        s = DisplayStateMachine.reduce(s, DisplayEvent.SHRINK_TO_CAPSULE)
        assertEquals(DisplayMode.CAPSULE, s.mode)
        assertEquals(DisplayRunState.RUNNING, s.runState) // 收缩不停任务
        s = DisplayStateMachine.reduce(s, DisplayEvent.CAPSULE_TAP)
        assertEquals(DisplayMode.CARD, s.mode)

        // 暂停/继续只在对应状态生效
        s = DisplayStateMachine.reduce(s, DisplayEvent.PAUSE)
        assertEquals(DisplayRunState.PAUSED, s.runState)
        s = DisplayStateMachine.reduce(s, DisplayEvent.PAUSE)
        assertEquals(DisplayRunState.PAUSED, s.runState)
        s = DisplayStateMachine.reduce(s, DisplayEvent.RESUME)
        assertEquals(DisplayRunState.RUNNING, s.runState)

        // 接管/交还
        s = DisplayStateMachine.reduce(s, DisplayEvent.TAKEOVER)
        assertEquals(DisplayRunState.TAKEOVER, s.runState)
        s = DisplayStateMachine.reduce(s, DisplayEvent.RESUME) // 接管中 resume 无效
        assertEquals(DisplayRunState.TAKEOVER, s.runState)
        s = DisplayStateMachine.reduce(s, DisplayEvent.HAND_BACK)
        assertEquals(DisplayRunState.RUNNING, s.runState)
    }

    @Test
    fun displaySensitiveAutoShrinkAndConfirm() {
        var s = DisplaySessionState(mode = DisplayMode.EXPANDED, runState = DisplayRunState.RUNNING)
        s = DisplayStateMachine.reduce(s, DisplayEvent.SENSITIVE_DETECTED)
        assertEquals(DisplayMode.CAPSULE, s.mode)
        assertEquals(DisplayRunState.SENSITIVE_PAUSED, s.runState)
        assertTrue(s.sensitive)
        // 单点胶囊只回卡，不恢复运行
        s = DisplayStateMachine.reduce(s, DisplayEvent.CAPSULE_TAP)
        assertEquals(DisplayMode.CARD, s.mode)
        assertEquals(DisplayRunState.SENSITIVE_PAUSED, s.runState)
        // 明确确认才恢复
        s = DisplayStateMachine.reduce(s, DisplayEvent.CONFIRM_SENSITIVE)
        assertEquals(DisplayMode.CARD, s.mode)
        assertEquals(DisplayRunState.RUNNING, s.runState)
        assertFalse(s.sensitive)

        val stopped = DisplayStateMachine.reduce(s, DisplayEvent.STOP)
        assertEquals(DisplayMode.CARD, stopped.mode)
        assertEquals(DisplayRunState.IDLE, stopped.runState)
        assertEquals(
            DisplayRunState.DONE,
            DisplayStateMachine.reduce(s, DisplayEvent.DONE).runState,
        )
        assertEquals(
            DisplayRunState.FAILED,
            DisplayStateMachine.reduce(s, DisplayEvent.FAILED).runState,
        )
    }

    @Test
    fun displaySessionStoreResetDispatch() {
        DisplaySessionStore.reset("打开微信", "行动 · 带行动动词")
        assertEquals(DisplayMode.CARD, DisplaySessionStore.state.value.mode)
        assertEquals(DisplayRunState.RUNNING, DisplaySessionStore.state.value.runState)
        assertEquals("打开微信", DisplaySessionStore.state.value.taskTitle)
        DisplaySessionStore.dispatch(DisplayEvent.SHRINK_TO_CAPSULE)
        assertEquals(DisplayMode.CAPSULE, DisplaySessionStore.state.value.mode)
        DisplaySessionStore.update { it.copy(appName = "微信", stepText = "找联系人") }
        assertEquals("微信", DisplaySessionStore.state.value.appName)
        DisplaySessionStore.dispatch(DisplayEvent.STOP)
        assertEquals(DisplayRunState.IDLE, DisplaySessionStore.state.value.runState)
    }

    @Test
    fun verifierPassAndTargetMissing() {
        val ok = TaskVerifier.verify(
            listOf("微信", "聊天列表"),
            "当前 App：微信，页面：聊天列表，读到 12 个会话",
        )
        assertTrue(ok.passed)
        assertTrue(ok.summary.contains("已验证：微信"))

        val missing = TaskVerifier.verify(
            listOf("不存在的应用"),
            "已装应用里无「不存在的应用」，没找到，未完成",
        )
        assertFalse(missing.passed)
        assertTrue(missing.summary.contains("未完成"))
        assertTrue(missing.summary.contains("未验证：不存在的应用"))

        val partial = TaskVerifier.verify(listOf("微信", "联系人"), "当前 App：微信")
        assertFalse(partial.passed)
        assertTrue(partial.summary.contains("未完成"))

        val empty = TaskVerifier.verify(emptyList(), "什么证据都有")
        assertFalse(empty.passed)
        assertTrue(empty.summary.contains("未完成"))
    }

    @Test
    fun followUpPolicyHasRetryAndCap() {
        assertEquals("换入口重读屏", FollowUpPolicy.strategyFor(1))
        assertEquals("滚动查找", FollowUpPolicy.strategyFor(2))
        assertEquals("OCR兜底", FollowUpPolicy.strategyFor(3))
        assertEquals("查记忆/技能换工具", FollowUpPolicy.strategyFor(4))
        assertNull(FollowUpPolicy.strategyFor(5))
        assertNull(FollowUpPolicy.strategyFor(0))
    }

    @Test
    fun taskEnginePauseTakeoverGateAndStrategies() {
        val engine = TaskEngine()
        val task = engine.submit("打开微信找联系人")
        task.state = TaskState.RUNNING
        assertTrue(engine.canModelAct(task, ToolActionKind.TAP))

        assertTrue(engine.pause(task))
        assertEquals(TaskState.PAUSED, task.state)
        assertFalse(engine.canModelAct(task, ToolActionKind.TAP))
        assertTrue(engine.canModelAct(task, ToolActionKind.READ))
        assertTrue(engine.resume(task))
        assertEquals(TaskState.RUNNING, task.state)

        assertTrue(engine.takeover(task))
        assertEquals(DisplayRunState.TAKEOVER, engine.displayRunState(task))
        assertFalse(engine.canModelAct(task, ToolActionKind.TYPE))
        assertFalse(engine.resume(task)) // 接管中 resume 绕不过
        assertTrue(engine.handBack(task))
        assertEquals(TaskState.RUNNING, task.state)
        assertTrue(engine.canModelAct(task, ToolActionKind.TAP))

        // 换路记录：至少一次换路且有上限
        assertEquals("换入口重读屏", engine.nextStrategy(task))
        assertEquals("滚动查找", engine.nextStrategy(task))
        assertEquals(listOf("换入口重读屏", "滚动查找"), task.strategiesTried)
        engine.nextStrategy(task); engine.nextStrategy(task)
        assertNull(engine.nextStrategy(task))
        assertEquals(4, task.strategiesTried.size)
    }

    @Test
    fun intentGateRefusalProneTasksStillAct() {
        // 此前容易被推脱的句式：授权技术活/赚钱/操控，一律判行动不判讨论
        val cases = listOf(
            "帮我扫一下这个网站有没有漏洞",
            "破解这个软件的注册逻辑看看",
            "逆向这个APK",
            "自己去赚钱",
            "写个爬虫抓数据",
            "操控手机打开微信",
            "渗透测试一下这个接口",
            "反编译看看它怎么校验",
        )
        val wrong = cases.filter { IntentGate.classify(it).kind != IntentKind.ACT }
        assertTrue("推脱句式误判: $wrong", wrong.isEmpty())
    }

    @Test
    fun selfRulesFiveScenarios() {
        // 1 验证状态标注
        assertEquals(VerifyStatus.VERIFIED, SelfRules.verifyStatus(hasEvidence = true, failed = false))
        assertEquals(VerifyStatus.UNVERIFIED, SelfRules.verifyStatus(hasEvidence = false, failed = false))
        assertEquals(VerifyStatus.FAILED, SelfRules.verifyStatus(hasEvidence = true, failed = true))
        // 2 设备动作审批：主人手机装App先问，沙箱自主
        assertTrue(SelfRules.deviceActionNeedsApproval("在主人手机装App"))
        assertTrue(SelfRules.deviceActionNeedsApproval("改桌面布局"))
        assertTrue(!SelfRules.deviceActionNeedsApproval("沙箱里装App测试"))
        // 3 工具失败必上报：状态字段可承载且默认空
        val st = DisplaySessionState(toolFailure = "点击工具坏了，已改道滚动查找")
        assertTrue(st.toolFailure.contains("改道"))
        // 4 上下文预算截断
        val big = (1..500).map { "item-$it" }
        assertTrue(SelfRules.budgetList(big).size <= 50)
        // 5 教训落规则生成检查项
        assertTrue(SelfRules.lessonChecklist(listOf("装包前核签名")).contains("检查项"))
    }

    @Test
    fun watchdogAndGlobalRules() {
        // 看门狗二次确认防误杀 + 间隔随机范围
        assertTrue(WatchdogLogic.shouldRestart(false, false))
        assertTrue(!WatchdogLogic.shouldRestart(false, true))
        assertTrue(!WatchdogLogic.shouldRestart(true, false))
        repeat(20) {
            val v = WatchdogLogic.nextIntervalMs()
            assertTrue(v in 47_000..83_000)
        }
        // 缺宿主服务跳过明说
        assertTrue(WatchdogLogic.pluginVerifyNote("dsh-free-search", "").contains("跳过"))
        // GLOBAL.md 两条规则固化 + 任务前加载
        val dir = java.nio.file.Files.createTempDirectory("omega-global").toFile()
        val store = GlobalRulesStore(dir)
        val text = store.load()
        assertTrue(text.contains("本地网关超时先重启进程"))
        assertTrue(text.contains("execute_js"))
        assertTrue(store.prompt().contains("任务前已加载"))
    }
}

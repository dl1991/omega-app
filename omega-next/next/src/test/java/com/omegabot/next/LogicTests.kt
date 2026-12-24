package com.omegabot.next

// 【新增】纯逻辑 JVM 单测（不需要设备）：双工状态机、连接状态机、验证码对号、胶囊规则。
// 运行：./gradlew :next:testDebugUnitTest

import com.omegabot.next.connect.*
import com.omegabot.next.voice.*
import com.omegabot.next.vscreen.*
import org.junit.Assert.*
import org.junit.Test

class DuplexStateMachineTest {
    private fun run(vararg es: DuplexEvent): Pair<DuplexState, List<DuplexEffect>> {
        var s = DuplexState(); var last = emptyList<DuplexEffect>()
        for (e in es) { val r = DuplexReducer.reduce(s, e); s = r.first; last = r.second }
        return s to last
    }

    @Test fun wakeListenThinkSpeakBack() {
        val (s, fx) = run(DuplexEvent.Enable, DuplexEvent.Wake("小欧小欧"))
        assertEquals(DuplexPhase.LISTENING, s.phase)
        assertTrue(fx.contains(DuplexEffect.Mic(MicMode.CONVERSATION)))
        val (s2, fx2) = DuplexReducer.reduce(s, DuplexEvent.Final("今天天气"))
        assertEquals(DuplexPhase.THINKING, s2.phase)
        assertTrue(fx2.any { it is DuplexEffect.AskLlm && it.generation == s2.generation })
        val s3 = DuplexReducer.reduce(s2, DuplexEvent.ReplyStarted(s2.generation)).first
        assertEquals(DuplexPhase.SPEAKING, s3.phase)
        val s4 = DuplexReducer.reduce(s3, DuplexEvent.ReplyFinished(s3.generation)).first
        assertEquals(DuplexPhase.LISTENING, s4.phase)   // 续聊窗口
    }

    @Test fun staleGenerationIgnored() {
        var s = run(DuplexEvent.Enable, DuplexEvent.Wake("皖皖"), DuplexEvent.Final("a")).first
        val old = s.generation
        s = DuplexReducer.reduce(s, DuplexEvent.ReplyStarted(old)).first
        s = DuplexReducer.reduce(s, DuplexEvent.BargeInConfirmed).first
        assertEquals(DuplexPhase.LISTENING, s.phase)
        // 被打断后，旧代次的“播完”不能把状态再拨一次
        val after = DuplexReducer.reduce(s, DuplexEvent.ReplyFinished(old)).first
        assertEquals(s, after)
    }

    @Test fun yieldToXiaobuAndBack() {
        var s = run(DuplexEvent.Enable, DuplexEvent.Wake("小欧小欧")).first
        val (y, fx) = DuplexReducer.reduce(s, DuplexEvent.MicTakenByOther)
        assertEquals(DuplexPhase.YIELDED, y.phase)
        assertTrue(fx.contains(DuplexEffect.StopTts))
        s = DuplexReducer.reduce(y, DuplexEvent.MicReleasedByOther).first
        assertEquals(DuplexPhase.STANDBY, s.phase)          // 回待机，不自动续对话
    }

    @Test fun focusLossStopsSpeech() {
        var s = run(DuplexEvent.Enable, DuplexEvent.Wake("小欧小欧"), DuplexEvent.Final("x")).first
        s = DuplexReducer.reduce(s, DuplexEvent.ReplyStarted(s.generation)).first
        val (n, fx) = DuplexReducer.reduce(s, DuplexEvent.AudioFocusLost)
        assertEquals(DuplexPhase.STANDBY, n.phase); assertTrue(fx.contains(DuplexEffect.StopTts))
    }

    @Test fun noSpeechTimeoutBackToStandby() {
        val s = run(DuplexEvent.Enable, DuplexEvent.Wake("小欧小欧"), DuplexEvent.NoSpeechTimeout).first
        assertEquals(DuplexPhase.STANDBY, s.phase)
    }
}

class ConnectionStateMachineTest {
    private val base = SessionInfo("a1", ConnState.LEDGER_ONLY)

    @Test fun ledgerIsNotConnected() = assertFalse(ConnReducer.isConnectedGroup(base.state))

    @Test fun onlyProbeMakesConnected() {
        var s = ConnReducer.reduce(base, ConnEvent.StartConnect)
        s = ConnReducer.reduce(s, ConnEvent.CredentialObtained)
        assertEquals(ConnState.VERIFYING, s.state)
        s = ConnReducer.reduce(s, ConnEvent.ProbeOk(1000))
        assertEquals(ConnState.CONNECTED, s.state)
    }

    @Test fun transientDoesNotExpire() {
        val s = ConnReducer.reduce(base.copy(state = ConnState.CONNECTED), ConnEvent.ProbeTransient(5, "503"))
        assertEquals(ConnState.CONNECTED, s.state); assertEquals("503", s.failReason)
    }

    @Test fun reloginGivesUpAfterMax() {
        var s = base.copy(state = ConnState.EXPIRED)
        repeat(ConnPolicy.MAX_AUTO_RELOGIN) {
            assertTrue(ConnReducer.shouldAutoRelogin(s))
            s = ConnReducer.reduce(s, ConnEvent.ReloginStarted)
            s = ConnReducer.reduce(s, ConnEvent.ReloginFailed("网络", needsHuman = false))
        }
        assertEquals(ConnState.FAILED, s.state)
        assertFalse(ConnReducer.shouldAutoRelogin(s))
    }

    @Test fun captchaNeedsHumanImmediately() {
        var s = ConnReducer.reduce(base.copy(state = ConnState.EXPIRED), ConnEvent.ReloginStarted)
        s = ConnReducer.reduce(s, ConnEvent.ReloginFailed("需要短信验证", needsHuman = true))
        assertEquals(ConnState.FAILED, s.state)
    }
}

class OtpMatcherTest {
    private val t0 = 1_700_000_000_000L
    private val req = OtpRequest("me.a@163.com", setOf("github.com"), t0)

    @Test fun matchesOwnAccountOnly() {
        val inbox = listOf(
            MailMsg("other@163.com", "GitHub <noreply@github.com>", "code", "Your code is 111111", t0 + 5_000),
            MailMsg("Me.A@163.com", "GitHub <noreply@github.com>", "[GitHub] 验证码", "验证码：482913", t0 + 8_000),
        )
        assertEquals("482913", OtpMatcher.match(req, inbox))
    }

    @Test fun rejectsWrongSenderAndOldMail() {
        val inbox = listOf(
            MailMsg("me.a@163.com", "phish@github-login.com", "code", "123456", t0 + 1_000),
            MailMsg("me.a@163.com", "noreply@github.com", "code", "654321", t0 - 120_000),
        )
        assertNull(OtpMatcher.match(req, inbox))
    }

    @Test fun picksNewest() {
        val inbox = listOf(
            MailMsg("me.a@163.com", "noreply@github.com", "", "code 111111", t0 + 1_000),
            MailMsg("me.a@163.com", "noreply@github.com", "", "code 222222", t0 + 60_000),
        )
        assertEquals("222222", OtpMatcher.match(req, inbox))
    }
}

class CapsuleStateMachineTest {
    private fun w(id: Int) = VWindow(id, "任务$id", partition = "acct-$id", startedAt = 0)

    @Test fun appearsOnlyAsCapsule() {
        val b = CapsuleReducer.reduce(CapsuleBoard(), CapsuleEvent.TaskStarted(w(1)))
        assertEquals(CapsuleMode.CAPSULE, b.mode)
    }

    @Test fun onlyTapExpands() {
        var b = CapsuleReducer.reduce(CapsuleBoard(), CapsuleEvent.TaskStarted(w(1)))
        b = CapsuleReducer.reduce(b, CapsuleEvent.TaskStarted(w(2)))
        b = CapsuleReducer.reduce(b, CapsuleEvent.TaskUpdated(1, "微信", null))
        assertEquals(CapsuleMode.CAPSULE, b.mode)
        b = CapsuleReducer.reduce(b, CapsuleEvent.UserTapCapsule(2))
        assertEquals(CapsuleMode.EXPANDED, b.mode); assertEquals(2, b.focusedId)
    }

    @Test fun otherAppHidesAndReturnDoesNotExpand() {
        var b = CapsuleReducer.reduce(CapsuleBoard(), CapsuleEvent.TaskStarted(w(1)))
        b = CapsuleReducer.reduce(b, CapsuleEvent.UserTapCapsule(1))
        b = CapsuleReducer.reduce(b, CapsuleEvent.ForegroundChanged(Foreground.OTHER_APP))
        assertFalse(CapsuleReducer.visible(b))
        b = CapsuleReducer.reduce(b, CapsuleEvent.ForegroundChanged(Foreground.OMEGA))
        assertTrue(CapsuleReducer.visible(b)); assertEquals(CapsuleMode.CAPSULE, b.mode)
    }

    @Test fun allEndedAllGone() {
        var b = CapsuleReducer.reduce(CapsuleBoard(), CapsuleEvent.TaskStarted(w(1)))
        b = CapsuleReducer.reduce(b, CapsuleEvent.TaskStarted(w(2)))
        b = CapsuleReducer.reduce(b, CapsuleEvent.TaskEnded(1))
        assertEquals(CapsuleMode.CAPSULE, b.mode)
        b = CapsuleReducer.reduce(b, CapsuleEvent.TaskEnded(2))
        assertEquals(CapsuleMode.HIDDEN, b.mode); assertFalse(CapsuleReducer.visible(b))
    }

    @Test fun sensitiveForcesCollapse() {
        var b = CapsuleReducer.reduce(CapsuleBoard(), CapsuleEvent.TaskStarted(w(1)))
        b = CapsuleReducer.reduce(b, CapsuleEvent.UserTapCapsule(1))
        b = CapsuleReducer.reduce(b, CapsuleEvent.TaskUpdated(1, null, true))
        assertEquals(CapsuleMode.CAPSULE, b.mode)
    }
}

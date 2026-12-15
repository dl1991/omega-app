package com.omega.app

import com.omega.app.core.OmegaCore
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OmegaCoreTest {
    @Test fun highRiskNeedsApproval() {
        assertTrue(OmegaCore.isHighRisk("删除这个文件"))
        assertFalse(OmegaCore.isHighRisk("现在几点"))
    }
    @Test fun secretScrubbed() {
        assertTrue(OmegaCore.scrub("token=abc123").contains("已擦除"))
    }
    @Test fun rolePicked() {
        assertEquals("编程", OmegaCore.pickRole("帮我写代码"))
        assertEquals("日常管家", OmegaCore.pickRole("提醒我喝水"))
    }
}

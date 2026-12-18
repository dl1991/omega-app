package com.omega.app
import com.omega.app.core.*
import org.junit.Assert.*
import org.junit.Test
class Kernel108Test {
    @Test fun feedSemantics() {
        OmegaActivityFeed.clear()
        OmegaActivityFeed.onEvent("s","chat","任务")
        OmegaActivityFeed.onEvent("s","chat","任务") // 去重
        assertEquals(1, OmegaActivityFeed.steps.value.size)
        OmegaActivityFeed.onEvent("s","chat","任务", OmegaActivityFeed.Outcome.ERROR)
        assertEquals(OmegaActivityFeed.State.FAILED, OmegaActivityFeed.steps.value[0].state)
        repeat(50) { OmegaActivityFeed.onEvent("s","t$it","x") }
        assertEquals(40, OmegaActivityFeed.steps.value.size) // MAX=40
        OmegaActivityFeed.closeAll(OmegaActivityFeed.State.CANCELLED)
        assertTrue(OmegaActivityFeed.steps.value.none { it.state == OmegaActivityFeed.State.RUNNING })
    }
    @Test fun planProgress() {
        val p = Plan("t", listOf(PlanStep("a", StepStatus.DONE), PlanStep("b")))
        assertEquals(0.5f, p.progress)
    }
}

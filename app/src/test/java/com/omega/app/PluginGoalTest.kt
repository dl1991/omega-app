package com.omega.app

import com.omega.app.features.EventFlow
import com.omega.app.features.FlowStage
import com.omega.app.features.GoalStore
import com.omega.app.features.PluginStore
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class PluginGoalTest {
    private fun tempDir(): File = Files.createTempDirectory("omega-test").toFile()

    // ---- PluginStore ----

    @Test fun importKeyValueManifest() {
        val store = PluginStore(tempDir())
        val r = store.importManifest("name=天气助手\ndesc=查天气和提醒")
        assertTrue(r.isSuccess)
        assertEquals("天气助手", r.getOrThrow().name)
        assertEquals("查天气和提醒", r.getOrThrow().desc)
        assertTrue(r.getOrThrow().enabled)
        assertEquals(1, store.list().size)
    }

    @Test fun importJsonManifest() {
        val store = PluginStore(tempDir())
        val r = store.importManifest("""{"name":"记账","description":"记一笔 \"小账\""}""")
        assertTrue(r.isSuccess)
        assertEquals("记账", r.getOrThrow().name)
        assertEquals("记一笔 \"小账\"", r.getOrThrow().desc)
    }

    @Test fun importWithoutNameFails() {
        val store = PluginStore(tempDir())
        assertTrue(store.importManifest("desc=没名字").isFailure)
        assertTrue(store.list().isEmpty())
    }

    @Test fun dangerousWordNeedsApprovalMark() {
        val store = PluginStore(tempDir())
        val bad = store.importManifest("name=清理器\ndesc=批量删除旧文件")
        assertTrue(bad.isFailure)
        assertTrue(bad.exceptionOrNull()!!.message!!.contains("删除"))
        assertTrue(store.list().isEmpty())

        val ok = store.importManifest("name=清理器\ndesc=批量删除旧文件\n需审批=true")
        assertTrue(ok.isSuccess)
        assertEquals(1, store.list().size)
    }

    @Test fun dangerousWordsAllChecked() {
        val store = PluginStore(tempDir())
        for (w in listOf("发送", "删除", "花钱", "改权限")) {
            assertTrue(w, store.importManifest("name=p$w\ndesc=可以$w").isFailure)
            assertTrue(w, store.importManifest("name=p$w\ndesc=可以$w\napproval=true").isSuccess)
        }
    }

    @Test fun toggleAndCircuitBreaker() {
        val dir = tempDir()
        val store = PluginStore(dir)
        store.importManifest("name=助手\ndesc=日常")

        assertFalse(store.toggle("助手")!!.enabled)
        assertTrue(store.toggle("助手")!!.enabled)
        assertNull(store.toggle("不存在"))

        assertTrue(store.recordFailure("助手")!!.enabled)
        assertTrue(store.recordFailure("助手")!!.enabled)
        val tripped = store.recordFailure("助手")!!
        assertEquals(3, tripped.failures)
        assertFalse(tripped.enabled) // 三次熔断自动停用

        // 熔断状态落盘，重开 store 还在
        val reopened = PluginStore(dir)
        assertFalse(reopened.get("助手")!!.enabled)
        assertEquals(3, reopened.get("助手")!!.failures)

        // 手动重新启用复位熔断
        val revived = reopened.toggle("助手")!!
        assertTrue(revived.enabled)
        assertEquals(0, revived.failures)
    }

    @Test fun recordSuccessResetsFailures() {
        val store = PluginStore(tempDir())
        store.importManifest("name=助手")
        store.recordFailure("助手"); store.recordFailure("助手")
        assertEquals(0, store.recordSuccess("助手")!!.failures)
        assertTrue(store.recordFailure("助手")!!.enabled)
    }

    @Test fun pluginPersistsAcrossInstances() {
        val dir = tempDir()
        PluginStore(dir).importManifest("name=天气\ndesc=查 | 天气\t带分隔符")
        val again = PluginStore(dir)
        assertEquals("查 | 天气\t带分隔符", again.get("天气")!!.desc)
        assertTrue(again.remove("天气"))
        assertFalse(again.remove("天气"))
        assertTrue(PluginStore(dir).list().isEmpty())
    }

    // ---- GoalStore ----

    @Test fun goalCrudAndPersist() {
        val dir = tempDir()
        val store = GoalStore(dir)
        assertNull(store.add("   "))
        val a = store.add("跑步 5 公里")!!
        val b = store.add("读完一本书")!!
        assertEquals(listOf(a.id, b.id), store.list().map { it.id })
        assertFalse(a.done)

        assertTrue(store.toggle(a.id)!!.done)
        assertEquals("读完两本书", store.rename(b.id, "读完两本书")!!.title)
        assertNull(store.rename(b.id, " "))
        assertNull(store.toggle("不存在"))

        val reopened = GoalStore(dir)
        assertEquals(2, reopened.list().size)
        assertTrue(reopened.get(a.id)!!.done)
        assertEquals("读完两本书", reopened.get(b.id)!!.title)

        assertEquals(1, reopened.clearDone())
        assertEquals(listOf(b.id), reopened.list().map { it.id })
        assertTrue(reopened.remove(b.id))
        assertFalse(reopened.remove(b.id))
        assertTrue(GoalStore(dir).list().isEmpty())
    }

    // ---- EventFlow ----

    @Test fun parseStages() {
        val received = EventFlow.parse("14:03:22 task 收到任务：查天气")!!
        assertEquals("14:03:22", received.time)
        assertEquals("查天气", received.title)
        assertEquals(FlowStage.RECEIVED, received.stage)
        assertEquals("收到", received.label)

        val pending = EventFlow.parse("14:03:23 approval 等待批准：删除旧文件")!!
        assertEquals(FlowStage.PENDING, pending.stage)
        assertEquals("删除旧文件", pending.title)
        assertEquals("待批准", EventFlow.stageLabel(pending.stage))

        assertEquals(FlowStage.APPROVED,
            EventFlow.parse("14:03:25 approval 已批准：删除旧文件")!!.stage)
        assertEquals(FlowStage.REJECTED,
            EventFlow.parse("14:03:26 approval 已拒绝：删除旧文件")!!.stage)

        val done = EventFlow.parse("14:03:30 task 完成：天气晴")!!
        assertEquals(FlowStage.DONE, done.stage)
        assertEquals("天气晴", done.title)

        val reminder = EventFlow.parse("14:04:00 reminder 喝水")!!
        assertEquals(FlowStage.REMINDER, reminder.stage)
        assertEquals("喝水", reminder.title)
    }

    @Test fun parseBareAndBlankLines() {
        assertNull(EventFlow.parse(""))
        assertNull(EventFlow.parse("   "))
        val bare = EventFlow.parse("收到任务：裸文本")!!
        assertEquals("", bare.time)
        assertEquals(FlowStage.RECEIVED, bare.stage)
        assertEquals("裸文本", bare.title)
        assertEquals(FlowStage.OTHER, EventFlow.parse("14:00:00 system 启动")!!.stage)
        assertEquals(2, EventFlow.parseAll(listOf("14:00:00 task 收到任务：a", "", "14:01:00 reminder b")).size)
    }
}

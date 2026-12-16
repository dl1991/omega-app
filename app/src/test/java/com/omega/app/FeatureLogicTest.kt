package com.omega.app

import com.omega.app.features.BrowserStore
import com.omega.app.features.CodeExtract
import com.omega.app.features.ScheduleStore
import com.omega.app.features.ScheduledTask
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class FeatureLogicTest {

    private fun tempDir(): File = Files.createTempDirectory("omega-features").toFile()

    // ---- BrowserStore.normalizeUrl ----

    @Test fun normalizeUrlAddsSchemeAndTidies() {
        assertEquals("https://example.com/path?q=1", BrowserStore.normalizeUrl("example.com/path?q=1"))
        assertEquals("https://example.com", BrowserStore.normalizeUrl("  HTTPS://Example.COM:443  "))
        assertEquals("http://example.com/a", BrowserStore.normalizeUrl("http://example.com:80/a"))
        assertEquals("https://example.com:8443/a", BrowserStore.normalizeUrl("example.com:8443/a"))
        assertEquals("https://cdn.example.com/x.js", BrowserStore.normalizeUrl("//cdn.example.com/x.js"))
        assertEquals("http://localhost:8080/admin", BrowserStore.normalizeUrl("localhost:8080/admin"))
        assertEquals("http://127.0.0.1:3000", BrowserStore.normalizeUrl("127.0.0.1:3000"))
        assertEquals("https://192.168.1.1", BrowserStore.normalizeUrl("192.168.1.1"))
        assertEquals("", BrowserStore.normalizeUrl("   "))
    }

    @Test fun normalizeUrlTreatsWordsAsSearch() {
        assertTrue(BrowserStore.normalizeUrl("omega app").startsWith("https://duckduckgo.com/?q=omega"))
        assertTrue(BrowserStore.normalizeUrl("天气预报").startsWith("https://duckduckgo.com/?q="))
    }

    // ---- BrowserStore 书签/历史 ----

    @Test fun bookmarksPersistDedupAndRemove() {
        val dir = tempDir()
        val store = BrowserStore(dir)
        store.addBookmark("示例\t站\n点", "example.com", atMillis = 1000)
        store.addBookmark("Omega", "https://omega.example.org", atMillis = 2000)
        // 同地址重复添加：更新标题并置顶，不产生第二条
        store.addBookmark("示例站（新）", "https://EXAMPLE.com", atMillis = 3000)

        val reopened = BrowserStore(dir) // 新实例读同一目录，验证真的落盘
        val list = reopened.listBookmarks()
        assertEquals(2, list.size)
        assertEquals("示例站（新）", list[0].title)
        assertEquals("https://example.com", list[0].url)
        assertTrue(File(dir, "bookmarks.txt").exists())
        assertTrue(reopened.isBookmarked("example.com"))

        assertTrue(reopened.removeBookmark("example.com"))
        assertFalse(reopened.removeBookmark("example.com"))
        assertEquals(1, reopened.listBookmarks().size)
        assertNull(reopened.addBookmark("空", "   "))
        dir.deleteRecursively()
    }

    @Test fun historyPersistsDedupLimitAndClear() {
        val dir = tempDir()
        val store = BrowserStore(dir)
        store.addHistory("", "a.example.com", atMillis = 1000) // 标题为空用主机名兜底
        store.addHistory("B 站", "b.example.com/page", atMillis = 2000)
        store.addHistory("A 站", "https://a.example.com", atMillis = 3000) // 去重置顶

        val list = BrowserStore(dir).listHistory()
        assertEquals(2, list.size)
        assertEquals("A 站", list[0].title)
        assertEquals("https://b.example.com/page", list[1].url)
        assertEquals(1, BrowserStore(dir).listHistory(limit = 1).size)
        assertTrue(File(dir, "history.txt").exists())

        store.clearHistory()
        assertEquals(0, BrowserStore(dir).listHistory().size)
        dir.deleteRecursively()
    }

    // ---- ScheduleStore ----

    @Test fun scheduledTasksPersistSortRemove() {
        val dir = tempDir()
        val store = ScheduleStore(dir)
        val late = store.add("晚间提醒\t带制表符", atMillis = 5000, repeatDaily = true)
        val early = store.add("早间提醒", atMillis = 1000)
        store.add(ScheduledTask("fixed-id", "固定任务", atMillis = 3000))

        val reopened = ScheduleStore(dir)
        val list = reopened.list()
        assertEquals(listOf(early.id, "fixed-id", late.id), list.map { it.id }) // 按时间升序
        assertEquals("晚间提醒\t带制表符", list[2].title)
        assertTrue(list[2].repeatDaily)
        assertFalse(list[0].repeatDaily)
        assertEquals(listOf(early.id, "fixed-id"), reopened.due(nowMillis = 3000).map { it.id })

        // 同 id 覆盖而不是新增
        reopened.add(ScheduledTask("fixed-id", "固定任务改名", atMillis = 3000))
        assertEquals(3, reopened.list().size)
        assertEquals("固定任务改名", reopened.list()[1].title)

        assertTrue(reopened.remove(early.id))
        assertFalse(reopened.remove(early.id))
        assertEquals(2, ScheduleStore(dir).list().size)
        dir.deleteRecursively()
    }

    @Test fun parseDelayMinutesExtractsDurations() {
        assertEquals(30L, ScheduleStore.parseDelayMinutes("30分钟后提醒我"))
        assertEquals(120L, ScheduleStore.parseDelayMinutes("2小时后开会"))
        assertEquals(90L, ScheduleStore.parseDelayMinutes("1小时30分钟后出发"))
        assertEquals(90L, ScheduleStore.parseDelayMinutes("1.5小时后"))
        assertEquals(30L, ScheduleStore.parseDelayMinutes("半小时后叫我"))
        assertEquals(15L, ScheduleStore.parseDelayMinutes("一刻钟后"))
        assertEquals(120L, ScheduleStore.parseDelayMinutes("两小时后"))
        assertEquals(15L, ScheduleStore.parseDelayMinutes("十五分钟后"))
        assertEquals(90L, ScheduleStore.parseDelayMinutes("90 min later"))
        assertEquals(120L, ScheduleStore.parseDelayMinutes("in 2 hours"))
        assertEquals(45L, ScheduleStore.parseDelayMinutes("45m 后提醒"))
    }

    @Test fun parseDelayMinutesRejectsClockTimesAndNoise() {
        assertNull(ScheduleStore.parseDelayMinutes("下午3点开会"))
        assertNull(ScheduleStore.parseDelayMinutes("3点30分集合"))
        assertNull(ScheduleStore.parseDelayMinutes("明天提醒我买菜"))
        assertNull(ScheduleStore.parseDelayMinutes("0分钟"))
        assertNull(ScheduleStore.parseDelayMinutes(""))
    }

    // ---- CodeExtract ----

    @Test fun extractCodeNearKeyword() {
        assertEquals("123456", CodeExtract.extractVerificationCode("【某平台】您的验证码是 123456，5分钟内有效，请勿泄露。"))
        assertEquals("654321", CodeExtract.extractVerificationCode("654321 是您的验证码，请勿告诉他人"))
        assertEquals("8888", CodeExtract.extractVerificationCode("校验码：8888"))
        assertEquals("123456", CodeExtract.extractVerificationCode("Your verification code is 123456."))
        assertEquals("123456", CodeExtract.extractVerificationCode("验证码 123 456，请查收"))
        // 关键词附近的码优先于文中其他数字（订单号在前也不能抢）
        assertEquals("246810", CodeExtract.extractVerificationCode("订单 20261216 已发货，取件验证码 246810"))
    }

    @Test fun extractCodeFallbacksAndRejectsNoise() {
        assertEquals("135790", CodeExtract.extractVerificationCode("【135790】请在页面输入"))
        assertEquals("112233", CodeExtract.extractVerificationCode("动态口令 112233 已生成")) // 无关键词时 6 位优先
        assertNull(CodeExtract.extractVerificationCode("您的订单将于2026年12月16日送达"))
        assertNull(CodeExtract.extractVerificationCode("客服电话 13812345678，工作日 9 点到 18 点"))
        assertNull(CodeExtract.extractVerificationCode("没有数字的一句话"))
        assertNull(CodeExtract.extractVerificationCode(""))
    }

    @Test fun maskEmailHidesLocalPart() {
        assertEquals("de***@gmail.com", CodeExtract.maskEmail("deningyang740@gmail.com"))
        assertEquals("a***@example.com", CodeExtract.maskEmail("ab@example.com"))
        assertEquals("a***", CodeExtract.maskEmail("abc"))
        assertEquals("", CodeExtract.maskEmail("  "))
    }

    @Test fun cleanDisplayAndExtractKey() {
        assertEquals("www.baidu.com", BrowserStore.cleanDisplayUrl("https://www.baidu.com/?intent=xxx&utm_source=a"))
        assertEquals("github.com/login", BrowserStore.cleanDisplayUrl("https://github.com/login?return_to=%2F"))
        val k = "sk-" + "a".repeat(24)
        assertEquals(k, CodeExtract.extractApiKey("your key is $k keep safe"))
        assertNull(CodeExtract.extractApiKey("no key here"))
    }
}

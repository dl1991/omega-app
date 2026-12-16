package com.omega.app

import com.omega.app.features.*
import org.junit.Assert.*
import org.junit.Test
import java.io.File
import java.nio.file.Files

class Omega24Test {
    private fun tempDir(): File = Files.createTempDirectory("omega24").toFile()

    @Test fun pluginJsonToolsAndApproval() {
        val store = PluginStore(tempDir())
        val r = store.importManifest("""{"name":"天气","desc":"查","permissions":["network"],"approval":"always","tools":[{"name":"查天气","kind":"http","method":"GET","url":"https://wttr.in/{args}?format=3","approval":"always"},{"name":"跑","kind":"script","script":"echo {args}"}]}""")
        assertTrue(r.isSuccess)
        val pl = r.getOrThrow()
        assertEquals(2, pl.tools.size); assertEquals(listOf("network"), pl.permissions)
        assertEquals(ApprovalTier.ALWAYS, pl.approval)
        assertEquals("查天气", store.findTool("查天气")!!.second.name)
        store.setApproval("天气", ApprovalTier.DENY)
        assertEquals(ApprovalTier.DENY, PluginStore(storeDirOf(store)).get("天气")!!.approval)
    }
    private fun storeDirOf(s: PluginStore): File {
        val f = PluginStore::class.java.getDeclaredField("dir"); f.isAccessible = true
        return f.get(s) as File
    }
    @Test fun pluginKvToolAndBadHttpRejected() {
        val store = PluginStore(tempDir())
        assertTrue(store.importManifest("name=脚本器\ntool=回显|script|echo {args}").isSuccess)
        assertEquals("script", store.get("脚本器")!!.tools[0].kind)
        assertTrue(store.importManifest("""{"name":"坏","tools":[{"name":"x","kind":"http","url":"ftp://x"}]}""").isFailure)
    }
    @Test fun skillImportTogglePrompt() {
        val store = SkillStore(tempDir())
        val sk = store.import("---\nname: 晨报技能\ndescription: 做晨报\n---\n# 晨报\n先看目标")
        assertEquals("晨报技能", sk.name); assertEquals("做晨报", sk.desc)
        assertTrue(store.enabledPrompt().contains("晨报技能"))
        store.setEnabled(sk.fileName, false)
        assertFalse(store.enabledPrompt().contains("晨报技能"))
        assertEquals(1, store.list().size)
    }
    @Test fun serviceCatalogAtLeast30AndSearch() {
        assertTrue(ServiceCatalog.items.size >= 30)
        assertTrue(ServiceCatalog.search("微信", "全部").any { it.id == "wechat" })
        assertTrue(ServiceCatalog.search("", "邮箱").size >= 3)
        assertTrue(ServiceCatalog.categories.contains("云厂商"))
    }
    @Test fun connectionMaskAndPersist() {
        val dir = tempDir(); val store = ConnectionStore(dir)
        store.set("github", "已登记 Key", "ghp_1234567890abcdef")
        val st = ConnectionStore(dir).all()["github"]!!
        assertFalse(st.maskedKey.contains("1234567890"))
        assertEquals("已登记 Key", st.status)
    }
    @Test fun proactiveDndWrap() {
        assertTrue(ProactiveStore.isDnd(23, 23, 7)); assertTrue(ProactiveStore.isDnd(3, 23, 7))
        assertFalse(ProactiveStore.isDnd(12, 23, 7)); assertTrue(ProactiveStore.isDnd(13, 12, 14))
        val store = ProactiveStore(tempDir())
        store.save(ProactiveConfig(enabled = true, dndStart = 22, dndEnd = 6))
        assertTrue(store.config().enabled); assertEquals(22, store.config().dndStart)
    }
    @Test fun rssParseAndFeedInterest() {
        val xml = """<rss><channel><item><title>安卓智能体新进展</title><link>https://example.com/1</link></item><item><title><![CDATA[天气不错]]></title><link>https://example.com/2</link></item></channel></rss>"""
        val items = RssParser.parse(xml, "example.com")
        assertEquals(2, items.size); assertEquals("安卓智能体新进展", items[0].title)
        val store = FeedStore(tempDir()); store.merge(items)
        store.update(items[0].id, liked = true, fav = true)
        assertTrue(store.list().first { it.id == items[0].id }.fav)
        assertTrue(store.interests().isNotEmpty())
        store.update(items[1].id, deleted = true)
        assertEquals(1, store.list().size)
    }
    @Test fun soulAppearanceUsagePlanEnv() {
        val dir = tempDir()
        SoulStore(dir).save(Soul("包子", "温柔", "简洁", "奶油"))
        assertTrue(SoulStore(dir).prompt().contains("包子"))
        AppearanceStore(dir).save(Appearance("深色", "粉", "深夜", 1.12f))
        assertEquals("深色", AppearanceStore(dir).load().mode)
        UsageStore(dir).record("Magpie", "auto", 100, 200)
        assertTrue(UsageStore(dir).summary()[0].contains("1 次"))
        val steps = Planner.make("先查资料，然后写代码，再测试")
        assertTrue(steps.size >= 3)
        PlanStore(dir).save("任务", steps); PlanStore(dir).toggle(0)
        assertTrue(PlanStore(dir).load().second[0].done)
        EnvStore(dir).set("MY_FLAG", "1"); assertEquals("1", EnvStore(dir).map()["MY_FLAG"])
    }
    @Test fun markdownBlocksInline() {
        val blocks = Markdown.blocks("# 标题\n- 一项 **粗**\n```\ncode\n```\n[链接](https://example.com)")
        assertEquals(listOf("h1", "list", "code", "para"), blocks.map { it.type })
        assertTrue(Markdown.inline("a **b** `c`").any { it.bold })
        assertTrue(Markdown.inline("[x](https://e.com)")[0].link.contains("e.com"))
    }
    @Test fun backupRoundTripSkipsAlpine() {
        val home = tempDir(); File(home, "memory.txt").writeText("记住")
        File(home, "alpine-rootfs/bin").mkdirs(); File(home, "alpine-rootfs/bin/sh").writeText("x")
        val zip = File(tempDir(), "b.zip")
        assertEquals(1, Backup.exportZip(home, zip))
        val home2 = tempDir()
        assertEquals(1, Backup.importZip(zip, home2))
        assertEquals("记住", File(home2, "memory.txt").readText())
        assertTrue(Backup.formatBytes(2048).contains("KB"))
    }
    @Test fun pairingCodeSixDigits() {
        val c = Pairing.newCode(); assertEquals(6, c.length); assertTrue(c.all { it.isDigit() })
    }
}

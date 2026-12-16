package com.omega.app

import com.omega.app.data.ChatSession
import com.omega.app.data.ModelCatalog
import com.omega.app.data.SessionStore
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class SessionModelTest {
    @Test fun sessionPersistSearchRenameDelete() {
        val dir = Files.createTempDirectory("omega-sessions").toFile()
        val store = SessionStore(dir)
        val a = store.create("新会话")
        store.save(ChatSession(a.id, "买菜清单", 1000, listOf("主人" to "明天买菜", "核心" to "记下了")))
        val b = store.create("编程")
        store.save(ChatSession(b.id, "编程", 2000, listOf("主人" to "写个脚本")))
        assertEquals(2, store.list().size)
        assertEquals("买菜清单", store.load(a.id)?.title)
        assertEquals("明天买菜", store.load(a.id)?.messages?.first()?.second)
        assertEquals(1, store.search("买菜").size)
        assertEquals(1, store.search("脚本").size)
        store.rename(a.id, "生活")
        assertEquals("生活", store.load(a.id)?.title)
        store.delete(b.id)
        assertEquals(1, store.list().size)
        dir.deleteRecursively()
    }

    @Test fun parseModelsAndMask() {
        val json = """{"data":[{"id":"gpt-4o-mini"},{"id":"deepseek-chat"},{"id":"gpt-4o-mini"}]}"""
        assertEquals(listOf("gpt-4o-mini", "deepseek-chat"), ModelCatalog.parseModelIds(json))
        assertTrue(ModelCatalog.maskKey("sk-1234567890").contains("••••"))
        assertTrue(!ModelCatalog.maskKey("sk-1234567890").contains("123456"))
        assertEquals("Magpie 本机网关", ModelCatalog.presets.first().name)
        assertTrue(ModelCatalog.presets.size >= 14)
    }

    @Test fun providerPresetsAlignOldFields() {
        val byId = ModelCatalog.presets.associateBy { it.id }
        // 旧包 13 家逐项在，字段对齐
        listOf("groq","gemini","zhipu","openrouter","siliconflow","cloudflare","qianfan",
            "hunyuan","deepseek","moonshot","dashscope","ark","coze").forEach {
            assertTrue("missing $it", byId.containsKey(it))
        }
        assertEquals("https://api.deepseek.com/v1", byId["deepseek"]!!.effectiveBaseUrl())
        assertTrue(byId["cloudflare"]!!.needsAccountId)
        assertEquals("oauth_pkce", byId["openrouter"]!!.auth)
        assertEquals("free", byId["groq"]!!.group)
        assertEquals("official", byId["ark"]!!.group)
        assertTrue(ModelCatalog.groupSeeds.size == 6)
    }
}

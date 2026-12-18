package com.omega.app

import com.omega.app.data.ModelCatalog
import com.omega.app.features.UsageStore
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class ModelUiLogicTest {
    @Test fun tagsByName() {
        assertTrue(ModelCatalog.modelTags("deepseek-reasoner").contains("推理"))
        assertTrue(ModelCatalog.modelTags("qwen2.5-coder-32b").contains("代码"))
        assertTrue(ModelCatalog.modelTags("gpt-4o-mini").contains("多模态"))
        assertTrue(ModelCatalog.modelTags("glm-4-flash").contains("低价"))
        assertTrue(ModelCatalog.matchesFilter("deepseek-v3", "最新", false))
        assertTrue(ModelCatalog.matchesFilter("anything", "全部", false))
        assertTrue(ModelCatalog.matchesFilter("anything", "推荐", true))
        assertFalse(ModelCatalog.matchesFilter("anything", "推荐", false))
    }
    @Test fun countAndInitials() {
        assertEquals("842", ModelCatalog.formatCount(842))
        assertEquals("1.2k", ModelCatalog.formatCount(1200))
        assertEquals("DS", ModelCatalog.initials("DeepSeek"))
        assertEquals("GG", ModelCatalog.initials("Google Gemini (AI Studio)"))
    }
    @Test fun oldSourceRankAggregator() {
        assertTrue(ModelCatalog.isOldModel("deepseek-v2-lite"))
        // 主人点名的旧版号默认折叠（如 ds v4.1 一类）
        assertTrue(ModelCatalog.isOldModel("deepseek-v4.1"))
        assertTrue(ModelCatalog.isOldModel("ds-v4.1"))
        assertFalse(ModelCatalog.isOldModel("deepseek-chat"))
        // 聚合入口按来源前缀分子供应商
        assertEquals("openai", ModelCatalog.sourceOf("openai/gpt-oss-120b"))
        assertEquals("自动选模", ModelCatalog.sourceOf("auto"))
        assertTrue(ModelCatalog.isOldModel("gpt-3.5-turbo"))
        assertTrue(ModelCatalog.isOldModel("gpt-4"))
        assertFalse(ModelCatalog.isOldModel("gpt-4o"))
        assertFalse(ModelCatalog.isOldModel("deepseek-chat"))
        assertFalse(ModelCatalog.isOldModel("glm-4-flash"))
        assertEquals("OpenAI", ModelCatalog.sourceOf("gpt-4o"))
        assertEquals("Anthropic", ModelCatalog.sourceOf("claude-sonnet-4"))
        assertEquals("deepseek-ai", ModelCatalog.sourceOf("deepseek-ai/DeepSeek-R1"))
        assertEquals("DeepSeek", ModelCatalog.sourceOf("deepseek-reasoner"))
        assertTrue(ModelCatalog.isAggregator(
            com.omega.app.data.Provider("magpie", "Magpie 本机网关", "local")))
        assertFalse(ModelCatalog.isAggregator(
            com.omega.app.data.Provider("deepseek", "DeepSeek", "official")))
        // 收藏 > 当前 > 常用 > 新版 > 旧模型
        val fav = ModelCatalog.modelRank("x-model", true, false, false, 0)
        val cur = ModelCatalog.modelRank("x-model", false, true, false, 0)
        val used = ModelCatalog.modelRank("x-model", false, false, false, 50)
        val fresh = ModelCatalog.modelRank("deepseek-v3", false, false, false, 0)
        val old = ModelCatalog.modelRank("deepseek-v2", false, false, false, 0)
        assertTrue(fav > cur && cur > used && fresh > old)
    }
    @Test fun usageCounts() {
        val dir = Files.createTempDirectory("omega-usage").toFile()
        val store = UsageStore(dir)
        val now = System.currentTimeMillis()
        File(dir, "usage.txt").writeText(
            "$now|DeepSeek|deepseek-chat|10|20\n$now|DeepSeek|deepseek-chat|10|20\n" +
            "${now - 40L * 24 * 3600 * 1000}|Groq|gpt-oss|10|20\n")
        assertEquals(2, store.providerCounts()["DeepSeek"])
        assertEquals(1, store.providerCounts()["Groq"])
        assertEquals(2, store.monthCount(now))
    }
}

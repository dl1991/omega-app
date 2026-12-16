package com.omega.app.data

import org.json.JSONArray
import org.json.JSONObject

/**
 * 供应商结构照旧版 omega providers.json 字段对齐：
 * id/name/group(free|official|local|custom)/protocol/auth/baseUrl/appendV1/
 * models/keyUrl/docUrl/note/needsAccountId。预置只是种子，全部可增删改，
 * 模型以接口 /models 动态拉取为准，预置 models 仅作默认参考。
 */
data class Provider(
    val id: String,
    val name: String,
    val group: String = "custom",
    val protocol: String = "openai",
    val auth: String = "api_key",
    val baseUrl: String = "",
    val appendV1: Boolean = false,
    val models: List<String> = emptyList(),
    val defaultModel: String = "",
    val keyUrl: String = "",
    val docUrl: String = "",
    val note: String = "",
    val needsAccountId: Boolean = false
) {
    /** 实际请求地址：appendV1 时补 /v1（照旧包 DeepSeek 规则）。 */
    fun effectiveBaseUrl(): String {
        val b = baseUrl.trim().trimEnd('/')
        return if (appendV1 && b.isNotEmpty() && !b.endsWith("/v1")) "$b/v1" else b
    }

    fun toJson(): JSONObject = JSONObject().apply {
        put("id", id); put("name", name); put("group", group); put("protocol", protocol)
        put("auth", auth); put("baseUrl", baseUrl); put("appendV1", appendV1)
        put("models", JSONArray(models)); put("defaultModel", defaultModel)
        put("keyUrl", keyUrl); put("docUrl", docUrl); put("note_zh", note)
        put("needsAccountId", needsAccountId)
    }

    companion object {
        fun fromJson(o: JSONObject): Provider {
            val models = mutableListOf<String>()
            val arr = o.optJSONArray("models")
            if (arr != null) for (i in 0 until arr.length()) models.add(arr.optString(i))
            return Provider(
                id = o.optString("id", o.optString("name")),
                name = o.optString("name"),
                group = o.optString("group", "custom"),
                protocol = o.optString("protocol", "openai"),
                auth = o.optString("auth", "api_key"),
                baseUrl = o.optString("baseUrl", o.optString("altBaseUrl", "")),
                appendV1 = o.optBoolean("appendV1", false),
                models = models,
                defaultModel = o.optString("defaultModel", models.firstOrNull() ?: ""),
                keyUrl = o.optString("keyUrl"),
                docUrl = o.optString("docUrl"),
                note = o.optString("note_zh", o.optString("note", "")),
                needsAccountId = o.optBoolean("needsAccountId", false)
            )
        }
    }
}

object ModelCatalog {
    /** 种子预置：Magpie 本机 + 旧包 13 家逐项对齐（字段与默认模型照旧包）。 */
    val presets = listOf(
        Provider("magpie", "Magpie 本机网关", "local", "openai", "none",
            "http://127.0.0.1:3425/v1", models = listOf("auto"), defaultModel = "auto",
            note = "本机网关，一个入口自动选模，可不填 Key。"),
        Provider("groq", "Groq", "free", "openai", "api_key",
            "https://api.groq.com/openai/v1",
            models = listOf("openai/gpt-oss-120b", "openai/gpt-oss-20b"),
            keyUrl = "https://console.groq.com/keys", docUrl = "https://console.groq.com/docs/rate-limits",
            note = "免费计划按模型限速，无需信用卡。以控制台为准。"),
        Provider("gemini", "Google Gemini (AI Studio)", "free", "gemini", "api_key",
            "https://generativelanguage.googleapis.com/v1beta/openai/",
            keyUrl = "https://aistudio.google.com/apikey", docUrl = "https://ai.google.dev/gemini-api/docs/openai",
            note = "AI Studio 免费层：部分 Flash 模型免费，限额以 AI Studio 显示为准。模型从接口拉取。"),
        Provider("zhipu", "智谱 GLM-4-Flash", "free", "openai", "api_key",
            "https://open.bigmodel.cn/api/paas/v4",
            models = listOf("glm-4-flash", "glm-4-flash-250414"),
            keyUrl = "https://bigmodel.cn/usercenter/proj-mgmt/apikeys",
            note = "GLM-4-Flash 系列官方免费（有并发限制）。"),
        Provider("openrouter", "OpenRouter (:free 模型)", "free", "openrouter", "oauth_pkce",
            "https://openrouter.ai/api/v1", models = listOf("openrouter/free"),
            keyUrl = "https://openrouter.ai/settings/keys", docUrl = "https://openrouter.ai/docs/api_reference/limits",
            note = ":free 模型有速率限制，额度以控制台为准。"),
        Provider("siliconflow", "硅基流动 SiliconFlow", "free", "openai", "api_key",
            "https://api.siliconflow.cn/v1",
            models = listOf("Qwen/Qwen3-8B", "THUDM/GLM-4-9B-0414", "deepseek-ai/DeepSeek-R1-0528-Qwen3-8B"),
            keyUrl = "https://cloud.siliconflow.cn/account/ak", docUrl = "https://siliconflow.cn/pricing",
            note = "标记免费的模型调用免费（需实名），名单常变以价格页为准。"),
        Provider("cloudflare", "Cloudflare Workers AI", "free", "openai", "api_key",
            "https://api.cloudflare.com/client/v4/accounts/{ACCOUNT_ID}/ai/v1",
            models = listOf("@cf/openai/gpt-oss-120b"), needsAccountId = true,
            keyUrl = "https://dash.cloudflare.com/?to=/:account/ai/workers-ai",
            note = "每天免费额度以控制台为准。把地址里 {ACCOUNT_ID} 换成你的 Account ID。"),
        Provider("qianfan", "百度千帆 ERNIE Speed/Lite", "free", "openai", "api_key",
            "https://qianfan.baidubce.com/v2",
            models = listOf("ernie-speed-8k", "ernie-lite-8k", "ernie-tiny-8k"),
            note = "ERNIE Speed/Lite 系列，额度以千帆控制台为准。"),
        Provider("hunyuan", "腾讯混元", "official", "openai", "api_key",
            "https://api.hunyuan.cloud.tencent.com/v1",
            models = listOf("hunyuan-lite", "hunyuan-turbos-latest"),
            note = "混元官方接口，模型从接口拉取。"),
        Provider("deepseek", "DeepSeek", "official", "openai", "api_key",
            "https://api.deepseek.com", appendV1 = true,
            models = listOf("deepseek-chat", "deepseek-reasoner"),
            note = "地址自动补 /v1（照旧包 appendV1 规则）。"),
        Provider("moonshot", "Moonshot / Kimi", "official", "openai", "api_key",
            "https://api.moonshot.cn/v1",
            note = "模型从接口拉取动态选。"),
        Provider("dashscope", "通义 DashScope（兼容模式）", "official", "openai", "api_key",
            "https://dashscope.aliyuncs.com/compatible-mode/v1",
            note = "兼容模式接口，模型从接口拉取。"),
        Provider("ark", "火山方舟 Volcengine Ark", "official", "openai", "api_key",
            "https://ark.cn-beijing.volces.com/api/v3",
            note = "模型从接口拉取，接入点 ID 也可手动填。"),
        Provider("coze", "扣子 Coze OpenAPI", "official", "custom", "api_key",
            "https://api.coze.cn",
            note = "custom 协议，非标准 OpenAI 兼容，模型手动填。"),
    )

    /** 模型组按用途映射的默认种子，可改。 */
    val groupSeeds = listOf(
        "auto" to "auto", "fast" to "auto", "smart" to "auto",
        "code" to "auto", "vision" to "auto", "cheap" to "auto"
    )
    val groupLabels = mapOf(
        "auto" to "自动选", "fast" to "快速", "smart" to "聪明",
        "code" to "编程", "vision" to "看图", "cheap" to "省钱"
    )

    fun parseModelIds(json: String): List<String> =
        Regex(""""id"\s*:\s*"([^"]+)"""").findAll(json).map { it.groupValues[1] }
            .filter { it.isNotBlank() }.distinct().toList()

    /** 模型列表筛选：按模型名特征分类（接口不返回能力字段，名称启发式，明说不编造价格/上下文）。 */
    fun modelTags(id: String): List<String> {
        val s = id.lowercase(); val out = mutableListOf<String>()
        if (listOf("reason", "thinking", "qwq", "-r1", "r1-", "o1", "o3", "o4").any { s.contains(it) }) out.add("推理")
        if (listOf("code", "coder", "devstral", "starcoder").any { s.contains(it) }) out.add("代码")
        if (listOf("vision", "-vl", "vl-", "gpt-4o", "gemini", "image", "multimodal", "omni").any { s.contains(it) }) out.add("多模态")
        if (listOf("mini", "flash", "lite", "cheap", "free", "haiku", "small", "tiny", "nano", "8b", "7b").any { s.contains(it) }) out.add("低价")
        if (listOf("latest", "preview", "2025", "2026", "v3", "v4", "turbo", "max", "pro").any { s.contains(it) }) out.add("最新")
        return out
    }
    fun matchesFilter(id: String, filter: String, recommended: Boolean): Boolean = when (filter) {
        "全部" -> true
        "推荐" -> recommended
        else -> modelTags(id).contains(filter)
    }
    fun formatCount(n: Int): String = when {
        n >= 10000 -> String.format("%.1fw", n / 10000.0)
        n >= 1000 -> String.format("%.1fk", n / 1000.0)
        else -> n.toString()
    }
    fun initials(name: String): String {
        val words = name.split(Regex("[\\s/\\-()]+")).filter { it.isNotBlank() }
        val caps = name.filter { it.isUpperCase() }
        return when {
            words.size >= 2 && words[0].first().isLetter() && words[1].first().isLetter() ->
                ("" + words[0].first() + words[1].first()).uppercase()
            caps.length >= 2 -> caps.take(2)
            else -> name.take(2)
        }
    }

    fun maskKey(key: String): String = when {
        key.isBlank() -> "未填 Key"
        key.length <= 8 -> "已填 Key ••••"
        else -> "已填 Key " + key.take(3) + "••••" + key.takeLast(2)
    }
}

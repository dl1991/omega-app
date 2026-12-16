package com.omega.app.data

data class ProviderPreset(val name: String, val baseUrl: String, val defaultModel: String)

/** 预置供应商：结构参考旧包 providers.json（13 家）+ Magpie 本机网关默认。均为 OpenAI 兼容地址。 */
object ModelCatalog {
    val presets = listOf(
        ProviderPreset("Magpie 本机网关", "http://127.0.0.1:3425/v1", "auto"),
        ProviderPreset("Groq", "https://api.groq.com/openai/v1", "llama-3.3-70b-versatile"),
        ProviderPreset("Google Gemini", "https://generativelanguage.googleapis.com/v1beta/openai", "gemini-2.5-flash"),
        ProviderPreset("智谱 GLM", "https://open.bigmodel.cn/api/paas/v4", "glm-4-flash"),
        ProviderPreset("OpenRouter", "https://openrouter.ai/api/v1", "openrouter/auto"),
        ProviderPreset("硅基流动 SiliconFlow", "https://api.siliconflow.cn/v1", "Qwen/Qwen2.5-7B-Instruct"),
        ProviderPreset("Cloudflare Workers AI", "https://api.cloudflare.com/client/v4/accounts/{ACCOUNT_ID}/ai/v1", "@cf/meta/llama-3.1-8b-instruct"),
        ProviderPreset("百度千帆", "https://qianfan.baidubce.com/v2", "ernie-speed-128k"),
        ProviderPreset("腾讯混元", "https://api.hunyuan.cloud.tencent.com/v1", "hunyuan-lite"),
        ProviderPreset("DeepSeek", "https://api.deepseek.com", "deepseek-chat"),
        ProviderPreset("Moonshot / Kimi", "https://api.moonshot.cn/v1", "moonshot-v1-8k"),
        ProviderPreset("通义 DashScope", "https://dashscope.aliyuncs.com/compatible-mode/v1", "qwen-turbo"),
        ProviderPreset("火山方舟 Ark", "https://ark.cn-beijing.volces.com/api/v3", "doubao-1-5-lite-32k-250115"),
        ProviderPreset("OpenAI", "https://api.openai.com/v1", "gpt-4o-mini"),
    )

    /** 解析 OpenAI 兼容 /models 响应，取 data[].id。 */
    fun parseModelIds(json: String): List<String> =
        Regex(""""id"\s*:\s*"([^"]+)"""").findAll(json).map { it.groupValues[1] }
            .filter { it.isNotBlank() }.distinct().toList()

    fun maskKey(key: String): String = when {
        key.isBlank() -> "未填 Key"
        key.length <= 8 -> "已填 Key ••••"
        else -> "已填 Key " + key.take(3) + "••••" + key.takeLast(2)
    }
}

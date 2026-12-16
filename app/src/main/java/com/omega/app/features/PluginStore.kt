package com.omega.app.features

import java.io.File
import java.util.Base64

/** 已装插件（装备包）：manifest 保留导入原文，failures 连续失败计数，满 3 次熔断停用。 */
data class PluginInfo(
    val name: String,
    val desc: String = "",
    val enabled: Boolean = true,
    val failures: Int = 0,
    val manifest: String = "",
    val tools: List<PluginTool> = emptyList(),
    val permissions: List<String> = emptyList(),
    val approval: ApprovalTier = ApprovalTier.ASK,
)

/**
 * 插件清单存储：持久化到 dir/plugins.txt（字段 Base64，避分隔符冲突）。
 * 导入支持两种清单：key=value 行（name=/desc=，也认 名称=/描述=）或简单 JSON 字段
 * （{"name":"...","desc":"..."}，desc 也认 description）。纯 Kotlin，不依赖 Android/org.json。
 * 预检：清单里出现危险权限词（发送/删除/花钱/改权限）必须带审批标记
 * （需审批 / requiresApproval / approval=true 任一），否则拒绝导入。
 */
class PluginStore(private val dir: File) {
    private val file = File(dir, "plugins.txt")
    private val plugins = linkedMapOf<String, PluginInfo>()

    init {
        dir.mkdirs()
        load()
    }

    fun list(): List<PluginInfo> = plugins.values.toList()

    fun get(name: String): PluginInfo? = plugins[name]

    /** 解析并导入清单；同名覆盖（状态重置）。预检不过或缺名字返回 failure，原因在 exception.message。 */
    fun importManifest(text: String): Result<PluginInfo> {
        val fields = parseFields(text)
        val info = PluginInfo(
            name = fields["name"].orEmpty().trim(),
            desc = fields["desc"].orEmpty().trim(),
            manifest = text.trim(),
            tools = PluginManifestParse.parseTools(text),
            permissions = PluginManifestParse.parsePermissions(text),
            approval = PluginManifestParse.pluginTier(text),
        )
        val problems = precheck(info)
        if (problems.isNotEmpty()) {
            return Result.failure(IllegalArgumentException(problems.joinToString("；")))
        }
        plugins[info.name] = info
        save()
        return Result.success(info)
    }

    /** 装前预检：返回问题列表，空 = 通过。危险词扫整份 manifest 原文。 */
    fun precheck(info: PluginInfo): List<String> {
        val problems = mutableListOf<String>()
        if (info.name.isBlank()) problems.add("缺插件名（name=）")
        info.tools.forEach { t ->
            if (t.kind == "http" && !t.url.startsWith("http")) problems.add("工具「${t.name}」http 地址不合法")
            if (t.kind == "script" && t.script.isBlank()) problems.add("工具「${t.name}」脚本为空")
        }
        val hits = DANGEROUS_WORDS.filter { info.manifest.contains(it) }
        if (hits.isNotEmpty() && !hasApprovalMark(info.manifest)) {
            problems.add("含危险权限词「${hits.joinToString("、")}」，清单须带审批标记（需审批）")
        }
        return problems
    }

    /** 启停切换；找不到返回 null。手动重新启用即复位熔断（failures 清零）。 */
    fun toggle(name: String): PluginInfo? {
        val cur = plugins[name] ?: return null
        val next = if (cur.enabled) cur.copy(enabled = false)
        else cur.copy(enabled = true, failures = 0)
        plugins[name] = next
        save()
        return next
    }

    fun setEnabled(name: String, enabled: Boolean): PluginInfo? {
        val cur = plugins[name] ?: return null
        val next = cur.copy(enabled = enabled, failures = if (enabled) 0 else cur.failures)
        plugins[name] = next
        save()
        return next
    }

    /** 记一次失败；连续满 3 次熔断自动停用。找不到返回 null。 */
    fun recordFailure(name: String): PluginInfo? {
        val cur = plugins[name] ?: return null
        val n = cur.failures + 1
        val next = cur.copy(failures = n, enabled = cur.enabled && n < MAX_FAILURES)
        plugins[name] = next
        save()
        return next
    }

    /** 成功一次即清零连续失败计数（已熔断的不自动复活，须手动 toggle）。 */
    fun recordSuccess(name: String): PluginInfo? {
        val cur = plugins[name] ?: return null
        val next = cur.copy(failures = 0)
        plugins[name] = next
        save()
        return next
    }

    fun setApproval(name: String, tier: ApprovalTier): PluginInfo? {
        val cur = plugins[name] ?: return null
        val next = cur.copy(approval = tier); plugins[name] = next; save(); return next
    }
    fun allTools(): List<Pair<PluginInfo, PluginTool>> =
        list().filter { it.enabled }.flatMap { pl -> pl.tools.map { pl to it } }
    fun findTool(toolName: String): Pair<PluginInfo, PluginTool>? =
        allTools().firstOrNull { it.second.name == toolName }
    fun remove(name: String): Boolean {
        if (plugins.remove(name) == null) return false
        save()
        return true
    }

    // ---- 清单解析 ----

    private fun parseFields(text: String): Map<String, String> {
        val t = text.trim()
        return if (t.startsWith("{")) parseJsonFields(t) else parseKeyValue(t)
    }

    private fun parseKeyValue(text: String): Map<String, String> {
        val out = mutableMapOf<String, String>()
        text.lineSequence().forEach { raw ->
            val line = raw.trim()
            val eq = line.indexOfFirst { it == '=' || it == ':' || it == '：' }
            if (eq <= 0) return@forEach
            val key = when (line.substring(0, eq).trim().lowercase()) {
                "name", "名称", "插件名" -> "name"
                "desc", "description", "描述", "说明" -> "desc"
                else -> return@forEach
            }
            out[key] = line.substring(eq + 1).trim().trim('"', '\'')
        }
        return out
    }

    /** 只抽简单字符串字段，不做完整 JSON 解析；支持 \" \\ \n 等常见转义。 */
    private fun parseJsonFields(text: String): Map<String, String> {
        val out = mutableMapOf<String, String>()
        val re = Regex(""""(name|desc|description)"\s*:\s*"((?:\\.|[^"\\])*)"""")
        re.findAll(text).forEach { m ->
            val key = if (m.groupValues[1] == "name") "name" else "desc"
            out.putIfAbsent(key, unescapeJson(m.groupValues[2]))
        }
        return out
    }

    private fun unescapeJson(s: String): String = buildString {
        var i = 0
        while (i < s.length) {
            val c = s[i]
            if (c == '\\' && i + 1 < s.length) {
                when (val n = s[i + 1]) {
                    'n' -> append('\n'); 't' -> append('\t'); 'r' -> append('\r')
                    'u' -> {
                        val hex = s.substring(i + 2, minOf(i + 6, s.length))
                        hex.toIntOrNull(16)?.let { append(it.toChar()) }
                        i += 4
                    }
                    else -> append(n)
                }
                i += 2
            } else {
                append(c); i++
            }
        }
    }

    private fun hasApprovalMark(manifest: String): Boolean {
        val compact = manifest.replace(Regex("\\s+"), "").lowercase()
        return compact.contains("需审批") || compact.contains("需要审批") ||
            compact.contains("requiresapproval") || compact.contains("requires_approval") ||
            compact.contains("approval=true") || compact.contains("approval:true")
    }

    // ---- 持久化：每行 name\t desc\t enabled\t failures\t manifest，文本字段 Base64 ----

    private fun enc(s: String) = Base64.getEncoder().encodeToString(s.toByteArray(Charsets.UTF_8))
    private fun dec(s: String) = String(Base64.getDecoder().decode(s), Charsets.UTF_8)

    private fun load() {
        if (!file.exists()) return
        file.readLines().filter { it.isNotBlank() }.forEach { line ->
            runCatching {
                val p = line.split("\t")
                val info = PluginInfo(
                    name = dec(p[0]),
                    desc = dec(p.getOrElse(1) { "" }),
                    enabled = p.getOrElse(2) { "1" } == "1",
                    failures = p.getOrElse(3) { "0" }.toIntOrNull() ?: 0,
                    manifest = dec(p.getOrElse(4) { "" }),
                ).let { it.copy(tools = PluginManifestParse.parseTools(it.manifest),
                    permissions = PluginManifestParse.parsePermissions(it.manifest),
                    approval = p.getOrElse(5) { "" }.let { a ->
                        if (a.isBlank()) PluginManifestParse.pluginTier(it.manifest)
                        else PluginManifestParse.tierOf(a) }) }
                if (info.name.isNotBlank()) plugins[info.name] = info
            }
        }
    }

    private fun save() {
        val body = plugins.values.joinToString("\n") { p ->
            listOf(enc(p.name), enc(p.desc), if (p.enabled) "1" else "0",
                p.failures.toString(), enc(p.manifest), p.approval.name.lowercase()).joinToString("\t")
        }
        val tmp = File(dir, "plugins.tmp")
        tmp.writeText(if (body.isEmpty()) "" else body + "\n")
        if (!tmp.renameTo(file)) { // 极少数文件系统 rename 覆盖失败时兜底直写
            file.writeText(tmp.readText()); tmp.delete()
        }
    }

    companion object {
        const val MAX_FAILURES = 3
        val DANGEROUS_WORDS = listOf("发送", "删除", "花钱", "改权限")
    }
}

package com.omega.app.core

/**
 * 插件重整为装备包：清单声明权限，装前预检，生成子智能体，失败熔断。
 * 不写死域名名单，主人的插件主人说了算；唯一底线隐私。
 */
data class PluginManifest(
    val name: String,
    val version: String,
    val role: String,
    val permissions: List<String>,
    val tools: List<String>,
)

class PluginHost {
    private val plugins = mutableMapOf<String, PluginManifest>()
    private val failures = mutableMapOf<String, Int>()
    private val disabled = mutableSetOf<String>()

    /** 装前预检：缺项说清，不合格不装。 */
    fun precheck(manifest: PluginManifest): List<String> {
        val problems = mutableListOf<String>()
        if (manifest.name.isBlank()) problems.add("缺插件名")
        if (manifest.version.isBlank()) problems.add("缺版本号")
        if (manifest.role.isBlank()) problems.add("缺子智能体角色")
        if (manifest.tools.isEmpty()) problems.add("未声明工具")
        return problems
    }

    fun install(manifest: PluginManifest): Boolean {
        if (precheck(manifest).isNotEmpty()) return false
        plugins[manifest.name] = manifest
        return true
    }

    fun reportFailure(name: String) {
        val n = (failures[name] ?: 0) + 1
        failures[name] = n
        if (n >= 3) disabled.add(name) // 熔断
    }

    fun isEnabled(name: String): Boolean = name in plugins && name !in disabled
    fun list(): List<PluginManifest> = plugins.values.toList()
}

/** 转化层：旧模块格式转核心原生形态，转完拆适配，不留永久翻译。 */
object Transformer {
    fun legacyPathsToDataHome(legacyPath: String): String = when {
        legacyPath.contains("sandbox") -> "omega-home/sandbox"
        legacyPath.contains("memory") -> "omega-home/memory.txt"
        legacyPath.contains("plugin") -> "omega-home/skills"
        else -> "omega-home"
    }

    fun mergePrompts(fragments: List<String>): String =
        fragments.map { it.trim() }.filter { it.isNotEmpty() }.distinct().joinToString("\n")
}

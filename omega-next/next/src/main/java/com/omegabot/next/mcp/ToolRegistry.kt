package com.omegabot.next.mcp

// 【新增】38 个工具的注册 / 分组 / 权限分级。
// 原则：不在代码里写死 38 个名字 —— 连上后 tools/list 动态拿，按“服务端 annotations 优先、名字规则兜底”分级，
// chrome-devtools-mcp 升级加减工具也不用改代码。注册到 agent 的工具名统一加前缀 cloud_chrome__，避免与本机 browser 工具撞名。
//
// 分级（只落实主人定的两条：私人信息不外泄、不可逆操作先问；不加别的限制清单）：
//  AUTO     观察类：list_* / get_* / take_* / wait_for / performance_analyze_*  —— 直接执行
//  AUTO     交互类：navigate / new_page / select_page / click / fill / hover / drag / press_key / emulate / resize / trace
//  CONFIRM  upload_file（会把手机本地文件传到云端 = 私人信息出手机）、服务端标 destructiveHint=true 的工具
//           → 执行前弹一次确认卡（同任务内同参数只问一次）

enum class ToolGroup(val zh: String) { PAGES("页面"), INPUT("交互"), OBSERVE("观察"), SCRIPT("脚本"), PERF("性能"), EMULATE("仿真"), OTHER("其他") }
enum class ToolTier { AUTO, CONFIRM }

data class RegisteredTool(val info: McpToolInfo, val agentName: String, val group: ToolGroup, val tier: ToolTier)

object ToolRegistry {
    const val PREFIX = "cloud_chrome__"

    fun group(name: String): ToolGroup = when {
        name.startsWith("performance_") -> ToolGroup.PERF
        name in setOf("emulate", "resize_page") || name.startsWith("emulate_") -> ToolGroup.EMULATE
        name == "evaluate_script" -> ToolGroup.SCRIPT
        name.endsWith("_page") || name == "list_pages" || name == "navigate_page_history" -> ToolGroup.PAGES
        name.startsWith("take_") || name.startsWith("list_") || name.startsWith("get_") || name == "wait_for" -> ToolGroup.OBSERVE
        name in setOf("click", "fill", "fill_form", "hover", "drag", "press_key", "upload_file", "handle_dialog") -> ToolGroup.INPUT
        else -> ToolGroup.OTHER
    }

    fun tier(t: McpToolInfo): ToolTier = when {
        t.destructiveHint == true -> ToolTier.CONFIRM
        t.name == "upload_file" -> ToolTier.CONFIRM
        else -> ToolTier.AUTO
    }

    fun register(tools: List<McpToolInfo>): List<RegisteredTool> =
        tools.map { RegisteredTool(it, PREFIX + it.name, group(it.name), tier(it)) }
            .sortedWith(compareBy({ it.group.ordinal }, { it.info.name }))

    /** 给 agent 的工具描述补一句环境事实（不是限制）：云浏览器是空档案。 */
    fun agentDescription(t: RegisteredTool) =
        "[云浏览器·${t.group.zh}] ${t.info.description}\n注意：云端 Chrome 是全新空档案，没有手机上的任何登录态。"
}

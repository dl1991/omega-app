package com.omegabot.next.mcp

// 【新增】云浏览器插件 UI（沿用过程卡视觉）：
//  1) CloudChromeSettings —— “插件 › 云浏览器”配置页：HTTPS 地址 + Bearer 令牌（密码框，只写不回显，
//     存本机加密；页面只显示“已保存 ••••”），“测试连接”= initialize + tools/list，显示 工具数/分组/协议版本。
//  2) McpToolCard —— 对话流里的工具结果卡：工具胶囊（分组·名）+ 耗时 + 状态点；
//     文本结果默认折叠 6 行；截图缩略图（点开全屏，可双指缩放由宿主图片查看器承担）；错误卡给原因+下一步。

import android.graphics.BitmapFactory
import android.util.Base64
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.omegabot.next.design.*

@Composable
fun CloudChromeSettings(
    savedUrl: String?, hasToken: Boolean,
    onSave: (url: String, token: String?) -> String?,      // 返回错误文案或 null
    onTest: () -> Unit, testState: UiLoad<String>?,         // Ready("38 个工具 · 6 组 · 协议 2025-06-18")
    onClear: () -> Unit,
) {
    val p = LocalOmegaPalette.current
    var url by remember { mutableStateOf(savedUrl.orEmpty()) }
    var token by remember { mutableStateOf("") }
    var err by remember { mutableStateOf<String?>(null) }
    OmegaSectionTitle("云浏览器（Chrome DevTools MCP）")
    OmegaGroup {
        Field("服务地址", url, { url = it }, "https://你的云电脑域名/mcp", secret = false)
        Field("访问令牌", token, { token = it }, if (hasToken) "已保存 ••••（留空则不修改）" else "粘贴 Bearer 令牌", secret = true)
    }
    err?.let { Text(it, color = p.bad, fontSize = OmegaType.caption, modifier = Modifier.padding(horizontal = OmegaSpace.m + 4.dp, vertical = 6.dp)) }
    Row(Modifier.padding(OmegaSpace.m), horizontalArrangement = Arrangement.spacedBy(OmegaSpace.xs)) {
        OmegaPill("保存", PillKind.Primary) { err = onSave(url, token.ifBlank { null }); if (err == null) token = "" }
        OmegaPill("测试连接", onClick = onTest)
        OmegaPill("清除", PillKind.Danger, onClick = onClear)
    }
    when (testState) {
        null -> Unit
        UiLoad.Loading -> OmegaSkeleton(1)
        is UiLoad.Ready -> OmegaGroup { OmegaRow("连接正常", testState.data, leading = { OmegaStatusDot(Dot.Ok) }, showDivider = false) }
        is UiLoad.Failed -> OmegaError(testState.reason, onTest)
        is UiLoad.Empty -> Unit
    }
    Text("令牌只保存在本机（按设备密钥加密），不会出现在聊天和日志里。云端 Chrome 是全新档案，没有手机上的登录态。",
        color = p.ink2, fontSize = OmegaType.caption, modifier = Modifier.padding(horizontal = OmegaSpace.m + 4.dp))
}

@Composable
private fun Field(label: String, v: String, on: (String) -> Unit, hint: String, secret: Boolean) {
    val p = LocalOmegaPalette.current
    Column(Modifier.fillMaxWidth().omegaHairlineBottom(OmegaSpace.m).padding(OmegaSpace.m)) {
        Text(label, color = p.ink2, fontSize = OmegaType.caption)
        Spacer(Modifier.height(4.dp))
        Box {
            if (v.isEmpty()) Text(hint, color = p.ink2.copy(alpha = 0.6f), fontSize = OmegaType.rowTitle)
            BasicTextField(v, on, singleLine = true, cursorBrush = SolidColor(p.accent),
                visualTransformation = if (secret) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
                textStyle = TextStyle(color = p.ink, fontSize = OmegaType.rowTitle))
        }
    }
}

@Composable
fun McpToolCard(tool: RegisteredTool?, toolName: String, result: Result<McpCallResult>?, onOpenImage: (ByteArray) -> Unit, onRetry: (() -> Unit)?) {
    val p = LocalOmegaPalette.current
    var expanded by remember { mutableStateOf(false) }
    Column(Modifier.padding(horizontal = OmegaSpace.m, vertical = 4.dp).fillMaxWidth().omegaGroupCard(OmegaCorner.card).padding(OmegaSpace.s)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.clip(RoundedCornerShape(OmegaCorner.capsule)).background(p.surface2).padding(horizontal = 8.dp, vertical = 3.dp)) {
                Text("云浏览器 · ${tool?.group?.zh ?: "工具"} · $toolName", color = p.ink3, fontSize = OmegaType.caption, maxLines = 1)
            }
            Spacer(Modifier.weight(1f))
            when {
                result == null -> OmegaStatusDot(Dot.Busy)
                result.isFailure || result.getOrNull()?.isError == true -> OmegaStatusDot(Dot.Bad)
                else -> { Text("${result.getOrNull()!!.tookMs}ms", color = p.ink2, fontSize = OmegaType.caption); Spacer(Modifier.width(4.dp)); OmegaStatusDot(Dot.Ok) }
            }
        }
        result?.exceptionOrNull()?.let { e ->
            Spacer(Modifier.height(6.dp))
            val hint = when ((e as? McpException)?.code) {
                McpErrorCode.UNAUTHORIZED -> "去“插件 › 云浏览器”更新令牌"
                McpErrorCode.UNREACHABLE, McpErrorCode.CONFIG_MISSING -> "检查服务地址，或确认云电脑在线"
                McpErrorCode.TIMEOUT, McpErrorCode.SERVER, McpErrorCode.RATE_LIMITED -> "稍后重试"
                else -> null
            }
            Text(e.message ?: "失败", color = p.ink3, fontSize = OmegaType.rowSub)
            hint?.let { Text(it, color = p.ink2, fontSize = OmegaType.caption) }
            onRetry?.let { Spacer(Modifier.height(6.dp)); OmegaPill("重试", onClick = it) }
        }
        result?.getOrNull()?.content?.forEach { c ->
            Spacer(Modifier.height(6.dp))
            when (c) {
                is McpContent.Text -> Text(c.text, color = p.ink3, fontSize = OmegaType.mono, fontFamily = FontFamily.Monospace,
                    maxLines = if (expanded) Int.MAX_VALUE else 6,
                    modifier = Modifier.clip(RoundedCornerShape(OmegaCorner.chip)).background(p.bg).clickable { expanded = !expanded }.padding(8.dp).fillMaxWidth())
                is McpContent.Image -> {
                    val bytes = remember(c.base64) { Base64.decode(c.base64, Base64.DEFAULT) }
                    val bmp = remember(bytes) { BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap() }
                    if (bmp != null) Image(bmp, "截图", contentScale = ContentScale.FillWidth,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 280.dp).clip(RoundedCornerShape(OmegaCorner.small))
                            .clickable { onOpenImage(bytes) })
                    else Text("截图解码失败（${c.mime}）", color = p.ink2, fontSize = OmegaType.caption)
                }
                is McpContent.ImageFile -> {
                    val bmp = remember(c.path) { BitmapFactory.decodeFile(c.path)?.asImageBitmap() }
                    if (bmp != null) Image(bmp, "插件图片", contentScale = ContentScale.FillWidth,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 280.dp).clip(RoundedCornerShape(OmegaCorner.small))
                            .clickable { runCatching { java.io.File(c.path).readBytes() }.getOrNull()?.let(onOpenImage) })
                    else Text("图片文件不可读：${c.path.substringAfterLast('/')}", color = p.ink2, fontSize = OmegaType.caption)
                }
                is McpContent.Other -> Text("[${c.type}]", color = p.ink2, fontSize = OmegaType.caption)
            }
        }
    }
}

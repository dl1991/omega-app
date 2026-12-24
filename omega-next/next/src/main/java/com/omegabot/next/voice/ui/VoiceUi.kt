package com.omegabot.next.voice.ui

// 【新增】语音状态 UI：
//  1) VoiceStatusPill —— 聊天页顶栏下方的小胶囊（毛玻璃），四态：待机/在听/思考/播报 + 让出态。
//     呼吸光晕只在“在听/思考”出现；播报态显示“说话即可打断”。
//  2) VoiceSettingsSection —— 插入现有“语音设置”页（VoiceSettingsScreenKt）的分组：
//     唤醒开关、引擎状态（明说缺什么，不再静默回落系统识别）、模型三行带进度、息屏保活三项检查。

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.omegabot.next.design.*
import com.omegabot.next.voice.DuplexPhase
import com.omegabot.next.voice.VoiceUi
import dev.chrisbanes.haze.HazeState

@Composable
fun VoiceStatusPill(ui: VoiceUi, haze: HazeState?, modifier: Modifier = Modifier) {
    val p = LocalOmegaPalette.current
    OmegaTopSlide(visible = ui.phase != DuplexPhase.OFF) {
        Row(
            modifier.padding(horizontal = OmegaSpace.m, vertical = OmegaSpace.xxs)
                .omegaGlass(haze, RoundedCornerShape(OmegaCorner.capsule))
                .padding(horizontal = 14.dp, vertical = 8.dp)
                .animateContentSize(omegaEnterSpring()),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val (dot, label) = when (ui.phase) {
                DuplexPhase.STANDBY -> Dot.Idle to "待命 · 说“小欧小欧”"
                DuplexPhase.LISTENING -> Dot.Busy to (ui.partial.ifEmpty { "在听…" })
                DuplexPhase.THINKING -> Dot.Busy to "思考中"
                DuplexPhase.SPEAKING -> Dot.Ok to "播报中 · 说话即可打断"
                DuplexPhase.YIELDED -> Dot.Warn to (ui.note ?: "麦克风被占用，已让出")
                DuplexPhase.OFF -> Dot.Idle to ""
            }
            // 头像替代状态点：同一“流光核”，Micro 档 18dp，状态由双工阶段驱动
            OmegaAvatar(18.dp, avatarStateOf(ui.phase))
            Spacer(Modifier.width(OmegaSpace.xxs))
            Text(label, color = if (ui.phase == DuplexPhase.LISTENING) p.ink else p.ink3,
                fontSize = OmegaType.rowSub, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

data class ModelRowUi(val title: String, val sizeText: String, val status: String, val pct: Int?, val ready: Boolean)
data class KeepAliveUi(val micFgs: Boolean, val batteryExempt: Boolean, val oemHint: Boolean)

@Composable
fun VoiceSettingsSection(
    wakeOn: Boolean, onWakeToggle: (Boolean) -> Unit,
    engineProblem: String?,
    models: List<ModelRowUi>, onDownload: () -> Unit, onDownloadMetered: () -> Unit,
    keepAlive: KeepAliveUi, onBattery: () -> Unit, onOem: () -> Unit,
) {
    val p = LocalOmegaPalette.current
    OmegaSectionTitle("语音唤醒")
    OmegaGroup {
        OmegaRow("小欧小欧 / 皖皖", "全部在 Omega 内离线完成，不占用系统语音助手",
            trailing = {
                Switch(wakeOn, onWakeToggle, colors = SwitchDefaults.colors(
                    checkedThumbColor = p.bg, checkedTrackColor = p.ink, uncheckedThumbColor = p.ink2,
                    uncheckedTrackColor = p.surface2, uncheckedBorderColor = p.edge))
            }, showDivider = engineProblem != null)
        if (engineProblem != null) OmegaRow(engineProblem, null, leading = { OmegaStatusDot(Dot.Warn) }, showDivider = false)
    }
    OmegaSectionTitle("离线模型")
    OmegaGroup {
        models.forEachIndexed { i, m ->
            OmegaRow(m.title, "${m.sizeText} · ${m.status}",
                leading = { OmegaStatusDot(if (m.ready) Dot.Ok else if (m.pct != null) Dot.Busy else Dot.Idle) },
                trailing = { if (m.pct != null) Text("${m.pct}%", color = p.ink2, fontSize = OmegaType.caption) },
                showDivider = i != models.lastIndex)
        }
    }
    if (models.any { !it.ready }) Row(Modifier.padding(OmegaSpace.m), horizontalArrangement = Arrangement.spacedBy(OmegaSpace.xs)) {
        OmegaPill("Wi-Fi 下载", PillKind.Primary, onClick = onDownload)
        OmegaPill("用流量下载", onClick = onDownloadMetered)
    }
    OmegaSectionTitle("息屏保活")
    OmegaGroup {
        OmegaRow("麦克风前台服务", if (keepAlive.micFgs) "运行中" else "未运行（开启唤醒后自动启动）",
            leading = { OmegaStatusDot(if (keepAlive.micFgs) Dot.Ok else Dot.Idle) })
        OmegaRow("忽略电池优化", if (keepAlive.batteryExempt) "已允许" else "未允许，息屏后可能被系统暂停",
            leading = { OmegaStatusDot(if (keepAlive.batteryExempt) Dot.Ok else Dot.Warn) },
            trailing = { if (!keepAlive.batteryExempt) OmegaPill("去允许", onClick = onBattery) })
        OmegaRow("ColorOS 后台运行", "设置 › 电池 › 应用耗电管理 › Omega：允许后台、允许自启动",
            leading = { OmegaStatusDot(if (keepAlive.oemHint) Dot.Warn else Dot.Ok) },
            trailing = { OmegaPill("去设置", onClick = onOem) }, showDivider = false)
    }
}


/** 【新增】语音对话主视觉：大尺寸流光核（Full 档 96dp）+ 状态文案。SPEAKING 时光晕跟随真实播报电平。 */
@Composable
fun VoiceHero(ui: VoiceUi, ttsLevelDb: Float, modifier: Modifier = Modifier) {
    val p = LocalOmegaPalette.current
    androidx.compose.foundation.layout.Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        OmegaAvatar(96.dp, avatarStateOf(ui.phase), level = ttsLevelToUnit(ttsLevelDb))
        Spacer(Modifier.height(OmegaSpace.xs))
        Text(when (ui.phase) {
            DuplexPhase.LISTENING -> "在听"
            DuplexPhase.THINKING -> "思考中"
            DuplexPhase.SPEAKING -> "说话即可打断"
            DuplexPhase.YIELDED -> "麦克风被占用，已让出"
            else -> "说“小欧小欧”唤醒"
        }, color = p.ink2, fontSize = OmegaType.caption)
    }
}

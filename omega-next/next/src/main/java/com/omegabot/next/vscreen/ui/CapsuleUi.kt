package com.omegabot.next.vscreen.ui

// 【新增】流云体小胶囊 + 展开窗 + 多窗切换条。全部毛玻璃（悬浮层没有可模糊的背景内容，
// 用 OmegaGlass fallback：半透 surface + 1px 内描边，观感与 App 内一致）。
// 胶囊：44dp 高，左侧 32dp 真帧缩略图（1fps）+ 呼吸点 + “操控中 · 微信”+ 窗数角标。不画包子/团子。
// 展开：顶部 App 真名 + 已运行时长（真计时）+ 收起；中部 LIVE 真帧；底部多窗切换 chips + 接管/停止。

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.omegabot.next.design.*
import com.omegabot.next.vscreen.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Composable
private fun FrameBox(preview: FramePreview?, tier: StateFlow<PreviewTier>?, sensitive: Boolean, modifier: Modifier) {
    val p = LocalOmegaPalette.current
    val frame by remember(preview, tier) { preview?.let { pr -> tier?.let { pr.stream(it) } } ?: kotlinx.coroutines.flow.flowOf(PreviewFrame.None) }
        .collectAsState(PreviewFrame.None)
    Box(modifier.background(p.surface2), contentAlignment = Alignment.Center) {
        when (val f = frame) {
            is PreviewFrame.Image -> Image(f.bmp.asImageBitmap(), null, contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().then(if (sensitive) Modifier.blur(18.dp) else Modifier))
            is PreviewFrame.Black -> Text("画面未输出", color = p.ink2, fontSize = OmegaType.caption)
            PreviewFrame.None -> Text("连接画面…", color = p.ink2, fontSize = OmegaType.caption)
        }
        if (sensitive) Text("敏感页已遮挡", color = p.ink, fontSize = OmegaType.caption)
    }
}

@Composable
fun CapsuleView(
    board: StateFlow<CapsuleBoard>,
    previews: Map<Int, FramePreview>,
    tiers: Map<Int, MutableStateFlow<PreviewTier>>,
    onTap: (Int?) -> Unit,
) {
    val p = LocalOmegaPalette.current
    val b by board.collectAsState()
    val top = b.windows.lastOrNull() ?: return
    val src = remember { MutableInteractionSource() }
    Row(
        Modifier.padding(6.dp).omegaPressScale(src)
            .omegaGlass(null, RoundedCornerShape(OmegaCorner.capsule))
            .clickable(src, null) { onTap(top.id) }
            .padding(start = 6.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
            .height(32.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FrameBox(previews[top.id], tiers[top.id], top.sensitive, Modifier.size(width = 18.dp, height = 32.dp).clip(RoundedCornerShape(6.dp)))
        Spacer(Modifier.width(8.dp))
        OmegaAvatar(16.dp, AvatarState.WORKING)   // Micro 档：同一流光核，操控中慢旋
        Spacer(Modifier.width(2.dp))
        Text("操控中 · " + top.appLabel.ifEmpty { top.taskTitle }, color = p.ink, fontSize = OmegaType.caption,
            maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.widthIn(max = 140.dp))
        if (b.windows.size > 1) {
            Spacer(Modifier.width(6.dp))
            Box(Modifier.clip(RoundedCornerShape(OmegaCorner.capsule)).background(p.surface2).padding(horizontal = 6.dp, vertical = 1.dp)) {
                Text("${b.windows.size}", color = p.ink3, fontSize = OmegaType.caption)
            }
        }
    }
}

@Composable
fun ExpandedWindow(
    board: StateFlow<CapsuleBoard>,
    previews: Map<Int, FramePreview>,
    tiers: Map<Int, MutableStateFlow<PreviewTier>>,
    onCollapse: () -> Unit, onSwitch: (Int) -> Unit, onClose: (Int) -> Unit, onTakeover: (Int) -> Unit,
) {
    val p = LocalOmegaPalette.current
    val b by board.collectAsState()
    val cur = b.windows.firstOrNull { it.id == b.focusedId } ?: return
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(cur.id) { while (true) { now = System.currentTimeMillis(); delay(1000) } }
    val secs = (now - cur.startedAt) / 1000

    Column(Modifier.fillMaxSize().omegaGlass(null, RoundedCornerShape(OmegaCorner.sheet)).padding(OmegaSpace.s)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OmegaAvatar(28.dp, AvatarState.WORKING); Spacer(Modifier.width(6.dp))
            Column(Modifier.weight(1f)) {
                Text(cur.appLabel.ifEmpty { "虚拟屏 ${cur.id}" }, color = p.ink, fontSize = OmegaType.rowTitle, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Text("${cur.taskTitle} · 已运行 ${secs / 60}:${"%02d".format(secs % 60)}", color = p.ink2, fontSize = OmegaType.caption, maxLines = 1)
            }
            OmegaPill("收起", onClick = onCollapse)
        }
        Spacer(Modifier.height(OmegaSpace.xs))
        FrameBox(previews[cur.id], tiers[cur.id], cur.sensitive,
            Modifier.weight(1f).fillMaxWidth().clip(RoundedCornerShape(OmegaCorner.card)))
        Spacer(Modifier.height(OmegaSpace.xs))
        if (b.windows.size > 1) LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(b.windows, key = { it.id }) { w ->
                val sel = w.id == cur.id
                Box(Modifier.omegaSelectedGlow(sel).clip(RoundedCornerShape(OmegaCorner.capsule))
                    .background(if (sel) p.surface2 else p.surface).clickable { onSwitch(w.id) }
                    .padding(horizontal = 10.dp, vertical = 6.dp)) {
                    Text(w.appLabel.ifEmpty { w.taskTitle }, color = if (sel) p.ink else p.ink2, fontSize = OmegaType.caption, maxLines = 1)
                }
            }
        }
        Spacer(Modifier.height(OmegaSpace.xs))
        Row(horizontalArrangement = Arrangement.spacedBy(OmegaSpace.xs)) {
            OmegaPill("接管", PillKind.Primary) { onTakeover(cur.id) }
            OmegaPill("停止此窗", PillKind.Danger) { onClose(cur.id) }
        }
    }
}

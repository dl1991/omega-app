package com.omegabot.next.design

// 【新增】宿主皮肤 → omega-next 调色板桥。
// 宿主挂点（见 hooks/挂点清单.md H-UI-1）：在 com.omegabot.ui.OmegaTokens.setCurrent 之后调用
//   OmegaThemeBridge.publish(skin.bg, skin.surface, ... )  // 传 ULong 色值
// 这样用户切皮肤（Mono/曜石金/墨玉…）时，新页面跟着变，不会出现“插进来的异质页面”。

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

object OmegaThemeBridge {
    var palette by mutableStateOf(OmegaPalette())
        private set

    /** 宿主每次换皮肤调用；参数顺序与 OmegaSkin 构造器一致。 */
    @JvmStatic
    fun publish(
        bg: Long, surface: Long, surface2: Long, edge: Long,
        ink: Long, ink2: Long, ink3: Long, accent: Long, accent2: Long, onAccent: Long,
        ok: Long, warn: Long, bad: Long,
    ) {
        // Compose Color 的 value 是 ULong 打包值，宿主 OmegaSkin.getBg-0d7_KjU() 返回的就是它
        palette = OmegaPalette(
            Color(bg.toULong()), Color(surface.toULong()), Color(surface2.toULong()), Color(edge.toULong()),
            Color(ink.toULong()), Color(ink2.toULong()), Color(ink3.toULong()),
            Color(accent.toULong()), Color(accent2.toULong()), Color(onAccent.toULong()),
            Color(ok.toULong()), Color(warn.toULong()), Color(bad.toULong()),
        )
    }
}

@Composable
fun OmegaNextTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalOmegaPalette provides OmegaThemeBridge.palette, content = content)
}

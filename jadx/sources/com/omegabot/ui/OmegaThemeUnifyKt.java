package com.omegabot.ui;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.openminis.app.ui.theme.ChatPalette;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaThemeUnify.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"omegaChatPalette", "Lcom/openminis/app/ui/theme/ChatPalette;", "s", "Lcom/omegabot/ui/OmegaSkin;", "userBubble", "Landroidx/compose/ui/graphics/Color;", "canvas", "omegaChatPalette-WkMS-hQ", "(Lcom/omegabot/ui/OmegaSkin;JJ)Lcom/openminis/app/ui/theme/ChatPalette;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaThemeUnifyKt {
    /* JADX INFO: renamed from: omegaChatPalette-WkMS-hQ$default, reason: not valid java name */
    public static /* synthetic */ ChatPalette m9399omegaChatPaletteWkMShQ$default(OmegaSkin omegaSkin, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = omegaSkin.m9377getAccent0d7_KjU();
        }
        if ((i & 4) != 0) {
            j2 = OmegaComponentsKt.omegaCanvasColor(omegaSkin);
        }
        return m9398omegaChatPaletteWkMShQ(omegaSkin, j, j2);
    }

    /* JADX INFO: renamed from: omegaChatPalette-WkMS-hQ, reason: not valid java name */
    public static final ChatPalette m9398omegaChatPaletteWkMShQ(OmegaSkin s, long userBubble, long canvas) {
        Intrinsics.checkNotNullParameter(s, "s");
        boolean d = s.getDark();
        long jM9389getSurface0d7_KjU = s.m9389getSurface0d7_KjU();
        long jM9390getSurface20d7_KjU = s.m9390getSurface20d7_KjU();
        long jM9389getSurface0d7_KjU2 = d ? s.m9389getSurface0d7_KjU() : s.m9390getSurface20d7_KjU();
        long jM9381getEdge0d7_KjU = d ? s.m9381getEdge0d7_KjU() : Color.INSTANCE.m5238getTransparent0d7_KjU();
        long jM9381getEdge0d7_KjU2 = s.m9381getEdge0d7_KjU();
        long jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
        long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
        long jM9385getInk20d7_KjU2 = s.m9385getInk20d7_KjU();
        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9385getInk20d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU2) : 0.62f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU2) : 0.0f);
        long jM9385getInk20d7_KjU3 = s.m9385getInk20d7_KjU();
        long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c(jM9385getInk20d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU3) : 0.38f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU3) : 0.0f);
        long jM9390getSurface20d7_KjU2 = s.m9390getSurface20d7_KjU();
        long jM9381getEdge0d7_KjU3 = s.m9381getEdge0d7_KjU();
        long jM9390getSurface20d7_KjU3 = s.m9390getSurface20d7_KjU();
        long jM9381getEdge0d7_KjU4 = s.m9381getEdge0d7_KjU();
        long jM9377getAccent0d7_KjU = s.m9377getAccent0d7_KjU();
        long jM9385getInk20d7_KjU4 = s.m9385getInk20d7_KjU();
        long jM5201copywmQWz5c3 = Color.m5201copywmQWz5c(jM9385getInk20d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU4) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU4) : 0.0f);
        long jColor = ColorKt.Color(d ? 4278913804L : 4279703322L);
        long jColor2 = ColorKt.Color(d ? 4293322474L : 4293980402L);
        long jM9390getSurface20d7_KjU4 = s.m9390getSurface20d7_KjU();
        long jM9378getAccent20d7_KjU = s.m9378getAccent20d7_KjU();
        long jM9377getAccent0d7_KjU2 = s.m9377getAccent0d7_KjU();
        long jM9377getAccent0d7_KjU3 = s.m9377getAccent0d7_KjU();
        long jM5201copywmQWz5c4 = Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU3) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU3) : 0.0f);
        long jM9385getInk20d7_KjU5 = s.m9385getInk20d7_KjU();
        long jM9391getWarn0d7_KjU = s.m9391getWarn0d7_KjU();
        long jM5201copywmQWz5c5 = Color.m5201copywmQWz5c(jM9391getWarn0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9391getWarn0d7_KjU) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9391getWarn0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9391getWarn0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9391getWarn0d7_KjU) : 0.0f);
        long jM9385getInk20d7_KjU6 = s.m9385getInk20d7_KjU();
        long jM9381getEdge0d7_KjU5 = s.m9381getEdge0d7_KjU();
        long jColor3 = d ? ColorKt.Color(1711276032) : Color.INSTANCE.m5238getTransparent0d7_KjU();
        long jM9377getAccent0d7_KjU4 = s.m9377getAccent0d7_KjU();
        return new ChatPalette(d, canvas, jM9389getSurface0d7_KjU, jM9390getSurface20d7_KjU, jM9389getSurface0d7_KjU2, jM9381getEdge0d7_KjU, jM9381getEdge0d7_KjU2, jM9384getInk0d7_KjU, jM9385getInk20d7_KjU, jM5201copywmQWz5c, jM5201copywmQWz5c2, userBubble, jM9390getSurface20d7_KjU2, jM9381getEdge0d7_KjU3, jM9390getSurface20d7_KjU3, jM9381getEdge0d7_KjU4, jM9377getAccent0d7_KjU, jM5201copywmQWz5c3, jColor, jColor2, jM9390getSurface20d7_KjU4, jM9378getAccent20d7_KjU, jM9377getAccent0d7_KjU2, jM5201copywmQWz5c4, jM9385getInk20d7_KjU5, jM5201copywmQWz5c5, jM9385getInk20d7_KjU6, jM9381getEdge0d7_KjU5, jColor3, Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU4) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU4) : 0.0f), s.m9381getEdge0d7_KjU(), s.m9389getSurface0d7_KjU(), s.m9381getEdge0d7_KjU(), s.m9377getAccent0d7_KjU(), null);
    }
}

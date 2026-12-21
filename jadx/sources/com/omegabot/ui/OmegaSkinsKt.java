package com.omegabot.ui;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSkins.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002\u001a\u001b\u0010\u000b\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0002\u0010\u0011\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"LocalOmegaSkin", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/omegabot/ui/OmegaSkin;", "getLocalOmegaSkin", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalReduceMotion", "", "getLocalReduceMotion", "omegaColorScheme", "Landroidx/compose/material3/ColorScheme;", "s", "compositeOn", "Landroidx/compose/ui/graphics/Color;", "bg", "compositeOn--OWjLjI", "(JJ)J", "omegaSkin", "(Landroidx/compose/runtime/Composer;I)Lcom/omegabot/ui/OmegaSkin;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaSkinsKt {
    private static final ProvidableCompositionLocal<OmegaSkin> LocalOmegaSkin = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.omegabot.ui.OmegaSkinsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmegaSkinsKt.LocalOmegaSkin$lambda$0();
        }
    });
    private static final ProvidableCompositionLocal<Boolean> LocalReduceMotion = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.omegabot.ui.OmegaSkinsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(OmegaSkinsKt.LocalReduceMotion$lambda$1());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaSkin LocalOmegaSkin$lambda$0() {
        return OmegaSkins.INSTANCE.getOpenBot();
    }

    public static final ProvidableCompositionLocal<OmegaSkin> getLocalOmegaSkin() {
        return LocalOmegaSkin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalReduceMotion$lambda$1() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalReduceMotion() {
        return LocalReduceMotion;
    }

    public static final ColorScheme omegaColorScheme(OmegaSkin s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getDark()) {
            long jM9377getAccent0d7_KjU = s.m9377getAccent0d7_KjU();
            long jM9388getOnAccent0d7_KjU = s.m9388getOnAccent0d7_KjU();
            long jM9377getAccent0d7_KjU2 = s.m9377getAccent0d7_KjU();
            long jM9393compositeOnOWjLjI = m9393compositeOnOWjLjI(Color.m5201copywmQWz5c(jM9377getAccent0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9377getAccent0d7_KjU2) : 0.22f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9377getAccent0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9377getAccent0d7_KjU2) : 0.0f), s.m9389getSurface0d7_KjU());
            long jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
            long jM9378getAccent20d7_KjU = s.m9378getAccent20d7_KjU();
            long jM9388getOnAccent0d7_KjU2 = s.m9388getOnAccent0d7_KjU();
            long jM9390getSurface20d7_KjU = s.m9390getSurface20d7_KjU();
            long jM9384getInk0d7_KjU2 = s.m9384getInk0d7_KjU();
            long jM9378getAccent20d7_KjU2 = s.m9378getAccent20d7_KjU();
            long jM9388getOnAccent0d7_KjU3 = s.m9388getOnAccent0d7_KjU();
            long jM9390getSurface20d7_KjU2 = s.m9390getSurface20d7_KjU();
            long jM9384getInk0d7_KjU3 = s.m9384getInk0d7_KjU();
            long jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
            long jM9384getInk0d7_KjU4 = s.m9384getInk0d7_KjU();
            long jM9389getSurface0d7_KjU = s.m9389getSurface0d7_KjU();
            long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9389getSurface0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9389getSurface0d7_KjU) : 0.92f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9389getSurface0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9389getSurface0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9389getSurface0d7_KjU) : 0.0f);
            long jM9384getInk0d7_KjU5 = s.m9384getInk0d7_KjU();
            long jM9390getSurface20d7_KjU3 = s.m9390getSurface20d7_KjU();
            long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
            long jM9380getBg0d7_KjU = s.m9380getBg0d7_KjU();
            long jM9389getSurface0d7_KjU2 = s.m9389getSurface0d7_KjU();
            long jM9389getSurface0d7_KjU3 = s.m9389getSurface0d7_KjU();
            long jM9390getSurface20d7_KjU4 = s.m9390getSurface20d7_KjU();
            long jM9381getEdge0d7_KjU = s.m9381getEdge0d7_KjU();
            return ColorSchemeKt.m2464darkColorSchemeCXl9yA$default(jM9377getAccent0d7_KjU, jM9388getOnAccent0d7_KjU, jM9393compositeOnOWjLjI, jM9384getInk0d7_KjU, 0L, jM9378getAccent20d7_KjU, jM9388getOnAccent0d7_KjU2, jM9390getSurface20d7_KjU, jM9384getInk0d7_KjU2, jM9378getAccent20d7_KjU2, jM9388getOnAccent0d7_KjU3, jM9390getSurface20d7_KjU2, jM9384getInk0d7_KjU3, jM5238getTransparent0d7_KjU, jM9384getInk0d7_KjU4, jM5201copywmQWz5c, jM9384getInk0d7_KjU5, jM9390getSurface20d7_KjU3, jM9385getInk20d7_KjU, 0L, s.m9384getInk0d7_KjU(), s.m9380getBg0d7_KjU(), s.m9379getBad0d7_KjU(), 0L, 0L, 0L, s.m9385getInk20d7_KjU(), s.m9381getEdge0d7_KjU(), 0L, 0L, jM9389getSurface0d7_KjU3, jM9390getSurface20d7_KjU4, jM9381getEdge0d7_KjU, jM9389getSurface0d7_KjU2, jM9380getBg0d7_KjU, 0L, 864550928, 8, null);
        }
        long jM9377getAccent0d7_KjU3 = s.m9377getAccent0d7_KjU();
        long jM9388getOnAccent0d7_KjU4 = s.m9388getOnAccent0d7_KjU();
        long jM9378getAccent20d7_KjU3 = s.m9378getAccent20d7_KjU();
        long jM9393compositeOnOWjLjI2 = m9393compositeOnOWjLjI(Color.m5201copywmQWz5c(jM9378getAccent20d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9378getAccent20d7_KjU3) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9378getAccent20d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9378getAccent20d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9378getAccent20d7_KjU3) : 0.0f), s.m9389getSurface0d7_KjU());
        long jM9384getInk0d7_KjU6 = s.m9384getInk0d7_KjU();
        long jM9378getAccent20d7_KjU4 = s.m9378getAccent20d7_KjU();
        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
        long jM9390getSurface20d7_KjU5 = s.m9390getSurface20d7_KjU();
        long jM9384getInk0d7_KjU7 = s.m9384getInk0d7_KjU();
        long jM9378getAccent20d7_KjU5 = s.m9378getAccent20d7_KjU();
        long jM5240getWhite0d7_KjU2 = Color.INSTANCE.m5240getWhite0d7_KjU();
        long jM9390getSurface20d7_KjU6 = s.m9390getSurface20d7_KjU();
        long jM9384getInk0d7_KjU8 = s.m9384getInk0d7_KjU();
        long jM5238getTransparent0d7_KjU2 = Color.INSTANCE.m5238getTransparent0d7_KjU();
        long jM9384getInk0d7_KjU9 = s.m9384getInk0d7_KjU();
        long jM9389getSurface0d7_KjU4 = s.m9389getSurface0d7_KjU();
        long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c(jM9389getSurface0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9389getSurface0d7_KjU4) : 0.94f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9389getSurface0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9389getSurface0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9389getSurface0d7_KjU4) : 0.0f);
        long jM9384getInk0d7_KjU10 = s.m9384getInk0d7_KjU();
        long jM9390getSurface20d7_KjU7 = s.m9390getSurface20d7_KjU();
        long jM9385getInk20d7_KjU2 = s.m9385getInk20d7_KjU();
        long jM9389getSurface0d7_KjU5 = s.m9389getSurface0d7_KjU();
        long jM9389getSurface0d7_KjU6 = s.m9389getSurface0d7_KjU();
        long jM9390getSurface20d7_KjU8 = s.m9390getSurface20d7_KjU();
        long jM9390getSurface20d7_KjU9 = s.m9390getSurface20d7_KjU();
        long jM9381getEdge0d7_KjU2 = s.m9381getEdge0d7_KjU();
        return ColorSchemeKt.m2468lightColorSchemeCXl9yA$default(jM9377getAccent0d7_KjU3, jM9388getOnAccent0d7_KjU4, jM9393compositeOnOWjLjI2, jM9384getInk0d7_KjU6, 0L, jM9378getAccent20d7_KjU4, jM5240getWhite0d7_KjU, jM9390getSurface20d7_KjU5, jM9384getInk0d7_KjU7, jM9378getAccent20d7_KjU5, jM5240getWhite0d7_KjU2, jM9390getSurface20d7_KjU6, jM9384getInk0d7_KjU8, jM5238getTransparent0d7_KjU2, jM9384getInk0d7_KjU9, jM5201copywmQWz5c2, jM9384getInk0d7_KjU10, jM9390getSurface20d7_KjU7, jM9385getInk20d7_KjU2, 0L, s.m9384getInk0d7_KjU(), s.m9380getBg0d7_KjU(), s.m9379getBad0d7_KjU(), 0L, 0L, 0L, s.m9385getInk20d7_KjU(), s.m9381getEdge0d7_KjU(), 0L, 0L, jM9390getSurface20d7_KjU8, jM9390getSurface20d7_KjU9, jM9381getEdge0d7_KjU2, jM9389getSurface0d7_KjU6, jM9389getSurface0d7_KjU5, 0L, 864550928, 8, null);
    }

    /* JADX INFO: renamed from: compositeOn--OWjLjI, reason: not valid java name */
    private static final long m9393compositeOnOWjLjI(long $this$compositeOn_u2d_u2dOWjLjI, long bg) {
        float a = Color.m5205getAlphaimpl($this$compositeOn_u2d_u2dOWjLjI);
        float f = 1;
        return ColorKt.Color$default((Color.m5209getRedimpl($this$compositeOn_u2d_u2dOWjLjI) * a) + (Color.m5209getRedimpl(bg) * (f - a)), (Color.m5208getGreenimpl($this$compositeOn_u2d_u2dOWjLjI) * a) + (Color.m5208getGreenimpl(bg) * (f - a)), (Color.m5206getBlueimpl($this$compositeOn_u2d_u2dOWjLjI) * a) + (Color.m5206getBlueimpl(bg) * (f - a)), 1.0f, null, 16, null);
    }

    public static final OmegaSkin omegaSkin(Composer $composer, int $changed) {
        $composer.startReplaceGroup(2091465460);
        ComposerKt.sourceInformation($composer, "C(omegaSkin)227@11210L7:OmegaSkins.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2091465460, $changed, -1, "com.omegabot.ui.omegaSkin (OmegaSkins.kt:227)");
        }
        ProvidableCompositionLocal<OmegaSkin> providableCompositionLocal = LocalOmegaSkin;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        OmegaSkin omegaSkin = (OmegaSkin) objConsume;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return omegaSkin;
    }
}

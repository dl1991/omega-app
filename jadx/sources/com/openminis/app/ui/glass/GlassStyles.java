package com.openminis.app.ui.glass;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import dev.chrisbanes.haze.HazeStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlassStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/glass/GlassStyles;", "", "<init>", "()V", "bar", "Ldev/chrisbanes/haze/HazeStyle;", "style", "Lcom/openminis/app/ui/glass/GlassStyle;", "(Lcom/openminis/app/ui/glass/GlassStyle;Landroidx/compose/runtime/Composer;I)Ldev/chrisbanes/haze/HazeStyle;", "sheet", "hairline", "Landroidx/compose/ui/graphics/Color;", "hairline-vNxB06k", "(Lcom/openminis/app/ui/glass/GlassStyle;)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlassStyles {
    public static final int $stable = 0;
    public static final GlassStyles INSTANCE = new GlassStyles();

    private GlassStyles() {
    }

    public final HazeStyle bar(GlassStyle style, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(style, "style");
        ComposerKt.sourceInformationMarkerStart($composer, -581992243, "C(bar)24@1052L7:GlassStyles.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-581992243, $changed, -1, "com.openminis.app.ui.glass.GlassStyles.bar (GlassStyles.kt:24)");
        }
        FrostTokens frostTokens = FrostTokens.INSTANCE;
        boolean z = style == GlassStyle.DUSK;
        FrostLevel frostLevel = FrostLevel.Bar;
        ProvidableCompositionLocal<FrostEnv> localFrost = FrostKt.getLocalFrost();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localFrost);
        ComposerKt.sourceInformationMarkerEnd($composer);
        HazeStyle hazeStyleStyle = frostTokens.style(z, frostLevel, ((FrostEnv) objConsume).getPhoto());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return hazeStyleStyle;
    }

    public final HazeStyle sheet(GlassStyle style, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(style, "style");
        ComposerKt.sourceInformationMarkerStart($composer, 1643476633, "C(sheet)30@1297L7:GlassStyles.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1643476633, $changed, -1, "com.openminis.app.ui.glass.GlassStyles.sheet (GlassStyles.kt:30)");
        }
        FrostTokens frostTokens = FrostTokens.INSTANCE;
        boolean z = style == GlassStyle.DUSK;
        FrostLevel frostLevel = FrostLevel.Sheet;
        ProvidableCompositionLocal<FrostEnv> localFrost = FrostKt.getLocalFrost();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localFrost);
        ComposerKt.sourceInformationMarkerEnd($composer);
        HazeStyle hazeStyleStyle = frostTokens.style(z, frostLevel, ((FrostEnv) objConsume).getPhoto());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return hazeStyleStyle;
    }

    /* JADX INFO: renamed from: hairline-vNxB06k, reason: not valid java name */
    public final long m11242hairlinevNxB06k(GlassStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return FrostTokens.INSTANCE.m11214hairlinevNxB06k(style == GlassStyle.DUSK);
    }
}

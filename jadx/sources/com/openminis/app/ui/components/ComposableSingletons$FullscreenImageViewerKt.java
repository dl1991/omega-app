package com.openminis.app.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FullscreenImageViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$FullscreenImageViewerKt {
    public static final ComposableSingletons$FullscreenImageViewerKt INSTANCE = new ComposableSingletons$FullscreenImageViewerKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f377lambda1 = ComposableLambdaKt.composableLambdaInstance(541678936, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ComposableSingletons$FullscreenImageViewerKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C248@11114L224:FullscreenImageViewer.kt#dpus3e");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(541678936, $changed, -1, "com.openminis.app.ui.components.ComposableSingletons$FullscreenImageViewerKt.lambda-1.<anonymous> (FullscreenImageViewer.kt:248)");
                }
                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "关闭", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer, 3504, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11072getLambda1$app_githubDebug() {
        return f377lambda1;
    }
}

package com.omegabot.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaDisplays.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OmegaDisplaysKt {
    public static final ComposableSingletons$OmegaDisplaysKt INSTANCE = new ComposableSingletons$OmegaDisplaysKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f95lambda1 = ComposableLambdaKt.composableLambdaInstance(-1683829102, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaDisplaysKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C241@12113L57:OmegaDisplays.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1683829102, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaDisplaysKt.lambda-1.<anonymous> (OmegaDisplays.kt:241)");
            }
            OmegaComponentsKt.SectionLabel("虚拟屏", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(20), 0.0f, 2, null), $composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function4<LazyItemScope, Integer, Composer, Integer, Unit> f96lambda2 = ComposableLambdaKt.composableLambdaInstance(-2033030719, false, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaDisplaysKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
            invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope items, int it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            ComposerKt.sourceInformation($composer, "C279@14135L13:OmegaDisplays.kt#ekthvz");
            if (($changed & 129) == 128 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2033030719, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaDisplaysKt.lambda-2.<anonymous> (OmegaDisplays.kt:279)");
            }
            OmegaNavKt.SkeletonRow(null, $composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9045getLambda1$app_githubDebug() {
        return f95lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function4<LazyItemScope, Integer, Composer, Integer, Unit> m9046getLambda2$app_githubDebug() {
        return f96lambda2;
    }
}

package com.omegabot.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OmegaSetupScreensKt {
    public static final ComposableSingletons$OmegaSetupScreensKt INSTANCE = new ComposableSingletons$OmegaSetupScreensKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f134lambda1 = ComposableLambdaKt.composableLambdaInstance(-2073561068, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaSetupScreensKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C462@24330L52:OmegaSetupScreens.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2073561068, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaSetupScreensKt.lambda-1.<anonymous> (OmegaSetupScreens.kt:462)");
            }
            OmegaNavKt.OmegaEmptyState("应用接入不可用", "这台设备上没有加载应用权限存储。", null, null, null, null, null, $composer, 438, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function4<LazyItemScope, Integer, Composer, Integer, Unit> f135lambda2 = ComposableLambdaKt.composableLambdaInstance(1171740637, false, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaSetupScreensKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
            invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope items, int it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            ComposerKt.sourceInformation($composer, "C485@25312L13:OmegaSetupScreens.kt#ekthvz");
            if (($changed & 129) == 128 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1171740637, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaSetupScreensKt.lambda-2.<anonymous> (OmegaSetupScreens.kt:485)");
            }
            OmegaNavKt.SkeletonRow(null, $composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9084getLambda1$app_githubDebug() {
        return f134lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function4<LazyItemScope, Integer, Composer, Integer, Unit> m9085getLambda2$app_githubDebug() {
        return f135lambda2;
    }
}

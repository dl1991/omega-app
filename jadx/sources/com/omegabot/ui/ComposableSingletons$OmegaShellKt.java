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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OmegaShellKt {
    public static final ComposableSingletons$OmegaShellKt INSTANCE = new ComposableSingletons$OmegaShellKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f136lambda1 = ComposableLambdaKt.composableLambdaInstance(-653233420, false, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaShellKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C:OmegaShell.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-653233420, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaShellKt.lambda-1.<anonymous> (OmegaShell.kt:345)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f137lambda2 = ComposableLambdaKt.composableLambdaInstance(369008989, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaShellKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C441@22728L58:OmegaShell.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(369008989, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaShellKt.lambda-2.<anonymous> (OmegaShell.kt:441)");
            }
            OmegaComponentsKt.SectionLabel("计划队列", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(20), 0.0f, 2, null), $composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f138lambda3 = ComposableLambdaKt.composableLambdaInstance(-1978227874, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaShellKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C464@24463L58:OmegaShell.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1978227874, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaShellKt.lambda-3.<anonymous> (OmegaShell.kt:464)");
            }
            OmegaComponentsKt.SectionLabel("执行队列", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(20), 0.0f, 2, null), $composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f139lambda4 = ComposableLambdaKt.composableLambdaInstance(-30497441, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaShellKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C485@25790L58:OmegaShell.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-30497441, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaShellKt.lambda-4.<anonymous> (OmegaShell.kt:485)");
            }
            OmegaComponentsKt.SectionLabel("最近计划", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(20), 0.0f, 2, null), $composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9086getLambda1$app_githubDebug() {
        return f136lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9087getLambda2$app_githubDebug() {
        return f137lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9088getLambda3$app_githubDebug() {
        return f138lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9089getLambda4$app_githubDebug() {
        return f139lambda4;
    }
}

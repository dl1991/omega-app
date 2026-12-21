package com.omegabot.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OmegaChatHomeKt {
    public static final ComposableSingletons$OmegaChatHomeKt INSTANCE = new ComposableSingletons$OmegaChatHomeKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<Function1<? super String, Unit>, Composer, Integer, Unit> f94lambda1 = ComposableLambdaKt.composableLambdaInstance(568711840, false, new Function3<Function1<? super String, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaChatHomeKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function1<? super String, ? extends Unit> function1, Composer composer, Integer num) {
            invoke((Function1<? super String, Unit>) function1, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Function1<? super String, Unit> fill, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(fill, "fill");
            ComposerKt.sourceInformation($composer, "C157@8331L25:OmegaChatHome.kt#ekthvz");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changedInstance(fill) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(568711840, $dirty, -1, "com.omegabot.ui.ComposableSingletons$OmegaChatHomeKt.lambda-1.<anonymous> (OmegaChatHome.kt:157)");
            }
            OmegaChatHomeKt.OmegaChatEmptyState(fill, $composer, $dirty & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<Function1<? super String, Unit>, Composer, Integer, Unit> m9044getLambda1$app_githubDebug() {
        return f94lambda1;
    }
}

package com.omegabot.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaForm.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OmegaFormKt {
    public static final ComposableSingletons$OmegaFormKt INSTANCE = new ComposableSingletons$OmegaFormKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f104lambda1 = ComposableLambdaKt.composableLambdaInstance(632513804, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.ComposableSingletons$OmegaFormKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope rowScope, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(rowScope, "<this>");
            ComposerKt.sourceInformation($composer, "C:OmegaForm.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(632513804, $changed, -1, "com.omegabot.ui.ComposableSingletons$OmegaFormKt.lambda-1.<anonymous> (OmegaForm.kt:290)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9054getLambda1$app_githubDebug() {
        return f104lambda1;
    }
}

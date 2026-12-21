package com.openminis.app.mibot.design;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$MibotUiKt {
    public static final ComposableSingletons$MibotUiKt INSTANCE = new ComposableSingletons$MibotUiKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f145lambda1 = ComposableLambdaKt.composableLambdaInstance(2022519223, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.design.ComposableSingletons$MibotUiKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope rowScope, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(rowScope, "<this>");
            ComposerKt.sourceInformation($composer, "C:MibotUi.kt#42qne1");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2022519223, $changed, -1, "com.openminis.app.mibot.design.ComposableSingletons$MibotUiKt.lambda-1.<anonymous> (MibotUi.kt:217)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f146lambda2 = ComposableLambdaKt.composableLambdaInstance(-1185074235, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.design.ComposableSingletons$MibotUiKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope rowScope, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(rowScope, "<this>");
            ComposerKt.sourceInformation($composer, "C:MibotUi.kt#42qne1");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1185074235, $changed, -1, "com.openminis.app.mibot.design.ComposableSingletons$MibotUiKt.lambda-2.<anonymous> (MibotUi.kt:245)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9722getLambda1$app_githubDebug() {
        return f145lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9723getLambda2$app_githubDebug() {
        return f146lambda2;
    }
}

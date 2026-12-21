package com.openminis.app.webapp;

import android.R;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AddToHomeSheetKt {
    public static final ComposableSingletons$AddToHomeSheetKt INSTANCE = new ComposableSingletons$AddToHomeSheetKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f1001lambda1 = ComposableLambdaKt.composableLambdaInstance(-2060948846, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$AddToHomeSheetKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisOutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisOutlinedButton, "$this$MinisOutlinedButton");
            ComposerKt.sourceInformation($composer, "C355@15521L39,355@15516L45:AddToHomeSheet.kt#1l2y65");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2060948846, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$AddToHomeSheetKt.lambda-1.<anonymous> (AddToHomeSheet.kt:355)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 6), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f1002lambda2 = ComposableLambdaKt.composableLambdaInstance(1877524368, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$AddToHomeSheetKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C419@19312L41,419@19307L47:AddToHomeSheet.kt#1l2y65");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1877524368, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$AddToHomeSheetKt.lambda-2.<anonymous> (AddToHomeSheet.kt:419)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(com.openminis.app.R.string.webapp_sheet_cta, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12781getLambda1$app_githubDebug() {
        return f1001lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12782getLambda2$app_githubDebug() {
        return f1002lambda2;
    }
}

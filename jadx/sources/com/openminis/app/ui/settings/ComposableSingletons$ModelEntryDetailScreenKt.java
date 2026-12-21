package com.openminis.app.ui.settings;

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
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelEntryDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModelEntryDetailScreenKt {
    public static final ComposableSingletons$ModelEntryDetailScreenKt INSTANCE = new ComposableSingletons$ModelEntryDetailScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f705lambda1 = ComposableLambdaKt.composableLambdaInstance(-262485120, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ModelEntryDetailScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C179@9374L36,179@9369L42:ModelEntryDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-262485120, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ModelEntryDetailScreenKt.lambda-1.<anonymous> (ModelEntryDetailScreen.kt:179)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f706lambda2 = ComposableLambdaKt.composableLambdaInstance(1040838286, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ModelEntryDetailScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C132@6714L38,132@6709L44:ModelEntryDetailScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040838286, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ModelEntryDetailScreenKt.lambda-2.<anonymous> (ModelEntryDetailScreen.kt:132)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11958getLambda1$app_githubDebug() {
        return f705lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11959getLambda2$app_githubDebug() {
        return f706lambda2;
    }
}

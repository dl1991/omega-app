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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffloadPermissionScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OffloadPermissionScreenKt {
    public static final ComposableSingletons$OffloadPermissionScreenKt INSTANCE = new ComposableSingletons$OffloadPermissionScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f801lambda1 = ComposableLambdaKt.composableLambdaInstance(-989115397, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C241@11986L43,241@11981L49:OffloadPermissionScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-989115397, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt.lambda-1.<anonymous> (OffloadPermissionScreen.kt:241)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.perm_reset_confirm, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f802lambda2 = ComposableLambdaKt.composableLambdaInstance(942010237, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C246@12193L38,246@12188L44:OffloadPermissionScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(942010237, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt.lambda-2.<anonymous> (OffloadPermissionScreen.kt:246)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f803lambda3 = ComposableLambdaKt.composableLambdaInstance(1132929184, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C232@11390L49,232@11385L55:OffloadPermissionScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1132929184, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt.lambda-3.<anonymous> (OffloadPermissionScreen.kt:232)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.perm_reset_confirm_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f804lambda4 = ComposableLambdaKt.composableLambdaInstance(2098492001, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C233@11470L48,233@11465L54:OffloadPermissionScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2098492001, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$OffloadPermissionScreenKt.lambda-4.<anonymous> (OffloadPermissionScreen.kt:233)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.perm_reset_confirm_text, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12055getLambda1$app_githubDebug() {
        return f801lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12056getLambda2$app_githubDebug() {
        return f802lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12057getLambda3$app_githubDebug() {
        return f803lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12058getLambda4$app_githubDebug() {
        return f804lambda4;
    }
}

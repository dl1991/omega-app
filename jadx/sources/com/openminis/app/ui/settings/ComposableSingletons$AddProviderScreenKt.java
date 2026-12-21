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

/* JADX INFO: compiled from: AddProviderScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AddProviderScreenKt {
    public static final ComposableSingletons$AddProviderScreenKt INSTANCE = new ComposableSingletons$AddProviderScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f604lambda1 = ComposableLambdaKt.composableLambdaInstance(533200407, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C677@32504L57,677@32499L63:AddProviderScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(533200407, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt.lambda-1.<anonymous> (AddProviderScreen.kt:677)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_chat_completions, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f605lambda2 = ComposableLambdaKt.composableLambdaInstance(-1132772594, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C682@32834L54,682@32829L60:AddProviderScreen.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1132772594, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt.lambda-2.<anonymous> (AddProviderScreen.kt:682)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_detail_responses_api, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f606lambda3 = ComposableLambdaKt.composableLambdaInstance(-1048049940, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C731@35242L51,731@35237L57:AddProviderScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1048049940, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt.lambda-3.<anonymous> (AddProviderScreen.kt:731)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_add_provider, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f607lambda4 = ComposableLambdaKt.composableLambdaInstance(1359665491, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C878@42208L51,878@42203L57:AddProviderScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1359665491, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt.lambda-4.<anonymous> (AddProviderScreen.kt:878)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.add_provider_save_provider, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f608lambda5 = ComposableLambdaKt.composableLambdaInstance(628763951, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C1132@56748L51,1132@56743L57:AddProviderScreen.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(628763951, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$AddProviderScreenKt.lambda-5.<anonymous> (AddProviderScreen.kt:1132)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.provider_list_add_provider, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11857getLambda1$app_githubDebug() {
        return f604lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11858getLambda2$app_githubDebug() {
        return f605lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11859getLambda3$app_githubDebug() {
        return f606lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11860getLambda4$app_githubDebug() {
        return f607lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11861getLambda5$app_githubDebug() {
        return f608lambda5;
    }
}

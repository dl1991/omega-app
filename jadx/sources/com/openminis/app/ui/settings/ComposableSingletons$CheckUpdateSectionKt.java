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

/* JADX INFO: compiled from: CheckUpdateSection.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CheckUpdateSectionKt {
    public static final ComposableSingletons$CheckUpdateSectionKt INSTANCE = new ComposableSingletons$CheckUpdateSectionKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f621lambda1 = ComposableLambdaKt.composableLambdaInstance(1478038502, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C150@7329L16:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1478038502, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-1.<anonymous> (CheckUpdateSection.kt:150)");
            }
            CheckUpdateSectionKt.UpdateBadgeDot($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f625lambda2 = ComposableLambdaKt.composableLambdaInstance(436132188, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C276@13311L52,276@13306L58:CheckUpdateSection.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(436132188, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-2.<anonymous> (CheckUpdateSection.kt:276)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.update_channel_beta_confirm, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f626lambda3 = ComposableLambdaKt.composableLambdaInstance(-799394323, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C279@13486L31,279@13481L37:CheckUpdateSection.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-799394323, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-3.<anonymous> (CheckUpdateSection.kt:279)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f627lambda4 = ComposableLambdaKt.composableLambdaInstance(-1618774358, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C268@12795L58,268@12790L64:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1618774358, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-4.<anonymous> (CheckUpdateSection.kt:268)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.update_channel_beta_warning_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f628lambda5 = ComposableLambdaKt.composableLambdaInstance(-17608311, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C269@12884L57,269@12879L63:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-17608311, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-5.<anonymous> (CheckUpdateSection.kt:269)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.update_channel_beta_warning_body, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f629lambda6 = ComposableLambdaKt.composableLambdaInstance(2128250422, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C445@21053L50,445@21048L86:CheckUpdateSection.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2128250422, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-6.<anonymous> (CheckUpdateSection.kt:445)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_skip_version, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 130558);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f630lambda7 = ComposableLambdaKt.composableLambdaInstance(1291455479, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C451@21400L43,451@21395L79:CheckUpdateSection.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1291455479, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-7.<anonymous> (CheckUpdateSection.kt:451)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_later, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 130558);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f631lambda8 = ComposableLambdaKt.composableLambdaInstance(1196220742, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C458@21796L59,458@21791L95:CheckUpdateSection.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1196220742, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-8.<anonymous> (CheckUpdateSection.kt:458)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_open_install_settings, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 130558);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f632lambda9 = ComposableLambdaKt.composableLambdaInstance(-554917137, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C464@22262L50,464@22257L86:CheckUpdateSection.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-554917137, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-9.<anonymous> (CheckUpdateSection.kt:464)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_open_release, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 130558);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f622lambda10 = ComposableLambdaKt.composableLambdaInstance(-91433708, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-91433708, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-10.<anonymous> (CheckUpdateSection.kt:541)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f623lambda11 = ComposableLambdaKt.composableLambdaInstance(-901013037, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C543@25692L31,543@25687L37:CheckUpdateSection.kt#jsbuih");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-901013037, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-11.<anonymous> (CheckUpdateSection.kt:543)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f624lambda12 = ComposableLambdaKt.composableLambdaInstance(744343696, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C509@24051L45,509@24046L51:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(744343696, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$CheckUpdateSectionKt.lambda-12.<anonymous> (CheckUpdateSection.kt:509)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.update_channel_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11874getLambda1$app_githubDebug() {
        return f621lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11875getLambda10$app_githubDebug() {
        return f622lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11876getLambda11$app_githubDebug() {
        return f623lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11877getLambda12$app_githubDebug() {
        return f624lambda12;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11878getLambda2$app_githubDebug() {
        return f625lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11879getLambda3$app_githubDebug() {
        return f626lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11880getLambda4$app_githubDebug() {
        return f627lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11881getLambda5$app_githubDebug() {
        return f628lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11882getLambda6$app_githubDebug() {
        return f629lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11883getLambda7$app_githubDebug() {
        return f630lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11884getLambda8$app_githubDebug() {
        return f631lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11885getLambda9$app_githubDebug() {
        return f632lambda9;
    }
}

package com.openminis.app.webapp;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.CloseKt;
import androidx.compose.material.icons.outlined.OpenInBrowserKt;
import androidx.compose.material.icons.outlined.RefreshKt;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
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

/* JADX INFO: compiled from: WebAppActivity.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WebAppActivityKt {
    public static final ComposableSingletons$WebAppActivityKt INSTANCE = new ComposableSingletons$WebAppActivityKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1003lambda1 = ComposableLambdaKt.composableLambdaInstance(-866624612, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C222@9413L46,222@9408L52:WebAppActivity.kt#1l2y65");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-866624612, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt.lambda-1.<anonymous> (WebAppActivity.kt:222)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_activity_label, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1004lambda2 = ComposableLambdaKt.composableLambdaInstance(2144537824, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C222@9388L75:WebAppActivity.kt#1l2y65");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2144537824, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt.lambda-2.<anonymous> (WebAppActivity.kt:222)");
            }
            AppBarKt.m2305TopAppBarGHTll3U(ComposableSingletons$WebAppActivityKt.INSTANCE.m12783getLambda1$app_githubDebug(), null, null, null, 0.0f, null, null, null, $composer, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f1005lambda3 = ComposableLambdaKt.composableLambdaInstance(-1512624789, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C245@10793L45,245@10788L51:WebAppActivity.kt#1l2y65");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1512624789, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt.lambda-3.<anonymous> (WebAppActivity.kt:245)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_open_in_minis, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1006lambda4 = ComposableLambdaKt.composableLambdaInstance(-1917173379, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C375@15670L44,373@15567L206:WebAppActivity.kt#1l2y65");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1917173379, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt.lambda-4.<anonymous> (WebAppActivity.kt:373)");
                }
                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.webapp_action_close, $composer, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), $composer, 3072, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1007lambda5 = ComposableLambdaKt.composableLambdaInstance(635653364, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C382@15954L45,380@15849L209:WebAppActivity.kt#1l2y65");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(635653364, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt.lambda-5.<anonymous> (WebAppActivity.kt:380)");
                }
                IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.webapp_action_reload, $composer, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), $composer, 3072, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1008lambda6 = ComposableLambdaKt.composableLambdaInstance(-639270282, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C400@16739L44,398@16636L206:WebAppActivity.kt#1l2y65");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-639270282, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt.lambda-6.<anonymous> (WebAppActivity.kt:398)");
                }
                IconKt.m2682Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.webapp_action_share, $composer, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), $composer, 3072, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1009lambda7 = ComposableLambdaKt.composableLambdaInstance(870751543, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C407@17036L51,405@16925L221:WebAppActivity.kt#1l2y65");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(870751543, $changed, -1, "com.openminis.app.webapp.ComposableSingletons$WebAppActivityKt.lambda-7.<anonymous> (WebAppActivity.kt:405)");
                }
                IconKt.m2682Iconww6aTOc(OpenInBrowserKt.getOpenInBrowser(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.webapp_action_open_browser, $composer, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), $composer, 3072, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12783getLambda1$app_githubDebug() {
        return f1003lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12784getLambda2$app_githubDebug() {
        return f1004lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m12785getLambda3$app_githubDebug() {
        return f1005lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12786getLambda4$app_githubDebug() {
        return f1006lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12787getLambda5$app_githubDebug() {
        return f1007lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12788getLambda6$app_githubDebug() {
        return f1008lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12789getLambda7$app_githubDebug() {
        return f1009lambda7;
    }
}

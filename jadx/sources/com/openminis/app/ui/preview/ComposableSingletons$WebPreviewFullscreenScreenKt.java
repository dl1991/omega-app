package com.openminis.app.ui.preview;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.CloseKt;
import androidx.compose.material.icons.outlined.FullscreenExitKt;
import androidx.compose.material.icons.outlined.OpenInBrowserKt;
import androidx.compose.material.icons.outlined.RefreshKt;
import androidx.compose.material.icons.outlined.StopKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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

/* JADX INFO: compiled from: WebPreviewFullscreenScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WebPreviewFullscreenScreenKt {
    public static final ComposableSingletons$WebPreviewFullscreenScreenKt INSTANCE = new ComposableSingletons$WebPreviewFullscreenScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f424lambda1 = ComposableLambdaKt.composableLambdaInstance(-930697911, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C292@12170L54,292@12165L60:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-930697911, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-1.<anonymous> (WebPreviewFullscreenScreen.kt:292)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webapp_action_exit_fullscreen, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f426lambda2 = ComposableLambdaKt.composableLambdaInstance(-1392017076, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C294@12289L62:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1392017076, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-2.<anonymous> (WebPreviewFullscreenScreen.kt:294)");
            }
            IconKt.m2682Iconww6aTOc(FullscreenExitKt.getFullscreenExit(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f427lambda3 = ComposableLambdaKt.composableLambdaInstance(282369536, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C304@12691L40,304@12686L46:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(282369536, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-3.<anonymous> (WebPreviewFullscreenScreen.kt:304)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_stop, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f428lambda4 = ComposableLambdaKt.composableLambdaInstance(-663716541, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C306@12796L52:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-663716541, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-4.<anonymous> (WebPreviewFullscreenScreen.kt:306)");
            }
            IconKt.m2682Iconww6aTOc(StopKt.getStop(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f429lambda5 = ComposableLambdaKt.composableLambdaInstance(211153097, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C315@13162L42,315@13157L48:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(211153097, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-5.<anonymous> (WebPreviewFullscreenScreen.kt:315)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_reload, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f430lambda6 = ComposableLambdaKt.composableLambdaInstance(-250166068, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C317@13269L55:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-250166068, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-6.<anonymous> (WebPreviewFullscreenScreen.kt:317)");
            }
            IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f431lambda7 = ComposableLambdaKt.composableLambdaInstance(58308270, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C326@13625L49,326@13620L55:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(58308270, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-7.<anonymous> (WebPreviewFullscreenScreen.kt:326)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_open_external, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f432lambda8 = ComposableLambdaKt.composableLambdaInstance(1250959985, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C328@13731L61:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1250959985, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-8.<anonymous> (WebPreviewFullscreenScreen.kt:328)");
            }
            IconKt.m2682Iconww6aTOc(OpenInBrowserKt.getOpenInBrowser(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f433lambda9 = ComposableLambdaKt.composableLambdaInstance(1529537061, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C339@14169L41,340@14285L11,338@14139L186:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1529537061, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-9.<anonymous> (WebPreviewFullscreenScreen.kt:338)");
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_close, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2425getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f425lambda10 = ComposableLambdaKt.composableLambdaInstance(911567144, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C347@14572L11,344@14397L215:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(911567144, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewFullscreenScreenKt.lambda-10.<anonymous> (WebPreviewFullscreenScreen.kt:344)");
                }
                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2425getError0d7_KjU(), $composer, 48, 4);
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
    public final Function2<Composer, Integer, Unit> m11450getLambda1$app_githubDebug() {
        return f424lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11451getLambda10$app_githubDebug() {
        return f425lambda10;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11452getLambda2$app_githubDebug() {
        return f426lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11453getLambda3$app_githubDebug() {
        return f427lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11454getLambda4$app_githubDebug() {
        return f428lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11455getLambda5$app_githubDebug() {
        return f429lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11456getLambda6$app_githubDebug() {
        return f430lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11457getLambda7$app_githubDebug() {
        return f431lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11458getLambda8$app_githubDebug() {
        return f432lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11459getLambda9$app_githubDebug() {
        return f433lambda9;
    }
}

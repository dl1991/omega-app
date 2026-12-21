package com.openminis.app.ui.preview;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddToHomeScreenKt;
import androidx.compose.material.icons.filled.FullscreenKt;
import androidx.compose.material.icons.filled.OpenInBrowserKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material3.IconKt;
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

/* JADX INFO: compiled from: WebPreviewBottomSheet.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WebPreviewBottomSheetKt {
    public static final ComposableSingletons$WebPreviewBottomSheetKt INSTANCE = new ComposableSingletons$WebPreviewBottomSheetKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f416lambda1 = ComposableLambdaKt.composableLambdaInstance(-1100320315, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C361@16217L49,361@16212L55:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1100320315, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-1.<anonymous> (WebPreviewBottomSheet.kt:361)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_open_external, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f417lambda2 = ComposableLambdaKt.composableLambdaInstance(-1081129016, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C363@16331L60:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1081129016, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-2.<anonymous> (WebPreviewBottomSheet.kt:363)");
            }
            IconKt.m2682Iconww6aTOc(OpenInBrowserKt.getOpenInBrowser(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f418lambda3 = ComposableLambdaKt.composableLambdaInstance(630812284, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C371@16665L42,371@16660L48:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(630812284, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-3.<anonymous> (WebPreviewBottomSheet.kt:371)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_reload, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f419lambda4 = ComposableLambdaKt.composableLambdaInstance(1893781439, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C373@16772L54:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1893781439, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-4.<anonymous> (WebPreviewBottomSheet.kt:373)");
            }
            IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f420lambda5 = ComposableLambdaKt.composableLambdaInstance(-2019511136, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C401@17947L51,401@17942L57:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2019511136, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-5.<anonymous> (WebPreviewBottomSheet.kt:401)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_open_fullscreen, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f421lambda6 = ComposableLambdaKt.composableLambdaInstance(1474306787, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C403@18071L57:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1474306787, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-6.<anonymous> (WebPreviewBottomSheet.kt:403)");
            }
            IconKt.m2682Iconww6aTOc(FullscreenKt.getFullscreen(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f422lambda7 = ComposableLambdaKt.composableLambdaInstance(2051696279, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C413@18489L47,413@18484L53:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2051696279, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-7.<anonymous> (WebPreviewBottomSheet.kt:413)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.webpreview_pin_to_home, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f423lambda8 = ComposableLambdaKt.composableLambdaInstance(946294810, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C415@18609L62:WebPreviewBottomSheet.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(946294810, $changed, -1, "com.openminis.app.ui.preview.ComposableSingletons$WebPreviewBottomSheetKt.lambda-8.<anonymous> (WebPreviewBottomSheet.kt:415)");
            }
            IconKt.m2682Iconww6aTOc(AddToHomeScreenKt.getAddToHomeScreen(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11442getLambda1$app_githubDebug() {
        return f416lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11443getLambda2$app_githubDebug() {
        return f417lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11444getLambda3$app_githubDebug() {
        return f418lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11445getLambda4$app_githubDebug() {
        return f419lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11446getLambda5$app_githubDebug() {
        return f420lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11447getLambda6$app_githubDebug() {
        return f421lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11448getLambda7$app_githubDebug() {
        return f422lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11449getLambda8$app_githubDebug() {
        return f423lambda8;
    }
}

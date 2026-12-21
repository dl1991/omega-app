package com.openminis.app.ui.sandbox;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.PrintKt;
import androidx.compose.material.icons.filled.ShareKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilePreviewScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$FilePreviewScreenKt {
    public static final ComposableSingletons$FilePreviewScreenKt INSTANCE = new ComposableSingletons$FilePreviewScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f457lambda1 = ComposableLambdaKt.composableLambdaInstance(1948585789, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C273@12823L36,273@12760L100:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1948585789, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-1.<anonymous> (FilePreviewScreen.kt:273)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.common_back, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f458lambda2 = ComposableLambdaKt.composableLambdaInstance(170204046, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C280@13230L42,280@13183L90:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(170204046, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-2.<anonymous> (FilePreviewScreen.kt:280)");
            }
            IconKt.m2682Iconww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.filepreview_share, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f459lambda3 = ComposableLambdaKt.composableLambdaInstance(-1260843735, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C291@14018L37,291@13971L85:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1260843735, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-3.<anonymous> (FilePreviewScreen.kt:291)");
            }
            IconKt.m2682Iconww6aTOc(PrintKt.getPrint(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.action_print, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f460lambda4 = ComposableLambdaKt.composableLambdaInstance(325105376, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C306@14852L52,306@14802L103:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(325105376, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-4.<anonymous> (FilePreviewScreen.kt:306)");
            }
            IconKt.m2682Iconww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.filepreview_save_to_gallery, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f461lambda5 = ComposableLambdaKt.composableLambdaInstance(1019900073, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C311@15237L44,311@15187L95:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1019900073, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-5.<anonymous> (FilePreviewScreen.kt:311)");
            }
            IconKt.m2682Iconww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.filepreview_save_as, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f462lambda6 = ComposableLambdaKt.composableLambdaInstance(-983904045, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C744@33115L52,744@33110L58:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-983904045, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-6.<anonymous> (FilePreviewScreen.kt:744)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.filepreview_open_externally, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f463lambda7 = ComposableLambdaKt.composableLambdaInstance(1422930671, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1075@47284L48,1075@47279L54:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1422930671, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-7.<anonymous> (FilePreviewScreen.kt:1075)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.filepreview_apk_install, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f464lambda8 = ComposableLambdaKt.composableLambdaInstance(1874612362, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C1209@52899L52,1209@52894L58:FilePreviewScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1874612362, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$FilePreviewScreenKt.lambda-8.<anonymous> (FilePreviewScreen.kt:1209)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.filepreview_open_externally, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11524getLambda1$app_githubDebug() {
        return f457lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11525getLambda2$app_githubDebug() {
        return f458lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11526getLambda3$app_githubDebug() {
        return f459lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11527getLambda4$app_githubDebug() {
        return f460lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11528getLambda5$app_githubDebug() {
        return f461lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11529getLambda6$app_githubDebug() {
        return f462lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11530getLambda7$app_githubDebug() {
        return f463lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11531getLambda8$app_githubDebug() {
        return f464lambda8;
    }
}

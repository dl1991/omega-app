package com.openminis.app.ui.sandbox;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.BoltKt;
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
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$MirrorSettingsScreenKt {
    public static final ComposableSingletons$MirrorSettingsScreenKt INSTANCE = new ComposableSingletons$MirrorSettingsScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f465lambda1 = ComposableLambdaKt.composableLambdaInstance(481415374, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C506@20443L82:MirrorSettingsScreen.kt#ov3rmr");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(481415374, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt.lambda-1.<anonymous> (MirrorSettingsScreen.kt:506)");
                }
                MirrorSettingsScreenKt.m11595CircleIconBadgeRPmYEkk(BoltKt.getBolt(Icons.Filled.INSTANCE), OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), $composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f466lambda2 = ComposableLambdaKt.composableLambdaInstance(1367286859, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C634@24751L36,634@24688L100:MirrorSettingsScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1367286859, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt.lambda-2.<anonymous> (MirrorSettingsScreen.kt:634)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.mirror_back, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f467lambda3 = ComposableLambdaKt.composableLambdaInstance(1870839069, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C657@25571L49,657@25566L55:MirrorSettingsScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1870839069, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt.lambda-3.<anonymous> (MirrorSettingsScreen.kt:657)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mirror_use_mirror_toggle, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f468lambda4 = ComposableLambdaKt.composableLambdaInstance(269056961, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C690@26960L48,690@26955L54:MirrorSettingsScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(269056961, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt.lambda-4.<anonymous> (MirrorSettingsScreen.kt:690)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mirror_official_default, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f469lambda5 = ComposableLambdaKt.composableLambdaInstance(-1037862696, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C739@29287L82:MirrorSettingsScreen.kt#ov3rmr");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1037862696, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$MirrorSettingsScreenKt.lambda-5.<anonymous> (MirrorSettingsScreen.kt:739)");
                }
                MirrorSettingsScreenKt.m11595CircleIconBadgeRPmYEkk(BoltKt.getBolt(Icons.Filled.INSTANCE), OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), $composer, 0);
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
    public final Function2<Composer, Integer, Unit> m11532getLambda1$app_githubDebug() {
        return f465lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11533getLambda2$app_githubDebug() {
        return f466lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11534getLambda3$app_githubDebug() {
        return f467lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11535getLambda4$app_githubDebug() {
        return f468lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11536getLambda5$app_githubDebug() {
        return f469lambda5;
    }
}

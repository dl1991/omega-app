package com.openminis.app.ui.onboarding;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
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

/* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$OnboardingModelSelectionScreenKt {
    public static final ComposableSingletons$OnboardingModelSelectionScreenKt INSTANCE = new ComposableSingletons$OnboardingModelSelectionScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f405lambda1 = ComposableLambdaKt.composableLambdaInstance(-2100274017, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C163@7320L55,163@7315L61:OnboardingModelSelectionScreen.kt#lgtpdr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2100274017, $changed, -1, "com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt.lambda-1.<anonymous> (OnboardingModelSelectionScreen.kt:163)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_select_models_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f406lambda2 = ComposableLambdaKt.composableLambdaInstance(-1603874848, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C166@7553L36,166@7490L100:OnboardingModelSelectionScreen.kt#lgtpdr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1603874848, $changed, -1, "com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt.lambda-2.<anonymous> (OnboardingModelSelectionScreen.kt:166)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.common_back, $composer, 0), (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f407lambda3 = ComposableLambdaKt.composableLambdaInstance(-1440115277, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C171@7745L36,171@7740L42:OnboardingModelSelectionScreen.kt#lgtpdr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1440115277, $changed, -1, "com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt.lambda-3.<anonymous> (OnboardingModelSelectionScreen.kt:171)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_skip, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f408lambda4 = ComposableLambdaKt.composableLambdaInstance(-331102190, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C193@8471L49,193@8466L55:OnboardingModelSelectionScreen.kt#lgtpdr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331102190, $changed, -1, "com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt.lambda-4.<anonymous> (OnboardingModelSelectionScreen.kt:193)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_filter_models, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f409lambda5 = ComposableLambdaKt.composableLambdaInstance(-443626609, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
            ComposerKt.sourceInformation($composer, "C359@16173L48,359@16168L54:OnboardingModelSelectionScreen.kt#lgtpdr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-443626609, $changed, -1, "com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt.lambda-5.<anonymous> (OnboardingModelSelectionScreen.kt:359)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_models_retry, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f410lambda6 = ComposableLambdaKt.composableLambdaInstance(-1051779062, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C367@16563L55,367@16558L61:OnboardingModelSelectionScreen.kt#lgtpdr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1051779062, $changed, -1, "com.openminis.app.ui.onboarding.ComposableSingletons$OnboardingModelSelectionScreenKt.lambda-6.<anonymous> (OnboardingModelSelectionScreen.kt:367)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_models_add_manually, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11421getLambda1$app_githubDebug() {
        return f405lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11422getLambda2$app_githubDebug() {
        return f406lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11423getLambda3$app_githubDebug() {
        return f407lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11424getLambda4$app_githubDebug() {
        return f408lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11425getLambda5$app_githubDebug() {
        return f409lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11426getLambda6$app_githubDebug() {
        return f410lambda6;
    }
}

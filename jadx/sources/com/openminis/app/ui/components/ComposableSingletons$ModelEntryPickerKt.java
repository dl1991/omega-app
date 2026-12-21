package com.openminis.app.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.outlined.BoltKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ModelEntryPicker.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModelEntryPickerKt {
    public static final ComposableSingletons$ModelEntryPickerKt INSTANCE = new ComposableSingletons$ModelEntryPickerKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f379lambda1 = ComposableLambdaKt.composableLambdaInstance(-1071543468, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ComposableSingletons$ModelEntryPickerKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C176@8569L11,172@8380L236:ModelEntryPicker.kt#dpus3e");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071543468, $changed, -1, "com.openminis.app.ui.components.ComposableSingletons$ModelEntryPickerKt.lambda-1.<anonymous> (ModelEntryPicker.kt:172)");
                }
                IconKt.m2682Iconww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2438getOnSurfaceVariant0d7_KjU(), $composer, 432, 0);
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
    private static Function2<Composer, Integer, Unit> f380lambda2 = ComposableLambdaKt.composableLambdaInstance(-31771093, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ComposableSingletons$ModelEntryPickerKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C353@18153L22:ModelEntryPicker.kt#dpus3e");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-31771093, $changed, -1, "com.openminis.app.ui.components.ComposableSingletons$ModelEntryPickerKt.lambda-2.<anonymous> (ModelEntryPicker.kt:353)");
            }
            ModelEntryPickerKt.ModelRowSeparatorDot($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f381lambda3 = ComposableLambdaKt.composableLambdaInstance(79588388, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ComposableSingletons$ModelEntryPickerKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C376@19538L41,377@19642L11,374@19410L363:ModelEntryPicker.kt#dpus3e");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(79588388, $changed, -1, "com.openminis.app.ui.components.ComposableSingletons$ModelEntryPickerKt.lambda-3.<anonymous> (ModelEntryPicker.kt:374)");
                }
                IconKt.m2682Iconww6aTOc(BoltKt.getBolt(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.quicktest_button, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2443getPrimary0d7_KjU(), $composer, 384, 0);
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
    public final Function2<Composer, Integer, Unit> m11074getLambda1$app_githubDebug() {
        return f379lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11075getLambda2$app_githubDebug() {
        return f380lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11076getLambda3$app_githubDebug() {
        return f381lambda3;
    }
}

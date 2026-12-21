package com.openminis.app.ui.browser;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.HistoryKt;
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

/* JADX INFO: compiled from: BrowserSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserSheetKt {
    public static final ComposableSingletons$BrowserSheetKt INSTANCE = new ComposableSingletons$BrowserSheetKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f217lambda1 = ComposableLambdaKt.composableLambdaInstance(1143945724, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C180@8849L40,180@8804L119:BrowserSheet.kt#3hn1to");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1143945724, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt.lambda-1.<anonymous> (BrowserSheet.kt:180)");
                }
                IconKt.m2682Iconww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.browser_new_tab, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, $composer, 384, 8);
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
    private static Function2<Composer, Integer, Unit> f218lambda2 = ComposableLambdaKt.composableLambdaInstance(955046771, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C222@10993L47,222@10944L130:BrowserSheet.kt#3hn1to");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(955046771, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt.lambda-2.<anonymous> (BrowserSheet.kt:222)");
                }
                IconKt.m2682Iconww6aTOc(HistoryKt.getHistory(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.browser_history_action, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), 0L, $composer, 384, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f219lambda3 = ComposableLambdaKt.composableLambdaInstance(746547186, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C293@14693L37,291@14581L245:BrowserSheet.kt#3hn1to");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(746547186, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt.lambda-3.<anonymous> (BrowserSheet.kt:291)");
                }
                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.browser_stop, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), 0L, $composer, 384, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f220lambda4 = ComposableLambdaKt.composableLambdaInstance(127984198, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C524@24125L42,526@24263L11,522@24037L273:BrowserSheet.kt#3hn1to");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(127984198, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserSheetKt.lambda-4.<anonymous> (BrowserSheet.kt:522)");
                }
                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.browser_close_tab, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2438getOnSurfaceVariant0d7_KjU(), $composer, 384, 0);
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
    public final Function2<Composer, Integer, Unit> m10300getLambda1$app_githubDebug() {
        return f217lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10301getLambda2$app_githubDebug() {
        return f218lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10302getLambda3$app_githubDebug() {
        return f219lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10303getLambda4$app_githubDebug() {
        return f220lambda4;
    }
}

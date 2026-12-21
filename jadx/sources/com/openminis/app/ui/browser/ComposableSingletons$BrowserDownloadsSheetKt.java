package com.openminis.app.ui.browser;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CancelKt;
import androidx.compose.material.icons.filled.OpenInNewKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BrowserDownloadsSheetKt {
    public static final ComposableSingletons$BrowserDownloadsSheetKt INSTANCE = new ComposableSingletons$BrowserDownloadsSheetKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f193lambda1 = ComposableLambdaKt.composableLambdaInstance(-2117638486, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserDownloadsSheetKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope MinisTextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MinisTextButton, "$this$MinisTextButton");
            ComposerKt.sourceInformation($composer, "C92@4052L48,92@4047L54:BrowserDownloadsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2117638486, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserDownloadsSheetKt.lambda-1.<anonymous> (BrowserDownloadsSheet.kt:92)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.browser_downloads_clear, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f194lambda2 = ComposableLambdaKt.composableLambdaInstance(-812776677, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserDownloadsSheetKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C207@9065L49,208@9161L11,205@8968L244:BrowserDownloadsSheet.kt#3hn1to");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-812776677, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserDownloadsSheetKt.lambda-2.<anonymous> (BrowserDownloadsSheet.kt:205)");
                }
                IconKt.m2682Iconww6aTOc(CancelKt.getCancel(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.browser_downloads_cancel, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), $composer, 0, 4);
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
    private static Function2<Composer, Integer, Unit> f195lambda3 = ComposableLambdaKt.composableLambdaInstance(-492563708, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.ComposableSingletons$BrowserDownloadsSheetKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C216@9468L47,217@9562L11,214@9368L236:BrowserDownloadsSheet.kt#3hn1to");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-492563708, $changed, -1, "com.openminis.app.ui.browser.ComposableSingletons$BrowserDownloadsSheetKt.lambda-3.<anonymous> (BrowserDownloadsSheet.kt:214)");
                }
                IconKt.m2682Iconww6aTOc(OpenInNewKt.getOpenInNew(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.browser_downloads_open, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 0, 4);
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
    public final Function3<RowScope, Composer, Integer, Unit> m10276getLambda1$app_githubDebug() {
        return f193lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10277getLambda2$app_githubDebug() {
        return f194lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10278getLambda3$app_githubDebug() {
        return f195lambda3;
    }
}

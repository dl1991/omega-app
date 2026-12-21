package com.mibot.cap.phone.a11y;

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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenShareConsent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ScreenShareConsentKt {
    public static final ComposableSingletons$ScreenShareConsentKt INSTANCE = new ComposableSingletons$ScreenShareConsentKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f72lambda1 = ComposableLambdaKt.composableLambdaInstance(-401630993, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mibot.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C39@1970L46,39@1965L52:ScreenShareConsent.kt#9gv6g4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-401630993, $changed, -1, "com.mibot.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt.lambda-1.<anonymous> (ScreenShareConsent.kt:39)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_allow, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f73lambda2 = ComposableLambdaKt.composableLambdaInstance(674041112, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mibot.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C40@2073L48,40@2068L54:ScreenShareConsent.kt#9gv6g4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(674041112, $changed, -1, "com.mibot.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt.lambda-2.<anonymous> (ScreenShareConsent.kt:40)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_unblock, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f74lambda3 = ComposableLambdaKt.composableLambdaInstance(-979896393, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mibot.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C41@2178L47,41@2173L53:ScreenShareConsent.kt#9gv6g4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-979896393, $changed, -1, "com.mibot.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt.lambda-3.<anonymous> (ScreenShareConsent.kt:41)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8566getLambda1$app_githubDebug() {
        return f72lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8567getLambda2$app_githubDebug() {
        return f73lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8568getLambda3$app_githubDebug() {
        return f74lambda3;
    }
}

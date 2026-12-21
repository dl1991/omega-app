package com.openminis.app.ui.chat;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.outlined.StopCircleKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: HelperUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$HelperUiKt {
    public static final ComposableSingletons$HelperUiKt INSTANCE = new ComposableSingletons$HelperUiKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f304lambda1 = ComposableLambdaKt.composableLambdaInstance(87625721, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$HelperUiKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1423@77536L37,1423@77582L10,1423@77473L132:HelperUi.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(87625721, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$HelperUiKt.lambda-1.<anonymous> (HelperUi.kt:1423)");
            }
            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.helper_close, $composer, 0), (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU(), $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f305lambda2 = ComposableLambdaKt.composableLambdaInstance(399278221, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$HelperUiKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1451@79586L36,1451@79533L114:HelperUi.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(399278221, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$HelperUiKt.lambda-2.<anonymous> (HelperUi.kt:1451)");
            }
            IconKt.m2682Iconww6aTOc(StopCircleKt.getStopCircle(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.helper_stop, $composer, 0), (Modifier) null, HelperUiKt.getHelperStatusRed(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10586getLambda1$app_githubDebug() {
        return f304lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10587getLambda2$app_githubDebug() {
        return f305lambda2;
    }
}

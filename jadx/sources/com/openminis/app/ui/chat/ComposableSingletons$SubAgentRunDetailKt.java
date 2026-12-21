package com.openminis.app.ui.chat;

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
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SubAgentRunDetailKt {
    public static final ComposableSingletons$SubAgentRunDetailKt INSTANCE = new ComposableSingletons$SubAgentRunDetailKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f351lambda1 = ComposableLambdaKt.composableLambdaInstance(94751273, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C606@28837L51,606@28832L75:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(94751273, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt.lambda-1.<anonymous> (SubAgentRunDetail.kt:606)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.subagent_detail_steer_hint, $composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f352lambda2 = ComposableLambdaKt.composableLambdaInstance(1183220438, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C664@31767L36,664@31762L67:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1183220438, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt.lambda-2.<anonymous> (SubAgentRunDetail.kt:664)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.helper_stop, $composer, 0), (Modifier) null, HelperUiKt.getHelperStatusRed(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 384, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f353lambda3 = ComposableLambdaKt.composableLambdaInstance(598448788, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C667@31946L38,667@31941L44:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(598448788, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt.lambda-3.<anonymous> (SubAgentRunDetail.kt:667)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.common_cancel, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f354lambda4 = ComposableLambdaKt.composableLambdaInstance(614029679, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C658@31392L59,658@31387L65:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(614029679, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt.lambda-4.<anonymous> (SubAgentRunDetail.kt:658)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.subagent_detail_stop_confirm_title, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f355lambda5 = ComposableLambdaKt.composableLambdaInstance(321643854, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C659@31482L61,659@31477L67:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(321643854, $changed, -1, "com.openminis.app.ui.chat.ComposableSingletons$SubAgentRunDetailKt.lambda-5.<anonymous> (SubAgentRunDetail.kt:659)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.subagent_detail_stop_confirm_message, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10633getLambda1$app_githubDebug() {
        return f351lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10634getLambda2$app_githubDebug() {
        return f352lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m10635getLambda3$app_githubDebug() {
        return f353lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10636getLambda4$app_githubDebug() {
        return f354lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10637getLambda5$app_githubDebug() {
        return f355lambda5;
    }
}

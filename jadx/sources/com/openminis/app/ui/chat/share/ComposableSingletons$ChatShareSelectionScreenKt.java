package com.openminis.app.ui.chat.share;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.VerticalAlignBottomKt;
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
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ChatShareSelectionScreenKt {
    public static final ComposableSingletons$ChatShareSelectionScreenKt INSTANCE = new ComposableSingletons$ChatShareSelectionScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f365lambda1 = ComposableLambdaKt.composableLambdaInstance(481134287, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C422@19800L52,422@19795L58:ChatShareSelectionScreen.kt#nvadn7");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(481134287, $changed, -1, "com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt.lambda-1.<anonymous> (ChatShareSelectionScreen.kt:422)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_select_all_below, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f366lambda2 = ComposableLambdaKt.composableLambdaInstance(-210408980, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C424@19948L98:ChatShareSelectionScreen.kt#nvadn7");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-210408980, $changed, -1, "com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt.lambda-2.<anonymous> (ChatShareSelectionScreen.kt:424)");
            }
            IconKt.m2682Iconww6aTOc(VerticalAlignBottomKt.getVerticalAlignBottom(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f367lambda3 = ComposableLambdaKt.composableLambdaInstance(664135352, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C427@20124L54,427@20119L60:ChatShareSelectionScreen.kt#nvadn7");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(664135352, $changed, -1, "com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt.lambda-3.<anonymous> (ChatShareSelectionScreen.kt:427)");
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_deselect_all_below, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f368lambda4 = ComposableLambdaKt.composableLambdaInstance(1810986645, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C429@20275L100:ChatShareSelectionScreen.kt#nvadn7");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1810986645, $changed, -1, "com.openminis.app.ui.chat.share.ComposableSingletons$ChatShareSelectionScreenKt.lambda-4.<anonymous> (ChatShareSelectionScreen.kt:429)");
            }
            IconKt.m2682Iconww6aTOc(androidx.compose.material.icons.outlined.VerticalAlignBottomKt.getVerticalAlignBottom(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11016getLambda1$app_githubDebug() {
        return f365lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11017getLambda2$app_githubDebug() {
        return f366lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11018getLambda3$app_githubDebug() {
        return f367lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11019getLambda4$app_githubDebug() {
        return f368lambda4;
    }
}

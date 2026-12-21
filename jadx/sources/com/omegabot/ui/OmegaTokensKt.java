package com.omegabot.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaTokens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008d\u0001\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0013\b\u0002\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00042\u001e\b\u0002\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"OmegaAppBar", "", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "navigationIcon", "actions", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "expandedHeight", "Landroidx/compose/ui/unit/Dp;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "colors", "Landroidx/compose/material3/TopAppBarColors;", "scrollBehavior", "Landroidx/compose/material3/TopAppBarScrollBehavior;", "OmegaAppBar-GHTll3U", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaTokensKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAppBar_GHTll3U$lambda$0(Function2 function2, Modifier modifier, Function2 function3, Function3 function4, float f, WindowInsets windowInsets, TopAppBarColors topAppBarColors, TopAppBarScrollBehavior topAppBarScrollBehavior, int i, int i2, Composer composer, int i3) {
        m425OmegaAppBarGHTll3U(function2, modifier, function3, function4, f, windowInsets, topAppBarColors, topAppBarScrollBehavior, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: OmegaAppBar-GHTll3U, reason: not valid java name */
    public static final void m425OmegaAppBarGHTll3U(final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4, float expandedHeight, WindowInsets windowInsets, TopAppBarColors colors, TopAppBarScrollBehavior scrollBehavior, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function2<? super Composer, ? super Integer, Unit> function2M46getLambda1$app_githubDebug;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3M47getLambda2$app_githubDebug;
        WindowInsets windowInsets2;
        Modifier modifier3;
        float expandedHeight2;
        TopAppBarColors colors2;
        TopAppBarScrollBehavior scrollBehavior2;
        Modifier modifier4;
        float expandedHeight3;
        TopAppBarColors colors3;
        Function2<? super Composer, ? super Integer, Unit> function5;
        TopAppBarScrollBehavior scrollBehavior3;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function6;
        WindowInsets windowInsets3;
        Intrinsics.checkNotNullParameter(function2, "title");
        Composer $composer2 = $composer.startRestartGroup(1521770833);
        ComposerKt.sourceInformation($composer2, "C(OmegaAppBar)P(6,3,4!1,2:c#ui.unit.Dp,7)84@3696L7,85@3767L898,85@3708L957:OmegaTokens.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function2M46getLambda1$app_githubDebug = function3;
        } else if (($changed & 384) == 0) {
            function2M46getLambda1$app_githubDebug = function3;
            $dirty |= $composer2.changedInstance(function2M46getLambda1$app_githubDebug) ? 256 : 128;
        } else {
            function2M46getLambda1$app_githubDebug = function3;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function3M47getLambda2$app_githubDebug = function4;
        } else if (($changed & 3072) == 0) {
            function3M47getLambda2$app_githubDebug = function4;
            $dirty |= $composer2.changedInstance(function3M47getLambda2$app_githubDebug) ? 2048 : 1024;
        } else {
            function3M47getLambda2$app_githubDebug = function4;
        }
        if ((196608 & $changed) == 0) {
            if ((i & 32) == 0) {
                windowInsets2 = windowInsets;
                int i5 = $composer2.changed(windowInsets2) ? 131072 : 65536;
                $dirty |= i5;
            } else {
                windowInsets2 = windowInsets;
            }
            $dirty |= i5;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((66707 & $dirty) == 66706 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            expandedHeight3 = expandedHeight;
            colors3 = colors;
            scrollBehavior3 = scrollBehavior;
            modifier4 = modifier2;
            function5 = function2M46getLambda1$app_githubDebug;
            function6 = function3M47getLambda2$app_githubDebug;
            windowInsets3 = windowInsets2;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "80@3501L12");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
                if (i3 != 0) {
                    function2M46getLambda1$app_githubDebug = ComposableSingletons$OmegaTokensKt.INSTANCE.m46getLambda1$app_githubDebug();
                }
                if (i4 != 0) {
                    function3M47getLambda2$app_githubDebug = ComposableSingletons$OmegaTokensKt.INSTANCE.m47getLambda2$app_githubDebug();
                }
                expandedHeight2 = (i & 16) != 0 ? Dp.constructor-impl(48) : expandedHeight;
                if ((i & 32) != 0) {
                    $dirty &= -458753;
                    windowInsets2 = TopAppBarDefaults.INSTANCE.getWindowInsets($composer2, TopAppBarDefaults.$stable);
                }
                colors2 = (i & 64) != 0 ? null : colors;
                scrollBehavior2 = (i & 128) != 0 ? null : scrollBehavior;
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 32) != 0) {
                    $dirty &= -458753;
                }
                colors2 = colors;
                scrollBehavior2 = scrollBehavior;
                modifier3 = modifier2;
                expandedHeight2 = expandedHeight;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1521770833, $dirty, -1, "com.omegabot.ui.OmegaAppBar (OmegaTokens.kt:83)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.box-impl(s.m389getInk0d7_KjU())), ComposableLambdaKt.rememberComposableLambda(-975219183, true, new OmegaTokensKt$OmegaAppBar$1(modifier3, windowInsets2, s, function3M47getLambda2$app_githubDebug, function2M46getLambda1$app_githubDebug, function2), $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
            expandedHeight3 = expandedHeight2;
            colors3 = colors2;
            function5 = function2M46getLambda1$app_githubDebug;
            scrollBehavior3 = scrollBehavior2;
            function6 = function3M47getLambda2$app_githubDebug;
            windowInsets3 = windowInsets2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier4;
            final Function2<? super Composer, ? super Integer, Unit> function7 = function5;
            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function8 = function6;
            final float f = expandedHeight3;
            final WindowInsets windowInsets4 = windowInsets3;
            final TopAppBarColors topAppBarColors = colors3;
            final TopAppBarScrollBehavior topAppBarScrollBehavior = scrollBehavior3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaTokensKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaTokensKt.OmegaAppBar_GHTll3U$lambda$0(function2, modifier5, function7, function8, f, windowInsets4, topAppBarColors, topAppBarScrollBehavior, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

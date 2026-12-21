package com.mibot.ui.theme;

import android.content.Context;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.omegabot.ui.OmegaPrefs;
import com.omegabot.ui.OmegaSkin;
import com.omegabot.ui.OmegaSkinsKt;
import com.openminis.app.browser.BrowserTabPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaTheme.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a4\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"MikaTheme", "", "dark", "", "reduceMotion", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "skin", "Lcom/omegabot/ui/OmegaSkin;"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class MikaThemeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaTheme$lambda$2(boolean z, boolean z2, Function2 function2, int i, int i2, Composer composer, int i3) {
        MikaTheme(z, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MikaTheme(boolean dark, final boolean reduceMotion, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(816324360);
        ComposerKt.sourceInformation($composer2, "C(MikaTheme)P(1,2)23@773L7,24@785L57,25@891L16,26@980L209,26@912L277:MikaTheme.kt#xvacrl");
        int $dirty = $changed;
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(reduceMotion) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 145) != 144 || !$composer2.getSkipping()) {
            if ((i & 1) != 0) {
                dark = false;
            }
            if (i2 != 0) {
                reduceMotion = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(816324360, $dirty2, -1, "com.mibot.ui.theme.MikaTheme (MikaTheme.kt:22)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(386240481);
            ComposerKt.sourceInformation($composer2, "CC(remember):MikaTheme.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(ctx);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                OmegaPrefs.INSTANCE.init(ctx);
                $composer2.updateRememberedValue(0);
                it$iv = 0;
            }
            ((Number) it$iv).intValue();
            $composer2.endReplaceGroup();
            final State skin$delegate = SnapshotStateKt.collectAsState(OmegaPrefs.INSTANCE.getSkin(), (CoroutineContext) null, $composer2, 0, 1);
            MaterialThemeKt.MaterialTheme(OmegaSkinsKt.omegaColorScheme(MikaTheme$lambda$1(skin$delegate)), (Shapes) null, (Typography) null, ComposableLambdaKt.rememberComposableLambda(-1519807268, true, new Function2<Composer, Integer, Unit>() { // from class: com.mibot.ui.theme.MikaThemeKt.MikaTheme.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C27@990L193:MikaTheme.kt#xvacrl");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1519807268, $changed2, -1, "com.mibot.ui.theme.MikaTheme.<anonymous> (MikaTheme.kt:27)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{OmegaSkinsKt.getLocalOmegaSkin().provides(MikaThemeKt.MikaTheme$lambda$1(skin$delegate)), OmegaSkinsKt.getLocalReduceMotion().provides(Boolean.valueOf(reduceMotion))}, function2, $composer3, ProvidedValue.$stable);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z = dark;
            final boolean z2 = reduceMotion;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.mibot.ui.theme.MikaThemeKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return MikaThemeKt.MikaTheme$lambda$2(z, z2, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaSkin MikaTheme$lambda$1(State<OmegaSkin> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaSkin) thisObj$iv;
    }
}

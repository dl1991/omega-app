package com.openminis.app.mibot.plugins;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.omegabot.core.OmegaControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
final class PluginScreensKt$PluginMarketScreen$5$1$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableState<String> $submitted$delegate;

    PluginScreensKt$PluginMarketScreen$5$1$1$1(MutableState<String> mutableState, MutableState<String> mutableState2) {
        this.$query$delegate = mutableState;
        this.$submitted$delegate = mutableState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $query$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $query$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState $query$delegate, MutableState $submitted$delegate) {
        $submitted$delegate.setValue(PluginScreensKt.PluginMarketScreen$lambda$4($query$delegate));
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C262@13208L14,262@13235L21,262@13189L68:PluginScreens.kt#hwx2u1");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(792632462, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:262)");
        }
        String strPluginMarketScreen$lambda$4 = PluginScreensKt.PluginMarketScreen$lambda$4(this.$query$delegate);
        $composer.startReplaceGroup(1624938540);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$query$delegate);
        final MutableState<String> mutableState = this.$query$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return PluginScreensKt$PluginMarketScreen$5$1$1$1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function1 function1 = (Function1) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(1624939411);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(this.$submitted$delegate) | $composer.changed(this.$query$delegate);
        final MutableState<String> mutableState2 = this.$query$delegate;
        final MutableState<String> mutableState3 = this.$submitted$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$1$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return PluginScreensKt$PluginMarketScreen$5$1$1$1.invoke$lambda$3$lambda$2(mutableState2, mutableState3);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        PluginScreensKt.SearchField(strPluginMarketScreen$lambda$4, function1, (Function0) it$iv2, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}

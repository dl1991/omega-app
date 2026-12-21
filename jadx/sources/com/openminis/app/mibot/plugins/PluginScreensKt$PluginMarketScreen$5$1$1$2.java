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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
final class PluginScreensKt$PluginMarketScreen$5$1$1$2 implements Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $oneClickOnly$delegate;
    final /* synthetic */ MutableState<MarketSort> $sort$delegate;
    final /* synthetic */ MutableState<String> $tab$delegate;

    PluginScreensKt$PluginMarketScreen$5$1$1$2(MutableState<MarketSort> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3) {
        this.$sort$delegate = mutableState;
        this.$oneClickOnly$delegate = mutableState2;
        this.$tab$delegate = mutableState3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $sort$delegate, MarketSort it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $sort$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState $oneClickOnly$delegate) {
        PluginScreensKt.PluginMarketScreen$lambda$17($oneClickOnly$delegate, !PluginScreensKt.PluginMarketScreen$lambda$16($oneClickOnly$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState $tab$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $tab$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$stickyHeader, int it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$stickyHeader, "$this$stickyHeader");
        ComposerKt.sourceInformation($composer, "C264@13336L13,264@13365L32,264@13404L12,264@13320L97:PluginScreens.kt#hwx2u1");
        if (($changed & 129) == 128 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(546329754, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:264)");
        }
        MarketSort marketSortPluginMarketScreen$lambda$12 = PluginScreensKt.PluginMarketScreen$lambda$12(this.$sort$delegate);
        $composer.startReplaceGroup(1624942635);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$sort$delegate);
        final MutableState<MarketSort> mutableState = this.$sort$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$2$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return PluginScreensKt$PluginMarketScreen$5$1$1$2.invoke$lambda$1$lambda$0(mutableState, (MarketSort) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function1 function1 = (Function1) it$iv;
        $composer.endReplaceGroup();
        boolean zPluginMarketScreen$lambda$16 = PluginScreensKt.PluginMarketScreen$lambda$16(this.$oneClickOnly$delegate);
        $composer.startReplaceGroup(1624943582);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(this.$oneClickOnly$delegate);
        final MutableState<Boolean> mutableState2 = this.$oneClickOnly$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$2$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return PluginScreensKt$PluginMarketScreen$5$1$1$2.invoke$lambda$3$lambda$2(mutableState2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function0 function0 = (Function0) it$iv2;
        $composer.endReplaceGroup();
        String strPluginMarketScreen$lambda$20 = PluginScreensKt.PluginMarketScreen$lambda$20(this.$tab$delegate);
        $composer.startReplaceGroup(1624944810);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(this.$tab$delegate);
        final MutableState<String> mutableState3 = this.$tab$delegate;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$2$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return PluginScreensKt$PluginMarketScreen$5$1$1$2.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        PluginScreensKt.FilterBar(marketSortPluginMarketScreen$lambda$12, function1, zPluginMarketScreen$lambda$16, function0, strPluginMarketScreen$lambda$20, (Function1) it$iv3, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}

package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mibot.providers.FreeModels;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $detailContext;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ MutableState<Boolean> $showPaid$delegate;

    ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$3(MutableState<Boolean> mutableState, Context context, ProviderInstance providerInstance) {
        this.$showPaid$delegate = mutableState;
        this.$detailContext = context;
        this.$instance = providerInstance;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C750@41615L198,750@41570L244:ProviderDetailScreen.kt#jsbuih");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(489712373, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:750)");
        }
        boolean zProviderDetailScreen$lambda$51 = ProviderDetailScreenKt.ProviderDetailScreen$lambda$51(this.$showPaid$delegate);
        $composer.startReplaceGroup(-1979196425);
        ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$showPaid$delegate) | $composer.changedInstance(this.$detailContext) | $composer.changedInstance(this.$instance);
        final Context context = this.$detailContext;
        final ProviderInstance providerInstance = this.$instance;
        final MutableState<Boolean> mutableState = this.$showPaid$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$3$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$3.invoke$lambda$1$lambda$0(context, providerInstance, mutableState, ((Boolean) obj).booleanValue());
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        SwitchKt.Switch(zProviderDetailScreen$lambda$51, (Function1) it$iv, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, $composer, 0, 124);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context $detailContext, ProviderInstance $instance, MutableState $showPaid$delegate, boolean it) {
        ProviderDetailScreenKt.ProviderDetailScreen$lambda$52($showPaid$delegate, it);
        FreeModels.INSTANCE.setShowPaid($detailContext, $instance.getId(), it);
        return Unit.INSTANCE;
    }
}

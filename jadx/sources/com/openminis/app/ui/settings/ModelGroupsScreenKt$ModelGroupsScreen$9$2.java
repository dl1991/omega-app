package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ModelGroupsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ModelGroupsScreenKt$ModelGroupsScreen$9$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<ModelGroup> $groupToDelete$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ ModelGroup $target;

    ModelGroupsScreenKt$ModelGroupsScreen$9$2(ProviderRepository providerRepository, ModelGroup modelGroup, MutableState<ModelGroup> mutableState) {
        this.$providerRepository = providerRepository;
        this.$target = modelGroup;
        this.$groupToDelete$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C440@22805L134,439@22758L397:ModelGroupsScreen.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1093919178, $changed, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous> (ModelGroupsScreen.kt:439)");
            }
            $composer.startReplaceGroup(-1178218042);
            ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$target);
            final ProviderRepository providerRepository = this.$providerRepository;
            final ModelGroup modelGroup = this.$target;
            final MutableState<ModelGroup> mutableState = this.$groupToDelete$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$9$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ModelGroupsScreenKt$ModelGroupsScreen$9$2.invoke$lambda$1$lambda$0(providerRepository, modelGroup, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m286getLambda14$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ModelGroup $target, MutableState $groupToDelete$delegate) {
        $providerRepository.removeGroup($target.getId());
        $groupToDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}

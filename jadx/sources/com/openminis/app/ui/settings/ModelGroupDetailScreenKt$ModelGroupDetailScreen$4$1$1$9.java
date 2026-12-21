package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$9 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;

    ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$9(MutableState<Boolean> mutableState) {
        this.$showDeleteDialog$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C612@34445L30,614@34535L27,619@34811L11,618@34742L109,613@34492L481,624@34990L30:ModelGroupDetailScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1250806330, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:612)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $composer, 6);
            $composer.startReplaceGroup(334798001);
            ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showDeleteDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$9$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) it$iv, PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), false, (Shape) null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m266getLambda11$app_githubDebug(), $composer, 805306422, 492);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $showDeleteDialog$delegate) {
        ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$4($showDeleteDialog$delegate, true);
        return Unit.INSTANCE;
    }
}

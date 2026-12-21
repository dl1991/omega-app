package com.omegabot.ui;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.omegabot.core.OmegaControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: OmegaScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaScreensKt$OmegaTasteScreen$1$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<Boolean> $on$delegate;

    OmegaScreensKt$OmegaTasteScreen$1$1$1(Context context, MutableState<Boolean> mutableState) {
        this.$ctx = context;
        this.$on$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context $ctx, MutableState $on$delegate, boolean it) {
        OmegaScreensKt.OmegaTasteScreen$lambda$73($on$delegate, it);
        OmegaControl.INSTANCE.setFlag($ctx, "taste_on", it);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C357@20180L54,357@20118L116:OmegaScreens.kt#ekthvz");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1083367506, $changed, -1, "com.omegabot.ui.OmegaTasteScreen.<anonymous>.<anonymous>.<anonymous> (OmegaScreens.kt:357)");
        }
        boolean zOmegaTasteScreen$lambda$72 = OmegaScreensKt.OmegaTasteScreen$lambda$72(this.$on$delegate);
        $composer.startReplaceGroup(1298729108);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$ctx);
        final Context context = this.$ctx;
        final MutableState<Boolean> mutableState = this.$on$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaScreensKt$OmegaTasteScreen$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaScreensKt$OmegaTasteScreen$1$1$1.invoke$lambda$1$lambda$0(context, mutableState, ((Boolean) obj).booleanValue());
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        OmegaScreensKt.ToggleRow("注入到对话 / 规划 / 主动引擎", "独立于 SOUL 存放，不占 1600 字上限", zOmegaTasteScreen$lambda$72, (Function1) it$iv, $composer, 54);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}

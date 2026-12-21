package com.omegabot.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.mibot.core.access.AppAccessState;
import com.mibot.settings.AppAccessStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$3 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ OmegaSkin $s;
    final /* synthetic */ State<AppAccessState> $state$delegate;
    final /* synthetic */ AppAccessStore $store;

    OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$3(OmegaSkin omegaSkin, AppAccessStore appAccessStore, State<AppAccessState> state) {
        this.$s = omegaSkin;
        this.$store = appAccessStore;
        this.$state$delegate = state;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C480@25141L70,479@24964L248:OmegaSetupScreens.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1540226073, $changed, -1, "com.omegabot.ui.OmegaAppAccessScreen.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:479)");
        }
        String str = "全部允许（" + OmegaSetupScreensKt.OmegaAppAccessScreen$lambda$69(this.$state$delegate).getBlocked().size() + " 个已关闭）";
        TextStyle row = OmegaType.INSTANCE.getRow();
        long jM382getAccent0d7_KjU = this.$s.m382getAccent0d7_KjU();
        Modifier modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(24), Dp.constructor-impl(8));
        $composer.startReplaceGroup(1328573202);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$store);
        final AppAccessStore appAccessStore = this.$store;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$3$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$3.invoke$lambda$1$lambda$0(appAccessStore);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        TextKt.Text--4IGK_g(str, OmegaMotionKt.pressable$default(modifier, false, false, (Function0) it$iv, 3, null), jM382getAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, row, $composer, 0, 0, 65528);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AppAccessStore $store) {
        $store.allowAll();
        OmegaToast.INSTANCE.show("已全部允许", OmegaToastData.Tone.OK);
        return Unit.INSTANCE;
    }
}

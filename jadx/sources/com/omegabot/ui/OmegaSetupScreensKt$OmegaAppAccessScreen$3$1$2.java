package com.omegabot.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mibot.settings.AppAccessStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$2 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ AppAccessStore $store;

    OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$2(AppAccessStore appAccessStore) {
        this.$store = appAccessStore;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AppAccessStore $store) {
        $store.reset();
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C473@24815L17,473@24746L87:OmegaSetupScreens.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1364057794, $changed, -1, "com.omegabot.ui.OmegaAppAccessScreen.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:473)");
        }
        $composer.startReplaceGroup(1328562717);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$store);
        final AppAccessStore appAccessStore = this.$store;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$2.invoke$lambda$1$lambda$0(appAccessStore);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        OmegaNavKt.OmegaEmptyState("权限记录损坏", "应用权限文件读不出来。重置后全部恢复为允许。", "重置", null, null, null, (Function0) it$iv, $composer, 438, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}

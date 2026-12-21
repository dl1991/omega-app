package com.omegabot.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaDrawerKt$OmegaDrawer$9$4$1$2$10$1$14 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ Function0<Unit> $onNewChat;

    OmegaDrawerKt$OmegaDrawer$9$4$1$2$10$1$14(Function0<Unit> function0, Function0<Unit> function1) {
        this.$onNewChat = function0;
        this.$onClose = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 $onNewChat, Function0 $onClose) {
        $onNewChat.invoke();
        $onClose.invoke();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C505@30925L26,505@30839L141:OmegaDrawer.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1813403574, $changed, -1, "com.omegabot.ui.OmegaDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaDrawer.kt:505)");
        }
        $composer.startReplaceGroup(-7943962);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaDrawer.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$onNewChat) | $composer.changed(this.$onClose);
        final Function0<Unit> function0 = this.$onNewChat;
        final Function0<Unit> function1 = this.$onClose;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaDrawerKt$OmegaDrawer$9$4$1$2$10$1$14$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaDrawerKt$OmegaDrawer$9$4$1$2$10$1$14.invoke$lambda$1$lambda$0(function0, function1);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        OmegaInteractionsKt.m9211OmegaIllustratedEmptyueL0Wzs("还没有对话", "说第一句话，会话会出现在这里。", "新对话", (Function0) it$iv, OmegaIcons.INSTANCE.getNewChat(), null, 0L, null, null, null, $composer, 25014, 992);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}

package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ ChatViewModel.CompactProgress $progress;
    final /* synthetic */ ChatViewModel $viewModel;

    ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$1$1(ChatViewModel.CompactProgress compactProgress, ChatViewModel chatViewModel) {
        this.$progress = compactProgress;
        this.$viewModel = chatViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C4788@293365L29,4786@293243L182:ChatScreen.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(49535130, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:4786)");
            }
            ChatViewModel.CompactProgress compactProgress = this.$progress;
            $composer.startReplaceGroup(794466663);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$viewModel);
            final ChatViewModel chatViewModel = this.$viewModel;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$1$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$1$1.invoke$lambda$1$lambda$0(chatViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ChatIndicatorsKt.CompactProgressIndicator(compactProgress, (Function0) it$iv, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel) {
        $viewModel.cancelCompact();
        return Unit.INSTANCE;
    }
}

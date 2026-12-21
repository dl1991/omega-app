package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$2 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$2(ChatViewModel chatViewModel, CoroutineScope coroutineScope, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Boolean> mutableState) {
        this.$viewModel = chatViewModel;
        this.$coroutineScope = coroutineScope;
        this.$tracedScrollToItem = function4;
        this.$userScrolledAway$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C4794@293711L922,4794@293687L947:ChatScreen.kt#6dln9g");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-294338294, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:4794)");
        }
        $composer.startReplaceGroup(279506597);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changedInstance(this.$coroutineScope) | $composer.changedInstance(this.$tracedScrollToItem);
        final ChatViewModel chatViewModel = this.$viewModel;
        final CoroutineScope coroutineScope = this.$coroutineScope;
        final MutableState<Boolean> mutableState = this.$userScrolledAway$delegate;
        final Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$2$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$2.invoke$lambda$1$lambda$0(chatViewModel, coroutineScope, mutableState, function4);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        ChatMiscViewsKt.ResumeBanner((Function0) it$iv, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel, CoroutineScope $coroutineScope, MutableState $userScrolledAway$delegate, Function4 $tracedScrollToItem) {
        $viewModel.resume();
        ChatScreenKt.ChatScreen$lambda$203($userScrolledAway$delegate, false);
        BuildersKt.launch$default($coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$2$1$1$1($tracedScrollToItem, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}

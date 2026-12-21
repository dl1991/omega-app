package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$5$1", f = "ChatScreen.kt", i = {}, l = {4412}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<FlatChatItem>> $flatItems$delegate;
    final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
    final /* synthetic */ MutableState<String> $lastTrailingPinKey$delegate;
    final /* synthetic */ MutableState<Long> $lastUserAppendMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$5$1(LazyListState lazyListState, ChatViewModel chatViewModel, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<List<FlatChatItem>> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Long> mutableState4, MutableState<Long> mutableState5, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$5$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$viewModel = chatViewModel;
        this.$tracedScrollToItem = function4;
        this.$flatItems$delegate = mutableState;
        this.$lastTrailingPinKey$delegate = mutableState2;
        this.$userScrolledAway$delegate = mutableState3;
        this.$lastInterruptMs$delegate = mutableState4;
        this.$lastUserAppendMs$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$2$5$1(this.$listState, this.$viewModel, this.$tracedScrollToItem, this.$flatItems$delegate, this.$lastTrailingPinKey$delegate, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate, this.$lastUserAppendMs$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                FlatChatItem newest = (FlatChatItem) CollectionsKt.lastOrNull(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(this.$flatItems$delegate));
                if (newest == null) {
                    return Unit.INSTANCE;
                }
                boolean isQueuedBubble = (newest instanceof FlatChatItem.UserBubble) && ((FlatChatItem.UserBubble) newest).getMessage().isQueued();
                if ((newest instanceof FlatChatItem.AssistantToolUse) || (newest instanceof FlatChatItem.AssistantTyping) || isQueuedBubble) {
                    if (!Intrinsics.areEqual(newest.getKey(), ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$38(this.$lastTrailingPinKey$delegate)) && !ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate) && !this.$listState.isScrollInProgress()) {
                        long sinceInterrupt = System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$226(this.$lastInterruptMs$delegate);
                        if (sinceInterrupt < 1000) {
                            return Unit.INSTANCE;
                        }
                        long sinceInterrupt2 = System.currentTimeMillis();
                        long sinceSendForPin = sinceInterrupt2 - ChatScreenKt.ChatScreen$lambda$79(this.$lastUserAppendMs$delegate);
                        boolean sendGrace = ChatScreenKt.ChatScreen$lambda$79(this.$lastUserAppendMs$delegate) > 0 && sinceSendForPin <= 2000;
                        boolean streamingActive = ((Boolean) this.$viewModel.isStreaming().getValue()).booleanValue() && !ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate);
                        if (!sendGrace && !streamingActive) {
                            return Unit.INSTANCE;
                        }
                        this.$lastTrailingPinKey$delegate.setValue(newest.getKey());
                        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                        String str = "trailing-row/" + newest.getContentType();
                        Integer numBoxInt = Boxing.boxInt(0);
                        Integer numBoxInt2 = Boxing.boxInt(0);
                        this.label = 1;
                        if (function4.invoke(str, numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}

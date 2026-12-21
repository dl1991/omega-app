package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$32$1", f = "ChatScreen.kt", i = {}, l = {2143}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$32$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Long> $lastUserAppendMs$delegate;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$32$1(Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, State<? extends List<ChatMessage>> state, MutableState<Long> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$32$1> continuation) {
        super(2, continuation);
        this.$tracedScrollToItem = function4;
        this.$messages$delegate = state;
        this.$lastUserAppendMs$delegate = mutableState;
        this.$userScrolledAway$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$32$1(this.$tracedScrollToItem, this.$messages$delegate, this.$lastUserAppendMs$delegate, this.$userScrolledAway$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ChatMessage lastMsg = (ChatMessage) CollectionsKt.lastOrNull(ChatScreenKt.ChatScreen$lambda$28(this.$messages$delegate));
                if (lastMsg != null && ChatFlatItemsKt.rendersAsUserBubble(lastMsg)) {
                    ChatScreenKt.ChatScreen$lambda$80(this.$lastUserAppendMs$delegate, System.currentTimeMillis());
                    ChatScreenKt.ChatScreen$lambda$203(this.$userScrolledAway$delegate, false);
                    Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                    Integer numBoxInt = Boxing.boxInt(0);
                    Integer numBoxInt2 = Boxing.boxInt(0);
                    this.label = 1;
                    if (function4.invoke("LE(messages.size)USER-SEND-SNAP", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

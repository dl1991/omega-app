package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$2$1", f = "ChatScreen.kt", i = {}, l = {4021}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isNearBottom;
    final /* synthetic */ MutableState<Long> $lastUserAppendMs$delegate;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$2$1(State<Boolean> state, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Long> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$2$1> continuation) {
        super(2, continuation);
        this.$isNearBottom = state;
        this.$tracedScrollToItem = function4;
        this.$lastUserAppendMs$delegate = mutableState;
        this.$userScrolledAway$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$2$2$1(this.$isNearBottom, this.$tracedScrollToItem, this.$lastUserAppendMs$delegate, this.$userScrolledAway$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    public final Object invokeSuspend(Object $result) {
        boolean sendGrace;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long sinceSendMs = System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$79(this.$lastUserAppendMs$delegate);
                if (ChatScreenKt.ChatScreen$lambda$79(this.$lastUserAppendMs$delegate) <= 0) {
                    sendGrace = false;
                } else {
                    if (0 <= sinceSendMs && sinceSendMs < 2001) {
                        sendGrace = true;
                    } else {
                        sendGrace = false;
                    }
                }
                if (!ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate) && (((Boolean) this.$isNearBottom.getValue()).booleanValue() || sendGrace)) {
                    String reason = !((Boolean) this.$isNearBottom.getValue()).booleanValue() ? "send-grace" : "near-bottom";
                    Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                    String str = "reserve-change/" + reason;
                    Integer numBoxInt = Boxing.boxInt(0);
                    Integer numBoxInt2 = Boxing.boxInt(0);
                    this.label = 1;
                    if (function4.invoke(str, numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}

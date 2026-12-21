package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$29$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$29$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isNearBottom;
    final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$29$1(State<Boolean> state, MutableState<Boolean> mutableState, MutableState<Long> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$29$1> continuation) {
        super(2, continuation);
        this.$isNearBottom = state;
        this.$userScrolledAway$delegate = mutableState;
        this.$lastInterruptMs$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$29$1(this.$isNearBottom, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (((Boolean) this.$isNearBottom.getValue()).booleanValue() && ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate)) {
                    long sinceDragMs = System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$226(this.$lastInterruptMs$delegate);
                    if (sinceDragMs > 1500) {
                        return Unit.INSTANCE;
                    }
                    ChatScreenKt.ChatScreen$lambda$203(this.$userScrolledAway$delegate, false);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$34$1", f = "ChatScreen.kt", i = {}, l = {2378, 2386, 2387, 2388, 2392}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$34$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
    final /* synthetic */ MutableState<Long> $lastStreamEndMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ boolean $streamingNowFlag;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$34$1(boolean z, LazyListState lazyListState, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Long> mutableState, MutableState<Boolean> mutableState2, MutableState<Long> mutableState3, Continuation<? super ChatScreenKt$ChatScreen$34$1> continuation) {
        super(2, continuation);
        this.$streamingNowFlag = z;
        this.$listState = lazyListState;
        this.$tracedScrollToItem = function4;
        this.$lastStreamEndMs$delegate = mutableState;
        this.$userScrolledAway$delegate = mutableState2;
        this.$lastInterruptMs$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$34$1(this.$streamingNowFlag, this.$listState, this.$tracedScrollToItem, this.$lastStreamEndMs$delegate, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$streamingNowFlag) {
                    return Unit.INSTANCE;
                }
                ChatScreenKt.ChatScreen$lambda$83(this.$lastStreamEndMs$delegate, System.currentTimeMillis());
                this.label = 1;
                if (DelayKt.delay(220L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate) || this.$listState.isScrollInProgress()) {
                    return Unit.INSTANCE;
                }
                long sinceInterrupt = System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$226(this.$lastInterruptMs$delegate);
                if (sinceInterrupt < 1000) {
                    return Unit.INSTANCE;
                }
                Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                Integer numBoxInt = Boxing.boxInt(0);
                Integer numBoxInt2 = Boxing.boxInt(0);
                this.label = 2;
                if (function4.invoke("stream-end/AT-BOTTOM-RE-PIN", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$34$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ChatScreenKt$ChatScreen$34$1.invokeSuspend$lambda$0(((Long) obj).longValue());
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 4;
                if (DelayKt.delay(900L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate) || this.$listState.isScrollInProgress()) {
                    return Unit.INSTANCE;
                }
                if (this.$listState.getFirstVisibleItemIndex() != 0) {
                    long sinceDrag = System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$226(this.$lastInterruptMs$delegate);
                    if (sinceDrag > 1500) {
                        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function5 = this.$tracedScrollToItem;
                        Integer numBoxInt3 = Boxing.boxInt(0);
                        Integer numBoxInt4 = Boxing.boxInt(0);
                        this.label = 5;
                        if (function5.invoke("stream-end/LATE-REPIN", numBoxInt3, numBoxInt4, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                if (ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate)) {
                    break;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.label = 3;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$34$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ChatScreenKt$ChatScreen$34$1.invokeSuspend$lambda$0(((Long) obj).longValue());
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 4;
                if (DelayKt.delay(900L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate)) {
                    break;
                }
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                this.label = 4;
                if (DelayKt.delay(900L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate)) {
                    break;
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                if (ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate)) {
                    break;
                }
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long it) {
        return Unit.INSTANCE;
    }
}

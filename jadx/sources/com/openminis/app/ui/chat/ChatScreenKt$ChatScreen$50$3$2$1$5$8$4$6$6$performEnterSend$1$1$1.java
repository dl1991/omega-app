package com.openminis.app.ui.chat;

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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$6$performEnterSend$1$1$1", f = "ChatScreen.kt", i = {}, l = {7016, 7017, 7018}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$6$performEnterSend$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$6$performEnterSend$1$1$1(Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$6$performEnterSend$1$1$1> continuation) {
        super(2, continuation);
        this.$tracedScrollToItem = function4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$6$performEnterSend$1$1$1(this.$tracedScrollToItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$6$performEnterSend$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4;
        Integer numBoxInt;
        Integer numBoxInt2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function5 = this.$tracedScrollToItem;
                Integer numBoxInt3 = Boxing.boxInt(0);
                Integer numBoxInt4 = Boxing.boxInt(0);
                this.label = 1;
                if (function5.invoke("SEND-PATH(keyboard-imeAction)/initial", numBoxInt3, numBoxInt4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function4 = this.$tracedScrollToItem;
                numBoxInt = Boxing.boxInt(0);
                numBoxInt2 = Boxing.boxInt(0);
                this.label = 3;
                if (function4.invoke("SEND-PATH(keyboard-imeAction)/settle", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.label = 2;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function4 = this.$tracedScrollToItem;
                numBoxInt = Boxing.boxInt(0);
                numBoxInt2 = Boxing.boxInt(0);
                this.label = 3;
                if (function4.invoke("SEND-PATH(keyboard-imeAction)/settle", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                function4 = this.$tracedScrollToItem;
                numBoxInt = Boxing.boxInt(0);
                numBoxInt2 = Boxing.boxInt(0);
                this.label = 3;
                if (function4.invoke("SEND-PATH(keyboard-imeAction)/settle", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

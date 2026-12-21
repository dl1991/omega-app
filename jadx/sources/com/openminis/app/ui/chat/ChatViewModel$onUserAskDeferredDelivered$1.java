package com.openminis.app.ui.chat;

import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$onUserAskDeferredDelivered$1", f = "ChatViewModel.kt", i = {0}, l = {1010}, m = "invokeSuspend", n = {"deadline"}, s = {"J$0"})
final class ChatViewModel$onUserAskDeferredDelivered$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $message;
    long J$0;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$onUserAskDeferredDelivered$1(ChatViewModel chatViewModel, String str, Continuation<? super ChatViewModel$onUserAskDeferredDelivered$1> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
        this.$message = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$onUserAskDeferredDelivered$1(this.this$0, this.$message, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        long deadline;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                deadline = System.currentTimeMillis() + 300000;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                deadline = this.J$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (((Boolean) this.this$0._isCompacting.getValue()).booleanValue() && System.currentTimeMillis() < deadline) {
            this.J$0 = deadline;
            this.label = 1;
            if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ChatViewModel.SubmitOutcome outcome = this.this$0.submitUserAskAnswer$app_githubDebug(this.$message);
        if (outcome instanceof ChatViewModel.SubmitOutcome.Rejected) {
            AppLogger.INSTANCE.error(ChatViewModel.TAG, "[UserAsk] DEFERRED answer NOT sent: " + ((ChatViewModel.SubmitOutcome.Rejected) outcome).getReason() + " - the stored tool result carries it");
        } else {
            AppLogger.INSTANCE.info(ChatViewModel.TAG, "[UserAsk] DEFERRED answered - sent as the next message: " + outcome.getClass().getSimpleName());
        }
        return Unit.INSTANCE;
    }
}

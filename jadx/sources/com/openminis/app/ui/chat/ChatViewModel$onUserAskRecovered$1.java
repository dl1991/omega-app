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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$onUserAskRecovered$1", f = "ChatViewModel.kt", i = {}, l = {954}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$onUserAskRecovered$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Job $job;
    final /* synthetic */ boolean $resume;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$onUserAskRecovered$1(Job job, boolean z, ChatViewModel chatViewModel, Continuation<? super ChatViewModel$onUserAskRecovered$1> continuation) {
        super(2, continuation);
        this.$job = job;
        this.$resume = z;
        this.this$0 = chatViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$onUserAskRecovered$1(this.$job, this.$resume, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Job job = this.$job;
                if (job != null) {
                    this.label = 1;
                    if (job.join((Continuation) this) == coroutine_suspended) {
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
        if (this.$resume && !((Boolean) this.this$0._isStreaming.getValue()).booleanValue() && ((Boolean) this.this$0._canResume.getValue()).booleanValue()) {
            AppLogger.INSTANCE.info(ChatViewModel.TAG, "[UserAsk] RECOVER resuming run sid=" + StringsKt.take(this.this$0.getActiveSessionId$app_githubDebug(), 8));
            this.this$0.resume();
        }
        return Unit.INSTANCE;
    }
}

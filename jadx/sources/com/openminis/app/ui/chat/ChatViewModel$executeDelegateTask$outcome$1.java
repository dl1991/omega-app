package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.DelegateTaskArgs;
import com.openminis.app.agent.jobs.HelperRunner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ChatViewModel$SubmitOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$executeDelegateTask$outcome$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$executeDelegateTask$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatViewModel.SubmitOutcome>, Object> {
    final /* synthetic */ DelegateTaskArgs $args;
    final /* synthetic */ ChatViewModel $childVm;
    final /* synthetic */ HelperRunner $hr;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$executeDelegateTask$outcome$1(ChatViewModel chatViewModel, HelperRunner helperRunner, DelegateTaskArgs delegateTaskArgs, Continuation<? super ChatViewModel$executeDelegateTask$outcome$1> continuation) {
        super(2, continuation);
        this.$childVm = chatViewModel;
        this.$hr = helperRunner;
        this.$args = delegateTaskArgs;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$executeDelegateTask$outcome$1(this.$childVm, this.$hr, this.$args, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatViewModel.SubmitOutcome> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return ChatViewModel.submitPrompt$app_githubDebug$default(this.$childVm, this.$hr.childPrompt(this.$args), null, null, 6, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

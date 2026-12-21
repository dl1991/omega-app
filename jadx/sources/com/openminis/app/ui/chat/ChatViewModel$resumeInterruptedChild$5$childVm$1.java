package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.data.model.SubAgentDefinition;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ChatViewModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$resumeInterruptedChild$5$childVm$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$resumeInterruptedChild$5$childVm$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatViewModel>, Object> {
    final /* synthetic */ String $childId;
    final /* synthetic */ AgentJob $job;
    final /* synthetic */ String $parentSid;
    final /* synthetic */ SubAgentDefinition $subAgent;
    final /* synthetic */ Ref.ObjectRef<String> $title;
    final /* synthetic */ Ref.ObjectRef<String> $toolId;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$resumeInterruptedChild$5$childVm$1(ChatViewModel chatViewModel, String str, String str2, Ref.ObjectRef<String> objectRef, AgentJob agentJob, SubAgentDefinition subAgentDefinition, Ref.ObjectRef<String> objectRef2, Continuation<? super ChatViewModel$resumeInterruptedChild$5$childVm$1> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
        this.$childId = str;
        this.$parentSid = str2;
        this.$toolId = objectRef;
        this.$job = agentJob;
        this.$subAgent = subAgentDefinition;
        this.$title = objectRef2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$resumeInterruptedChild$5$childVm$1(this.this$0, this.$childId, this.$parentSid, this.$toolId, this.$job, this.$subAgent, this.$title, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatViewModel> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return this.this$0.createChildViewModel(this.$childId, this.$parentSid, (String) this.$toolId.element, this.$job.getId(), this.$subAgent, 500, (String) this.$title.element);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.HelperConfig;
import com.openminis.app.agent.jobs.HelperModelResolution;
import com.openminis.app.agent.jobs.HelperModelTier;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.debug.HeadlessChatRunner;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ChatViewModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$executeDelegateTask$childVm$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$executeDelegateTask$childVm$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatViewModel>, Object> {
    final /* synthetic */ ChatSessionEntity $child;
    final /* synthetic */ AgentJob $job;
    final /* synthetic */ String $parentSid;
    final /* synthetic */ HelperModelResolution $resolution;
    final /* synthetic */ SubAgentDefinition $subAgent;
    final /* synthetic */ String $title;
    final /* synthetic */ String $toolId;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$executeDelegateTask$childVm$1(ChatViewModel chatViewModel, ChatSessionEntity chatSessionEntity, String str, String str2, AgentJob agentJob, String str3, HelperModelResolution helperModelResolution, SubAgentDefinition subAgentDefinition, Continuation<? super ChatViewModel$executeDelegateTask$childVm$1> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
        this.$child = chatSessionEntity;
        this.$parentSid = str;
        this.$toolId = str2;
        this.$job = agentJob;
        this.$title = str3;
        this.$resolution = helperModelResolution;
        this.$subAgent = subAgentDefinition;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$executeDelegateTask$childVm$1(this.this$0, this.$child, this.$parentSid, this.$toolId, this.$job, this.$title, this.$resolution, this.$subAgent, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatViewModel> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ChatViewModel it = HeadlessChatRunner.INSTANCE.viewModelFor(this.this$0.getContext(), this.$child.getId(), ChatViewModelStore.PoolKind.CHILD);
                String str = this.$parentSid;
                String str2 = this.$toolId;
                AgentJob agentJob = this.$job;
                String str3 = this.$title;
                HelperModelResolution helperModelResolution = this.$resolution;
                SubAgentDefinition subAgentDefinition = this.$subAgent;
                ChatViewModel chatViewModel = this.this$0;
                String id = agentJob.getId();
                HelperModelTier tierUsed = helperModelResolution.getTierUsed();
                String name = subAgentDefinition.getName();
                if (subAgentDefinition.isBuiltIn()) {
                    name = null;
                }
                it.setHelperConfig$app_githubDebug(new HelperConfig(str, str2, id, 500, str3, tierUsed, name, subAgentDefinition.getInstructions()));
                it.adoptBrowserTabPool$app_githubDebug(chatViewModel.getBrowserTabPool());
                return it;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.openminis.app.ui.chat;

import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.provider.LLMProvider;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "Lcom/openminis/app/provider/LLMProvider;", "", "Lcom/openminis/app/ui/chat/ChatViewModel$FallbackCandidate;", "Lcom/openminis/app/data/model/FallbackStrategy;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$switched$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$runAgentLoopBody$switched$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends LLMProvider, ? extends List<? extends ChatViewModel.FallbackCandidate>, ? extends FallbackStrategy>>, Object> {
    final /* synthetic */ Ref.ObjectRef<LLMProvider> $currentProvider;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$runAgentLoopBody$switched$1(ChatViewModel chatViewModel, Ref.ObjectRef<LLMProvider> objectRef, Continuation<? super ChatViewModel$runAgentLoopBody$switched$1> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
        this.$currentProvider = objectRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$runAgentLoopBody$switched$1(this.this$0, this.$currentProvider, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends LLMProvider, ? extends List<ChatViewModel.FallbackCandidate>, ? extends FallbackStrategy>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    public final Object invokeSuspend(Object obj) {
        FallbackStrategy strategy;
        Object next;
        ModelGroup it;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                LLMProvider c = this.this$0.currentProvider;
                if (c == null || !ChatViewModel.INSTANCE.modelSwitchToApply$app_githubDebug(this.this$0.pendingModelSwitch, c, this.$currentProvider.element)) {
                    return null;
                }
                this.this$0.pendingModelSwitch = false;
                String gid = (String) this.this$0._selectedGroupId.getValue();
                if (gid != null) {
                    Iterator it2 = ((ProviderConfig) this.this$0.providerRepository.getConfig().getValue()).getModelGroups().iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                            it = (ModelGroup) next;
                        } else {
                            next = null;
                        }
                        ModelGroup modelGroup = (ModelGroup) next;
                        strategy = modelGroup != null ? modelGroup.getFallbackStrategy() : null;
                        if (strategy == null) {
                            strategy = FallbackStrategy.default;
                        }
                    } while (!Intrinsics.areEqual(it.getId(), gid));
                    ModelGroup modelGroup2 = (ModelGroup) next;
                    if (modelGroup2 != null) {
                    }
                    if (strategy == null) {
                        strategy = FallbackStrategy.default;
                    }
                } else {
                    strategy = FallbackStrategy.default;
                }
                return new Triple(c, this.this$0.buildFallbackProviders(c), strategy);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.mibot.core.agent;

import com.mibot.core.model.ChatModel;
import com.mibot.core.model.ModelReply;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/mibot/core/model/ModelReply;", "Lcom/mibot/core/model/ChatModel;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.AgentLoop$routedOrRedirect$2$1$1", f = "AgentLoop.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AgentLoop$routedOrRedirect$2$1$1 extends SuspendLambda implements Function2<Pair<? extends ModelReply, ? extends ChatModel>, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>>, Object> {
    /* synthetic */ Object L$0;
    int label;

    AgentLoop$routedOrRedirect$2$1$1(Continuation<? super AgentLoop$routedOrRedirect$2$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AgentLoop$routedOrRedirect$2$1$1 agentLoop$routedOrRedirect$2$1$1 = new AgentLoop$routedOrRedirect$2$1$1(continuation);
        agentLoop$routedOrRedirect$2$1$1.L$0 = obj;
        return agentLoop$routedOrRedirect$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends ModelReply, ? extends ChatModel> pair, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>> continuation) {
        return invoke2((Pair<ModelReply, ? extends ChatModel>) pair, (Continuation<? super Pair<ModelReply, ? extends ChatModel>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<ModelReply, ? extends ChatModel> pair, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        return ((AgentLoop$routedOrRedirect$2$1$1) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Pair it = (Pair) this.L$0;
                return it;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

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
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/mibot/core/model/ModelReply;", "Lcom/mibot/core/model/ChatModel;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.AgentLoop$routedOrRedirect$2$1$2", f = "AgentLoop.kt", i = {}, l = {851}, m = "invokeSuspend", n = {}, s = {})
final class AgentLoop$routedOrRedirect$2$1$2 extends SuspendLambda implements Function2<Unit, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>>, Object> {
    final /* synthetic */ Deferred<Pair<ModelReply, ChatModel>> $pending;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AgentLoop$routedOrRedirect$2$1$2(Deferred<? extends Pair<ModelReply, ? extends ChatModel>> deferred, Continuation<? super AgentLoop$routedOrRedirect$2$1$2> continuation) {
        super(2, continuation);
        this.$pending = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AgentLoop$routedOrRedirect$2$1$2(this.$pending, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Unit unit, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>> continuation) {
        return invoke2(unit, (Continuation<? super Pair<ModelReply, ? extends ChatModel>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Unit unit, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        return ((AgentLoop$routedOrRedirect$2$1$2) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (JobKt.cancelAndJoin(this.$pending, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            case 1:
                ResultKt.throwOnFailure($result);
                return null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

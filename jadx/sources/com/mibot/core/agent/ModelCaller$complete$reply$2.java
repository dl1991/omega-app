package com.mibot.core.agent;

import com.mibot.core.model.ChatModel;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.ToolSpec;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/model/ModelReply;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.ModelCaller$complete$reply$2", f = "ModelCaller.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
final class ModelCaller$complete$reply$2 extends SuspendLambda implements Function1<Continuation<? super ModelReply>, Object> {
    final /* synthetic */ Function1<String, Unit> $onText;
    final /* synthetic */ Compressed $sent;
    final /* synthetic */ List<ToolSpec> $specs;
    final /* synthetic */ ChatModel $using;
    int label;
    final /* synthetic */ ModelCaller this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ModelCaller$complete$reply$2(Function1<? super String, Unit> function1, ChatModel chatModel, ModelCaller modelCaller, Compressed compressed, List<ToolSpec> list, Continuation<? super ModelCaller$complete$reply$2> continuation) {
        super(1, continuation);
        this.$onText = function1;
        this.$using = chatModel;
        this.this$0 = modelCaller;
        this.$sent = compressed;
        this.$specs = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ModelCaller$complete$reply$2(this.$onText, this.$using, this.this$0, this.$sent, this.$specs, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ModelReply> continuation) {
        return ((ModelCaller$complete$reply$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objComplete$send = ModelCaller.complete$send(this.$onText, this.$using, this.this$0, this.$sent, this.$specs, this);
                return objComplete$send == coroutine_suspended ? coroutine_suspended : objComplete$send;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

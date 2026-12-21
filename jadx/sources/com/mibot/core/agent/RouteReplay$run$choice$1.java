package com.mibot.core.agent;

import com.mibot.core.replay.RouteChoice;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RouteReplay.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/replay/RouteChoice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.RouteReplay$run$choice$1", f = "RouteReplay.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
final class RouteReplay$run$choice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RouteChoice>, Object> {
    final /* synthetic */ String $task;
    int label;
    final /* synthetic */ RouteReplay this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouteReplay$run$choice$1(RouteReplay routeReplay, String str, Continuation<? super RouteReplay$run$choice$1> continuation) {
        super(2, continuation);
        this.this$0 = routeReplay;
        this.$task = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RouteReplay$run$choice$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RouteChoice> continuation) {
        return ((RouteReplay$run$choice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objChoose = this.this$0.routes.choose(this.$task, this);
                return objChoose == coroutine_suspended ? coroutine_suspended : objChoose;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

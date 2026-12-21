package com.mibot.core.agent;

import com.mibot.core.action.ConfirmChoice;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserExchange.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/action/ConfirmChoice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.UserExchange$confirm$answer$1", f = "UserExchange.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
final class UserExchange$confirm$answer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ConfirmChoice>, Object> {
    final /* synthetic */ CompletableDeferred<ConfirmChoice> $pending;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserExchange$confirm$answer$1(CompletableDeferred<ConfirmChoice> completableDeferred, Continuation<? super UserExchange$confirm$answer$1> continuation) {
        super(2, continuation);
        this.$pending = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserExchange$confirm$answer$1(this.$pending, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ConfirmChoice> continuation) {
        return ((UserExchange$confirm$answer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objAwait = this.$pending.await(this);
                return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

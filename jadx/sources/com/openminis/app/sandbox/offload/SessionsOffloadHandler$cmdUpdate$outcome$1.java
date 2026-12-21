package com.openminis.app.sandbox.offload;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdUpdate$outcome$1", f = "SessionsOffloadHandler.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, s = {})
final class SessionsOffloadHandler$cmdUpdate$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SessionsUpdateRules.Outcome>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ SessionsUpdateRules.Request $req;
    int label;
    final /* synthetic */ SessionsOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionsOffloadHandler$cmdUpdate$outcome$1(SessionsOffloadHandler sessionsOffloadHandler, String str, SessionsUpdateRules.Request request, Continuation<? super SessionsOffloadHandler$cmdUpdate$outcome$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionsOffloadHandler;
        this.$id = str;
        this.$req = request;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionsOffloadHandler$cmdUpdate$outcome$1(this.this$0, this.$id, this.$req, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SessionsUpdateRules.Outcome> continuation) {
        return ((SessionsOffloadHandler$cmdUpdate$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objPerformUpdate = this.this$0.performUpdate(this.$id, this.$req, this);
                return objPerformUpdate == coroutine_suspended ? coroutine_suspended : objPerformUpdate;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

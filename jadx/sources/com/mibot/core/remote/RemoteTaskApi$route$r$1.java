package com.mibot.core.remote;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RemoteTaskApi.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/remote/RemoteWait;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.remote.RemoteTaskApi$route$r$1", f = "RemoteTaskApi.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
final class RemoteTaskApi$route$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RemoteWait>, Object> {
    final /* synthetic */ JsonObject $b;
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ RemoteTaskApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteTaskApi$route$r$1(RemoteTaskApi remoteTaskApi, String str, JsonObject jsonObject, Continuation<? super RemoteTaskApi$route$r$1> continuation) {
        super(2, continuation);
        this.this$0 = remoteTaskApi;
        this.$id = str;
        this.$b = jsonObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteTaskApi$route$r$1(this.this$0, this.$id, this.$b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RemoteWait> continuation) {
        return ((RemoteTaskApi$route$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws RemoteTaskError.General, RemoteTaskError.NoSuchTask, RemoteTaskApi.ApiError {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                RemoteTaskService remoteTaskService = this.this$0.service;
                String str = this.$id;
                Integer numInteger = this.this$0.integer(this.$b, "timeout_s");
                int iIntValue = numInteger != null ? numInteger.intValue() : 30;
                this.label = 1;
                Object objWait = remoteTaskService.wait(str, iIntValue, this);
                return objWait == coroutine_suspended ? coroutine_suspended : objWait;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

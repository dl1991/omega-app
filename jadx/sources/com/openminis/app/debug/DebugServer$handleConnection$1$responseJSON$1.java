package com.openminis.app.debug;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DebugServer.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.debug.DebugServer$handleConnection$1$responseJSON$1", f = "DebugServer.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
final class DebugServer$handleConnection$1$responseJSON$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $jsonBody;
    int label;
    final /* synthetic */ DebugServer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DebugServer$handleConnection$1$responseJSON$1(DebugServer debugServer, String str, Continuation<? super DebugServer$handleConnection$1$responseJSON$1> continuation) {
        super(2, continuation);
        this.this$0 = debugServer;
        this.$jsonBody = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DebugServer$handleConnection$1$responseJSON$1(this.this$0, this.$jsonBody, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((DebugServer$handleConnection$1$responseJSON$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objHandle = this.this$0.rpcHandler.handle(this.$jsonBody, this);
                if (objHandle == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objHandle;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

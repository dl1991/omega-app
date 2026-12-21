package com.openminis.app.sandbox.offload;

import com.openminis.app.data.model.ProviderInstance;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.ModelUseOffloadHandler$cmdRun$apiKey$1", f = "ModelUseOffloadHandler.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
final class ModelUseOffloadHandler$cmdRun$apiKey$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ ProviderInstance $instance;
    int label;
    final /* synthetic */ ModelUseOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelUseOffloadHandler$cmdRun$apiKey$1(ModelUseOffloadHandler modelUseOffloadHandler, ProviderInstance providerInstance, Continuation<? super ModelUseOffloadHandler$cmdRun$apiKey$1> continuation) {
        super(2, continuation);
        this.this$0 = modelUseOffloadHandler;
        this.$instance = providerInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelUseOffloadHandler$cmdRun$apiKey$1(this.this$0, this.$instance, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((ModelUseOffloadHandler$cmdRun$apiKey$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRequestCredential = this.this$0.providerRepository.requestCredential(this.$instance, this);
                return objRequestCredential == coroutine_suspended ? coroutine_suspended : objRequestCredential;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

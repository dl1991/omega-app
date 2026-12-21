package com.openminis.app.data.repository;

import com.openminis.app.data.model.ProviderInstance;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ProviderRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "force", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$modelReconciler$2", f = "ProviderRepository.kt", i = {}, l = {2544}, m = "invokeSuspend", n = {}, s = {})
final class ProviderRepository$modelReconciler$2 extends SuspendLambda implements Function3<ProviderInstance, Boolean, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ProviderRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderRepository$modelReconciler$2(ProviderRepository providerRepository, Continuation<? super ProviderRepository$modelReconciler$2> continuation) {
        super(3, continuation);
        this.this$0 = providerRepository;
    }

    public final Object invoke(ProviderInstance providerInstance, boolean z, Continuation<? super Unit> continuation) {
        ProviderRepository$modelReconciler$2 providerRepository$modelReconciler$2 = new ProviderRepository$modelReconciler$2(this.this$0, continuation);
        providerRepository$modelReconciler$2.L$0 = providerInstance;
        providerRepository$modelReconciler$2.Z$0 = z;
        return providerRepository$modelReconciler$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(ProviderInstance providerInstance, Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(providerInstance, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ProviderInstance providerInstance = (ProviderInstance) this.L$0;
                boolean force = this.Z$0;
                ProviderRepository providerRepository = this.this$0;
                boolean force2 = force;
                this.label = 1;
                if (ProviderRepository.refreshModels$default(providerRepository, providerInstance, force2, null, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}

package com.openminis.app.data.repository;

import com.openminis.app.data.model.ProviderConfig;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProviderRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/ProviderConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.repository.ProviderRepository$saveConfig$1$canonical$1", f = "ProviderRepository.kt", i = {}, l = {653}, m = "invokeSuspend", n = {}, s = {})
final class ProviderRepository$saveConfig$1$canonical$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProviderConfig>, Object> {
    final /* synthetic */ ProviderConfig $config;
    int label;
    final /* synthetic */ ProviderRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderRepository$saveConfig$1$canonical$1(ProviderRepository providerRepository, ProviderConfig providerConfig, Continuation<? super ProviderRepository$saveConfig$1$canonical$1> continuation) {
        super(2, continuation);
        this.this$0 = providerRepository;
        this.$config = providerConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderRepository$saveConfig$1$canonical$1(this.this$0, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProviderConfig> continuation) {
        return ((ProviderRepository$saveConfig$1$canonical$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws NoSuchAlgorithmException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objPersistToDbAndMirror = this.this$0.persistToDbAndMirror(this.$config, this);
                return objPersistToDbAndMirror == coroutine_suspended ? coroutine_suspended : objPersistToDbAndMirror;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

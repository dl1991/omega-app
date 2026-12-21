package com.openminis.app.quota;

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

/* JADX INFO: compiled from: QuotaStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/quota/QuotaRefreshResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshDue$3$1$1", f = "QuotaStore.kt", i = {}, l = {799}, m = "invokeSuspend", n = {}, s = {})
final class QuotaStore$refreshDue$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QuotaRefreshResult>, Object> {
    final /* synthetic */ boolean $attended;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ String $reason;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuotaStore$refreshDue$3$1$1(ProviderInstance providerInstance, String str, boolean z, Continuation<? super QuotaStore$refreshDue$3$1$1> continuation) {
        super(2, continuation);
        this.$instance = providerInstance;
        this.$reason = str;
        this.$attended = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuotaStore$refreshDue$3$1$1(this.$instance, this.$reason, this.$attended, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QuotaRefreshResult> continuation) {
        return ((QuotaStore$refreshDue$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRefresh = QuotaStore.INSTANCE.refresh(this.$instance.getId(), false, this.$reason, this.$attended, this);
                return objRefresh == coroutine_suspended ? coroutine_suspended : objRefresh;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

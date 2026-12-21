package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/openminis/app/quota/QuotaHttpResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.quota.OpenRouterQuotaAdapter$fetch$2$c$1", f = "QuotaAdapters.kt", i = {}, l = {564}, m = "invokeSuspend", n = {}, s = {})
final class OpenRouterQuotaAdapter$fetch$2$c$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends QuotaHttpResponse>>, Object> {
    final /* synthetic */ QuotaFetchContext $ctx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenRouterQuotaAdapter$fetch$2$c$1(QuotaFetchContext quotaFetchContext, Continuation<? super OpenRouterQuotaAdapter$fetch$2$c$1> continuation) {
        super(2, continuation);
        this.$ctx = quotaFetchContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenRouterQuotaAdapter$fetch$2$c$1(this.$ctx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends QuotaHttpResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<QuotaHttpResponse>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<QuotaHttpResponse>> continuation) {
        return ((OpenRouterQuotaAdapter$fetch$2$c$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objM10141run0E7RQCE = OpenRouterQuotaAdapter.INSTANCE.m10141run0E7RQCE(this.$ctx, OpenRouterQuotaAdapter.CREDITS_ENDPOINT, this);
                if (objM10141run0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                value = objM10141run0E7RQCE;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                value = ((Result) $result).getValue();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Result.m13174boximpl(value);
    }
}

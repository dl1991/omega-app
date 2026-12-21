package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.quota.OpenRouterQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0}, l = {569}, m = "run-0E7RQCE", n = {"ctx", "endpoint"}, s = {"L$0", "L$1"})
final class OpenRouterQuotaAdapter$run$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OpenRouterQuotaAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenRouterQuotaAdapter$run$1(OpenRouterQuotaAdapter openRouterQuotaAdapter, Continuation<? super OpenRouterQuotaAdapter$run$1> continuation) {
        super(continuation);
        this.this$0 = openRouterQuotaAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM10141run0E7RQCE = this.this$0.m10141run0E7RQCE(null, null, this);
        return objM10141run0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM10141run0E7RQCE : Result.m13174boximpl(objM10141run0E7RQCE);
    }
}

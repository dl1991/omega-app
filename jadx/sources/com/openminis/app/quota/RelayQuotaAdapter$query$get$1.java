package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.quota.RelayQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0}, l = {1436}, m = "query$get", n = {"$ctx", "path"}, s = {"L$0", "L$1"})
final class RelayQuotaAdapter$query$get$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    RelayQuotaAdapter$query$get$1(Continuation<? super RelayQuotaAdapter$query$get$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RelayQuotaAdapter.query$get(null, null, null, this);
    }
}

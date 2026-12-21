package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/quota/ProviderQuotaAdapter;", "", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ProviderQuotaAdapter {
    QuotaCapability capability(QuotaInstanceDescriptor d);

    Object fetch(QuotaFetchContext quotaFetchContext, Continuation<? super QuotaFetchOutcome> continuation);

    String getAdapterId();

    QuotaVendor getVendor();
}

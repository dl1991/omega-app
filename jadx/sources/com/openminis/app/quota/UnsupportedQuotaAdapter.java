package com.openminis.app.quota;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/quota/UnsupportedQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "<init>", "(Lcom/openminis/app/quota/QuotaVendor;Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;)V", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "getReason", "()Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnsupportedQuotaAdapter implements ProviderQuotaAdapter {
    public static final int $stable = 0;
    private final QuotaSubject.UnsupportedReason reason;
    private final QuotaVendor vendor;

    public UnsupportedQuotaAdapter(QuotaVendor vendor, QuotaSubject.UnsupportedReason reason) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.vendor = vendor;
        this.reason = reason;
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public QuotaVendor getVendor() {
        return this.vendor;
    }

    public final QuotaSubject.UnsupportedReason getReason() {
        return this.reason;
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public String getAdapterId() {
        return "unsupported." + getVendor().name();
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public QuotaCapability capability(QuotaInstanceDescriptor d) {
        Intrinsics.checkNotNullParameter(d, "d");
        return QuotaCapability.INSTANCE.unsupported(this.reason);
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public Object fetch(QuotaFetchContext ctx, Continuation<? super QuotaFetchOutcome> continuation) throws QuotaFetchError {
        throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no active quota query for " + getVendor().name(), null, null, 12, null);
    }
}

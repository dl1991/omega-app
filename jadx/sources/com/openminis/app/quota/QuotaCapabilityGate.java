package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityGate;", "", "<init>", "()V", "shouldProbe", "", "record", "Lcom/openminis/app/quota/QuotaCapabilityRecord;", MainScreenWatch.KEY_NOW, "", "userRequested", "policy", "Lcom/openminis/app/quota/QuotaRefreshPolicy;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaCapabilityGate {
    public static final int $stable = 0;
    public static final QuotaCapabilityGate INSTANCE = new QuotaCapabilityGate();

    private QuotaCapabilityGate() {
    }

    public static /* synthetic */ boolean shouldProbe$default(QuotaCapabilityGate quotaCapabilityGate, QuotaCapabilityRecord quotaCapabilityRecord, long j, boolean z, QuotaRefreshPolicy quotaRefreshPolicy, int i, Object obj) {
        QuotaRefreshPolicy quotaRefreshPolicy2;
        if ((i & 8) == 0) {
            quotaRefreshPolicy2 = quotaRefreshPolicy;
        } else {
            quotaRefreshPolicy2 = new QuotaRefreshPolicy(0L, 0L, 0L, null, 0L, 31, null);
        }
        return quotaCapabilityGate.shouldProbe(quotaCapabilityRecord, j, z, quotaRefreshPolicy2);
    }

    public final boolean shouldProbe(QuotaCapabilityRecord record, long now, boolean userRequested, QuotaRefreshPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        return record == null || userRequested || now - record.getProbedAt() >= policy.getCapabilityProbeIntervalMs();
    }
}

package com.openminis.app.quota;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/openminis/app/quota/QuotaFetchOutcome;", "", "snapshot", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "isComplete", "", "partialErrors", "", "Lcom/openminis/app/quota/QuotaFetchError;", "relayKind", "Lcom/openminis/app/quota/RelayKind;", "responseShape", "", "<init>", "(Lcom/openminis/app/quota/UpstreamQuotaSnapshot;ZLjava/util/List;Lcom/openminis/app/quota/RelayKind;Ljava/lang/String;)V", "getSnapshot", "()Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "()Z", "getPartialErrors", "()Ljava/util/List;", "getRelayKind", "()Lcom/openminis/app/quota/RelayKind;", "getResponseShape", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaFetchOutcome {
    public static final int $stable = 8;
    private final boolean isComplete;
    private final List<QuotaFetchError> partialErrors;
    private final RelayKind relayKind;
    private final String responseShape;
    private final UpstreamQuotaSnapshot snapshot;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuotaFetchOutcome copy$default(QuotaFetchOutcome quotaFetchOutcome, UpstreamQuotaSnapshot upstreamQuotaSnapshot, boolean z, List list, RelayKind relayKind, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            upstreamQuotaSnapshot = quotaFetchOutcome.snapshot;
        }
        if ((i & 2) != 0) {
            z = quotaFetchOutcome.isComplete;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            list = quotaFetchOutcome.partialErrors;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            relayKind = quotaFetchOutcome.relayKind;
        }
        RelayKind relayKind2 = relayKind;
        if ((i & 16) != 0) {
            str = quotaFetchOutcome.responseShape;
        }
        return quotaFetchOutcome.copy(upstreamQuotaSnapshot, z2, list2, relayKind2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpstreamQuotaSnapshot getSnapshot() {
        return this.snapshot;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public final List<QuotaFetchError> component3() {
        return this.partialErrors;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RelayKind getRelayKind() {
        return this.relayKind;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResponseShape() {
        return this.responseShape;
    }

    public final QuotaFetchOutcome copy(UpstreamQuotaSnapshot snapshot, boolean isComplete, List<QuotaFetchError> partialErrors, RelayKind relayKind, String responseShape) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(partialErrors, "partialErrors");
        return new QuotaFetchOutcome(snapshot, isComplete, partialErrors, relayKind, responseShape);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaFetchOutcome)) {
            return false;
        }
        QuotaFetchOutcome quotaFetchOutcome = (QuotaFetchOutcome) other;
        return Intrinsics.areEqual(this.snapshot, quotaFetchOutcome.snapshot) && this.isComplete == quotaFetchOutcome.isComplete && Intrinsics.areEqual(this.partialErrors, quotaFetchOutcome.partialErrors) && this.relayKind == quotaFetchOutcome.relayKind && Intrinsics.areEqual(this.responseShape, quotaFetchOutcome.responseShape);
    }

    public int hashCode() {
        return (((((((this.snapshot.hashCode() * 31) + Boolean.hashCode(this.isComplete)) * 31) + this.partialErrors.hashCode()) * 31) + (this.relayKind == null ? 0 : this.relayKind.hashCode())) * 31) + (this.responseShape != null ? this.responseShape.hashCode() : 0);
    }

    public String toString() {
        return "QuotaFetchOutcome(snapshot=" + this.snapshot + ", isComplete=" + this.isComplete + ", partialErrors=" + this.partialErrors + ", relayKind=" + this.relayKind + ", responseShape=" + this.responseShape + ")";
    }

    public QuotaFetchOutcome(UpstreamQuotaSnapshot snapshot, boolean isComplete, List<QuotaFetchError> partialErrors, RelayKind relayKind, String responseShape) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(partialErrors, "partialErrors");
        this.snapshot = snapshot;
        this.isComplete = isComplete;
        this.partialErrors = partialErrors;
        this.relayKind = relayKind;
        this.responseShape = responseShape;
    }

    public /* synthetic */ QuotaFetchOutcome(UpstreamQuotaSnapshot upstreamQuotaSnapshot, boolean z, List list, RelayKind relayKind, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(upstreamQuotaSnapshot, z, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : relayKind, (i & 16) != 0 ? null : str);
    }

    public final UpstreamQuotaSnapshot getSnapshot() {
        return this.snapshot;
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final List<QuotaFetchError> getPartialErrors() {
        return this.partialErrors;
    }

    public final RelayKind getRelayKind() {
        return this.relayKind;
    }

    public final String getResponseShape() {
        return this.responseShape;
    }
}

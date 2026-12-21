package com.openminis.app.quota;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/openminis/app/quota/QuotaCapability;", "", "active", "", "source", "Lcom/openminis/app/quota/QuotaSource;", "confidence", "Lcom/openminis/app/quota/QuotaConfidence;", "manualRefresh", "unsupportedReason", "Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "<init>", "(ZLcom/openminis/app/quota/QuotaSource;Lcom/openminis/app/quota/QuotaConfidence;ZLcom/openminis/app/quota/QuotaSubject$UnsupportedReason;)V", "getActive", "()Z", "getSource", "()Lcom/openminis/app/quota/QuotaSource;", "getConfidence", "()Lcom/openminis/app/quota/QuotaConfidence;", "getManualRefresh", "getUnsupportedReason", "()Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaCapability {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean active;
    private final QuotaConfidence confidence;
    private final boolean manualRefresh;
    private final QuotaSource source;
    private final QuotaSubject.UnsupportedReason unsupportedReason;

    public static /* synthetic */ QuotaCapability copy$default(QuotaCapability quotaCapability, boolean z, QuotaSource quotaSource, QuotaConfidence quotaConfidence, boolean z2, QuotaSubject.UnsupportedReason unsupportedReason, int i, Object obj) {
        if ((i & 1) != 0) {
            z = quotaCapability.active;
        }
        if ((i & 2) != 0) {
            quotaSource = quotaCapability.source;
        }
        QuotaSource quotaSource2 = quotaSource;
        if ((i & 4) != 0) {
            quotaConfidence = quotaCapability.confidence;
        }
        QuotaConfidence quotaConfidence2 = quotaConfidence;
        if ((i & 8) != 0) {
            z2 = quotaCapability.manualRefresh;
        }
        boolean z3 = z2;
        if ((i & 16) != 0) {
            unsupportedReason = quotaCapability.unsupportedReason;
        }
        return quotaCapability.copy(z, quotaSource2, quotaConfidence2, z3, unsupportedReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuotaSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuotaConfidence getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getManualRefresh() {
        return this.manualRefresh;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuotaSubject.UnsupportedReason getUnsupportedReason() {
        return this.unsupportedReason;
    }

    public final QuotaCapability copy(boolean active, QuotaSource source, QuotaConfidence confidence, boolean manualRefresh, QuotaSubject.UnsupportedReason unsupportedReason) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(confidence, "confidence");
        return new QuotaCapability(active, source, confidence, manualRefresh, unsupportedReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaCapability)) {
            return false;
        }
        QuotaCapability quotaCapability = (QuotaCapability) other;
        return this.active == quotaCapability.active && this.source == quotaCapability.source && this.confidence == quotaCapability.confidence && this.manualRefresh == quotaCapability.manualRefresh && this.unsupportedReason == quotaCapability.unsupportedReason;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.active) * 31) + this.source.hashCode()) * 31) + this.confidence.hashCode()) * 31) + Boolean.hashCode(this.manualRefresh)) * 31) + (this.unsupportedReason == null ? 0 : this.unsupportedReason.hashCode());
    }

    public String toString() {
        return "QuotaCapability(active=" + this.active + ", source=" + this.source + ", confidence=" + this.confidence + ", manualRefresh=" + this.manualRefresh + ", unsupportedReason=" + this.unsupportedReason + ")";
    }

    public QuotaCapability(boolean active, QuotaSource source, QuotaConfidence confidence, boolean manualRefresh, QuotaSubject.UnsupportedReason unsupportedReason) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(confidence, "confidence");
        this.active = active;
        this.source = source;
        this.confidence = confidence;
        this.manualRefresh = manualRefresh;
        this.unsupportedReason = unsupportedReason;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final QuotaSource getSource() {
        return this.source;
    }

    public final QuotaConfidence getConfidence() {
        return this.confidence;
    }

    public final boolean getManualRefresh() {
        return this.manualRefresh;
    }

    public final QuotaSubject.UnsupportedReason getUnsupportedReason() {
        return this.unsupportedReason;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/quota/QuotaCapability$Companion;", "", "<init>", "()V", "unsupported", "Lcom/openminis/app/quota/QuotaCapability;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "activeQuery", "source", "Lcom/openminis/app/quota/QuotaSource;", "confidence", "Lcom/openminis/app/quota/QuotaConfidence;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final QuotaCapability unsupported(QuotaSubject.UnsupportedReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new QuotaCapability(false, QuotaSource.officialQuery, QuotaConfidence.documented, false, reason);
        }

        public static /* synthetic */ QuotaCapability activeQuery$default(Companion companion, QuotaSource quotaSource, QuotaConfidence quotaConfidence, int i, Object obj) {
            if ((i & 1) != 0) {
                quotaSource = QuotaSource.officialQuery;
            }
            if ((i & 2) != 0) {
                quotaConfidence = QuotaConfidence.documented;
            }
            return companion.activeQuery(quotaSource, quotaConfidence);
        }

        public final QuotaCapability activeQuery(QuotaSource source, QuotaConfidence confidence) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(confidence, "confidence");
            return new QuotaCapability(true, source, confidence, true, null);
        }
    }
}

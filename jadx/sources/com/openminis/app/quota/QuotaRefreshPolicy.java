package com.openminis.app.quota;

import com.openminis.app.sandbox.ShellTimeoutPolicy;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshPolicy;", "", "normalIntervalMs", "", "forcedMinIntervalMs", "unattendedIntervalMs", "backoffMs", "", "capabilityProbeIntervalMs", "<init>", "(JJJLjava/util/List;J)V", "getNormalIntervalMs", "()J", "getForcedMinIntervalMs", "getUnattendedIntervalMs", "getBackoffMs", "()Ljava/util/List;", "getCapabilityProbeIntervalMs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaRefreshPolicy {
    public static final long SUBSCRIPTION_FRESH_WINDOW_MS = 300000;
    private final List<Long> backoffMs;
    private final long capabilityProbeIntervalMs;
    private final long forcedMinIntervalMs;
    private final long normalIntervalMs;
    private final long unattendedIntervalMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public QuotaRefreshPolicy() {
        this(0L, 0L, 0L, null, 0L, 31, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getNormalIntervalMs() {
        return this.normalIntervalMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getForcedMinIntervalMs() {
        return this.forcedMinIntervalMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getUnattendedIntervalMs() {
        return this.unattendedIntervalMs;
    }

    public final List<Long> component4() {
        return this.backoffMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCapabilityProbeIntervalMs() {
        return this.capabilityProbeIntervalMs;
    }

    public final QuotaRefreshPolicy copy(long normalIntervalMs, long forcedMinIntervalMs, long unattendedIntervalMs, List<Long> backoffMs, long capabilityProbeIntervalMs) {
        Intrinsics.checkNotNullParameter(backoffMs, "backoffMs");
        return new QuotaRefreshPolicy(normalIntervalMs, forcedMinIntervalMs, unattendedIntervalMs, backoffMs, capabilityProbeIntervalMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaRefreshPolicy)) {
            return false;
        }
        QuotaRefreshPolicy quotaRefreshPolicy = (QuotaRefreshPolicy) other;
        return this.normalIntervalMs == quotaRefreshPolicy.normalIntervalMs && this.forcedMinIntervalMs == quotaRefreshPolicy.forcedMinIntervalMs && this.unattendedIntervalMs == quotaRefreshPolicy.unattendedIntervalMs && Intrinsics.areEqual(this.backoffMs, quotaRefreshPolicy.backoffMs) && this.capabilityProbeIntervalMs == quotaRefreshPolicy.capabilityProbeIntervalMs;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.normalIntervalMs) * 31) + Long.hashCode(this.forcedMinIntervalMs)) * 31) + Long.hashCode(this.unattendedIntervalMs)) * 31) + this.backoffMs.hashCode()) * 31) + Long.hashCode(this.capabilityProbeIntervalMs);
    }

    public String toString() {
        return "QuotaRefreshPolicy(normalIntervalMs=" + this.normalIntervalMs + ", forcedMinIntervalMs=" + this.forcedMinIntervalMs + ", unattendedIntervalMs=" + this.unattendedIntervalMs + ", backoffMs=" + this.backoffMs + ", capabilityProbeIntervalMs=" + this.capabilityProbeIntervalMs + ")";
    }

    public QuotaRefreshPolicy(long normalIntervalMs, long forcedMinIntervalMs, long unattendedIntervalMs, List<Long> backoffMs, long capabilityProbeIntervalMs) {
        Intrinsics.checkNotNullParameter(backoffMs, "backoffMs");
        this.normalIntervalMs = normalIntervalMs;
        this.forcedMinIntervalMs = forcedMinIntervalMs;
        this.unattendedIntervalMs = unattendedIntervalMs;
        this.backoffMs = backoffMs;
        this.capabilityProbeIntervalMs = capabilityProbeIntervalMs;
    }

    public /* synthetic */ QuotaRefreshPolicy(long j, long j2, long j3, List list, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 600000L : j, (i & 2) != 0 ? 30000L : j2, (i & 4) != 0 ? 3600000L : j3, (i & 8) != 0 ? CollectionsKt.listOf((Object[]) new Long[]{300000L, 600000L, Long.valueOf(ShellTimeoutPolicy.BUILD_TIMEOUT_MS), 1800000L, 3600000L}) : list, (i & 16) != 0 ? 86400000L : j4);
    }

    public final long getNormalIntervalMs() {
        return this.normalIntervalMs;
    }

    public final long getForcedMinIntervalMs() {
        return this.forcedMinIntervalMs;
    }

    public final long getUnattendedIntervalMs() {
        return this.unattendedIntervalMs;
    }

    public final List<Long> getBackoffMs() {
        return this.backoffMs;
    }

    public final long getCapabilityProbeIntervalMs() {
        return this.capabilityProbeIntervalMs;
    }

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshPolicy$Companion;", "", "<init>", "()V", "forVendor", "Lcom/openminis/app/quota/QuotaRefreshPolicy;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "SUBSCRIPTION_FRESH_WINDOW_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: QuotaRules.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[QuotaVendor.values().length];
                try {
                    iArr[QuotaVendor.claudeSubscription.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[QuotaVendor.codexSubscription.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final QuotaRefreshPolicy forVendor(QuotaVendor vendor) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            switch (WhenMappings.$EnumSwitchMapping$0[vendor.ordinal()]) {
                case 1:
                case 2:
                    return new QuotaRefreshPolicy(300000L, 0L, 0L, null, 0L, 30, null);
                default:
                    return new QuotaRefreshPolicy(0L, 0L, 0L, null, 0L, 31, null);
            }
        }
    }
}

package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextUsageHint.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0005J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\tJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\tJ\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\tR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/ContextTierCrossingTracker;", "", "<init>", "()V", "value", "Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "lastTier", "getLastTier", "()Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "", "lastFiredAtMs", "getLastFiredAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "lastFiredTier", "getLastFiredTier", "reset", "", "tier", "observe", "", "nowMs", "markFired", "recentlyFired", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextTierCrossingTracker {
    public static final long MIN_INTERVAL_MS = 4000;
    private Long lastFiredAtMs;
    private ContextUsage.Tier lastFiredTier;
    private ContextUsage.Tier lastTier = ContextUsage.Tier.NORMAL;
    public static final int $stable = 8;

    public final ContextUsage.Tier getLastTier() {
        return this.lastTier;
    }

    public final Long getLastFiredAtMs() {
        return this.lastFiredAtMs;
    }

    public final ContextUsage.Tier getLastFiredTier() {
        return this.lastFiredTier;
    }

    public static /* synthetic */ void reset$default(ContextTierCrossingTracker contextTierCrossingTracker, ContextUsage.Tier tier, int i, Object obj) {
        if ((i & 1) != 0) {
            tier = ContextUsage.Tier.NORMAL;
        }
        contextTierCrossingTracker.reset(tier);
    }

    public final void reset(ContextUsage.Tier tier) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        this.lastTier = tier;
        this.lastFiredAtMs = null;
        this.lastFiredTier = null;
    }

    public final boolean observe(ContextUsage.Tier tier, long nowMs) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        ContextUsage.Tier previous = this.lastTier;
        this.lastTier = tier;
        if (tier.getRank() <= previous.getRank()) {
            return false;
        }
        Long firedAt = this.lastFiredAtMs;
        if (firedAt != null && nowMs - firedAt.longValue() < 4000) {
            int rank = tier.getRank();
            ContextUsage.Tier tier2 = this.lastFiredTier;
            return rank > (tier2 != null ? tier2.getRank() : -1);
        }
        return true;
    }

    public final void markFired(ContextUsage.Tier tier, long nowMs) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        this.lastFiredAtMs = Long.valueOf(nowMs);
        this.lastFiredTier = tier;
    }

    public final boolean recentlyFired(ContextUsage.Tier tier, long nowMs) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        Long l = this.lastFiredAtMs;
        if (l == null) {
            return false;
        }
        long firedAt = l.longValue();
        return this.lastFiredTier == tier && nowMs - firedAt < 4000;
    }
}

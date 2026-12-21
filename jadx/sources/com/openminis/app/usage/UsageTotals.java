package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JB\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006)"}, d2 = {"Lcom/openminis/app/usage/UsageTotals;", "", "tokens", "Lcom/openminis/app/usage/Tokens;", "reasoning", "", "reasoningComplete", "", "hitNum", "hitDen", "<init>", "(Lcom/openminis/app/usage/Tokens;Ljava/lang/Long;ZJJ)V", "getTokens", "()Lcom/openminis/app/usage/Tokens;", "getReasoning", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getReasoningComplete", "()Z", "getHitNum", "()J", "getHitDen", "hitRate", "", "getHitRate", "()Ljava/lang/Double;", "cacheBasis", "getCacheBasis", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/openminis/app/usage/Tokens;Ljava/lang/Long;ZJJ)Lcom/openminis/app/usage/UsageTotals;", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageTotals {
    public static final int $stable = 0;
    private final long hitDen;
    private final long hitNum;
    private final Long reasoning;
    private final boolean reasoningComplete;
    private final Tokens tokens;

    public static /* synthetic */ UsageTotals copy$default(UsageTotals usageTotals, Tokens tokens, Long l, boolean z, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            tokens = usageTotals.tokens;
        }
        if ((i & 2) != 0) {
            l = usageTotals.reasoning;
        }
        Long l2 = l;
        if ((i & 4) != 0) {
            z = usageTotals.reasoningComplete;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            j = usageTotals.hitNum;
        }
        long j3 = j;
        if ((i & 16) != 0) {
            j2 = usageTotals.hitDen;
        }
        return usageTotals.copy(tokens, l2, z2, j3, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Tokens getTokens() {
        return this.tokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getReasoning() {
        return this.reasoning;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReasoningComplete() {
        return this.reasoningComplete;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getHitNum() {
        return this.hitNum;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getHitDen() {
        return this.hitDen;
    }

    public final UsageTotals copy(Tokens tokens, Long reasoning, boolean reasoningComplete, long hitNum, long hitDen) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        return new UsageTotals(tokens, reasoning, reasoningComplete, hitNum, hitDen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageTotals)) {
            return false;
        }
        UsageTotals usageTotals = (UsageTotals) other;
        return Intrinsics.areEqual(this.tokens, usageTotals.tokens) && Intrinsics.areEqual(this.reasoning, usageTotals.reasoning) && this.reasoningComplete == usageTotals.reasoningComplete && this.hitNum == usageTotals.hitNum && this.hitDen == usageTotals.hitDen;
    }

    public int hashCode() {
        return (((((((this.tokens.hashCode() * 31) + (this.reasoning == null ? 0 : this.reasoning.hashCode())) * 31) + Boolean.hashCode(this.reasoningComplete)) * 31) + Long.hashCode(this.hitNum)) * 31) + Long.hashCode(this.hitDen);
    }

    public String toString() {
        return "UsageTotals(tokens=" + this.tokens + ", reasoning=" + this.reasoning + ", reasoningComplete=" + this.reasoningComplete + ", hitNum=" + this.hitNum + ", hitDen=" + this.hitDen + ")";
    }

    public UsageTotals(Tokens tokens, Long reasoning, boolean reasoningComplete, long hitNum, long hitDen) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        this.tokens = tokens;
        this.reasoning = reasoning;
        this.reasoningComplete = reasoningComplete;
        this.hitNum = hitNum;
        this.hitDen = hitDen;
    }

    public final Tokens getTokens() {
        return this.tokens;
    }

    public final Long getReasoning() {
        return this.reasoning;
    }

    public final boolean getReasoningComplete() {
        return this.reasoningComplete;
    }

    public final long getHitNum() {
        return this.hitNum;
    }

    public final long getHitDen() {
        return this.hitDen;
    }

    public final Double getHitRate() {
        return UsageReportKt.hitRate(this.hitNum, this.hitDen);
    }

    public final Double getCacheBasis() {
        Long lValueOf = Long.valueOf(this.tokens.getInputInclCache());
        long it = lValueOf.longValue();
        if (!(it > 0)) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        long it2 = lValueOf.longValue();
        return Double.valueOf(this.hitDen / it2);
    }
}

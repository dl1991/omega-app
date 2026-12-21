package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/usage/UsageBucket;", "", "startMs", "", "endMs", "tokens", "Lcom/openminis/app/usage/Tokens;", "<init>", "(JJLcom/openminis/app/usage/Tokens;)V", "getStartMs", "()J", "getEndMs", "getTokens", "()Lcom/openminis/app/usage/Tokens;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageBucket {
    public static final int $stable = 0;
    private final long endMs;
    private final long startMs;
    private final Tokens tokens;

    public static /* synthetic */ UsageBucket copy$default(UsageBucket usageBucket, long j, long j2, Tokens tokens, int i, Object obj) {
        if ((i & 1) != 0) {
            j = usageBucket.startMs;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = usageBucket.endMs;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            tokens = usageBucket.tokens;
        }
        return usageBucket.copy(j3, j4, tokens);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Tokens getTokens() {
        return this.tokens;
    }

    public final UsageBucket copy(long startMs, long endMs, Tokens tokens) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        return new UsageBucket(startMs, endMs, tokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageBucket)) {
            return false;
        }
        UsageBucket usageBucket = (UsageBucket) other;
        return this.startMs == usageBucket.startMs && this.endMs == usageBucket.endMs && Intrinsics.areEqual(this.tokens, usageBucket.tokens);
    }

    public int hashCode() {
        return (((Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs)) * 31) + this.tokens.hashCode();
    }

    public String toString() {
        return "UsageBucket(startMs=" + this.startMs + ", endMs=" + this.endMs + ", tokens=" + this.tokens + ")";
    }

    public UsageBucket(long startMs, long endMs, Tokens tokens) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        this.startMs = startMs;
        this.endMs = endMs;
        this.tokens = tokens;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final Tokens getTokens() {
        return this.tokens;
    }
}

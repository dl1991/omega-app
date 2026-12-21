package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0016H\u0086\u0002J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\n¨\u0006#"}, d2 = {"Lcom/openminis/app/usage/Tokens;", "", "input", "", "cacheRead", "cacheWrite", "output", "<init>", "(JJJJ)V", "getInput", "()J", "getCacheRead", "getCacheWrite", "getOutput", "total", "getTotal", "nonCached", "getNonCached", "inputInclCache", "getInputInclCache", "plus", "u", "Lcom/openminis/app/usage/StoredUsage;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Tokens {
    public static final int $stable = 0;
    private final long cacheRead;
    private final long cacheWrite;
    private final long input;
    private final long output;

    public Tokens() {
        this(0L, 0L, 0L, 0L, 15, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCacheRead() {
        return this.cacheRead;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCacheWrite() {
        return this.cacheWrite;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getOutput() {
        return this.output;
    }

    public final Tokens copy(long input, long cacheRead, long cacheWrite, long output) {
        return new Tokens(input, cacheRead, cacheWrite, output);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tokens)) {
            return false;
        }
        Tokens tokens = (Tokens) other;
        return this.input == tokens.input && this.cacheRead == tokens.cacheRead && this.cacheWrite == tokens.cacheWrite && this.output == tokens.output;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.input) * 31) + Long.hashCode(this.cacheRead)) * 31) + Long.hashCode(this.cacheWrite)) * 31) + Long.hashCode(this.output);
    }

    public String toString() {
        return "Tokens(input=" + this.input + ", cacheRead=" + this.cacheRead + ", cacheWrite=" + this.cacheWrite + ", output=" + this.output + ")";
    }

    public Tokens(long input, long cacheRead, long cacheWrite, long output) {
        this.input = input;
        this.cacheRead = cacheRead;
        this.cacheWrite = cacheWrite;
        this.output = output;
    }

    public /* synthetic */ Tokens(long j, long j2, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) == 0 ? j4 : 0L);
    }

    public final long getInput() {
        return this.input;
    }

    public final long getCacheRead() {
        return this.cacheRead;
    }

    public final long getCacheWrite() {
        return this.cacheWrite;
    }

    public final long getOutput() {
        return this.output;
    }

    public final long getTotal() {
        return this.input + this.cacheRead + this.cacheWrite + this.output;
    }

    public final long getNonCached() {
        return this.input + this.cacheWrite + this.output;
    }

    public final long getInputInclCache() {
        return this.input + this.cacheRead + this.cacheWrite;
    }

    public final Tokens plus(StoredUsage u) {
        Intrinsics.checkNotNullParameter(u, "u");
        return new Tokens(this.input + u.getInput(), this.cacheRead + u.getCacheRead(), this.cacheWrite + u.getCacheWrite(), this.output + u.getOutput());
    }
}

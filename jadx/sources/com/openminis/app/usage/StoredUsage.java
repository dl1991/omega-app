package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoredUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\"\u001a\u00020\tHÆ\u0003JX\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000e¨\u0006+"}, d2 = {"Lcom/openminis/app/usage/StoredUsage;", "", "input", "", "cacheRead", "cacheWrite", "output", "reasoning", "cacheReported", "", "copied", "<init>", "(JJJJLjava/lang/Long;Ljava/lang/Boolean;Z)V", "getInput", "()J", "getCacheRead", "getCacheWrite", "getOutput", "getReasoning", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCacheReported", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCopied", "()Z", "total", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JJJJLjava/lang/Long;Ljava/lang/Boolean;Z)Lcom/openminis/app/usage/StoredUsage;", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StoredUsage {
    public static final int $stable = 0;
    private final long cacheRead;
    private final Boolean cacheReported;
    private final long cacheWrite;
    private final boolean copied;
    private final long input;
    private final long output;
    private final Long reasoning;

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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getReasoning() {
        return this.reasoning;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getCacheReported() {
        return this.cacheReported;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCopied() {
        return this.copied;
    }

    public final StoredUsage copy(long input, long cacheRead, long cacheWrite, long output, Long reasoning, Boolean cacheReported, boolean copied) {
        return new StoredUsage(input, cacheRead, cacheWrite, output, reasoning, cacheReported, copied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredUsage)) {
            return false;
        }
        StoredUsage storedUsage = (StoredUsage) other;
        return this.input == storedUsage.input && this.cacheRead == storedUsage.cacheRead && this.cacheWrite == storedUsage.cacheWrite && this.output == storedUsage.output && Intrinsics.areEqual(this.reasoning, storedUsage.reasoning) && Intrinsics.areEqual(this.cacheReported, storedUsage.cacheReported) && this.copied == storedUsage.copied;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.input) * 31) + Long.hashCode(this.cacheRead)) * 31) + Long.hashCode(this.cacheWrite)) * 31) + Long.hashCode(this.output)) * 31) + (this.reasoning == null ? 0 : this.reasoning.hashCode())) * 31) + (this.cacheReported != null ? this.cacheReported.hashCode() : 0)) * 31) + Boolean.hashCode(this.copied);
    }

    public String toString() {
        return "StoredUsage(input=" + this.input + ", cacheRead=" + this.cacheRead + ", cacheWrite=" + this.cacheWrite + ", output=" + this.output + ", reasoning=" + this.reasoning + ", cacheReported=" + this.cacheReported + ", copied=" + this.copied + ")";
    }

    public StoredUsage(long input, long cacheRead, long cacheWrite, long output, Long reasoning, Boolean cacheReported, boolean copied) {
        this.input = input;
        this.cacheRead = cacheRead;
        this.cacheWrite = cacheWrite;
        this.output = output;
        this.reasoning = reasoning;
        this.cacheReported = cacheReported;
        this.copied = copied;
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

    public final Long getReasoning() {
        return this.reasoning;
    }

    public final Boolean getCacheReported() {
        return this.cacheReported;
    }

    public final boolean getCopied() {
        return this.copied;
    }

    public final long getTotal() {
        return this.input + this.cacheRead + this.cacheWrite + this.output;
    }
}

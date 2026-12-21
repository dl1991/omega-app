package com.openminis.app.usage;

import com.openminis.app.data.model.LLMUsage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ`\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\u000e¨\u0006("}, d2 = {"Lcom/openminis/app/usage/UsageChunk;", "", "input", "", "cacheRead", "cacheWrite", "output", "reasoning", "cacheKeyPresent", "", "contextTokens", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ZLjava/lang/Long;)V", "getInput", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCacheRead", "getCacheWrite", "getOutput", "getReasoning", "getCacheKeyPresent", "()Z", "getContextTokens", "toLLMUsage", "Lcom/openminis/app/data/model/LLMUsage;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ZLjava/lang/Long;)Lcom/openminis/app/usage/UsageChunk;", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageChunk {
    public static final int $stable = 0;
    private final boolean cacheKeyPresent;
    private final Long cacheRead;
    private final Long cacheWrite;
    private final Long contextTokens;
    private final Long input;
    private final Long output;
    private final Long reasoning;

    public UsageChunk() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    public static /* synthetic */ UsageChunk copy$default(UsageChunk usageChunk, Long l, Long l2, Long l3, Long l4, Long l5, boolean z, Long l6, int i, Object obj) {
        if ((i & 1) != 0) {
            l = usageChunk.input;
        }
        if ((i & 2) != 0) {
            l2 = usageChunk.cacheRead;
        }
        Long l7 = l2;
        if ((i & 4) != 0) {
            l3 = usageChunk.cacheWrite;
        }
        Long l8 = l3;
        if ((i & 8) != 0) {
            l4 = usageChunk.output;
        }
        Long l9 = l4;
        if ((i & 16) != 0) {
            l5 = usageChunk.reasoning;
        }
        Long l10 = l5;
        if ((i & 32) != 0) {
            z = usageChunk.cacheKeyPresent;
        }
        boolean z2 = z;
        if ((i & 64) != 0) {
            l6 = usageChunk.contextTokens;
        }
        return usageChunk.copy(l, l7, l8, l9, l10, z2, l6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getCacheRead() {
        return this.cacheRead;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCacheWrite() {
        return this.cacheWrite;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getReasoning() {
        return this.reasoning;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCacheKeyPresent() {
        return this.cacheKeyPresent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getContextTokens() {
        return this.contextTokens;
    }

    public final UsageChunk copy(Long input, Long cacheRead, Long cacheWrite, Long output, Long reasoning, boolean cacheKeyPresent, Long contextTokens) {
        return new UsageChunk(input, cacheRead, cacheWrite, output, reasoning, cacheKeyPresent, contextTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageChunk)) {
            return false;
        }
        UsageChunk usageChunk = (UsageChunk) other;
        return Intrinsics.areEqual(this.input, usageChunk.input) && Intrinsics.areEqual(this.cacheRead, usageChunk.cacheRead) && Intrinsics.areEqual(this.cacheWrite, usageChunk.cacheWrite) && Intrinsics.areEqual(this.output, usageChunk.output) && Intrinsics.areEqual(this.reasoning, usageChunk.reasoning) && this.cacheKeyPresent == usageChunk.cacheKeyPresent && Intrinsics.areEqual(this.contextTokens, usageChunk.contextTokens);
    }

    public int hashCode() {
        return ((((((((((((this.input == null ? 0 : this.input.hashCode()) * 31) + (this.cacheRead == null ? 0 : this.cacheRead.hashCode())) * 31) + (this.cacheWrite == null ? 0 : this.cacheWrite.hashCode())) * 31) + (this.output == null ? 0 : this.output.hashCode())) * 31) + (this.reasoning == null ? 0 : this.reasoning.hashCode())) * 31) + Boolean.hashCode(this.cacheKeyPresent)) * 31) + (this.contextTokens != null ? this.contextTokens.hashCode() : 0);
    }

    public String toString() {
        return "UsageChunk(input=" + this.input + ", cacheRead=" + this.cacheRead + ", cacheWrite=" + this.cacheWrite + ", output=" + this.output + ", reasoning=" + this.reasoning + ", cacheKeyPresent=" + this.cacheKeyPresent + ", contextTokens=" + this.contextTokens + ")";
    }

    public UsageChunk(Long input, Long cacheRead, Long cacheWrite, Long output, Long reasoning, boolean cacheKeyPresent, Long contextTokens) {
        this.input = input;
        this.cacheRead = cacheRead;
        this.cacheWrite = cacheWrite;
        this.output = output;
        this.reasoning = reasoning;
        this.cacheKeyPresent = cacheKeyPresent;
        this.contextTokens = contextTokens;
    }

    public /* synthetic */ UsageChunk(Long l, Long l2, Long l3, Long l4, Long l5, boolean z, Long l6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : l3, (i & 8) != 0 ? null : l4, (i & 16) != 0 ? null : l5, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : l6);
    }

    public final Long getInput() {
        return this.input;
    }

    public final Long getCacheRead() {
        return this.cacheRead;
    }

    public final Long getCacheWrite() {
        return this.cacheWrite;
    }

    public final Long getOutput() {
        return this.output;
    }

    public final Long getReasoning() {
        return this.reasoning;
    }

    public final boolean getCacheKeyPresent() {
        return this.cacheKeyPresent;
    }

    public final Long getContextTokens() {
        return this.contextTokens;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    public final LLMUsage toLLMUsage() {
        Integer numValueOf;
        Integer numValueOf2;
        Long l = this.input;
        int intSaturated = ProviderUsageKt.toIntSaturated(l != null ? l.longValue() : 0L);
        Long l2 = this.output;
        int intSaturated2 = ProviderUsageKt.toIntSaturated(l2 != null ? l2.longValue() : 0L);
        Long l3 = this.cacheWrite;
        if (l3 != null) {
            long it = l3.longValue();
            if (!(it > 0)) {
                l3 = null;
            }
            if (l3 != null) {
                numValueOf = Integer.valueOf(ProviderUsageKt.toIntSaturated(l3.longValue()));
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        Long l4 = this.cacheRead;
        if (l4 != null) {
            long it2 = l4.longValue();
            if (!(it2 > 0)) {
                l4 = null;
            }
            if (l4 != null) {
                numValueOf2 = Integer.valueOf(ProviderUsageKt.toIntSaturated(l4.longValue()));
            } else {
                numValueOf2 = null;
            }
        } else {
            numValueOf2 = null;
        }
        Long l5 = this.contextTokens;
        int intSaturated3 = ProviderUsageKt.toIntSaturated(l5 != null ? l5.longValue() : 0L);
        Long l6 = this.reasoning;
        return new LLMUsage(intSaturated, intSaturated2, numValueOf, numValueOf2, intSaturated3, l6 != null ? Integer.valueOf(ProviderUsageKt.toIntSaturated(l6.longValue())) : null, Boolean.valueOf(this.cacheKeyPresent), this);
    }
}

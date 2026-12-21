package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/model/Usage;", "", "inputTokens", "", "outputTokens", "cachedInputTokens", "reasoningTokens", "<init>", "(IIII)V", "getInputTokens", "()I", "getOutputTokens", "getCachedInputTokens", "getReasoningTokens", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Usage {
    private final int cachedInputTokens;
    private final int inputTokens;
    private final int outputTokens;
    private final int reasoningTokens;

    public static /* synthetic */ Usage copy$default(Usage usage, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = usage.inputTokens;
        }
        if ((i5 & 2) != 0) {
            i2 = usage.outputTokens;
        }
        if ((i5 & 4) != 0) {
            i3 = usage.cachedInputTokens;
        }
        if ((i5 & 8) != 0) {
            i4 = usage.reasoningTokens;
        }
        return usage.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInputTokens() {
        return this.inputTokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCachedInputTokens() {
        return this.cachedInputTokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getReasoningTokens() {
        return this.reasoningTokens;
    }

    public final Usage copy(int inputTokens, int outputTokens, int cachedInputTokens, int reasoningTokens) {
        return new Usage(inputTokens, outputTokens, cachedInputTokens, reasoningTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Usage)) {
            return false;
        }
        Usage usage = (Usage) other;
        return this.inputTokens == usage.inputTokens && this.outputTokens == usage.outputTokens && this.cachedInputTokens == usage.cachedInputTokens && this.reasoningTokens == usage.reasoningTokens;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.inputTokens) * 31) + Integer.hashCode(this.outputTokens)) * 31) + Integer.hashCode(this.cachedInputTokens)) * 31) + Integer.hashCode(this.reasoningTokens);
    }

    public String toString() {
        return "Usage(inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedInputTokens=" + this.cachedInputTokens + ", reasoningTokens=" + this.reasoningTokens + ")";
    }

    public Usage(int inputTokens, int outputTokens, int cachedInputTokens, int reasoningTokens) {
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.cachedInputTokens = cachedInputTokens;
        this.reasoningTokens = reasoningTokens;
    }

    public /* synthetic */ Usage(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }

    public final int getCachedInputTokens() {
        return this.cachedInputTokens;
    }

    public final int getInputTokens() {
        return this.inputTokens;
    }

    public final int getOutputTokens() {
        return this.outputTokens;
    }

    public final int getReasoningTokens() {
        return this.reasoningTokens;
    }
}

package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Capabilities.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ`\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/mibot/core/model/Capabilities;", "", "toolCalls", "", "vision", "contextTokens", "", "reasoning", "groundingVerified", "promptCaching", "Lcom/mibot/core/model/PromptCaching;", "maxImages", "compactionTriggerTokens", "<init>", "(ZZIZZLcom/mibot/core/model/PromptCaching;ILjava/lang/Integer;)V", "getToolCalls", "()Z", "getVision", "getContextTokens", "()I", "getReasoning", "getGroundingVerified", "getPromptCaching", "()Lcom/mibot/core/model/PromptCaching;", "getMaxImages", "getCompactionTriggerTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ZZIZZLcom/mibot/core/model/PromptCaching;ILjava/lang/Integer;)Lcom/mibot/core/model/Capabilities;", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Capabilities {
    private final Integer compactionTriggerTokens;
    private final int contextTokens;
    private final boolean groundingVerified;
    private final int maxImages;
    private final PromptCaching promptCaching;
    private final boolean reasoning;
    private final boolean toolCalls;
    private final boolean vision;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getToolCalls() {
        return this.toolCalls;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVision() {
        return this.vision;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getContextTokens() {
        return this.contextTokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getReasoning() {
        return this.reasoning;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getGroundingVerified() {
        return this.groundingVerified;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PromptCaching getPromptCaching() {
        return this.promptCaching;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMaxImages() {
        return this.maxImages;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getCompactionTriggerTokens() {
        return this.compactionTriggerTokens;
    }

    public final Capabilities copy(boolean toolCalls, boolean vision, int contextTokens, boolean reasoning, boolean groundingVerified, PromptCaching promptCaching, int maxImages, Integer compactionTriggerTokens) {
        Intrinsics.checkNotNullParameter(promptCaching, "promptCaching");
        return new Capabilities(toolCalls, vision, contextTokens, reasoning, groundingVerified, promptCaching, maxImages, compactionTriggerTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Capabilities)) {
            return false;
        }
        Capabilities capabilities = (Capabilities) other;
        return this.toolCalls == capabilities.toolCalls && this.vision == capabilities.vision && this.contextTokens == capabilities.contextTokens && this.reasoning == capabilities.reasoning && this.groundingVerified == capabilities.groundingVerified && this.promptCaching == capabilities.promptCaching && this.maxImages == capabilities.maxImages && Intrinsics.areEqual(this.compactionTriggerTokens, capabilities.compactionTriggerTokens);
    }

    public int hashCode() {
        return (((((((((((((Boolean.hashCode(this.toolCalls) * 31) + Boolean.hashCode(this.vision)) * 31) + Integer.hashCode(this.contextTokens)) * 31) + Boolean.hashCode(this.reasoning)) * 31) + Boolean.hashCode(this.groundingVerified)) * 31) + this.promptCaching.hashCode()) * 31) + Integer.hashCode(this.maxImages)) * 31) + (this.compactionTriggerTokens == null ? 0 : this.compactionTriggerTokens.hashCode());
    }

    public String toString() {
        return "Capabilities(toolCalls=" + this.toolCalls + ", vision=" + this.vision + ", contextTokens=" + this.contextTokens + ", reasoning=" + this.reasoning + ", groundingVerified=" + this.groundingVerified + ", promptCaching=" + this.promptCaching + ", maxImages=" + this.maxImages + ", compactionTriggerTokens=" + this.compactionTriggerTokens + ")";
    }

    public Capabilities(boolean toolCalls, boolean vision, int contextTokens, boolean reasoning, boolean groundingVerified, PromptCaching promptCaching, int maxImages, Integer compactionTriggerTokens) {
        Intrinsics.checkNotNullParameter(promptCaching, "promptCaching");
        this.toolCalls = toolCalls;
        this.vision = vision;
        this.contextTokens = contextTokens;
        this.reasoning = reasoning;
        this.groundingVerified = groundingVerified;
        this.promptCaching = promptCaching;
        this.maxImages = maxImages;
        this.compactionTriggerTokens = compactionTriggerTokens;
    }

    public /* synthetic */ Capabilities(boolean z, boolean z2, int i, boolean z3, boolean z4, PromptCaching promptCaching, int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, i, z3, (i3 & 16) != 0 ? false : z4, (i3 & 32) != 0 ? PromptCaching.Implicit : promptCaching, (i3 & 64) != 0 ? Integer.MAX_VALUE : i2, (i3 & 128) != 0 ? null : num);
    }

    public final boolean getToolCalls() {
        return this.toolCalls;
    }

    public final boolean getVision() {
        return this.vision;
    }

    public final int getContextTokens() {
        return this.contextTokens;
    }

    public final boolean getReasoning() {
        return this.reasoning;
    }

    public final boolean getGroundingVerified() {
        return this.groundingVerified;
    }

    public final PromptCaching getPromptCaching() {
        return this.promptCaching;
    }

    public final int getMaxImages() {
        return this.maxImages;
    }

    public final Integer getCompactionTriggerTokens() {
        return this.compactionTriggerTokens;
    }
}

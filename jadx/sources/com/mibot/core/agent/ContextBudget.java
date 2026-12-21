package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextBuilder.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/agent/ContextBudget;", "", "total", "", "layers", "", "Lcom/mibot/core/agent/ContextLayer;", "knowledgeItem", "maxKnowledge", "minKeep", "<init>", "(ILjava/util/Map;III)V", "getTotal", "()I", "getLayers", "()Ljava/util/Map;", "getKnowledgeItem", "getMaxKnowledge", "getMinKeep", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContextBudget {
    private final int knowledgeItem;
    private final Map<ContextLayer, Integer> layers;
    private final int maxKnowledge;
    private final int minKeep;
    private final int total;

    public ContextBudget() {
        this(0, null, 0, 0, 0, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContextBudget copy$default(ContextBudget contextBudget, int i, Map map, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = contextBudget.total;
        }
        if ((i5 & 2) != 0) {
            map = contextBudget.layers;
        }
        Map map2 = map;
        if ((i5 & 4) != 0) {
            i2 = contextBudget.knowledgeItem;
        }
        int i6 = i2;
        if ((i5 & 8) != 0) {
            i3 = contextBudget.maxKnowledge;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            i4 = contextBudget.minKeep;
        }
        return contextBudget.copy(i, map2, i6, i7, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final Map<ContextLayer, Integer> component2() {
        return this.layers;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getKnowledgeItem() {
        return this.knowledgeItem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxKnowledge() {
        return this.maxKnowledge;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMinKeep() {
        return this.minKeep;
    }

    public final ContextBudget copy(int total, Map<ContextLayer, Integer> layers, int knowledgeItem, int maxKnowledge, int minKeep) {
        Intrinsics.checkNotNullParameter(layers, "layers");
        return new ContextBudget(total, layers, knowledgeItem, maxKnowledge, minKeep);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextBudget)) {
            return false;
        }
        ContextBudget contextBudget = (ContextBudget) other;
        return this.total == contextBudget.total && Intrinsics.areEqual(this.layers, contextBudget.layers) && this.knowledgeItem == contextBudget.knowledgeItem && this.maxKnowledge == contextBudget.maxKnowledge && this.minKeep == contextBudget.minKeep;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.total) * 31) + this.layers.hashCode()) * 31) + Integer.hashCode(this.knowledgeItem)) * 31) + Integer.hashCode(this.maxKnowledge)) * 31) + Integer.hashCode(this.minKeep);
    }

    public String toString() {
        return "ContextBudget(total=" + this.total + ", layers=" + this.layers + ", knowledgeItem=" + this.knowledgeItem + ", maxKnowledge=" + this.maxKnowledge + ", minKeep=" + this.minKeep + ")";
    }

    public ContextBudget(int total, Map<ContextLayer, Integer> layers, int knowledgeItem, int maxKnowledge, int minKeep) {
        Intrinsics.checkNotNullParameter(layers, "layers");
        this.total = total;
        this.layers = layers;
        this.knowledgeItem = knowledgeItem;
        this.maxKnowledge = maxKnowledge;
        this.minKeep = minKeep;
    }

    public /* synthetic */ ContextBudget(int i, Map map, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 8000 : i, (i5 & 2) != 0 ? MapsKt.mapOf(TuplesKt.to(ContextLayer.Task, 4000), TuplesKt.to(ContextLayer.Knowledge, 5000)) : map, (i5 & 4) != 0 ? 2000 : i2, (i5 & 8) != 0 ? 3 : i3, (i5 & 16) != 0 ? 150 : i4);
    }

    public final int getTotal() {
        return this.total;
    }

    public final Map<ContextLayer, Integer> getLayers() {
        return this.layers;
    }

    public final int getKnowledgeItem() {
        return this.knowledgeItem;
    }

    public final int getMaxKnowledge() {
        return this.maxKnowledge;
    }

    public final int getMinKeep() {
        return this.minKeep;
    }
}

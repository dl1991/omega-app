package com.mibot.core.uistate;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiTree.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/mibot/core/uistate/UiWindowTree;", "", "id", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "layer", ChatSearchUnits.TITLE, "packageName", "active", "", "focused", "nodes", "", "Lcom/mibot/core/uistate/UiTreeNode;", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZLjava/util/List;)V", "getId", "()I", "getType", "()Ljava/lang/String;", "getLayer", "getTitle", "getPackageName", "getActive", "()Z", "getFocused", "getNodes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UiWindowTree {
    private final boolean active;
    private final boolean focused;
    private final int id;
    private final int layer;
    private final List<UiTreeNode> nodes;
    private final String packageName;
    private final String title;
    private final String type;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLayer() {
        return this.layer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getFocused() {
        return this.focused;
    }

    public final List<UiTreeNode> component8() {
        return this.nodes;
    }

    public final UiWindowTree copy(int id, String type, int layer, String title, String packageName, boolean active, boolean focused, List<UiTreeNode> nodes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        return new UiWindowTree(id, type, layer, title, packageName, active, focused, nodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiWindowTree)) {
            return false;
        }
        UiWindowTree uiWindowTree = (UiWindowTree) other;
        return this.id == uiWindowTree.id && Intrinsics.areEqual(this.type, uiWindowTree.type) && this.layer == uiWindowTree.layer && Intrinsics.areEqual(this.title, uiWindowTree.title) && Intrinsics.areEqual(this.packageName, uiWindowTree.packageName) && this.active == uiWindowTree.active && this.focused == uiWindowTree.focused && Intrinsics.areEqual(this.nodes, uiWindowTree.nodes);
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.layer)) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.packageName != null ? this.packageName.hashCode() : 0)) * 31) + Boolean.hashCode(this.active)) * 31) + Boolean.hashCode(this.focused)) * 31) + this.nodes.hashCode();
    }

    public String toString() {
        return "UiWindowTree(id=" + this.id + ", type=" + this.type + ", layer=" + this.layer + ", title=" + this.title + ", packageName=" + this.packageName + ", active=" + this.active + ", focused=" + this.focused + ", nodes=" + this.nodes + ")";
    }

    public UiWindowTree(int id, String type, int layer, String title, String packageName, boolean active, boolean focused, List<UiTreeNode> nodes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.id = id;
        this.type = type;
        this.layer = layer;
        this.title = title;
        this.packageName = packageName;
        this.active = active;
        this.focused = focused;
        this.nodes = nodes;
    }

    public final int getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public final int getLayer() {
        return this.layer;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final boolean getFocused() {
        return this.focused;
    }

    public final List<UiTreeNode> getNodes() {
        return this.nodes;
    }
}

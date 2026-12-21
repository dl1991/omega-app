package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeQuality.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/uistate/TreeCheck;", "", "quality", "Lcom/mibot/core/uistate/TreeQuality;", HelperHandoff.KEY_REASON, "", "<init>", "(Lcom/mibot/core/uistate/TreeQuality;Ljava/lang/String;)V", "getQuality", "()Lcom/mibot/core/uistate/TreeQuality;", "getReason", "()Ljava/lang/String;", "poor", "", "getPoor", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TreeCheck {
    private final TreeQuality quality;
    private final String reason;

    public static /* synthetic */ TreeCheck copy$default(TreeCheck treeCheck, TreeQuality treeQuality, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            treeQuality = treeCheck.quality;
        }
        if ((i & 2) != 0) {
            str = treeCheck.reason;
        }
        return treeCheck.copy(treeQuality, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TreeQuality getQuality() {
        return this.quality;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final TreeCheck copy(TreeQuality quality, String reason) {
        return new TreeCheck(quality, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TreeCheck)) {
            return false;
        }
        TreeCheck treeCheck = (TreeCheck) other;
        return this.quality == treeCheck.quality && Intrinsics.areEqual(this.reason, treeCheck.reason);
    }

    public int hashCode() {
        return ((this.quality == null ? 0 : this.quality.hashCode()) * 31) + (this.reason != null ? this.reason.hashCode() : 0);
    }

    public String toString() {
        return "TreeCheck(quality=" + this.quality + ", reason=" + this.reason + ")";
    }

    public TreeCheck(TreeQuality quality, String reason) {
        this.quality = quality;
        this.reason = reason;
    }

    public /* synthetic */ TreeCheck(TreeQuality treeQuality, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(treeQuality, (i & 2) != 0 ? null : str);
    }

    public final TreeQuality getQuality() {
        return this.quality;
    }

    public final String getReason() {
        return this.reason;
    }

    public final boolean getPoor() {
        return this.quality == TreeQuality.Partial || this.quality == TreeQuality.Unusable;
    }
}

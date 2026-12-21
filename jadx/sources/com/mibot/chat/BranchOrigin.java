package com.mibot.chat;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationSummary.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/mibot/chat/BranchOrigin;", "", "parentId", "", "parentTurn", "", "afterTurn", "", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/lang/String;IZJ)V", "getParentId", "()Ljava/lang/String;", "getParentTurn", "()I", "getAfterTurn", "()Z", "getAt", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BranchOrigin {
    public static final int $stable = 0;
    private final boolean afterTurn;
    private final long at;
    private final String parentId;
    private final int parentTurn;

    public static /* synthetic */ BranchOrigin copy$default(BranchOrigin branchOrigin, String str, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = branchOrigin.parentId;
        }
        if ((i2 & 2) != 0) {
            i = branchOrigin.parentTurn;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            z = branchOrigin.afterTurn;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            j = branchOrigin.at;
        }
        return branchOrigin.copy(str, i3, z2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getParentTurn() {
        return this.parentTurn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAfterTurn() {
        return this.afterTurn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    public final BranchOrigin copy(String parentId, int parentTurn, boolean afterTurn, long at) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        return new BranchOrigin(parentId, parentTurn, afterTurn, at);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BranchOrigin)) {
            return false;
        }
        BranchOrigin branchOrigin = (BranchOrigin) other;
        return Intrinsics.areEqual(this.parentId, branchOrigin.parentId) && this.parentTurn == branchOrigin.parentTurn && this.afterTurn == branchOrigin.afterTurn && this.at == branchOrigin.at;
    }

    public int hashCode() {
        return (((((this.parentId.hashCode() * 31) + Integer.hashCode(this.parentTurn)) * 31) + Boolean.hashCode(this.afterTurn)) * 31) + Long.hashCode(this.at);
    }

    public String toString() {
        return "BranchOrigin(parentId=" + this.parentId + ", parentTurn=" + this.parentTurn + ", afterTurn=" + this.afterTurn + ", at=" + this.at + ")";
    }

    public BranchOrigin(String parentId, int parentTurn, boolean afterTurn, long at) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        this.parentId = parentId;
        this.parentTurn = parentTurn;
        this.afterTurn = afterTurn;
        this.at = at;
    }

    public final boolean getAfterTurn() {
        return this.afterTurn;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final int getParentTurn() {
        return this.parentTurn;
    }
}

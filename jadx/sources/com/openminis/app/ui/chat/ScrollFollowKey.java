package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/ui/chat/ScrollFollowKey;", "", "lastIndex", "", "growth", "", "toolBlockCount", "awaiting", "", "blockSig", "<init>", "(IJIZJ)V", "getLastIndex", "()I", "getGrowth", "()J", "getToolBlockCount", "getAwaiting", "()Z", "getBlockSig", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ScrollFollowKey {
    private final boolean awaiting;
    private final long blockSig;
    private final long growth;
    private final int lastIndex;
    private final int toolBlockCount;

    public static /* synthetic */ ScrollFollowKey copy$default(ScrollFollowKey scrollFollowKey, int i, long j, int i2, boolean z, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = scrollFollowKey.lastIndex;
        }
        if ((i3 & 2) != 0) {
            j = scrollFollowKey.growth;
        }
        long j3 = j;
        if ((i3 & 4) != 0) {
            i2 = scrollFollowKey.toolBlockCount;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            z = scrollFollowKey.awaiting;
        }
        boolean z2 = z;
        if ((i3 & 16) != 0) {
            j2 = scrollFollowKey.blockSig;
        }
        return scrollFollowKey.copy(i, j3, i4, z2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLastIndex() {
        return this.lastIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getGrowth() {
        return this.growth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getToolBlockCount() {
        return this.toolBlockCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAwaiting() {
        return this.awaiting;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getBlockSig() {
        return this.blockSig;
    }

    public final ScrollFollowKey copy(int lastIndex, long growth, int toolBlockCount, boolean awaiting, long blockSig) {
        return new ScrollFollowKey(lastIndex, growth, toolBlockCount, awaiting, blockSig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollFollowKey)) {
            return false;
        }
        ScrollFollowKey scrollFollowKey = (ScrollFollowKey) other;
        return this.lastIndex == scrollFollowKey.lastIndex && this.growth == scrollFollowKey.growth && this.toolBlockCount == scrollFollowKey.toolBlockCount && this.awaiting == scrollFollowKey.awaiting && this.blockSig == scrollFollowKey.blockSig;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.lastIndex) * 31) + Long.hashCode(this.growth)) * 31) + Integer.hashCode(this.toolBlockCount)) * 31) + Boolean.hashCode(this.awaiting)) * 31) + Long.hashCode(this.blockSig);
    }

    public String toString() {
        return "ScrollFollowKey(lastIndex=" + this.lastIndex + ", growth=" + this.growth + ", toolBlockCount=" + this.toolBlockCount + ", awaiting=" + this.awaiting + ", blockSig=" + this.blockSig + ")";
    }

    public ScrollFollowKey(int lastIndex, long growth, int toolBlockCount, boolean awaiting, long blockSig) {
        this.lastIndex = lastIndex;
        this.growth = growth;
        this.toolBlockCount = toolBlockCount;
        this.awaiting = awaiting;
        this.blockSig = blockSig;
    }

    public final int getLastIndex() {
        return this.lastIndex;
    }

    public final long getGrowth() {
        return this.growth;
    }

    public final int getToolBlockCount() {
        return this.toolBlockCount;
    }

    public final boolean getAwaiting() {
        return this.awaiting;
    }

    public final long getBlockSig() {
        return this.blockSig;
    }
}

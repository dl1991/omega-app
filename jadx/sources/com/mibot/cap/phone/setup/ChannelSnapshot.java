package com.mibot.cap.phone.setup;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingNotifier.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/phone/setup/ChannelSnapshot;", "", "id", "", "importance", "", "userSet", "", "<init>", "(Ljava/lang/String;IZ)V", "getId", "()Ljava/lang/String;", "getImportance", "()I", "getUserSet", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChannelSnapshot {
    public static final int $stable = 0;
    private final String id;
    private final int importance;
    private final boolean userSet;

    public static /* synthetic */ ChannelSnapshot copy$default(ChannelSnapshot channelSnapshot, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = channelSnapshot.id;
        }
        if ((i2 & 2) != 0) {
            i = channelSnapshot.importance;
        }
        if ((i2 & 4) != 0) {
            z = channelSnapshot.userSet;
        }
        return channelSnapshot.copy(str, i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getImportance() {
        return this.importance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUserSet() {
        return this.userSet;
    }

    public final ChannelSnapshot copy(String id, int importance, boolean userSet) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ChannelSnapshot(id, importance, userSet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelSnapshot)) {
            return false;
        }
        ChannelSnapshot channelSnapshot = (ChannelSnapshot) other;
        return Intrinsics.areEqual(this.id, channelSnapshot.id) && this.importance == channelSnapshot.importance && this.userSet == channelSnapshot.userSet;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + Integer.hashCode(this.importance)) * 31) + Boolean.hashCode(this.userSet);
    }

    public String toString() {
        return "ChannelSnapshot(id=" + this.id + ", importance=" + this.importance + ", userSet=" + this.userSet + ")";
    }

    public ChannelSnapshot(String id, int importance, boolean userSet) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.importance = importance;
        this.userSet = userSet;
    }

    public final String getId() {
        return this.id;
    }

    public final int getImportance() {
        return this.importance;
    }

    public final boolean getUserSet() {
        return this.userSet;
    }
}

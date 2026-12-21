package com.openminis.app.ui.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroupsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/settings/GroupModalityMarker;", "", "kind", "", "isOutput", "", "<init>", "(Ljava/lang/String;Z)V", "getKind", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class GroupModalityMarker {
    private final boolean isOutput;
    private final String kind;

    public static /* synthetic */ GroupModalityMarker copy$default(GroupModalityMarker groupModalityMarker, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = groupModalityMarker.kind;
        }
        if ((i & 2) != 0) {
            z = groupModalityMarker.isOutput;
        }
        return groupModalityMarker.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsOutput() {
        return this.isOutput;
    }

    public final GroupModalityMarker copy(String kind, boolean isOutput) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new GroupModalityMarker(kind, isOutput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupModalityMarker)) {
            return false;
        }
        GroupModalityMarker groupModalityMarker = (GroupModalityMarker) other;
        return Intrinsics.areEqual(this.kind, groupModalityMarker.kind) && this.isOutput == groupModalityMarker.isOutput;
    }

    public int hashCode() {
        return (this.kind.hashCode() * 31) + Boolean.hashCode(this.isOutput);
    }

    public String toString() {
        return "GroupModalityMarker(kind=" + this.kind + ", isOutput=" + this.isOutput + ")";
    }

    public GroupModalityMarker(String kind, boolean isOutput) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.isOutput = isOutput;
    }

    public final String getKind() {
        return this.kind;
    }

    public final boolean isOutput() {
        return this.isOutput;
    }
}

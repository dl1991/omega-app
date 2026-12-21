package com.openminis.app.ui.settings;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StorageUsageViewModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010¨\u0006!"}, d2 = {"Lcom/openminis/app/ui/settings/SessionStorageInfo;", "", "id", "", ChatSearchUnits.TITLE, "minisSize", "", "mediaSize", "childCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJI)V", "getId", "()Ljava/lang/String;", "getTitle", "getMinisSize", "()J", "getMediaSize", "getChildCount", "()I", "totalSize", "getTotalSize", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SessionStorageInfo {
    public static final int $stable = 0;
    private final int childCount;
    private final String id;
    private final long mediaSize;
    private final long minisSize;
    private final String title;

    public static /* synthetic */ SessionStorageInfo copy$default(SessionStorageInfo sessionStorageInfo, String str, String str2, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sessionStorageInfo.id;
        }
        if ((i2 & 2) != 0) {
            str2 = sessionStorageInfo.title;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            j = sessionStorageInfo.minisSize;
        }
        long j3 = j;
        if ((i2 & 8) != 0) {
            j2 = sessionStorageInfo.mediaSize;
        }
        long j4 = j2;
        if ((i2 & 16) != 0) {
            i = sessionStorageInfo.childCount;
        }
        return sessionStorageInfo.copy(str, str3, j3, j4, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMinisSize() {
        return this.minisSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getMediaSize() {
        return this.mediaSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getChildCount() {
        return this.childCount;
    }

    public final SessionStorageInfo copy(String id, String title, long minisSize, long mediaSize, int childCount) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new SessionStorageInfo(id, title, minisSize, mediaSize, childCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionStorageInfo)) {
            return false;
        }
        SessionStorageInfo sessionStorageInfo = (SessionStorageInfo) other;
        return Intrinsics.areEqual(this.id, sessionStorageInfo.id) && Intrinsics.areEqual(this.title, sessionStorageInfo.title) && this.minisSize == sessionStorageInfo.minisSize && this.mediaSize == sessionStorageInfo.mediaSize && this.childCount == sessionStorageInfo.childCount;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + Long.hashCode(this.minisSize)) * 31) + Long.hashCode(this.mediaSize)) * 31) + Integer.hashCode(this.childCount);
    }

    public String toString() {
        return "SessionStorageInfo(id=" + this.id + ", title=" + this.title + ", minisSize=" + this.minisSize + ", mediaSize=" + this.mediaSize + ", childCount=" + this.childCount + ")";
    }

    public SessionStorageInfo(String id, String title, long minisSize, long mediaSize, int childCount) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.title = title;
        this.minisSize = minisSize;
        this.mediaSize = mediaSize;
        this.childCount = childCount;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SessionStorageInfo(String str, String str2, long j, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3;
        if ((i2 & 16) == 0) {
            i3 = i;
        } else {
            i3 = 0;
        }
        this(str, str2, j, j2, i3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getMinisSize() {
        return this.minisSize;
    }

    public final long getMediaSize() {
        return this.mediaSize;
    }

    public final int getChildCount() {
        return this.childCount;
    }

    public final long getTotalSize() {
        return this.minisSize + this.mediaSize;
    }
}

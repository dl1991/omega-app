package com.openminis.app.data.db;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDao.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/data/db/FolderMemberTitle;", "", "folderId", "", ChatSearchUnits.TITLE, "updatedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getFolderId", "()Ljava/lang/String;", "getTitle", "getUpdatedAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FolderMemberTitle {
    public static final int $stable = 0;
    private final String folderId;
    private final String title;
    private final long updatedAt;

    public static /* synthetic */ FolderMemberTitle copy$default(FolderMemberTitle folderMemberTitle, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = folderMemberTitle.folderId;
        }
        if ((i & 2) != 0) {
            str2 = folderMemberTitle.title;
        }
        if ((i & 4) != 0) {
            j = folderMemberTitle.updatedAt;
        }
        return folderMemberTitle.copy(str, str2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFolderId() {
        return this.folderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final FolderMemberTitle copy(String folderId, String title, long updatedAt) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new FolderMemberTitle(folderId, title, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolderMemberTitle)) {
            return false;
        }
        FolderMemberTitle folderMemberTitle = (FolderMemberTitle) other;
        return Intrinsics.areEqual(this.folderId, folderMemberTitle.folderId) && Intrinsics.areEqual(this.title, folderMemberTitle.title) && this.updatedAt == folderMemberTitle.updatedAt;
    }

    public int hashCode() {
        return (((this.folderId.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "FolderMemberTitle(folderId=" + this.folderId + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ")";
    }

    public FolderMemberTitle(String folderId, String title, long updatedAt) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.folderId = folderId;
        this.title = title;
        this.updatedAt = updatedAt;
    }

    public final String getFolderId() {
        return this.folderId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }
}

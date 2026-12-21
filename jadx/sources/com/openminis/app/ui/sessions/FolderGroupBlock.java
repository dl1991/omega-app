package com.openminis.app.ui.sessions;

import com.openminis.app.data.db.FolderEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\u009b\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\nHÆ\u0001J\u0013\u00108\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\bHÖ\u0001J\t\u0010;\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\u0015\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001e¨\u0006<"}, d2 = {"Lcom/openminis/app/ui/sessions/FolderGroupBlock;", "", "folder", "Lcom/openminis/app/data/db/FolderEntity;", "ids", "", "", "totalCount", "", "isCollapsed", "", "latestUpdatedAt", "", "summaryTitle", "anyPaused", "anyActive", "hiddenCount", "pagesShown", "tileMembers", "Lcom/openminis/app/ui/sessions/FolderTileMember;", "activeCategory", "anyUnread", "<init>", "(Lcom/openminis/app/data/db/FolderEntity;Ljava/util/List;IZJLjava/lang/String;ZZIILjava/util/List;Ljava/lang/String;Z)V", "getFolder", "()Lcom/openminis/app/data/db/FolderEntity;", "getIds", "()Ljava/util/List;", "getTotalCount", "()I", "()Z", "getLatestUpdatedAt", "()J", "getSummaryTitle", "()Ljava/lang/String;", "getAnyPaused", "getAnyActive", "getHiddenCount", "getPagesShown", "getTileMembers", "getActiveCategory", "getAnyUnread", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FolderGroupBlock {
    public static final int $stable = 8;
    private final String activeCategory;
    private final boolean anyActive;
    private final boolean anyPaused;
    private final boolean anyUnread;
    private final FolderEntity folder;
    private final int hiddenCount;
    private final List<String> ids;
    private final boolean isCollapsed;
    private final long latestUpdatedAt;
    private final int pagesShown;
    private final String summaryTitle;
    private final List<FolderTileMember> tileMembers;
    private final int totalCount;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FolderEntity getFolder() {
        return this.folder;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getPagesShown() {
        return this.pagesShown;
    }

    public final List<FolderTileMember> component11() {
        return this.tileMembers;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getActiveCategory() {
        return this.activeCategory;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getAnyUnread() {
        return this.anyUnread;
    }

    public final List<String> component2() {
        return this.ids;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCollapsed() {
        return this.isCollapsed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLatestUpdatedAt() {
        return this.latestUpdatedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSummaryTitle() {
        return this.summaryTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAnyPaused() {
        return this.anyPaused;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAnyActive() {
        return this.anyActive;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getHiddenCount() {
        return this.hiddenCount;
    }

    public final FolderGroupBlock copy(FolderEntity folder, List<String> ids, int totalCount, boolean isCollapsed, long latestUpdatedAt, String summaryTitle, boolean anyPaused, boolean anyActive, int hiddenCount, int pagesShown, List<FolderTileMember> tileMembers, String activeCategory, boolean anyUnread) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(tileMembers, "tileMembers");
        return new FolderGroupBlock(folder, ids, totalCount, isCollapsed, latestUpdatedAt, summaryTitle, anyPaused, anyActive, hiddenCount, pagesShown, tileMembers, activeCategory, anyUnread);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolderGroupBlock)) {
            return false;
        }
        FolderGroupBlock folderGroupBlock = (FolderGroupBlock) other;
        return Intrinsics.areEqual(this.folder, folderGroupBlock.folder) && Intrinsics.areEqual(this.ids, folderGroupBlock.ids) && this.totalCount == folderGroupBlock.totalCount && this.isCollapsed == folderGroupBlock.isCollapsed && this.latestUpdatedAt == folderGroupBlock.latestUpdatedAt && Intrinsics.areEqual(this.summaryTitle, folderGroupBlock.summaryTitle) && this.anyPaused == folderGroupBlock.anyPaused && this.anyActive == folderGroupBlock.anyActive && this.hiddenCount == folderGroupBlock.hiddenCount && this.pagesShown == folderGroupBlock.pagesShown && Intrinsics.areEqual(this.tileMembers, folderGroupBlock.tileMembers) && Intrinsics.areEqual(this.activeCategory, folderGroupBlock.activeCategory) && this.anyUnread == folderGroupBlock.anyUnread;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.folder.hashCode() * 31) + this.ids.hashCode()) * 31) + Integer.hashCode(this.totalCount)) * 31) + Boolean.hashCode(this.isCollapsed)) * 31) + Long.hashCode(this.latestUpdatedAt)) * 31) + (this.summaryTitle == null ? 0 : this.summaryTitle.hashCode())) * 31) + Boolean.hashCode(this.anyPaused)) * 31) + Boolean.hashCode(this.anyActive)) * 31) + Integer.hashCode(this.hiddenCount)) * 31) + Integer.hashCode(this.pagesShown)) * 31) + this.tileMembers.hashCode()) * 31) + (this.activeCategory != null ? this.activeCategory.hashCode() : 0)) * 31) + Boolean.hashCode(this.anyUnread);
    }

    public String toString() {
        return "FolderGroupBlock(folder=" + this.folder + ", ids=" + this.ids + ", totalCount=" + this.totalCount + ", isCollapsed=" + this.isCollapsed + ", latestUpdatedAt=" + this.latestUpdatedAt + ", summaryTitle=" + this.summaryTitle + ", anyPaused=" + this.anyPaused + ", anyActive=" + this.anyActive + ", hiddenCount=" + this.hiddenCount + ", pagesShown=" + this.pagesShown + ", tileMembers=" + this.tileMembers + ", activeCategory=" + this.activeCategory + ", anyUnread=" + this.anyUnread + ")";
    }

    public FolderGroupBlock(FolderEntity folder, List<String> ids, int totalCount, boolean isCollapsed, long latestUpdatedAt, String summaryTitle, boolean anyPaused, boolean anyActive, int hiddenCount, int pagesShown, List<FolderTileMember> tileMembers, String activeCategory, boolean anyUnread) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(tileMembers, "tileMembers");
        this.folder = folder;
        this.ids = ids;
        this.totalCount = totalCount;
        this.isCollapsed = isCollapsed;
        this.latestUpdatedAt = latestUpdatedAt;
        this.summaryTitle = summaryTitle;
        this.anyPaused = anyPaused;
        this.anyActive = anyActive;
        this.hiddenCount = hiddenCount;
        this.pagesShown = pagesShown;
        this.tileMembers = tileMembers;
        this.activeCategory = activeCategory;
        this.anyUnread = anyUnread;
    }

    public /* synthetic */ FolderGroupBlock(FolderEntity folderEntity, List list, int i, boolean z, long j, String str, boolean z2, boolean z3, int i2, int i3, List list2, String str2, boolean z4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(folderEntity, list, i, z, j, (i4 & 32) != 0 ? null : str, (i4 & 64) != 0 ? false : z2, (i4 & 128) != 0 ? false : z3, (i4 & 256) != 0 ? 0 : i2, (i4 & 512) != 0 ? 1 : i3, (i4 & 1024) != 0 ? CollectionsKt.emptyList() : list2, (i4 & 2048) != 0 ? null : str2, (i4 & 4096) != 0 ? false : z4);
    }

    public final FolderEntity getFolder() {
        return this.folder;
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final boolean isCollapsed() {
        return this.isCollapsed;
    }

    public final long getLatestUpdatedAt() {
        return this.latestUpdatedAt;
    }

    public final String getSummaryTitle() {
        return this.summaryTitle;
    }

    public final boolean getAnyPaused() {
        return this.anyPaused;
    }

    public final boolean getAnyActive() {
        return this.anyActive;
    }

    public final int getHiddenCount() {
        return this.hiddenCount;
    }

    public final int getPagesShown() {
        return this.pagesShown;
    }

    public final List<FolderTileMember> getTileMembers() {
        return this.tileMembers;
    }

    public final String getActiveCategory() {
        return this.activeCategory;
    }

    public final boolean getAnyUnread() {
        return this.anyUnread;
    }
}

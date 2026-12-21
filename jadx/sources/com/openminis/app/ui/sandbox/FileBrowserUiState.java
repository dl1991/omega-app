package com.openminis.app.ui.sandbox;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileBrowserViewModel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u009d\u0001\u00102\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0019R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001c¨\u00068"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileBrowserUiState;", "", "items", "", "Lcom/openminis/app/ui/sandbox/FileItem;", "pathComponents", "", "isLoading", "", "isEmpty", "canGoBack", "currentPath", "errorMessage", "sortKey", "Lcom/openminis/app/ui/sandbox/FileSortKey;", "sortAscending", "foldersFirst", "showHidden", "currentLinuxPath", "refusedMountPointName", "<init>", "(Ljava/util/List;Ljava/util/List;ZZZLjava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/sandbox/FileSortKey;ZZZLjava/lang/String;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "getPathComponents", "()Z", "getCanGoBack", "getCurrentPath", "()Ljava/lang/String;", "getErrorMessage", "getSortKey", "()Lcom/openminis/app/ui/sandbox/FileSortKey;", "getSortAscending", "getFoldersFirst", "getShowHidden", "getCurrentLinuxPath", "getRefusedMountPointName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileBrowserUiState {
    public static final int $stable = 8;
    private final boolean canGoBack;
    private final String currentLinuxPath;
    private final String currentPath;
    private final String errorMessage;
    private final boolean foldersFirst;
    private final boolean isEmpty;
    private final boolean isLoading;
    private final List<FileItem> items;
    private final List<String> pathComponents;
    private final String refusedMountPointName;
    private final boolean showHidden;
    private final boolean sortAscending;
    private final FileSortKey sortKey;

    public FileBrowserUiState() {
        this(null, null, false, false, false, null, null, null, false, false, false, null, null, 8191, null);
    }

    public final List<FileItem> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getFoldersFirst() {
        return this.foldersFirst;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShowHidden() {
        return this.showHidden;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCurrentLinuxPath() {
        return this.currentLinuxPath;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRefusedMountPointName() {
        return this.refusedMountPointName;
    }

    public final List<String> component2() {
        return this.pathComponents;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCurrentPath() {
        return this.currentPath;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FileSortKey getSortKey() {
        return this.sortKey;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getSortAscending() {
        return this.sortAscending;
    }

    public final FileBrowserUiState copy(List<FileItem> items, List<String> pathComponents, boolean isLoading, boolean isEmpty, boolean canGoBack, String currentPath, String errorMessage, FileSortKey sortKey, boolean sortAscending, boolean foldersFirst, boolean showHidden, String currentLinuxPath, String refusedMountPointName) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        Intrinsics.checkNotNullParameter(currentPath, "currentPath");
        Intrinsics.checkNotNullParameter(sortKey, "sortKey");
        return new FileBrowserUiState(items, pathComponents, isLoading, isEmpty, canGoBack, currentPath, errorMessage, sortKey, sortAscending, foldersFirst, showHidden, currentLinuxPath, refusedMountPointName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileBrowserUiState)) {
            return false;
        }
        FileBrowserUiState fileBrowserUiState = (FileBrowserUiState) other;
        return Intrinsics.areEqual(this.items, fileBrowserUiState.items) && Intrinsics.areEqual(this.pathComponents, fileBrowserUiState.pathComponents) && this.isLoading == fileBrowserUiState.isLoading && this.isEmpty == fileBrowserUiState.isEmpty && this.canGoBack == fileBrowserUiState.canGoBack && Intrinsics.areEqual(this.currentPath, fileBrowserUiState.currentPath) && Intrinsics.areEqual(this.errorMessage, fileBrowserUiState.errorMessage) && this.sortKey == fileBrowserUiState.sortKey && this.sortAscending == fileBrowserUiState.sortAscending && this.foldersFirst == fileBrowserUiState.foldersFirst && this.showHidden == fileBrowserUiState.showHidden && Intrinsics.areEqual(this.currentLinuxPath, fileBrowserUiState.currentLinuxPath) && Intrinsics.areEqual(this.refusedMountPointName, fileBrowserUiState.refusedMountPointName);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.items.hashCode() * 31) + this.pathComponents.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isEmpty)) * 31) + Boolean.hashCode(this.canGoBack)) * 31) + this.currentPath.hashCode()) * 31) + (this.errorMessage == null ? 0 : this.errorMessage.hashCode())) * 31) + this.sortKey.hashCode()) * 31) + Boolean.hashCode(this.sortAscending)) * 31) + Boolean.hashCode(this.foldersFirst)) * 31) + Boolean.hashCode(this.showHidden)) * 31) + (this.currentLinuxPath == null ? 0 : this.currentLinuxPath.hashCode())) * 31) + (this.refusedMountPointName != null ? this.refusedMountPointName.hashCode() : 0);
    }

    public String toString() {
        return "FileBrowserUiState(items=" + this.items + ", pathComponents=" + this.pathComponents + ", isLoading=" + this.isLoading + ", isEmpty=" + this.isEmpty + ", canGoBack=" + this.canGoBack + ", currentPath=" + this.currentPath + ", errorMessage=" + this.errorMessage + ", sortKey=" + this.sortKey + ", sortAscending=" + this.sortAscending + ", foldersFirst=" + this.foldersFirst + ", showHidden=" + this.showHidden + ", currentLinuxPath=" + this.currentLinuxPath + ", refusedMountPointName=" + this.refusedMountPointName + ")";
    }

    public FileBrowserUiState(List<FileItem> items, List<String> pathComponents, boolean isLoading, boolean isEmpty, boolean canGoBack, String currentPath, String errorMessage, FileSortKey sortKey, boolean sortAscending, boolean foldersFirst, boolean showHidden, String currentLinuxPath, String refusedMountPointName) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        Intrinsics.checkNotNullParameter(currentPath, "currentPath");
        Intrinsics.checkNotNullParameter(sortKey, "sortKey");
        this.items = items;
        this.pathComponents = pathComponents;
        this.isLoading = isLoading;
        this.isEmpty = isEmpty;
        this.canGoBack = canGoBack;
        this.currentPath = currentPath;
        this.errorMessage = errorMessage;
        this.sortKey = sortKey;
        this.sortAscending = sortAscending;
        this.foldersFirst = foldersFirst;
        this.showHidden = showHidden;
        this.currentLinuxPath = currentLinuxPath;
        this.refusedMountPointName = refusedMountPointName;
    }

    public /* synthetic */ FileBrowserUiState(List list, List list2, boolean z, boolean z2, boolean z3, String str, String str2, FileSortKey fileSortKey, boolean z4, boolean z5, boolean z6, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? "" : str, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? FileSortKey.NAME : fileSortKey, (i & 256) != 0 ? true : z4, (i & 512) == 0 ? z5 : true, (i & 1024) == 0 ? z6 : false, (i & 2048) != 0 ? null : str3, (i & 4096) == 0 ? str4 : null);
    }

    public final List<FileItem> getItems() {
        return this.items;
    }

    public final List<String> getPathComponents() {
        return this.pathComponents;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }

    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    public final String getCurrentPath() {
        return this.currentPath;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final FileSortKey getSortKey() {
        return this.sortKey;
    }

    public final boolean getSortAscending() {
        return this.sortAscending;
    }

    public final boolean getFoldersFirst() {
        return this.foldersFirst;
    }

    public final boolean getShowHidden() {
        return this.showHidden;
    }

    public final String getCurrentLinuxPath() {
        return this.currentLinuxPath;
    }

    public final String getRefusedMountPointName() {
        return this.refusedMountPointName;
    }
}

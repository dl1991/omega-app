package com.openminis.app.ui.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootfsManagementViewModel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001bJl\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/openminis/app/ui/sandbox/RootfsManagementUiState;", "", "isInstalled", "", "isProcessing", "statusMessage", "", "resultMessage", "lastOperationSuccess", "rootfsSize", "", "rootfsPath", "hasBackup", "installProgress", "", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;ZJLjava/lang/String;ZLjava/lang/Float;)V", "()Z", "getStatusMessage", "()Ljava/lang/String;", "getResultMessage", "getLastOperationSuccess", "getRootfsSize", "()J", "getRootfsPath", "getHasBackup", "getInstallProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZZLjava/lang/String;Ljava/lang/String;ZJLjava/lang/String;ZLjava/lang/Float;)Lcom/openminis/app/ui/sandbox/RootfsManagementUiState;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RootfsManagementUiState {
    public static final int $stable = 0;
    private final boolean hasBackup;
    private final Float installProgress;
    private final boolean isInstalled;
    private final boolean isProcessing;
    private final boolean lastOperationSuccess;
    private final String resultMessage;
    private final String rootfsPath;
    private final long rootfsSize;
    private final String statusMessage;

    public RootfsManagementUiState() {
        this(false, false, null, null, false, 0L, null, false, null, 511, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsInstalled() {
        return this.isInstalled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsProcessing() {
        return this.isProcessing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResultMessage() {
        return this.resultMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLastOperationSuccess() {
        return this.lastOperationSuccess;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRootfsSize() {
        return this.rootfsSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRootfsPath() {
        return this.rootfsPath;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasBackup() {
        return this.hasBackup;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Float getInstallProgress() {
        return this.installProgress;
    }

    public final RootfsManagementUiState copy(boolean isInstalled, boolean isProcessing, String statusMessage, String resultMessage, boolean lastOperationSuccess, long rootfsSize, String rootfsPath, boolean hasBackup, Float installProgress) {
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Intrinsics.checkNotNullParameter(rootfsPath, "rootfsPath");
        return new RootfsManagementUiState(isInstalled, isProcessing, statusMessage, resultMessage, lastOperationSuccess, rootfsSize, rootfsPath, hasBackup, installProgress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RootfsManagementUiState)) {
            return false;
        }
        RootfsManagementUiState rootfsManagementUiState = (RootfsManagementUiState) other;
        return this.isInstalled == rootfsManagementUiState.isInstalled && this.isProcessing == rootfsManagementUiState.isProcessing && Intrinsics.areEqual(this.statusMessage, rootfsManagementUiState.statusMessage) && Intrinsics.areEqual(this.resultMessage, rootfsManagementUiState.resultMessage) && this.lastOperationSuccess == rootfsManagementUiState.lastOperationSuccess && this.rootfsSize == rootfsManagementUiState.rootfsSize && Intrinsics.areEqual(this.rootfsPath, rootfsManagementUiState.rootfsPath) && this.hasBackup == rootfsManagementUiState.hasBackup && Intrinsics.areEqual((Object) this.installProgress, (Object) rootfsManagementUiState.installProgress);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.isInstalled) * 31) + Boolean.hashCode(this.isProcessing)) * 31) + this.statusMessage.hashCode()) * 31) + (this.resultMessage == null ? 0 : this.resultMessage.hashCode())) * 31) + Boolean.hashCode(this.lastOperationSuccess)) * 31) + Long.hashCode(this.rootfsSize)) * 31) + this.rootfsPath.hashCode()) * 31) + Boolean.hashCode(this.hasBackup)) * 31) + (this.installProgress != null ? this.installProgress.hashCode() : 0);
    }

    public String toString() {
        return "RootfsManagementUiState(isInstalled=" + this.isInstalled + ", isProcessing=" + this.isProcessing + ", statusMessage=" + this.statusMessage + ", resultMessage=" + this.resultMessage + ", lastOperationSuccess=" + this.lastOperationSuccess + ", rootfsSize=" + this.rootfsSize + ", rootfsPath=" + this.rootfsPath + ", hasBackup=" + this.hasBackup + ", installProgress=" + this.installProgress + ")";
    }

    public RootfsManagementUiState(boolean isInstalled, boolean isProcessing, String statusMessage, String resultMessage, boolean lastOperationSuccess, long rootfsSize, String rootfsPath, boolean hasBackup, Float installProgress) {
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Intrinsics.checkNotNullParameter(rootfsPath, "rootfsPath");
        this.isInstalled = isInstalled;
        this.isProcessing = isProcessing;
        this.statusMessage = statusMessage;
        this.resultMessage = resultMessage;
        this.lastOperationSuccess = lastOperationSuccess;
        this.rootfsSize = rootfsSize;
        this.rootfsPath = rootfsPath;
        this.hasBackup = hasBackup;
        this.installProgress = installProgress;
    }

    public /* synthetic */ RootfsManagementUiState(boolean z, boolean z2, String str, String str2, boolean z3, long j, String str3, boolean z4, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? 0L : j, (i & 64) == 0 ? str3 : "", (i & 128) == 0 ? z4 : false, (i & 256) == 0 ? f : null);
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }

    public final boolean isProcessing() {
        return this.isProcessing;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final String getResultMessage() {
        return this.resultMessage;
    }

    public final boolean getLastOperationSuccess() {
        return this.lastOperationSuccess;
    }

    public final long getRootfsSize() {
        return this.rootfsSize;
    }

    public final String getRootfsPath() {
        return this.rootfsPath;
    }

    public final boolean getHasBackup() {
        return this.hasBackup;
    }

    public final Float getInstallProgress() {
        return this.installProgress;
    }
}

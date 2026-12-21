package com.mibot.core.uistate;

import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¡\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\tHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001a¨\u0006>"}, d2 = {"Lcom/mibot/core/uistate/ScreenSnapshot;", "", "snapshotId", "", "packageName", "elements", "", "Lcom/mibot/core/uistate/UiElement;", "width", "", "height", "changedDuringRead", "", "protected", "hasWindow", WebToolKt.WEB, "Lcom/mibot/core/uistate/WebInfo;", "unreadableApp", "windows", "Lcom/mibot/core/uistate/UiWindowTree;", "opened", "Lcom/mibot/core/uistate/OpenedElsewhere;", "captureError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIZZZLcom/mibot/core/uistate/WebInfo;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/uistate/OpenedElsewhere;Ljava/lang/String;)V", "getSnapshotId", "()Ljava/lang/String;", "getPackageName", "getElements", "()Ljava/util/List;", "getWidth", "()I", "getHeight", "getChangedDuringRead", "()Z", "getProtected", "getHasWindow", "getWeb", "()Lcom/mibot/core/uistate/WebInfo;", "getUnreadableApp", "getWindows", "getOpened", "()Lcom/mibot/core/uistate/OpenedElsewhere;", "getCaptureError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenSnapshot {
    private final String captureError;
    private final boolean changedDuringRead;
    private final List<UiElement> elements;
    private final boolean hasWindow;
    private final int height;
    private final OpenedElsewhere opened;
    private final String packageName;
    private final boolean protected;
    private final String snapshotId;
    private final String unreadableApp;
    private final WebInfo web;
    private final int width;
    private final List<UiWindowTree> windows;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSnapshotId() {
        return this.snapshotId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUnreadableApp() {
        return this.unreadableApp;
    }

    public final List<UiWindowTree> component11() {
        return this.windows;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OpenedElsewhere getOpened() {
        return this.opened;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCaptureError() {
        return this.captureError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public final List<UiElement> component3() {
        return this.elements;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getChangedDuringRead() {
        return this.changedDuringRead;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getProtected() {
        return this.protected;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasWindow() {
        return this.hasWindow;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WebInfo getWeb() {
        return this.web;
    }

    public final ScreenSnapshot copy(String snapshotId, String packageName, List<UiElement> elements, int width, int height, boolean changedDuringRead, boolean z, boolean hasWindow, WebInfo web, String unreadableApp, List<UiWindowTree> windows, OpenedElsewhere opened, String captureError) {
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(windows, "windows");
        return new ScreenSnapshot(snapshotId, packageName, elements, width, height, changedDuringRead, z, hasWindow, web, unreadableApp, windows, opened, captureError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenSnapshot)) {
            return false;
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) other;
        return Intrinsics.areEqual(this.snapshotId, screenSnapshot.snapshotId) && Intrinsics.areEqual(this.packageName, screenSnapshot.packageName) && Intrinsics.areEqual(this.elements, screenSnapshot.elements) && this.width == screenSnapshot.width && this.height == screenSnapshot.height && this.changedDuringRead == screenSnapshot.changedDuringRead && this.protected == screenSnapshot.protected && this.hasWindow == screenSnapshot.hasWindow && Intrinsics.areEqual(this.web, screenSnapshot.web) && Intrinsics.areEqual(this.unreadableApp, screenSnapshot.unreadableApp) && Intrinsics.areEqual(this.windows, screenSnapshot.windows) && Intrinsics.areEqual(this.opened, screenSnapshot.opened) && Intrinsics.areEqual(this.captureError, screenSnapshot.captureError);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.snapshotId.hashCode() * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + this.elements.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Boolean.hashCode(this.changedDuringRead)) * 31) + Boolean.hashCode(this.protected)) * 31) + Boolean.hashCode(this.hasWindow)) * 31) + (this.web == null ? 0 : this.web.hashCode())) * 31) + (this.unreadableApp == null ? 0 : this.unreadableApp.hashCode())) * 31) + this.windows.hashCode()) * 31) + (this.opened == null ? 0 : this.opened.hashCode())) * 31) + (this.captureError != null ? this.captureError.hashCode() : 0);
    }

    public String toString() {
        return "ScreenSnapshot(snapshotId=" + this.snapshotId + ", packageName=" + this.packageName + ", elements=" + this.elements + ", width=" + this.width + ", height=" + this.height + ", changedDuringRead=" + this.changedDuringRead + ", protected=" + this.protected + ", hasWindow=" + this.hasWindow + ", web=" + this.web + ", unreadableApp=" + this.unreadableApp + ", windows=" + this.windows + ", opened=" + this.opened + ", captureError=" + this.captureError + ")";
    }

    public ScreenSnapshot(String snapshotId, String packageName, List<UiElement> elements, int width, int height, boolean changedDuringRead, boolean z, boolean hasWindow, WebInfo web, String unreadableApp, List<UiWindowTree> windows, OpenedElsewhere opened, String captureError) {
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(windows, "windows");
        this.snapshotId = snapshotId;
        this.packageName = packageName;
        this.elements = elements;
        this.width = width;
        this.height = height;
        this.changedDuringRead = changedDuringRead;
        this.protected = z;
        this.hasWindow = hasWindow;
        this.web = web;
        this.unreadableApp = unreadableApp;
        this.windows = windows;
        this.opened = opened;
        this.captureError = captureError;
    }

    public /* synthetic */ ScreenSnapshot(String str, String str2, List list, int i, int i2, boolean z, boolean z2, boolean z3, WebInfo webInfo, String str3, List list2, OpenedElsewhere openedElsewhere, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, i, i2, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? false : z2, (i3 & 128) != 0 ? true : z3, (i3 & 256) != 0 ? null : webInfo, (i3 & 512) != 0 ? null : str3, (i3 & 1024) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 2048) != 0 ? null : openedElsewhere, (i3 & 4096) != 0 ? null : str4);
    }

    public final String getSnapshotId() {
        return this.snapshotId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List<UiElement> getElements() {
        return this.elements;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getChangedDuringRead() {
        return this.changedDuringRead;
    }

    public final boolean getProtected() {
        return this.protected;
    }

    public final boolean getHasWindow() {
        return this.hasWindow;
    }

    public final WebInfo getWeb() {
        return this.web;
    }

    public final String getUnreadableApp() {
        return this.unreadableApp;
    }

    public final List<UiWindowTree> getWindows() {
        return this.windows;
    }

    public final OpenedElsewhere getOpened() {
        return this.opened;
    }

    public final String getCaptureError() {
        return this.captureError;
    }
}

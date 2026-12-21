package com.mibot.core.cap.web;

import androidx.navigation.compose.DialogNavigator;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.PageDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0080\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0007HÖ\u0001J\t\u00108\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00069"}, d2 = {"Lcom/mibot/core/cap/web/NavResult;", "", "tab", "Lcom/mibot/core/cap/web/TabInfo;", "loaded", "", "httpStatus", "", "newTab", "externalLink", "Lcom/mibot/core/cap/web/ExternalLink;", "settled", "netError", "", "upgradedFrom", "download", "Lcom/mibot/core/cap/web/DownloadInfo;", DialogNavigator.NAME, "Lcom/mibot/core/uistate/PageDialog;", "<init>", "(Lcom/mibot/core/cap/web/TabInfo;ZLjava/lang/Integer;ZLcom/mibot/core/cap/web/ExternalLink;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/cap/web/DownloadInfo;Lcom/mibot/core/uistate/PageDialog;)V", "getTab", "()Lcom/mibot/core/cap/web/TabInfo;", "getLoaded", "()Z", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNewTab", "getExternalLink", "()Lcom/mibot/core/cap/web/ExternalLink;", "getSettled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNetError", "()Ljava/lang/String;", "getUpgradedFrom", "getDownload", "()Lcom/mibot/core/cap/web/DownloadInfo;", "getDialog", "()Lcom/mibot/core/uistate/PageDialog;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/mibot/core/cap/web/TabInfo;ZLjava/lang/Integer;ZLcom/mibot/core/cap/web/ExternalLink;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/cap/web/DownloadInfo;Lcom/mibot/core/uistate/PageDialog;)Lcom/mibot/core/cap/web/NavResult;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NavResult {
    private final PageDialog dialog;
    private final DownloadInfo download;
    private final ExternalLink externalLink;
    private final Integer httpStatus;
    private final boolean loaded;
    private final String netError;
    private final boolean newTab;
    private final Boolean settled;
    private final TabInfo tab;
    private final String upgradedFrom;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TabInfo getTab() {
        return this.tab;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PageDialog getDialog() {
        return this.dialog;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLoaded() {
        return this.loaded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNewTab() {
        return this.newTab;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ExternalLink getExternalLink() {
        return this.externalLink;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getSettled() {
        return this.settled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNetError() {
        return this.netError;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUpgradedFrom() {
        return this.upgradedFrom;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DownloadInfo getDownload() {
        return this.download;
    }

    public final NavResult copy(TabInfo tab, boolean loaded, Integer httpStatus, boolean newTab, ExternalLink externalLink, Boolean settled, String netError, String upgradedFrom, DownloadInfo download, PageDialog dialog) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        return new NavResult(tab, loaded, httpStatus, newTab, externalLink, settled, netError, upgradedFrom, download, dialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavResult)) {
            return false;
        }
        NavResult navResult = (NavResult) other;
        return Intrinsics.areEqual(this.tab, navResult.tab) && this.loaded == navResult.loaded && Intrinsics.areEqual(this.httpStatus, navResult.httpStatus) && this.newTab == navResult.newTab && Intrinsics.areEqual(this.externalLink, navResult.externalLink) && Intrinsics.areEqual(this.settled, navResult.settled) && Intrinsics.areEqual(this.netError, navResult.netError) && Intrinsics.areEqual(this.upgradedFrom, navResult.upgradedFrom) && Intrinsics.areEqual(this.download, navResult.download) && Intrinsics.areEqual(this.dialog, navResult.dialog);
    }

    public int hashCode() {
        return (((((((((((((((((this.tab.hashCode() * 31) + Boolean.hashCode(this.loaded)) * 31) + (this.httpStatus == null ? 0 : this.httpStatus.hashCode())) * 31) + Boolean.hashCode(this.newTab)) * 31) + (this.externalLink == null ? 0 : this.externalLink.hashCode())) * 31) + (this.settled == null ? 0 : this.settled.hashCode())) * 31) + (this.netError == null ? 0 : this.netError.hashCode())) * 31) + (this.upgradedFrom == null ? 0 : this.upgradedFrom.hashCode())) * 31) + (this.download == null ? 0 : this.download.hashCode())) * 31) + (this.dialog != null ? this.dialog.hashCode() : 0);
    }

    public String toString() {
        return "NavResult(tab=" + this.tab + ", loaded=" + this.loaded + ", httpStatus=" + this.httpStatus + ", newTab=" + this.newTab + ", externalLink=" + this.externalLink + ", settled=" + this.settled + ", netError=" + this.netError + ", upgradedFrom=" + this.upgradedFrom + ", download=" + this.download + ", dialog=" + this.dialog + ")";
    }

    public NavResult(TabInfo tab, boolean loaded, Integer httpStatus, boolean newTab, ExternalLink externalLink, Boolean settled, String netError, String upgradedFrom, DownloadInfo download, PageDialog dialog) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tab = tab;
        this.loaded = loaded;
        this.httpStatus = httpStatus;
        this.newTab = newTab;
        this.externalLink = externalLink;
        this.settled = settled;
        this.netError = netError;
        this.upgradedFrom = upgradedFrom;
        this.download = download;
        this.dialog = dialog;
    }

    public /* synthetic */ NavResult(TabInfo tabInfo, boolean z, Integer num, boolean z2, ExternalLink externalLink, Boolean bool, String str, String str2, DownloadInfo downloadInfo, PageDialog pageDialog, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(tabInfo, z, num, z2, externalLink, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : str, (i & 128) != 0 ? null : str2, (i & 256) != 0 ? null : downloadInfo, (i & 512) != 0 ? null : pageDialog);
    }

    public final TabInfo getTab() {
        return this.tab;
    }

    public final boolean getLoaded() {
        return this.loaded;
    }

    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    public final boolean getNewTab() {
        return this.newTab;
    }

    public final ExternalLink getExternalLink() {
        return this.externalLink;
    }

    public final Boolean getSettled() {
        return this.settled;
    }

    public final String getNetError() {
        return this.netError;
    }

    public final String getUpgradedFrom() {
        return this.upgradedFrom;
    }

    public final DownloadInfo getDownload() {
        return this.download;
    }

    public final PageDialog getDialog() {
        return this.dialog;
    }
}

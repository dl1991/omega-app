package com.mibot.core.uistate;

import androidx.navigation.compose.DialogNavigator;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageInfo.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003JX\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/mibot/core/uistate/WebInfo;", "", ImagesContract.URL, "", ChatSearchUnits.TITLE, "tabId", "httpStatus", "", "truncated", "", "omitted", DialogNavigator.NAME, "Lcom/mibot/core/uistate/PageDialog;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZILcom/mibot/core/uistate/PageDialog;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getTabId", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTruncated", "()Z", "getOmitted", "()I", "getDialog", "()Lcom/mibot/core/uistate/PageDialog;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZILcom/mibot/core/uistate/PageDialog;)Lcom/mibot/core/uistate/WebInfo;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebInfo {
    private final PageDialog dialog;
    private final Integer httpStatus;
    private final int omitted;
    private final String tabId;
    private final String title;
    private final boolean truncated;
    private final String url;

    public static /* synthetic */ WebInfo copy$default(WebInfo webInfo, String str, String str2, String str3, Integer num, boolean z, int i, PageDialog pageDialog, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = webInfo.url;
        }
        if ((i2 & 2) != 0) {
            str2 = webInfo.title;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = webInfo.tabId;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            num = webInfo.httpStatus;
        }
        Integer num2 = num;
        if ((i2 & 16) != 0) {
            z = webInfo.truncated;
        }
        boolean z2 = z;
        if ((i2 & 32) != 0) {
            i = webInfo.omitted;
        }
        int i3 = i;
        if ((i2 & 64) != 0) {
            pageDialog = webInfo.dialog;
        }
        return webInfo.copy(str, str4, str5, num2, z2, i3, pageDialog);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTabId() {
        return this.tabId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getOmitted() {
        return this.omitted;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PageDialog getDialog() {
        return this.dialog;
    }

    public final WebInfo copy(String url, String title, String tabId, Integer httpStatus, boolean truncated, int omitted, PageDialog dialog) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return new WebInfo(url, title, tabId, httpStatus, truncated, omitted, dialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebInfo)) {
            return false;
        }
        WebInfo webInfo = (WebInfo) other;
        return Intrinsics.areEqual(this.url, webInfo.url) && Intrinsics.areEqual(this.title, webInfo.title) && Intrinsics.areEqual(this.tabId, webInfo.tabId) && Intrinsics.areEqual(this.httpStatus, webInfo.httpStatus) && this.truncated == webInfo.truncated && this.omitted == webInfo.omitted && Intrinsics.areEqual(this.dialog, webInfo.dialog);
    }

    public int hashCode() {
        return (((((((((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.tabId.hashCode()) * 31) + (this.httpStatus == null ? 0 : this.httpStatus.hashCode())) * 31) + Boolean.hashCode(this.truncated)) * 31) + Integer.hashCode(this.omitted)) * 31) + (this.dialog != null ? this.dialog.hashCode() : 0);
    }

    public String toString() {
        return "WebInfo(url=" + this.url + ", title=" + this.title + ", tabId=" + this.tabId + ", httpStatus=" + this.httpStatus + ", truncated=" + this.truncated + ", omitted=" + this.omitted + ", dialog=" + this.dialog + ")";
    }

    public WebInfo(String url, String title, String tabId, Integer httpStatus, boolean truncated, int omitted, PageDialog dialog) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.url = url;
        this.title = title;
        this.tabId = tabId;
        this.httpStatus = httpStatus;
        this.truncated = truncated;
        this.omitted = omitted;
        this.dialog = dialog;
    }

    public /* synthetic */ WebInfo(String str, String str2, String str3, Integer num, boolean z, int i, PageDialog pageDialog, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, num, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : pageDialog);
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    public final int getOmitted() {
        return this.omitted;
    }

    public final PageDialog getDialog() {
        return this.dialog;
    }
}

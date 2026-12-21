package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/mibot/core/cap/web/KeepOpenResult;", "", "keep", "", "tabId", "", ImagesContract.URL, ChatSearchUnits.TITLE, "host", "hours", "", "replaces", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getKeep", "()Z", "getTabId", "()Ljava/lang/String;", "getUrl", "getTitle", "getHost", "getHours", "()I", "getReplaces", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KeepOpenResult {
    private final String host;
    private final int hours;
    private final boolean keep;
    private final String replaces;
    private final String tabId;
    private final String title;
    private final String url;

    public static /* synthetic */ KeepOpenResult copy$default(KeepOpenResult keepOpenResult, boolean z, String str, String str2, String str3, String str4, int i, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = keepOpenResult.keep;
        }
        if ((i2 & 2) != 0) {
            str = keepOpenResult.tabId;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = keepOpenResult.url;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = keepOpenResult.title;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            str4 = keepOpenResult.host;
        }
        String str9 = str4;
        if ((i2 & 32) != 0) {
            i = keepOpenResult.hours;
        }
        int i3 = i;
        if ((i2 & 64) != 0) {
            str5 = keepOpenResult.replaces;
        }
        return keepOpenResult.copy(z, str6, str7, str8, str9, i3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getKeep() {
        return this.keep;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTabId() {
        return this.tabId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReplaces() {
        return this.replaces;
    }

    public final KeepOpenResult copy(boolean keep, String tabId, String url, String title, String host, int hours, String replaces) {
        return new KeepOpenResult(keep, tabId, url, title, host, hours, replaces);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeepOpenResult)) {
            return false;
        }
        KeepOpenResult keepOpenResult = (KeepOpenResult) other;
        return this.keep == keepOpenResult.keep && Intrinsics.areEqual(this.tabId, keepOpenResult.tabId) && Intrinsics.areEqual(this.url, keepOpenResult.url) && Intrinsics.areEqual(this.title, keepOpenResult.title) && Intrinsics.areEqual(this.host, keepOpenResult.host) && this.hours == keepOpenResult.hours && Intrinsics.areEqual(this.replaces, keepOpenResult.replaces);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.keep) * 31) + (this.tabId == null ? 0 : this.tabId.hashCode())) * 31) + (this.url == null ? 0 : this.url.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.host == null ? 0 : this.host.hashCode())) * 31) + Integer.hashCode(this.hours)) * 31) + (this.replaces != null ? this.replaces.hashCode() : 0);
    }

    public String toString() {
        return "KeepOpenResult(keep=" + this.keep + ", tabId=" + this.tabId + ", url=" + this.url + ", title=" + this.title + ", host=" + this.host + ", hours=" + this.hours + ", replaces=" + this.replaces + ")";
    }

    public KeepOpenResult(boolean keep, String tabId, String url, String title, String host, int hours, String replaces) {
        this.keep = keep;
        this.tabId = tabId;
        this.url = url;
        this.title = title;
        this.host = host;
        this.hours = hours;
        this.replaces = replaces;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeepOpenResult(boolean z, String str, String str2, String str3, String str4, int i, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i2 & 64) == 0) {
            str6 = str5;
        } else {
            str6 = null;
        }
        this(z, str, str2, str3, str4, i, str6);
    }

    public final boolean getKeep() {
        return this.keep;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getHours() {
        return this.hours;
    }

    public final String getReplaces() {
        return this.replaces;
    }
}

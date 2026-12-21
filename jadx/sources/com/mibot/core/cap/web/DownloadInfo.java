package com.mibot.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/cap/web/DownloadInfo;", "", "file", "", "bytes", "", "mime", NotificationCompat.CATEGORY_STATUS, "error", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFile", "()Ljava/lang/String;", "getBytes", "()J", "getMime", "getStatus", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DownloadInfo {
    private final long bytes;
    private final String error;
    private final String file;
    private final String mime;
    private final String status;

    public static /* synthetic */ DownloadInfo copy$default(DownloadInfo downloadInfo, String str, long j, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = downloadInfo.file;
        }
        if ((i & 2) != 0) {
            j = downloadInfo.bytes;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str2 = downloadInfo.mime;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = downloadInfo.status;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = downloadInfo.error;
        }
        return downloadInfo.copy(str, j2, str5, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBytes() {
        return this.bytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final DownloadInfo copy(String file, long bytes, String mime, String status, String error) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(status, "status");
        return new DownloadInfo(file, bytes, mime, status, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadInfo)) {
            return false;
        }
        DownloadInfo downloadInfo = (DownloadInfo) other;
        return Intrinsics.areEqual(this.file, downloadInfo.file) && this.bytes == downloadInfo.bytes && Intrinsics.areEqual(this.mime, downloadInfo.mime) && Intrinsics.areEqual(this.status, downloadInfo.status) && Intrinsics.areEqual(this.error, downloadInfo.error);
    }

    public int hashCode() {
        return (((((((this.file.hashCode() * 31) + Long.hashCode(this.bytes)) * 31) + (this.mime == null ? 0 : this.mime.hashCode())) * 31) + this.status.hashCode()) * 31) + (this.error != null ? this.error.hashCode() : 0);
    }

    public String toString() {
        return "DownloadInfo(file=" + this.file + ", bytes=" + this.bytes + ", mime=" + this.mime + ", status=" + this.status + ", error=" + this.error + ")";
    }

    public DownloadInfo(String file, long bytes, String mime, String status, String error) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(status, "status");
        this.file = file;
        this.bytes = bytes;
        this.mime = mime;
        this.status = status;
        this.error = error;
    }

    public final long getBytes() {
        return this.bytes;
    }

    public final String getError() {
        return this.error;
    }

    public final String getFile() {
        return this.file;
    }

    public final String getMime() {
        return this.mime;
    }

    public final String getStatus() {
        return this.status;
    }
}

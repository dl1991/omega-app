package com.mibot.core.remote;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTaskService.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/remote/RemoteCancellation;", "", "taskId", "", HelperHandoff.KEY_ACCEPTED, "", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getAccepted", "()Z", "getStatus", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteCancellation {
    private final boolean accepted;
    private final String status;
    private final String taskId;

    public static /* synthetic */ RemoteCancellation copy$default(RemoteCancellation remoteCancellation, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteCancellation.taskId;
        }
        if ((i & 2) != 0) {
            z = remoteCancellation.accepted;
        }
        if ((i & 4) != 0) {
            str2 = remoteCancellation.status;
        }
        return remoteCancellation.copy(str, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAccepted() {
        return this.accepted;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final RemoteCancellation copy(String taskId, boolean accepted, String status) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return new RemoteCancellation(taskId, accepted, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteCancellation)) {
            return false;
        }
        RemoteCancellation remoteCancellation = (RemoteCancellation) other;
        return Intrinsics.areEqual(this.taskId, remoteCancellation.taskId) && this.accepted == remoteCancellation.accepted && Intrinsics.areEqual(this.status, remoteCancellation.status);
    }

    public int hashCode() {
        return (((this.taskId.hashCode() * 31) + Boolean.hashCode(this.accepted)) * 31) + (this.status == null ? 0 : this.status.hashCode());
    }

    public String toString() {
        return "RemoteCancellation(taskId=" + this.taskId + ", accepted=" + this.accepted + ", status=" + this.status + ")";
    }

    public RemoteCancellation(String taskId, boolean accepted, String status) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.taskId = taskId;
        this.accepted = accepted;
        this.status = status;
    }

    public /* synthetic */ RemoteCancellation(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? null : str2);
    }

    public final boolean getAccepted() {
        return this.accepted;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTaskId() {
        return this.taskId;
    }
}

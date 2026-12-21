package com.mibot.core.remote;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTaskService.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/remote/RemoteSteerReceipt;", "", "taskId", "", "messageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getMessageId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteSteerReceipt {
    private final String messageId;
    private final String taskId;

    public static /* synthetic */ RemoteSteerReceipt copy$default(RemoteSteerReceipt remoteSteerReceipt, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteSteerReceipt.taskId;
        }
        if ((i & 2) != 0) {
            str2 = remoteSteerReceipt.messageId;
        }
        return remoteSteerReceipt.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    public final RemoteSteerReceipt copy(String taskId, String messageId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        return new RemoteSteerReceipt(taskId, messageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteSteerReceipt)) {
            return false;
        }
        RemoteSteerReceipt remoteSteerReceipt = (RemoteSteerReceipt) other;
        return Intrinsics.areEqual(this.taskId, remoteSteerReceipt.taskId) && Intrinsics.areEqual(this.messageId, remoteSteerReceipt.messageId);
    }

    public int hashCode() {
        return (this.taskId.hashCode() * 31) + this.messageId.hashCode();
    }

    public String toString() {
        return "RemoteSteerReceipt(taskId=" + this.taskId + ", messageId=" + this.messageId + ")";
    }

    public RemoteSteerReceipt(String taskId, String messageId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.taskId = taskId;
        this.messageId = messageId;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getTaskId() {
        return this.taskId;
    }
}

package com.mibot.cap.sandbox;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxUsage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/mibot/cap/sandbox/WorkspaceUsage;", "", "dirName", "", "conversationId", ChatSearchUnits.TITLE, "bytes", "", "busy", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "getDirName", "()Ljava/lang/String;", "getConversationId", "getTitle", "getBytes", "()J", "getBusy", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WorkspaceUsage {
    public static final int $stable = 0;
    private final boolean busy;
    private final long bytes;
    private final String conversationId;
    private final String dirName;
    private final String title;

    public static /* synthetic */ WorkspaceUsage copy$default(WorkspaceUsage workspaceUsage, String str, String str2, String str3, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workspaceUsage.dirName;
        }
        if ((i & 2) != 0) {
            str2 = workspaceUsage.conversationId;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = workspaceUsage.title;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = workspaceUsage.bytes;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            z = workspaceUsage.busy;
        }
        return workspaceUsage.copy(str, str4, str5, j2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDirName() {
        return this.dirName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getBytes() {
        return this.bytes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getBusy() {
        return this.busy;
    }

    public final WorkspaceUsage copy(String dirName, String conversationId, String title, long bytes, boolean busy) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        return new WorkspaceUsage(dirName, conversationId, title, bytes, busy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkspaceUsage)) {
            return false;
        }
        WorkspaceUsage workspaceUsage = (WorkspaceUsage) other;
        return Intrinsics.areEqual(this.dirName, workspaceUsage.dirName) && Intrinsics.areEqual(this.conversationId, workspaceUsage.conversationId) && Intrinsics.areEqual(this.title, workspaceUsage.title) && this.bytes == workspaceUsage.bytes && this.busy == workspaceUsage.busy;
    }

    public int hashCode() {
        return (((((((this.dirName.hashCode() * 31) + (this.conversationId == null ? 0 : this.conversationId.hashCode())) * 31) + (this.title != null ? this.title.hashCode() : 0)) * 31) + Long.hashCode(this.bytes)) * 31) + Boolean.hashCode(this.busy);
    }

    public String toString() {
        return "WorkspaceUsage(dirName=" + this.dirName + ", conversationId=" + this.conversationId + ", title=" + this.title + ", bytes=" + this.bytes + ", busy=" + this.busy + ")";
    }

    public WorkspaceUsage(String dirName, String conversationId, String title, long bytes, boolean busy) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        this.dirName = dirName;
        this.conversationId = conversationId;
        this.title = title;
        this.bytes = bytes;
        this.busy = busy;
    }

    public final boolean getBusy() {
        return this.busy;
    }

    public final long getBytes() {
        return this.bytes;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getDirName() {
        return this.dirName;
    }

    public final String getTitle() {
        return this.title;
    }
}

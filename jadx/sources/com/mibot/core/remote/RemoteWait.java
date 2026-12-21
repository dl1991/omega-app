package com.mibot.core.remote;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTaskService.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/remote/RemoteWait;", "", MainScreenWatch.KEY_TASK, "Lcom/mibot/core/remote/RemoteTask;", "changed", "", "<init>", "(Lcom/mibot/core/remote/RemoteTask;Z)V", "getTask", "()Lcom/mibot/core/remote/RemoteTask;", "getChanged", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteWait {
    private final boolean changed;
    private final RemoteTask task;

    public static /* synthetic */ RemoteWait copy$default(RemoteWait remoteWait, RemoteTask remoteTask, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            remoteTask = remoteWait.task;
        }
        if ((i & 2) != 0) {
            z = remoteWait.changed;
        }
        return remoteWait.copy(remoteTask, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RemoteTask getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getChanged() {
        return this.changed;
    }

    public final RemoteWait copy(RemoteTask task, boolean changed) {
        Intrinsics.checkNotNullParameter(task, "task");
        return new RemoteWait(task, changed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteWait)) {
            return false;
        }
        RemoteWait remoteWait = (RemoteWait) other;
        return Intrinsics.areEqual(this.task, remoteWait.task) && this.changed == remoteWait.changed;
    }

    public int hashCode() {
        return (this.task.hashCode() * 31) + Boolean.hashCode(this.changed);
    }

    public String toString() {
        return "RemoteWait(task=" + this.task + ", changed=" + this.changed + ")";
    }

    public RemoteWait(RemoteTask task, boolean changed) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.task = task;
        this.changed = changed;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    public final RemoteTask getTask() {
        return this.task;
    }
}

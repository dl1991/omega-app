package com.mibot.core.remote;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTasks.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskPage;", "", "tasks", "", "Lcom/mibot/core/remote/RemoteTask;", "nextBefore", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getTasks", "()Ljava/util/List;", "getNextBefore", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteTaskPage {
    private final String nextBefore;
    private final List<RemoteTask> tasks;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteTaskPage copy$default(RemoteTaskPage remoteTaskPage, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = remoteTaskPage.tasks;
        }
        if ((i & 2) != 0) {
            str = remoteTaskPage.nextBefore;
        }
        return remoteTaskPage.copy(list, str);
    }

    public final List<RemoteTask> component1() {
        return this.tasks;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNextBefore() {
        return this.nextBefore;
    }

    public final RemoteTaskPage copy(List<RemoteTask> tasks, String nextBefore) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        return new RemoteTaskPage(tasks, nextBefore);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteTaskPage)) {
            return false;
        }
        RemoteTaskPage remoteTaskPage = (RemoteTaskPage) other;
        return Intrinsics.areEqual(this.tasks, remoteTaskPage.tasks) && Intrinsics.areEqual(this.nextBefore, remoteTaskPage.nextBefore);
    }

    public int hashCode() {
        return (this.tasks.hashCode() * 31) + (this.nextBefore == null ? 0 : this.nextBefore.hashCode());
    }

    public String toString() {
        return "RemoteTaskPage(tasks=" + this.tasks + ", nextBefore=" + this.nextBefore + ")";
    }

    public RemoteTaskPage(List<RemoteTask> tasks, String nextBefore) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.tasks = tasks;
        this.nextBefore = nextBefore;
    }

    public /* synthetic */ RemoteTaskPage(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str);
    }

    public final String getNextBefore() {
        return this.nextBefore;
    }

    public final List<RemoteTask> getTasks() {
        return this.tasks;
    }
}

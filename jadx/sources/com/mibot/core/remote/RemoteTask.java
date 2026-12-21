package com.mibot.core.remote;

import com.mibot.core.agent.TaskState;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTasks.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u00060"}, d2 = {"Lcom/mibot/core/remote/RemoteTask;", "", "id", "", "conversation", "goal", "createdAtMs", "", "state", "Lcom/mibot/core/agent/TaskState;", "steers", "", "Lcom/mibot/core/remote/RemoteSteer;", "runId", "files", "Lcom/mibot/core/remote/TaskFile;", "owner", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/mibot/core/agent/TaskState;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getConversation", "getGoal", "getCreatedAtMs", "()J", "getState", "()Lcom/mibot/core/agent/TaskState;", "getSteers", "()Ljava/util/List;", "getRunId", "getFiles", "getOwner", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteTask {
    private final String conversation;
    private final long createdAtMs;
    private final List<TaskFile> files;
    private final String goal;
    private final String id;
    private final String owner;
    private final String runId;
    private final TaskState state;
    private final List<RemoteSteer> steers;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversation() {
        return this.conversation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAtMs() {
        return this.createdAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TaskState getState() {
        return this.state;
    }

    public final List<RemoteSteer> component6() {
        return this.steers;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    public final List<TaskFile> component8() {
        return this.files;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    public final RemoteTask copy(String id, String conversation, String goal, long createdAtMs, TaskState state, List<RemoteSteer> steers, String runId, List<TaskFile> files, String owner) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(files, "files");
        return new RemoteTask(id, conversation, goal, createdAtMs, state, steers, runId, files, owner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteTask)) {
            return false;
        }
        RemoteTask remoteTask = (RemoteTask) other;
        return Intrinsics.areEqual(this.id, remoteTask.id) && Intrinsics.areEqual(this.conversation, remoteTask.conversation) && Intrinsics.areEqual(this.goal, remoteTask.goal) && this.createdAtMs == remoteTask.createdAtMs && Intrinsics.areEqual(this.state, remoteTask.state) && Intrinsics.areEqual(this.steers, remoteTask.steers) && Intrinsics.areEqual(this.runId, remoteTask.runId) && Intrinsics.areEqual(this.files, remoteTask.files) && Intrinsics.areEqual(this.owner, remoteTask.owner);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.conversation.hashCode()) * 31) + this.goal.hashCode()) * 31) + Long.hashCode(this.createdAtMs)) * 31) + (this.state == null ? 0 : this.state.hashCode())) * 31) + this.steers.hashCode()) * 31) + (this.runId == null ? 0 : this.runId.hashCode())) * 31) + this.files.hashCode()) * 31) + (this.owner != null ? this.owner.hashCode() : 0);
    }

    public String toString() {
        return "RemoteTask(id=" + this.id + ", conversation=" + this.conversation + ", goal=" + this.goal + ", createdAtMs=" + this.createdAtMs + ", state=" + this.state + ", steers=" + this.steers + ", runId=" + this.runId + ", files=" + this.files + ", owner=" + this.owner + ")";
    }

    public RemoteTask(String id, String conversation, String goal, long createdAtMs, TaskState state, List<RemoteSteer> steers, String runId, List<TaskFile> files, String owner) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(files, "files");
        this.id = id;
        this.conversation = conversation;
        this.goal = goal;
        this.createdAtMs = createdAtMs;
        this.state = state;
        this.steers = steers;
        this.runId = runId;
        this.files = files;
        this.owner = owner;
    }

    public /* synthetic */ RemoteTask(String str, String str2, String str3, long j, TaskState taskState, List list, String str4, List list2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, taskState, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? CollectionsKt.emptyList() : list2, (i & 256) != 0 ? null : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getConversation() {
        return this.conversation;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final long getCreatedAtMs() {
        return this.createdAtMs;
    }

    public final TaskState getState() {
        return this.state;
    }

    public final List<RemoteSteer> getSteers() {
        return this.steers;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final List<TaskFile> getFiles() {
        return this.files;
    }

    public final String getOwner() {
        return this.owner;
    }
}

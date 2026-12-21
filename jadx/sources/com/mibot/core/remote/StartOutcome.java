package com.mibot.core.remote;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTasks.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/remote/StartOutcome;", "", "Started", "Refused", "Lcom/mibot/core/remote/StartOutcome$Refused;", "Lcom/mibot/core/remote/StartOutcome$Started;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StartOutcome {

    /* JADX INFO: compiled from: RemoteTasks.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/remote/StartOutcome$Started;", "Lcom/mibot/core/remote/StartOutcome;", MainScreenWatch.KEY_TASK, "Lcom/mibot/core/remote/RemoteTask;", "<init>", "(Lcom/mibot/core/remote/RemoteTask;)V", "getTask", "()Lcom/mibot/core/remote/RemoteTask;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Started implements StartOutcome {
        private final RemoteTask task;

        public static /* synthetic */ Started copy$default(Started started, RemoteTask remoteTask, int i, Object obj) {
            if ((i & 1) != 0) {
                remoteTask = started.task;
            }
            return started.copy(remoteTask);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RemoteTask getTask() {
            return this.task;
        }

        public final Started copy(RemoteTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return new Started(task);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Started) && Intrinsics.areEqual(this.task, ((Started) other).task);
        }

        public int hashCode() {
            return this.task.hashCode();
        }

        public String toString() {
            return "Started(task=" + this.task + ")";
        }

        public Started(RemoteTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            this.task = task;
        }

        public final RemoteTask getTask() {
            return this.task;
        }
    }

    /* JADX INFO: compiled from: RemoteTasks.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/remote/StartOutcome$Refused;", "Lcom/mibot/core/remote/StartOutcome;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Refused implements StartOutcome {
        private final String message;

        public static /* synthetic */ Refused copy$default(Refused refused, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = refused.message;
            }
            return refused.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Refused copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Refused(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Refused) && Intrinsics.areEqual(this.message, ((Refused) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Refused(message=" + this.message + ")";
        }

        public Refused(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }
    }
}

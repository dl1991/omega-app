package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskState.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/agent/RunProgress;", "", "Replay", "Batch", "Task", "WaitingForApp", "Lcom/mibot/core/agent/RunProgress$Batch;", "Lcom/mibot/core/agent/RunProgress$Replay;", "Lcom/mibot/core/agent/RunProgress$Task;", "Lcom/mibot/core/agent/RunProgress$WaitingForApp;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunProgress {

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/agent/RunProgress$Replay;", "Lcom/mibot/core/agent/RunProgress;", "step", "", "total", "<init>", "(II)V", "getStep", "()I", "getTotal", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Replay implements RunProgress {
        private final int step;
        private final int total;

        public static /* synthetic */ Replay copy$default(Replay replay, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = replay.step;
            }
            if ((i3 & 2) != 0) {
                i2 = replay.total;
            }
            return replay.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        public final Replay copy(int step, int total) {
            return new Replay(step, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Replay)) {
                return false;
            }
            Replay replay = (Replay) other;
            return this.step == replay.step && this.total == replay.total;
        }

        public int hashCode() {
            return (Integer.hashCode(this.step) * 31) + Integer.hashCode(this.total);
        }

        public String toString() {
            return "Replay(step=" + this.step + ", total=" + this.total + ")";
        }

        public Replay(int step, int total) {
            this.step = step;
            this.total = total;
        }

        public final int getStep() {
            return this.step;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/agent/RunProgress$Batch;", "Lcom/mibot/core/agent/RunProgress;", "steps", "", "<init>", "(I)V", "getSteps", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Batch implements RunProgress {
        private final int steps;

        public static /* synthetic */ Batch copy$default(Batch batch, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = batch.steps;
            }
            return batch.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSteps() {
            return this.steps;
        }

        public final Batch copy(int steps) {
            return new Batch(steps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Batch) && this.steps == ((Batch) other).steps;
        }

        public int hashCode() {
            return Integer.hashCode(this.steps);
        }

        public String toString() {
            return "Batch(steps=" + this.steps + ")";
        }

        public Batch(int steps) {
            this.steps = steps;
        }

        public final int getSteps() {
            return this.steps;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/agent/RunProgress$Task;", "Lcom/mibot/core/agent/RunProgress;", HintConstants.AUTOFILL_HINT_NAME, "", "done", "", "total", "boundary", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getBoundary", "display", "getDisplay", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/mibot/core/agent/RunProgress$Task;", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Task implements RunProgress {
        private final String boundary;
        private final Integer done;
        private final String name;
        private final Integer total;

        public static /* synthetic */ Task copy$default(Task task, String str, Integer num, Integer num2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = task.name;
            }
            if ((i & 2) != 0) {
                num = task.done;
            }
            if ((i & 4) != 0) {
                num2 = task.total;
            }
            if ((i & 8) != 0) {
                str2 = task.boundary;
            }
            return task.copy(str, num, num2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBoundary() {
            return this.boundary;
        }

        public final Task copy(String name, Integer done, Integer total, String boundary) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Task(name, done, total, boundary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return Intrinsics.areEqual(this.name, task.name) && Intrinsics.areEqual(this.done, task.done) && Intrinsics.areEqual(this.total, task.total) && Intrinsics.areEqual(this.boundary, task.boundary);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + (this.done == null ? 0 : this.done.hashCode())) * 31) + (this.total == null ? 0 : this.total.hashCode())) * 31) + (this.boundary != null ? this.boundary.hashCode() : 0);
        }

        public String toString() {
            return "Task(name=" + this.name + ", done=" + this.done + ", total=" + this.total + ", boundary=" + this.boundary + ")";
        }

        public Task(String name, Integer done, Integer total, String boundary) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.done = done;
            this.total = total;
            this.boundary = boundary;
        }

        public final String getBoundary() {
            return this.boundary;
        }

        public final Integer getDone() {
            return this.done;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getTotal() {
            return this.total;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0043  */
        public final String getDisplay() {
            String strValueOf;
            String[] strArr = new String[3];
            String str = this.name;
            String str2 = null;
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            strArr[0] = str;
            Integer num = this.done;
            if (num != null) {
                int d = num.intValue();
                Integer num2 = this.total;
                if (num2 != null) {
                    int it = num2.intValue();
                    strValueOf = d + "/" + it;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(d);
                    }
                } else {
                    strValueOf = String.valueOf(d);
                }
            } else {
                strValueOf = null;
            }
            strArr[1] = strValueOf;
            String str3 = this.boundary;
            if (str3 != null) {
                String str4 = str3;
                if (!StringsKt.isBlank(str4)) {
                    str2 = str4;
                }
                str2 = str2;
            }
            strArr[2] = str2;
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/agent/RunProgress$WaitingForApp;", "Lcom/mibot/core/agent/RunProgress;", KnowledgeIndex.APP, "", "<init>", "(Ljava/lang/String;)V", "getApp", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WaitingForApp implements RunProgress {
        private final String app;

        public static /* synthetic */ WaitingForApp copy$default(WaitingForApp waitingForApp, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = waitingForApp.app;
            }
            return waitingForApp.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getApp() {
            return this.app;
        }

        public final WaitingForApp copy(String app) {
            Intrinsics.checkNotNullParameter(app, "app");
            return new WaitingForApp(app);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WaitingForApp) && Intrinsics.areEqual(this.app, ((WaitingForApp) other).app);
        }

        public int hashCode() {
            return this.app.hashCode();
        }

        public String toString() {
            return "WaitingForApp(app=" + this.app + ")";
        }

        public WaitingForApp(String app) {
            Intrinsics.checkNotNullParameter(app, "app");
            this.app = app;
        }

        public final String getApp() {
            return this.app;
        }
    }
}

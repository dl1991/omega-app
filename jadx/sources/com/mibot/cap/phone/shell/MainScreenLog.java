package com.mibot.cap.phone.shell;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MainScreenLog.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0001\u0018\u0000 !2\u00020\u0001:\u0003\u001f !B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014J(\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u001c\u001a\u00020\u0003J\u000e\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"Lcom/mibot/cap/phone/shell/MainScreenLog;", "", "keepMs", "", "<init>", "(J)V", "top", "Lcom/mibot/cap/phone/shell/MainScreenLog$Task;", "displays", "", "", "arrivals", "Lkotlin/collections/ArrayDeque;", "Lcom/mibot/cap/phone/shell/MainScreenLog$Arrival;", "scan", "", "tasks", "", MainScreenWatch.KEY_NOW, "record", "", "add", "t", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_SAME_TASK, "topTaskId", "getTopTaskId", "()I", "since", "displayOf", "taskId", "Task", "Arrival", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainScreenLog {
    public static final long KEEP_MS = 60000;
    public static final int MAIN = 0;
    public static final int NEW = -1;
    private final ArrayDeque<Arrival> arrivals;
    private Map<Integer, Integer> displays;
    private final long keepMs;
    private Task top;
    public static final int $stable = 8;

    public MainScreenLog() {
        this(0L, 1, null);
    }

    public MainScreenLog(long keepMs) {
        this.keepMs = keepMs;
        this.displays = MapsKt.emptyMap();
        this.arrivals = new ArrayDeque<>();
    }

    public /* synthetic */ MainScreenLog(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 60000L : j);
    }

    /* JADX INFO: compiled from: MainScreenLog.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/mibot/cap/phone/shell/MainScreenLog$Task;", "", "taskId", "", "displayId", "packageName", "", "userId", "topActivity", MainScreenWatch.KEY_STANDARD, "", "<init>", "(IILjava/lang/String;ILjava/lang/String;Z)V", "getTaskId", "()I", "getDisplayId", "getPackageName", "()Ljava/lang/String;", "getUserId", "getTopActivity", "getStandard", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Task {
        public static final int $stable = 0;
        private final int displayId;
        private final String packageName;
        private final boolean standard;
        private final int taskId;
        private final String topActivity;
        private final int userId;

        public static /* synthetic */ Task copy$default(Task task, int i, int i2, String str, int i3, String str2, boolean z, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = task.taskId;
            }
            if ((i4 & 2) != 0) {
                i2 = task.displayId;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                str = task.packageName;
            }
            String str3 = str;
            if ((i4 & 8) != 0) {
                i3 = task.userId;
            }
            int i6 = i3;
            if ((i4 & 16) != 0) {
                str2 = task.topActivity;
            }
            String str4 = str2;
            if ((i4 & 32) != 0) {
                z = task.standard;
            }
            return task.copy(i, i5, str3, i6, str4, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDisplayId() {
            return this.displayId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getUserId() {
            return this.userId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTopActivity() {
            return this.topActivity;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getStandard() {
            return this.standard;
        }

        public final Task copy(int taskId, int displayId, String packageName, int userId, String topActivity, boolean standard) {
            return new Task(taskId, displayId, packageName, userId, topActivity, standard);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return this.taskId == task.taskId && this.displayId == task.displayId && Intrinsics.areEqual(this.packageName, task.packageName) && this.userId == task.userId && Intrinsics.areEqual(this.topActivity, task.topActivity) && this.standard == task.standard;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.taskId) * 31) + Integer.hashCode(this.displayId)) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + Integer.hashCode(this.userId)) * 31) + (this.topActivity != null ? this.topActivity.hashCode() : 0)) * 31) + Boolean.hashCode(this.standard);
        }

        public String toString() {
            return "Task(taskId=" + this.taskId + ", displayId=" + this.displayId + ", packageName=" + this.packageName + ", userId=" + this.userId + ", topActivity=" + this.topActivity + ", standard=" + this.standard + ")";
        }

        public Task(int taskId, int displayId, String packageName, int userId, String topActivity, boolean standard) {
            this.taskId = taskId;
            this.displayId = displayId;
            this.packageName = packageName;
            this.userId = userId;
            this.topActivity = topActivity;
            this.standard = standard;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Task(int i, int i2, String str, int i3, String str2, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            if ((i4 & 32) == 0) {
                z2 = z;
            } else {
                z2 = true;
            }
            this(i, i2, str, i3, str2, z2);
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final String getTopActivity() {
            return this.topActivity;
        }

        public final boolean getStandard() {
            return this.standard;
        }
    }

    /* JADX INFO: compiled from: MainScreenLog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006)"}, d2 = {"Lcom/mibot/cap/phone/shell/MainScreenLog$Arrival;", "", "taskId", "", "packageName", "", "userId", MainScreenWatch.KEY_AT, "", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_SAME_TASK, "", MainScreenWatch.KEY_STANDARD, "topActivity", "<init>", "(ILjava/lang/String;IJIZZLjava/lang/String;)V", "getTaskId", "()I", "getPackageName", "()Ljava/lang/String;", "getUserId", "getAt", "()J", "getFrom", "getSameTask", "()Z", "getStandard", "getTopActivity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Arrival {
        public static final int $stable = 0;
        private final long at;
        private final int from;
        private final String packageName;
        private final boolean sameTask;
        private final boolean standard;
        private final int taskId;
        private final String topActivity;
        private final int userId;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUserId() {
            return this.userId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getSameTask() {
            return this.sameTask;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getStandard() {
            return this.standard;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getTopActivity() {
            return this.topActivity;
        }

        public final Arrival copy(int taskId, String packageName, int userId, long at, int from, boolean sameTask, boolean standard, String topActivity) {
            return new Arrival(taskId, packageName, userId, at, from, sameTask, standard, topActivity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Arrival)) {
                return false;
            }
            Arrival arrival = (Arrival) other;
            return this.taskId == arrival.taskId && Intrinsics.areEqual(this.packageName, arrival.packageName) && this.userId == arrival.userId && this.at == arrival.at && this.from == arrival.from && this.sameTask == arrival.sameTask && this.standard == arrival.standard && Intrinsics.areEqual(this.topActivity, arrival.topActivity);
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.taskId) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + Integer.hashCode(this.userId)) * 31) + Long.hashCode(this.at)) * 31) + Integer.hashCode(this.from)) * 31) + Boolean.hashCode(this.sameTask)) * 31) + Boolean.hashCode(this.standard)) * 31) + (this.topActivity != null ? this.topActivity.hashCode() : 0);
        }

        public String toString() {
            return "Arrival(taskId=" + this.taskId + ", packageName=" + this.packageName + ", userId=" + this.userId + ", at=" + this.at + ", from=" + this.from + ", sameTask=" + this.sameTask + ", standard=" + this.standard + ", topActivity=" + this.topActivity + ")";
        }

        public Arrival(int taskId, String packageName, int userId, long at, int from, boolean sameTask, boolean standard, String topActivity) {
            this.taskId = taskId;
            this.packageName = packageName;
            this.userId = userId;
            this.at = at;
            this.from = from;
            this.sameTask = sameTask;
            this.standard = standard;
            this.topActivity = topActivity;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Arrival(int i, String str, int i2, long j, int i3, boolean z, boolean z2, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            String str3;
            if ((i4 & 128) == 0) {
                str3 = str2;
            } else {
                str3 = null;
            }
            this(i, str, i2, j, i3, z, z2, str3);
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final long getAt() {
            return this.at;
        }

        public final int getFrom() {
            return this.from;
        }

        public final boolean getSameTask() {
            return this.sameTask;
        }

        public final boolean getStandard() {
            return this.standard;
        }

        public final String getTopActivity() {
            return this.topActivity;
        }
    }

    public final void scan(List<Task> tasks, long now, boolean record) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        List<Task> $this$firstOrNull$iv = tasks;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!(((Task) element$iv).getDisplayId() == 0));
        Task mainTop = (Task) element$iv;
        Task last = this.top;
        if (record && mainTop != null && last != null) {
            if (mainTop.getTaskId() != last.getTaskId()) {
                Integer num = this.displays.get(Integer.valueOf(mainTop.getTaskId()));
                add(mainTop, now, num != null ? num.intValue() : -1, false);
            } else if (!Intrinsics.areEqual(mainTop.getTopActivity(), last.getTopActivity())) {
                add(mainTop, now, 0, true);
            }
        }
        this.top = mainTop;
        List<Task> $this$associate$iv = tasks;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            Task it2 = (Task) element$iv$iv;
            Pair pair = TuplesKt.to(Integer.valueOf(it2.getTaskId()), Integer.valueOf(it2.getDisplayId()));
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        this.displays = destination$iv$iv;
        while (!this.arrivals.isEmpty() && now - this.arrivals.first().getAt() > this.keepMs) {
            this.arrivals.removeFirst();
        }
    }

    private final void add(Task t, long now, int from, boolean sameTask) {
        this.arrivals.addLast(new Arrival(t.getTaskId(), t.getPackageName(), t.getUserId(), now, from, sameTask, t.getStandard(), t.getTopActivity()));
    }

    public final int getTopTaskId() {
        Task task = this.top;
        if (task != null) {
            return task.getTaskId();
        }
        return -1;
    }

    public final List<Arrival> since(long since) {
        Iterable $this$filter$iv = this.arrivals;
        Collection destination$iv$iv = new ArrayList();
        for (Arrival arrival : $this$filter$iv) {
            Arrival it = arrival;
            if (it.getAt() >= since) {
                destination$iv$iv.add(arrival);
            }
        }
        return (List) destination$iv$iv;
    }

    public final int displayOf(int taskId) {
        Integer num = this.displays.get(Integer.valueOf(taskId));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}

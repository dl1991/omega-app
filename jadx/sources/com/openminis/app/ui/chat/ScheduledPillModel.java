package com.openminis.app.ui.chat;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledSessionHold;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTriggerKind;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* JADX INFO: compiled from: ScheduledPillModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003()*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nJ\"\u0010\u001b\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001dJL\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001f\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001d2\u0006\u0010\u0012\u001a\u00020\f2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00160$J\u001e\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0016¨\u0006+"}, d2 = {"Lcom/openminis/app/ui/chat/ScheduledPillModel;", "", "<init>", "()V", "state", "Lcom/openminis/app/ui/chat/ScheduledPillModel$State;", "jobs", "", "Lcom/openminis/app/ui/chat/PillJob;", "countdown", "", "remainingMs", "", "coarse", "Lcom/openminis/app/ui/chat/ScheduledPillModel$Coarse;", NotificationCompat.CATEGORY_PROGRESS, "", "job", MainScreenWatch.KEY_NOW, "runNumber", "", "running", "", "(Lcom/openminis/app/ui/chat/PillJob;Z)Ljava/lang/Integer;", "runCounter", "widthTemplate", "clock", "isDismissed", "live", "", "hidden", "sessionId", "tasks", "Lcom/openminis/app/scheduled/ScheduledTask;", "runningTaskIds", "upstreamUnfinished", "Lkotlin/Function1;", "pillJob", "t", "firing", "Phase", "State", "Coarse", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledPillModel {
    public static final int $stable = 0;
    public static final ScheduledPillModel INSTANCE = new ScheduledPillModel();

    private ScheduledPillModel() {
    }

    /* JADX INFO: compiled from: ScheduledPillModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/ScheduledPillModel$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "COUNTDOWN", DebugCoroutineInfoImplKt.RUNNING, "WAITING", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Phase {
        COUNTDOWN,
        RUNNING,
        WAITING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ScheduledPillModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/ScheduledPillModel$State;", "", "job", "Lcom/openminis/app/ui/chat/PillJob;", "phase", "Lcom/openminis/app/ui/chat/ScheduledPillModel$Phase;", "others", "", "<init>", "(Lcom/openminis/app/ui/chat/PillJob;Lcom/openminis/app/ui/chat/ScheduledPillModel$Phase;I)V", "getJob", "()Lcom/openminis/app/ui/chat/PillJob;", "getPhase", "()Lcom/openminis/app/ui/chat/ScheduledPillModel$Phase;", "getOthers", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {
        public static final int $stable = 0;
        private final PillJob job;
        private final int others;
        private final Phase phase;

        public static /* synthetic */ State copy$default(State state, PillJob pillJob, Phase phase, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pillJob = state.job;
            }
            if ((i2 & 2) != 0) {
                phase = state.phase;
            }
            if ((i2 & 4) != 0) {
                i = state.others;
            }
            return state.copy(pillJob, phase, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PillJob getJob() {
            return this.job;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Phase getPhase() {
            return this.phase;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getOthers() {
            return this.others;
        }

        public final State copy(PillJob job, Phase phase, int others) {
            Intrinsics.checkNotNullParameter(job, "job");
            Intrinsics.checkNotNullParameter(phase, "phase");
            return new State(job, phase, others);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.job, state.job) && this.phase == state.phase && this.others == state.others;
        }

        public int hashCode() {
            return (((this.job.hashCode() * 31) + this.phase.hashCode()) * 31) + Integer.hashCode(this.others);
        }

        public String toString() {
            return "State(job=" + this.job + ", phase=" + this.phase + ", others=" + this.others + ")";
        }

        public State(PillJob job, Phase phase, int others) {
            Intrinsics.checkNotNullParameter(job, "job");
            Intrinsics.checkNotNullParameter(phase, "phase");
            this.job = job;
            this.phase = phase;
            this.others = others;
        }

        public final PillJob getJob() {
            return this.job;
        }

        public final int getOthers() {
            return this.others;
        }

        public final Phase getPhase() {
            return this.phase;
        }
    }

    public final State state(List<PillJob> jobs) {
        Intrinsics.checkNotNullParameter(jobs, "jobs");
        if (jobs.isEmpty()) {
            return null;
        }
        int others = jobs.size() - 1;
        Comparator soonest = ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.ui.chat.ScheduledPillModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledPillModel.state$lambda$0((PillJob) obj);
            }
        }, new Function1() { // from class: com.openminis.app.ui.chat.ScheduledPillModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledPillModel.state$lambda$1((PillJob) obj);
            }
        });
        List<PillJob> $this$filter$iv = jobs;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((PillJob) element$iv$iv).isFiringNow()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        PillJob it = (PillJob) CollectionsKt.minWithOrNull((List) destination$iv$iv, soonest);
        if (it != null) {
            return new State(it, Phase.RUNNING, others);
        }
        List<PillJob> $this$filter$iv2 = jobs;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (((PillJob) element$iv$iv2).getNextFireAt() != null) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        PillJob it2 = (PillJob) CollectionsKt.minWithOrNull((List) destination$iv$iv2, soonest);
        if (it2 != null) {
            return new State(it2, Phase.COUNTDOWN, others);
        }
        PillJob waiting = (PillJob) CollectionsKt.minWithOrThrow(jobs, ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.ui.chat.ScheduledPillModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledPillModel.state$lambda$6((PillJob) obj);
            }
        }, new Function1() { // from class: com.openminis.app.ui.chat.ScheduledPillModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledPillModel.state$lambda$7((PillJob) obj);
            }
        }));
        return new State(waiting, Phase.WAITING, others);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable state$lambda$0(PillJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long nextFireAt = it.getNextFireAt();
        if (nextFireAt == null) {
            nextFireAt = Long.MAX_VALUE;
        }
        return nextFireAt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable state$lambda$1(PillJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable state$lambda$6(PillJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable state$lambda$7(PillJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public final String countdown(long remainingMs) {
        long s = (RangesKt.coerceAtLeast(remainingMs, 0L) + ((long) 999)) / ((long) 1000);
        if (s >= 3600) {
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        long j = 60;
        String str = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(s / j), Long.valueOf(s % j)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: ScheduledPillModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/ScheduledPillModel$Coarse;", "", "days", "", "hours", "minutes", "<init>", "(JJJ)V", "getDays", "()J", "getHours", "getMinutes", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Coarse {
        public static final int $stable = 0;
        private final long days;
        private final long hours;
        private final long minutes;

        public static /* synthetic */ Coarse copy$default(Coarse coarse, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = coarse.days;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = coarse.hours;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = coarse.minutes;
            }
            return coarse.copy(j4, j5, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDays() {
            return this.days;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getHours() {
            return this.hours;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getMinutes() {
            return this.minutes;
        }

        public final Coarse copy(long days, long hours, long minutes) {
            return new Coarse(days, hours, minutes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coarse)) {
                return false;
            }
            Coarse coarse = (Coarse) other;
            return this.days == coarse.days && this.hours == coarse.hours && this.minutes == coarse.minutes;
        }

        public int hashCode() {
            return (((Long.hashCode(this.days) * 31) + Long.hashCode(this.hours)) * 31) + Long.hashCode(this.minutes);
        }

        public String toString() {
            return "Coarse(days=" + this.days + ", hours=" + this.hours + ", minutes=" + this.minutes + ")";
        }

        public Coarse(long days, long hours, long minutes) {
            this.days = days;
            this.hours = hours;
            this.minutes = minutes;
        }

        public final long getDays() {
            return this.days;
        }

        public final long getHours() {
            return this.hours;
        }

        public final long getMinutes() {
            return this.minutes;
        }
    }

    public final Coarse coarse(long remainingMs) {
        long s = (RangesKt.coerceAtLeast(remainingMs, 0L) + ((long) 999)) / ((long) 1000);
        if (s < 86400) {
            long j = 60;
            long mins = (((long) 59) + s) / j;
            return new Coarse(0L, mins / j, mins % j);
        }
        long j2 = 86400;
        return new Coarse(s / j2, (s % j2) / ((long) 3600), 0L);
    }

    public final float progress(PillJob job, long now) {
        Intrinsics.checkNotNullParameter(job, "job");
        Long nextFireAt = job.getNextFireAt();
        if (nextFireAt == null) {
            return 0.0f;
        }
        long end = nextFireAt.longValue();
        long total = end - job.getWindowStart();
        if (total <= 0) {
            return 1.0f;
        }
        return RangesKt.coerceIn((now - job.getWindowStart()) / total, 0.0f, 1.0f);
    }

    public final Integer runNumber(PillJob job, boolean running) {
        int iMin;
        Intrinsics.checkNotNullParameter(job, "job");
        if (!job.getRepeats()) {
            return null;
        }
        int runsDone = job.getRunsDone();
        int n = running ? Math.max(1, runsDone) : 1 + runsDone;
        Integer runTotal = job.getRunTotal();
        if (runTotal != null) {
            int it = runTotal.intValue();
            iMin = Math.min(n, it);
        } else {
            iMin = n;
        }
        return Integer.valueOf(iMin);
    }

    public final String runCounter(PillJob job, boolean running) {
        Intrinsics.checkNotNullParameter(job, "job");
        Integer numRunNumber = runNumber(job, running);
        if (numRunNumber == null) {
            return null;
        }
        int n = numRunNumber.intValue();
        Integer runTotal = job.getRunTotal();
        if (runTotal != null) {
            int it = runTotal.intValue();
            String str = n + "/" + it;
            if (str != null) {
                return str;
            }
        }
        return "#" + n;
    }

    public final String widthTemplate(String clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        StringBuilder out = new StringBuilder();
        Ref.IntRef run = new Ref.IntRef();
        int length = clock.length();
        for (int i = 0; i < length; i++) {
            char ch = clock.charAt(i);
            if ('0' <= ch && ch < ':') {
                int i2 = run.element;
                run.element = i2 + 1;
                Integer.valueOf(i2);
            } else {
                widthTemplate$flush(run, out);
                out.append(ch);
            }
        }
        widthTemplate$flush(run, out);
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void widthTemplate$flush(Ref.IntRef run, StringBuilder out) {
        if (run.element > 0) {
            int iMax = Math.max(2, run.element);
            for (int i = 0; i < iMax; i++) {
                out.append('0');
            }
        }
        run.element = 0;
    }

    public final boolean isDismissed(Set<String> live, Set<String> hidden) {
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(hidden, "hidden");
        return !live.isEmpty() && hidden.containsAll(live);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x008e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x009d A[SYNTHETIC] */
    public final List<PillJob> jobs(String sessionId, List<ScheduledTask> tasks, Set<String> runningTaskIds, long now, Function1<? super String, Boolean> upstreamUnfinished) {
        ScheduledTask t;
        PillJob pillJob;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(runningTaskIds, "runningTaskIds");
        Intrinsics.checkNotNullParameter(upstreamUnfinished, "upstreamUnfinished");
        List<ScheduledTask> $this$mapNotNull$iv = tasks;
        Collection destination$iv$iv = new ArrayList();
        Collection destination$iv$iv2 = destination$iv$iv;
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ScheduledTask t2 = (ScheduledTask) element$iv$iv$iv;
            boolean firing = runningTaskIds.contains(t2.getId());
            Collection destination$iv$iv3 = destination$iv$iv2;
            boolean held = Intrinsics.areEqual(ScheduledSessionHold.heldSession$default(ScheduledSessionHold.INSTANCE, t2, now, upstreamUnfinished, 0L, 8, null), sessionId);
            if (firing) {
                t = t2;
                boolean runningHere = Intrinsics.areEqual(ScheduledSessionHold.INSTANCE.runHold(t), sessionId);
                if (!held || runningHere) {
                    pillJob = INSTANCE.pillJob(t, now, firing);
                } else {
                    pillJob = null;
                }
                if (pillJob != null) {
                    destination$iv$iv3.add(pillJob);
                }
                destination$iv$iv2 = destination$iv$iv3;
            } else {
                t = t2;
            }
            if (held) {
                pillJob = INSTANCE.pillJob(t, now, firing);
            } else {
                pillJob = INSTANCE.pillJob(t, now, firing);
            }
            if (pillJob != null) {
                destination$iv$iv3.add(pillJob);
            }
            destination$iv$iv2 = destination$iv$iv3;
        }
        return (List) destination$iv$iv2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final PillJob pillJob(ScheduledTask t, long now, boolean firing) {
        long jLongValue;
        int firesSoFar;
        int i;
        String label;
        Integer maxFires;
        Intrinsics.checkNotNullParameter(t, "t");
        Long lNextTriggerMs = t.nextTriggerMs(now);
        Object[] objArr = t.getTriggerKind() == ScheduledTriggerKind.INTERVAL;
        boolean z = objArr == true || (t.isCalendar() && t.getRepeatMode() != ScheduledRepeatMode.ONCE);
        if (objArr == true && lNextTriggerMs != null && t.getIntervalSec() != null) {
            jLongValue = lNextTriggerMs.longValue() - (t.getIntervalSec().longValue() * ((long) 1000));
        } else if (t.getUsesAnchor()) {
            Long anchorMs = t.getAnchorMs();
            jLongValue = anchorMs != null ? anchorMs.longValue() : t.getCreatedAt();
        } else {
            Long lastFiredAt = t.getLastFiredAt();
            jLongValue = lastFiredAt != null ? lastFiredAt.longValue() : t.getCreatedAt();
        }
        if (objArr == true) {
            Integer triggeredCount = t.getTriggeredCount();
            if (triggeredCount != null) {
                firesSoFar = triggeredCount.intValue();
            } else {
                i = 0;
            }
            String id = t.getId();
            label = t.getLabel();
            if (StringsKt.isBlank(label)) {
                label = StringsKt.take(t.getPrompt(), 40);
            }
            String str = label;
            Integer remainingFires = t.getRemainingFires();
            if (objArr == true) {
                maxFires = t.getMaxFires();
            } else {
                maxFires = null;
            }
            return new PillJob(id, str, lNextTriggerMs, jLongValue, remainingFires, firing, i, maxFires, z);
        }
        firesSoFar = t.getFiresSoFar() + (firing ? 1 : 0);
        i = firesSoFar;
        String id2 = t.getId();
        label = t.getLabel();
        if (StringsKt.isBlank(label)) {
            label = StringsKt.take(t.getPrompt(), 40);
        }
        String str2 = label;
        Integer remainingFires2 = t.getRemainingFires();
        if (objArr == true) {
            maxFires = t.getMaxFires();
        } else {
            maxFires = null;
        }
        return new PillJob(id2, str2, lNextTriggerMs, jLongValue, remainingFires2, firing, i, maxFires, z);
    }
}

package com.omegabot.core;

import com.mibot.cap.phone.shell.AppsAfterTask;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaPlanner.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006,"}, d2 = {"Lcom/omegabot/core/Plan;", "", "id", "", "goal", "steps", "", "Lcom/omegabot/core/PlanStep;", "state", "Lcom/omegabot/core/PlanState;", "createdAt", "", "diff", "source", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/omegabot/core/PlanState;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getGoal", "getSteps", "()Ljava/util/List;", "getState", "()Lcom/omegabot/core/PlanState;", "getCreatedAt", "()J", "getDiff", "getSource", "getNote", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Plan {
    public static final int $stable = 8;
    private final long createdAt;
    private final String diff;
    private final String goal;
    private final String id;
    private final String note;
    private final String source;
    private final PlanState state;
    private final List<PlanStep> steps;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final List<PlanStep> component3() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDiff() {
        return this.diff;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final Plan copy(String id, String goal, List<PlanStep> steps, PlanState state, long createdAt, String diff, String source, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(source, "source");
        return new Plan(id, goal, steps, state, createdAt, diff, source, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Plan)) {
            return false;
        }
        Plan plan = (Plan) other;
        return Intrinsics.areEqual(this.id, plan.id) && Intrinsics.areEqual(this.goal, plan.goal) && Intrinsics.areEqual(this.steps, plan.steps) && this.state == plan.state && this.createdAt == plan.createdAt && Intrinsics.areEqual(this.diff, plan.diff) && Intrinsics.areEqual(this.source, plan.source) && Intrinsics.areEqual(this.note, plan.note);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.steps.hashCode()) * 31) + this.state.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.diff == null ? 0 : this.diff.hashCode())) * 31) + this.source.hashCode()) * 31) + (this.note != null ? this.note.hashCode() : 0);
    }

    public String toString() {
        return "Plan(id=" + this.id + ", goal=" + this.goal + ", steps=" + this.steps + ", state=" + this.state + ", createdAt=" + this.createdAt + ", diff=" + this.diff + ", source=" + this.source + ", note=" + this.note + ")";
    }

    public Plan(String id, String goal, List<PlanStep> steps, PlanState state, long createdAt, String diff, String source, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = id;
        this.goal = goal;
        this.steps = steps;
        this.state = state;
        this.createdAt = createdAt;
        this.diff = diff;
        this.source = source;
        this.note = note;
    }

    public /* synthetic */ Plan(String str, String str2, List list, PlanState planState, long j, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, list, (i & 8) != 0 ? PlanState.DRAFT : planState, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? "chat" : str4, (i & 128) != 0 ? null : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final List<PlanStep> getSteps() {
        return this.steps;
    }

    public final PlanState getState() {
        return this.state;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getDiff() {
        return this.diff;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getNote() {
        return this.note;
    }
}

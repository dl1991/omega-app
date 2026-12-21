package com.omegabot.core;

import androidx.core.app.NotificationCompat;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OmegaPlanner.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\t\u00104\u001a\u00020\u0011HÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009c\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\tHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018¨\u0006>"}, d2 = {"Lcom/omegabot/core/PlanStep;", "", "id", "", ChatSearchUnits.TITLE, "detail", "deps", "", "estimateMin", "", "display", "needsApproval", "", "priority", "deadline", "", NotificationCompat.CATEGORY_STATUS, "Lcom/omegabot/core/StepStatus;", "approved", "result", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIZILjava/lang/Long;Lcom/omegabot/core/StepStatus;ZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDetail", "getDeps", "()Ljava/util/List;", "getEstimateMin", "()I", "getDisplay", "getNeedsApproval", "()Z", "getPriority", "getDeadline", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStatus", "()Lcom/omegabot/core/StepStatus;", "getApproved", "getResult", "getSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIZILjava/lang/Long;Lcom/omegabot/core/StepStatus;ZLjava/lang/String;Ljava/lang/String;)Lcom/omegabot/core/PlanStep;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlanStep {
    public static final int $stable = 8;
    private final boolean approved;
    private final Long deadline;
    private final List<String> deps;
    private final String detail;
    private final int display;
    private final int estimateMin;
    private final String id;
    private final boolean needsApproval;
    private final int priority;
    private final String result;
    private final String sessionId;
    private final StepStatus status;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final StepStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getApproved() {
        return this.approved;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final List<String> component4() {
        return this.deps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEstimateMin() {
        return this.estimateMin;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getNeedsApproval() {
        return this.needsApproval;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getDeadline() {
        return this.deadline;
    }

    public final PlanStep copy(String id, String title, String detail, List<String> deps, int estimateMin, int display, boolean needsApproval, int priority, Long deadline, StepStatus status, boolean approved, String result, String sessionId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(deps, "deps");
        Intrinsics.checkNotNullParameter(status, "status");
        return new PlanStep(id, title, detail, deps, estimateMin, display, needsApproval, priority, deadline, status, approved, result, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanStep)) {
            return false;
        }
        PlanStep planStep = (PlanStep) other;
        return Intrinsics.areEqual(this.id, planStep.id) && Intrinsics.areEqual(this.title, planStep.title) && Intrinsics.areEqual(this.detail, planStep.detail) && Intrinsics.areEqual(this.deps, planStep.deps) && this.estimateMin == planStep.estimateMin && this.display == planStep.display && this.needsApproval == planStep.needsApproval && this.priority == planStep.priority && Intrinsics.areEqual(this.deadline, planStep.deadline) && this.status == planStep.status && this.approved == planStep.approved && Intrinsics.areEqual(this.result, planStep.result) && Intrinsics.areEqual(this.sessionId, planStep.sessionId);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.detail.hashCode()) * 31) + this.deps.hashCode()) * 31) + Integer.hashCode(this.estimateMin)) * 31) + Integer.hashCode(this.display)) * 31) + Boolean.hashCode(this.needsApproval)) * 31) + Integer.hashCode(this.priority)) * 31) + (this.deadline == null ? 0 : this.deadline.hashCode())) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.approved)) * 31) + (this.result == null ? 0 : this.result.hashCode())) * 31) + (this.sessionId != null ? this.sessionId.hashCode() : 0);
    }

    public String toString() {
        return "PlanStep(id=" + this.id + ", title=" + this.title + ", detail=" + this.detail + ", deps=" + this.deps + ", estimateMin=" + this.estimateMin + ", display=" + this.display + ", needsApproval=" + this.needsApproval + ", priority=" + this.priority + ", deadline=" + this.deadline + ", status=" + this.status + ", approved=" + this.approved + ", result=" + this.result + ", sessionId=" + this.sessionId + ")";
    }

    public PlanStep(String id, String title, String detail, List<String> deps, int estimateMin, int display, boolean needsApproval, int priority, Long deadline, StepStatus status, boolean approved, String result, String sessionId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(deps, "deps");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.title = title;
        this.detail = detail;
        this.deps = deps;
        this.estimateMin = estimateMin;
        this.display = display;
        this.needsApproval = needsApproval;
        this.priority = priority;
        this.deadline = deadline;
        this.status = status;
        this.approved = approved;
        this.result = result;
        this.sessionId = sessionId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PlanStep(String str, String str2, String str3, List list, int i, int i2, boolean z, int i3, Long l, StepStatus stepStatus, boolean z2, String str4, String str5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        String strTake;
        if ((i4 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            strTake = StringsKt.take(string, 8);
        } else {
            strTake = str;
        }
        this(strTake, str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? CollectionsKt.emptyList() : list, (i4 & 16) != 0 ? 5 : i, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? null : l, (i4 & 512) != 0 ? StepStatus.PENDING : stepStatus, (i4 & 1024) != 0 ? false : z2, (i4 & 2048) != 0 ? null : str4, (i4 & 4096) != 0 ? null : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final List<String> getDeps() {
        return this.deps;
    }

    public final int getEstimateMin() {
        return this.estimateMin;
    }

    public final int getDisplay() {
        return this.display;
    }

    public final boolean getNeedsApproval() {
        return this.needsApproval;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final Long getDeadline() {
        return this.deadline;
    }

    public final StepStatus getStatus() {
        return this.status;
    }

    public final boolean getApproved() {
        return this.approved;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}

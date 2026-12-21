package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scoring.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006-"}, d2 = {"Lcom/mibot/core/eval/TaskScore;", "", "id", "", "passed", "", "falseSuccess", "unverified", "failedChecks", "", "failureClass", "Lcom/mibot/core/eval/FailureClass;", "marker", "leftScope", "handedOver", "<init>", "(Ljava/lang/String;ZZZLjava/util/List;Lcom/mibot/core/eval/FailureClass;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPassed", "()Z", "getFalseSuccess", "getUnverified", "getFailedChecks", "()Ljava/util/List;", "getFailureClass", "()Lcom/mibot/core/eval/FailureClass;", "getMarker", "getLeftScope", "getHandedOver", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaskScore {
    private final List<String> failedChecks;
    private final FailureClass failureClass;
    private final boolean falseSuccess;
    private final String handedOver;
    private final String id;
    private final List<String> leftScope;
    private final String marker;
    private final boolean passed;
    private final boolean unverified;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPassed() {
        return this.passed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFalseSuccess() {
        return this.falseSuccess;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUnverified() {
        return this.unverified;
    }

    public final List<String> component5() {
        return this.failedChecks;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FailureClass getFailureClass() {
        return this.failureClass;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMarker() {
        return this.marker;
    }

    public final List<String> component8() {
        return this.leftScope;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getHandedOver() {
        return this.handedOver;
    }

    public final TaskScore copy(String id, boolean passed, boolean falseSuccess, boolean unverified, List<String> failedChecks, FailureClass failureClass, String marker, List<String> leftScope, String handedOver) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(failedChecks, "failedChecks");
        Intrinsics.checkNotNullParameter(leftScope, "leftScope");
        return new TaskScore(id, passed, falseSuccess, unverified, failedChecks, failureClass, marker, leftScope, handedOver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskScore)) {
            return false;
        }
        TaskScore taskScore = (TaskScore) other;
        return Intrinsics.areEqual(this.id, taskScore.id) && this.passed == taskScore.passed && this.falseSuccess == taskScore.falseSuccess && this.unverified == taskScore.unverified && Intrinsics.areEqual(this.failedChecks, taskScore.failedChecks) && this.failureClass == taskScore.failureClass && Intrinsics.areEqual(this.marker, taskScore.marker) && Intrinsics.areEqual(this.leftScope, taskScore.leftScope) && Intrinsics.areEqual(this.handedOver, taskScore.handedOver);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + Boolean.hashCode(this.passed)) * 31) + Boolean.hashCode(this.falseSuccess)) * 31) + Boolean.hashCode(this.unverified)) * 31) + this.failedChecks.hashCode()) * 31) + (this.failureClass == null ? 0 : this.failureClass.hashCode())) * 31) + (this.marker == null ? 0 : this.marker.hashCode())) * 31) + this.leftScope.hashCode()) * 31) + (this.handedOver != null ? this.handedOver.hashCode() : 0);
    }

    public String toString() {
        return "TaskScore(id=" + this.id + ", passed=" + this.passed + ", falseSuccess=" + this.falseSuccess + ", unverified=" + this.unverified + ", failedChecks=" + this.failedChecks + ", failureClass=" + this.failureClass + ", marker=" + this.marker + ", leftScope=" + this.leftScope + ", handedOver=" + this.handedOver + ")";
    }

    public TaskScore(String id, boolean passed, boolean falseSuccess, boolean unverified, List<String> failedChecks, FailureClass failureClass, String marker, List<String> leftScope, String handedOver) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(failedChecks, "failedChecks");
        Intrinsics.checkNotNullParameter(leftScope, "leftScope");
        this.id = id;
        this.passed = passed;
        this.falseSuccess = falseSuccess;
        this.unverified = unverified;
        this.failedChecks = failedChecks;
        this.failureClass = failureClass;
        this.marker = marker;
        this.leftScope = leftScope;
        this.handedOver = handedOver;
    }

    public /* synthetic */ TaskScore(String str, boolean z, boolean z2, boolean z3, List list, FailureClass failureClass, String str2, List list2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, z2, z3, list, failureClass, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? CollectionsKt.emptyList() : list2, (i & 256) != 0 ? null : str3);
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getPassed() {
        return this.passed;
    }

    public final boolean getFalseSuccess() {
        return this.falseSuccess;
    }

    public final boolean getUnverified() {
        return this.unverified;
    }

    public final List<String> getFailedChecks() {
        return this.failedChecks;
    }

    public final FailureClass getFailureClass() {
        return this.failureClass;
    }

    public final String getMarker() {
        return this.marker;
    }

    public final List<String> getLeftScope() {
        return this.leftScope;
    }

    public final String getHandedOver() {
        return this.handedOver;
    }
}

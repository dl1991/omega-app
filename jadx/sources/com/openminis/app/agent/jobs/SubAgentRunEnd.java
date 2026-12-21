package com.openminis.app.agent.jobs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubAgentTermination.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentRunEnd;", "", "loopStatus", "", "userCancelled", "", "budgetExpired", "errorText", "hasFinalAnswer", "lastToolStatus", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;)V", "getLoopStatus", "()Ljava/lang/String;", "getUserCancelled", "()Z", "getBudgetExpired", "getErrorText", "getHasFinalAnswer", "getLastToolStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubAgentRunEnd {
    public static final int $stable = 0;
    private final boolean budgetExpired;
    private final String errorText;
    private final boolean hasFinalAnswer;
    private final String lastToolStatus;
    private final String loopStatus;
    private final boolean userCancelled;

    public static /* synthetic */ SubAgentRunEnd copy$default(SubAgentRunEnd subAgentRunEnd, String str, boolean z, boolean z2, String str2, boolean z3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subAgentRunEnd.loopStatus;
        }
        if ((i & 2) != 0) {
            z = subAgentRunEnd.userCancelled;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            z2 = subAgentRunEnd.budgetExpired;
        }
        boolean z5 = z2;
        if ((i & 8) != 0) {
            str2 = subAgentRunEnd.errorText;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            z3 = subAgentRunEnd.hasFinalAnswer;
        }
        boolean z6 = z3;
        if ((i & 32) != 0) {
            str3 = subAgentRunEnd.lastToolStatus;
        }
        return subAgentRunEnd.copy(str, z4, z5, str4, z6, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoopStatus() {
        return this.loopStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUserCancelled() {
        return this.userCancelled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getBudgetExpired() {
        return this.budgetExpired;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasFinalAnswer() {
        return this.hasFinalAnswer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLastToolStatus() {
        return this.lastToolStatus;
    }

    public final SubAgentRunEnd copy(String loopStatus, boolean userCancelled, boolean budgetExpired, String errorText, boolean hasFinalAnswer, String lastToolStatus) {
        Intrinsics.checkNotNullParameter(loopStatus, "loopStatus");
        return new SubAgentRunEnd(loopStatus, userCancelled, budgetExpired, errorText, hasFinalAnswer, lastToolStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubAgentRunEnd)) {
            return false;
        }
        SubAgentRunEnd subAgentRunEnd = (SubAgentRunEnd) other;
        return Intrinsics.areEqual(this.loopStatus, subAgentRunEnd.loopStatus) && this.userCancelled == subAgentRunEnd.userCancelled && this.budgetExpired == subAgentRunEnd.budgetExpired && Intrinsics.areEqual(this.errorText, subAgentRunEnd.errorText) && this.hasFinalAnswer == subAgentRunEnd.hasFinalAnswer && Intrinsics.areEqual(this.lastToolStatus, subAgentRunEnd.lastToolStatus);
    }

    public int hashCode() {
        return (((((((((this.loopStatus.hashCode() * 31) + Boolean.hashCode(this.userCancelled)) * 31) + Boolean.hashCode(this.budgetExpired)) * 31) + (this.errorText == null ? 0 : this.errorText.hashCode())) * 31) + Boolean.hashCode(this.hasFinalAnswer)) * 31) + (this.lastToolStatus != null ? this.lastToolStatus.hashCode() : 0);
    }

    public String toString() {
        return "SubAgentRunEnd(loopStatus=" + this.loopStatus + ", userCancelled=" + this.userCancelled + ", budgetExpired=" + this.budgetExpired + ", errorText=" + this.errorText + ", hasFinalAnswer=" + this.hasFinalAnswer + ", lastToolStatus=" + this.lastToolStatus + ")";
    }

    public SubAgentRunEnd(String loopStatus, boolean userCancelled, boolean budgetExpired, String errorText, boolean hasFinalAnswer, String lastToolStatus) {
        Intrinsics.checkNotNullParameter(loopStatus, "loopStatus");
        this.loopStatus = loopStatus;
        this.userCancelled = userCancelled;
        this.budgetExpired = budgetExpired;
        this.errorText = errorText;
        this.hasFinalAnswer = hasFinalAnswer;
        this.lastToolStatus = lastToolStatus;
    }

    public /* synthetic */ SubAgentRunEnd(String str, boolean z, boolean z2, String str2, boolean z3, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : str2, z3, (i & 32) != 0 ? null : str3);
    }

    public final String getLoopStatus() {
        return this.loopStatus;
    }

    public final boolean getUserCancelled() {
        return this.userCancelled;
    }

    public final boolean getBudgetExpired() {
        return this.budgetExpired;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public final boolean getHasFinalAnswer() {
        return this.hasFinalAnswer;
    }

    public final String getLastToolStatus() {
        return this.lastToolStatus;
    }
}

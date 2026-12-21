package com.openminis.app.agent.jobs;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AgentJobRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\n\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTarget;", "", "<init>", "()V", "isChildOfCurrent", "", "()Z", "parentSessionIdOrNull", "", "getParentSessionIdOrNull", "()Ljava/lang/String;", "logLabel", "getLogLabel", "New", "FollowUp", "Rerun", "ChildOfCurrent", "Lcom/openminis/app/agent/jobs/AgentJobTarget$ChildOfCurrent;", "Lcom/openminis/app/agent/jobs/AgentJobTarget$FollowUp;", "Lcom/openminis/app/agent/jobs/AgentJobTarget$New;", "Lcom/openminis/app/agent/jobs/AgentJobTarget$Rerun;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AgentJobTarget {
    public static final int $stable = 0;

    public /* synthetic */ AgentJobTarget(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTarget$New;", "Lcom/openminis/app/agent/jobs/AgentJobTarget;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class New extends AgentJobTarget {
        public static final int $stable = 0;
        public static final New INSTANCE = new New();

        private New() {
            super(null);
        }
    }

    private AgentJobTarget() {
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTarget$FollowUp;", "Lcom/openminis/app/agent/jobs/AgentJobTarget;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FollowUp extends AgentJobTarget {
        public static final int $stable = 0;
        private final String sessionId;

        public static /* synthetic */ FollowUp copy$default(FollowUp followUp, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = followUp.sessionId;
            }
            return followUp.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final FollowUp copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new FollowUp(sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FollowUp) && Intrinsics.areEqual(this.sessionId, ((FollowUp) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "FollowUp(sessionId=" + this.sessionId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FollowUp(String sessionId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTarget$Rerun;", "Lcom/openminis/app/agent/jobs/AgentJobTarget;", "sessionId", "", "messageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getMessageId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rerun extends AgentJobTarget {
        public static final int $stable = 0;
        private final String messageId;
        private final String sessionId;

        public static /* synthetic */ Rerun copy$default(Rerun rerun, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rerun.sessionId;
            }
            if ((i & 2) != 0) {
                str2 = rerun.messageId;
            }
            return rerun.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        public final Rerun copy(String sessionId, String messageId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            return new Rerun(sessionId, messageId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rerun)) {
                return false;
            }
            Rerun rerun = (Rerun) other;
            return Intrinsics.areEqual(this.sessionId, rerun.sessionId) && Intrinsics.areEqual(this.messageId, rerun.messageId);
        }

        public int hashCode() {
            return (this.sessionId.hashCode() * 31) + this.messageId.hashCode();
        }

        public String toString() {
            return "Rerun(sessionId=" + this.sessionId + ", messageId=" + this.messageId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rerun(String sessionId, String messageId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            this.sessionId = sessionId;
            this.messageId = messageId;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTarget$ChildOfCurrent;", "Lcom/openminis/app/agent/jobs/AgentJobTarget;", "parentSessionId", "", "parentToolUseId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getParentSessionId", "()Ljava/lang/String;", "getParentToolUseId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ChildOfCurrent extends AgentJobTarget {
        public static final int $stable = 0;
        private final String parentSessionId;
        private final String parentToolUseId;

        public static /* synthetic */ ChildOfCurrent copy$default(ChildOfCurrent childOfCurrent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = childOfCurrent.parentSessionId;
            }
            if ((i & 2) != 0) {
                str2 = childOfCurrent.parentToolUseId;
            }
            return childOfCurrent.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParentSessionId() {
            return this.parentSessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParentToolUseId() {
            return this.parentToolUseId;
        }

        public final ChildOfCurrent copy(String parentSessionId, String parentToolUseId) {
            Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
            return new ChildOfCurrent(parentSessionId, parentToolUseId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChildOfCurrent)) {
                return false;
            }
            ChildOfCurrent childOfCurrent = (ChildOfCurrent) other;
            return Intrinsics.areEqual(this.parentSessionId, childOfCurrent.parentSessionId) && Intrinsics.areEqual(this.parentToolUseId, childOfCurrent.parentToolUseId);
        }

        public int hashCode() {
            return (this.parentSessionId.hashCode() * 31) + (this.parentToolUseId == null ? 0 : this.parentToolUseId.hashCode());
        }

        public String toString() {
            return "ChildOfCurrent(parentSessionId=" + this.parentSessionId + ", parentToolUseId=" + this.parentToolUseId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChildOfCurrent(String parentSessionId, String parentToolUseId) {
            super(null);
            Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
            this.parentSessionId = parentSessionId;
            this.parentToolUseId = parentToolUseId;
        }

        public final String getParentSessionId() {
            return this.parentSessionId;
        }

        public final String getParentToolUseId() {
            return this.parentToolUseId;
        }
    }

    public final boolean isChildOfCurrent() {
        return this instanceof ChildOfCurrent;
    }

    public final String getParentSessionIdOrNull() {
        ChildOfCurrent childOfCurrent = this instanceof ChildOfCurrent ? (ChildOfCurrent) this : null;
        if (childOfCurrent != null) {
            return childOfCurrent.getParentSessionId();
        }
        return null;
    }

    public final String getLogLabel() {
        String strTake;
        if (Intrinsics.areEqual(this, New.INSTANCE)) {
            return "new";
        }
        if (this instanceof FollowUp) {
            return "followUp(" + StringsKt.take(((FollowUp) this).getSessionId(), 8) + ")";
        }
        if (this instanceof Rerun) {
            return "rerun(" + StringsKt.take(((Rerun) this).getSessionId(), 8) + "/" + StringsKt.take(((Rerun) this).getMessageId(), 8) + ")";
        }
        if (!(this instanceof ChildOfCurrent)) {
            throw new NoWhenBranchMatchedException();
        }
        String strTake2 = StringsKt.take(((ChildOfCurrent) this).getParentSessionId(), 8);
        String parentToolUseId = ((ChildOfCurrent) this).getParentToolUseId();
        if (parentToolUseId == null || (strTake = StringsKt.take(parentToolUseId, 8)) == null) {
            strTake = "-";
        }
        return "childOfCurrent(" + strTake2 + " tool=" + strTake + ")";
    }
}

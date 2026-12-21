package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.AgentJobState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J0\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentRunClock;", "", "startedAtMs", "", "finishedAtMs", "jobIsLive", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Z)V", "getStartedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFinishedAtMs", "getJobIsLive", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Z)Lcom/openminis/app/ui/chat/SubAgentRunClock;", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubAgentRunClock {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long finishedAtMs;
    private final boolean jobIsLive;
    private final Long startedAtMs;

    public SubAgentRunClock() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ SubAgentRunClock copy$default(SubAgentRunClock subAgentRunClock, Long l, Long l2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            l = subAgentRunClock.startedAtMs;
        }
        if ((i & 2) != 0) {
            l2 = subAgentRunClock.finishedAtMs;
        }
        if ((i & 4) != 0) {
            z = subAgentRunClock.jobIsLive;
        }
        return subAgentRunClock.copy(l, l2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getFinishedAtMs() {
        return this.finishedAtMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getJobIsLive() {
        return this.jobIsLive;
    }

    public final SubAgentRunClock copy(Long startedAtMs, Long finishedAtMs, boolean jobIsLive) {
        return new SubAgentRunClock(startedAtMs, finishedAtMs, jobIsLive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubAgentRunClock)) {
            return false;
        }
        SubAgentRunClock subAgentRunClock = (SubAgentRunClock) other;
        return Intrinsics.areEqual(this.startedAtMs, subAgentRunClock.startedAtMs) && Intrinsics.areEqual(this.finishedAtMs, subAgentRunClock.finishedAtMs) && this.jobIsLive == subAgentRunClock.jobIsLive;
    }

    public int hashCode() {
        return ((((this.startedAtMs == null ? 0 : this.startedAtMs.hashCode()) * 31) + (this.finishedAtMs != null ? this.finishedAtMs.hashCode() : 0)) * 31) + Boolean.hashCode(this.jobIsLive);
    }

    public String toString() {
        return "SubAgentRunClock(startedAtMs=" + this.startedAtMs + ", finishedAtMs=" + this.finishedAtMs + ", jobIsLive=" + this.jobIsLive + ")";
    }

    public SubAgentRunClock(Long startedAtMs, Long finishedAtMs, boolean jobIsLive) {
        this.startedAtMs = startedAtMs;
        this.finishedAtMs = finishedAtMs;
        this.jobIsLive = jobIsLive;
    }

    public /* synthetic */ SubAgentRunClock(Long l, Long l2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? false : z);
    }

    public final Long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final Long getFinishedAtMs() {
        return this.finishedAtMs;
    }

    public final boolean getJobIsLive() {
        return this.jobIsLive;
    }

    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentRunClock$Companion;", "", "<init>", "()V", "read", "Lcom/openminis/app/ui/chat/SubAgentRunClock;", "childSessionId", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubAgentRunClock read(String childSessionId, AssistantBlock block) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(block, "block");
            AgentJob job = childSessionId != null ? AgentJobRegistry.INSTANCE.jobForSession(childSessionId) : null;
            boolean z = true;
            if (job == null || (lValueOf = job.getStartedAtMs()) == null) {
                lValueOf = Long.valueOf(block.getStartTimeMs());
                long it = lValueOf.longValue();
                if (!(it > 0)) {
                    lValueOf = null;
                }
            }
            Long finishedAtMs = job != null ? job.getFinishedAtMs() : null;
            if (job == null || (job.getState() != AgentJobState.RUNNING && job.getState() != AgentJobState.PENDING)) {
                z = false;
            }
            return new SubAgentRunClock(lValueOf, finishedAtMs, z);
        }
    }
}

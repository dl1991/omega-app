package com.openminis.app.agent.jobs;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AgentJobRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "", "<init>", "()V", "logLabel", "", "getLogLabel", "()Ljava/lang/String;", "Immediate", "Once", "Loop", "OnCompletion", "Lcom/openminis/app/agent/jobs/AgentJobTrigger$Immediate;", "Lcom/openminis/app/agent/jobs/AgentJobTrigger$Loop;", "Lcom/openminis/app/agent/jobs/AgentJobTrigger$OnCompletion;", "Lcom/openminis/app/agent/jobs/AgentJobTrigger$Once;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AgentJobTrigger {
    public static final int $stable = 0;

    public /* synthetic */ AgentJobTrigger(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTrigger$Immediate;", "Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Immediate extends AgentJobTrigger {
        public static final int $stable = 0;
        public static final Immediate INSTANCE = new Immediate();

        private Immediate() {
            super(null);
        }
    }

    private AgentJobTrigger() {
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTrigger$Once;", "Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "afterMs", "", "<init>", "(J)V", "getAfterMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Once extends AgentJobTrigger {
        public static final int $stable = 0;
        private final long afterMs;

        public static /* synthetic */ Once copy$default(Once once, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = once.afterMs;
            }
            return once.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAfterMs() {
            return this.afterMs;
        }

        public final Once copy(long afterMs) {
            return new Once(afterMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Once) && this.afterMs == ((Once) other).afterMs;
        }

        public int hashCode() {
            return Long.hashCode(this.afterMs);
        }

        public String toString() {
            return "Once(afterMs=" + this.afterMs + ")";
        }

        public Once(long afterMs) {
            super(null);
            this.afterMs = afterMs;
        }

        public final long getAfterMs() {
            return this.afterMs;
        }
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTrigger$Loop;", "Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "intervalMs", "", "count", "", "<init>", "(JLjava/lang/Integer;)V", "getIntervalMs", "()J", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(JLjava/lang/Integer;)Lcom/openminis/app/agent/jobs/AgentJobTrigger$Loop;", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Loop extends AgentJobTrigger {
        public static final int $stable = 0;
        private final Integer count;
        private final long intervalMs;

        public static /* synthetic */ Loop copy$default(Loop loop, long j, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                j = loop.intervalMs;
            }
            if ((i & 2) != 0) {
                num = loop.count;
            }
            return loop.copy(j, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getIntervalMs() {
            return this.intervalMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCount() {
            return this.count;
        }

        public final Loop copy(long intervalMs, Integer count) {
            return new Loop(intervalMs, count);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loop)) {
                return false;
            }
            Loop loop = (Loop) other;
            return this.intervalMs == loop.intervalMs && Intrinsics.areEqual(this.count, loop.count);
        }

        public int hashCode() {
            return (Long.hashCode(this.intervalMs) * 31) + (this.count == null ? 0 : this.count.hashCode());
        }

        public String toString() {
            return "Loop(intervalMs=" + this.intervalMs + ", count=" + this.count + ")";
        }

        public Loop(long intervalMs, Integer count) {
            super(null);
            this.intervalMs = intervalMs;
            this.count = count;
        }

        public final Integer getCount() {
            return this.count;
        }

        public final long getIntervalMs() {
            return this.intervalMs;
        }
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobTrigger$OnCompletion;", "Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "ofJobId", "", "<init>", "(Ljava/lang/String;)V", "getOfJobId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnCompletion extends AgentJobTrigger {
        public static final int $stable = 0;
        private final String ofJobId;

        public static /* synthetic */ OnCompletion copy$default(OnCompletion onCompletion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onCompletion.ofJobId;
            }
            return onCompletion.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfJobId() {
            return this.ofJobId;
        }

        public final OnCompletion copy(String ofJobId) {
            Intrinsics.checkNotNullParameter(ofJobId, "ofJobId");
            return new OnCompletion(ofJobId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnCompletion) && Intrinsics.areEqual(this.ofJobId, ((OnCompletion) other).ofJobId);
        }

        public int hashCode() {
            return this.ofJobId.hashCode();
        }

        public String toString() {
            return "OnCompletion(ofJobId=" + this.ofJobId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCompletion(String ofJobId) {
            super(null);
            Intrinsics.checkNotNullParameter(ofJobId, "ofJobId");
            this.ofJobId = ofJobId;
        }

        public final String getOfJobId() {
            return this.ofJobId;
        }
    }

    public final String getLogLabel() {
        if (Intrinsics.areEqual(this, Immediate.INSTANCE)) {
            return "immediate";
        }
        if (this instanceof Once) {
            return "once(+" + (((Once) this).getAfterMs() / ((long) 1000)) + "s)";
        }
        if (!(this instanceof Loop)) {
            if (!(this instanceof OnCompletion)) {
                throw new NoWhenBranchMatchedException();
            }
            return "onCompletion(" + StringsKt.take(((OnCompletion) this).getOfJobId(), 8) + ")";
        }
        long intervalMs = ((Loop) this).getIntervalMs() / ((long) 1000);
        Object count = ((Loop) this).getCount();
        if (count == null) {
            count = "∞";
        }
        return "loop(" + intervalMs + "s×" + count + ")";
    }
}

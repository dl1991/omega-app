package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoveryPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/shell/RecoveryDecision;", "", "Healthy", "Try", "Wait", "Stop", "Lcom/mibot/core/shell/RecoveryDecision$Healthy;", "Lcom/mibot/core/shell/RecoveryDecision$Stop;", "Lcom/mibot/core/shell/RecoveryDecision$Try;", "Lcom/mibot/core/shell/RecoveryDecision$Wait;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RecoveryDecision {

    /* JADX INFO: compiled from: RecoveryPolicy.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/RecoveryDecision$Healthy;", "Lcom/mibot/core/shell/RecoveryDecision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Healthy implements RecoveryDecision {
        public static final Healthy INSTANCE = new Healthy();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Healthy)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1716766589;
        }

        public String toString() {
            return "Healthy";
        }

        private Healthy() {
        }
    }

    /* JADX INFO: compiled from: RecoveryPolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/shell/RecoveryDecision$Try;", "Lcom/mibot/core/shell/RecoveryDecision;", "delayMs", "", "<init>", "(J)V", "getDelayMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Try implements RecoveryDecision {
        private final long delayMs;

        public static /* synthetic */ Try copy$default(Try r0, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = r0.delayMs;
            }
            return r0.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        public final Try copy(long delayMs) {
            return new Try(delayMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Try) && this.delayMs == ((Try) other).delayMs;
        }

        public int hashCode() {
            return Long.hashCode(this.delayMs);
        }

        public String toString() {
            return "Try(delayMs=" + this.delayMs + ")";
        }

        public Try(long delayMs) {
            this.delayMs = delayMs;
        }

        public final long getDelayMs() {
            return this.delayMs;
        }
    }

    /* JADX INFO: compiled from: RecoveryPolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/shell/RecoveryDecision$Wait;", "Lcom/mibot/core/shell/RecoveryDecision;", "delayMs", "", "<init>", "(J)V", "getDelayMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Wait implements RecoveryDecision {
        private final long delayMs;

        public static /* synthetic */ Wait copy$default(Wait wait, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = wait.delayMs;
            }
            return wait.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        public final Wait copy(long delayMs) {
            return new Wait(delayMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Wait) && this.delayMs == ((Wait) other).delayMs;
        }

        public int hashCode() {
            return Long.hashCode(this.delayMs);
        }

        public String toString() {
            return "Wait(delayMs=" + this.delayMs + ")";
        }

        public Wait(long delayMs) {
            this.delayMs = delayMs;
        }

        public final long getDelayMs() {
            return this.delayMs;
        }
    }

    /* JADX INFO: compiled from: RecoveryPolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/shell/RecoveryDecision$Stop;", "Lcom/mibot/core/shell/RecoveryDecision;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/shell/StopReason;", "<init>", "(Lcom/mibot/core/shell/StopReason;)V", "getReason", "()Lcom/mibot/core/shell/StopReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Stop implements RecoveryDecision {
        private final StopReason reason;

        public static /* synthetic */ Stop copy$default(Stop stop, StopReason stopReason, int i, Object obj) {
            if ((i & 1) != 0) {
                stopReason = stop.reason;
            }
            return stop.copy(stopReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StopReason getReason() {
            return this.reason;
        }

        public final Stop copy(StopReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Stop(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stop) && this.reason == ((Stop) other).reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Stop(reason=" + this.reason + ")";
        }

        public Stop(StopReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final StopReason getReason() {
            return this.reason;
        }
    }
}

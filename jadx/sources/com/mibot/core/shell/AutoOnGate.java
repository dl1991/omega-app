package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/shell/AutoOnGate;", "", "Act", "Wait", "Skip", "Lcom/mibot/core/shell/AutoOnGate$Act;", "Lcom/mibot/core/shell/AutoOnGate$Skip;", "Lcom/mibot/core/shell/AutoOnGate$Wait;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AutoOnGate {

    /* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/AutoOnGate$Act;", "Lcom/mibot/core/shell/AutoOnGate;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Act implements AutoOnGate {
        public static final Act INSTANCE = new Act();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Act)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1930121082;
        }

        public String toString() {
            return "Act";
        }

        private Act() {
        }
    }

    /* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/shell/AutoOnGate$Wait;", "Lcom/mibot/core/shell/AutoOnGate;", "ms", "", "<init>", "(J)V", "getMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Wait implements AutoOnGate {
        private final long ms;

        public static /* synthetic */ Wait copy$default(Wait wait, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = wait.ms;
            }
            return wait.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getMs() {
            return this.ms;
        }

        public final Wait copy(long ms) {
            return new Wait(ms);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Wait) && this.ms == ((Wait) other).ms;
        }

        public int hashCode() {
            return Long.hashCode(this.ms);
        }

        public String toString() {
            return "Wait(ms=" + this.ms + ")";
        }

        public Wait(long ms) {
            this.ms = ms;
        }

        public final long getMs() {
            return this.ms;
        }
    }

    /* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/shell/AutoOnGate$Skip;", "Lcom/mibot/core/shell/AutoOnGate;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/shell/AutoOnSkip;", "<init>", "(Lcom/mibot/core/shell/AutoOnSkip;)V", "getReason", "()Lcom/mibot/core/shell/AutoOnSkip;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Skip implements AutoOnGate {
        private final AutoOnSkip reason;

        public static /* synthetic */ Skip copy$default(Skip skip, AutoOnSkip autoOnSkip, int i, Object obj) {
            if ((i & 1) != 0) {
                autoOnSkip = skip.reason;
            }
            return skip.copy(autoOnSkip);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AutoOnSkip getReason() {
            return this.reason;
        }

        public final Skip copy(AutoOnSkip reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Skip(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Skip) && this.reason == ((Skip) other).reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Skip(reason=" + this.reason + ")";
        }

        public Skip(AutoOnSkip reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final AutoOnSkip getReason() {
            return this.reason;
        }
    }
}

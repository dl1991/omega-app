package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxPort.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxStatus;", "", "Unsupported", "NotInstalled", "Installing", "Ready", "Broken", "Lcom/mibot/core/cap/sandbox/SandboxStatus$Broken;", "Lcom/mibot/core/cap/sandbox/SandboxStatus$Installing;", "Lcom/mibot/core/cap/sandbox/SandboxStatus$NotInstalled;", "Lcom/mibot/core/cap/sandbox/SandboxStatus$Ready;", "Lcom/mibot/core/cap/sandbox/SandboxStatus$Unsupported;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxStatus {

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxStatus$Unsupported;", "Lcom/mibot/core/cap/sandbox/SandboxStatus;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unsupported implements SandboxStatus {
        private final String reason;

        public static /* synthetic */ Unsupported copy$default(Unsupported unsupported, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unsupported.reason;
            }
            return unsupported.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Unsupported copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Unsupported(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unsupported) && Intrinsics.areEqual(this.reason, ((Unsupported) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Unsupported(reason=" + this.reason + ")";
        }

        public Unsupported(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxStatus$NotInstalled;", "Lcom/mibot/core/cap/sandbox/SandboxStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotInstalled implements SandboxStatus {
        public static final NotInstalled INSTANCE = new NotInstalled();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotInstalled)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1228990786;
        }

        public String toString() {
            return "NotInstalled";
        }

        private NotInstalled() {
        }
    }

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxStatus$Installing;", "Lcom/mibot/core/cap/sandbox/SandboxStatus;", "percent", "", "step", "", "<init>", "(ILjava/lang/String;)V", "getPercent", "()I", "getStep", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Installing implements SandboxStatus {
        private final int percent;
        private final String step;

        public static /* synthetic */ Installing copy$default(Installing installing, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = installing.percent;
            }
            if ((i2 & 2) != 0) {
                str = installing.step;
            }
            return installing.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPercent() {
            return this.percent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStep() {
            return this.step;
        }

        public final Installing copy(int percent, String step) {
            Intrinsics.checkNotNullParameter(step, "step");
            return new Installing(percent, step);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Installing)) {
                return false;
            }
            Installing installing = (Installing) other;
            return this.percent == installing.percent && Intrinsics.areEqual(this.step, installing.step);
        }

        public int hashCode() {
            return (Integer.hashCode(this.percent) * 31) + this.step.hashCode();
        }

        public String toString() {
            return "Installing(percent=" + this.percent + ", step=" + this.step + ")";
        }

        public Installing(int percent, String step) {
            Intrinsics.checkNotNullParameter(step, "step");
            this.percent = percent;
            this.step = step;
        }

        public final int getPercent() {
            return this.percent;
        }

        public final String getStep() {
            return this.step;
        }
    }

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxStatus$Ready;", "Lcom/mibot/core/cap/sandbox/SandboxStatus;", Routes.NETWORK, "", "<init>", "(Z)V", "getNetwork", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ready implements SandboxStatus {
        private final boolean network;

        public static /* synthetic */ Ready copy$default(Ready ready, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = ready.network;
            }
            return ready.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getNetwork() {
            return this.network;
        }

        public final Ready copy(boolean network) {
            return new Ready(network);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && this.network == ((Ready) other).network;
        }

        public int hashCode() {
            return Boolean.hashCode(this.network);
        }

        public String toString() {
            return "Ready(network=" + this.network + ")";
        }

        public Ready(boolean network) {
            this.network = network;
        }

        public final boolean getNetwork() {
            return this.network;
        }
    }

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxStatus$Broken;", "Lcom/mibot/core/cap/sandbox/SandboxStatus;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Broken implements SandboxStatus {
        private final String reason;

        public static /* synthetic */ Broken copy$default(Broken broken, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = broken.reason;
            }
            return broken.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Broken copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Broken(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Broken) && Intrinsics.areEqual(this.reason, ((Broken) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Broken(reason=" + this.reason + ")";
        }

        public Broken(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }
}

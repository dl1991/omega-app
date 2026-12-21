package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuiltinShell.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellStatus;", "", "NotPaired", "WirelessDebuggingOff", "Connecting", "Running", "Failed", "Lcom/mibot/core/shell/BuiltinShellStatus$Connecting;", "Lcom/mibot/core/shell/BuiltinShellStatus$Failed;", "Lcom/mibot/core/shell/BuiltinShellStatus$NotPaired;", "Lcom/mibot/core/shell/BuiltinShellStatus$Running;", "Lcom/mibot/core/shell/BuiltinShellStatus$WirelessDebuggingOff;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BuiltinShellStatus {

    /* JADX INFO: compiled from: BuiltinShell.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellStatus$NotPaired;", "Lcom/mibot/core/shell/BuiltinShellStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotPaired implements BuiltinShellStatus {
        public static final NotPaired INSTANCE = new NotPaired();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotPaired)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1222559322;
        }

        public String toString() {
            return "NotPaired";
        }

        private NotPaired() {
        }
    }

    /* JADX INFO: compiled from: BuiltinShell.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellStatus$WirelessDebuggingOff;", "Lcom/mibot/core/shell/BuiltinShellStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WirelessDebuggingOff implements BuiltinShellStatus {
        public static final WirelessDebuggingOff INSTANCE = new WirelessDebuggingOff();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WirelessDebuggingOff)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1238756111;
        }

        public String toString() {
            return "WirelessDebuggingOff";
        }

        private WirelessDebuggingOff() {
        }
    }

    /* JADX INFO: compiled from: BuiltinShell.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellStatus$Connecting;", "Lcom/mibot/core/shell/BuiltinShellStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Connecting implements BuiltinShellStatus {
        public static final Connecting INSTANCE = new Connecting();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connecting)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 503700426;
        }

        public String toString() {
            return "Connecting";
        }

        private Connecting() {
        }
    }

    /* JADX INFO: compiled from: BuiltinShell.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellStatus$Running;", "Lcom/mibot/core/shell/BuiltinShellStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Running implements BuiltinShellStatus {
        public static final Running INSTANCE = new Running();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Running)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1354179053;
        }

        public String toString() {
            return "Running";
        }

        private Running() {
        }
    }

    /* JADX INFO: compiled from: BuiltinShell.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellStatus$Failed;", "Lcom/mibot/core/shell/BuiltinShellStatus;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/shell/BuiltinShellFailure;", "fix", "Lcom/mibot/core/shell/BuiltinShellFix;", "<init>", "(Lcom/mibot/core/shell/BuiltinShellFailure;Lcom/mibot/core/shell/BuiltinShellFix;)V", "getReason", "()Lcom/mibot/core/shell/BuiltinShellFailure;", "getFix", "()Lcom/mibot/core/shell/BuiltinShellFix;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements BuiltinShellStatus {
        private final BuiltinShellFix fix;
        private final BuiltinShellFailure reason;

        public static /* synthetic */ Failed copy$default(Failed failed, BuiltinShellFailure builtinShellFailure, BuiltinShellFix builtinShellFix, int i, Object obj) {
            if ((i & 1) != 0) {
                builtinShellFailure = failed.reason;
            }
            if ((i & 2) != 0) {
                builtinShellFix = failed.fix;
            }
            return failed.copy(builtinShellFailure, builtinShellFix);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BuiltinShellFailure getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BuiltinShellFix getFix() {
            return this.fix;
        }

        public final Failed copy(BuiltinShellFailure reason, BuiltinShellFix fix) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(fix, "fix");
            return new Failed(reason, fix);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.reason == failed.reason && this.fix == failed.fix;
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + this.fix.hashCode();
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ", fix=" + this.fix + ")";
        }

        public Failed(BuiltinShellFailure reason, BuiltinShellFix fix) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(fix, "fix");
            this.reason = reason;
            this.fix = fix;
        }

        public /* synthetic */ Failed(BuiltinShellFailure builtinShellFailure, BuiltinShellFix builtinShellFix, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(builtinShellFailure, (i & 2) != 0 ? builtinShellFailure.getDefaultFix() : builtinShellFix);
        }

        public final BuiltinShellFix getFix() {
            return this.fix;
        }

        public final BuiltinShellFailure getReason() {
            return this.reason;
        }
    }
}

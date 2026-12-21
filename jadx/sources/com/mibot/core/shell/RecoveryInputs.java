package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoveryPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/shell/RecoveryInputs;", "", "paired", "", "wirelessDebugging", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/shell/BuiltinShellStatus;", "<init>", "(ZLjava/lang/Boolean;Lcom/mibot/core/shell/BuiltinShellStatus;)V", "getPaired", "()Z", "getWirelessDebugging", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatus", "()Lcom/mibot/core/shell/BuiltinShellStatus;", "component1", "component2", "component3", "copy", "(ZLjava/lang/Boolean;Lcom/mibot/core/shell/BuiltinShellStatus;)Lcom/mibot/core/shell/RecoveryInputs;", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecoveryInputs {
    private final boolean paired;
    private final BuiltinShellStatus status;
    private final Boolean wirelessDebugging;

    public static /* synthetic */ RecoveryInputs copy$default(RecoveryInputs recoveryInputs, boolean z, Boolean bool, BuiltinShellStatus builtinShellStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            z = recoveryInputs.paired;
        }
        if ((i & 2) != 0) {
            bool = recoveryInputs.wirelessDebugging;
        }
        if ((i & 4) != 0) {
            builtinShellStatus = recoveryInputs.status;
        }
        return recoveryInputs.copy(z, bool, builtinShellStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPaired() {
        return this.paired;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BuiltinShellStatus getStatus() {
        return this.status;
    }

    public final RecoveryInputs copy(boolean paired, Boolean wirelessDebugging, BuiltinShellStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new RecoveryInputs(paired, wirelessDebugging, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecoveryInputs)) {
            return false;
        }
        RecoveryInputs recoveryInputs = (RecoveryInputs) other;
        return this.paired == recoveryInputs.paired && Intrinsics.areEqual(this.wirelessDebugging, recoveryInputs.wirelessDebugging) && Intrinsics.areEqual(this.status, recoveryInputs.status);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.paired) * 31) + (this.wirelessDebugging == null ? 0 : this.wirelessDebugging.hashCode())) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "RecoveryInputs(paired=" + this.paired + ", wirelessDebugging=" + this.wirelessDebugging + ", status=" + this.status + ")";
    }

    public RecoveryInputs(boolean paired, Boolean wirelessDebugging, BuiltinShellStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.paired = paired;
        this.wirelessDebugging = wirelessDebugging;
        this.status = status;
    }

    public final boolean getPaired() {
        return this.paired;
    }

    public final Boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    public final BuiltinShellStatus getStatus() {
        return this.status;
    }
}

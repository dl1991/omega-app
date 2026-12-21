package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/shell/PairingScreenReading;", "", "code", "", "port", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getCode", "()Ljava/lang/String;", "getPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/mibot/core/shell/PairingScreenReading;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PairingScreenReading {
    private final String code;
    private final Integer port;

    public static /* synthetic */ PairingScreenReading copy$default(PairingScreenReading pairingScreenReading, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pairingScreenReading.code;
        }
        if ((i & 2) != 0) {
            num = pairingScreenReading.port;
        }
        return pairingScreenReading.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPort() {
        return this.port;
    }

    public final PairingScreenReading copy(String code, Integer port) {
        return new PairingScreenReading(code, port);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairingScreenReading)) {
            return false;
        }
        PairingScreenReading pairingScreenReading = (PairingScreenReading) other;
        return Intrinsics.areEqual(this.code, pairingScreenReading.code) && Intrinsics.areEqual(this.port, pairingScreenReading.port);
    }

    public int hashCode() {
        return ((this.code == null ? 0 : this.code.hashCode()) * 31) + (this.port != null ? this.port.hashCode() : 0);
    }

    public String toString() {
        return "PairingScreenReading(code=" + this.code + ", port=" + this.port + ")";
    }

    public PairingScreenReading(String code, Integer port) {
        this.code = code;
        this.port = port;
    }

    public final String getCode() {
        return this.code;
    }

    public final Integer getPort() {
        return this.port;
    }
}

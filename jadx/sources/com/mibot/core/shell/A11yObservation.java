package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessibilityRepair.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/shell/A11yObservation;", "", "enabled", "", "connected", "<init>", "(ZZ)V", "getEnabled", "()Z", "getConnected", "stuck", "getStuck", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class A11yObservation {
    private final boolean connected;
    private final boolean enabled;

    public static /* synthetic */ A11yObservation copy$default(A11yObservation a11yObservation, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = a11yObservation.enabled;
        }
        if ((i & 2) != 0) {
            z2 = a11yObservation.connected;
        }
        return a11yObservation.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getConnected() {
        return this.connected;
    }

    public final A11yObservation copy(boolean enabled, boolean connected) {
        return new A11yObservation(enabled, connected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof A11yObservation)) {
            return false;
        }
        A11yObservation a11yObservation = (A11yObservation) other;
        return this.enabled == a11yObservation.enabled && this.connected == a11yObservation.connected;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.enabled) * 31) + Boolean.hashCode(this.connected);
    }

    public String toString() {
        return "A11yObservation(enabled=" + this.enabled + ", connected=" + this.connected + ")";
    }

    public A11yObservation(boolean enabled, boolean connected) {
        this.enabled = enabled;
        this.connected = connected;
    }

    public final boolean getConnected() {
        return this.connected;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getStuck() {
        return !this.connected;
    }
}

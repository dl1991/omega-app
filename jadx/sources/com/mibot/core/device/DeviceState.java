package com.mibot.core.device;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006!"}, d2 = {"Lcom/mibot/core/device/DeviceState;", "", "interactive", "", "keyguardShowing", "deviceLocked", "secure", "helperAvailable", "userUnlocked", "<init>", "(ZZZZZZ)V", "getInteractive", "()Z", "getKeyguardShowing", "getDeviceLocked", "getSecure", "getHelperAvailable", "getUserUnlocked", "ready", "getReady", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceState {
    private final boolean deviceLocked;
    private final boolean helperAvailable;
    private final boolean interactive;
    private final boolean keyguardShowing;
    private final boolean secure;
    private final boolean userUnlocked;

    public static /* synthetic */ DeviceState copy$default(DeviceState deviceState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deviceState.interactive;
        }
        if ((i & 2) != 0) {
            z2 = deviceState.keyguardShowing;
        }
        boolean z7 = z2;
        if ((i & 4) != 0) {
            z3 = deviceState.deviceLocked;
        }
        boolean z8 = z3;
        if ((i & 8) != 0) {
            z4 = deviceState.secure;
        }
        boolean z9 = z4;
        if ((i & 16) != 0) {
            z5 = deviceState.helperAvailable;
        }
        boolean z10 = z5;
        if ((i & 32) != 0) {
            z6 = deviceState.userUnlocked;
        }
        return deviceState.copy(z, z7, z8, z9, z10, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getInteractive() {
        return this.interactive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getKeyguardShowing() {
        return this.keyguardShowing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDeviceLocked() {
        return this.deviceLocked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSecure() {
        return this.secure;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHelperAvailable() {
        return this.helperAvailable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getUserUnlocked() {
        return this.userUnlocked;
    }

    public final DeviceState copy(boolean interactive, boolean keyguardShowing, boolean deviceLocked, boolean secure, boolean helperAvailable, boolean userUnlocked) {
        return new DeviceState(interactive, keyguardShowing, deviceLocked, secure, helperAvailable, userUnlocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceState)) {
            return false;
        }
        DeviceState deviceState = (DeviceState) other;
        return this.interactive == deviceState.interactive && this.keyguardShowing == deviceState.keyguardShowing && this.deviceLocked == deviceState.deviceLocked && this.secure == deviceState.secure && this.helperAvailable == deviceState.helperAvailable && this.userUnlocked == deviceState.userUnlocked;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.interactive) * 31) + Boolean.hashCode(this.keyguardShowing)) * 31) + Boolean.hashCode(this.deviceLocked)) * 31) + Boolean.hashCode(this.secure)) * 31) + Boolean.hashCode(this.helperAvailable)) * 31) + Boolean.hashCode(this.userUnlocked);
    }

    public String toString() {
        return "DeviceState(interactive=" + this.interactive + ", keyguardShowing=" + this.keyguardShowing + ", deviceLocked=" + this.deviceLocked + ", secure=" + this.secure + ", helperAvailable=" + this.helperAvailable + ", userUnlocked=" + this.userUnlocked + ")";
    }

    public DeviceState(boolean interactive, boolean keyguardShowing, boolean deviceLocked, boolean secure, boolean helperAvailable, boolean userUnlocked) {
        this.interactive = interactive;
        this.keyguardShowing = keyguardShowing;
        this.deviceLocked = deviceLocked;
        this.secure = secure;
        this.helperAvailable = helperAvailable;
        this.userUnlocked = userUnlocked;
    }

    public final boolean getDeviceLocked() {
        return this.deviceLocked;
    }

    public final boolean getInteractive() {
        return this.interactive;
    }

    public final boolean getKeyguardShowing() {
        return this.keyguardShowing;
    }

    public final boolean getHelperAvailable() {
        return this.helperAvailable;
    }

    public final boolean getSecure() {
        return this.secure;
    }

    public final boolean getUserUnlocked() {
        return this.userUnlocked;
    }

    public final boolean getReady() {
        return this.interactive && !this.keyguardShowing && !this.deviceLocked && this.userUnlocked;
    }
}

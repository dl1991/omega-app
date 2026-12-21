package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.RemoteOwnership;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperHandoff.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/shell/NonceSlots;", "", "resume", "", "launch", "launchAt", "", RemoteOwnership.USB, "usbAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;J)V", "getResume", "()Ljava/lang/String;", "getLaunch", "getLaunchAt", "()J", "getUsb", "getUsbAt", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NonceSlots {
    private final String launch;
    private final long launchAt;
    private final String resume;
    private final String usb;
    private final long usbAt;

    public NonceSlots() {
        this(null, null, 0L, null, 0L, 31, null);
    }

    public static /* synthetic */ NonceSlots copy$default(NonceSlots nonceSlots, String str, String str2, long j, String str3, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nonceSlots.resume;
        }
        if ((i & 2) != 0) {
            str2 = nonceSlots.launch;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            j = nonceSlots.launchAt;
        }
        long j3 = j;
        if ((i & 8) != 0) {
            str3 = nonceSlots.usb;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            j2 = nonceSlots.usbAt;
        }
        return nonceSlots.copy(str, str4, j3, str5, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResume() {
        return this.resume;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLaunch() {
        return this.launch;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getLaunchAt() {
        return this.launchAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUsb() {
        return this.usb;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUsbAt() {
        return this.usbAt;
    }

    public final NonceSlots copy(String resume, String launch, long launchAt, String usb, long usbAt) {
        return new NonceSlots(resume, launch, launchAt, usb, usbAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NonceSlots)) {
            return false;
        }
        NonceSlots nonceSlots = (NonceSlots) other;
        return Intrinsics.areEqual(this.resume, nonceSlots.resume) && Intrinsics.areEqual(this.launch, nonceSlots.launch) && this.launchAt == nonceSlots.launchAt && Intrinsics.areEqual(this.usb, nonceSlots.usb) && this.usbAt == nonceSlots.usbAt;
    }

    public int hashCode() {
        return ((((((((this.resume == null ? 0 : this.resume.hashCode()) * 31) + (this.launch == null ? 0 : this.launch.hashCode())) * 31) + Long.hashCode(this.launchAt)) * 31) + (this.usb != null ? this.usb.hashCode() : 0)) * 31) + Long.hashCode(this.usbAt);
    }

    public String toString() {
        return "NonceSlots(resume=" + this.resume + ", launch=" + this.launch + ", launchAt=" + this.launchAt + ", usb=" + this.usb + ", usbAt=" + this.usbAt + ")";
    }

    public NonceSlots(String resume, String launch, long launchAt, String usb, long usbAt) {
        this.resume = resume;
        this.launch = launch;
        this.launchAt = launchAt;
        this.usb = usb;
        this.usbAt = usbAt;
    }

    public /* synthetic */ NonceSlots(String str, String str2, long j, String str3, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0L : j, (i & 8) == 0 ? str3 : null, (i & 16) != 0 ? 0L : j2);
    }

    public final String getLaunch() {
        return this.launch;
    }

    public final long getLaunchAt() {
        return this.launchAt;
    }

    public final String getResume() {
        return this.resume;
    }

    public final String getUsb() {
        return this.usb;
    }

    public final long getUsbAt() {
        return this.usbAt;
    }
}

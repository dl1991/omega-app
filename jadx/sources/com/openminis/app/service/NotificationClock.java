package com.openminis.app.service;

import kotlin.Metadata;

/* JADX INFO: compiled from: AgentNotificationContent.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/service/NotificationClock;", "", "showWhen", "", "whenMs", "", "usesChronometer", "countDown", "<init>", "(ZJZZ)V", "getShowWhen", "()Z", "getWhenMs", "()J", "getUsesChronometer", "getCountDown", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NotificationClock {
    public static final int $stable = 0;
    private final boolean countDown;
    private final boolean showWhen;
    private final boolean usesChronometer;
    private final long whenMs;

    public static /* synthetic */ NotificationClock copy$default(NotificationClock notificationClock, boolean z, long j, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = notificationClock.showWhen;
        }
        if ((i & 2) != 0) {
            j = notificationClock.whenMs;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            z2 = notificationClock.usesChronometer;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            z3 = notificationClock.countDown;
        }
        return notificationClock.copy(z, j2, z4, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowWhen() {
        return this.showWhen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getWhenMs() {
        return this.whenMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUsesChronometer() {
        return this.usesChronometer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCountDown() {
        return this.countDown;
    }

    public final NotificationClock copy(boolean showWhen, long whenMs, boolean usesChronometer, boolean countDown) {
        return new NotificationClock(showWhen, whenMs, usesChronometer, countDown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationClock)) {
            return false;
        }
        NotificationClock notificationClock = (NotificationClock) other;
        return this.showWhen == notificationClock.showWhen && this.whenMs == notificationClock.whenMs && this.usesChronometer == notificationClock.usesChronometer && this.countDown == notificationClock.countDown;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.showWhen) * 31) + Long.hashCode(this.whenMs)) * 31) + Boolean.hashCode(this.usesChronometer)) * 31) + Boolean.hashCode(this.countDown);
    }

    public String toString() {
        return "NotificationClock(showWhen=" + this.showWhen + ", whenMs=" + this.whenMs + ", usesChronometer=" + this.usesChronometer + ", countDown=" + this.countDown + ")";
    }

    public NotificationClock(boolean showWhen, long whenMs, boolean usesChronometer, boolean countDown) {
        this.showWhen = showWhen;
        this.whenMs = whenMs;
        this.usesChronometer = usesChronometer;
        this.countDown = countDown;
    }

    public final boolean getShowWhen() {
        return this.showWhen;
    }

    public final long getWhenMs() {
        return this.whenMs;
    }

    public final boolean getUsesChronometer() {
        return this.usesChronometer;
    }

    public final boolean getCountDown() {
        return this.countDown;
    }
}

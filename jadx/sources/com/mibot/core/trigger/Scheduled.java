package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScheduleAdmin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/trigger/Scheduled;", "", "onTime", "", "userNotified", "<init>", "(ZZ)V", "getOnTime", "()Z", "getUserNotified", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Scheduled {
    private final boolean onTime;
    private final boolean userNotified;

    public static /* synthetic */ Scheduled copy$default(Scheduled scheduled, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = scheduled.onTime;
        }
        if ((i & 2) != 0) {
            z2 = scheduled.userNotified;
        }
        return scheduled.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOnTime() {
        return this.onTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUserNotified() {
        return this.userNotified;
    }

    public final Scheduled copy(boolean onTime, boolean userNotified) {
        return new Scheduled(onTime, userNotified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Scheduled)) {
            return false;
        }
        Scheduled scheduled = (Scheduled) other;
        return this.onTime == scheduled.onTime && this.userNotified == scheduled.userNotified;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.onTime) * 31) + Boolean.hashCode(this.userNotified);
    }

    public String toString() {
        return "Scheduled(onTime=" + this.onTime + ", userNotified=" + this.userNotified + ")";
    }

    public Scheduled(boolean onTime, boolean userNotified) {
        this.onTime = onTime;
        this.userNotified = userNotified;
    }

    public /* synthetic */ Scheduled(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? false : z2);
    }

    public final boolean getOnTime() {
        return this.onTime;
    }

    public final boolean getUserNotified() {
        return this.userNotified;
    }
}

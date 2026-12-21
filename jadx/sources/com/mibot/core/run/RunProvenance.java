package com.mibot.core.run;

import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunProvenance.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/run/RunProvenance;", "", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/mibot/core/run/RunOrigin;", "attendance", "Lcom/mibot/core/run/Attendance;", "<init>", "(Lcom/mibot/core/run/RunOrigin;Lcom/mibot/core/run/Attendance;)V", "getOrigin", "()Lcom/mibot/core/run/RunOrigin;", "getAttendance", "()Lcom/mibot/core/run/Attendance;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RunProvenance {
    private final Attendance attendance;
    private final RunOrigin origin;

    /* JADX WARN: Multi-variable type inference failed */
    public RunProvenance() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RunProvenance copy$default(RunProvenance runProvenance, RunOrigin runOrigin, Attendance attendance, int i, Object obj) {
        if ((i & 1) != 0) {
            runOrigin = runProvenance.origin;
        }
        if ((i & 2) != 0) {
            attendance = runProvenance.attendance;
        }
        return runProvenance.copy(runOrigin, attendance);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RunOrigin getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Attendance getAttendance() {
        return this.attendance;
    }

    public final RunProvenance copy(RunOrigin origin, Attendance attendance) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(attendance, "attendance");
        return new RunProvenance(origin, attendance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunProvenance)) {
            return false;
        }
        RunProvenance runProvenance = (RunProvenance) other;
        return this.origin == runProvenance.origin && this.attendance == runProvenance.attendance;
    }

    public int hashCode() {
        return (this.origin.hashCode() * 31) + this.attendance.hashCode();
    }

    public String toString() {
        return "RunProvenance(origin=" + this.origin + ", attendance=" + this.attendance + ")";
    }

    public RunProvenance(RunOrigin origin, Attendance attendance) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(attendance, "attendance");
        this.origin = origin;
        this.attendance = attendance;
    }

    public /* synthetic */ RunProvenance(RunOrigin runOrigin, Attendance attendance, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RunOrigin.Ui : runOrigin, (i & 2) != 0 ? Attendance.Present : attendance);
    }

    public final RunOrigin getOrigin() {
        return this.origin;
    }

    public final Attendance getAttendance() {
        return this.attendance;
    }
}

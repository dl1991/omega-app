package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/mibot/core/agent/ProgressMetric;", "", HintConstants.AUTOFILL_HINT_NAME, "", "done", "", "total", "boundary", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getBoundary", "reached", "", "getReached", "()Z", NotificationCompat.CATEGORY_EVENT, "Lcom/mibot/core/record/RunEvent$Progress;", "state", "Lcom/mibot/core/agent/RunProgress$Task;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/mibot/core/agent/ProgressMetric;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProgressMetric {
    private final String boundary;
    private final Integer done;
    private final String name;
    private final Integer total;

    public static /* synthetic */ ProgressMetric copy$default(ProgressMetric progressMetric, String str, Integer num, Integer num2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = progressMetric.name;
        }
        if ((i & 2) != 0) {
            num = progressMetric.done;
        }
        if ((i & 4) != 0) {
            num2 = progressMetric.total;
        }
        if ((i & 8) != 0) {
            str2 = progressMetric.boundary;
        }
        return progressMetric.copy(str, num, num2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDone() {
        return this.done;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBoundary() {
        return this.boundary;
    }

    public final ProgressMetric copy(String name, Integer done, Integer total, String boundary) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ProgressMetric(name, done, total, boundary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressMetric)) {
            return false;
        }
        ProgressMetric progressMetric = (ProgressMetric) other;
        return Intrinsics.areEqual(this.name, progressMetric.name) && Intrinsics.areEqual(this.done, progressMetric.done) && Intrinsics.areEqual(this.total, progressMetric.total) && Intrinsics.areEqual(this.boundary, progressMetric.boundary);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + (this.done == null ? 0 : this.done.hashCode())) * 31) + (this.total == null ? 0 : this.total.hashCode())) * 31) + (this.boundary != null ? this.boundary.hashCode() : 0);
    }

    public String toString() {
        return "ProgressMetric(name=" + this.name + ", done=" + this.done + ", total=" + this.total + ", boundary=" + this.boundary + ")";
    }

    public ProgressMetric(String name, Integer done, Integer total, String boundary) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.done = done;
        this.total = total;
        this.boundary = boundary;
        boolean z = true;
        if (!(!StringsKt.isBlank(this.name) && this.name.length() <= 80)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(this.done == null || this.done.intValue() >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(this.total == null || this.total.intValue() > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(this.done == null || this.total == null || this.done.intValue() <= this.total.intValue())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.boundary != null && this.boundary.length() > 200) {
            z = false;
        }
        if (z) {
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ ProgressMetric(String str, Integer num, Integer num2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : str2);
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getDone() {
        return this.done;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final String getBoundary() {
        return this.boundary;
    }

    public final boolean getReached() {
        return (this.done == null || this.total == null || !Intrinsics.areEqual(this.done, this.total)) ? false : true;
    }

    public final RunEvent.Progress event() {
        return new RunEvent.Progress(this.name, this.done, this.total, this.boundary);
    }

    public final RunProgress.Task state() {
        return new RunProgress.Task(this.name, this.done, this.total, this.boundary);
    }
}

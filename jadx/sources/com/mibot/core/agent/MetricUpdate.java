package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/agent/MetricUpdate;", "", HintConstants.AUTOFILL_HINT_NAME, "", "done", "", "total", "boundary", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getBoundary", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/mibot/core/agent/MetricUpdate;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MetricUpdate {
    private final String boundary;
    private final Integer done;
    private final String name;
    private final Integer total;

    public MetricUpdate() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MetricUpdate copy$default(MetricUpdate metricUpdate, String str, Integer num, Integer num2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metricUpdate.name;
        }
        if ((i & 2) != 0) {
            num = metricUpdate.done;
        }
        if ((i & 4) != 0) {
            num2 = metricUpdate.total;
        }
        if ((i & 8) != 0) {
            str2 = metricUpdate.boundary;
        }
        return metricUpdate.copy(str, num, num2, str2);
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

    public final MetricUpdate copy(String name, Integer done, Integer total, String boundary) {
        return new MetricUpdate(name, done, total, boundary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricUpdate)) {
            return false;
        }
        MetricUpdate metricUpdate = (MetricUpdate) other;
        return Intrinsics.areEqual(this.name, metricUpdate.name) && Intrinsics.areEqual(this.done, metricUpdate.done) && Intrinsics.areEqual(this.total, metricUpdate.total) && Intrinsics.areEqual(this.boundary, metricUpdate.boundary);
    }

    public int hashCode() {
        return ((((((this.name == null ? 0 : this.name.hashCode()) * 31) + (this.done == null ? 0 : this.done.hashCode())) * 31) + (this.total == null ? 0 : this.total.hashCode())) * 31) + (this.boundary != null ? this.boundary.hashCode() : 0);
    }

    public String toString() {
        return "MetricUpdate(name=" + this.name + ", done=" + this.done + ", total=" + this.total + ", boundary=" + this.boundary + ")";
    }

    public MetricUpdate(String name, Integer done, Integer total, String boundary) {
        this.name = name;
        this.done = done;
        this.total = total;
        this.boundary = boundary;
    }

    public /* synthetic */ MetricUpdate(String str, Integer num, Integer num2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : str2);
    }

    public final String getBoundary() {
        return this.boundary;
    }

    public final Integer getDone() {
        return this.done;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getTotal() {
        return this.total;
    }
}

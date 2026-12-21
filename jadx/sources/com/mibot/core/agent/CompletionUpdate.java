package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0015\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/agent/CompletionUpdate;", "", "criteria", "", "", "metric", "Lcom/mibot/core/agent/MetricUpdate;", "allCriteriaMet", "", "<init>", "(Ljava/util/List;Lcom/mibot/core/agent/MetricUpdate;Ljava/lang/Boolean;)V", "getCriteria", "()Ljava/util/List;", "getMetric", "()Lcom/mibot/core/agent/MetricUpdate;", "getAllCriteriaMet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Lcom/mibot/core/agent/MetricUpdate;Ljava/lang/Boolean;)Lcom/mibot/core/agent/CompletionUpdate;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompletionUpdate {
    private final Boolean allCriteriaMet;
    private final List<String> criteria;
    private final MetricUpdate metric;

    public CompletionUpdate() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompletionUpdate copy$default(CompletionUpdate completionUpdate, List list, MetricUpdate metricUpdate, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            list = completionUpdate.criteria;
        }
        if ((i & 2) != 0) {
            metricUpdate = completionUpdate.metric;
        }
        if ((i & 4) != 0) {
            bool = completionUpdate.allCriteriaMet;
        }
        return completionUpdate.copy(list, metricUpdate, bool);
    }

    public final List<String> component1() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MetricUpdate getMetric() {
        return this.metric;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }

    public final CompletionUpdate copy(List<String> criteria, MetricUpdate metric, Boolean allCriteriaMet) {
        return new CompletionUpdate(criteria, metric, allCriteriaMet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletionUpdate)) {
            return false;
        }
        CompletionUpdate completionUpdate = (CompletionUpdate) other;
        return Intrinsics.areEqual(this.criteria, completionUpdate.criteria) && Intrinsics.areEqual(this.metric, completionUpdate.metric) && Intrinsics.areEqual(this.allCriteriaMet, completionUpdate.allCriteriaMet);
    }

    public int hashCode() {
        return ((((this.criteria == null ? 0 : this.criteria.hashCode()) * 31) + (this.metric == null ? 0 : this.metric.hashCode())) * 31) + (this.allCriteriaMet != null ? this.allCriteriaMet.hashCode() : 0);
    }

    public String toString() {
        return "CompletionUpdate(criteria=" + this.criteria + ", metric=" + this.metric + ", allCriteriaMet=" + this.allCriteriaMet + ")";
    }

    public CompletionUpdate(List<String> list, MetricUpdate metric, Boolean allCriteriaMet) {
        this.criteria = list;
        this.metric = metric;
        this.allCriteriaMet = allCriteriaMet;
    }

    public /* synthetic */ CompletionUpdate(List list, MetricUpdate metricUpdate, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : metricUpdate, (i & 4) != 0 ? null : bool);
    }

    public final List<String> getCriteria() {
        return this.criteria;
    }

    public final MetricUpdate getMetric() {
        return this.metric;
    }

    public final Boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }
}

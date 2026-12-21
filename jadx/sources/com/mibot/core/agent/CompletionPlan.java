package com.mibot.core.agent;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J/\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006#"}, d2 = {"Lcom/mibot/core/agent/CompletionPlan;", "", "criteria", "", "", "metric", "Lcom/mibot/core/agent/ProgressMetric;", "allCriteriaMet", "", "<init>", "(Ljava/util/List;Lcom/mibot/core/agent/ProgressMetric;Z)V", "getCriteria", "()Ljava/util/List;", "getMetric", "()Lcom/mibot/core/agent/ProgressMetric;", "getAllCriteriaMet", "()Z", "complete", "getComplete", "apply", "u", "Lcom/mibot/core/agent/CompletionUpdate;", NotificationCompat.CATEGORY_EVENT, "Lcom/mibot/core/record/RunEvent$Criteria;", "atMs", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompletionPlan {
    private final boolean allCriteriaMet;
    private final List<String> criteria;
    private final ProgressMetric metric;

    public CompletionPlan() {
        this(null, null, false, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompletionPlan copy$default(CompletionPlan completionPlan, List list, ProgressMetric progressMetric, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = completionPlan.criteria;
        }
        if ((i & 2) != 0) {
            progressMetric = completionPlan.metric;
        }
        if ((i & 4) != 0) {
            z = completionPlan.allCriteriaMet;
        }
        return completionPlan.copy(list, progressMetric, z);
    }

    public final List<String> component1() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProgressMetric getMetric() {
        return this.metric;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }

    public final CompletionPlan copy(List<String> criteria, ProgressMetric metric, boolean allCriteriaMet) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        return new CompletionPlan(criteria, metric, allCriteriaMet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletionPlan)) {
            return false;
        }
        CompletionPlan completionPlan = (CompletionPlan) other;
        return Intrinsics.areEqual(this.criteria, completionPlan.criteria) && Intrinsics.areEqual(this.metric, completionPlan.metric) && this.allCriteriaMet == completionPlan.allCriteriaMet;
    }

    public int hashCode() {
        return (((this.criteria.hashCode() * 31) + (this.metric == null ? 0 : this.metric.hashCode())) * 31) + Boolean.hashCode(this.allCriteriaMet);
    }

    public String toString() {
        return "CompletionPlan(criteria=" + this.criteria + ", metric=" + this.metric + ", allCriteriaMet=" + this.allCriteriaMet + ")";
    }

    public CompletionPlan(List<String> criteria, ProgressMetric metric, boolean allCriteriaMet) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        this.criteria = criteria;
        this.metric = metric;
        this.allCriteriaMet = allCriteriaMet;
    }

    public /* synthetic */ CompletionPlan(List list, ProgressMetric progressMetric, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : progressMetric, (i & 4) != 0 ? false : z);
    }

    public final List<String> getCriteria() {
        return this.criteria;
    }

    public final ProgressMetric getMetric() {
        return this.metric;
    }

    public final boolean getAllCriteriaMet() {
        return this.allCriteriaMet;
    }

    public final boolean getComplete() {
        if (this.allCriteriaMet) {
            return true;
        }
        ProgressMetric progressMetric = this.metric;
        return progressMetric != null && progressMetric.getReached();
    }

    public final CompletionPlan apply(CompletionUpdate u) {
        ProgressMetric progressMetric;
        Intrinsics.checkNotNullParameter(u, "u");
        MetricUpdate change = u.getMetric();
        if (change != null) {
            ProgressMetric old = this.metric;
            String name = change.getName();
            String boundary = null;
            if (name == null) {
                name = old != null ? old.getName() : null;
                if (name == null) {
                    throw new IllegalArgumentException("metric.name is required");
                }
            }
            Integer done = change.getDone();
            if (done == null) {
                done = old != null ? old.getDone() : null;
            }
            Integer total = change.getTotal();
            if (total == null) {
                total = old != null ? old.getTotal() : null;
            }
            String boundary2 = change.getBoundary();
            if (boundary2 != null) {
                boundary = boundary2;
            } else if (old != null) {
                boundary = old.getBoundary();
            }
            progressMetric = new ProgressMetric(name, done, total, boundary);
        } else {
            progressMetric = this.metric;
        }
        ProgressMetric metric = progressMetric;
        List<String> criteria = u.getCriteria();
        if (criteria == null) {
            criteria = this.criteria;
        }
        Boolean allCriteriaMet = u.getAllCriteriaMet();
        return new CompletionPlan(criteria, metric, allCriteriaMet != null ? allCriteriaMet.booleanValue() : this.allCriteriaMet);
    }

    public final RunEvent.Criteria event(long atMs) {
        List<String> list = this.criteria;
        List listEmptyList = CollectionsKt.emptyList();
        ProgressMetric progressMetric = this.metric;
        return new RunEvent.Criteria(atMs, (List) list, listEmptyList, (String) null, false, progressMetric != null ? progressMetric.event() : null, getComplete(), 24, (DefaultConstructorMarker) null);
    }
}

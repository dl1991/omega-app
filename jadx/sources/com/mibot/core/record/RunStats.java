package com.mibot.core.record;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunMetrics.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J~\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0003HÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0011\u0010\"\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001b¨\u00068"}, d2 = {"Lcom/mibot/core/record/RunStats;", "", "runs", "", "succeeded", "medianTotalMs", "", "medianFirstFeedbackMs", "avgModelCalls", "", "avgTokens", "totalMs", "modelMs", "observeMs", "actMs", "otherMs", "<init>", "(IIJLjava/lang/Long;DDJJJJJ)V", "getRuns", "()I", "getSucceeded", "getMedianTotalMs", "()J", "getMedianFirstFeedbackMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAvgModelCalls", "()D", "getAvgTokens", "getTotalMs", "getModelMs", "getObserveMs", "getActMs", "getOtherMs", "successRate", "getSuccessRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IIJLjava/lang/Long;DDJJJJJ)Lcom/mibot/core/record/RunStats;", "equals", "", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RunStats {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long actMs;
    private final double avgModelCalls;
    private final double avgTokens;
    private final Long medianFirstFeedbackMs;
    private final long medianTotalMs;
    private final long modelMs;
    private final long observeMs;
    private final long otherMs;
    private final int runs;
    private final int succeeded;
    private final long totalMs;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRuns() {
        return this.runs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getActMs() {
        return this.actMs;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getOtherMs() {
        return this.otherMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSucceeded() {
        return this.succeeded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMedianTotalMs() {
        return this.medianTotalMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getMedianFirstFeedbackMs() {
        return this.medianFirstFeedbackMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getAvgModelCalls() {
        return this.avgModelCalls;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getAvgTokens() {
        return this.avgTokens;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTotalMs() {
        return this.totalMs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getModelMs() {
        return this.modelMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getObserveMs() {
        return this.observeMs;
    }

    public final RunStats copy(int runs, int succeeded, long medianTotalMs, Long medianFirstFeedbackMs, double avgModelCalls, double avgTokens, long totalMs, long modelMs, long observeMs, long actMs, long otherMs) {
        return new RunStats(runs, succeeded, medianTotalMs, medianFirstFeedbackMs, avgModelCalls, avgTokens, totalMs, modelMs, observeMs, actMs, otherMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunStats)) {
            return false;
        }
        RunStats runStats = (RunStats) other;
        return this.runs == runStats.runs && this.succeeded == runStats.succeeded && this.medianTotalMs == runStats.medianTotalMs && Intrinsics.areEqual(this.medianFirstFeedbackMs, runStats.medianFirstFeedbackMs) && Double.compare(this.avgModelCalls, runStats.avgModelCalls) == 0 && Double.compare(this.avgTokens, runStats.avgTokens) == 0 && this.totalMs == runStats.totalMs && this.modelMs == runStats.modelMs && this.observeMs == runStats.observeMs && this.actMs == runStats.actMs && this.otherMs == runStats.otherMs;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.runs) * 31) + Integer.hashCode(this.succeeded)) * 31) + Long.hashCode(this.medianTotalMs)) * 31) + (this.medianFirstFeedbackMs == null ? 0 : this.medianFirstFeedbackMs.hashCode())) * 31) + Double.hashCode(this.avgModelCalls)) * 31) + Double.hashCode(this.avgTokens)) * 31) + Long.hashCode(this.totalMs)) * 31) + Long.hashCode(this.modelMs)) * 31) + Long.hashCode(this.observeMs)) * 31) + Long.hashCode(this.actMs)) * 31) + Long.hashCode(this.otherMs);
    }

    public String toString() {
        return "RunStats(runs=" + this.runs + ", succeeded=" + this.succeeded + ", medianTotalMs=" + this.medianTotalMs + ", medianFirstFeedbackMs=" + this.medianFirstFeedbackMs + ", avgModelCalls=" + this.avgModelCalls + ", avgTokens=" + this.avgTokens + ", totalMs=" + this.totalMs + ", modelMs=" + this.modelMs + ", observeMs=" + this.observeMs + ", actMs=" + this.actMs + ", otherMs=" + this.otherMs + ")";
    }

    public RunStats(int runs, int succeeded, long medianTotalMs, Long medianFirstFeedbackMs, double avgModelCalls, double avgTokens, long totalMs, long modelMs, long observeMs, long actMs, long otherMs) {
        this.runs = runs;
        this.succeeded = succeeded;
        this.medianTotalMs = medianTotalMs;
        this.medianFirstFeedbackMs = medianFirstFeedbackMs;
        this.avgModelCalls = avgModelCalls;
        this.avgTokens = avgTokens;
        this.totalMs = totalMs;
        this.modelMs = modelMs;
        this.observeMs = observeMs;
        this.actMs = actMs;
        this.otherMs = otherMs;
    }

    public final int getRuns() {
        return this.runs;
    }

    public final int getSucceeded() {
        return this.succeeded;
    }

    public final long getMedianTotalMs() {
        return this.medianTotalMs;
    }

    public final Long getMedianFirstFeedbackMs() {
        return this.medianFirstFeedbackMs;
    }

    public final double getAvgModelCalls() {
        return this.avgModelCalls;
    }

    public final double getAvgTokens() {
        return this.avgTokens;
    }

    public final long getTotalMs() {
        return this.totalMs;
    }

    public final long getModelMs() {
        return this.modelMs;
    }

    public final long getObserveMs() {
        return this.observeMs;
    }

    public final long getActMs() {
        return this.actMs;
    }

    public final long getOtherMs() {
        return this.otherMs;
    }

    public final double getSuccessRate() {
        if (this.runs == 0) {
            return 0.0d;
        }
        return ((double) this.succeeded) / ((double) this.runs);
    }

    /* JADX INFO: compiled from: RunMetrics.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/mibot/core/record/RunStats$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/record/RunStats;", "runs", "", "Lcom/mibot/core/record/RunMetrics;", "median", "", "xs", "(Ljava/util/List;)Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RunStats of(List<RunMetrics> runs) {
            int count$iv;
            double size;
            Intrinsics.checkNotNullParameter(runs, "runs");
            int size2 = runs.size();
            List<RunMetrics> $this$count$iv = runs;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    RunMetrics it = (RunMetrics) element$iv;
                    if (it.getSucceeded() && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            List<RunMetrics> $this$map$iv = runs;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                RunMetrics it2 = (RunMetrics) item$iv$iv;
                destination$iv$iv.add(Long.valueOf(it2.getTotalMs()));
            }
            Long lMedian = median((List) destination$iv$iv);
            long jLongValue = lMedian != null ? lMedian.longValue() : 0L;
            List<RunMetrics> $this$mapNotNull$iv = runs;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                RunMetrics it3 = (RunMetrics) element$iv$iv$iv;
                Long firstFeedbackMs = it3.getFirstFeedbackMs();
                if (firstFeedbackMs != null) {
                    destination$iv$iv2.add(firstFeedbackMs);
                }
            }
            Long lMedian2 = median((List) destination$iv$iv2);
            double size3 = 0.0d;
            if (runs.isEmpty()) {
                size = 0.0d;
            } else {
                int modelCalls = 0;
                for (RunMetrics it4 : runs) {
                    modelCalls += it4.getModelCalls();
                }
                size = ((double) modelCalls) / ((double) runs.size());
            }
            if (!runs.isEmpty()) {
                long tokens = 0;
                for (RunMetrics it5 : runs) {
                    tokens += it5.getTokens();
                }
                size3 = tokens / ((double) runs.size());
            }
            long totalMs = 0;
            for (RunMetrics it6 : runs) {
                totalMs += it6.getTotalMs();
            }
            long modelMs = 0;
            for (RunMetrics it7 : runs) {
                modelMs += it7.getModelMs();
            }
            long observeMs = 0;
            for (RunMetrics it8 : runs) {
                observeMs += it8.getObserveMs();
            }
            long actMs = 0;
            for (RunMetrics it9 : runs) {
                actMs += it9.getActMs();
            }
            long otherMs = 0;
            for (RunMetrics it10 : runs) {
                otherMs += it10.getOtherMs();
            }
            return new RunStats(size2, count$iv, jLongValue, lMedian2, size, size3, totalMs, modelMs, observeMs, actMs, otherMs);
        }

        public final Long median(List<Long> xs) {
            Intrinsics.checkNotNullParameter(xs, "xs");
            if (xs.isEmpty()) {
                return null;
            }
            List s = CollectionsKt.sorted(xs);
            int m = s.size() / 2;
            return s.size() % 2 == 1 ? (Long) s.get(m) : Long.valueOf((((Number) s.get(m - 1)).longValue() + ((Number) s.get(m)).longValue()) / ((long) 2));
        }
    }
}

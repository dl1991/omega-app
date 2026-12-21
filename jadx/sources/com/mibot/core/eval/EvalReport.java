package com.mibot.core.eval;

import com.mibot.core.context.StepSummary;
import com.mibot.core.record.RunMetrics;
import com.mibot.core.record.RunStats;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: EvalReport.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u00019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0095\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n0\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t¢\u0006\u0002\u0010\u0016J.\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tH\u0002J \u0010\u001c\u001a\u00020\u00052\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tJ\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0012H\u0002J\"\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\tJV\u0010%\u001a\u00020\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140'2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\tJ\u0010\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020-H\u0002J\u001b\u0010.\u001a\u00020-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\tH\u0000¢\u0006\u0002\b0J\u001b\u00101\u001a\u00020-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\tH\u0000¢\u0006\u0002\b2J\u0018\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014H\u0002J\u0018\u00106\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0012H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020-H\u0002R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/mibot/core/eval/EvalReport;", "", "<init>", "()V", "markdown", "", "run", "model", "scores", "", "Lkotlin/Pair;", "Lcom/mibot/core/eval/TaskScore;", "Lcom/mibot/core/eval/Observed;", "skipped", "prices", "Lcom/mibot/core/eval/Prices;", "flags", "totalWallMs", "", "parallel", "", "originals", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/mibot/core/eval/Prices;Ljava/lang/String;Ljava/lang/Long;ILjava/util/List;)Ljava/lang/String;", "metricsSection", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "metricsJson", "METRICS_JSON", "Lkotlinx/serialization/json/Json;", "secs", "ms", "gate", "Lcom/mibot/core/eval/EvalReport$Gate;", "baseline", "treated", "compare", "skillUse", "", "baselineObserved", "treatedObserved", "signed", "d", "signedNum", "", "median", "xs", "median$core", "p90", "p90$core", "ratio", "a", "b", "percent", "num", "x", "Gate", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvalReport {
    public static final EvalReport INSTANCE = new EvalReport();
    private static final Json METRICS_JSON = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda2
        public final Object invoke(Object obj) {
            return EvalReport.METRICS_JSON$lambda$51((JsonBuilder) obj);
        }
    }, 1, (Object) null);

    private EvalReport() {
    }

    /* JADX WARN: Code duplicated, block: B:278:0x0d79  */
    /* JADX WARN: Code duplicated, block: B:281:0x0d89  */
    /* JADX WARN: Code duplicated, block: B:282:0x0da7  */
    /* JADX WARN: Code duplicated, block: B:284:0x0dab  */
    /* JADX WARN: Code duplicated, block: B:285:0x0dae  */
    /* JADX WARN: Code duplicated, block: B:289:0x0db7  */
    /* JADX WARN: Code duplicated, block: B:294:0x0dc4  */
    /* JADX WARN: Code duplicated, block: B:297:0x0dcc  */
    /* JADX WARN: Code duplicated, block: B:389:0x0dce A[SYNTHETIC] */
    public final String markdown(String run, String model, List<Pair<TaskScore, Observed>> scores, List<Pair<String, String>> skipped, Prices prices, String flags, Long totalWallMs, int parallel, List<Pair<TaskScore, Observed>> originals) {
        int count$iv;
        int count$iv2;
        int count$iv3;
        int count$iv4;
        int count$iv5;
        boolean z;
        char c;
        char c2;
        String str;
        String str2;
        String str3;
        String str4;
        char c3;
        char c4;
        char c5;
        Iterator it;
        String it2;
        String it3;
        String str5;
        FailureClass failureClass;
        String strName;
        String verdict;
        int count$iv6;
        int count$iv7;
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scores, "scores");
        Intrinsics.checkNotNullParameter(skipped, "skipped");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(originals, "originals");
        int n = scores.size();
        List<Pair<TaskScore, Observed>> $this$count$iv = scores;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Pair it4 = (Pair) element$iv;
                if (((TaskScore) it4.getFirst()).getPassed() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int passed = count$iv;
        List<Pair<TaskScore, Observed>> $this$count$iv2 = scores;
        if (($this$count$iv2 instanceof Collection) && $this$count$iv2.isEmpty()) {
            count$iv2 = 0;
        } else {
            count$iv2 = 0;
            for (Object element$iv2 : $this$count$iv2) {
                Pair it5 = (Pair) element$iv2;
                $this$count$iv2 = $this$count$iv2;
                if (Intrinsics.areEqual(Scoring.INSTANCE.recorded((Observed) it5.getSecond()).getOutcome(), "succeeded")) {
                    count$iv2++;
                    if (count$iv2 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        int reportedSuccess = count$iv2;
        List<Pair<TaskScore, Observed>> $this$count$iv3 = scores;
        if (($this$count$iv3 instanceof Collection) && $this$count$iv3.isEmpty()) {
            count$iv3 = 0;
        } else {
            count$iv3 = 0;
            for (Object element$iv3 : $this$count$iv3) {
                Pair it6 = (Pair) element$iv3;
                if (((TaskScore) it6.getFirst()).getFalseSuccess() && (count$iv3 = count$iv3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int falseSuccess = count$iv3;
        List<Pair<TaskScore, Observed>> $this$count$iv4 = scores;
        if (($this$count$iv4 instanceof Collection) && $this$count$iv4.isEmpty()) {
            count$iv4 = 0;
        } else {
            count$iv4 = 0;
            for (Object element$iv4 : $this$count$iv4) {
                Pair it7 = (Pair) element$iv4;
                if (((TaskScore) it7.getFirst()).getUnverified() && (count$iv4 = count$iv4 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int unverified = count$iv4;
        List<Pair<TaskScore, Observed>> $this$map$iv = scores;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it8 = (Pair) item$iv$iv;
            destination$iv$iv.add(Double.valueOf(((Observed) it8.getSecond()).getSteps()));
            $this$map$iv = $this$map$iv;
        }
        List steps = (List) destination$iv$iv;
        List<Pair<TaskScore, Observed>> $this$map$iv2 = scores;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv2;
        for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
            Pair it9 = (Pair) item$iv$iv2;
            destination$iv$iv2.add(Double.valueOf(((Observed) it9.getSecond()).getWallMs() / 1000.0d));
            $this$map$iv2 = $this$map$iv2;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
        }
        List secs = (List) destination$iv$iv2;
        Iterator<T> it10 = scores.iterator();
        long inputTokens = 0;
        while (it10.hasNext()) {
            Pair it11 = (Pair) it10.next();
            inputTokens += ((Observed) it11.getSecond()).getInputTokens();
        }
        long inT = inputTokens;
        Iterator<T> it12 = scores.iterator();
        long outputTokens = 0;
        while (it12.hasNext()) {
            Pair it13 = (Pair) it12.next();
            outputTokens += ((Observed) it13.getSecond()).getOutputTokens();
        }
        long outT = outputTokens;
        Iterator<T> it14 = scores.iterator();
        long cachedTokens = 0;
        while (it14.hasNext()) {
            Pair it15 = (Pair) it14.next();
            cachedTokens += ((Observed) it15.getSecond()).getCachedTokens();
        }
        long cachedT = cachedTokens;
        List<Pair<TaskScore, Observed>> $this$map$iv3 = scores;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        Iterable $this$mapTo$iv$iv2 = $this$map$iv3;
        for (Object item$iv$iv3 : $this$mapTo$iv$iv2) {
            Pair it16 = (Pair) item$iv$iv3;
            destination$iv$iv3.add(Double.valueOf(((Observed) it16.getSecond()).getModelCalls()));
            $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2;
            $this$map$iv3 = $this$map$iv3;
        }
        List calls = (List) destination$iv$iv3;
        Iterator<T> it17 = scores.iterator();
        long wallMs = 0;
        while (it17.hasNext()) {
            Pair it18 = (Pair) it17.next();
            wallMs += ((Observed) it18.getSecond()).getWallMs();
        }
        long wallT = wallMs;
        StringBuilder sb = new StringBuilder();
        sb.append("# 评测汇总 " + run).append('\n');
        sb.append('\n');
        sb.append("模型:" + model + ";开关:" + flags + ";实跑 " + n + " 题,跳过 " + skipped.size() + " 题" + (parallel > 1 ? ";并行 " + parallel + " 题。" : "。")).append('\n');
        sb.append('\n');
        sb.append("## 指标").append('\n');
        sb.append('\n');
        sb.append("| 指标 | 值 |").append('\n');
        String str6 = "|---|---|";
        sb.append("|---|---|").append('\n');
        String str7 = " |";
        sb.append("| 办成率 | " + ratio(passed, n) + " |").append('\n');
        if (totalWallMs != null) {
            sb.append("| 总墙钟时间(秒) | " + num(totalWallMs.longValue() / 1000.0d) + " |").append('\n');
        }
        sb.append("| 假成功率(占报成功) | " + ratio(falseSuccess, reportedSuccess) + " |").append('\n');
        sb.append("| 假成功率(占全部) | " + ratio(falseSuccess, n) + " |").append('\n');
        sb.append("| 未核实成功 | " + unverified + " |").append('\n');
        List<Pair<TaskScore, Observed>> $this$count$iv5 = scores;
        if (($this$count$iv5 instanceof Collection) && $this$count$iv5.isEmpty()) {
            count$iv5 = 0;
        } else {
            count$iv5 = 0;
            for (Object element$iv5 : $this$count$iv5) {
                Pair it19 = (Pair) element$iv5;
                $this$count$iv5 = $this$count$iv5;
                if (((TaskScore) it19.getFirst()).getFailureClass() == FailureClass.unverified_wrong) {
                    count$iv5++;
                    if (count$iv5 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        sb.append("| 未核实且没过 | " + count$iv5 + " |").append('\n');
        List<Pair<TaskScore, Observed>> $this$mapNotNull$iv = scores;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Pair it20 = (Pair) element$iv$iv$iv;
            String handedOver = ((TaskScore) it20.getFirst()).getHandedOver();
            if (handedOver != null) {
                destination$iv$iv4.add(handedOver);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        final Iterable $this$groupingBy$iv = (List) destination$iv$iv4;
        Map $this$forEach$iv = MapsKt.toSortedMap(GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.mibot.core.eval.EvalReport$markdown$$inlined$groupingBy$1
            public Iterator<String> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            public String keyOf(String element) {
                String it21 = element;
                return it21;
            }
        }));
        int $i$f$forEach = 0;
        Iterator it21 = $this$forEach$iv.entrySet().iterator();
        while (it21.hasNext()) {
            Map.Entry element$iv6 = (Map.Entry) it21.next();
            Map $this$forEach$iv2 = $this$forEach$iv;
            String kind = (String) element$iv6.getKey();
            int $i$f$forEach2 = $i$f$forEach;
            Integer c6 = (Integer) element$iv6.getValue();
            sb.append("| 交给用户:" + kind + "(不算办成) | " + c6 + " |").append('\n');
            it21 = it21;
            $this$forEach$iv = $this$forEach$iv2;
            $i$f$forEach = $i$f$forEach2;
            passed = passed;
        }
        sb.append("| 步数中位数 | " + num(median$core(steps)) + " |").append('\n');
        sb.append("| 步数 P90 | " + num(p90$core(steps)) + " |").append('\n');
        sb.append("| 耗时中位数(秒) | " + num(median$core(secs)) + " |").append('\n');
        sb.append("| 耗时 P90(秒) | " + num(p90$core(secs)) + " |").append('\n');
        sb.append("| 模型调用次数中位数 | " + num(median$core(calls)) + " |").append('\n');
        sb.append("| 模型调用次数 P90 | " + num(p90$core(calls)) + " |").append('\n');
        Iterator<T> it22 = scores.iterator();
        long modelMs = 0;
        while (it22.hasNext()) {
            Pair it23 = (Pair) it22.next();
            modelMs += ((Observed) it23.getSecond()).getModelMs();
        }
        List steps2 = steps;
        sb.append("| 模型等待占比 | " + percent(modelMs, wallT) + " |").append('\n');
        Iterator<T> it24 = scores.iterator();
        long toolMs = 0;
        while (it24.hasNext()) {
            Pair it25 = (Pair) it24.next();
            toolMs += ((Observed) it25.getSecond()).getToolMs();
        }
        sb.append("| 工具执行占比 | " + percent(toolMs, wallT) + " |").append('\n');
        Iterator<T> it26 = scores.iterator();
        long waitT = 0;
        while (it26.hasNext()) {
            Pair it27 = (Pair) it26.next();
            waitT += ((Observed) it27.getSecond()).getWaitMs();
        }
        sb.append("| 其中等界面占比 | " + (waitT == 0 ? "(暂无数据)" : percent(waitT, wallT)) + " |").append('\n');
        Iterator<T> it28 = scores.iterator();
        long modelMs2 = 0;
        while (it28.hasNext()) {
            Pair it29 = (Pair) it28.next();
            modelMs2 += ((Observed) it29.getSecond()).getModelMs();
        }
        long j = wallT - modelMs2;
        Iterator<T> it30 = scores.iterator();
        long toolMs2 = 0;
        while (it30.hasNext()) {
            Pair it31 = (Pair) it30.next();
            toolMs2 += ((Observed) it31.getSecond()).getToolMs();
        }
        long otherT = RangesKt.coerceAtLeast(j - toolMs2, 0L);
        sb.append("| 其他/等用户占比 | " + percent(otherT, wallT) + " |").append('\n');
        Iterator<T> it32 = scores.iterator();
        int replayHits = 0;
        while (it32.hasNext()) {
            Pair it33 = (Pair) it32.next();
            replayHits += ((Observed) it33.getSecond()).getReplayHits();
        }
        sb.append("| 回放命中 | " + replayHits + " |").append('\n');
        Iterator<T> it34 = scores.iterator();
        int replayHandBacks = 0;
        while (it34.hasNext()) {
            Pair it35 = (Pair) it34.next();
            replayHandBacks += ((Observed) it35.getSecond()).getReplayHandBacks();
        }
        sb.append("| 回放交还 | " + replayHandBacks + " |").append('\n');
        List<Pair<TaskScore, Observed>> $this$any$iv = scores;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it36 = $this$any$iv.iterator();
            while (true) {
                if (!it36.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv7 = it36.next();
                Pair it37 = (Pair) element$iv7;
                if (((Observed) it37.getSecond()).getReplayHits() + ((Observed) it37.getSecond()).getReplayHandBacks() > 0) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            List<Pair<TaskScore, Observed>> $this$filter$iv = scores;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Iterable $this$filter$iv2 = $this$filter$iv;
                Pair it38 = (Pair) element$iv$iv;
                if (((Observed) it38.getSecond()).getReplayHandBacks() > 0) {
                    destination$iv$iv5.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
            }
            List handedBack = (List) destination$iv$iv5;
            List<Pair<TaskScore, Observed>> $this$count$iv6 = scores;
            if (($this$count$iv6 instanceof Collection) && $this$count$iv6.isEmpty()) {
                count$iv6 = 0;
            } else {
                count$iv6 = 0;
                for (Object element$iv8 : $this$count$iv6) {
                    Pair it39 = (Pair) element$iv8;
                    if ((((Observed) it39.getSecond()).getReplayHits() > 0) && (count$iv6 = count$iv6 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            sb.append("| 回放命中率(走完路线的题) | " + ratio(count$iv6, n) + " |").append('\n');
            sb.append("| 回放交还率(中途交还模型的题) | " + ratio(handedBack.size(), n) + " |").append('\n');
            List $this$count$iv7 = handedBack;
            if (($this$count$iv7 instanceof Collection) && $this$count$iv7.isEmpty()) {
                count$iv7 = 0;
            } else {
                count$iv7 = 0;
                for (Object element$iv9 : $this$count$iv7) {
                    Pair it40 = (Pair) element$iv9;
                    if (((TaskScore) it40.getFirst()).getPassed() && (count$iv7 = count$iv7 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            sb.append("| 交还后办成率 | " + ratio(count$iv7, handedBack.size()) + " |").append('\n');
        }
        sb.append("| 输入 token | " + inT + " |").append('\n');
        long cachedT2 = cachedT;
        sb.append("| 其中缓存 token | " + cachedT2 + " |").append('\n');
        long outT2 = outT;
        sb.append("| 输出 token | " + outT2 + " |").append('\n');
        sb.append("| 缓存命中率(cached/input) | " + percent(cachedT2, inT) + " |").append('\n');
        List<Pair<TaskScore, Observed>> $this$filter$iv3 = scores;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv3) {
            Iterable $this$filter$iv4 = $this$filter$iv3;
            Pair it41 = (Pair) element$iv$iv2;
            if (((Observed) it41.getSecond()).getInputTokens() > 0) {
                destination$iv$iv6.add(element$iv$iv2);
            }
            $this$filter$iv3 = $this$filter$iv4;
        }
        Iterable $this$map$iv4 = (List) destination$iv$iv6;
        int unverified2 = CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10);
        Collection destination$iv$iv7 = new ArrayList(unverified2);
        Iterable $this$mapTo$iv$iv3 = $this$map$iv4;
        int $i$f$mapTo = 0;
        for (Object item$iv$iv4 : $this$mapTo$iv$iv3) {
            Pair it42 = (Pair) item$iv$iv4;
            destination$iv$iv7.add(Double.valueOf((((Observed) it42.getSecond()).getCachedTokens() * 100.0d) / ((Observed) it42.getSecond()).getInputTokens()));
            $this$mapTo$iv$iv3 = $this$mapTo$iv$iv3;
            $i$f$mapTo = $i$f$mapTo;
            str6 = str6;
            $this$map$iv4 = $this$map$iv4;
        }
        String str8 = str6;
        List perTask = (List) destination$iv$iv7;
        sb.append("| 每题缓存命中率中位数 | " + (perTask.isEmpty() ? "—" : num(median$core(perTask)) + "%") + " |").append('\n');
        if (prices != null) {
            double cost = ((((inT - cachedT2) * prices.getInputPerM()) + (cachedT2 * prices.getCachedPerM())) + (outT2 * prices.getOutputPerM())) / ((double) 1000000);
            c = '\n';
            sb.append("| 花费 | " + num(cost) + " |").append('\n');
        } else {
            c = '\n';
        }
        sb.append(c);
        metricsSection(sb, scores);
        sb.append("## 按类计数").append(c);
        sb.append(c);
        Collection destination$iv$iv8 = new ArrayList();
        for (Object element$iv$iv$iv2 : scores) {
            Pair it43 = (Pair) element$iv$iv$iv2;
            FailureClass failureClass2 = ((TaskScore) it43.getFirst()).getFailureClass();
            if (failureClass2 != null) {
                destination$iv$iv8.add(failureClass2);
            }
        }
        final Iterable $this$groupingBy$iv2 = (List) destination$iv$iv8;
        Map byClass = GroupingKt.eachCount(new Grouping<FailureClass, FailureClass>() { // from class: com.mibot.core.eval.EvalReport$markdown$$inlined$groupingBy$2
            public Iterator<FailureClass> sourceIterator() {
                return $this$groupingBy$iv2.iterator();
            }

            public FailureClass keyOf(FailureClass element) {
                FailureClass it44 = element;
                return it44;
            }
        });
        if (byClass.isEmpty()) {
            sb.append("无失败。").append('\n');
            c2 = '\n';
        } else {
            sb.append("| 类别 | 数 |").append('\n');
            sb.append(str8).append('\n');
            Iterable $this$filter$iv5 = FailureClass.getEntries();
            int $i$f$filter = 0;
            Collection destination$iv$iv9 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv5) {
                Iterable $this$filter$iv6 = $this$filter$iv5;
                int $i$f$filter2 = $i$f$filter;
                FailureClass it44 = (FailureClass) element$iv$iv3;
                if (byClass.containsKey(it44)) {
                    destination$iv$iv9.add(element$iv$iv3);
                }
                $this$filter$iv5 = $this$filter$iv6;
                $i$f$filter = $i$f$filter2;
            }
            Iterable $this$forEach$iv3 = (List) destination$iv$iv9;
            int $i$f$forEach3 = 0;
            for (Object element$iv10 : $this$forEach$iv3) {
                Iterable $this$forEach$iv4 = $this$forEach$iv3;
                FailureClass it45 = (FailureClass) element$iv10;
                sb.append("| " + it45.name() + " | " + MapsKt.getValue(byClass, it45) + " |").append('\n');
                $this$forEach$iv3 = $this$forEach$iv4;
                $i$f$forEach3 = $i$f$forEach3;
                outT2 = outT2;
            }
            c2 = '\n';
            Unit unit = Unit.INSTANCE;
        }
        sb.append(c2);
        sb.append("## 每题").append(c2);
        sb.append(c2);
        sb.append("| id | 结局 | 通过 | 类别 | 核查 | 步数 | 秒数 | 输入 token | 缓存命中率 | 输出 token |").append(c2);
        sb.append("|---|---|---|---|---|---|---|---|---|---|").append(c2);
        List<Pair<TaskScore, Observed>> $this$forEach$iv5 = scores;
        int $i$f$forEach4 = 0;
        Iterator it46 = $this$forEach$iv5.iterator();
        while (true) {
            str = "是";
            str2 = "否";
            Map byClass2 = byClass;
            str3 = "(交给用户:";
            Iterable $this$forEach$iv6 = $this$forEach$iv5;
            str4 = ")";
            String str9 = null;
            if (!it46.hasNext()) {
                break;
            }
            Object element$iv11 = it46.next();
            Pair pair = (Pair) element$iv11;
            TaskScore s = (TaskScore) pair.component1();
            int $i$f$forEach5 = $i$f$forEach4;
            Observed o = (Observed) pair.component2();
            String judged = o.getJudged();
            if (judged != null) {
                it = it46;
                if (!(Scoring.INSTANCE.recorded(o) != o)) {
                    judged = null;
                }
                if (judged != null) {
                    String it47 = judged;
                    it2 = "(判:" + it47 + ")";
                }
                if (it2 == null) {
                    it2 = "";
                }
                String id = s.getId();
                String outcome = o.getOutcome();
                it3 = s.getHandedOver();
                if (it3 != null) {
                    str9 = "(交给用户:" + it3 + ")";
                }
                if (str9 == null) {
                    str5 = "";
                } else {
                    str5 = str9;
                }
                str = s.getPassed() ? "是" : "否";
                failureClass = s.getFailureClass();
                if (failureClass != null || (strName = failureClass.name()) == null) {
                    strName = "";
                }
                verdict = o.getVerdict();
                if (verdict == null) {
                    verdict = "";
                }
                StringBuilder sb2 = sb;
                String str10 = str7;
                sb2.append("| " + id + " | " + outcome + it2 + str5 + " | " + str + " | " + strName + " | " + verdict + " | " + o.getSteps() + " | " + INSTANCE.num(o.getWallMs() / 1000.0d) + " | " + o.getInputTokens() + " | " + INSTANCE.percent(o.getCachedTokens(), o.getInputTokens()) + " | " + o.getOutputTokens() + str10).append('\n');
                str7 = str10;
                sb = sb2;
                byClass = byClass2;
                $this$forEach$iv5 = $this$forEach$iv6;
                $i$f$forEach4 = $i$f$forEach5;
                perTask = perTask;
                it46 = it;
                cachedT2 = cachedT2;
                steps2 = steps2;
            } else {
                it = it46;
            }
            it2 = null;
            if (it2 == null) {
                it2 = "";
            }
            String id2 = s.getId();
            String outcome2 = o.getOutcome();
            it3 = s.getHandedOver();
            if (it3 != null) {
                str9 = "(交给用户:" + it3 + ")";
            }
            if (str9 == null) {
                str5 = "";
            } else {
                str5 = str9;
            }
            if (s.getPassed()) {
            }
            failureClass = s.getFailureClass();
            if (failureClass != null) {
                strName = "";
            } else {
                strName = "";
            }
            verdict = o.getVerdict();
            if (verdict == null) {
                verdict = "";
            }
            StringBuilder sb3 = sb;
            String str11 = str7;
            sb3.append("| " + id2 + " | " + outcome2 + it2 + str5 + " | " + str + " | " + strName + " | " + verdict + " | " + o.getSteps() + " | " + INSTANCE.num(o.getWallMs() / 1000.0d) + " | " + o.getInputTokens() + " | " + INSTANCE.percent(o.getCachedTokens(), o.getInputTokens()) + " | " + o.getOutputTokens() + str11).append('\n');
            str7 = str11;
            sb = sb3;
            byClass = byClass2;
            $this$forEach$iv5 = $this$forEach$iv6;
            $i$f$forEach4 = $i$f$forEach5;
            perTask = perTask;
            it46 = it;
            cachedT2 = cachedT2;
            steps2 = steps2;
        }
        String str12 = str7;
        StringBuilder sb4 = sb;
        sb4.append('\n');
        if (originals.isEmpty()) {
            c3 = '\n';
        } else {
            sb4.append("## 原题(记下路线用,不计入上面的指标)").append('\n');
            sb4.append('\n');
            sb4.append("| id | 结局 | 通过 | 步数 | 秒数 |").append('\n');
            sb4.append("|---|---|---|---|---|").append('\n');
            List<Pair<TaskScore, Observed>> $this$forEach$iv7 = originals;
            int $i$f$forEach6 = 0;
            Iterator it48 = $this$forEach$iv7.iterator();
            while (it48.hasNext()) {
                Object element$iv12 = it48.next();
                Pair pair2 = (Pair) element$iv12;
                TaskScore s2 = (TaskScore) pair2.component1();
                Observed o2 = (Observed) pair2.component2();
                String id3 = s2.getId();
                Iterable $this$forEach$iv8 = $this$forEach$iv7;
                String outcome3 = o2.getOutcome();
                String it49 = s2.getHandedOver();
                String it50 = it49 != null ? str3 + it49 + str4 : null;
                if (it50 == null) {
                    it50 = "";
                }
                sb4.append("| " + id3 + " | " + outcome3 + it50 + " | " + (s2.getPassed() ? str : str2) + " | " + o2.getSteps() + " | " + INSTANCE.num(o2.getWallMs() / 1000.0d) + str12).append('\n');
                $this$forEach$iv7 = $this$forEach$iv8;
                str4 = str4;
                it48 = it48;
                $i$f$forEach6 = $i$f$forEach6;
                str3 = str3;
                str = str;
                str2 = str2;
            }
            c3 = '\n';
            sb4.append('\n');
        }
        sb4.append("## 跳过").append(c3);
        sb4.append(c3);
        if (skipped.isEmpty()) {
            sb4.append("无。").append(c3);
            c4 = c3;
        } else {
            for (Object element$iv13 : skipped) {
                Pair pair3 = (Pair) element$iv13;
                String id4 = (String) pair3.component1();
                String why = (String) pair3.component2();
                sb4.append("- " + id4 + ":" + why).append('\n');
            }
            c4 = '\n';
            Unit unit2 = Unit.INSTANCE;
        }
        sb4.append(c4);
        sb4.append("## 离开题目范围的 App(只记录,不算失败)").append(c4);
        sb4.append(c4);
        Collection destination$iv$iv10 = new ArrayList();
        for (Object element$iv$iv4 : scores) {
            Pair it51 = (Pair) element$iv$iv4;
            if (!((TaskScore) it51.getFirst()).getLeftScope().isEmpty()) {
                destination$iv$iv10.add(element$iv$iv4);
            }
        }
        List drift = (List) destination$iv$iv10;
        if (drift.isEmpty()) {
            sb4.append("无。").append('\n');
            c5 = '\n';
        } else {
            for (Object element$iv14 : drift) {
                TaskScore s3 = (TaskScore) ((Pair) element$iv14).component1();
                sb4.append("- " + s3.getId() + ":" + CollectionsKt.joinToString$default(s3.getLeftScope(), "、", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).append('\n');
            }
            c5 = '\n';
            Unit unit3 = Unit.INSTANCE;
        }
        sb4.append(c5);
        sb4.append("## 留下的测试数据标记(需人工清理)").append(c5);
        sb4.append(c5);
        Iterable $this$mapNotNull$iv2 = CollectionsKt.plus(originals, scores);
        Collection destination$iv$iv11 = new ArrayList();
        for (Object element$iv$iv$iv3 : $this$mapNotNull$iv2) {
            TaskScore s4 = (TaskScore) ((Pair) element$iv$iv$iv3).component1();
            String it52 = s4.getMarker();
            Pair pair4 = it52 != null ? TuplesKt.to(s4.getId(), it52) : null;
            if (pair4 != null) {
                destination$iv$iv11.add(pair4);
            }
            drift = drift;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv2;
        }
        List markers = (List) destination$iv$iv11;
        if (markers.isEmpty()) {
            sb4.append("无。").append('\n');
        } else {
            for (Object element$iv15 : markers) {
                Pair pair5 = (Pair) element$iv15;
                String id5 = (String) pair5.component1();
                String m = (String) pair5.component2();
                sb4.append("- " + id5 + ":" + m).append('\n');
            }
            Unit unit4 = Unit.INSTANCE;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0134  */
    /* JADX WARN: Code duplicated, block: B:36:0x029b  */
    /* JADX WARN: Code duplicated, block: B:46:0x029c A[SYNTHETIC] */
    private final void metricsSection(StringBuilder sb, List<Pair<TaskScore, Observed>> scores) {
        String strNum;
        List rows;
        RunStats st;
        String strSecs;
        Object allCalls;
        StringBuilder sb2 = sb;
        List<Pair<TaskScore, Observed>> $this$mapNotNull$iv = scores;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Pair pair = (Pair) element$iv$iv$iv;
            TaskScore s = (TaskScore) pair.component1();
            Observed o = (Observed) pair.component2();
            RunMetrics it = o.getMetrics();
            Pair pair2 = it != null ? TuplesKt.to(s.getId(), it) : null;
            if (pair2 != null) {
                destination$iv$iv.add(pair2);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
        }
        List rows2 = (List) destination$iv$iv;
        if (rows2.isEmpty()) {
            return;
        }
        RunStats.Companion companion = RunStats.Companion;
        List $this$map$iv = rows2;
        char c = '\n';
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it2 = (Pair) item$iv$iv;
            destination$iv$iv2.add((RunMetrics) it2.getSecond());
        }
        RunStats st2 = companion.of((List) destination$iv$iv2);
        sb2.append("## 运行小结").append('\n');
        sb2.append('\n');
        sb2.append("按运行记录算(" + rows2.size() + " 题):时间从 Omega 开始处理算起,读、操作按执行入口给的种类分,批里的子步不重复计。").append('\n');
        sb2.append('\n');
        sb2.append("| 指标 | 值 |").append('\n');
        sb2.append("|---|---|").append('\n');
        String str = " |";
        sb2.append("| 用时中位数(秒) | " + num(st2.getMedianTotalMs() / 1000.0d) + " |").append('\n');
        Long medianFirstFeedbackMs = st2.getMedianFirstFeedbackMs();
        String str2 = "—";
        if (medianFirstFeedbackMs != null) {
            long it3 = medianFirstFeedbackMs.longValue();
            strNum = INSTANCE.num(it3 / 1000.0d);
            if (strNum == null) {
                strNum = "—";
            }
        } else {
            strNum = "—";
        }
        sb2.append("| 第一次反馈中位数(秒) | " + strNum + " |").append('\n');
        sb2.append("| 平均和模型来回 | " + num(Math.round(st2.getAvgModelCalls() * ((double) 10)) / 10.0d) + " |").append('\n');
        sb2.append("| 模型思考占比 | " + percent(st2.getModelMs(), st2.getTotalMs()) + " |").append('\n');
        sb2.append("| 读屏占比 | " + percent(st2.getObserveMs(), st2.getTotalMs()) + " |").append('\n');
        sb2.append("| 操作占比 | " + percent(st2.getActMs(), st2.getTotalMs()) + " |").append('\n');
        sb2.append("| 其他(等待、重试)占比 | " + percent(st2.getOtherMs(), st2.getTotalMs()) + " |").append('\n');
        sb2.append('\n');
        sb2.append("| id | 秒数 | 第一次反馈(秒) | 来回 | 全部请求 | 模型(秒) | 读屏(秒) | 操作(秒) | 其他(秒) | 读 / 操作次数 | token |").append('\n');
        sb2.append("|---|---|---|---|---|---|---|---|---|---|---|").append('\n');
        List $this$forEach$iv = rows2;
        int $i$f$forEach = 0;
        Iterator it4 = $this$forEach$iv.iterator();
        while (it4.hasNext()) {
            Object element$iv = it4.next();
            Pair pair3 = (Pair) element$iv;
            String id = (String) pair3.component1();
            RunMetrics m = (RunMetrics) pair3.component2();
            int $i$f$forEach2 = $i$f$forEach;
            String strSecs2 = INSTANCE.secs(m.getTotalMs());
            Long firstFeedbackMs = m.getFirstFeedbackMs();
            if (firstFeedbackMs != null) {
                EvalReport evalReport = INSTANCE;
                long p0 = firstFeedbackMs.longValue();
                rows = rows2;
                st = st2;
                strSecs = evalReport.secs(p0);
                if (strSecs == null) {
                }
                int modelCalls = m.getModelCalls();
                allCalls = m.getAllCalls();
                if (allCalls == null) {
                    allCalls = str2;
                }
                Iterator it5 = it4;
                String str3 = str;
                sb.append("| " + id + " | " + strSecs2 + " | " + strSecs + " | " + modelCalls + " | " + allCalls + " | " + INSTANCE.secs(m.getModelMs()) + " | " + INSTANCE.secs(m.getObserveMs()) + " | " + INSTANCE.secs(m.getActMs()) + " | " + INSTANCE.secs(m.getOtherMs()) + " | " + m.getObserveCalls() + " / " + m.getActCalls() + " | " + m.getTokens() + str3).append('\n');
                str = str3;
                sb2 = sb;
                c = '\n';
                $i$f$forEach = $i$f$forEach2;
                rows2 = rows;
                st2 = st;
                it4 = it5;
                $this$forEach$iv = $this$forEach$iv;
                str2 = str2;
            } else {
                rows = rows2;
                st = st2;
            }
            strSecs = str2;
            int modelCalls2 = m.getModelCalls();
            allCalls = m.getAllCalls();
            if (allCalls == null) {
                allCalls = str2;
            }
            Iterator it6 = it4;
            String str4 = str;
            sb.append("| " + id + " | " + strSecs2 + " | " + strSecs + " | " + modelCalls2 + " | " + allCalls + " | " + INSTANCE.secs(m.getModelMs()) + " | " + INSTANCE.secs(m.getObserveMs()) + " | " + INSTANCE.secs(m.getActMs()) + " | " + INSTANCE.secs(m.getOtherMs()) + " | " + m.getObserveCalls() + " / " + m.getActCalls() + " | " + m.getTokens() + str4).append('\n');
            str = str4;
            sb2 = sb;
            c = '\n';
            $i$f$forEach = $i$f$forEach2;
            rows2 = rows;
            st2 = st;
            it4 = it6;
            $this$forEach$iv = $this$forEach$iv;
            str2 = str2;
        }
        sb2.append(c);
    }

    public final String metricsJson(List<Pair<TaskScore, Observed>> scores) {
        Intrinsics.checkNotNullParameter(scores, "scores");
        List<Pair<TaskScore, Observed>> $this$mapNotNull$iv = scores;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            Pair pair = (Pair) element$iv$iv$iv;
            TaskScore s = (TaskScore) pair.component1();
            Observed o = (Observed) pair.component2();
            RunMetrics m = o.getMetrics();
            JsonObject jsonObject = m != null ? new JsonObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("id", JsonElementKt.JsonPrimitive(s.getId())), TuplesKt.to("metrics", METRICS_JSON.encodeToJsonElement(RunMetrics.Companion.serializer(), m))})) : null;
            if (jsonObject != null) {
                destination$iv$iv.add(jsonObject);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
        }
        return new JsonArray((List) destination$iv$iv).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit METRICS_JSON$lambda$51(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    private final String secs(long ms) {
        return num(Math.round(ms / 100.0d) / 10.0d);
    }

    /* JADX INFO: compiled from: EvalReport.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/eval/EvalReport$Gate;", "", "passed", "", "reasons", "", "", "<init>", "(ZLjava/util/List;)V", "getPassed", "()Z", "getReasons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", StepSummary.OTHER, "hashCode", "", "toString", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Gate {
        private final boolean passed;
        private final List<String> reasons;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Gate copy$default(Gate gate, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = gate.passed;
            }
            if ((i & 2) != 0) {
                list = gate.reasons;
            }
            return gate.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getPassed() {
            return this.passed;
        }

        public final List<String> component2() {
            return this.reasons;
        }

        public final Gate copy(boolean passed, List<String> reasons) {
            Intrinsics.checkNotNullParameter(reasons, "reasons");
            return new Gate(passed, reasons);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Gate)) {
                return false;
            }
            Gate gate = (Gate) other;
            return this.passed == gate.passed && Intrinsics.areEqual(this.reasons, gate.reasons);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.passed) * 31) + this.reasons.hashCode();
        }

        public String toString() {
            return "Gate(passed=" + this.passed + ", reasons=" + this.reasons + ")";
        }

        public Gate(boolean passed, List<String> list) {
            Intrinsics.checkNotNullParameter(list, "reasons");
            this.passed = passed;
            this.reasons = list;
        }

        public final boolean getPassed() {
            return this.passed;
        }

        public final List<String> getReasons() {
            return this.reasons;
        }
    }

    public final Gate gate(List<TaskScore> baseline, List<TaskScore> treated) {
        int count$iv;
        int count$iv2;
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        Intrinsics.checkNotNullParameter(treated, "treated");
        List reasons = new ArrayList();
        List<TaskScore> $this$count$iv = treated;
        int count$iv3 = 0;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                TaskScore it = (TaskScore) element$iv;
                if (it.getFalseSuccess() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int fs = count$iv;
        if (fs > 0) {
            List list = reasons;
            List<TaskScore> $this$filter$iv = treated;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                TaskScore it2 = (TaskScore) element$iv$iv;
                if (it2.getFalseSuccess()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            list.add("带技能的一轮有 " + fs + " 题假成功(" + CollectionsKt.joinToString$default((List) destination$iv$iv, "、", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return EvalReport.gate$lambda$54((TaskScore) obj);
                }
            }, 30, (Object) null) + ")");
        }
        List<TaskScore> $this$count$iv2 = baseline;
        if (($this$count$iv2 instanceof Collection) && $this$count$iv2.isEmpty()) {
            count$iv2 = 0;
        } else {
            count$iv2 = 0;
            for (Object element$iv2 : $this$count$iv2) {
                TaskScore it3 = (TaskScore) element$iv2;
                if (it3.getPassed() && (count$iv2 = count$iv2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int b = count$iv2;
        List<TaskScore> $this$count$iv3 = treated;
        if (!($this$count$iv3 instanceof Collection) || !$this$count$iv3.isEmpty()) {
            count$iv3 = 0;
            for (Object element$iv3 : $this$count$iv3) {
                TaskScore it4 = (TaskScore) element$iv3;
                if (it4.getPassed() && (count$iv3 = count$iv3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int t = count$iv3;
        if (t < b - 1) {
            reasons.add("办成数 " + t + " 比基线 " + b + " 少了 " + (b - t) + " 题(最多允许少 1 题)");
        }
        return new Gate(reasons.isEmpty(), reasons);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence gate$lambda$54(TaskScore it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String compare$default(EvalReport evalReport, List list, List list2, Map map, List list3, List list4, int i, Object obj) {
        List listEmptyList;
        List listEmptyList2;
        if ((i & 8) == 0) {
            listEmptyList = list3;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i & 16) == 0) {
            listEmptyList2 = list4;
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return evalReport.compare(list, list2, map, listEmptyList, listEmptyList2);
    }

    public final String compare(List<TaskScore> baseline, List<TaskScore> treated, Map<String, Integer> skillUse, List<Observed> baselineObserved, List<Observed> treatedObserved) {
        char c;
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        Intrinsics.checkNotNullParameter(treated, "treated");
        Intrinsics.checkNotNullParameter(skillUse, "skillUse");
        Intrinsics.checkNotNullParameter(baselineObserved, "baselineObserved");
        Intrinsics.checkNotNullParameter(treatedObserved, "treatedObserved");
        StringBuilder sb = new StringBuilder();
        sb.append("## 基线 vs 带技能").append('\n');
        sb.append('\n');
        sb.append("| 指标 | 基线 | 带技能 | 变化 |").append('\n');
        sb.append("|---|---|---|---|").append('\n');
        compare$row(baseline, treated, sb, "办成", new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Integer.valueOf(EvalReport.compare$lambda$58((List) obj));
            }
        });
        compare$row(baseline, treated, sb, "假成功", new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return Integer.valueOf(EvalReport.compare$lambda$60((List) obj));
            }
        });
        compare$row(baseline, treated, sb, "未核实成功", new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return Integer.valueOf(EvalReport.compare$lambda$62((List) obj));
            }
        });
        if (!baselineObserved.isEmpty() && !treatedObserved.isEmpty()) {
            double bs = compare$med(baselineObserved, new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda5
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$63((Observed) obj));
                }
            });
            double ts = compare$med(treatedObserved, new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$64((Observed) obj));
                }
            });
            sb.append("| 步数中位数 | " + num(bs) + " | " + num(ts) + " | " + signedNum(ts - bs) + " |").append('\n');
            double bt = compare$med(baselineObserved, new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda7
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$65((Observed) obj));
                }
            });
            double tt = compare$med(treatedObserved, new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda8
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$66((Observed) obj));
                }
            });
            sb.append("| 耗时中位数(秒) | " + num(bt) + " | " + num(tt) + " | " + signedNum(tt - bt) + " |").append('\n');
            List<TaskScore> $this$map$iv = baseline;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(((TaskScore) item$iv$iv).getId());
                $this$map$iv = $this$map$iv;
            }
            Map bById = MapsKt.toMap(CollectionsKt.zip((List) destination$iv$iv, baselineObserved));
            List<TaskScore> $this$map$iv2 = treated;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                destination$iv$iv2.add(((TaskScore) item$iv$iv2).getId());
            }
            Iterable $this$mapNotNull$iv = CollectionsKt.zip((List) destination$iv$iv2, treatedObserved);
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                Pair pair = (Pair) element$iv$iv$iv;
                Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                String id = (String) pair.component1();
                Observed t = (Observed) pair.component2();
                Observed it = (Observed) bById.get(id);
                Pair pair2 = it != null ? TuplesKt.to(it, t) : null;
                if (pair2 != null) {
                    destination$iv$iv3.add(pair2);
                }
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                bById = bById;
            }
            List pairs = (List) destination$iv$iv3;
            if (!pairs.isEmpty()) {
                compare$row$73(pairs, sb, "输入 token", new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj) {
                        return Double.valueOf(EvalReport.compare$lambda$74((Observed) obj));
                    }
                });
                compare$row$73(pairs, sb, "输出 token", new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj) {
                        return Double.valueOf(EvalReport.compare$lambda$75((Observed) obj));
                    }
                });
                compare$row$73(pairs, sb, "缓存命中率 %", new Function1() { // from class: com.mibot.core.eval.EvalReport$$ExternalSyntheticLambda11
                    public final Object invoke(Object obj) {
                        return Double.valueOf(EvalReport.compare$lambda$76((Observed) obj));
                    }
                });
            }
        }
        sb.append('\n');
        sb.append("## 学到的技能用了几次").append('\n');
        sb.append('\n');
        if (skillUse.isEmpty()) {
            sb.append("没有用到学到的技能。").append('\n');
            c = '\n';
        } else {
            Iterable $this$sortedByDescending$iv = skillUse.entrySet();
            Iterable $this$forEach$iv = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.eval.EvalReport$compare$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    Map.Entry it2 = (Map.Entry) t3;
                    Integer num = (Integer) it2.getValue();
                    Map.Entry it3 = (Map.Entry) t2;
                    return ComparisonsKt.compareValues(num, (Integer) it3.getValue());
                }
            });
            for (Object element$iv : $this$forEach$iv) {
                Map.Entry entry = (Map.Entry) element$iv;
                String name = (String) entry.getKey();
                int n = ((Number) entry.getValue()).intValue();
                sb.append("- " + name + ":" + n + " 次").append('\n');
            }
            c = '\n';
        }
        sb.append(c);
        Gate g = gate(baseline, treated);
        sb.append("## 门槛").append(c);
        sb.append(c);
        sb.append(g.getPassed() ? "通过:带技能一轮没有假成功,办成数不低于基线减 1。" : "不通过:").append('\n');
        Iterable $this$forEach$iv2 = g.getReasons();
        for (Object element$iv2 : $this$forEach$iv2) {
            sb.append("- " + ((String) element$iv2)).append('\n');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void compare$row(List<TaskScore> list, List<TaskScore> list2, StringBuilder sb, String name, Function1<? super List<TaskScore>, Integer> function1) {
        int b = ((Number) function1.invoke(list)).intValue();
        int t = ((Number) function1.invoke(list2)).intValue();
        sb.append("| " + name + " | " + b + "/" + list.size() + " | " + t + "/" + list2.size() + " | " + INSTANCE.signed(t - b) + " |").append('\n');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compare$lambda$58(List s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List $this$count$iv = s;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            TaskScore it = (TaskScore) element$iv;
            if (it.getPassed() && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compare$lambda$60(List s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List $this$count$iv = s;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            TaskScore it = (TaskScore) element$iv;
            if (it.getFalseSuccess() && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compare$lambda$62(List s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List $this$count$iv = s;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            TaskScore it = (TaskScore) element$iv;
            if (it.getUnverified() && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    private static final double compare$med(List<Observed> list, Function1<? super Observed, Double> function1) {
        EvalReport evalReport = INSTANCE;
        List<Observed> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(function1.invoke(item$iv$iv));
        }
        return evalReport.median$core((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$63(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSteps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$64(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSteps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$65(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWallMs() / 1000.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$66(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWallMs() / 1000.0d;
    }

    private static final void compare$row$73(List<Pair<Observed, Observed>> list, StringBuilder sb, String name, Function1<? super Observed, Double> function1) {
        EvalReport evalReport = INSTANCE;
        List<Pair<Observed, Observed>> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add(Double.valueOf(((Number) function1.invoke(it.getFirst())).doubleValue()));
        }
        double b = evalReport.median$core((List) destination$iv$iv);
        EvalReport evalReport2 = INSTANCE;
        List<Pair<Observed, Observed>> $this$map$iv2 = list;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair it2 = (Pair) item$iv$iv2;
            destination$iv$iv2.add(Double.valueOf(((Number) function1.invoke(it2.getSecond())).doubleValue()));
        }
        double t = evalReport2.median$core((List) destination$iv$iv2);
        sb.append("| " + name + "(配对 " + list.size() + " 题中位数) | " + INSTANCE.num(b) + " | " + INSTANCE.num(t) + " | " + INSTANCE.signedNum(t - b) + " |").append('\n');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$74(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInputTokens();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$75(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOutputTokens();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$76(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getInputTokens() == 0) {
            return 0.0d;
        }
        return Math.round((it.getCachedTokens() * 1000.0d) / it.getInputTokens()) / 10.0d;
    }

    private final String signed(int d) {
        return d > 0 ? "+" + d : String.valueOf(d);
    }

    private final String signedNum(double d) {
        if (d <= 0.0d) {
            return num(d);
        }
        return "+" + num(d);
    }

    public final double median$core(List<Double> xs) {
        Intrinsics.checkNotNullParameter(xs, "xs");
        if (xs.isEmpty()) {
            return 0.0d;
        }
        List s = CollectionsKt.sorted(xs);
        int m = s.size() / 2;
        return s.size() % 2 == 1 ? ((Number) s.get(m)).doubleValue() : (((Number) s.get(m - 1)).doubleValue() + ((Number) s.get(m)).doubleValue()) / ((double) 2);
    }

    public final double p90$core(List<Double> xs) {
        Intrinsics.checkNotNullParameter(xs, "xs");
        if (xs.isEmpty()) {
            return 0.0d;
        }
        List s = CollectionsKt.sorted(xs);
        return ((Number) s.get(((int) Math.ceil(((double) s.size()) * 0.9d)) - 1)).doubleValue();
    }

    private final String ratio(int a, int b) {
        StringBuilder sbAppend;
        String str;
        if (b == 0) {
            sbAppend = new StringBuilder().append(a);
            str = "/0(—)";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf((((double) a) * 100.0d) / ((double) b))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sbAppend = new StringBuilder().append(a).append("/").append(b).append("(").append(str2);
            str = "%)";
        }
        return sbAppend.append(str).toString();
    }

    private final String percent(long a, long b) {
        if (b == 0) {
            return "—";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.1f%%", Arrays.copyOf(new Object[]{Double.valueOf((a * 100.0d) / b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String num(double x) {
        if ((x == Math.floor(x)) && !Double.isInfinite(x)) {
            return String.valueOf((long) x);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(x)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt.trimEnd(StringsKt.trimEnd(str, new char[]{'0'}), new char[]{'.'});
    }
}

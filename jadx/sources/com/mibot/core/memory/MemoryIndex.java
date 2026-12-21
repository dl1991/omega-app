package com.mibot.core.memory;

import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MemoryIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J2\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f0\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/memory/MemoryIndex;", "", "items", "", "Lcom/mibot/core/memory/MemoryItem;", "<init>", "(Ljava/util/List;)V", "docs", "", "", "", "lengths", "keywordTerms", "", "search", "Lkotlin/Pair;", "", SearchIntents.EXTRA_QUERY, "limit", "includePending", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryIndex {

    @Deprecated
    public static final double B = 0.75d;

    @Deprecated
    public static final double K1 = 1.2d;

    @Deprecated
    public static final int KEYWORD_TF = 2;

    @Deprecated
    public static final int MIN_CORPUS = 50;
    private final List<Map<String, Integer>> docs;
    private final List<MemoryItem> items;
    private final List<Set<String>> keywordTerms;
    private final List<Integer> lengths;
    private static final Companion Companion = new Companion(null);
    private static final Set<String> STOP_TERMS = SetsKt.setOf((Object[]) new String[]{"帮我", "给我", "一下", "我的", "不要", "这个", "那个", "可以", "一个", "用户", "今天", "这次", "现在", "什么", "怎么", "我们", "一些", "看看"});

    public MemoryIndex(List<MemoryItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        Iterable $this$map$iv = this.items;
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            MemoryItem item = (MemoryItem) item$iv$iv;
            HashMap counts = new HashMap();
            Iterable $this$forEach$iv = Tokenize.terms$default(Tokenize.INSTANCE, item.getContent(), false, 2, null);
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                final MemoryIndex$docs$1$1$1 memoryIndex$docs$1$1$1 = MemoryIndex$docs$1$1$1.INSTANCE;
                counts.merge(it, 1, new BiFunction() { // from class: com.mibot.core.memory.MemoryIndex$$ExternalSyntheticLambda0
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return MemoryIndex.docs$lambda$5$lambda$1$lambda$0(memoryIndex$docs$1$1$1, obj, obj2);
                    }
                });
                $this$forEach$iv = $this$forEach$iv;
            }
            Iterable list$iv$iv = item.getKeywords();
            int $i$f$flatMap = 0;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : list$iv$iv) {
                Iterable $this$flatMap$iv = list$iv$iv;
                String it2 = (String) element$iv$iv;
                Iterable $this$map$iv2 = $this$map$iv;
                CollectionsKt.addAll(destination$iv$iv2, Tokenize.terms$default(Tokenize.INSTANCE, it2, false, 2, null));
                list$iv$iv = $this$flatMap$iv;
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map;
                $i$f$flatMap = $i$f$flatMap;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            Iterable $this$map$iv3 = $this$map$iv;
            int $i$f$map2 = $i$f$map;
            Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            Iterable $this$forEach$iv2 = (List) destination$iv$iv2;
            for (Object element$iv2 : $this$forEach$iv2) {
                String it3 = (String) element$iv2;
                final MemoryIndex$docs$1$3$1 memoryIndex$docs$1$3$1 = MemoryIndex$docs$1$3$1.INSTANCE;
                counts.merge(it3, 2, new BiFunction() { // from class: com.mibot.core.memory.MemoryIndex$$ExternalSyntheticLambda1
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return MemoryIndex.docs$lambda$5$lambda$4$lambda$3(memoryIndex$docs$1$3$1, obj, obj2);
                    }
                });
                $this$forEach$iv2 = $this$forEach$iv2;
            }
            destination$iv$iv.add(counts);
            $this$map$iv = $this$map$iv3;
            $i$f$map = $i$f$map2;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
        }
        this.docs = (List) destination$iv$iv;
        Iterable $this$map$iv4 = this.docs;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
        for (Object item$iv$iv2 : $this$map$iv4) {
            Map d = (Map) item$iv$iv2;
            destination$iv$iv3.add(Integer.valueOf(CollectionsKt.sumOfInt(d.values())));
        }
        this.lengths = (List) destination$iv$iv3;
        Iterable $this$map$iv5 = this.items;
        int $i$f$map3 = 0;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
        Iterable $this$mapTo$iv$iv3 = $this$map$iv5;
        int $i$f$mapTo = 0;
        Iterator it4 = $this$mapTo$iv$iv3.iterator();
        while (it4.hasNext()) {
            Object item$iv$iv3 = it4.next();
            MemoryItem it5 = (MemoryItem) item$iv$iv3;
            Iterable $this$flatMap$iv2 = it5.getKeywords();
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv2 : $this$flatMap$iv2) {
                Iterable $this$map$iv6 = $this$map$iv5;
                String k = (String) element$iv$iv2;
                int $i$f$map4 = $i$f$map3;
                Tokenize tokenize = Tokenize.INSTANCE;
                Iterable $this$mapTo$iv$iv4 = $this$mapTo$iv$iv3;
                String lowerCase = k.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                CollectionsKt.addAll(destination$iv$iv5, Tokenize.terms$default(tokenize, lowerCase, false, 2, null));
                $this$map$iv5 = $this$map$iv6;
                $i$f$mapTo = $i$f$mapTo;
                $i$f$map3 = $i$f$map4;
                $this$mapTo$iv$iv3 = $this$mapTo$iv$iv4;
                it4 = it4;
            }
            destination$iv$iv4.add(CollectionsKt.toSet((List) destination$iv$iv5));
            $this$map$iv5 = $this$map$iv5;
            $i$f$mapTo = $i$f$mapTo;
            $i$f$map3 = $i$f$map3;
            it4 = it4;
        }
        this.keywordTerms = (List) destination$iv$iv4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer docs$lambda$5$lambda$1$lambda$0(Function2 $tmp0, Object p0, Object p1) {
        return (Integer) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer docs$lambda$5$lambda$4$lambda$3(Function2 $tmp0, Object p0, Object p1) {
        return (Integer) $tmp0.invoke(p0, p1);
    }

    public static /* synthetic */ List search$default(MemoryIndex memoryIndex, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return memoryIndex.search(str, i, z);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:127:0x0421  */
    /* JADX WARN: Code duplicated, block: B:128:0x042a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0461 A[LOOP:9: B:129:0x045b->B:131:0x0461, LOOP_END] */
    public final List<Pair<MemoryItem, Double>> search(String query, int limit, boolean includePending) {
        int $i$f$mapNotNullTo;
        Iterable $this$forEach$iv$iv$iv;
        String q;
        int $i$f$forEach;
        Iterator it;
        Pair pair;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean relevant;
        double avgLen;
        double norm;
        double dDoubleValue;
        Map df;
        Pair pair2;
        int count$iv;
        double avgLen2;
        Intrinsics.checkNotNullParameter(query, "query");
        Iterable $this$filter$iv = CollectionsKt.getIndices(this.items);
        Collection destination$iv$iv = new ArrayList();
        for (Integer num : $this$filter$iv) {
            int it2 = num.intValue();
            if (includePending || this.items.get(it2).getStatus() == MemoryStatus.active) {
                destination$iv$iv.add(num);
            }
        }
        List eligible = (List) destination$iv$iv;
        if (eligible.isEmpty() || limit <= 0) {
            return CollectionsKt.emptyList();
        }
        double corpus = Math.max(eligible.size(), 50);
        Iterator it3 = eligible.iterator();
        int iIntValue = 0;
        while (it3.hasNext()) {
            int it4 = ((Number) it3.next()).intValue();
            iIntValue += this.lengths.get(it4).intValue();
        }
        double avgLen3 = ((double) iIntValue) / ((double) eligible.size());
        String q2 = query.toLowerCase(Locale.ROOT);
        String str = "toLowerCase(...)";
        Intrinsics.checkNotNullExpressionValue(q2, "toLowerCase(...)");
        Iterable $this$filter$iv2 = CollectionsKt.distinct(Tokenize.INSTANCE.terms(q2, true));
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            String it5 = (String) element$iv$iv;
            if (!STOP_TERMS.contains(it5)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List terms = (List) destination$iv$iv2;
        if (terms.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Set termSet = CollectionsKt.toSet(terms);
        List $this$associateWith$iv = terms;
        int $i$f$associateWith = 0;
        Map result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
        int $i$f$associateWithTo = 0;
        for (Object element$iv$iv2 : $this$associateWithTo$iv$iv) {
            Iterable $this$associateWith$iv2 = $this$associateWith$iv;
            int $i$f$associateWith2 = $i$f$associateWith;
            Map map = result$iv;
            Iterable $this$associateWithTo$iv$iv2 = $this$associateWithTo$iv$iv;
            String t = (String) element$iv$iv2;
            int $i$f$associateWithTo2 = $i$f$associateWithTo;
            List $this$count$iv = eligible;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                avgLen2 = avgLen3;
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    $this$count$iv = $this$count$iv;
                    int it6 = ((Number) element$iv).intValue();
                    avgLen3 = avgLen3;
                    if (this.docs.get(it6).containsKey(t)) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                avgLen2 = avgLen3;
            }
            map.put(element$iv$iv2, Integer.valueOf(count$iv));
            $this$associateWith$iv = $this$associateWith$iv2;
            $i$f$associateWith = $i$f$associateWith2;
            $this$associateWithTo$iv$iv = $this$associateWithTo$iv$iv2;
            $i$f$associateWithTo = $i$f$associateWithTo2;
            avgLen3 = avgLen2;
        }
        double avgLen4 = avgLen3;
        Map df2 = result$iv;
        Map $this$mapValues$iv = df2;
        int $i$f$mapValues = 0;
        Map destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
        int $i$f$mapValuesTo = 0;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Map $this$mapValues$iv2 = $this$mapValues$iv;
            Object key = it$iv$iv.getKey();
            int $i$f$mapValues2 = $i$f$mapValues;
            int n = ((Number) ((Map.Entry) element$iv$iv$iv).getValue()).intValue();
            Map $this$mapValuesTo$iv$iv2 = $this$mapValuesTo$iv$iv;
            String q3 = q2;
            double d = (corpus - ((double) n)) + 0.5d;
            double corpus2 = corpus;
            double corpus3 = n;
            destination$iv$iv3.put(key, Double.valueOf(Math.log(((double) 1) + (d / (corpus3 + 0.5d)))));
            q2 = q3;
            $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv2;
            $this$mapValues$iv = $this$mapValues$iv2;
            $i$f$mapValues = $i$f$mapValues2;
            $i$f$mapValuesTo = $i$f$mapValuesTo;
            $this$associateByTo$iv$iv$iv = $this$associateByTo$iv$iv$iv;
            str = str;
            corpus = corpus2;
        }
        String kw = str;
        String q4 = q2;
        List $this$mapNotNull$iv = eligible;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv4 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo2 = 0;
        Iterable $this$forEach$iv$iv$iv2 = $this$mapNotNullTo$iv$iv;
        int $i$f$forEach2 = 0;
        Iterator it7 = $this$forEach$iv$iv$iv2.iterator();
        while (it7.hasNext()) {
            Object element$iv$iv$iv2 = it7.next();
            List eligible2 = eligible;
            int i = ((Number) element$iv$iv$iv2).intValue();
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            Map<String, Integer> map2 = this.docs.get(i);
            Iterable $this$filter$iv3 = terms;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                List terms2 = terms;
                int $i$f$mapNotNull2 = $i$f$mapNotNull;
                String it8 = (String) element$iv$iv3;
                if (map2.containsKey(it8)) {
                    destination$iv$iv5.add(element$iv$iv3);
                }
                terms = terms2;
                $i$f$mapNotNull = $i$f$mapNotNull2;
            }
            List terms3 = terms;
            int $i$f$mapNotNull3 = $i$f$mapNotNull;
            List<String> matched = (List) destination$iv$iv5;
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            if (matched.isEmpty()) {
                df = df2;
                $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
                q = q4;
                $i$f$forEach = $i$f$forEach2;
                it = it7;
                avgLen = avgLen4;
                pair2 = null;
            } else {
                List $this$filterNot$iv = matched;
                Tokenize tokenize = Tokenize.INSTANCE;
                $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                Collection destination$iv$iv6 = new ArrayList();
                for (Object element$iv$iv4 : $this$filterNot$iv) {
                    Iterable $this$filterNot$iv2 = $this$filterNot$iv;
                    Iterable $this$forEach$iv$iv$iv3 = $this$forEach$iv$iv$iv2;
                    String p0 = (String) element$iv$iv4;
                    if (!tokenize.isUnigram$core(p0)) {
                        destination$iv$iv6.add(element$iv$iv4);
                    }
                    $this$filterNot$iv = $this$filterNot$iv2;
                    $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv3;
                }
                $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
                List multi = (List) destination$iv$iv6;
                Iterable $this$any$iv = this.items.get(i).getKeywords();
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    q = q4;
                    $i$f$forEach = $i$f$forEach2;
                    it = it7;
                    z = false;
                    pair = null;
                } else {
                    Iterator it9 = $this$any$iv.iterator();
                    while (true) {
                        if (!it9.hasNext()) {
                            q = q4;
                            $i$f$forEach = $i$f$forEach2;
                            it = it7;
                            pair = null;
                            z = false;
                            break;
                        }
                        Object element$iv2 = it9.next();
                        String kw2 = (String) element$iv2;
                        Iterable $this$any$iv2 = $this$any$iv;
                        String k = kw2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(k, kw);
                        Iterator it10 = it9;
                        $i$f$forEach = $i$f$forEach2;
                        it = it7;
                        pair = null;
                        Iterable kt = Tokenize.terms$default(Tokenize.INSTANCE, k, false, 2, null);
                        Object element$iv$iv$iv3 = element$iv$iv$iv2;
                        q = q4;
                        if (!StringsKt.contains$default((CharSequence) q4, (CharSequence) k, false, 2, (Object) null)) {
                            if (!((Collection) kt).isEmpty()) {
                                Iterable $this$all$iv = kt;
                                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                                    Iterator it11 = $this$all$iv.iterator();
                                    while (true) {
                                        if (!it11.hasNext()) {
                                            z3 = true;
                                            break;
                                        }
                                        Object element$iv3 = it11.next();
                                        String it12 = (String) element$iv3;
                                        if (!termSet.contains(it12)) {
                                            z3 = false;
                                            break;
                                        }
                                    }
                                } else {
                                    z3 = true;
                                }
                                z2 = z3;
                            }
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                        $i$f$forEach2 = $i$f$forEach;
                        it7 = it;
                        $this$any$iv = $this$any$iv2;
                        it9 = it10;
                        element$iv$iv$iv2 = element$iv$iv$iv3;
                        q4 = q;
                    }
                }
                boolean keywordHit = z;
                if (keywordHit || multi.size() >= 2) {
                    z4 = true;
                } else {
                    z4 = true;
                    if (multi.size() != 1 || ((Number) MapsKt.getValue(df2, CollectionsKt.single(multi))).intValue() != 1 || !this.keywordTerms.get(i).contains(CollectionsKt.single(multi))) {
                        relevant = false;
                    }
                    if (relevant) {
                        avgLen = avgLen4;
                        norm = (((this.lengths.get(i).doubleValue() * 0.75d) / RangesKt.coerceAtLeast(avgLen, 1.0d)) + 0.25d) * 1.2d;
                        dDoubleValue = 0.0d;
                        for (String t2 : matched) {
                            int tf = ((Number) MapsKt.getValue(map2, t2)).intValue();
                            dDoubleValue += ((((Number) MapsKt.getValue(destination$iv$iv3, t2)).doubleValue() * ((double) tf)) * 2.2d) / (((double) tf) + norm);
                            df2 = df2;
                            matched = matched;
                        }
                        df = df2;
                        double score = dDoubleValue;
                        pair2 = TuplesKt.to(this.items.get(i), Double.valueOf(score));
                    } else {
                        df = df2;
                        pair2 = pair;
                        avgLen = avgLen4;
                    }
                }
                relevant = z4;
                if (relevant) {
                    df = df2;
                    pair2 = pair;
                    avgLen = avgLen4;
                } else {
                    avgLen = avgLen4;
                    norm = (((this.lengths.get(i).doubleValue() * 0.75d) / RangesKt.coerceAtLeast(avgLen, 1.0d)) + 0.25d) * 1.2d;
                    dDoubleValue = 0.0d;
                    while (r8.hasNext()) {
                        int tf2 = ((Number) MapsKt.getValue(map2, t2)).intValue();
                        dDoubleValue += ((((Number) MapsKt.getValue(destination$iv$iv3, t2)).doubleValue() * ((double) tf2)) * 2.2d) / (((double) tf2) + norm);
                        df2 = df2;
                        matched = matched;
                    }
                    df = df2;
                    double score2 = dDoubleValue;
                    pair2 = TuplesKt.to(this.items.get(i), Double.valueOf(score2));
                }
            }
            if (pair2 != null) {
                destination$iv$iv4.add(pair2);
            }
            avgLen4 = avgLen;
            $i$f$forEach2 = $i$f$forEach;
            termSet = termSet;
            eligible = eligible2;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
            it7 = it;
            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            df2 = df;
            terms = terms3;
            $i$f$mapNotNull = $i$f$mapNotNull3;
            $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv;
            q4 = q;
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv4;
        return CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.memory.MemoryIndex$search$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t3, T t4) {
                Pair it13 = (Pair) t4;
                Double d2 = (Double) it13.getSecond();
                Pair it14 = (Pair) t3;
                return ComparisonsKt.compareValues(d2, (Double) it14.getSecond());
            }
        }), limit);
    }

    /* JADX INFO: compiled from: MemoryIndex.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/memory/MemoryIndex$Companion;", "", "<init>", "()V", "K1", "", "B", "KEYWORD_TF", "", "MIN_CORPUS", "STOP_TERMS", "", "", "getSTOP_TERMS", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getSTOP_TERMS() {
            return MemoryIndex.STOP_TERMS;
        }
    }
}

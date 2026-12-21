package com.mibot.core.usage;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013J\"\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017J\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/usage/UsageQuery;", "", "<init>", "()V", "HOUR_MS", "", "MAX_DAILY_BARS", "", "report", "Lcom/mibot/core/usage/UsageReport;", "snapshot", "Lcom/mibot/core/usage/UsageSnapshot;", "range", "Lcom/mibot/core/usage/UsageRange;", MainScreenWatch.KEY_NOW, "Ljava/time/Instant;", "zone", "Ljava/time/ZoneId;", "live", "", "", "days", "Lkotlin/Pair;", "Ljava/time/LocalDate;", "today", "add", "Lcom/mibot/core/usage/UsageTotals;", "o", "share", "", "part", "whole", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageQuery {
    private static final long HOUR_MS = 3600000;
    public static final UsageQuery INSTANCE = new UsageQuery();
    public static final int MAX_DAILY_BARS = 45;

    private UsageQuery() {
    }

    public final UsageReport report(UsageSnapshot snapshot, UsageRange range, Instant now, final ZoneId zone, Map<String, String> live) {
        List lastDays;
        Function1 slot;
        UsageStep step;
        List starts;
        LocalDate localDate;
        int $i$f$map;
        String str;
        Object answer$iv$iv$iv;
        Object answer$iv$iv$iv2;
        Object answer$iv$iv$iv3;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(live, "live");
        long nowHour = Math.floorDiv(now.toEpochMilli(), 3600000L);
        LocalDate today = now.atZone(zone).toLocalDate();
        List lastDays2 = null;
        if (Intrinsics.areEqual(range, UsageRange.Last24Hours.INSTANCE)) {
            final long first = nowHour - ((long) 23);
            UsageStep step2 = UsageStep.Hour;
            Iterable $this$map$iv = RangesKt.until(0, 24);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            Iterator<Integer> it = $this$mapTo$iv$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(LocalDateTime.ofInstant(Instant.ofEpochMilli((((long) item$iv$iv) + first) * 3600000), zone));
                lastDays2 = lastDays2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                step2 = step2;
            }
            step = step2;
            List starts2 = (List) destination$iv$iv;
            List $this$map$iv2 = starts2;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                destination$iv$iv2.add(null);
                starts2 = starts2;
            }
            List starts3 = starts2;
            List lastDays3 = (List) destination$iv$iv2;
            lastDays = lastDays3;
            slot = new Function1() { // from class: com.mibot.core.usage.UsageQuery$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UsageQuery.report$lambda$3(first, ((Long) obj).longValue());
                }
            };
            starts = starts3;
        } else {
            if (!(range instanceof UsageRange.LastDays) && !(range instanceof UsageRange.Custom)) {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNull(today);
            Pair<LocalDate, LocalDate> pairDays = days(range, today);
            final LocalDate from = pairDays.component1();
            final LocalDate to = pairDays.component2();
            int count = ((int) ChronoUnit.DAYS.between(from, to)) + 1;
            final int days = count > 45 ? 7 : 1;
            UsageStep step3 = days == 7 ? UsageStep.Week : UsageStep.Day;
            int bars = ((count + days) - 1) / days;
            Iterable $this$map$iv3 = RangesKt.until(0, bars);
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            Iterable $this$mapTo$iv$iv2 = $this$map$iv3;
            int $i$f$mapTo = 0;
            Iterator<Integer> it2 = $this$mapTo$iv$iv2.iterator();
            while (it2.hasNext()) {
                int item$iv$iv3 = ((IntIterator) it2).nextInt();
                destination$iv$iv3.add(from.plusDays(((long) item$iv$iv3) * ((long) days)).atStartOfDay());
                $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2;
                $this$map$iv3 = $this$map$iv3;
                $i$f$mapTo = $i$f$mapTo;
            }
            List starts4 = (List) destination$iv$iv3;
            Iterable $this$map$iv4 = RangesKt.until(0, bars);
            int $i$f$map2 = 0;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
            Iterable $this$mapTo$iv$iv3 = $this$map$iv4;
            int $i$f$mapTo2 = 0;
            Iterator<Integer> it3 = $this$mapTo$iv$iv3.iterator();
            while (it3.hasNext()) {
                int item$iv$iv4 = ((IntIterator) it3).nextInt();
                List starts5 = starts4;
                if (days == 1) {
                    localDate = null;
                } else {
                    LocalDate localDatePlusDays = from.plusDays((((long) item$iv$iv4) * 7) + ((long) 6));
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                    localDate = (LocalDate) ComparisonsKt.minOf(localDatePlusDays, to);
                }
                destination$iv$iv4.add(localDate);
                $this$map$iv4 = $this$map$iv4;
                starts4 = starts5;
                $i$f$map2 = $i$f$map2;
                $this$mapTo$iv$iv3 = $this$mapTo$iv$iv3;
                $i$f$mapTo2 = $i$f$mapTo2;
            }
            List starts6 = starts4;
            List lastDays4 = (List) destination$iv$iv4;
            lastDays = lastDays4;
            slot = new Function1() { // from class: com.mibot.core.usage.UsageQuery$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UsageQuery.report$lambda$6(zone, from, to, days, ((Long) obj).longValue());
                }
            };
            step = step3;
            starts = starts6;
        }
        long[] bars2 = new long[starts.size()];
        int size = starts.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new HashMap());
        }
        ArrayList list$iv$iv = arrayList;
        HashMap byKey = new HashMap();
        final HashMap firstSeen = new HashMap();
        UsageTotals usageTotals = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
        Iterator<UsageRow> it4 = snapshot.getRows().iterator();
        while (it4.hasNext()) {
            UsageRow row = it4.next();
            it4 = it4;
            String providerId = row.getKey().getProviderId();
            Long lValueOf = Long.valueOf(row.getHour());
            nowHour = nowHour;
            final AnonymousClass7 anonymousClass7 = AnonymousClass7.INSTANCE;
            firstSeen.merge(providerId, lValueOf, new BiFunction() { // from class: com.mibot.core.usage.UsageQuery$$ExternalSyntheticLambda2
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return UsageQuery.report$lambda$8(anonymousClass7, obj, obj2);
                }
            });
            Integer num = (Integer) slot.invoke(Long.valueOf(row.getHour()));
            if (num != null) {
                int i2 = num.intValue();
                long t = row.getCounts().getInput() + row.getCounts().getOutput();
                bars2[i2] = bars2[i2] + t;
                if (t > 0) {
                    HashMap map = (HashMap) list$iv$iv.get(i2);
                    String providerId2 = row.getKey().getProviderId();
                    Long lValueOf2 = Long.valueOf(t);
                    final AnonymousClass8 anonymousClass8 = AnonymousClass8.INSTANCE;
                    map.merge(providerId2, lValueOf2, new BiFunction() { // from class: com.mibot.core.usage.UsageQuery$$ExternalSyntheticLambda3
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            return UsageQuery.report$lambda$9(anonymousClass8, obj, obj2);
                        }
                    });
                }
                HashMap map2 = byKey;
                UsageKey key = row.getKey();
                UsageTotals usageTotals2 = (UsageTotals) byKey.get(row.getKey());
                if (usageTotals2 == null) {
                    usageTotals2 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
                }
                map2.put(key, usageTotals2.plus(row.getCounts()));
                usageTotals = usageTotals.plus(row.getCounts());
                slot = slot;
            }
        }
        Iterable<IndexedValue> $this$associate$iv = CollectionsKt.withIndex(live.keySet());
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv5 = new LinkedHashMap(capacity$iv);
        for (IndexedValue indexedValue : $this$associate$iv) {
            int i3 = indexedValue.getIndex();
            String id = (String) indexedValue.component2();
            Iterable $this$associate$iv2 = $this$associate$iv;
            Pair pair = TuplesKt.to(id, Integer.valueOf(i3));
            destination$iv$iv5.put(pair.getFirst(), pair.getSecond());
            $this$associate$iv = $this$associate$iv2;
        }
        Iterable iterableKeySet = firstSeen.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$filter$iv = iterableKeySet;
        int $i$f$filter = 0;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Iterable $this$filter$iv2 = $this$filter$iv;
            int $i$f$filter2 = $i$f$filter;
            String it5 = (String) element$iv$iv;
            if (!live.containsKey(it5)) {
                destination$iv$iv6.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
            $i$f$filter = $i$f$filter2;
        }
        final Comparator comparator = new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                String it6 = (String) t2;
                Comparable comparable = (Comparable) MapsKt.getValue(firstSeen, it6);
                String it7 = (String) t3;
                return ComparisonsKt.compareValues(comparable, (Comparable) MapsKt.getValue(firstSeen, it7));
            }
        };
        Iterable<IndexedValue> $this$associate$iv3 = CollectionsKt.withIndex(CollectionsKt.sortedWith((List) destination$iv$iv6, new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                int previousCompare = comparator.compare(t2, t3);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                String it6 = (String) t2;
                String it7 = (String) t3;
                return ComparisonsKt.compareValues(it6, it7);
            }
        }));
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv3, 10)), 16);
        Map destination$iv$iv7 = new LinkedHashMap(capacity$iv2);
        for (IndexedValue indexedValue2 : $this$associate$iv3) {
            int i4 = indexedValue2.getIndex();
            Iterable $this$associate$iv4 = $this$associate$iv3;
            String id2 = (String) indexedValue2.component2();
            Pair pair2 = TuplesKt.to(id2, Integer.valueOf(live.size() + i4));
            destination$iv$iv7.put(pair2.getFirst(), pair2.getSecond());
            $this$associate$iv3 = $this$associate$iv4;
            firstSeen = firstSeen;
        }
        Iterable iterableEntrySet = byKey.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$groupBy$iv = iterableEntrySet;
        int $i$f$groupBy = 0;
        Map destination$iv$iv8 = new LinkedHashMap();
        Iterable $this$groupByTo$iv$iv = $this$groupBy$iv;
        for (Object element$iv$iv2 : $this$groupByTo$iv$iv) {
            Iterable $this$groupBy$iv2 = $this$groupBy$iv;
            Map.Entry it6 = (Map.Entry) element$iv$iv2;
            String providerId3 = ((UsageKey) it6.getKey()).getProviderId();
            int $i$f$groupBy2 = $i$f$groupBy;
            HashMap byKey2 = byKey;
            Object value$iv$iv$iv = destination$iv$iv8.get(providerId3);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv3 = new ArrayList();
                destination$iv$iv8.put(providerId3, answer$iv$iv$iv3);
            } else {
                answer$iv$iv$iv3 = value$iv$iv$iv;
            }
            ((List) answer$iv$iv$iv3).add(element$iv$iv2);
            $this$groupBy$iv = $this$groupBy$iv2;
            byKey = byKey2;
            $i$f$groupBy = $i$f$groupBy2;
            $this$groupByTo$iv$iv = $this$groupByTo$iv$iv;
        }
        Map $this$map$iv5 = destination$iv$iv8;
        int $i$f$map3 = 0;
        Collection destination$iv$iv9 = new ArrayList($this$map$iv5.size());
        Map $this$mapTo$iv$iv4 = $this$map$iv5;
        int $i$f$mapTo3 = 0;
        Iterator it7 = $this$mapTo$iv$iv4.entrySet().iterator();
        while (it7.hasNext()) {
            Map.Entry item$iv$iv5 = (Map.Entry) it7.next();
            Map $this$map$iv6 = $this$map$iv5;
            String pid = (String) item$iv$iv5.getKey();
            Iterable entries = (List) item$iv$iv5.getValue();
            Map destination$iv$iv10 = new LinkedHashMap();
            for (Object element$iv$iv3 : entries) {
                int $i$f$map4 = $i$f$map3;
                Map.Entry it8 = (Map.Entry) element$iv$iv3;
                String model = ((UsageKey) it8.getKey()).getModel();
                Map $this$mapTo$iv$iv5 = $this$mapTo$iv$iv4;
                int $i$f$mapTo4 = $i$f$mapTo3;
                Object value$iv$iv$iv2 = destination$iv$iv10.get(model);
                if (value$iv$iv$iv2 == null) {
                    answer$iv$iv$iv2 = new ArrayList();
                    destination$iv$iv10.put(model, answer$iv$iv$iv2);
                } else {
                    answer$iv$iv$iv2 = value$iv$iv$iv2;
                }
                ((List) answer$iv$iv$iv2).add(element$iv$iv3);
                $i$f$map3 = $i$f$map4;
                $this$mapTo$iv$iv4 = $this$mapTo$iv$iv5;
                $i$f$mapTo3 = $i$f$mapTo4;
                it7 = it7;
            }
            int $i$f$map5 = $i$f$map3;
            Map $this$mapTo$iv$iv6 = $this$mapTo$iv$iv4;
            int $i$f$mapTo5 = $i$f$mapTo3;
            Iterator it9 = it7;
            Map $this$map$iv7 = destination$iv$iv10;
            int $i$f$map6 = 0;
            Collection destination$iv$iv11 = new ArrayList($this$map$iv7.size());
            Map $this$mapTo$iv$iv7 = $this$map$iv7;
            for (Map.Entry item$iv$iv6 : $this$mapTo$iv$iv7.entrySet()) {
                Map $this$map$iv8 = $this$map$iv7;
                String model2 = (String) item$iv$iv6.getKey();
                Iterable es = (List) item$iv$iv6.getValue();
                UsageTotals usageTotals3 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
                Iterator it10 = es.iterator();
                while (true) {
                    $i$f$map = $i$f$map6;
                    str = "<get-value>(...)";
                    if (!it10.hasNext()) {
                        break;
                    }
                    Object element$iv = it10.next();
                    Map.Entry e = (Map.Entry) element$iv;
                    UsageTotals a = usageTotals3;
                    Map $this$mapTo$iv$iv8 = $this$mapTo$iv$iv7;
                    UsageQuery usageQuery = INSTANCE;
                    LocalDate today2 = today;
                    Object value = e.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    usageTotals3 = usageQuery.add(a, (UsageTotals) value);
                    $i$f$map6 = $i$f$map;
                    $this$mapTo$iv$iv7 = $this$mapTo$iv$iv8;
                    today = today2;
                }
                Map $this$mapTo$iv$iv9 = $this$mapTo$iv$iv7;
                LocalDate today3 = today;
                UsageTotals mTotal = usageTotals3;
                Iterable $this$groupBy$iv3 = es;
                Map destination$iv$iv12 = new LinkedHashMap();
                for (Object element$iv$iv4 : $this$groupBy$iv3) {
                    Iterable $this$groupBy$iv4 = $this$groupBy$iv3;
                    Map.Entry it11 = (Map.Entry) element$iv$iv4;
                    UsagePurpose purpose = ((UsageKey) it11.getKey()).getPurpose();
                    List lastDays5 = lastDays;
                    Object value$iv$iv$iv3 = destination$iv$iv12.get(purpose);
                    if (value$iv$iv$iv3 == null) {
                        answer$iv$iv$iv = new ArrayList();
                        destination$iv$iv12.put(purpose, answer$iv$iv$iv);
                    } else {
                        answer$iv$iv$iv = value$iv$iv$iv3;
                    }
                    ((List) answer$iv$iv$iv).add(element$iv$iv4);
                    $this$groupBy$iv3 = $this$groupBy$iv4;
                    lastDays = lastDays5;
                    list$iv$iv = list$iv$iv;
                }
                List perBar = list$iv$iv;
                List lastDays6 = lastDays;
                Map $this$map$iv9 = destination$iv$iv12;
                int $i$f$map7 = 0;
                Collection destination$iv$iv13 = new ArrayList($this$map$iv9.size());
                Map $this$mapTo$iv$iv10 = $this$map$iv9;
                for (Map.Entry item$iv$iv7 : $this$mapTo$iv$iv10.entrySet()) {
                    Map $this$map$iv10 = $this$map$iv9;
                    UsagePurpose p = (UsagePurpose) item$iv$iv7.getKey();
                    Iterable ps = (List) item$iv$iv7.getValue();
                    UsageTotals usageTotals4 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
                    UsageTotals usageTotalsAdd = usageTotals4;
                    for (Object element$iv2 : ps) {
                        Map.Entry e2 = (Map.Entry) element$iv2;
                        UsageTotals a2 = usageTotalsAdd;
                        int $i$f$map8 = $i$f$map7;
                        UsageQuery usageQuery2 = INSTANCE;
                        Map $this$mapTo$iv$iv11 = $this$mapTo$iv$iv10;
                        Object value2 = e2.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, str);
                        usageTotalsAdd = usageQuery2.add(a2, (UsageTotals) value2);
                        $i$f$map7 = $i$f$map8;
                        $this$mapTo$iv$iv10 = $this$mapTo$iv$iv11;
                        str = str;
                    }
                    String str2 = str;
                    Object accumulator$iv = usageTotalsAdd;
                    destination$iv$iv13.add(TuplesKt.to(p, accumulator$iv));
                    $this$map$iv9 = $this$map$iv10;
                    str = str2;
                }
                final Comparator comparator2 = new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$lambda$31$lambda$25$$inlined$compareByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        Pair it12 = (Pair) t3;
                        Long lValueOf3 = Long.valueOf(((UsageTotals) it12.getSecond()).getTokens());
                        Pair it13 = (Pair) t2;
                        return ComparisonsKt.compareValues(lValueOf3, Long.valueOf(((UsageTotals) it13.getSecond()).getTokens()));
                    }
                };
                final Comparator comparator3 = new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$lambda$31$lambda$25$$inlined$thenByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        int previousCompare = comparator2.compare(t2, t3);
                        if (previousCompare != 0) {
                            return previousCompare;
                        }
                        Pair it12 = (Pair) t3;
                        Long lValueOf3 = Long.valueOf(((UsageTotals) it12.getSecond()).getCalls());
                        Pair it13 = (Pair) t2;
                        return ComparisonsKt.compareValues(lValueOf3, Long.valueOf(((UsageTotals) it13.getSecond()).getCalls()));
                    }
                };
                Iterable $this$map$iv11 = CollectionsKt.sortedWith((List) destination$iv$iv13, new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$lambda$31$lambda$25$$inlined$thenBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        int previousCompare = comparator3.compare(t2, t3);
                        if (previousCompare != 0) {
                            return previousCompare;
                        }
                        Pair it12 = (Pair) t2;
                        Integer numValueOf = Integer.valueOf(((UsagePurpose) it12.getFirst()).ordinal());
                        Pair it13 = (Pair) t3;
                        return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((UsagePurpose) it13.getFirst()).ordinal()));
                    }
                });
                int $i$f$map9 = 0;
                Collection destination$iv$iv14 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv11, 10));
                Iterable $this$mapTo$iv$iv12 = $this$map$iv11;
                int $i$f$mapTo6 = 0;
                for (Object item$iv$iv8 : $this$mapTo$iv$iv12) {
                    Pair pair3 = (Pair) item$iv$iv8;
                    Iterable $this$map$iv12 = $this$map$iv11;
                    UsagePurpose p2 = (UsagePurpose) pair3.component1();
                    int $i$f$map10 = $i$f$map9;
                    UsageTotals t2 = (UsageTotals) pair3.component2();
                    destination$iv$iv14.add(new PurposeUsage(p2, t2, INSTANCE.share(t2, mTotal)));
                    $this$mapTo$iv$iv12 = $this$mapTo$iv$iv12;
                    $i$f$map9 = $i$f$map10;
                    $this$map$iv11 = $this$map$iv12;
                    $i$f$mapTo6 = $i$f$mapTo6;
                    bars2 = bars2;
                }
                List purposes = (List) destination$iv$iv14;
                destination$iv$iv11.add(new Triple(model2, mTotal, purposes));
                $this$map$iv7 = $this$map$iv8;
                $i$f$map6 = $i$f$map;
                lastDays = lastDays6;
                $this$mapTo$iv$iv7 = $this$mapTo$iv$iv9;
                today = today3;
                list$iv$iv = perBar;
            }
            List perBar2 = list$iv$iv;
            List lastDays7 = lastDays;
            LocalDate today4 = today;
            long[] bars3 = bars2;
            List models = (List) destination$iv$iv11;
            List $this$fold$iv = models;
            UsageTotals usageTotals5 = new UsageTotals(0L, 0L, 0L, 0L, 0L, 31, null);
            UsageTotals usageTotalsAdd2 = usageTotals5;
            for (Object element$iv3 : $this$fold$iv) {
                Triple m = (Triple) element$iv3;
                UsageTotals a3 = usageTotalsAdd2;
                usageTotalsAdd2 = INSTANCE.add(a3, (UsageTotals) m.getSecond());
                $this$fold$iv = $this$fold$iv;
                usageTotals5 = usageTotals5;
            }
            UsageTotals pTotal = usageTotalsAdd2;
            final Comparator comparator4 = new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$lambda$31$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t3, T t4) {
                    Triple it12 = (Triple) t4;
                    Long lValueOf3 = Long.valueOf(((UsageTotals) it12.getSecond()).getTokens());
                    Triple it13 = (Triple) t3;
                    return ComparisonsKt.compareValues(lValueOf3, Long.valueOf(((UsageTotals) it13.getSecond()).getTokens()));
                }
            };
            final Comparator comparator5 = new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$lambda$31$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t3, T t4) {
                    int previousCompare = comparator4.compare(t3, t4);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    Triple it12 = (Triple) t4;
                    Long lValueOf3 = Long.valueOf(((UsageTotals) it12.getSecond()).getCalls());
                    Triple it13 = (Triple) t3;
                    return ComparisonsKt.compareValues(lValueOf3, Long.valueOf(((UsageTotals) it13.getSecond()).getCalls()));
                }
            };
            Iterable $this$map$iv13 = CollectionsKt.sortedWith(models, new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$lambda$31$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t3, T t4) {
                    int previousCompare = comparator5.compare(t3, t4);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    Triple it12 = (Triple) t3;
                    Comparable comparable = (Comparable) it12.getFirst();
                    Triple it13 = (Triple) t4;
                    return ComparisonsKt.compareValues(comparable, (Comparable) it13.getFirst());
                }
            });
            int $i$f$map11 = 0;
            Collection destination$iv$iv15 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv13, 10));
            for (Object item$iv$iv9 : $this$map$iv13) {
                Triple triple = (Triple) item$iv$iv9;
                String m2 = (String) triple.component1();
                List models2 = models;
                UsageTotals t3 = (UsageTotals) triple.component2();
                List ps2 = (List) triple.component3();
                destination$iv$iv15.add(new ModelUsage(m2, t3, INSTANCE.share(t3, pTotal), ps2));
                $this$map$iv13 = $this$map$iv13;
                $i$f$map11 = $i$f$map11;
                models = models2;
            }
            List sortedModels = (List) destination$iv$iv15;
            String str3 = live.get(pid);
            String name = (str3 == null && (str3 = snapshot.getProviderNames().get(pid)) == null) ? pid : str3;
            boolean z = !live.containsKey(pid);
            double dShare = INSTANCE.share(pTotal, usageTotals);
            Integer num2 = (Integer) destination$iv$iv5.get(pid);
            destination$iv$iv9.add(new ProviderUsage(pid, name, z, pTotal, dShare, sortedModels, num2 != null ? num2.intValue() : ((Number) MapsKt.getValue(destination$iv$iv7, pid)).intValue()));
            $this$map$iv5 = $this$map$iv6;
            $i$f$map3 = $i$f$map5;
            $this$mapTo$iv$iv4 = $this$mapTo$iv$iv6;
            $i$f$mapTo3 = $i$f$mapTo5;
            it7 = it9;
            lastDays = lastDays7;
            bars2 = bars3;
            today = today4;
            list$iv$iv = perBar2;
        }
        List perBar3 = list$iv$iv;
        List lastDays8 = lastDays;
        long[] bars4 = bars2;
        ArrayList arrayList2 = (List) destination$iv$iv9;
        final Comparator comparator6 = new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                ProviderUsage it12 = (ProviderUsage) t5;
                Long lValueOf3 = Long.valueOf(it12.getTotals().getTokens());
                ProviderUsage it13 = (ProviderUsage) t4;
                return ComparisonsKt.compareValues(lValueOf3, Long.valueOf(it13.getTotals().getTokens()));
            }
        };
        final Comparator comparator7 = new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                int previousCompare = comparator6.compare(t4, t5);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                ProviderUsage it12 = (ProviderUsage) t5;
                Long lValueOf3 = Long.valueOf(it12.getTotals().getCalls());
                ProviderUsage it13 = (ProviderUsage) t4;
                return ComparisonsKt.compareValues(lValueOf3, Long.valueOf(it13.getTotals().getCalls()));
            }
        };
        List providers = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.mibot.core.usage.UsageQuery$report$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                int previousCompare = comparator7.compare(t4, t5);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                ProviderUsage it12 = (ProviderUsage) t4;
                Integer numValueOf = Integer.valueOf(it12.getOrder());
                ProviderUsage it13 = (ProviderUsage) t5;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(it13.getOrder()));
            }
        });
        Iterable $this$map$iv14 = CollectionsKt.getIndices(starts);
        Collection destination$iv$iv16 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv14, 10));
        Iterable $this$mapTo$iv$iv13 = $this$map$iv14;
        Iterator<Integer> it12 = $this$mapTo$iv$iv13.iterator();
        while (it12.hasNext()) {
            int item$iv$iv10 = ((IntIterator) it12).nextInt();
            destination$iv$iv16.add(new UsageBucket((LocalDateTime) starts.get(item$iv$iv10), bars4[item$iv$iv10], (Map) perBar3.get(item$iv$iv10), (LocalDate) lastDays8.get(item$iv$iv10)));
            $this$mapTo$iv$iv13 = $this$mapTo$iv$iv13;
            starts = starts;
        }
        return new UsageReport(range, step, usageTotals, (List) destination$iv$iv16, providers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer report$lambda$3(long $first, long h) {
        Long lValueOf = Long.valueOf(h - $first);
        long it = lValueOf.longValue();
        boolean z = false;
        if (0 <= it && it < 24) {
            z = true;
        }
        if (!z) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return Integer.valueOf((int) lValueOf.longValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer report$lambda$6(ZoneId $zone, LocalDate $from, LocalDate $to, int $days, long h) {
        LocalDate d = Instant.ofEpochMilli(3600000 * h).atZone($zone).toLocalDate();
        if (d.compareTo((ChronoLocalDate) $from) < 0 || d.compareTo((ChronoLocalDate) $to) > 0) {
            return null;
        }
        return Integer.valueOf(((int) ChronoUnit.DAYS.between($from, d)) / $days);
    }

    /* JADX INFO: renamed from: com.mibot.core.usage.UsageQuery$report$7, reason: invalid class name */
    /* JADX INFO: compiled from: UsageQuery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function2<Long, Long, Long> {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        AnonymousClass7() {
            super(2, ComparisonsKt.class, "minOf", "minOf(JJ)J", 1);
        }

        public final Long invoke(long p0, long p1) {
            return Long.valueOf(Math.min(p0, p1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Long invoke(Long l, Long l2) {
            return invoke(l.longValue(), l2.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long report$lambda$8(Function2 $tmp0, Object p0, Object p1) {
        return (Long) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: renamed from: com.mibot.core.usage.UsageQuery$report$8, reason: invalid class name */
    /* JADX INFO: compiled from: UsageQuery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass8 extends FunctionReferenceImpl implements Function2<Long, Long, Long> {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        AnonymousClass8() {
            super(2, Long.TYPE, "plus", "plus(J)J", 0);
        }

        public final Long invoke(long p0, long p1) {
            return Long.valueOf(p0 + p1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Long invoke(Long l, Long l2) {
            return invoke(l.longValue(), l2.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long report$lambda$9(Function2 $tmp0, Object p0, Object p1) {
        return (Long) $tmp0.invoke(p0, p1);
    }

    public final Pair<LocalDate, LocalDate> days(UsageRange range, LocalDate today) {
        LocalDate to;
        LocalDate from;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(today, "today");
        if (range instanceof UsageRange.LastDays) {
            return TuplesKt.to(today.minusDays(((long) RangesKt.coerceAtLeast(((UsageRange.LastDays) range).getDays(), 1)) - 1), today);
        }
        if (!(range instanceof UsageRange.Custom)) {
            if (Intrinsics.areEqual(range, UsageRange.Last24Hours.INSTANCE)) {
                return TuplesKt.to(today.minusDays(1L), today);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (((UsageRange.Custom) range).getFrom().compareTo((ChronoLocalDate) ((UsageRange.Custom) range).getTo()) <= 0) {
            to = ((UsageRange.Custom) range).getFrom();
            from = ((UsageRange.Custom) range).getTo();
        } else {
            to = ((UsageRange.Custom) range).getTo();
            from = ((UsageRange.Custom) range).getFrom();
        }
        return TuplesKt.to(to, from);
    }

    private final UsageTotals add(UsageTotals $this$add, UsageTotals o) {
        return new UsageTotals($this$add.getInput() + o.getInput(), $this$add.getOutput() + o.getOutput(), $this$add.getCached() + o.getCached(), $this$add.getCalls() + o.getCalls(), $this$add.getCallsWithoutUsage() + o.getCallsWithoutUsage());
    }

    private final double share(UsageTotals part, UsageTotals whole) {
        if (whole.getTokens() <= 0) {
            return 0.0d;
        }
        return part.getTokens() / whole.getTokens();
    }
}

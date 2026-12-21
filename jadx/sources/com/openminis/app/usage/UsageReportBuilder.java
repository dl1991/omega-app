package com.openminis.app.usage;

import com.mibot.cap.phone.setup.RootControl;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J<\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000fH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J%\u0010!\u001a\n \"*\u0004\u0018\u00010\u001e0\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0002¢\u0006\u0002\u0010&J(\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0002J.\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000f2\u0006\u0010.\u001a\u00020(2\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J*\u0010/\u001a\u0002002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002010\u000f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020403H\u0002J\\\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002010\u000f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000204032\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u0002060\u000fH\u0002J*\u0010;\u001a\b\u0012\u0004\u0012\u0002060\u000f2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002060\u000f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0002JD\u0010>\u001a\b\u0012\u0004\u0012\u0002060\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002010\u000f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000204032\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J8\u0010?\u001a\b\u0012\u0004\u0012\u0002060\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002010\u000f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000204032\u0006\u0010@\u001a\u000204H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/openminis/app/usage/UsageReportBuilder;", "", "<init>", "()V", "UNKNOWN_PROVIDER", "", "UNKNOWN_MODEL", "REMOVED_INSTANCE", "UNRECORDED_INSTANCE", "MAX_DAY_BUCKETS", "", "MAX_WEEK_BUCKETS", "build", "Lcom/openminis/app/usage/UsageReport;", "rows", "", "Lcom/openminis/app/usage/UsageRow;", "q", "Lcom/openminis/app/usage/UsageQuery;", "resolveProvider", "row", "model", "liveById", "", "Lcom/openminis/app/usage/LiveInstance;", "liveModels", "Lcom/openminis/app/usage/LiveModel;", "startOf", "", "date", "Ljava/time/LocalDate;", "zone", "Ljava/time/ZoneId;", "weekStart", "kotlin.jvm.PlatformType", "d", "first", "Ljava/time/DayOfWeek;", "(Ljava/time/LocalDate;Ljava/time/DayOfWeek;)Ljava/time/LocalDate;", "granularityFor", "Lcom/openminis/app/usage/UsageGranularity;", "range", "Lcom/openminis/app/usage/UsageRange;", RootControl.KEY_START, "today", "bucketBounds", "g", "totalsOf", "Lcom/openminis/app/usage/UsageTotals;", "Lcom/openminis/app/usage/UsageReportBuilder$Counted;", "capable", "Lkotlin/Function1;", "", "groupOf", "Lcom/openminis/app/usage/UsageGroup;", "key", "label", "rawIds", "children", "sorted", "groups", "pinnedLast", "providerGroups", "modelGroups", "exact", "Counted", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageReportBuilder {
    public static final int $stable = 0;
    public static final UsageReportBuilder INSTANCE = new UsageReportBuilder();
    private static final int MAX_DAY_BUCKETS = 60;
    private static final int MAX_WEEK_BUCKETS = 26;
    public static final String REMOVED_INSTANCE = "removed";
    public static final String UNKNOWN_MODEL = "";
    public static final String UNKNOWN_PROVIDER = "unknown";
    public static final String UNRECORDED_INSTANCE = "unrecorded";

    /* JADX INFO: compiled from: UsageReport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[UsageRange.values().length];
            try {
                iArr[UsageRange.TODAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UsageRange.LAST_7_DAYS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UsageRange.LAST_30_DAYS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UsageRange.ALL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[UsageGroupBy.values().length];
            try {
                iArr2[UsageGroupBy.PROVIDER.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[UsageGroupBy.MODEL.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[UsageGranularity.values().length];
            try {
                iArr3[UsageGranularity.HOUR.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr3[UsageGranularity.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[UsageGranularity.WEEK.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr3[UsageGranularity.MONTH.ordinal()] = 4;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private UsageReportBuilder() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UsageReport.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/usage/UsageReportBuilder$Counted;", "", "index", "", "row", "Lcom/openminis/app/usage/UsageRow;", "usage", "Lcom/openminis/app/usage/StoredUsage;", "model", "", "provider", "<init>", "(ILcom/openminis/app/usage/UsageRow;Lcom/openminis/app/usage/StoredUsage;Ljava/lang/String;Ljava/lang/String;)V", "getIndex", "()I", "getRow", "()Lcom/openminis/app/usage/UsageRow;", "getUsage", "()Lcom/openminis/app/usage/StoredUsage;", "getModel", "()Ljava/lang/String;", "getProvider", "cohort", "Lkotlin/Pair;", "getCohort", "()Lkotlin/Pair;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Counted {
        private final Pair<String, String> cohort;
        private final int index;
        private final String model;
        private final String provider;
        private final UsageRow row;
        private final StoredUsage usage;

        public Counted(int index, UsageRow row, StoredUsage usage, String model, String provider) {
            Intrinsics.checkNotNullParameter(row, "row");
            Intrinsics.checkNotNullParameter(usage, "usage");
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.index = index;
            this.row = row;
            this.usage = usage;
            this.model = model;
            this.provider = provider;
            String str = this.provider;
            ModelKey modelKey = ModelKey.INSTANCE;
            String str2 = this.model;
            this.cohort = TuplesKt.to(str, modelKey.merged(str2 == null ? "" : str2));
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getProvider() {
            return this.provider;
        }

        public final UsageRow getRow() {
            return this.row;
        }

        public final StoredUsage getUsage() {
            return this.usage;
        }

        public final Pair<String, String> getCohort() {
            return this.cohort;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UsageReport build(List<UsageRow> rows, UsageQuery q) {
        LocalDate localDateMinusDays;
        List listEmptyList;
        UsageGranularity usageGranularityGranularityFor;
        List<Long> listEmptyList2;
        UsageGranularity granularity;
        LocalDate startDate;
        List series;
        List<UsageGroup> listProviderGroups;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(q, "q");
        Iterable counted = new ArrayList(rows.size());
        Iterable $this$associateBy$iv = q.getLiveInstances();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            destination$iv$iv.put(((LiveInstance) element$iv$iv).getId(), element$iv$iv);
        }
        List<UsageRow> $this$forEachIndexed$iv = rows;
        int copied = 0;
        int invalid = 0;
        int index$iv = 0;
        int noUsage = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int i = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UsageRow row = (UsageRow) item$iv;
            StoredUsageParse p = StoredUsageJson.INSTANCE.parse(row.getUsageJson());
            if (Intrinsics.areEqual(p, StoredUsageParse.NoUsage.INSTANCE)) {
                noUsage++;
            } else if (Intrinsics.areEqual(p, StoredUsageParse.Invalid.INSTANCE)) {
                invalid++;
            } else {
                if (!(p instanceof StoredUsageParse.Valid)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (((StoredUsageParse.Valid) p).getUsage().getCopied()) {
                    copied++;
                } else {
                    String model = row.getModelId();
                    if (model == null) {
                        model = row.getSessionModelId();
                    }
                    ((Collection) counted).add(new Counted(index$iv, row, ((StoredUsageParse.Valid) p).getUsage(), model, INSTANCE.resolveProvider(row, model, destination$iv$iv, q.getLiveModels())));
                }
            }
            index$iv = i;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
        }
        LocalDate today = Instant.ofEpochMilli(q.getNowMs()).atZone(q.getZone()).toLocalDate();
        LocalDate localDatePlusDays = today.plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long endMs = startOf(localDatePlusDays, q.getZone());
        switch (WhenMappings.$EnumSwitchMapping$0[q.getRange().ordinal()]) {
            case 1:
                localDateMinusDays = today;
                break;
            case 2:
                localDateMinusDays = today.minusDays(6L);
                break;
            case 3:
                localDateMinusDays = today.minusDays(29L);
                break;
            case 4:
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : counted) {
                    if (((Counted) element$iv$iv2).getRow().getAtMs() < endMs) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                Iterator it = ((List) destination$iv$iv2).iterator();
                if (it.hasNext()) {
                    lValueOf = Long.valueOf(((Counted) it.next()).getRow().getAtMs());
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((Counted) it.next()).getRow().getAtMs());
                        if (lValueOf.compareTo(lValueOf2) > 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                Long l = lValueOf;
                localDateMinusDays = l != null ? Instant.ofEpochMilli(l.longValue()).atZone(q.getZone()).toLocalDate() : null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LocalDate startDate2 = localDateMinusDays;
        Long startMs = startDate2 != null ? Long.valueOf(INSTANCE.startOf(startDate2, q.getZone())) : null;
        if (startMs == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : counted) {
                long atMs = ((Counted) element$iv$iv3).getRow().getAtMs();
                if (startMs.longValue() <= atMs && atMs < endMs) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
            }
            listEmptyList = (List) destination$iv$iv3;
        }
        List<Counted> included = listEmptyList;
        int calendarDays = startDate2 != null ? (int) (ChronoUnit.DAYS.between(startDate2, today) + 1) : 0;
        if (startDate2 != null) {
            UsageReportBuilder usageReportBuilder = INSTANCE;
            UsageRange range = q.getRange();
            Intrinsics.checkNotNull(today);
            usageGranularityGranularityFor = usageReportBuilder.granularityFor(range, startDate2, today, q.getFirstWeekday());
        } else {
            usageGranularityGranularityFor = null;
        }
        UsageGranularity granularity2 = usageGranularityGranularityFor;
        if (startDate2 == null || granularity2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            Intrinsics.checkNotNull(today);
            listEmptyList2 = bucketBounds(granularity2, startDate2, today, q);
        }
        List<Long> list = listEmptyList2;
        if (list.isEmpty()) {
            series = CollectionsKt.emptyList();
            granularity = granularity2;
            startDate = startDate2;
        } else {
            int size = list.size() - 1;
            Tokens[] sums = new Tokens[size];
            for (int i2 = 0; i2 < size; i2++) {
                sums[i2] = new Tokens(0L, 0L, 0L, 0L, 15, null);
            }
            for (Counted c : included) {
                int it2 = CollectionsKt.binarySearch$default(list, Long.valueOf(c.getRow().getAtMs()), 0, 0, 6, (Object) null);
                today = today;
                if (it2 < 0) {
                    it2 = (-it2) - 2;
                }
                int idx = it2;
                if (idx >= 0 && idx < sums.length) {
                    sums[idx] = sums[idx].plus(c.getUsage());
                    granularity2 = granularity2;
                }
            }
            granularity = granularity2;
            int $i$f$mapIndexed = 0;
            Collection destination$iv$iv4 = new ArrayList(sums.length);
            int index$iv$iv = 0;
            int length = sums.length;
            int i3 = 0;
            while (i3 < length) {
                int $i$f$mapIndexed2 = $i$f$mapIndexed;
                int $i$f$mapIndexed3 = index$iv$iv;
                destination$iv$iv4.add(new UsageBucket(list.get($i$f$mapIndexed3).longValue(), list.get($i$f$mapIndexed3 + 1).longValue(), sums[i3]));
                i3++;
                index$iv$iv++;
                length = length;
                $i$f$mapIndexed = $i$f$mapIndexed2;
                startDate2 = startDate2;
            }
            startDate = startDate2;
            series = (List) destination$iv$iv4;
        }
        List $this$filter$iv = included;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv4 : $this$filter$iv) {
            Iterable $this$filter$iv2 = $this$filter$iv;
            Counted it3 = (Counted) element$iv$iv4;
            if (it3.getUsage().getCacheRead() + it3.getUsage().getCacheWrite() > 0) {
                destination$iv$iv5.add(element$iv$iv4);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        Collection destination$iv = new HashSet();
        for (Object item$iv2 : (List) destination$iv$iv5) {
            destination$iv.add(((Counted) item$iv2).getCohort());
        }
        final HashSet cohortsWithCache = (HashSet) destination$iv;
        Function1 capable = new Function1() { // from class: com.openminis.app.usage.UsageReportBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UsageReportBuilder.build$lambda$13(cohortsWithCache, (UsageReportBuilder.Counted) obj));
            }
        };
        UsageTotals totals = totalsOf(included, capable);
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv5 : included) {
            HashSet cohortsWithCache2 = cohortsWithCache;
            if (((Counted) element$iv$iv5).getUsage().getTotal() > 0) {
                destination$iv$iv6.add(element$iv$iv5);
            }
            cohortsWithCache = cohortsWithCache2;
        }
        List nonZero = (List) destination$iv$iv6;
        List $this$mapTo$iv = nonZero;
        Collection destination$iv2 = new HashSet();
        for (Object item$iv3 : $this$mapTo$iv) {
            destination$iv2.add(Instant.ofEpochMilli(((Counted) item$iv3).getRow().getAtMs()).atZone(q.getZone()).toLocalDate());
            list = list;
            $this$mapTo$iv = $this$mapTo$iv;
        }
        int activeDays = ((HashSet) destination$iv2).size();
        Collection destination$iv3 = new HashSet();
        for (Object item$iv4 : nonZero) {
            destination$iv3.add(((Counted) item$iv4).getRow().getSessionId());
            nonZero = nonZero;
        }
        int sessions = ((HashSet) destination$iv3).size();
        Double dailyAvg = calendarDays > 0 ? Double.valueOf(totals.getTokens().getTotal() / ((double) calendarDays)) : null;
        switch (WhenMappings.$EnumSwitchMapping$1[q.getGroupBy().ordinal()]) {
            case 1:
                listProviderGroups = providerGroups(included, capable, destination$iv$iv);
                break;
            case 2:
                listProviderGroups = modelGroups(included, capable, q.getExactModelId());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new UsageReport(q, startMs, startMs == null ? null : Long.valueOf(endMs), granularity, new UsageSkipped(copied, invalid, noUsage), totals, activeDays, sessions, calendarDays, dailyAvg, series, listProviderGroups);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean build$lambda$13(HashSet $cohortsWithCache, Counted c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (Intrinsics.areEqual((Object) c.getUsage().getCacheReported(), (Object) true) || c.getUsage().getCacheRead() + c.getUsage().getCacheWrite() > 0) {
            return true;
        }
        return c.getUsage().getCacheReported() == null && $cohortsWithCache.contains(c.getCohort());
    }

    private final String resolveProvider(UsageRow row, String model, Map<String, LiveInstance> liveById, List<LiveModel> liveModels) {
        String it;
        LiveInstance it2;
        String it3;
        String providerType = row.getProviderType();
        Object obj = null;
        if (providerType != null && (it3 = StringsKt.trim((CharSequence) providerType).toString()) != null) {
            if (!(it3.length() > 0)) {
                it3 = null;
            }
            if (it3 != null) {
                return it3;
            }
        }
        String it4 = row.getProviderInstanceId();
        if (it4 != null && (it = StringsKt.trim((CharSequence) it4).toString()) != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null && (it2 = liveById.get(it)) != null) {
                return it2.getProviderType();
            }
        }
        if (model == null) {
            return "unknown";
        }
        List<LiveModel> $this$firstOrNull$iv = liveModels;
        for (Object element$iv : $this$firstOrNull$iv) {
            if (Intrinsics.areEqual(((LiveModel) element$iv).getId(), model)) {
                obj = element$iv;
                break;
            }
        }
        LiveModel it5 = (LiveModel) obj;
        return it5 != null ? it5.getProviderType() : "unknown";
    }

    private final long startOf(LocalDate date, ZoneId zone) {
        return date.atStartOfDay(zone).toInstant().toEpochMilli();
    }

    private final LocalDate weekStart(LocalDate d, DayOfWeek first) {
        return d.with(TemporalAdjusters.previousOrSame(first));
    }

    private final UsageGranularity granularityFor(UsageRange range, LocalDate start, LocalDate today, DayOfWeek first) {
        switch (WhenMappings.$EnumSwitchMapping$0[range.ordinal()]) {
            case 1:
                return UsageGranularity.HOUR;
            case 2:
            case 3:
                return UsageGranularity.DAY;
            case 4:
                if (ChronoUnit.DAYS.between(start, today) + 1 <= 60) {
                    return UsageGranularity.DAY;
                }
                return ChronoUnit.WEEKS.between(weekStart(start, first), weekStart(today, first)) + 1 <= 26 ? UsageGranularity.WEEK : UsageGranularity.MONTH;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final List<Long> bucketBounds(UsageGranularity g, LocalDate start, LocalDate today, UsageQuery q) {
        ArrayList out = new ArrayList();
        switch (WhenMappings.$EnumSwitchMapping$2[g.ordinal()]) {
            case 1:
                LocalDate d = today.plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(d, "plusDays(...)");
                long end = startOf(d, q.getZone());
                for (ZonedDateTime t = start.atStartOfDay(q.getZone()); t.toInstant().toEpochMilli() < end; t = t.plusHours(1L)) {
                    out.add(Long.valueOf(t.toInstant().toEpochMilli()));
                }
                out.add(Long.valueOf(end));
                break;
            case 2:
                for (LocalDate d2 = start; !d2.isAfter(today.plusDays(1L)); d2 = d2.plusDays(1L)) {
                    out.add(Long.valueOf(startOf(d2, q.getZone())));
                }
                break;
            case 3:
                LocalDate last = weekStart(today, q.getFirstWeekday()).plusWeeks(1L);
                for (LocalDate d3 = weekStart(start, q.getFirstWeekday()); !d3.isAfter(last); d3 = d3.plusWeeks(1L)) {
                    Intrinsics.checkNotNull(d3);
                    out.add(Long.valueOf(startOf(d3, q.getZone())));
                }
                break;
            case 4:
                LocalDate last2 = today.withDayOfMonth(1).plusMonths(1L);
                for (LocalDate d4 = start.withDayOfMonth(1); !d4.isAfter(last2); d4 = d4.plusMonths(1L)) {
                    Intrinsics.checkNotNull(d4);
                    out.add(Long.valueOf(startOf(d4, q.getZone())));
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return out;
    }

    private final UsageTotals totalsOf(List<Counted> rows, Function1<? super Counted, Boolean> capable) {
        Tokens t = new Tokens(0L, 0L, 0L, 0L, 15, null);
        long hitNum = 0;
        long hitDen = 0;
        Long lValueOf = null;
        boolean anyOutput = false;
        boolean allReported = true;
        for (Counted c : rows) {
            StoredUsage u = c.getUsage();
            t = t.plus(u);
            if (capable.invoke(c).booleanValue()) {
                hitNum += u.getCacheRead();
                hitDen += u.getInput() + u.getCacheRead() + u.getCacheWrite();
            }
            Long reasoning = u.getReasoning();
            if (reasoning != null) {
                long it = reasoning.longValue();
                lValueOf = Long.valueOf((lValueOf != null ? lValueOf.longValue() : 0L) + it);
            }
            long it2 = u.getOutput();
            if (it2 > 0) {
                anyOutput = true;
                if (u.getReasoning() == null) {
                    allReported = false;
                }
            }
        }
        return new UsageTotals(t, lValueOf, anyOutput && allReported, hitNum, hitDen);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ UsageGroup groupOf$default(UsageReportBuilder usageReportBuilder, String str, String str2, List list, Function1 function1, List list2, List list3, int i, Object obj) {
        if ((i & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        List list4 = list2;
        if ((i & 32) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        return usageReportBuilder.groupOf(str, str2, list, function1, list4, list3);
    }

    private final UsageGroup groupOf(String key, String label, List<Counted> rows, Function1<? super Counted, Boolean> capable, List<String> rawIds, List<UsageGroup> children) {
        UsageTotals t = totalsOf(rows, capable);
        Tokens tokens = t.getTokens();
        long hitNum = t.getHitNum();
        long hitDen = t.getHitDen();
        List<UsageGroup> listEmptyList = children.size() >= 2 ? children : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<UsageGroup> list = listEmptyList;
        List<Counted> $this$mapTo$iv = rows;
        Collection destination$iv = new HashSet();
        for (Object item$iv : $this$mapTo$iv) {
            Counted it = (Counted) item$iv;
            ModelKey modelKey = ModelKey.INSTANCE;
            String model = it.getModel();
            if (model == null) {
                model = "";
            }
            destination$iv.add(modelKey.merged(model));
        }
        int size = ((HashSet) destination$iv).size();
        List<Counted> $this$mapTo$iv2 = rows;
        Collection destination$iv2 = new HashSet();
        for (Object item$iv2 : $this$mapTo$iv2) {
            Counted it2 = (Counted) item$iv2;
            destination$iv2.add(it2.getProvider());
        }
        return new UsageGroup(key, label, tokens, hitNum, hitDen, rawIds, list, size, ((HashSet) destination$iv2).size());
    }

    private final List<UsageGroup> sorted(List<UsageGroup> groups, List<String> pinnedLast) {
        Object element$iv;
        UsageGroup it;
        List<UsageGroup> $this$filter$iv = groups;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UsageGroup it2 = (UsageGroup) element$iv$iv;
            if (!pinnedLast.contains(it2.getKey())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.usage.UsageReportBuilder$sorted$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                UsageGroup it3 = (UsageGroup) t2;
                Long lValueOf = Long.valueOf(it3.getTokens().getTotal());
                UsageGroup it4 = (UsageGroup) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it4.getTokens().getTotal()));
            }
        };
        List listSortedWith = CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.openminis.app.usage.UsageReportBuilder$sorted$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                UsageGroup it3 = (UsageGroup) t;
                String key = it3.getKey();
                UsageGroup it4 = (UsageGroup) t2;
                return ComparisonsKt.compareValues(key, it4.getKey());
            }
        });
        List<String> $this$mapNotNull$iv = pinnedLast;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String k = (String) element$iv$iv$iv;
            List<UsageGroup> $this$firstOrNull$iv = groups;
            Iterator it3 = $this$firstOrNull$iv.iterator();
            do {
                if (!it3.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it3.next();
                it = (UsageGroup) element$iv;
            } while (!Intrinsics.areEqual(it.getKey(), k));
            UsageGroup usageGroup = (UsageGroup) element$iv;
            if (usageGroup != null) {
                destination$iv$iv2.add(usageGroup);
            }
        }
        return CollectionsKt.plus((Collection) listSortedWith, destination$iv$iv2);
    }

    private final List<UsageGroup> providerGroups(List<Counted> rows, Function1<? super Counted, Boolean> capable, Map<String, LiveInstance> liveById) {
        Object answer$iv$iv$iv;
        String it;
        Object answer$iv$iv$iv2;
        List<Counted> $this$groupBy$iv = rows;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            String provider = ((Counted) element$iv$iv).getProvider();
            Object value$iv$iv$iv = destination$iv$iv.get(provider);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv2 = new ArrayList();
                destination$iv$iv.put(provider, answer$iv$iv$iv2);
            } else {
                answer$iv$iv$iv2 = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv2;
            list$iv$iv.add(element$iv$iv);
        }
        Map $this$map$iv = destination$iv$iv;
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList($this$map$iv.size());
        Map $this$mapTo$iv$iv = $this$map$iv;
        int $i$f$mapTo = 0;
        for (Map.Entry item$iv$iv : $this$mapTo$iv$iv.entrySet()) {
            String provider2 = (String) item$iv$iv.getKey();
            List inGroup = (List) item$iv$iv.getValue();
            List $this$groupBy$iv2 = inGroup;
            Map destination$iv$iv3 = new LinkedHashMap();
            Iterator it2 = $this$groupBy$iv2.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                String str = REMOVED_INSTANCE;
                String str2 = null;
                if (!zHasNext) {
                    break;
                }
                Map $this$map$iv2 = $this$map$iv;
                Object element$iv$iv2 = it2.next();
                Counted c = (Counted) element$iv$iv2;
                String providerInstanceId = c.getRow().getProviderInstanceId();
                if (providerInstanceId != null && (it = StringsKt.trim((CharSequence) providerInstanceId).toString()) != null) {
                    if (it.length() > 0) {
                        str2 = it;
                    }
                }
                String id = str2;
                int $i$f$map2 = $i$f$map;
                if (id == null) {
                    str = UNRECORDED_INSTANCE;
                } else if (liveById.containsKey(id)) {
                    str = id;
                }
                String id2 = str;
                Map $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                Object value$iv$iv$iv2 = destination$iv$iv3.get(id2);
                if (value$iv$iv$iv2 == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv3.put(id2, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv2;
                }
                List list$iv$iv2 = (List) answer$iv$iv$iv;
                list$iv$iv2.add(element$iv$iv2);
                $this$map$iv = $this$map$iv2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                $i$f$map = $i$f$map2;
                $i$f$mapTo = $i$f$mapTo;
            }
            Map $this$map$iv3 = $this$map$iv;
            int $i$f$map3 = $i$f$map;
            Map $this$mapTo$iv$iv3 = $this$mapTo$iv$iv;
            int $i$f$mapTo2 = $i$f$mapTo;
            Collection destination$iv$iv4 = new ArrayList(destination$iv$iv3.size());
            for (Map.Entry item$iv$iv2 : destination$iv$iv3.entrySet()) {
                String k = (String) item$iv$iv2.getKey();
                List r = (List) item$iv$iv2.getValue();
                UsageReportBuilder usageReportBuilder = INSTANCE;
                LiveInstance liveInstance = liveById.get(k);
                destination$iv$iv4.add(groupOf$default(usageReportBuilder, k, liveInstance != null ? liveInstance.getName() : null, r, capable, null, null, 48, null));
            }
            List children = (List) destination$iv$iv4;
            destination$iv$iv2.add(groupOf$default(INSTANCE, provider2, !Intrinsics.areEqual(provider2, "unknown") ? provider2 : null, inGroup, capable, null, INSTANCE.sorted(children, CollectionsKt.listOf((Object[]) new String[]{REMOVED_INSTANCE, UNRECORDED_INSTANCE})), 16, null));
            $this$map$iv = $this$map$iv3;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv3;
            $i$f$map = $i$f$map3;
            $i$f$mapTo = $i$f$mapTo2;
        }
        List groups = (List) destination$iv$iv2;
        return sorted(groups, CollectionsKt.listOf("unknown"));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x015b  */
    private final List<UsageGroup> modelGroups(List<Counted> rows, Function1<? super Counted, Boolean> capable, boolean exact) {
        String it;
        String model;
        Object answer$iv$iv$iv;
        String s;
        Collection destination$iv$iv;
        UsageRow row;
        String modelDisplayName;
        Object answer$iv$iv$iv2;
        String it2;
        List<Counted> $this$groupBy$iv = rows;
        Map destination$iv$iv2 = new LinkedHashMap();
        Iterator it3 = $this$groupBy$iv.iterator();
        while (true) {
            String str = "";
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv$iv = it3.next();
            Counted c = (Counted) element$iv$iv;
            String it4 = c.getModel();
            if (it4 != null && (it2 = ModelKey.INSTANCE.of(it4, exact)) != null) {
                str = it2;
            }
            Object value$iv$iv$iv = destination$iv$iv2.get(str);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv2 = new ArrayList();
                destination$iv$iv2.put(str, answer$iv$iv$iv2);
            } else {
                answer$iv$iv$iv2 = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv2;
            list$iv$iv.add(element$iv$iv);
        }
        Map $this$map$iv = destination$iv$iv2;
        int $i$f$map = 0;
        Collection destination$iv$iv3 = new ArrayList($this$map$iv.size());
        Map $this$mapTo$iv$iv = $this$map$iv;
        for (Map.Entry item$iv$iv : $this$mapTo$iv$iv.entrySet()) {
            String key = (String) item$iv$iv.getKey();
            List<Counted> list = (List) item$iv$iv.getValue();
            final Comparator comparator = new Comparator() { // from class: com.openminis.app.usage.UsageReportBuilder$modelGroups$lambda$50$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    UsageReportBuilder.Counted it5 = (UsageReportBuilder.Counted) t;
                    Long lValueOf = Long.valueOf(it5.getRow().getAtMs());
                    UsageReportBuilder.Counted it6 = (UsageReportBuilder.Counted) t2;
                    return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it6.getRow().getAtMs()));
                }
            };
            Counted latest = (Counted) CollectionsKt.maxWithOrNull(list, new Comparator() { // from class: com.openminis.app.usage.UsageReportBuilder$modelGroups$lambda$50$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    UsageReportBuilder.Counted it5 = (UsageReportBuilder.Counted) t;
                    Integer numValueOf = Integer.valueOf(it5.getIndex());
                    UsageReportBuilder.Counted it6 = (UsageReportBuilder.Counted) t2;
                    return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(it6.getIndex()));
                }
            });
            if (latest != null && (row = latest.getRow()) != null && (modelDisplayName = row.getModelDisplayName()) != null && (it = StringsKt.trim((CharSequence) modelDisplayName).toString()) != null) {
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it == null) {
                    if (latest != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                }
            } else if (latest != null || (model = latest.getModel()) == null || (it = StringsKt.trim((CharSequence) model).toString()) == null) {
                it = null;
            } else if (!(it.length() > 0)) {
                it = null;
            }
            String label = it;
            List<Counted> $this$mapNotNull$iv = list;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                Counted it5 = (Counted) element$iv$iv$iv;
                String model2 = it5.getModel();
                if (model2 == null || (s = StringsKt.trim((CharSequence) model2).toString()) == null) {
                    s = null;
                } else if (!(s.length() > 0)) {
                    s = null;
                }
                if (s != null) {
                    destination$iv$iv = destination$iv$iv4;
                    destination$iv$iv.add(s);
                } else {
                    destination$iv$iv = destination$iv$iv4;
                }
                destination$iv$iv4 = destination$iv$iv;
            }
            List<String> listSorted = CollectionsKt.sorted(CollectionsKt.distinct((List) destination$iv$iv4));
            List<Counted> $this$groupBy$iv2 = list;
            Map destination$iv$iv5 = new LinkedHashMap();
            for (Object element$iv$iv2 : $this$groupBy$iv2) {
                Counted it6 = (Counted) element$iv$iv2;
                String provider = it6.getProvider();
                Map $this$map$iv2 = $this$map$iv;
                int $i$f$map2 = $i$f$map;
                Object value$iv$iv$iv2 = destination$iv$iv5.get(provider);
                if (value$iv$iv$iv2 == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv5.put(provider, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv2;
                }
                List list$iv$iv2 = (List) answer$iv$iv$iv;
                list$iv$iv2.add(element$iv$iv2);
                $i$f$map = $i$f$map2;
                $this$map$iv = $this$map$iv2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            Map $this$map$iv3 = $this$map$iv;
            int $i$f$map3 = $i$f$map;
            Map $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            Map $this$map$iv4 = destination$iv$iv5;
            int $i$f$map4 = 0;
            Collection destination$iv$iv6 = new ArrayList($this$map$iv4.size());
            Iterator it7 = $this$map$iv4.entrySet().iterator();
            while (true) {
                Map $this$map$iv5 = $this$map$iv4;
                if (!it7.hasNext()) {
                    break;
                }
                Map.Entry item$iv$iv2 = (Map.Entry) it7.next();
                String p = (String) item$iv$iv2.getKey();
                List r = (List) item$iv$iv2.getValue();
                int $i$f$map5 = $i$f$map4;
                destination$iv$iv6.add(groupOf$default(INSTANCE, p, !Intrinsics.areEqual(p, "unknown") ? p : null, r, capable, null, null, 48, null));
                $this$map$iv4 = $this$map$iv5;
                $i$f$map4 = $i$f$map5;
            }
            List children = (List) destination$iv$iv6;
            destination$iv$iv3.add(INSTANCE.groupOf(key, Intrinsics.areEqual(key, "") ? null : label, list, capable, listSorted, INSTANCE.sorted(children, CollectionsKt.listOf("unknown"))));
            $i$f$map = $i$f$map3;
            $this$map$iv = $this$map$iv3;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
        }
        List groups = (List) destination$iv$iv3;
        return sorted(groups, CollectionsKt.listOf(""));
    }
}

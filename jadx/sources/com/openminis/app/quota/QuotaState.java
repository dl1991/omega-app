package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.settings.AesGcmKeyCipher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaStore.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002KLB«\u0001\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0003\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u0003\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010%\u001a\u00020\u0004J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010%\u001a\u00020\u0004J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0010J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010)\u001a\u00020\u0010J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\b2\b\b\u0002\u0010.\u001a\u00020/J \u00100\u001a\u0002012\u0006\u0010)\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00102\b\b\u0002\u0010.\u001a\u00020/J\u0018\u00103\u001a\u0002042\u0006\u0010)\u001a\u00020\u00102\b\b\u0002\u0010.\u001a\u00020/J&\u00105\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020,\u0018\u0001062\u0006\u0010)\u001a\u00020\u00102\b\b\u0002\u0010.\u001a\u00020/J\u0010\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u00020<2\u0006\u00109\u001a\u00020:J\u0015\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0015\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003HÆ\u0003J\u0015\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0003HÆ\u0003J\u0015\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u0003HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016HÆ\u0003J\u00ad\u0001\u0010E\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00032\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u00032\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016HÆ\u0001J\u0013\u0010F\u001a\u00020(2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0010HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006M"}, d2 = {"Lcom/openminis/app/quota/QuotaState;", "", "subjects", "", "Lcom/openminis/app/quota/QuotaSubjectID;", "Lcom/openminis/app/quota/QuotaSubject;", "pools", "Lcom/openminis/app/quota/QuotaPoolKey;", "Lcom/openminis/app/quota/QuotaPool;", "bindings", "", "Lcom/openminis/app/quota/QuotaPoolBinding;", "capabilities", "Lcom/openminis/app/quota/QuotaCapabilityKey;", "Lcom/openminis/app/quota/QuotaCapabilityRecord;", "summaries", "", "Lcom/openminis/app/quota/QuotaSnapshotSummary;", "instanceSubjects", "instanceNotes", "Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "refreshingInstanceIds", "", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;)V", "getSubjects", "()Ljava/util/Map;", "getPools", "getBindings", "()Ljava/util/List;", "getCapabilities", "getSummaries", "getInstanceSubjects", "getInstanceNotes", "getRefreshingInstanceIds", "()Ljava/util/Set;", "poolsOf", "subject", "bindingsOf", "isRefreshing", "", "instanceId", "sharingInstanceIds", "poolStatus", "Lcom/openminis/app/quota/PoolStatus;", "pool", MainScreenWatch.KEY_NOW, "", "modelView", "Lcom/openminis/app/quota/ModelQuotaView;", "modelId", "subjectLevel", "Lcom/openminis/app/quota/QuotaLevel;", "headline", "Lkotlin/Pair;", "relayDetection", "Lcom/openminis/app/quota/QuotaState$RelayDetection;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "display", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "RelayDetection", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaState {
    private final List<QuotaPoolBinding> bindings;
    private final Map<QuotaCapabilityKey, QuotaCapabilityRecord> capabilities;
    private final Map<String, QuotaSubject.NotConfiguredReason> instanceNotes;
    private final Map<String, QuotaSubjectID> instanceSubjects;
    private final Map<QuotaPoolKey, QuotaPool> pools;
    private final Set<String> refreshingInstanceIds;
    private final Map<QuotaSubjectID, QuotaSubject> subjects;
    private final Map<String, QuotaSnapshotSummary> summaries;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaCapabilityRecord.Status.values().length];
            try {
                iArr[QuotaCapabilityRecord.Status.supported.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaCapabilityRecord.Status.failed.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaCapabilityRecord.Status.unsupported.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public QuotaState() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public final Map<QuotaSubjectID, QuotaSubject> component1() {
        return this.subjects;
    }

    public final Map<QuotaPoolKey, QuotaPool> component2() {
        return this.pools;
    }

    public final List<QuotaPoolBinding> component3() {
        return this.bindings;
    }

    public final Map<QuotaCapabilityKey, QuotaCapabilityRecord> component4() {
        return this.capabilities;
    }

    public final Map<String, QuotaSnapshotSummary> component5() {
        return this.summaries;
    }

    public final Map<String, QuotaSubjectID> component6() {
        return this.instanceSubjects;
    }

    public final Map<String, QuotaSubject.NotConfiguredReason> component7() {
        return this.instanceNotes;
    }

    public final Set<String> component8() {
        return this.refreshingInstanceIds;
    }

    public final QuotaState copy(Map<QuotaSubjectID, QuotaSubject> subjects, Map<QuotaPoolKey, QuotaPool> pools, List<QuotaPoolBinding> bindings, Map<QuotaCapabilityKey, QuotaCapabilityRecord> capabilities, Map<String, QuotaSnapshotSummary> summaries, Map<String, QuotaSubjectID> instanceSubjects, Map<String, ? extends QuotaSubject.NotConfiguredReason> instanceNotes, Set<String> refreshingInstanceIds) {
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(summaries, "summaries");
        Intrinsics.checkNotNullParameter(instanceSubjects, "instanceSubjects");
        Intrinsics.checkNotNullParameter(instanceNotes, "instanceNotes");
        Intrinsics.checkNotNullParameter(refreshingInstanceIds, "refreshingInstanceIds");
        return new QuotaState(subjects, pools, bindings, capabilities, summaries, instanceSubjects, instanceNotes, refreshingInstanceIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaState)) {
            return false;
        }
        QuotaState quotaState = (QuotaState) other;
        return Intrinsics.areEqual(this.subjects, quotaState.subjects) && Intrinsics.areEqual(this.pools, quotaState.pools) && Intrinsics.areEqual(this.bindings, quotaState.bindings) && Intrinsics.areEqual(this.capabilities, quotaState.capabilities) && Intrinsics.areEqual(this.summaries, quotaState.summaries) && Intrinsics.areEqual(this.instanceSubjects, quotaState.instanceSubjects) && Intrinsics.areEqual(this.instanceNotes, quotaState.instanceNotes) && Intrinsics.areEqual(this.refreshingInstanceIds, quotaState.refreshingInstanceIds);
    }

    public int hashCode() {
        return (((((((((((((this.subjects.hashCode() * 31) + this.pools.hashCode()) * 31) + this.bindings.hashCode()) * 31) + this.capabilities.hashCode()) * 31) + this.summaries.hashCode()) * 31) + this.instanceSubjects.hashCode()) * 31) + this.instanceNotes.hashCode()) * 31) + this.refreshingInstanceIds.hashCode();
    }

    public String toString() {
        return "QuotaState(subjects=" + this.subjects + ", pools=" + this.pools + ", bindings=" + this.bindings + ", capabilities=" + this.capabilities + ", summaries=" + this.summaries + ", instanceSubjects=" + this.instanceSubjects + ", instanceNotes=" + this.instanceNotes + ", refreshingInstanceIds=" + this.refreshingInstanceIds + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuotaState(Map<QuotaSubjectID, QuotaSubject> map, Map<QuotaPoolKey, QuotaPool> map2, List<QuotaPoolBinding> list, Map<QuotaCapabilityKey, QuotaCapabilityRecord> map3, Map<String, QuotaSnapshotSummary> map4, Map<String, QuotaSubjectID> map5, Map<String, ? extends QuotaSubject.NotConfiguredReason> map6, Set<String> set) {
        Intrinsics.checkNotNullParameter(map, "subjects");
        Intrinsics.checkNotNullParameter(map2, "pools");
        Intrinsics.checkNotNullParameter(list, "bindings");
        Intrinsics.checkNotNullParameter(map3, "capabilities");
        Intrinsics.checkNotNullParameter(map4, "summaries");
        Intrinsics.checkNotNullParameter(map5, "instanceSubjects");
        Intrinsics.checkNotNullParameter(map6, "instanceNotes");
        Intrinsics.checkNotNullParameter(set, "refreshingInstanceIds");
        this.subjects = map;
        this.pools = map2;
        this.bindings = list;
        this.capabilities = map3;
        this.summaries = map4;
        this.instanceSubjects = map5;
        this.instanceNotes = map6;
        this.refreshingInstanceIds = set;
    }

    public /* synthetic */ QuotaState(Map map, Map map2, List list, Map map3, Map map4, Map map5, Map map6, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? MapsKt.emptyMap() : map3, (i & 16) != 0 ? MapsKt.emptyMap() : map4, (i & 32) != 0 ? MapsKt.emptyMap() : map5, (i & 64) != 0 ? MapsKt.emptyMap() : map6, (i & AesGcmKeyCipher.TAG_BITS) != 0 ? SetsKt.emptySet() : set);
    }

    public final Map<QuotaSubjectID, QuotaSubject> getSubjects() {
        return this.subjects;
    }

    public final Map<QuotaPoolKey, QuotaPool> getPools() {
        return this.pools;
    }

    public final List<QuotaPoolBinding> getBindings() {
        return this.bindings;
    }

    public final Map<QuotaCapabilityKey, QuotaCapabilityRecord> getCapabilities() {
        return this.capabilities;
    }

    public final Map<String, QuotaSnapshotSummary> getSummaries() {
        return this.summaries;
    }

    public final Map<String, QuotaSubjectID> getInstanceSubjects() {
        return this.instanceSubjects;
    }

    public final Map<String, QuotaSubject.NotConfiguredReason> getInstanceNotes() {
        return this.instanceNotes;
    }

    public final Set<String> getRefreshingInstanceIds() {
        return this.refreshingInstanceIds;
    }

    public final List<QuotaPool> poolsOf(QuotaSubjectID subject) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Iterable $this$filter$iv = this.pools.values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            QuotaPool it = (QuotaPool) element$iv$iv;
            if (Intrinsics.areEqual(it.getSubjectId(), subject)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.quota.QuotaState$poolsOf$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                QuotaPool it2 = (QuotaPool) t;
                Integer numValueOf = Integer.valueOf(QuotaState.INSTANCE.kindOrder(it2.getKind()));
                QuotaPool it3 = (QuotaPool) t2;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(QuotaState.INSTANCE.kindOrder(it3.getKind())));
            }
        };
        return CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.openminis.app.quota.QuotaState$poolsOf$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                QuotaPool it2 = (QuotaPool) t;
                String rawValue = it2.getId().getRawValue();
                QuotaPool it3 = (QuotaPool) t2;
                return ComparisonsKt.compareValues(rawValue, it3.getId().getRawValue());
            }
        });
    }

    public final List<QuotaPoolBinding> bindingsOf(QuotaSubjectID subject) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Iterable $this$filter$iv = this.bindings;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            QuotaPoolBinding it = (QuotaPoolBinding) element$iv$iv;
            QuotaPool quotaPool = this.pools.get(it.getPoolKey());
            if (Intrinsics.areEqual(quotaPool != null ? quotaPool.getSubjectId() : null, subject)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final boolean isRefreshing(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return this.refreshingInstanceIds.contains(instanceId);
    }

    public final List<String> sharingInstanceIds(String instanceId) {
        QuotaSubject s;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        QuotaSubjectID sid = this.instanceSubjects.get(instanceId);
        if (sid != null && (s = this.subjects.get(sid)) != null) {
            Iterable $this$filter$iv = s.getInstanceIds();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (!Intrinsics.areEqual(it, instanceId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return CollectionsKt.sorted((List) destination$iv$iv);
        }
        return CollectionsKt.emptyList();
    }

    public static /* synthetic */ PoolStatus poolStatus$default(QuotaState quotaState, QuotaPool quotaPool, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return quotaState.poolStatus(quotaPool, j);
    }

    public final PoolStatus poolStatus(QuotaPool pool, long now) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        return QuotaStatusRules.INSTANCE.poolStatus(pool, now, QuotaStore.INSTANCE.getFreshnessPolicy(), QuotaStore.INSTANCE.getThresholds());
    }

    public static /* synthetic */ ModelQuotaView modelView$default(QuotaState quotaState, String str, String str2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return quotaState.modelView(str, str2, j);
    }

    public final ModelQuotaView modelView(String instanceId, String modelId, long now) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return QuotaModelResolver.INSTANCE.view(instanceId, modelId, this.instanceSubjects.get(instanceId), this.pools, this.bindings, CollectionsKt.emptyList(), now, QuotaStore.INSTANCE.getFreshnessPolicy(), QuotaStore.INSTANCE.getThresholds());
    }

    public static /* synthetic */ QuotaLevel subjectLevel$default(QuotaState quotaState, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return quotaState.subjectLevel(str, j);
    }

    public final QuotaLevel subjectLevel(String instanceId, long now) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        QuotaSubjectID sid = this.instanceSubjects.get(instanceId);
        if (sid == null) {
            return QuotaLevel.normal;
        }
        QuotaLevelRules quotaLevelRules = QuotaLevelRules.INSTANCE;
        Iterable $this$map$iv = poolsOf(sid);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            QuotaPool it = (QuotaPool) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(poolStatus(it, now), it));
        }
        return quotaLevelRules.level((List) destination$iv$iv);
    }

    public static /* synthetic */ Pair headline$default(QuotaState quotaState, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return quotaState.headline(str, j);
    }

    public final Pair<QuotaPool, PoolStatus> headline(String instanceId, long now) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        QuotaSubjectID sid = this.instanceSubjects.get(instanceId);
        if (sid == null) {
            return null;
        }
        return QuotaHeadline.INSTANCE.pick(poolsOf(sid), now, QuotaStore.INSTANCE.getFreshnessPolicy(), QuotaStore.INSTANCE.getThresholds());
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/quota/QuotaState$RelayDetection;", "", "text", "", "found", "", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/lang/String;ZJ)V", "getText", "()Ljava/lang/String;", "getFound", "()Z", "getAt", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RelayDetection {
        public static final int $stable = 0;
        private final long at;
        private final boolean found;
        private final String text;

        public static /* synthetic */ RelayDetection copy$default(RelayDetection relayDetection, String str, boolean z, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = relayDetection.text;
            }
            if ((i & 2) != 0) {
                z = relayDetection.found;
            }
            if ((i & 4) != 0) {
                j = relayDetection.at;
            }
            return relayDetection.copy(str, z, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getFound() {
            return this.found;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        public final RelayDetection copy(String text, boolean found, long at) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new RelayDetection(text, found, at);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RelayDetection)) {
                return false;
            }
            RelayDetection relayDetection = (RelayDetection) other;
            return Intrinsics.areEqual(this.text, relayDetection.text) && this.found == relayDetection.found && this.at == relayDetection.at;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + Boolean.hashCode(this.found)) * 31) + Long.hashCode(this.at);
        }

        public String toString() {
            return "RelayDetection(text=" + this.text + ", found=" + this.found + ", at=" + this.at + ")";
        }

        public RelayDetection(String text, boolean found, long at) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.found = found;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final boolean getFound() {
            return this.found;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final RelayDetection relayDetection(QuotaInstanceDescriptor d) throws NoWhenBranchMatchedException {
        QuotaCapabilityRecord rec;
        Intrinsics.checkNotNullParameter(d, "d");
        if (QuotaVendorDetector.INSTANCE.vendor(d) != QuotaVendor.customRelay || (rec = this.capabilities.get(d.getCapabilityKey())) == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[rec.getStatus().ordinal()]) {
            case 1:
                RelayKind kind = RelayKind.INSTANCE.fromAdapterId(rec.getAdapterId());
                if (kind == null) {
                    return null;
                }
                return new RelayDetection(kind.getDisplayName() + " · " + kind.getPath(), true, rec.getProbedAt());
            case 2:
            case 3:
                String detail = rec.getDetail();
                if (detail == null) {
                    detail = "";
                }
                return new RelayDetection(detail, false, rec.getProbedAt());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final QuotaInstanceDisplay display(QuotaInstanceDescriptor d) {
        QuotaSubject subject;
        Intrinsics.checkNotNullParameter(d, "d");
        QuotaCapability cap = QuotaAdapterRegistry.INSTANCE.adapter(d).capability(d);
        if (!cap.getActive()) {
            QuotaSubject.UnsupportedReason unsupportedReason = cap.getUnsupportedReason();
            if (unsupportedReason == null) {
                unsupportedReason = QuotaSubject.UnsupportedReason.providerTypeUnsupported;
            }
            return new QuotaInstanceDisplay.Unsupported(unsupportedReason);
        }
        if (d.isEnabled() && this.instanceNotes.get(d.getInstanceId()) == null) {
            QuotaSubjectID sid = this.instanceSubjects.get(d.getInstanceId());
            QuotaCapabilityRecord rec = this.capabilities.get(d.getCapabilityKey());
            if ((rec != null ? rec.getStatus() : null) == QuotaCapabilityRecord.Status.failed && (sid == null || poolsOf(sid).isEmpty())) {
                return new QuotaInstanceDisplay.Unsupported(QuotaSubject.UnsupportedReason.capabilityProbeFailed);
            }
            if (sid != null && (subject = this.subjects.get(sid)) != null) {
                if (!poolsOf(sid).isEmpty()) {
                    return new QuotaInstanceDisplay.Pools(sid);
                }
                if (isRefreshing(d.getInstanceId()) || subject.getLastRefresh() == null) {
                    return QuotaInstanceDisplay.Loading.INSTANCE;
                }
                QuotaError it = subject.getLastRefresh().getError();
                if (it != null) {
                    return new QuotaInstanceDisplay.Failed(it);
                }
                return new QuotaInstanceDisplay.Empty(sid);
            }
            return QuotaInstanceDisplay.Loading.INSTANCE;
        }
        return QuotaInstanceDisplay.Hidden.INSTANCE;
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/quota/QuotaState$Companion;", "", "<init>", "()V", "kindOrder", "", "k", "Lcom/openminis/app/quota/QuotaPool$Kind;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: QuotaStore.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[QuotaPool.Kind.values().length];
                try {
                    iArr[QuotaPool.Kind.prepaidBalance.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[QuotaPool.Kind.spendCap.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[QuotaPool.Kind.usageWindow.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[QuotaPool.Kind.allowance.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[QuotaPool.Kind.rateLimit.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final int kindOrder(QuotaPool.Kind k) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(k, "k");
            switch (WhenMappings.$EnumSwitchMapping$0[k.ordinal()]) {
                case 1:
                    return 0;
                case 2:
                    return 1;
                case 3:
                    return 2;
                case ShellService.START_OK_COLD_IGNORED /* 4 */:
                    return 3;
                case ShellService.START_UNRESOLVED /* 5 */:
                    return 4;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}

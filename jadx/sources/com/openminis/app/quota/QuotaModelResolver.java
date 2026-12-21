package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0011H\u0002R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/openminis/app/quota/QuotaModelResolver;", "", "<init>", "()V", "view", "Lcom/openminis/app/quota/ModelQuotaView;", "instanceId", "", "modelId", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "pools", "", "Lcom/openminis/app/quota/QuotaPoolKey;", "Lcom/openminis/app/quota/QuotaPool;", "bindings", "", "Lcom/openminis/app/quota/QuotaPoolBinding;", "manualBindings", MainScreenWatch.KEY_NOW, "", "freshness", "Lcom/openminis/app/quota/QuotaFreshnessPolicy;", "thresholds", "Lcom/openminis/app/quota/QuotaThresholds;", "boundComparator", "Ljava/util/Comparator;", "Lcom/openminis/app/quota/ModelQuotaView$BoundPool;", "getBoundComparator$app_githubDebug", "()Ljava/util/Comparator;", "specificity", "", "b", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaModelResolver {
    public static final int $stable = 0;
    public static final QuotaModelResolver INSTANCE = new QuotaModelResolver();
    private static final Comparator<ModelQuotaView.BoundPool> boundComparator = new Comparator() { // from class: com.openminis.app.quota.QuotaModelResolver$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return QuotaModelResolver.boundComparator$lambda$5((ModelQuotaView.BoundPool) obj, (ModelQuotaView.BoundPool) obj2);
        }
    };

    private QuotaModelResolver() {
    }

    public final ModelQuotaView view(String instanceId, String modelId, QuotaSubjectID subjectId, Map<QuotaPoolKey, QuotaPool> pools, List<QuotaPoolBinding> bindings, List<QuotaPoolBinding> manualBindings, long now, QuotaFreshnessPolicy freshness, QuotaThresholds thresholds) {
        QuotaStatus status;
        boolean z;
        PoolStatus status2;
        ModelQuotaView.BoundPool boundPool;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        Intrinsics.checkNotNullParameter(manualBindings, "manualBindings");
        Intrinsics.checkNotNullParameter(freshness, "freshness");
        Intrinsics.checkNotNullParameter(thresholds, "thresholds");
        String modelKey = QuotaModelKey.INSTANCE.normalize(modelId);
        if (subjectId == null) {
            return ModelQuotaView.INSTANCE.empty(instanceId, modelKey);
        }
        LinkedHashMap chosen = new LinkedHashMap();
        List<QuotaPoolBinding> $this$forEach$iv = bindings;
        for (Object element$iv : $this$forEach$iv) {
            QuotaPoolBinding p0 = (QuotaPoolBinding) element$iv;
            view$consider(pools, subjectId, modelKey, chosen, p0);
        }
        List<QuotaPoolBinding> $this$forEach$iv2 = manualBindings;
        for (Object element$iv2 : $this$forEach$iv2) {
            QuotaPoolBinding p1 = (QuotaPoolBinding) element$iv2;
            view$consider(pools, subjectId, modelKey, chosen, p1);
        }
        Iterable $this$forEach$iv3 = chosen.values();
        Intrinsics.checkNotNullExpressionValue($this$forEach$iv3, "<get-values>(...)");
        Iterable $this$mapNotNull$iv = $this$forEach$iv3;
        Collection destination$iv$iv = new ArrayList();
        Collection destination$iv$iv2 = destination$iv$iv;
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            QuotaPoolBinding b = (QuotaPoolBinding) element$iv$iv$iv;
            QuotaPool pool = pools.get(b.getPoolKey());
            if (pool == null) {
                boundPool = null;
            } else {
                QuotaPoolKey poolKey = b.getPoolKey();
                Intrinsics.checkNotNull(b);
                boundPool = new ModelQuotaView.BoundPool(poolKey, b, QuotaStatusRules.INSTANCE.poolStatus(pool, now, freshness, thresholds));
            }
            if (boundPool != null) {
                destination$iv$iv2.add(boundPool);
            }
            destination$iv$iv2 = destination$iv$iv2;
            chosen = chosen;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
        List bound = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.quota.QuotaModelResolver$view$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ModelQuotaView.BoundPool it = (ModelQuotaView.BoundPool) t;
                ModelQuotaView.BoundPool it2 = (ModelQuotaView.BoundPool) t2;
                return ComparisonsKt.compareValues(it.getPoolKey().getRawValue(), it2.getPoolKey().getRawValue());
            }
        });
        List $this$filter$iv = bound;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelQuotaView.BoundPool it = (ModelQuotaView.BoundPool) element$iv$iv;
            if (it.getStatus().getStatus() != QuotaStatus.unknown) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        List known = (List) destination$iv$iv3;
        ModelQuotaView.BoundPool deciding = (ModelQuotaView.BoundPool) CollectionsKt.maxWithOrNull(known, boundComparator);
        if (deciding == null || (status2 = deciding.getStatus()) == null || (status = status2.getStatus()) == null) {
            status = QuotaStatus.unknown;
        }
        QuotaStatus quotaStatus = status;
        boolean z2 = !known.isEmpty() && known.size() < bound.size();
        List $this$any$iv = bound;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            z = false;
        } else {
            for (Object element$iv3 : $this$any$iv) {
                ModelQuotaView.BoundPool it2 = (ModelQuotaView.BoundPool) element$iv3;
                if (!it2.isShared()) {
                    z = true;
                }
            }
            z = false;
        }
        return new ModelQuotaView(instanceId, modelKey, subjectId, bound, quotaStatus, deciding, z2, z);
    }

    private static final void view$consider(Map<QuotaPoolKey, QuotaPool> map, QuotaSubjectID $subjectId, String modelKey, LinkedHashMap<QuotaPoolKey, QuotaPoolBinding> linkedHashMap, QuotaPoolBinding b) {
        boolean zMatches;
        QuotaPool pool = map.get(b.getPoolKey());
        if (pool != null && Intrinsics.areEqual(pool.getSubjectId(), $subjectId)) {
            QuotaPoolBinding.Target t = b.getTarget();
            if (Intrinsics.areEqual(t, QuotaPoolBinding.Target.Subject.INSTANCE)) {
                zMatches = true;
            } else if (t instanceof QuotaPoolBinding.Target.Model) {
                zMatches = Intrinsics.areEqual(QuotaModelKey.INSTANCE.normalize(((QuotaPoolBinding.Target.Model) t).getKey()), modelKey);
            } else if (t instanceof QuotaPoolBinding.Target.ModelFamily) {
                zMatches = QuotaModelKey.INSTANCE.matches(((QuotaPoolBinding.Target.ModelFamily) t).getPattern(), modelKey);
            } else {
                if (!(t instanceof QuotaPoolBinding.Target.Product)) {
                    throw new NoWhenBranchMatchedException();
                }
                zMatches = false;
            }
            boolean applies = zMatches;
            if (applies) {
                QuotaPoolBinding existing = linkedHashMap.get(b.getPoolKey());
                if (existing == null || INSTANCE.specificity(b) > INSTANCE.specificity(existing) || (INSTANCE.specificity(b) == INSTANCE.specificity(existing) && b.getEvidence().getRank() > existing.getEvidence().getRank())) {
                    linkedHashMap.put(b.getPoolKey(), b);
                }
            }
        }
    }

    public final Comparator<ModelQuotaView.BoundPool> getBoundComparator$app_githubDebug() {
        return boundComparator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int boundComparator$lambda$5(ModelQuotaView.BoundPool a, ModelQuotaView.BoundPool b) {
        BigDecimal percent;
        BigDecimal percent2;
        if (a.getStatus().getStatus() != b.getStatus().getStatus()) {
            return a.getStatus().getStatus().compareTo(b.getStatus().getStatus());
        }
        QuotaUtilization utilization = a.getStatus().getUtilization();
        if (utilization == null || (percent = utilization.getPercent()) == null) {
            percent = QuotaRulesKt.MINUS_ONE;
        }
        QuotaUtilization utilization2 = b.getStatus().getUtilization();
        if (utilization2 == null || (percent2 = utilization2.getPercent()) == null) {
            percent2 = QuotaRulesKt.MINUS_ONE;
        }
        return percent.compareTo(percent2);
    }

    private final int specificity(QuotaPoolBinding b) {
        QuotaPoolBinding.Target target = b.getTarget();
        if (Intrinsics.areEqual(target, QuotaPoolBinding.Target.Subject.INSTANCE)) {
            return 0;
        }
        if (!(target instanceof QuotaPoolBinding.Target.ModelFamily) && !(target instanceof QuotaPoolBinding.Target.Product)) {
            if (target instanceof QuotaPoolBinding.Target.Model) {
                return 2;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 1;
    }
}

package com.openminis.app.quota;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/quota/QuotaMerge;", "", "<init>", "()V", "ingest", "", "snapshot", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "authoritative", "", "pools", "", "Lcom/openminis/app/quota/QuotaPoolKey;", "Lcom/openminis/app/quota/QuotaPool;", "bindings", "", "Lcom/openminis/app/quota/QuotaPoolBinding;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaMerge {
    public static final int $stable = 0;
    public static final QuotaMerge INSTANCE = new QuotaMerge();

    private QuotaMerge() {
    }

    public final void ingest(UpstreamQuotaSnapshot snapshot, boolean authoritative, Map<QuotaPoolKey, QuotaPool> pools, List<QuotaPoolBinding> bindings) {
        QuotaPool merged;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        if (authoritative) {
            Iterable $this$map$iv = snapshot.getPools();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(((QuotaPool) item$iv$iv).getId());
            }
            Set returned = CollectionsKt.toSet((List) destination$iv$iv);
            Iterable $this$filter$iv = pools.values();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                QuotaPool it = (QuotaPool) element$iv$iv;
                if (Intrinsics.areEqual(it.getSubjectId(), snapshot.getSubjectId()) && Intrinsics.areEqual(it.getProvenance().getAdapterId(), snapshot.getProvenance().getAdapterId()) && !returned.contains(it.getId())) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv2 = (List) destination$iv$iv2;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                destination$iv$iv3.add(((QuotaPool) item$iv$iv2).getId());
            }
            final Set retired = CollectionsKt.toSet((List) destination$iv$iv3);
            Set $this$forEach$iv = retired;
            for (Object element$iv : $this$forEach$iv) {
                pools.remove((QuotaPoolKey) element$iv);
            }
            if (!retired.isEmpty()) {
                CollectionsKt.removeAll((List) bindings, new Function1() { // from class: com.openminis.app.quota.QuotaMerge$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(QuotaMerge.ingest$lambda$4(retired, (QuotaPoolBinding) obj));
                    }
                });
            }
        }
        Iterator<QuotaPool> it2 = snapshot.getPools().iterator();
        while (it2.hasNext()) {
            QuotaPool incoming = it2.next();
            QuotaPool existing = pools.get(incoming.getId());
            if (existing == null) {
                pools.put(incoming.getId(), incoming);
            } else {
                if (incoming.getObservedAt() >= existing.getObservedAt()) {
                    QuotaPool.Kind kind = incoming.getKind();
                    QuotaUnit unit = incoming.getUnit();
                    String vendorLabel = incoming.getVendorLabel();
                    if (vendorLabel == null) {
                        vendorLabel = existing.getVendorLabel();
                    }
                    merged = existing.copy((2011 & 1) != 0 ? existing.id : null, (2011 & 2) != 0 ? existing.subjectId : null, (2011 & 4) != 0 ? existing.kind : kind, (2011 & 8) != 0 ? existing.unit : unit, (2011 & 16) != 0 ? existing.vendorLabel : vendorLabel, (2011 & 32) != 0 ? existing.amounts : incoming.getAmounts(), (2011 & 64) != 0 ? existing.windows : null, (2011 & 128) != 0 ? existing.verdict : incoming.getVerdict(), (2011 & 256) != 0 ? existing.unlimited : incoming.getUnlimited(), (2011 & 512) != 0 ? existing.provenance : incoming.getProvenance(), (2011 & 1024) != 0 ? existing.observedAt : 0L);
                } else {
                    merged = existing;
                }
                LinkedHashMap byId = new LinkedHashMap();
                Iterable $this$forEach$iv2 = existing.getWindows();
                for (Object element$iv2 : $this$forEach$iv2) {
                    QuotaWindow it3 = (QuotaWindow) element$iv2;
                    byId.putIfAbsent(it3.getId(), it3);
                }
                for (QuotaWindow w : incoming.getWindows()) {
                    QuotaWindow old = (QuotaWindow) byId.get(w.getId());
                    if (old == null || old.getObservedAt() <= w.getObservedAt()) {
                        byId.put(w.getId(), w);
                    }
                }
                Iterable $this$mapNotNull$iv = existing.getWindows();
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    Iterator<QuotaPool> it4 = it2;
                    QuotaWindow quotaWindow = (QuotaWindow) byId.remove(((QuotaWindow) element$iv$iv$iv).getId());
                    if (quotaWindow != null) {
                        destination$iv$iv4.add(quotaWindow);
                    }
                    it2 = it4;
                }
                Iterator<QuotaPool> it5 = it2;
                ArrayList arrayList = (List) destination$iv$iv4;
                Iterable $this$mapNotNull$iv2 = incoming.getWindows();
                Collection destination$iv$iv5 = new ArrayList();
                for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                    QuotaWindow quotaWindow2 = (QuotaWindow) byId.remove(((QuotaWindow) element$iv$iv$iv2).getId());
                    if (quotaWindow2 != null) {
                        destination$iv$iv5.add(quotaWindow2);
                    }
                }
                List windows = CollectionsKt.plus((Collection) arrayList, destination$iv$iv5);
                QuotaPool quotaPool = merged;
                pools.put(incoming.getId(), quotaPool.copy((2011 & 1) != 0 ? quotaPool.id : null, (2011 & 2) != 0 ? quotaPool.subjectId : null, (2011 & 4) != 0 ? quotaPool.kind : null, (2011 & 8) != 0 ? quotaPool.unit : null, (2011 & 16) != 0 ? quotaPool.vendorLabel : null, (2011 & 32) != 0 ? quotaPool.amounts : null, (2011 & 64) != 0 ? quotaPool.windows : windows, (2011 & 128) != 0 ? quotaPool.verdict : null, (2011 & 256) != 0 ? quotaPool.unlimited : false, (2011 & 512) != 0 ? quotaPool.provenance : null, (2011 & 1024) != 0 ? quotaPool.observedAt : Math.max(existing.getObservedAt(), incoming.getObservedAt())));
                it2 = it5;
            }
        }
        for (QuotaPoolBinding b : snapshot.getBindings()) {
            if (b.getEvidence() != QuotaPoolBinding.Evidence.userManualMapping) {
                int index$iv = 0;
                Iterator<QuotaPoolBinding> it6 = bindings.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        index$iv = -1;
                        break;
                    }
                    Object item$iv = it6.next();
                    QuotaPoolBinding it7 = (QuotaPoolBinding) item$iv;
                    if (Intrinsics.areEqual(it7.getPoolKey(), b.getPoolKey()) && Intrinsics.areEqual(it7.getTarget(), b.getTarget())) {
                        break;
                    } else {
                        index$iv++;
                    }
                }
                int i = index$iv;
                if (i < 0) {
                    bindings.add(b);
                } else if (b.getEvidence().getRank() > bindings.get(i).getEvidence().getRank()) {
                    bindings.set(i, b);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ingest$lambda$4(Set $retired, QuotaPoolBinding it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $retired.contains(it.getPoolKey());
    }
}

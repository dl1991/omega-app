package com.openminis.app.data.repository;

import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.provider.ModelReleaseIndex;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelEntryRanking.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\nR \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/repository/ModelEntryRanking;", "", "<init>", "()V", "releaseRankOrder", "Ljava/util/Comparator;", "Lkotlin/Pair;", "Lcom/openminis/app/data/model/ModelEntry;", "Lcom/openminis/app/provider/ModelReleaseIndex$Rank;", "sortedByReleaseRank", "", "entries", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelEntryRanking {
    public static final int $stable = 0;
    public static final ModelEntryRanking INSTANCE = new ModelEntryRanking();
    private static final Comparator<Pair<ModelEntry, ModelReleaseIndex.Rank>> releaseRankOrder = new Comparator() { // from class: com.openminis.app.data.repository.ModelEntryRanking$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ModelEntryRanking.releaseRankOrder$lambda$0((Pair) obj, (Pair) obj2);
        }
    };

    private ModelEntryRanking() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int releaseRankOrder$lambda$0(Pair a, Pair b) {
        int byRank = ModelReleaseIndex.INSTANCE.getComparator().compare(a.getSecond(), b.getSecond());
        return byRank != 0 ? byRank : ((ModelEntry) a.getFirst()).getBaseModel().getId().compareTo(((ModelEntry) b.getFirst()).getBaseModel().getId());
    }

    public final List<ModelEntry> sortedByReleaseRank(List<ModelEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (entries.size() < 2) {
            return entries;
        }
        List<ModelEntry> $this$map$iv = entries;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry it = (ModelEntry) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it, ModelReleaseIndex.INSTANCE.rank(it.getBaseModel().getId(), it.getBaseModel().getDisplayName(), it.getBaseModel().getContextWindow())));
        }
        Iterable $this$map$iv2 = CollectionsKt.sortedWith((List) destination$iv$iv, releaseRankOrder);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            destination$iv$iv2.add((ModelEntry) ((Pair) item$iv$iv2).getFirst());
        }
        return (List) destination$iv$iv2;
    }
}

package com.mibot.core.child;

import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0013\u0010\u000e\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u00100\u000fH\u0016R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/child/MemoryChildRunStore;", "Lcom/mibot/core/child/ChildRunStore;", "<init>", "()V", "records", "Ljava/util/LinkedHashMap;", "", "Lcom/mibot/core/child/ChildRecord;", "Lkotlin/collections/LinkedHashMap;", "save", "", "record", "get", "id", "all", "", "Lkotlin/jvm/internal/EnhancedNullability;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryChildRunStore implements ChildRunStore {
    private final LinkedHashMap<String, ChildRecord> records = new LinkedHashMap<>();

    @Override // com.mibot.core.child.ChildRunStore
    public synchronized void save(ChildRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.records.put(record.getId(), record);
    }

    @Override // com.mibot.core.child.ChildRunStore
    public synchronized ChildRecord get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.records.get(id);
    }

    @Override // com.mibot.core.child.ChildRunStore
    public synchronized List<ChildRecord> all() {
        Collection<ChildRecord> collectionValues;
        collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }
}

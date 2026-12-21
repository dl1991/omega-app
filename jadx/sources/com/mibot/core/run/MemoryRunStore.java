package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u0019\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0016R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/run/MemoryRunStore;", "Lcom/mibot/core/run/RunStore;", "<init>", "()V", "records", "Ljava/util/LinkedHashMap;", "Lcom/mibot/core/run/RunId;", "Lcom/mibot/core/run/StoredRun;", "Lkotlin/collections/LinkedHashMap;", "save", "", "record", "get", "id", "get-LN6NqYw", "(Ljava/lang/String;)Lcom/mibot/core/run/StoredRun;", "all", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryRunStore implements RunStore {
    private final LinkedHashMap<RunId, StoredRun> records = new LinkedHashMap<>();

    @Override // com.mibot.core.run.RunStore
    public List<StoredRun> interruptUnfinished(Set<RunId> set) {
        return RunStore.DefaultImpls.interruptUnfinished(this, set);
    }

    @Override // com.mibot.core.run.RunStore
    public synchronized void save(StoredRun record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.records.put(RunId.m8824boximpl(record.m8840getIdEeC5jE()), record);
    }

    @Override // com.mibot.core.run.RunStore
    /* JADX INFO: renamed from: get-LN6NqYw, reason: not valid java name */
    public synchronized StoredRun mo8822getLN6NqYw(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.records.get(RunId.m8824boximpl(id));
    }

    @Override // com.mibot.core.run.RunStore
    public synchronized List<StoredRun> all() {
        Collection<StoredRun> collectionValues;
        collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }
}

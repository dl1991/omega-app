package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Outbox.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/run/MemoryOutboxStore;", "Lcom/mibot/core/run/OutboxStore;", "<init>", "()V", "records", "Ljava/util/LinkedHashMap;", "", "Lcom/mibot/core/run/DeliveryRecord;", "Lkotlin/collections/LinkedHashMap;", "get", "id", "save", "", "record", "all", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryOutboxStore implements OutboxStore {
    private final LinkedHashMap<String, DeliveryRecord> records = new LinkedHashMap<>();

    @Override // com.mibot.core.run.OutboxStore
    public synchronized DeliveryRecord get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.records.get(id);
    }

    @Override // com.mibot.core.run.OutboxStore
    public synchronized void save(DeliveryRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.records.put(record.getDelivery().getId(), record);
    }

    @Override // com.mibot.core.run.OutboxStore
    public synchronized List<DeliveryRecord> all() {
        Collection<DeliveryRecord> collectionValues;
        collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }
}

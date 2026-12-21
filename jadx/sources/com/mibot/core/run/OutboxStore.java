package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Outbox.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH&¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/run/OutboxStore;", "", "get", "Lcom/mibot/core/run/DeliveryRecord;", "id", "", "save", "", "record", "all", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OutboxStore {
    List<DeliveryRecord> all();

    DeliveryRecord get(String id);

    void save(DeliveryRecord record);
}

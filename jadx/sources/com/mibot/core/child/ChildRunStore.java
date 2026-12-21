package com.mibot.core.child;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/child/ChildRunStore;", "", "save", "", "record", "Lcom/mibot/core/child/ChildRecord;", "get", "id", "", "all", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ChildRunStore {
    List<ChildRecord> all();

    ChildRecord get(String id);

    void save(ChildRecord record);
}

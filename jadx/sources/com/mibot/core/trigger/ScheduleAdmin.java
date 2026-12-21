package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScheduleAdmin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J \u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH&J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H&J \u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H&¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/trigger/ScheduleAdmin;", "", "list", "", "Lcom/mibot/core/trigger/TriggerDefinition;", "threadId", "", "setEnabled", "", "id", "enabled", "remove", "reschedule", "atMs", "", "runNow", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScheduleAdmin {
    List<TriggerDefinition> list(String threadId);

    boolean remove(String threadId, String id);

    boolean reschedule(String threadId, String id, long atMs);

    boolean runNow(String threadId, String id);

    boolean setEnabled(String threadId, String id, boolean enabled);
}

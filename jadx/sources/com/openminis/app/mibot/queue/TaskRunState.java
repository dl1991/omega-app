package com.openminis.app.mibot.queue;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* JADX INFO: compiled from: TaskRunQueue.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/mibot/queue/TaskRunState;", "", "<init>", "(Ljava/lang/String;I)V", "QUEUED", DebugCoroutineInfoImplKt.RUNNING, "HELD", "DONE", "FAILED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TaskRunState {
    QUEUED,
    RUNNING,
    HELD,
    DONE,
    FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<TaskRunState> getEntries() {
        return $ENTRIES;
    }
}

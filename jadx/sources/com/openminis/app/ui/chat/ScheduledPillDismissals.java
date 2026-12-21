package com.openminis.app.ui.chat;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledTaskPill.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00072\u0006\u0010\r\u001a\u00020\u0006J\u001c\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00072\u0006\u0010\r\u001a\u00020\u0006R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/ScheduledPillDismissals;", "", "<init>", "()V", "hidden", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "", "", "getHidden", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "hide", "", "ids", "sessionId", "prune", "live", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledPillDismissals {
    public static final int $stable = 0;
    public static final ScheduledPillDismissals INSTANCE = new ScheduledPillDismissals();
    private static final SnapshotStateMap<String, Set<String>> hidden = SnapshotStateKt.mutableStateMapOf();

    private ScheduledPillDismissals() {
    }

    public final SnapshotStateMap<String, Set<String>> getHidden() {
        return hidden;
    }

    public final void hide(Set<String> ids, String sessionId) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        SnapshotStateMap<String, Set<String>> snapshotStateMap = hidden;
        Set<String> setEmptySet = hidden.get(sessionId);
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        snapshotStateMap.put(sessionId, SetsKt.plus((Set) setEmptySet, (Iterable) ids));
    }

    public final void prune(Set<String> live, String sessionId) {
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Set<String> set = hidden.get(sessionId);
        if (set == null) {
            return;
        }
        Set<String> setIntersect = CollectionsKt.intersect(set, live);
        if (Intrinsics.areEqual(setIntersect, set)) {
            return;
        }
        if (setIntersect.isEmpty()) {
            hidden.remove(sessionId);
        } else {
            hidden.put(sessionId, setIntersect);
        }
    }
}

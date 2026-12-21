package com.mibot.cap.phone.a11y;

import com.mibot.core.cap.phone.PhoneGroupKt;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: NodeIds.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"snapshotId", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NodeIdsKt {
    public static final String snapshotId() {
        return PhoneGroupKt.PHONE_SNAPSHOT_PREFIX + UUID.randomUUID();
    }
}

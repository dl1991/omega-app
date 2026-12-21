package com.openminis.app.ui.chat;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: OrphanedRunningToolGate.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\n\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J \u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/OrphanedRunningToolGate;", "", "<init>", "()V", "resolve", "Lcom/openminis/app/ui/chat/ToolBlockStatus;", NotificationCompat.CATEGORY_STATUS, "isLiveRun", "", "jobIsAlive", "isSpinner", "overrideMayApply", "overrideStatus", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrphanedRunningToolGate {
    public static final int $stable = 0;
    public static final OrphanedRunningToolGate INSTANCE = new OrphanedRunningToolGate();

    private OrphanedRunningToolGate() {
    }

    public final ToolBlockStatus resolve(ToolBlockStatus status, boolean isLiveRun, boolean jobIsAlive) {
        if (status == null) {
            return null;
        }
        if (!isSpinner(status) || isLiveRun || jobIsAlive) {
            return status;
        }
        return ToolBlockStatus.TIMEOUT;
    }

    public final boolean isSpinner(ToolBlockStatus status) {
        return status == ToolBlockStatus.RUNNING || status == ToolBlockStatus.STREAMING || status == ToolBlockStatus.PENDING;
    }

    public final boolean overrideMayApply(ToolBlockStatus overrideStatus, boolean isLiveRun, boolean jobIsAlive) {
        return !isSpinner(overrideStatus) || isLiveRun || jobIsAlive;
    }
}

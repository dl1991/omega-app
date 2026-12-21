package com.openminis.app.service;

import com.openminis.app.backup.BackupHistory;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: BackgroundInterruptionTracker.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0013R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/service/BackgroundInterruptionTracker;", "", "<init>", "()V", "backgroundTimestampMs", "", "Ljava/lang/Long;", "wasSessionActive", "", "_interrupted", "Lkotlinx/coroutines/flow/MutableStateFlow;", BackupHistory.INTERRUPTED_MARKER, "Lkotlinx/coroutines/flow/StateFlow;", "getInterrupted", "()Lkotlinx/coroutines/flow/StateFlow;", "_interruptionDurationMs", "interruptionDurationMs", "getInterruptionDurationMs", "onBackground", "", "sessionActive", "onForeground", "acknowledge", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackgroundInterruptionTracker {
    private static Long backgroundTimestampMs;
    private static boolean wasSessionActive;
    public static final BackgroundInterruptionTracker INSTANCE = new BackgroundInterruptionTracker();
    private static final MutableStateFlow<Boolean> _interrupted = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> interrupted = FlowKt.asStateFlow(_interrupted);
    private static final MutableStateFlow<Long> _interruptionDurationMs = StateFlowKt.MutableStateFlow(0L);
    private static final StateFlow<Long> interruptionDurationMs = FlowKt.asStateFlow(_interruptionDurationMs);
    public static final int $stable = 8;

    private BackgroundInterruptionTracker() {
    }

    public final StateFlow<Boolean> getInterrupted() {
        return interrupted;
    }

    public final StateFlow<Long> getInterruptionDurationMs() {
        return interruptionDurationMs;
    }

    public final void onBackground(boolean sessionActive) {
        backgroundTimestampMs = Long.valueOf(System.currentTimeMillis());
        wasSessionActive = sessionActive;
    }

    public final void onForeground() {
        Long l = backgroundTimestampMs;
        if (l == null) {
            return;
        }
        long bgTs = l.longValue();
        if (wasSessionActive) {
            long duration = System.currentTimeMillis() - bgTs;
            if (duration > 5000) {
                _interruptionDurationMs.setValue(Long.valueOf(duration));
                _interrupted.setValue(true);
            }
        }
        backgroundTimestampMs = null;
        wasSessionActive = false;
    }

    public final void acknowledge() {
        _interrupted.setValue(false);
        _interruptionDurationMs.setValue(0L);
    }
}

package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaNav.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\r\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000fR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/omegabot/ui/OmegaShellState;", "", "<init>", "()V", "_requested", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "requested", "Lkotlinx/coroutines/flow/StateFlow;", "getRequested", "()Lkotlinx/coroutines/flow/StateFlow;", "request", "", "tab", "consume", "()Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaShellState {
    public static final OmegaShellState INSTANCE = new OmegaShellState();
    private static final MutableStateFlow<Integer> _requested = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<Integer> requested = FlowKt.asStateFlow(_requested);
    public static final int $stable = 8;

    private OmegaShellState() {
    }

    public final StateFlow<Integer> getRequested() {
        return requested;
    }

    public final void request(int tab) {
        _requested.setValue(Integer.valueOf(RangesKt.coerceIn(tab, 0, CollectionsKt.getLastIndex(OmegaTabs.INSTANCE.getItems()))));
    }

    public final Integer consume() {
        Integer value = _requested.getValue();
        _requested.setValue(null);
        return value;
    }
}

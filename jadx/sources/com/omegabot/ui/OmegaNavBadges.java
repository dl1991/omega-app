package com.omegabot.ui;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaNavBars.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/omegabot/ui/OmegaNavBadges;", "", "<init>", "()V", "_counts", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "counts", "Lkotlinx/coroutines/flow/StateFlow;", "getCounts", "()Lkotlinx/coroutines/flow/StateFlow;", "set", "", "tab", "count", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaNavBadges {
    public static final OmegaNavBadges INSTANCE = new OmegaNavBadges();
    private static final MutableStateFlow<Map<Integer, Integer>> _counts = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<Integer, Integer>> counts = FlowKt.asStateFlow(_counts);
    public static final int $stable = 8;

    private OmegaNavBadges() {
    }

    public final StateFlow<Map<Integer, Integer>> getCounts() {
        return counts;
    }

    public final void set(int tab, int count) {
        Map<Integer, Integer> value = _counts.getValue();
        Integer num = value.get(Integer.valueOf(tab));
        if ((num != null ? num.intValue() : 0) == count) {
            return;
        }
        MutableStateFlow<Map<Integer, Integer>> mutableStateFlow = _counts;
        Integer numValueOf = Integer.valueOf(tab);
        mutableStateFlow.setValue(count <= 0 ? MapsKt.minus(value, numValueOf) : MapsKt.plus(value, TuplesKt.to(numValueOf, Integer.valueOf(count))));
    }
}

package com.omegabot.ui;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/omegabot/ui/OmegaPendingRemoval;", "", "<init>", "()V", "ids", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "getIds", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "hide", "", "id", "show", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class OmegaPendingRemoval {
    public static final OmegaPendingRemoval INSTANCE = new OmegaPendingRemoval();
    private static final MutableStateFlow<Set<String>> ids = StateFlowKt.MutableStateFlow(SetsKt.emptySet());

    private OmegaPendingRemoval() {
    }

    public final MutableStateFlow<Set<String>> getIds() {
        return ids;
    }

    public final void hide(String id) {
        Set<String> value;
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<Set<String>> mutableStateFlow = ids;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, SetsKt.plus(value, id)));
    }

    public final void show(String id) {
        Set<String> value;
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<Set<String>> mutableStateFlow = ids;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus(value, id)));
    }
}

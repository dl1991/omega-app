package com.openminis.app.ui.navigation;

import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ChatSplitScaffold.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/navigation/SessionSearchRequest;", "", "<init>", "()V", "requests", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getRequests", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "focusSearch", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionSearchRequest {
    public static final SessionSearchRequest INSTANCE = new SessionSearchRequest();
    private static final MutableStateFlow<Integer> requests = StateFlowKt.MutableStateFlow(0);
    public static final int $stable = 8;

    private SessionSearchRequest() {
    }

    public final MutableStateFlow<Integer> getRequests() {
        return requests;
    }

    public final void focusSearch() {
        MutableStateFlow<Integer> mutableStateFlow = requests;
        mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
    }
}

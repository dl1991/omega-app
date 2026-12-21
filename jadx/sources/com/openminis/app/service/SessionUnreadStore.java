package com.openminis.app.service;

import com.mibot.core.shell.HelperHandoff;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SessionUnreadStore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007J\u001c\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eJ\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0007J9\u0010\u0019\u001a\u00020\u0014*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u001e\u0010\u001a\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u001bH\u0082\bR\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR6\u0010\f\u001a*\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\rj\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/service/SessionUnreadStore;", "", "<init>", "()V", "_ids", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "ids", "Lkotlinx/coroutines/flow/StateFlow;", "getIds", "()Lkotlinx/coroutines/flow/StateFlow;", "viewers", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "isViewing", "", "sessionId", "startViewing", "", HelperHandoff.KEY_TOKEN, "stopViewing", "markUnread", "markRead", "update", "f", "Lkotlin/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionUnreadStore {
    public static final SessionUnreadStore INSTANCE = new SessionUnreadStore();
    private static final MutableStateFlow<Set<String>> _ids = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> ids = FlowKt.asStateFlow(_ids);
    private static final LinkedHashMap<Object, Function0<String>> viewers = new LinkedHashMap<>();
    public static final int $stable = 8;

    private SessionUnreadStore() {
    }

    public final StateFlow<Set<String>> getIds() {
        return ids;
    }

    public final boolean isViewing(String sessionId) {
        boolean z;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        synchronized (this) {
            Iterable iterableValues = viewers.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$any$iv = iterableValues;
            z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    Function0 it = (Function0) element$iv;
                    if (Intrinsics.areEqual(it.invoke(), sessionId)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public final void startViewing(Object token, Function0<String> sessionId) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        synchronized (this) {
            viewers.put(token, sessionId);
            Unit unit = Unit.INSTANCE;
        }
        markRead(sessionId.invoke());
    }

    public final void stopViewing(Object token) {
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this) {
            viewers.remove(token);
        }
    }

    public final void markUnread(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if ((sessionId.length() == 0) || isViewing(sessionId)) {
            return;
        }
        MutableStateFlow<Set<String>> mutableStateFlow = _ids;
        synchronized (this) {
            Set<String> setPlus = SetsKt.plus(mutableStateFlow.getValue(), sessionId);
            if (!Intrinsics.areEqual(setPlus, mutableStateFlow.getValue())) {
                mutableStateFlow.setValue(setPlus);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void markRead(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (sessionId.length() == 0) {
            return;
        }
        MutableStateFlow<Set<String>> mutableStateFlow = _ids;
        synchronized (this) {
            Set<String> setMinus = SetsKt.minus(mutableStateFlow.getValue(), sessionId);
            if (!Intrinsics.areEqual(setMinus, mutableStateFlow.getValue())) {
                mutableStateFlow.setValue(setMinus);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void update(MutableStateFlow<Set<String>> mutableStateFlow, Function1<? super Set<String>, ? extends Set<String>> function1) {
        synchronized (this) {
            try {
                Set<String> setInvoke = function1.invoke(mutableStateFlow.getValue());
                if (!Intrinsics.areEqual(setInvoke, mutableStateFlow.getValue())) {
                    mutableStateFlow.setValue(setInvoke);
                }
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
            } finally {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
            }
        }
    }
}

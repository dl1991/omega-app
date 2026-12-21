package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaNav.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J*\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0013J\u001d\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/omegabot/ui/OmegaToast;", "", "<init>", "()V", "_current", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/ui/OmegaToastData;", "current", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrent", "()Lkotlinx/coroutines/flow/StateFlow;", "show", "", "data", "message", "", "tone", "Lcom/omegabot/ui/OmegaToastData$Tone;", "undo", "Lkotlin/Function0;", "commit", "dismiss", "id", "", "actionTaken", "", "dismiss$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaToast {
    public static final OmegaToast INSTANCE = new OmegaToast();
    private static final MutableStateFlow<OmegaToastData> _current = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<OmegaToastData> current = FlowKt.asStateFlow(_current);
    public static final int $stable = 8;

    private OmegaToast() {
    }

    public final StateFlow<OmegaToastData> getCurrent() {
        return current;
    }

    public final void show(OmegaToastData data) {
        Function0<Unit> onTimeout;
        Intrinsics.checkNotNullParameter(data, "data");
        OmegaToastData prev = _current.getValue();
        _current.setValue(data);
        if (prev == null || (onTimeout = prev.getOnTimeout()) == null) {
            return;
        }
        onTimeout.invoke();
    }

    public static /* synthetic */ void show$default(OmegaToast omegaToast, String str, OmegaToastData.Tone tone, int i, Object obj) {
        if ((i & 2) != 0) {
            tone = OmegaToastData.Tone.NEUTRAL;
        }
        omegaToast.show(str, tone);
    }

    public final void show(String message, OmegaToastData.Tone tone) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tone, "tone");
        show(new OmegaToastData(message, null, null, null, tone, 0L, 46, null));
    }

    public final void undo(String message, Function0<Unit> undo, Function0<Unit> commit) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(undo, "undo");
        Intrinsics.checkNotNullParameter(commit, "commit");
        show(new OmegaToastData(message, "撤销", undo, commit, null, 0L, 48, null));
    }

    public final void dismiss$app_githubDebug(long id, boolean actionTaken) {
        Function0<Unit> onTimeout;
        OmegaToastData cur = _current.getValue();
        if (cur != null && cur.getId() == id) {
            _current.setValue(null);
            if (actionTaken) {
                onTimeout = cur.getOnAction();
                if (onTimeout == null) {
                    return;
                }
            } else {
                onTimeout = cur.getOnTimeout();
                if (onTimeout == null) {
                    return;
                }
            }
            onTimeout.invoke();
        }
    }
}

package com.openminis.app.ui.components;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickTestSheet.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/components/QuickTestRun;", "", "kind", "Lcom/openminis/app/ui/components/QuickTestKind;", "<init>", "(Lcom/openminis/app/ui/components/QuickTestKind;)V", "getKind", "()Lcom/openminis/app/ui/components/QuickTestKind;", "<set-?>", "Lcom/openminis/app/ui/components/QuickTestState;", "state", "getState", "()Lcom/openminis/app/ui/components/QuickTestState;", "setState", "(Lcom/openminis/app/ui/components/QuickTestState;)V", "state$delegate", "Landroidx/compose/runtime/MutableState;", "", "elapsedMs", "getElapsedMs", "()J", "setElapsedMs", "(J)V", "elapsedMs$delegate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class QuickTestRun {

    /* JADX INFO: renamed from: elapsedMs$delegate, reason: from kotlin metadata */
    private final MutableState elapsedMs;
    private final QuickTestKind kind;

    /* JADX INFO: renamed from: state$delegate, reason: from kotlin metadata */
    private final MutableState state;

    public QuickTestRun(QuickTestKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(QuickTestState.Running.INSTANCE, null, 2, null);
        this.elapsedMs = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);
    }

    public final QuickTestKind getKind() {
        return this.kind;
    }

    public final QuickTestState getState() {
        State $this$getValue$iv = this.state;
        return (QuickTestState) $this$getValue$iv.getValue();
    }

    public final void setState(QuickTestState quickTestState) {
        Intrinsics.checkNotNullParameter(quickTestState, "<set-?>");
        MutableState $this$setValue$iv = this.state;
        $this$setValue$iv.setValue(quickTestState);
    }

    public final long getElapsedMs() {
        State $this$getValue$iv = this.elapsedMs;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    public final void setElapsedMs(long j) {
        MutableState $this$setValue$iv = this.elapsedMs;
        $this$setValue$iv.setValue(Long.valueOf(j));
    }
}

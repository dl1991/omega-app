package com.omegabot.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaVoice.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001b\u001a\u00020\u000fJ\u0006\u0010\u001c\u001a\u00020\u000fR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/omegabot/ui/OmegaMicController;", "", "<init>", "()V", "<set-?>", "Lcom/omegabot/ui/OmegaVoice$State;", "state", "getState", "()Lcom/omegabot/ui/OmegaVoice$State;", "setState$app_githubDebug", "(Lcom/omegabot/ui/OmegaVoice$State;)V", "state$delegate", "Landroidx/compose/runtime/MutableState;", "stopper", "Lkotlin/Function0;", "", "getStopper$app_githubDebug", "()Lkotlin/jvm/functions/Function0;", "setStopper$app_githubDebug", "(Lkotlin/jvm/functions/Function0;)V", "toggle", "getToggle$app_githubDebug", "setToggle$app_githubDebug", MainScreenWatch.KEY_LISTENING, "", "getListening", "()Z", "press", "dismissError", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaMicController {
    public static final int $stable = 0;
    private Function0<Unit> stopper;

    /* JADX INFO: renamed from: state$delegate, reason: from kotlin metadata */
    private final MutableState state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(OmegaVoice.State.Idle.INSTANCE, null, 2, null);
    private Function0<Unit> toggle = new Function0() { // from class: com.omegabot.ui.OmegaMicController$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    };

    public final OmegaVoice.State getState() {
        State $this$getValue$iv = this.state;
        return (OmegaVoice.State) $this$getValue$iv.getValue();
    }

    public final void setState$app_githubDebug(OmegaVoice.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        MutableState $this$setValue$iv = this.state;
        $this$setValue$iv.setValue(state);
    }

    public final Function0<Unit> getStopper$app_githubDebug() {
        return this.stopper;
    }

    public final void setStopper$app_githubDebug(Function0<Unit> function0) {
        this.stopper = function0;
    }

    public final Function0<Unit> getToggle$app_githubDebug() {
        return this.toggle;
    }

    public final void setToggle$app_githubDebug(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.toggle = function0;
    }

    public final boolean getListening() {
        return (getState() instanceof OmegaVoice.State.Listening) || (getState() instanceof OmegaVoice.State.Transcribing);
    }

    public final void press() {
        this.toggle.invoke();
    }

    public final void dismissError() {
        if (getState() instanceof OmegaVoice.State.Error) {
            setState$app_githubDebug(OmegaVoice.State.Idle.INSTANCE);
        }
    }
}

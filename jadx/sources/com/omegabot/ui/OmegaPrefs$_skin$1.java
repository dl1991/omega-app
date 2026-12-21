package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaSkins.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/omegabot/ui/OmegaPrefs$_skin$1", "", "v", "Lcom/omegabot/ui/OmegaSkin;", "value", "getValue", "()Lcom/omegabot/ui/OmegaSkin;", "setValue", "(Lcom/omegabot/ui/OmegaSkin;)V", "flow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaPrefs$_skin$1 {
    private final MutableStateFlow<OmegaSkin> flow = StateFlowKt.MutableStateFlow(OmegaSkins.INSTANCE.getOpenBot());

    OmegaPrefs$_skin$1() {
    }

    public final OmegaSkin getValue() {
        return this.flow.getValue();
    }

    public final void setValue(OmegaSkin v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.flow.setValue(v);
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPrefs$_skin$1 omegaPrefs$_skin$1 = this;
            OmegaTokens.INSTANCE.setCurrent$app_githubDebug(v);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final MutableStateFlow<OmegaSkin> getFlow() {
        return this.flow;
    }
}

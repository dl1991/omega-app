package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: DwellStop.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/uistate/DwellInterrupted;", "Lcom/mibot/core/uistate/DwellStop;", "<init>", "()V", "code", "", "getCode", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DwellInterrupted extends DwellStop {
    public DwellInterrupted() {
        super("The pause before this action was cut short by a new message from the user.", null);
    }

    @Override // com.mibot.core.uistate.DwellStop
    public String getCode() {
        return "skipped_for_new_message";
    }
}

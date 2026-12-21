package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlanEditor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/trigger/PlanValidationException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/trigger/PlanValidation;", "<init>", "(Lcom/mibot/core/trigger/PlanValidation;)V", "getReason", "()Lcom/mibot/core/trigger/PlanValidation;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlanValidationException extends IllegalArgumentException {
    private final PlanValidation reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlanValidationException(PlanValidation reason) {
        super(reason.name());
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public final PlanValidation getReason() {
        return this.reason;
    }
}

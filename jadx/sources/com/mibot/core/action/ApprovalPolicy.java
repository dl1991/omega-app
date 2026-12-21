package com.mibot.core.action;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.Attendance;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunProvenance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Approval.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/action/ApprovalPolicy;", "", "<init>", "()V", "decide", "Lcom/mibot/core/action/Approval;", "risk", "Lcom/mibot/core/action/Risk;", "run", "Lcom/mibot/core/run/RunProvenance;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApprovalPolicy {
    public static final ApprovalPolicy INSTANCE = new ApprovalPolicy();

    private ApprovalPolicy() {
    }

    public static /* synthetic */ Approval decide$default(ApprovalPolicy approvalPolicy, Risk risk, RunProvenance runProvenance, int i, Object obj) {
        if ((i & 2) != 0) {
            runProvenance = new RunProvenance(null, null, 3, null);
        }
        return approvalPolicy.decide(risk, runProvenance);
    }

    public final Approval decide(Risk risk, RunProvenance run) {
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(run, "run");
        if (!risk.getPayment() && risk.getAsk() == null) {
            return Approval.Allow.INSTANCE;
        }
        if (run.getAttendance() == Attendance.Unattended || run.getOrigin() != RunOrigin.Ui) {
            return Approval.Deny.INSTANCE;
        }
        return Approval.Ask.INSTANCE;
    }
}

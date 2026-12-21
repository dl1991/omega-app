package com.mibot.core.agent;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeJudge.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/agent/JudgedOutcome;", "", "outcome", "Lcom/mibot/core/agent/RunOutcome;", HelperHandoff.KEY_REASON, "", "model", "<init>", "(Lcom/mibot/core/agent/RunOutcome;Ljava/lang/String;Ljava/lang/String;)V", "getOutcome", "()Lcom/mibot/core/agent/RunOutcome;", "getReason", "()Ljava/lang/String;", "getModel", NotificationCompat.CATEGORY_EVENT, "Lcom/mibot/core/record/RunEvent$OutcomeJudged;", "atMs", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JudgedOutcome {
    private final String model;
    private final RunOutcome outcome;
    private final String reason;

    public static /* synthetic */ JudgedOutcome copy$default(JudgedOutcome judgedOutcome, RunOutcome runOutcome, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            runOutcome = judgedOutcome.outcome;
        }
        if ((i & 2) != 0) {
            str = judgedOutcome.reason;
        }
        if ((i & 4) != 0) {
            str2 = judgedOutcome.model;
        }
        return judgedOutcome.copy(runOutcome, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RunOutcome getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final JudgedOutcome copy(RunOutcome outcome, String reason, String model) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new JudgedOutcome(outcome, reason, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JudgedOutcome)) {
            return false;
        }
        JudgedOutcome judgedOutcome = (JudgedOutcome) other;
        return this.outcome == judgedOutcome.outcome && Intrinsics.areEqual(this.reason, judgedOutcome.reason) && Intrinsics.areEqual(this.model, judgedOutcome.model);
    }

    public int hashCode() {
        return (((this.outcome.hashCode() * 31) + this.reason.hashCode()) * 31) + (this.model == null ? 0 : this.model.hashCode());
    }

    public String toString() {
        return "JudgedOutcome(outcome=" + this.outcome + ", reason=" + this.reason + ", model=" + this.model + ")";
    }

    public JudgedOutcome(RunOutcome outcome, String reason, String model) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.outcome = outcome;
        this.reason = reason;
        this.model = model;
    }

    public /* synthetic */ JudgedOutcome(RunOutcome runOutcome, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runOutcome, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2);
    }

    public final String getModel() {
        return this.model;
    }

    public final RunOutcome getOutcome() {
        return this.outcome;
    }

    public final String getReason() {
        return this.reason;
    }

    public final RunEvent.OutcomeJudged event(long atMs) {
        return new RunEvent.OutcomeJudged(atMs, this.outcome.getWire(), RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(this.reason)), this.model);
    }
}

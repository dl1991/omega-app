package com.mibot.core.action;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Approval.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/action/Risk;", "", "level", "Lcom/mibot/core/action/ActionRisk;", "payment", "", "ask", "Lcom/mibot/core/gate/ConfirmationRequest;", "<init>", "(Lcom/mibot/core/action/ActionRisk;ZLcom/mibot/core/gate/ConfirmationRequest;)V", "getLevel", "()Lcom/mibot/core/action/ActionRisk;", "getPayment", "()Z", "getAsk", "()Lcom/mibot/core/gate/ConfirmationRequest;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Risk {
    private final ConfirmationRequest ask;
    private final ActionRisk level;
    private final boolean payment;

    public static /* synthetic */ Risk copy$default(Risk risk, ActionRisk actionRisk, boolean z, ConfirmationRequest confirmationRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            actionRisk = risk.level;
        }
        if ((i & 2) != 0) {
            z = risk.payment;
        }
        if ((i & 4) != 0) {
            confirmationRequest = risk.ask;
        }
        return risk.copy(actionRisk, z, confirmationRequest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActionRisk getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPayment() {
        return this.payment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ConfirmationRequest getAsk() {
        return this.ask;
    }

    public final Risk copy(ActionRisk level, boolean payment, ConfirmationRequest ask) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new Risk(level, payment, ask);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Risk)) {
            return false;
        }
        Risk risk = (Risk) other;
        return this.level == risk.level && this.payment == risk.payment && Intrinsics.areEqual(this.ask, risk.ask);
    }

    public int hashCode() {
        return (((this.level.hashCode() * 31) + Boolean.hashCode(this.payment)) * 31) + (this.ask == null ? 0 : this.ask.hashCode());
    }

    public String toString() {
        return "Risk(level=" + this.level + ", payment=" + this.payment + ", ask=" + this.ask + ")";
    }

    public Risk(ActionRisk level, boolean payment, ConfirmationRequest ask) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
        this.payment = payment;
        this.ask = ask;
    }

    public /* synthetic */ Risk(ActionRisk actionRisk, boolean z, ConfirmationRequest confirmationRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionRisk, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : confirmationRequest);
    }

    public final ConfirmationRequest getAsk() {
        return this.ask;
    }

    public final ActionRisk getLevel() {
        return this.level;
    }

    public final boolean getPayment() {
        return this.payment;
    }
}

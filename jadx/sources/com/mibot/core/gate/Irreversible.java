package com.mibot.core.gate;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.IrrevAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IrreversibleDetector.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/gate/Irreversible;", "", "action", "Lcom/mibot/core/risk/IrrevAction;", "matched", "", "<init>", "(Lcom/mibot/core/risk/IrrevAction;Ljava/lang/String;)V", "getAction", "()Lcom/mibot/core/risk/IrrevAction;", "getMatched", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Irreversible {
    private final IrrevAction action;
    private final String matched;

    public static /* synthetic */ Irreversible copy$default(Irreversible irreversible, IrrevAction irrevAction, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            irrevAction = irreversible.action;
        }
        if ((i & 2) != 0) {
            str = irreversible.matched;
        }
        return irreversible.copy(irrevAction, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IrrevAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMatched() {
        return this.matched;
    }

    public final Irreversible copy(IrrevAction action, String matched) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(matched, "matched");
        return new Irreversible(action, matched);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Irreversible)) {
            return false;
        }
        Irreversible irreversible = (Irreversible) other;
        return this.action == irreversible.action && Intrinsics.areEqual(this.matched, irreversible.matched);
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.matched.hashCode();
    }

    public String toString() {
        return "Irreversible(action=" + this.action + ", matched=" + this.matched + ")";
    }

    public Irreversible(IrrevAction action, String matched) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(matched, "matched");
        this.action = action;
        this.matched = matched;
    }

    public final IrrevAction getAction() {
        return this.action;
    }

    public final String getMatched() {
        return this.matched;
    }
}

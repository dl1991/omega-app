package com.mibot.core.action;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.gate.Irreversible;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfirmDecision.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/action/Decision;", "", "Clear", "Traced", "Unresolved", "Required", "Mismatch", "Denied", "OwnApp", "Lcom/mibot/core/action/Decision$Clear;", "Lcom/mibot/core/action/Decision$Denied;", "Lcom/mibot/core/action/Decision$Mismatch;", "Lcom/mibot/core/action/Decision$OwnApp;", "Lcom/mibot/core/action/Decision$Required;", "Lcom/mibot/core/action/Decision$Traced;", "Lcom/mibot/core/action/Decision$Unresolved;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Decision {

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/action/Decision$Clear;", "Lcom/mibot/core/action/Decision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Clear implements Decision {
        public static final Clear INSTANCE = new Clear();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Clear)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 142464852;
        }

        public String toString() {
            return "Clear";
        }

        private Clear() {
        }
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/action/Decision$Traced;", "Lcom/mibot/core/action/Decision;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Traced implements Decision {
        private final String detail;

        public static /* synthetic */ Traced copy$default(Traced traced, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = traced.detail;
            }
            return traced.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Traced copy(String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Traced(detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Traced) && Intrinsics.areEqual(this.detail, ((Traced) other).detail);
        }

        public int hashCode() {
            return this.detail.hashCode();
        }

        public String toString() {
            return "Traced(detail=" + this.detail + ")";
        }

        public Traced(String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/action/Decision$Unresolved;", "Lcom/mibot/core/action/Decision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unresolved implements Decision {
        public static final Unresolved INSTANCE = new Unresolved();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unresolved)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1499034390;
        }

        public String toString() {
            return "Unresolved";
        }

        private Unresolved() {
        }
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/action/Decision$Required;", "Lcom/mibot/core/action/Decision;", "hit", "Lcom/mibot/core/gate/Irreversible;", "ask", "Lcom/mibot/core/gate/ConfirmationRequest;", "<init>", "(Lcom/mibot/core/gate/Irreversible;Lcom/mibot/core/gate/ConfirmationRequest;)V", "getHit", "()Lcom/mibot/core/gate/Irreversible;", "getAsk", "()Lcom/mibot/core/gate/ConfirmationRequest;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Required implements Decision {
        private final ConfirmationRequest ask;
        private final Irreversible hit;

        public static /* synthetic */ Required copy$default(Required required, Irreversible irreversible, ConfirmationRequest confirmationRequest, int i, Object obj) {
            if ((i & 1) != 0) {
                irreversible = required.hit;
            }
            if ((i & 2) != 0) {
                confirmationRequest = required.ask;
            }
            return required.copy(irreversible, confirmationRequest);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Irreversible getHit() {
            return this.hit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ConfirmationRequest getAsk() {
            return this.ask;
        }

        public final Required copy(Irreversible hit, ConfirmationRequest ask) {
            Intrinsics.checkNotNullParameter(hit, "hit");
            return new Required(hit, ask);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Required)) {
                return false;
            }
            Required required = (Required) other;
            return Intrinsics.areEqual(this.hit, required.hit) && Intrinsics.areEqual(this.ask, required.ask);
        }

        public int hashCode() {
            return (this.hit.hashCode() * 31) + (this.ask == null ? 0 : this.ask.hashCode());
        }

        public String toString() {
            return "Required(hit=" + this.hit + ", ask=" + this.ask + ")";
        }

        public Required(Irreversible hit, ConfirmationRequest ask) {
            Intrinsics.checkNotNullParameter(hit, "hit");
            this.hit = hit;
            this.ask = ask;
        }

        public /* synthetic */ Required(Irreversible irreversible, ConfirmationRequest confirmationRequest, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(irreversible, (i & 2) != 0 ? null : confirmationRequest);
        }

        public final ConfirmationRequest getAsk() {
            return this.ask;
        }

        public final Irreversible getHit() {
            return this.hit;
        }
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/action/Decision$Mismatch;", "Lcom/mibot/core/action/Decision;", "hit", "Lcom/mibot/core/gate/Irreversible;", HelperHandoff.KEY_REASON, "", "<init>", "(Lcom/mibot/core/gate/Irreversible;Ljava/lang/String;)V", "getHit", "()Lcom/mibot/core/gate/Irreversible;", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Mismatch implements Decision {
        private final Irreversible hit;
        private final String reason;

        public static /* synthetic */ Mismatch copy$default(Mismatch mismatch, Irreversible irreversible, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                irreversible = mismatch.hit;
            }
            if ((i & 2) != 0) {
                str = mismatch.reason;
            }
            return mismatch.copy(irreversible, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Irreversible getHit() {
            return this.hit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Mismatch copy(Irreversible hit, String reason) {
            Intrinsics.checkNotNullParameter(hit, "hit");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Mismatch(hit, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mismatch)) {
                return false;
            }
            Mismatch mismatch = (Mismatch) other;
            return Intrinsics.areEqual(this.hit, mismatch.hit) && Intrinsics.areEqual(this.reason, mismatch.reason);
        }

        public int hashCode() {
            return (this.hit.hashCode() * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Mismatch(hit=" + this.hit + ", reason=" + this.reason + ")";
        }

        public Mismatch(Irreversible hit, String reason) {
            Intrinsics.checkNotNullParameter(hit, "hit");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.hit = hit;
            this.reason = reason;
        }

        public final Irreversible getHit() {
            return this.hit;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/action/Decision$Denied;", "Lcom/mibot/core/action/Decision;", "hit", "Lcom/mibot/core/gate/Irreversible;", "<init>", "(Lcom/mibot/core/gate/Irreversible;)V", "getHit", "()Lcom/mibot/core/gate/Irreversible;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Denied implements Decision {
        private final Irreversible hit;

        public static /* synthetic */ Denied copy$default(Denied denied, Irreversible irreversible, int i, Object obj) {
            if ((i & 1) != 0) {
                irreversible = denied.hit;
            }
            return denied.copy(irreversible);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Irreversible getHit() {
            return this.hit;
        }

        public final Denied copy(Irreversible hit) {
            Intrinsics.checkNotNullParameter(hit, "hit");
            return new Denied(hit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Denied) && Intrinsics.areEqual(this.hit, ((Denied) other).hit);
        }

        public int hashCode() {
            return this.hit.hashCode();
        }

        public String toString() {
            return "Denied(hit=" + this.hit + ")";
        }

        public Denied(Irreversible hit) {
            Intrinsics.checkNotNullParameter(hit, "hit");
            this.hit = hit;
        }

        public final Irreversible getHit() {
            return this.hit;
        }
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/action/Decision$OwnApp;", "Lcom/mibot/core/action/Decision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OwnApp implements Decision {
        public static final OwnApp INSTANCE = new OwnApp();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OwnApp)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 475389076;
        }

        public String toString() {
            return "OwnApp";
        }

        private OwnApp() {
        }
    }
}

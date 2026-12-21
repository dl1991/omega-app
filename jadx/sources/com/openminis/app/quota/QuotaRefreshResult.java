package com.openminis.app.quota;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshResult;", "", "<init>", "()V", "Refreshed", "Failed", "Blocked", "Unsupported", "NotConfigured", "CapabilityFailed", "Lcom/openminis/app/quota/QuotaRefreshResult$Blocked;", "Lcom/openminis/app/quota/QuotaRefreshResult$CapabilityFailed;", "Lcom/openminis/app/quota/QuotaRefreshResult$Failed;", "Lcom/openminis/app/quota/QuotaRefreshResult$NotConfigured;", "Lcom/openminis/app/quota/QuotaRefreshResult$Refreshed;", "Lcom/openminis/app/quota/QuotaRefreshResult$Unsupported;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class QuotaRefreshResult {
    public static final int $stable = 0;

    public /* synthetic */ QuotaRefreshResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshResult$Refreshed;", "Lcom/openminis/app/quota/QuotaRefreshResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Refreshed extends QuotaRefreshResult {
        public static final int $stable = 0;
        public static final Refreshed INSTANCE = new Refreshed();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Refreshed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1974812024;
        }

        public String toString() {
            return "Refreshed";
        }

        private Refreshed() {
            super(null);
        }
    }

    private QuotaRefreshResult() {
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshResult$Failed;", "Lcom/openminis/app/quota/QuotaRefreshResult;", "error", "Lcom/openminis/app/quota/QuotaError;", "<init>", "(Lcom/openminis/app/quota/QuotaError;)V", "getError", "()Lcom/openminis/app/quota/QuotaError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed extends QuotaRefreshResult {
        public static final int $stable = 0;
        private final QuotaError error;

        public static /* synthetic */ Failed copy$default(Failed failed, QuotaError quotaError, int i, Object obj) {
            if ((i & 1) != 0) {
                quotaError = failed.error;
            }
            return failed.copy(quotaError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaError getError() {
            return this.error;
        }

        public final Failed copy(QuotaError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(QuotaError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final QuotaError getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshResult$Blocked;", "Lcom/openminis/app/quota/QuotaRefreshResult;", "decision", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "<init>", "(Lcom/openminis/app/quota/QuotaRefreshDecision;)V", "getDecision", "()Lcom/openminis/app/quota/QuotaRefreshDecision;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Blocked extends QuotaRefreshResult {
        public static final int $stable = 0;
        private final QuotaRefreshDecision decision;

        public static /* synthetic */ Blocked copy$default(Blocked blocked, QuotaRefreshDecision quotaRefreshDecision, int i, Object obj) {
            if ((i & 1) != 0) {
                quotaRefreshDecision = blocked.decision;
            }
            return blocked.copy(quotaRefreshDecision);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaRefreshDecision getDecision() {
            return this.decision;
        }

        public final Blocked copy(QuotaRefreshDecision decision) {
            Intrinsics.checkNotNullParameter(decision, "decision");
            return new Blocked(decision);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Blocked) && Intrinsics.areEqual(this.decision, ((Blocked) other).decision);
        }

        public int hashCode() {
            return this.decision.hashCode();
        }

        public String toString() {
            return "Blocked(decision=" + this.decision + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Blocked(QuotaRefreshDecision decision) {
            super(null);
            Intrinsics.checkNotNullParameter(decision, "decision");
            this.decision = decision;
        }

        public final QuotaRefreshDecision getDecision() {
            return this.decision;
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshResult$Unsupported;", "Lcom/openminis/app/quota/QuotaRefreshResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unsupported extends QuotaRefreshResult {
        public static final int $stable = 0;
        public static final Unsupported INSTANCE = new Unsupported();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unsupported)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 854250355;
        }

        public String toString() {
            return "Unsupported";
        }

        private Unsupported() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshResult$NotConfigured;", "Lcom/openminis/app/quota/QuotaRefreshResult;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "<init>", "(Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;)V", "getReason", "()Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotConfigured extends QuotaRefreshResult {
        public static final int $stable = 0;
        private final QuotaSubject.NotConfiguredReason reason;

        public static /* synthetic */ NotConfigured copy$default(NotConfigured notConfigured, QuotaSubject.NotConfiguredReason notConfiguredReason, int i, Object obj) {
            if ((i & 1) != 0) {
                notConfiguredReason = notConfigured.reason;
            }
            return notConfigured.copy(notConfiguredReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaSubject.NotConfiguredReason getReason() {
            return this.reason;
        }

        public final NotConfigured copy(QuotaSubject.NotConfiguredReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new NotConfigured(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotConfigured) && this.reason == ((NotConfigured) other).reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "NotConfigured(reason=" + this.reason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotConfigured(QuotaSubject.NotConfiguredReason reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final QuotaSubject.NotConfiguredReason getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshResult$CapabilityFailed;", "Lcom/openminis/app/quota/QuotaRefreshResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CapabilityFailed extends QuotaRefreshResult {
        public static final int $stable = 0;
        public static final CapabilityFailed INSTANCE = new CapabilityFailed();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CapabilityFailed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1862674185;
        }

        public String toString() {
            return "CapabilityFailed";
        }

        private CapabilityFailed() {
            super(null);
        }
    }
}

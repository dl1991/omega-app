package com.openminis.app.quota;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDisplay;", "", "<init>", "()V", "Hidden", "Unsupported", "Loading", "Empty", "Failed", "Pools", "Lcom/openminis/app/quota/QuotaInstanceDisplay$Empty;", "Lcom/openminis/app/quota/QuotaInstanceDisplay$Failed;", "Lcom/openminis/app/quota/QuotaInstanceDisplay$Hidden;", "Lcom/openminis/app/quota/QuotaInstanceDisplay$Loading;", "Lcom/openminis/app/quota/QuotaInstanceDisplay$Pools;", "Lcom/openminis/app/quota/QuotaInstanceDisplay$Unsupported;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class QuotaInstanceDisplay {
    public static final int $stable = 0;

    public /* synthetic */ QuotaInstanceDisplay(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private QuotaInstanceDisplay() {
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDisplay$Hidden;", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Hidden extends QuotaInstanceDisplay {
        public static final int $stable = 0;
        public static final Hidden INSTANCE = new Hidden();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hidden)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 418137463;
        }

        public String toString() {
            return "Hidden";
        }

        private Hidden() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDisplay$Unsupported;", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "<init>", "(Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;)V", "getReason", "()Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unsupported extends QuotaInstanceDisplay {
        public static final int $stable = 0;
        private final QuotaSubject.UnsupportedReason reason;

        public static /* synthetic */ Unsupported copy$default(Unsupported unsupported, QuotaSubject.UnsupportedReason unsupportedReason, int i, Object obj) {
            if ((i & 1) != 0) {
                unsupportedReason = unsupported.reason;
            }
            return unsupported.copy(unsupportedReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaSubject.UnsupportedReason getReason() {
            return this.reason;
        }

        public final Unsupported copy(QuotaSubject.UnsupportedReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Unsupported(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unsupported) && this.reason == ((Unsupported) other).reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Unsupported(reason=" + this.reason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unsupported(QuotaSubject.UnsupportedReason reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final QuotaSubject.UnsupportedReason getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDisplay$Loading;", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Loading extends QuotaInstanceDisplay {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -498584817;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDisplay$Empty;", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "<init>", "(Lcom/openminis/app/quota/QuotaSubjectID;)V", "getSubjectId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Empty extends QuotaInstanceDisplay {
        public static final int $stable = 0;
        private final QuotaSubjectID subjectId;

        public static /* synthetic */ Empty copy$default(Empty empty, QuotaSubjectID quotaSubjectID, int i, Object obj) {
            if ((i & 1) != 0) {
                quotaSubjectID = empty.subjectId;
            }
            return empty.copy(quotaSubjectID);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaSubjectID getSubjectId() {
            return this.subjectId;
        }

        public final Empty copy(QuotaSubjectID subjectId) {
            Intrinsics.checkNotNullParameter(subjectId, "subjectId");
            return new Empty(subjectId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Empty) && Intrinsics.areEqual(this.subjectId, ((Empty) other).subjectId);
        }

        public int hashCode() {
            return this.subjectId.hashCode();
        }

        public String toString() {
            return "Empty(subjectId=" + this.subjectId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Empty(QuotaSubjectID subjectId) {
            super(null);
            Intrinsics.checkNotNullParameter(subjectId, "subjectId");
            this.subjectId = subjectId;
        }

        public final QuotaSubjectID getSubjectId() {
            return this.subjectId;
        }
    }

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDisplay$Failed;", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", "error", "Lcom/openminis/app/quota/QuotaError;", "<init>", "(Lcom/openminis/app/quota/QuotaError;)V", "getError", "()Lcom/openminis/app/quota/QuotaError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed extends QuotaInstanceDisplay {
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
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDisplay$Pools;", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "<init>", "(Lcom/openminis/app/quota/QuotaSubjectID;)V", "getSubjectId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pools extends QuotaInstanceDisplay {
        public static final int $stable = 0;
        private final QuotaSubjectID subjectId;

        public static /* synthetic */ Pools copy$default(Pools pools, QuotaSubjectID quotaSubjectID, int i, Object obj) {
            if ((i & 1) != 0) {
                quotaSubjectID = pools.subjectId;
            }
            return pools.copy(quotaSubjectID);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaSubjectID getSubjectId() {
            return this.subjectId;
        }

        public final Pools copy(QuotaSubjectID subjectId) {
            Intrinsics.checkNotNullParameter(subjectId, "subjectId");
            return new Pools(subjectId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Pools) && Intrinsics.areEqual(this.subjectId, ((Pools) other).subjectId);
        }

        public int hashCode() {
            return this.subjectId.hashCode();
        }

        public String toString() {
            return "Pools(subjectId=" + this.subjectId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pools(QuotaSubjectID subjectId) {
            super(null);
            Intrinsics.checkNotNullParameter(subjectId, "subjectId");
            this.subjectId = subjectId;
        }

        public final QuotaSubjectID getSubjectId() {
            return this.subjectId;
        }
    }
}

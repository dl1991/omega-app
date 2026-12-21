package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshDecision;", "", "<init>", "()V", "isAllowed", "", "()Z", "Allowed", "ServerCooldown", "TooSoon", "Backoff", "ForcedDebounce", "CredentialRejected", "Lcom/openminis/app/quota/QuotaRefreshDecision$Allowed;", "Lcom/openminis/app/quota/QuotaRefreshDecision$Backoff;", "Lcom/openminis/app/quota/QuotaRefreshDecision$CredentialRejected;", "Lcom/openminis/app/quota/QuotaRefreshDecision$ForcedDebounce;", "Lcom/openminis/app/quota/QuotaRefreshDecision$ServerCooldown;", "Lcom/openminis/app/quota/QuotaRefreshDecision$TooSoon;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class QuotaRefreshDecision {
    public static final int $stable = 0;

    public /* synthetic */ QuotaRefreshDecision(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshDecision$Allowed;", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Allowed extends QuotaRefreshDecision {
        public static final int $stable = 0;
        public static final Allowed INSTANCE = new Allowed();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Allowed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -513758491;
        }

        public String toString() {
            return "Allowed";
        }

        private Allowed() {
            super(null);
        }
    }

    private QuotaRefreshDecision() {
    }

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshDecision$ServerCooldown;", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "until", "", "<init>", "(J)V", "getUntil", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ServerCooldown extends QuotaRefreshDecision {
        public static final int $stable = 0;
        private final long until;

        public static /* synthetic */ ServerCooldown copy$default(ServerCooldown serverCooldown, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = serverCooldown.until;
            }
            return serverCooldown.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getUntil() {
            return this.until;
        }

        public final ServerCooldown copy(long until) {
            return new ServerCooldown(until);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServerCooldown) && this.until == ((ServerCooldown) other).until;
        }

        public int hashCode() {
            return Long.hashCode(this.until);
        }

        public String toString() {
            return "ServerCooldown(until=" + this.until + ")";
        }

        public ServerCooldown(long until) {
            super(null);
            this.until = until;
        }

        public final long getUntil() {
            return this.until;
        }
    }

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshDecision$TooSoon;", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "until", "", "<init>", "(J)V", "getUntil", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TooSoon extends QuotaRefreshDecision {
        public static final int $stable = 0;
        private final long until;

        public static /* synthetic */ TooSoon copy$default(TooSoon tooSoon, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = tooSoon.until;
            }
            return tooSoon.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getUntil() {
            return this.until;
        }

        public final TooSoon copy(long until) {
            return new TooSoon(until);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TooSoon) && this.until == ((TooSoon) other).until;
        }

        public int hashCode() {
            return Long.hashCode(this.until);
        }

        public String toString() {
            return "TooSoon(until=" + this.until + ")";
        }

        public TooSoon(long until) {
            super(null);
            this.until = until;
        }

        public final long getUntil() {
            return this.until;
        }
    }

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshDecision$Backoff;", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "until", "", "<init>", "(J)V", "getUntil", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Backoff extends QuotaRefreshDecision {
        public static final int $stable = 0;
        private final long until;

        public static /* synthetic */ Backoff copy$default(Backoff backoff, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = backoff.until;
            }
            return backoff.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getUntil() {
            return this.until;
        }

        public final Backoff copy(long until) {
            return new Backoff(until);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Backoff) && this.until == ((Backoff) other).until;
        }

        public int hashCode() {
            return Long.hashCode(this.until);
        }

        public String toString() {
            return "Backoff(until=" + this.until + ")";
        }

        public Backoff(long until) {
            super(null);
            this.until = until;
        }

        public final long getUntil() {
            return this.until;
        }
    }

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshDecision$ForcedDebounce;", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "until", "", "<init>", "(J)V", "getUntil", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ForcedDebounce extends QuotaRefreshDecision {
        public static final int $stable = 0;
        private final long until;

        public static /* synthetic */ ForcedDebounce copy$default(ForcedDebounce forcedDebounce, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = forcedDebounce.until;
            }
            return forcedDebounce.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getUntil() {
            return this.until;
        }

        public final ForcedDebounce copy(long until) {
            return new ForcedDebounce(until);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ForcedDebounce) && this.until == ((ForcedDebounce) other).until;
        }

        public int hashCode() {
            return Long.hashCode(this.until);
        }

        public String toString() {
            return "ForcedDebounce(until=" + this.until + ")";
        }

        public ForcedDebounce(long until) {
            super(null);
            this.until = until;
        }

        public final long getUntil() {
            return this.until;
        }
    }

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshDecision$CredentialRejected;", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CredentialRejected extends QuotaRefreshDecision {
        public static final int $stable = 0;
        public static final CredentialRejected INSTANCE = new CredentialRejected();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CredentialRejected)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -868140904;
        }

        public String toString() {
            return "CredentialRejected";
        }

        private CredentialRejected() {
            super(null);
        }
    }

    public final boolean isAllowed() {
        return Intrinsics.areEqual(this, Allowed.INSTANCE);
    }
}

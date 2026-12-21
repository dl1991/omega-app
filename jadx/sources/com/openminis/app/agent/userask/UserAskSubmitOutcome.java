package com.openminis.app.agent.userask;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskSubmitOutcome;", "", "<init>", "()V", "Rejected", "Advanced", "Complete", "Lcom/openminis/app/agent/userask/UserAskSubmitOutcome$Advanced;", "Lcom/openminis/app/agent/userask/UserAskSubmitOutcome$Complete;", "Lcom/openminis/app/agent/userask/UserAskSubmitOutcome$Rejected;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class UserAskSubmitOutcome {
    public static final int $stable = 0;

    public /* synthetic */ UserAskSubmitOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private UserAskSubmitOutcome() {
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskSubmitOutcome$Rejected;", "Lcom/openminis/app/agent/userask/UserAskSubmitOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rejected extends UserAskSubmitOutcome {
        public static final int $stable = 0;
        public static final Rejected INSTANCE = new Rejected();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejected)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -360390815;
        }

        public String toString() {
            return "Rejected";
        }

        private Rejected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskSubmitOutcome$Advanced;", "Lcom/openminis/app/agent/userask/UserAskSubmitOutcome;", "to", "", "<init>", "(I)V", "getTo", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Advanced extends UserAskSubmitOutcome {
        public static final int $stable = 0;
        private final int to;

        public static /* synthetic */ Advanced copy$default(Advanced advanced, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = advanced.to;
            }
            return advanced.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTo() {
            return this.to;
        }

        public final Advanced copy(int to) {
            return new Advanced(to);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Advanced) && this.to == ((Advanced) other).to;
        }

        public int hashCode() {
            return Integer.hashCode(this.to);
        }

        public String toString() {
            return "Advanced(to=" + this.to + ")";
        }

        public Advanced(int to) {
            super(null);
            this.to = to;
        }

        public final int getTo() {
            return this.to;
        }
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskSubmitOutcome$Complete;", "Lcom/openminis/app/agent/userask/UserAskSubmitOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Complete extends UserAskSubmitOutcome {
        public static final int $stable = 0;
        public static final Complete INSTANCE = new Complete();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -351339492;
        }

        public String toString() {
            return "Complete";
        }

        private Complete() {
            super(null);
        }
    }
}

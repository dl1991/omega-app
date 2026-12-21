package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Replayer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/replay/ReplayOutcome;", "", "done", "", "getDone", "()I", "Completed", "Diverged", "StoppedForConfirmation", "Lcom/mibot/core/replay/ReplayOutcome$Completed;", "Lcom/mibot/core/replay/ReplayOutcome$Diverged;", "Lcom/mibot/core/replay/ReplayOutcome$StoppedForConfirmation;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ReplayOutcome {
    int getDone();

    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/replay/ReplayOutcome$Completed;", "Lcom/mibot/core/replay/ReplayOutcome;", "done", "", "<init>", "(I)V", "getDone", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Completed implements ReplayOutcome {
        private final int done;

        public static /* synthetic */ Completed copy$default(Completed completed, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = completed.done;
            }
            return completed.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDone() {
            return this.done;
        }

        public final Completed copy(int done) {
            return new Completed(done);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Completed) && this.done == ((Completed) other).done;
        }

        public int hashCode() {
            return Integer.hashCode(this.done);
        }

        public String toString() {
            return "Completed(done=" + this.done + ")";
        }

        public Completed(int done) {
            this.done = done;
        }

        @Override // com.mibot.core.replay.ReplayOutcome
        public int getDone() {
            return this.done;
        }
    }

    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/replay/ReplayOutcome$Diverged;", "Lcom/mibot/core/replay/ReplayOutcome;", "done", "", "expected", "", "seen", "executed", "", "error", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getDone", "()I", "getExpected", "()Ljava/lang/String;", "getSeen", "getExecuted", "()Z", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Diverged implements ReplayOutcome {
        private final int done;
        private final String error;
        private final boolean executed;
        private final String expected;
        private final String seen;

        public static /* synthetic */ Diverged copy$default(Diverged diverged, int i, String str, String str2, boolean z, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = diverged.done;
            }
            if ((i2 & 2) != 0) {
                str = diverged.expected;
            }
            String str4 = str;
            if ((i2 & 4) != 0) {
                str2 = diverged.seen;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                z = diverged.executed;
            }
            boolean z2 = z;
            if ((i2 & 16) != 0) {
                str3 = diverged.error;
            }
            return diverged.copy(i, str4, str5, z2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getExpected() {
            return this.expected;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSeen() {
            return this.seen;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getExecuted() {
            return this.executed;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Diverged copy(int done, String expected, String seen, boolean executed, String error) {
            Intrinsics.checkNotNullParameter(expected, "expected");
            Intrinsics.checkNotNullParameter(seen, "seen");
            return new Diverged(done, expected, seen, executed, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Diverged)) {
                return false;
            }
            Diverged diverged = (Diverged) other;
            return this.done == diverged.done && Intrinsics.areEqual(this.expected, diverged.expected) && Intrinsics.areEqual(this.seen, diverged.seen) && this.executed == diverged.executed && Intrinsics.areEqual(this.error, diverged.error);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.done) * 31) + this.expected.hashCode()) * 31) + this.seen.hashCode()) * 31) + Boolean.hashCode(this.executed)) * 31) + (this.error == null ? 0 : this.error.hashCode());
        }

        public String toString() {
            return "Diverged(done=" + this.done + ", expected=" + this.expected + ", seen=" + this.seen + ", executed=" + this.executed + ", error=" + this.error + ")";
        }

        public Diverged(int done, String expected, String seen, boolean executed, String error) {
            Intrinsics.checkNotNullParameter(expected, "expected");
            Intrinsics.checkNotNullParameter(seen, "seen");
            this.done = done;
            this.expected = expected;
            this.seen = seen;
            this.executed = executed;
            this.error = error;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Diverged(int i, String str, String str2, boolean z, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            String str4;
            if ((i2 & 8) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            if ((i2 & 16) == 0) {
                str4 = str3;
            } else {
                str4 = null;
            }
            this(i, str, str2, z2, str4);
        }

        @Override // com.mibot.core.replay.ReplayOutcome
        public int getDone() {
            return this.done;
        }

        public final String getError() {
            return this.error;
        }

        public final boolean getExecuted() {
            return this.executed;
        }

        public final String getExpected() {
            return this.expected;
        }

        public final String getSeen() {
            return this.seen;
        }
    }

    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/replay/ReplayOutcome$StoppedForConfirmation;", "Lcom/mibot/core/replay/ReplayOutcome;", "done", "", "<init>", "(I)V", "getDone", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StoppedForConfirmation implements ReplayOutcome {
        private final int done;

        public static /* synthetic */ StoppedForConfirmation copy$default(StoppedForConfirmation stoppedForConfirmation, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = stoppedForConfirmation.done;
            }
            return stoppedForConfirmation.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDone() {
            return this.done;
        }

        public final StoppedForConfirmation copy(int done) {
            return new StoppedForConfirmation(done);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StoppedForConfirmation) && this.done == ((StoppedForConfirmation) other).done;
        }

        public int hashCode() {
            return Integer.hashCode(this.done);
        }

        public String toString() {
            return "StoppedForConfirmation(done=" + this.done + ")";
        }

        public StoppedForConfirmation(int done) {
            this.done = done;
        }

        @Override // com.mibot.core.replay.ReplayOutcome
        public int getDone() {
            return this.done;
        }
    }
}

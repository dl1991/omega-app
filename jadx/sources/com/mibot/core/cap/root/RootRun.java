package com.mibot.core.cap.root;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/cap/root/RootRun;", "", "Done", "Denied", "NoAnswer", "Unavailable", "Lcom/mibot/core/cap/root/RootRun$Denied;", "Lcom/mibot/core/cap/root/RootRun$Done;", "Lcom/mibot/core/cap/root/RootRun$NoAnswer;", "Lcom/mibot/core/cap/root/RootRun$Unavailable;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RootRun {

    /* JADX INFO: compiled from: RootCapability.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006$"}, d2 = {"Lcom/mibot/core/cap/root/RootRun$Done;", "Lcom/mibot/core/cap/root/RootRun;", "exitCode", "", "timedOut", "", "stdout", "", "stderr", "droppedBytes", "", "durationMs", "<init>", "(IZLjava/lang/String;Ljava/lang/String;JJ)V", "getExitCode", "()I", "getTimedOut", "()Z", "getStdout", "()Ljava/lang/String;", "getStderr", "getDroppedBytes", "()J", "getDurationMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Done implements RootRun {
        private final long droppedBytes;
        private final long durationMs;
        private final int exitCode;
        private final String stderr;
        private final String stdout;
        private final boolean timedOut;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getExitCode() {
            return this.exitCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTimedOut() {
            return this.timedOut;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStdout() {
            return this.stdout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStderr() {
            return this.stderr;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getDroppedBytes() {
            return this.droppedBytes;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        public final Done copy(int exitCode, boolean timedOut, String stdout, String stderr, long droppedBytes, long durationMs) {
            Intrinsics.checkNotNullParameter(stdout, "stdout");
            Intrinsics.checkNotNullParameter(stderr, "stderr");
            return new Done(exitCode, timedOut, stdout, stderr, droppedBytes, durationMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            Done done = (Done) other;
            return this.exitCode == done.exitCode && this.timedOut == done.timedOut && Intrinsics.areEqual(this.stdout, done.stdout) && Intrinsics.areEqual(this.stderr, done.stderr) && this.droppedBytes == done.droppedBytes && this.durationMs == done.durationMs;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.exitCode) * 31) + Boolean.hashCode(this.timedOut)) * 31) + this.stdout.hashCode()) * 31) + this.stderr.hashCode()) * 31) + Long.hashCode(this.droppedBytes)) * 31) + Long.hashCode(this.durationMs);
        }

        public String toString() {
            return "Done(exitCode=" + this.exitCode + ", timedOut=" + this.timedOut + ", stdout=" + this.stdout + ", stderr=" + this.stderr + ", droppedBytes=" + this.droppedBytes + ", durationMs=" + this.durationMs + ")";
        }

        public Done(int exitCode, boolean timedOut, String stdout, String stderr, long droppedBytes, long durationMs) {
            Intrinsics.checkNotNullParameter(stdout, "stdout");
            Intrinsics.checkNotNullParameter(stderr, "stderr");
            this.exitCode = exitCode;
            this.timedOut = timedOut;
            this.stdout = stdout;
            this.stderr = stderr;
            this.droppedBytes = droppedBytes;
            this.durationMs = durationMs;
        }

        public final long getDroppedBytes() {
            return this.droppedBytes;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final String getStderr() {
            return this.stderr;
        }

        public final String getStdout() {
            return this.stdout;
        }

        public final boolean getTimedOut() {
            return this.timedOut;
        }
    }

    /* JADX INFO: compiled from: RootCapability.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/root/RootRun$Denied;", "Lcom/mibot/core/cap/root/RootRun;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Denied implements RootRun {
        public static final Denied INSTANCE = new Denied();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Denied)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 370370609;
        }

        public String toString() {
            return "Denied";
        }

        private Denied() {
        }
    }

    /* JADX INFO: compiled from: RootCapability.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/root/RootRun$NoAnswer;", "Lcom/mibot/core/cap/root/RootRun;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoAnswer implements RootRun {
        public static final NoAnswer INSTANCE = new NoAnswer();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoAnswer)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1306049547;
        }

        public String toString() {
            return "NoAnswer";
        }

        private NoAnswer() {
        }
    }

    /* JADX INFO: compiled from: RootCapability.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/root/RootRun$Unavailable;", "Lcom/mibot/core/cap/root/RootRun;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unavailable implements RootRun {
        public static final Unavailable INSTANCE = new Unavailable();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unavailable)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -46900870;
        }

        public String toString() {
            return "Unavailable";
        }

        private Unavailable() {
        }
    }
}

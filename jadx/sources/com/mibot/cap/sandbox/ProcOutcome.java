package com.mibot.cap.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcRunner.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/sandbox/ProcOutcome;", "", "exitCode", "", "output", "", "droppedBytes", "", "timedOut", "", "durationMs", "<init>", "(I[BJZJ)V", "getExitCode", "()I", "getOutput", "()[B", "getDroppedBytes", "()J", "getTimedOut", "()Z", "getDurationMs", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcOutcome {
    public static final int $stable = 8;
    private final long droppedBytes;
    private final long durationMs;
    private final int exitCode;
    private final byte[] output;
    private final boolean timedOut;

    public ProcOutcome(int exitCode, byte[] output, long droppedBytes, boolean timedOut, long durationMs) {
        Intrinsics.checkNotNullParameter(output, "output");
        this.exitCode = exitCode;
        this.output = output;
        this.droppedBytes = droppedBytes;
        this.timedOut = timedOut;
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

    public final byte[] getOutput() {
        return this.output;
    }

    public final boolean getTimedOut() {
        return this.timedOut;
    }
}

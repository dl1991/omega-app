package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommandResult.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006&"}, d2 = {"Lcom/mibot/core/cap/sandbox/CommandResult;", "", "exitCode", "", "timedOut", "", "killedBySystem", "durationMs", "", "output", "", "droppedBytes", Routes.NETWORK, "<init>", "(IZZJLjava/lang/String;JZ)V", "getExitCode", "()I", "getTimedOut", "()Z", "getKilledBySystem", "getDurationMs", "()J", "getOutput", "()Ljava/lang/String;", "getDroppedBytes", "getNetwork", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommandResult {
    private final long droppedBytes;
    private final long durationMs;
    private final int exitCode;
    private final boolean killedBySystem;
    private final boolean network;
    private final String output;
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
    public final boolean getKilledBySystem() {
        return this.killedBySystem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDroppedBytes() {
        return this.droppedBytes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getNetwork() {
        return this.network;
    }

    public final CommandResult copy(int exitCode, boolean timedOut, boolean killedBySystem, long durationMs, String output, long droppedBytes, boolean network) {
        Intrinsics.checkNotNullParameter(output, "output");
        return new CommandResult(exitCode, timedOut, killedBySystem, durationMs, output, droppedBytes, network);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommandResult)) {
            return false;
        }
        CommandResult commandResult = (CommandResult) other;
        return this.exitCode == commandResult.exitCode && this.timedOut == commandResult.timedOut && this.killedBySystem == commandResult.killedBySystem && this.durationMs == commandResult.durationMs && Intrinsics.areEqual(this.output, commandResult.output) && this.droppedBytes == commandResult.droppedBytes && this.network == commandResult.network;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.exitCode) * 31) + Boolean.hashCode(this.timedOut)) * 31) + Boolean.hashCode(this.killedBySystem)) * 31) + Long.hashCode(this.durationMs)) * 31) + this.output.hashCode()) * 31) + Long.hashCode(this.droppedBytes)) * 31) + Boolean.hashCode(this.network);
    }

    public String toString() {
        return "CommandResult(exitCode=" + this.exitCode + ", timedOut=" + this.timedOut + ", killedBySystem=" + this.killedBySystem + ", durationMs=" + this.durationMs + ", output=" + this.output + ", droppedBytes=" + this.droppedBytes + ", network=" + this.network + ")";
    }

    public CommandResult(int exitCode, boolean timedOut, boolean killedBySystem, long durationMs, String output, long droppedBytes, boolean network) {
        Intrinsics.checkNotNullParameter(output, "output");
        this.exitCode = exitCode;
        this.timedOut = timedOut;
        this.killedBySystem = killedBySystem;
        this.durationMs = durationMs;
        this.output = output;
        this.droppedBytes = droppedBytes;
        this.network = network;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final int getExitCode() {
        return this.exitCode;
    }

    public final boolean getKilledBySystem() {
        return this.killedBySystem;
    }

    public final boolean getTimedOut() {
        return this.timedOut;
    }

    public final long getDroppedBytes() {
        return this.droppedBytes;
    }

    public final boolean getNetwork() {
        return this.network;
    }

    public final String getOutput() {
        return this.output;
    }
}

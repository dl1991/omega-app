package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Until.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/tool/UntilOutcome;", "", "met", "", "stopped", "", "waitedMs", "", "<init>", "(ZLjava/lang/String;J)V", "getMet", "()Z", "getStopped", "()Ljava/lang/String;", "getWaitedMs", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UntilOutcome {
    public static final String APP_SWITCHED = "app_switched";
    public static final String NEW_MESSAGE = "new_message";
    public static final String POPUP = "popup";
    public static final String SYSTEM_DIALOG = "system_dialog";
    public static final String TIMEOUT = "timeout";
    private final boolean met;
    private final String stopped;
    private final long waitedMs;

    public static /* synthetic */ UntilOutcome copy$default(UntilOutcome untilOutcome, boolean z, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = untilOutcome.met;
        }
        if ((i & 2) != 0) {
            str = untilOutcome.stopped;
        }
        if ((i & 4) != 0) {
            j = untilOutcome.waitedMs;
        }
        return untilOutcome.copy(z, str, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getMet() {
        return this.met;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopped() {
        return this.stopped;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getWaitedMs() {
        return this.waitedMs;
    }

    public final UntilOutcome copy(boolean met, String stopped, long waitedMs) {
        return new UntilOutcome(met, stopped, waitedMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UntilOutcome)) {
            return false;
        }
        UntilOutcome untilOutcome = (UntilOutcome) other;
        return this.met == untilOutcome.met && Intrinsics.areEqual(this.stopped, untilOutcome.stopped) && this.waitedMs == untilOutcome.waitedMs;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.met) * 31) + (this.stopped == null ? 0 : this.stopped.hashCode())) * 31) + Long.hashCode(this.waitedMs);
    }

    public String toString() {
        return "UntilOutcome(met=" + this.met + ", stopped=" + this.stopped + ", waitedMs=" + this.waitedMs + ")";
    }

    public UntilOutcome(boolean met, String stopped, long waitedMs) {
        this.met = met;
        this.stopped = stopped;
        this.waitedMs = waitedMs;
    }

    public final boolean getMet() {
        return this.met;
    }

    public final String getStopped() {
        return this.stopped;
    }

    public final long getWaitedMs() {
        return this.waitedMs;
    }
}

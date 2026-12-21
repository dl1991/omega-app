package com.openminis.app.speech;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VoiceAsrRetry.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/VoiceFinishTracker;", "", "timeoutMs", "", "settleMs", "requiredIdleTicks", "", "<init>", "(JJI)V", "idleTicks", "tick", "Lcom/openminis/app/speech/VoiceFinishTracker$Step;", "idle", "", "failedSinceStart", "elapsedMs", "Step", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceFinishTracker {
    public static final long TIMEOUT_MS = 60000;
    private int idleTicks;
    private final int requiredIdleTicks;
    private final long settleMs;
    private final long timeoutMs;
    public static final int $stable = 8;

    public VoiceFinishTracker() {
        this(0L, 0L, 0, 7, null);
    }

    public VoiceFinishTracker(long timeoutMs, long settleMs, int requiredIdleTicks) {
        this.timeoutMs = timeoutMs;
        this.settleMs = settleMs;
        this.requiredIdleTicks = requiredIdleTicks;
    }

    public /* synthetic */ VoiceFinishTracker(long j, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 60000L : j, (i2 & 2) != 0 ? 300L : j2, (i2 & 4) != 0 ? 2 : i);
    }

    /* JADX INFO: compiled from: VoiceAsrRetry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/speech/VoiceFinishTracker$Step;", "", "<init>", "(Ljava/lang/String;I)V", "WAIT", "SEND", "FAILED", "TIMED_OUT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Step {
        WAIT,
        SEND,
        FAILED,
        TIMED_OUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Step> getEntries() {
            return $ENTRIES;
        }
    }

    public final Step tick(boolean idle, boolean failedSinceStart, long elapsedMs) {
        this.idleTicks = (!idle || elapsedMs < this.settleMs) ? 0 : this.idleTicks + 1;
        if (failedSinceStart) {
            return Step.FAILED;
        }
        if (this.idleTicks >= this.requiredIdleTicks) {
            return Step.SEND;
        }
        return elapsedMs >= this.timeoutMs ? Step.TIMED_OUT : Step.WAIT;
    }
}

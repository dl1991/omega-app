package com.openminis.app.speech;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VoiceActivityDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/speech/SegmentEndReason;", "", "<init>", "(Ljava/lang/String;I)V", "SILENCE_DETECTED", "MAX_LENGTH_REACHED", "MANUAL_FLUSH", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SegmentEndReason {
    SILENCE_DETECTED,
    MAX_LENGTH_REACHED,
    MANUAL_FLUSH;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<SegmentEndReason> getEntries() {
        return $ENTRIES;
    }
}

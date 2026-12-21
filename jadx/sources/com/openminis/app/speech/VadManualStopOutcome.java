package com.openminis.app.speech;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VadManualStopOutcome.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/openminis/app/speech/VadManualStopOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "TRANSCRIBE", "NO_MATCH", "NOTHING_TO_DO", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum VadManualStopOutcome {
    TRANSCRIBE,
    NO_MATCH,
    NOTHING_TO_DO;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: VadManualStopOutcome.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/speech/VadManualStopOutcome$Companion;", "", "<init>", "()V", "decide", "Lcom/openminis/app/speech/VadManualStopOutcome;", "hasSession", "", "heldSeconds", "", "floorSeconds", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VadManualStopOutcome decide(boolean hasSession, float heldSeconds, float floorSeconds) {
            if (hasSession) {
                return heldSeconds > floorSeconds ? VadManualStopOutcome.TRANSCRIBE : VadManualStopOutcome.NO_MATCH;
            }
            return VadManualStopOutcome.NOTHING_TO_DO;
        }
    }

    public static EnumEntries<VadManualStopOutcome> getEntries() {
        return $ENTRIES;
    }
}

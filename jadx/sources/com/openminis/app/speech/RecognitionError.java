package com.openminis.app.speech;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SpeechRecognitionEngine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/speech/RecognitionError;", "", "<init>", "(Ljava/lang/String;I)V", "NO_MATCH", "TRANSCRIPTION_FAILED", "NETWORK", "PERMISSION_DENIED", "OEM_NO_SERVICE", "RECOGNIZER_BUSY", "LANGUAGE_UNSUPPORTED", "AUDIO_ERROR", "MIC_IN_USE", "TIMED_OUT", "UNKNOWN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RecognitionError {
    NO_MATCH,
    TRANSCRIPTION_FAILED,
    NETWORK,
    PERMISSION_DENIED,
    OEM_NO_SERVICE,
    RECOGNIZER_BUSY,
    LANGUAGE_UNSUPPORTED,
    AUDIO_ERROR,
    MIC_IN_USE,
    TIMED_OUT,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<RecognitionError> getEntries() {
        return $ENTRIES;
    }
}

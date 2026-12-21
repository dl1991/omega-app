package com.openminis.app.speech;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceAsrRetry.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/speech/VoiceAsrFailurePolicy;", "", "<init>", "()V", "MIN_AUDIO_SECONDS", "", "shouldPromptRetry", "", "error", "Lcom/openminis/app/speech/RecognitionError;", "audioSeconds", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceAsrFailurePolicy {
    public static final int $stable = 0;
    public static final VoiceAsrFailurePolicy INSTANCE = new VoiceAsrFailurePolicy();
    public static final double MIN_AUDIO_SECONDS = 0.3d;

    private VoiceAsrFailurePolicy() {
    }

    public final boolean shouldPromptRetry(RecognitionError error, double audioSeconds) {
        Intrinsics.checkNotNullParameter(error, "error");
        return (audioSeconds <= 0.3d || error == RecognitionError.NO_MATCH || error == RecognitionError.MIC_IN_USE) ? false : true;
    }
}

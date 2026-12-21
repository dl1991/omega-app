package com.openminis.app.speech;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceActivityDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/speech/VoiceActivityListener;", "", "onVoiceStart", "", "onVoiceEnd", "wav", "", HelperHandoff.KEY_REASON, "Lcom/openminis/app/speech/SegmentEndReason;", "spokenSeconds", "", "onLevel", "level", "onCaptureError", "message", "", "onMicInUse", "detail", "onSessionLimit", "limit", "Lcom/openminis/app/speech/SessionLimit;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceActivityListener {
    void onCaptureError(String message);

    void onLevel(float level);

    void onMicInUse(String detail);

    void onSessionLimit(SessionLimit limit);

    void onVoiceEnd(byte[] wav, SegmentEndReason reason, float spokenSeconds);

    void onVoiceStart();

    /* JADX INFO: compiled from: VoiceActivityDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onVoiceStart(VoiceActivityListener $this) {
        }

        public static void onLevel(VoiceActivityListener $this, float level) {
        }

        public static void onCaptureError(VoiceActivityListener $this, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public static void onMicInUse(VoiceActivityListener $this, String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            $this.onCaptureError(detail);
        }

        public static void onSessionLimit(VoiceActivityListener $this, SessionLimit limit) {
            Intrinsics.checkNotNullParameter(limit, "limit");
        }
    }
}

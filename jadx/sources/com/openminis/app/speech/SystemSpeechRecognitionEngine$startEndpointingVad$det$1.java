package com.openminis.app.speech;

import android.os.Handler;
import android.util.Log;
import com.mibot.core.shell.HelperHandoff;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemSpeechRecognitionEngine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¨\u0006\u0015"}, d2 = {"com/openminis/app/speech/SystemSpeechRecognitionEngine$startEndpointingVad$det$1", "Lcom/openminis/app/speech/VoiceActivityListener;", "onVoiceStart", "", "onLevel", "level", "", "onVoiceEnd", "wav", "", HelperHandoff.KEY_REASON, "Lcom/openminis/app/speech/SegmentEndReason;", "spokenSeconds", "onSessionLimit", "limit", "Lcom/openminis/app/speech/SessionLimit;", "onCaptureError", "message", "", "onMicInUse", "detail", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemSpeechRecognitionEngine$startEndpointingVad$det$1 implements VoiceActivityListener {
    final /* synthetic */ SystemSpeechRecognitionEngine this$0;

    SystemSpeechRecognitionEngine$startEndpointingVad$det$1(SystemSpeechRecognitionEngine $receiver) {
        this.this$0 = $receiver;
    }

    @Override // com.openminis.app.speech.VoiceActivityListener
    public void onVoiceStart() {
        this.this$0.speechStartedAt = System.currentTimeMillis();
        this.this$0.heardSpeech = true;
        Log.i("SystemSTT", "[vad] speech start");
    }

    @Override // com.openminis.app.speech.VoiceActivityListener
    public void onLevel(float level) {
        SpeechRecognitionEngine.Listener listener = this.this$0.listener;
        if (listener != null) {
            listener.onRmsDb(12.0f * level);
        }
    }

    @Override // com.openminis.app.speech.VoiceActivityListener
    public void onVoiceEnd(byte[] wav, SegmentEndReason reason, float spokenSeconds) {
        Intrinsics.checkNotNullParameter(wav, "wav");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason != SegmentEndReason.SILENCE_DETECTED) {
            return;
        }
        this.this$0.speechStartedAt = 0L;
        this.this$0.heldSpokenSeconds += spokenSeconds;
        if (this.this$0.heldSpokenSeconds >= 2.0f) {
            Runnable it = this.this$0.holdFlushRunnable;
            if (it != null) {
                this.this$0.mainHandler.removeCallbacks(it);
            }
            this.this$0.holdFlushRunnable = null;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(spokenSeconds)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Log.i("SystemSTT", "[vad] silence close, spoken=" + str + "s — finalising");
            this.this$0.finaliseSession();
            return;
        }
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(spokenSeconds)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.this$0.heldSpokenSeconds)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        Log.i("SystemSTT", "[vad] silence close, spoken=" + str2 + "s (held " + str3 + "s) — holding session open");
        Runnable it2 = this.this$0.holdFlushRunnable;
        if (it2 != null) {
            this.this$0.mainHandler.removeCallbacks(it2);
        }
        final SystemSpeechRecognitionEngine systemSpeechRecognitionEngine = this.this$0;
        Runnable flush = new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$startEndpointingVad$det$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechRecognitionEngine$startEndpointingVad$det$1.onVoiceEnd$lambda$1(systemSpeechRecognitionEngine);
            }
        };
        this.this$0.holdFlushRunnable = flush;
        this.this$0.mainHandler.postDelayed(flush, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVoiceEnd$lambda$1(SystemSpeechRecognitionEngine this$0) {
        SpeechRecognitionEngine.Listener listener;
        float held = this$0.heldSpokenSeconds;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(held)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Log.i("SystemSTT", "[vad] hold expired at " + str + "s — settling");
        this$0.stopVad();
        this$0.cancel();
        if (held > 0.3f && (listener = this$0.listener) != null) {
            listener.onError(RecognitionError.NO_MATCH, "Too short — tap the mic and speak.");
        }
    }

    @Override // com.openminis.app.speech.VoiceActivityListener
    public void onSessionLimit(SessionLimit limit) {
        Intrinsics.checkNotNullParameter(limit, "limit");
        Log.i("SystemSTT", "[vad] session limit " + limit + " — finalising");
        this.this$0.finaliseSession();
    }

    @Override // com.openminis.app.speech.VoiceActivityListener
    public void onCaptureError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.w("SystemSTT", "[vad] endpointing unavailable, platform timing applies: " + message);
        this.this$0.stopVad();
    }

    @Override // com.openminis.app.speech.VoiceActivityListener
    public void onMicInUse(final String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Log.w("SystemSTT", "[vad] microphone in use by another app: " + detail);
        Handler handler = this.this$0.mainHandler;
        final SystemSpeechRecognitionEngine systemSpeechRecognitionEngine = this.this$0;
        handler.post(new Runnable() { // from class: com.openminis.app.speech.SystemSpeechRecognitionEngine$startEndpointingVad$det$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechRecognitionEngine$startEndpointingVad$det$1.onMicInUse$lambda$3(systemSpeechRecognitionEngine, detail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMicInUse$lambda$3(SystemSpeechRecognitionEngine this$0, String $detail) {
        this$0.stopVad();
        this$0.cancel();
        SpeechRecognitionEngine.Listener listener = this$0.listener;
        if (listener != null) {
            listener.onError(RecognitionError.MIC_IN_USE, $detail);
        }
    }
}

package com.openminis.app.speech;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.cap.phone.setup.RootControl;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechRecognitionEngine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u001eJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0013H&J\b\u0010\u0018\u001a\u00020\u0013H&J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J \u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0012\u0010\u000b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/speech/SpeechRecognitionEngine;", "", "id", "", "getId", "()Ljava/lang/String;", "displayName", "getDisplayName", "isAvailable", "", "()Z", "supportsPartialResults", "getSupportsPartialResults", "supportedLocales", "", "Ljava/util/Locale;", "getSupportedLocales", "()Ljava/util/List;", RootControl.KEY_START, "", "locale", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;", "stop", "cancel", "markDegraded", "clearDegraded", "transcribeRetained", "wav", "", "Listener", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechRecognitionEngine {
    void cancel();

    void clearDegraded();

    String getDisplayName();

    String getId();

    List<Locale> getSupportedLocales();

    boolean getSupportsPartialResults();

    boolean isAvailable();

    void markDegraded();

    void start(Locale locale, Listener listener);

    void stop();

    void transcribeRetained(byte[] wav, Locale locale, Listener listener);

    /* JADX INFO: compiled from: SpeechRecognitionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void markDegraded(SpeechRecognitionEngine $this) {
        }

        public static void clearDegraded(SpeechRecognitionEngine $this) {
        }

        public static void transcribeRetained(SpeechRecognitionEngine $this, byte[] wav, Locale locale, Listener listener) {
            Intrinsics.checkNotNullParameter(wav, "wav");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(listener, "listener");
            listener.onError(RecognitionError.UNKNOWN, "This recognizer cannot re-transcribe saved audio.");
        }
    }

    /* JADX INFO: compiled from: SpeechRecognitionEngine.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;", "", "onPartial", "", "text", "", "onFinal", "onError", "error", "Lcom/openminis/app/speech/RecognitionError;", "message", "onRmsDb", "rms", "", "onReadyForSpeech", "onRetainedAudio", "wav", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void onError(RecognitionError error, String message);

        void onFinal(String text);

        void onPartial(String text);

        void onReadyForSpeech();

        void onRetainedAudio(byte[] wav);

        void onRmsDb(float rms);

        /* JADX INFO: compiled from: SpeechRecognitionEngine.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void onError$default(Listener listener, RecognitionError recognitionError, String str, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                listener.onError(recognitionError, str);
            }

            public static void onRmsDb(Listener $this, float rms) {
            }

            public static void onReadyForSpeech(Listener $this) {
            }

            public static void onRetainedAudio(Listener $this, byte[] wav) {
                Intrinsics.checkNotNullParameter(wav, "wav");
            }
        }
    }
}

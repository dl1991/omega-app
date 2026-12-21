package com.openminis.app.sandbox.offload;

import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.offload.OffloadPermissionManager;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: SpeechSystem.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0017H&J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH&J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J \u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001b2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0#H&J \u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00152\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0#H&J\u001a\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0017H&J!\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u001b2\b\u0010/\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0002\u00100¨\u00061"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechSystem;", "", "environment", "Lcom/openminis/app/sandbox/offload/SpeechCli$Environment;", "voiceDetails", "Lcom/openminis/app/sandbox/offload/SpeechCli$VoiceDetails;", "timeoutMs", "", "recognitionSupport", "Lcom/openminis/app/sandbox/offload/SpeechCli$Support;", "hasMicPermission", "", "requestMicPermission", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "recognize", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "request", "Lcom/openminis/app/sandbox/offload/RecognizeRequest;", "probe", "Lorg/json/JSONObject;", "resolveSourcePath", "Ljava/io/File;", "source", "", "micBusyReason", "callerAlive", HelperHandoff.KEY_PID, "", "voiceInputModels", "", "Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "recordMic", "Lcom/openminis/app/sandbox/offload/CaptureOutcome;", "seconds", "isCancelled", "Lkotlin/Function0;", "decodeAudioFile", "Lcom/openminis/app/sandbox/offload/DecodeOutcome;", "file", "providerTranscribe", "Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "wav", "", "language", "recordLastError", "", "code", "recognizer", "(Ljava/lang/Integer;Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechSystem {
    boolean callerAlive(int pid);

    DecodeOutcome decodeAudioFile(File file, Function0<Boolean> isCancelled);

    SpeechCli.Environment environment();

    boolean hasMicPermission();

    String micBusyReason();

    JSONObject probe(long timeoutMs);

    ProviderOutcome providerTranscribe(byte[] wav, String language);

    SpeechCli.Support recognitionSupport(long timeoutMs);

    RecognizeOutcome recognize(RecognizeRequest request);

    void recordLastError(Integer code, String recognizer);

    CaptureOutcome recordMic(int seconds, Function0<Boolean> isCancelled);

    OffloadPermissionManager.AndroidPermissionResult requestMicPermission();

    File resolveSourcePath(String source);

    SpeechCli.VoiceDetails voiceDetails(long timeoutMs);

    List<SpeechEngines.VoiceModel> voiceInputModels();

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CaptureOutcome recordMic$default(SpeechSystem speechSystem, int i, Function0 function0, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordMic");
            }
            if ((i2 & 2) != 0) {
                function0 = new Function0() { // from class: com.openminis.app.sandbox.offload.SpeechSystem$DefaultImpls$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SpeechSystem.DefaultImpls.recordMic$lambda$0());
                    }
                };
            }
            return speechSystem.recordMic(i, function0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean recordMic$lambda$0() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DecodeOutcome decodeAudioFile$default(SpeechSystem speechSystem, File file, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeAudioFile");
            }
            if ((i & 2) != 0) {
                function0 = new Function0() { // from class: com.openminis.app.sandbox.offload.SpeechSystem$DefaultImpls$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SpeechSystem.DefaultImpls.decodeAudioFile$lambda$1());
                    }
                };
            }
            return speechSystem.decodeAudioFile(file, function0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean decodeAudioFile$lambda$1() {
            return false;
        }
    }
}

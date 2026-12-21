package com.openminis.app.speech;

import androidx.autofill.HintConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: RecognizerErrorCodes.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/speech/RecognizerErrorCodes;", "", "<init>", "()V", "TOO_MANY_REQUESTS", "", "SERVER_DISCONNECTED", "LANGUAGE_NOT_SUPPORTED", "LANGUAGE_UNAVAILABLE", "CANNOT_CHECK_SUPPORT", "CANNOT_LISTEN_TO_DOWNLOAD_EVENTS", HintConstants.AUTOFILL_HINT_NAME, "", "code", "isLanguageError", "", "classify", "Lcom/openminis/app/speech/RecognitionError;", "describe", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecognizerErrorCodes {
    public static final int $stable = 0;
    public static final int CANNOT_CHECK_SUPPORT = 14;
    public static final int CANNOT_LISTEN_TO_DOWNLOAD_EVENTS = 15;
    public static final RecognizerErrorCodes INSTANCE = new RecognizerErrorCodes();
    public static final int LANGUAGE_NOT_SUPPORTED = 12;
    public static final int LANGUAGE_UNAVAILABLE = 13;
    public static final int SERVER_DISCONNECTED = 11;
    public static final int TOO_MANY_REQUESTS = 10;

    private RecognizerErrorCodes() {
    }

    public final String name(int code) {
        switch (code) {
            case 1:
                return "ERROR_NETWORK_TIMEOUT";
            case 2:
                return "ERROR_NETWORK";
            case 3:
                return "ERROR_AUDIO";
            case 4:
                return "ERROR_SERVER";
            case 5:
                return "ERROR_CLIENT";
            case 6:
                return "ERROR_SPEECH_TIMEOUT";
            case 7:
                return "ERROR_NO_MATCH";
            case 8:
                return "ERROR_RECOGNIZER_BUSY";
            case 9:
                return "ERROR_INSUFFICIENT_PERMISSIONS";
            case 10:
                return "ERROR_TOO_MANY_REQUESTS";
            case 11:
                return "ERROR_SERVER_DISCONNECTED";
            case 12:
                return "ERROR_LANGUAGE_NOT_SUPPORTED";
            case 13:
                return "ERROR_LANGUAGE_UNAVAILABLE";
            case 14:
                return "ERROR_CANNOT_CHECK_SUPPORT";
            case 15:
                return "ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS";
            default:
                return "ERROR_UNKNOWN_" + code;
        }
    }

    public final boolean isLanguageError(int code) {
        return code == 12 || code == 13;
    }

    public final RecognitionError classify(int code) {
        switch (code) {
            case 1:
            case 2:
                return RecognitionError.NETWORK;
            case 3:
                return RecognitionError.AUDIO_ERROR;
            case 4:
                return RecognitionError.NETWORK;
            case 5:
                return RecognitionError.OEM_NO_SERVICE;
            case 6:
            case 7:
                return RecognitionError.NO_MATCH;
            case 8:
                return RecognitionError.RECOGNIZER_BUSY;
            case 9:
                return RecognitionError.PERMISSION_DENIED;
            case 10:
            case 11:
            default:
                return RecognitionError.UNKNOWN;
            case 12:
            case 13:
                return RecognitionError.LANGUAGE_UNSUPPORTED;
        }
    }

    public final String describe(int code) {
        switch (code) {
            case 1:
                return "Network timeout";
            case 2:
                return "Network error";
            case 3:
                return "Audio recording error";
            case 4:
                return "Server error";
            case 5:
                return "Client error: the system could not connect Omega to a speech recognition service";
            case 6:
                return "Speech timeout";
            case 7:
                return "No speech recognized";
            case 8:
                return "Recognizer busy";
            case 9:
                return "RECORD_AUDIO required";
            case 10:
                return "Too many recognition requests - the system recognizer service is saturated";
            case 11:
                return "The recognition service disconnected";
            case 12:
                return "Language not supported by the recognizer";
            case 13:
                return "Language pack unavailable - download it in the system speech settings";
            case 14:
                return "The recognizer cannot report which languages it supports";
            default:
                return "Unknown error (" + code + ")";
        }
    }
}

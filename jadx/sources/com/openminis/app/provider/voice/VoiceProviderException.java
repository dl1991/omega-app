package com.openminis.app.provider.voice;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00060\u0001j\u0002`\u0002:\u0007\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "Unsupported", "Http", "Parse", "Service", "Auth", "NoAudioData", "Companion", "Lcom/openminis/app/provider/voice/VoiceProviderException$Auth;", "Lcom/openminis/app/provider/voice/VoiceProviderException$Http;", "Lcom/openminis/app/provider/voice/VoiceProviderException$NoAudioData;", "Lcom/openminis/app/provider/voice/VoiceProviderException$Parse;", "Lcom/openminis/app/provider/voice/VoiceProviderException$Service;", "Lcom/openminis/app/provider/voice/VoiceProviderException$Unsupported;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VoiceProviderException extends Exception {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ VoiceProviderException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: VoiceModels.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException$Unsupported;", "Lcom/openminis/app/provider/voice/VoiceProviderException;", "detail", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Unsupported extends VoiceProviderException {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unsupported(String detail) {
            super("Unsupported: " + detail, null);
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }

    private VoiceProviderException(String message) {
        super(message);
    }

    /* JADX INFO: compiled from: VoiceModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException$Http;", "Lcom/openminis/app/provider/voice/VoiceProviderException;", "code", "", ChatSearchUnits.BODY, "", "<init>", "(I[B)V", "getCode", "()I", "getBody", "()[B", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Http extends VoiceProviderException {
        public static final int $stable = 8;
        private final byte[] body;
        private final int code;

        public final byte[] getBody() {
            return this.body;
        }

        public final int getCode() {
            return this.code;
        }

        public Http(int code, byte[] body) {
            super(VoiceProviderException.INSTANCE.httpMessage(code, body), null);
            this.code = code;
            this.body = body;
        }
    }

    /* JADX INFO: compiled from: VoiceModels.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException$Parse;", "Lcom/openminis/app/provider/voice/VoiceProviderException;", "detail", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Parse extends VoiceProviderException {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Parse(String detail) {
            super("Parse failed: " + detail, null);
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }

    /* JADX INFO: compiled from: VoiceModels.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException$Service;", "Lcom/openminis/app/provider/voice/VoiceProviderException;", "detail", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Service extends VoiceProviderException {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Service(String detail) {
            super(detail, null);
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }

    /* JADX INFO: compiled from: VoiceModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException$Auth;", "Lcom/openminis/app/provider/voice/VoiceProviderException;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Auth extends VoiceProviderException {
        public static final int $stable = 0;

        public Auth() {
            super("Authentication failed, please check the API key", null);
        }
    }

    /* JADX INFO: compiled from: VoiceModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException$NoAudioData;", "Lcom/openminis/app/provider/voice/VoiceProviderException;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoAudioData extends VoiceProviderException {
        public static final int $stable = 0;

        public NoAudioData() {
            super("No audio data", null);
        }
    }

    /* JADX INFO: compiled from: VoiceModels.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderException$Companion;", "", "<init>", "()V", "httpMessage", "", "code", "", ChatSearchUnits.BODY, "", "serverMessage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String httpMessage(int code, byte[] body) {
            String it = serverMessage(body);
            if (it != null) {
                return "Request failed (HTTP " + code + "): " + it;
            }
            if (code == 404) {
                return "Request failed (HTTP 404) — check the provider's Base URL and model name";
            }
            return "Request failed (HTTP " + code + ")";
        }

        public final String serverMessage(byte[] body) {
            Object objM13175constructorimpl;
            String it;
            if (body != null) {
                if (!(body.length == 0)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Companion companion2 = this;
                        objM13175constructorimpl = Result.m13175constructorimpl(new String(body, Charsets.UTF_8));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    String text = (String) objM13175constructorimpl;
                    if (text == null) {
                        return null;
                    }
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        Companion companion5 = this;
                        JSONObject obj = new JSONObject(text);
                        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("error");
                        if (jSONObjectOptJSONObject != null && (it = jSONObjectOptJSONObject.optString("message")) != null) {
                            if (StringsKt.isBlank(it)) {
                                it = null;
                            }
                            if (it != null) {
                                return it;
                            }
                        }
                        String it2 = obj.optString("error");
                        Intrinsics.checkNotNull(it2);
                        if (StringsKt.isBlank(it2)) {
                            it2 = null;
                        }
                        if (it2 != null) {
                            return it2;
                        }
                        String it3 = obj.optString("message");
                        Intrinsics.checkNotNull(it3);
                        if (StringsKt.isBlank(it3)) {
                            it3 = null;
                        }
                        if (it3 != null) {
                            return it3;
                        }
                        Result.m13175constructorimpl(null);
                    } catch (Throwable th2) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    String trimmed = StringsKt.trim((CharSequence) text).toString();
                    if ((trimmed.length() > 0) && trimmed.length() < 200) {
                        return trimmed;
                    }
                    return null;
                }
            }
            return null;
        }
    }
}

package com.openminis.app.provider.voice;

import android.util.Base64;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0013R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/provider/voice/GeminiVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "supportsVoiceInput", "", "getSupportsVoiceInput", "()Z", "defaultVoiceOutputModel", "buildVoiceOutputRequest", "Lokhttp3/Request;", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "synthesize", "", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> KNOWN_VOICES = SetsKt.setOf((Object[]) new String[]{"Kore", "Puck", "Charon", "Fenrir", "Aoede", "Zephyr", "Leda", "Orus"});

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.GeminiVoiceProvider$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.GeminiVoiceProvider", f = "VoiceProviderVendors.kt", i = {0}, l = {641}, m = "synthesize", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiVoiceProvider.this.synthesize(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/voice/GeminiVoiceProvider$Companion;", "", "<init>", "()V", "KNOWN_VOICES", "", "", "geminiVoice", "requested", "sampleRate", "", "fromMime", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String geminiVoice(String requested) {
            if (requested != null) {
                String v = requested.length() > 0 ? requested : null;
                return (v != null && GeminiVoiceProvider.KNOWN_VOICES.contains(v)) ? v : "Kore";
            }
            return "Kore";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int sampleRate(String fromMime) {
            int idx = StringsKt.indexOf$default((CharSequence) fromMime, "rate=", 0, false, 6, (Object) null);
            if (idx < 0) {
                return 24000;
            }
            String $this$takeWhile$iv = fromMime.substring(idx + 5);
            Intrinsics.checkNotNullExpressionValue($this$takeWhile$iv, "substring(...)");
            int length = $this$takeWhile$iv.length();
            for (int index$iv = 0; index$iv < length; index$iv++) {
                char it = $this$takeWhile$iv.charAt(index$iv);
                if (!Character.isDigit(it)) {
                    String strSubstring = $this$takeWhile$iv.substring(0, index$iv);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    $this$takeWhile$iv = strSubstring;
                    break;
                }
            }
            Integer intOrNull = StringsKt.toIntOrNull($this$takeWhile$iv);
            if (intOrNull != null) {
                return intOrNull.intValue();
            }
            return 24000;
        }
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public boolean getSupportsVoiceInput() {
        return false;
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "gemini-2.5-flash-preview-tts";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceOutputRequest(VoiceOutputRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        String model = request.getModel();
        if (model == null) {
            model = defaultVoiceOutputModel();
        }
        String base = effectiveBaseURL();
        if (!StringsKt.contains$default((CharSequence) base, (CharSequence) "/v1beta", false, 2, (Object) null)) {
            base = StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX) + "/v1beta";
        }
        String apiKey = getApiKey();
        if (apiKey == null) {
            apiKey = "";
        }
        String url = base + "/models/" + model + ":generateContent?key=" + apiKey;
        JSONObject body = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", request.getInput()))))).put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("AUDIO")).put("speechConfig", new JSONObject().put("voiceConfig", new JSONObject().put("prebuiltVoiceConfig", new JSONObject().put("voiceName", INSTANCE.geminiVoice(request.getVoice()))))));
        Request.Builder builderUrl = new Request.Builder().url(url);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json"))).build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) throws JSONException, VoiceProviderException.Parse {
        AnonymousClass1 anonymousClass1;
        GeminiVoiceProvider geminiVoiceProvider;
        Object objExecuteRequest;
        Object objM13175constructorimpl;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray parts;
        JSONObject inline;
        Object objM13175constructorimpl2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                geminiVoiceProvider = this;
                Request requestBuildVoiceOutputRequest = geminiVoiceProvider.buildVoiceOutputRequest(request);
                anonymousClass1.L$0 = geminiVoiceProvider;
                anonymousClass1.label = 1;
                objExecuteRequest = geminiVoiceProvider.executeRequest(requestBuildVoiceOutputRequest, anonymousClass1);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                GeminiVoiceProvider geminiVoiceProvider2 = (GeminiVoiceProvider) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                geminiVoiceProvider = geminiVoiceProvider2;
                objExecuteRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] raw = (byte[]) objExecuteRequest;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(new String(raw, Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject json = (JSONObject) objM13175constructorimpl;
        if (json == null) {
            throw new VoiceProviderException.Parse("Unexpected Gemini TTS response");
        }
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("candidates");
        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null || (parts = jSONObjectOptJSONObject2.optJSONArray("parts")) == null) {
            throw new VoiceProviderException.Parse("Unexpected Gemini TTS response");
        }
        int length = parts.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject3 = parts.optJSONObject(i);
            if (jSONObjectOptJSONObject3 != null && (inline = jSONObjectOptJSONObject3.optJSONObject("inlineData")) != null) {
                String b64 = inline.optString("data");
                Intrinsics.checkNotNull(b64);
                if (!(b64.length() > 0)) {
                    b64 = null;
                }
                if (b64 == null) {
                    continue;
                } else {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Base64.decode(b64, 0));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = null;
                    }
                    byte[] pcm = (byte[]) objM13175constructorimpl2;
                    if (pcm != null) {
                        String strOptString = inline.optString("mimeType");
                        if (StringsKt.isBlank(strOptString)) {
                            strOptString = "audio/L16;rate=24000";
                        }
                        String mime = strOptString;
                        Intrinsics.checkNotNull(mime);
                        String lowerCase = mime.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "wav", false, 2, (Object) null) ? pcm : VoiceProvider.INSTANCE.wrapPcm16InWav(pcm, INSTANCE.sampleRate(mime));
                    }
                }
            }
        }
        throw new VoiceProviderException.Parse("No audio in Gemini TTS response");
    }
}

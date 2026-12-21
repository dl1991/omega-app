package com.openminis.app.provider.voice;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0010H\u0016¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/provider/voice/DeepgramVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "dgBase", "synthesize", "", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildVoiceInputRequest", "Lokhttp3/Request;", "Lcom/openminis/app/provider/voice/VoiceInputRequest;", "parseVoiceInputResponse", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "data", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepgramVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;
    private static final String DEFAULT_ASR_MODEL = "nova-2";
    private static final String DEFAULT_TTS_MODEL = "aura-asteria-en";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepgramVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    private final String dgBase() {
        String base = effectiveBaseURL();
        return !StringsKt.contains$default((CharSequence) base, (CharSequence) "/v1", false, 2, (Object) null) ? base + "/v1" : base;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) {
        String model = request.getModel();
        if (model == null) {
            model = DEFAULT_TTS_MODEL;
        } else {
            if (!(model.length() > 0)) {
                model = null;
            }
            if (model == null) {
                model = DEFAULT_TTS_MODEL;
            }
        }
        Request.Builder builderUrl = new Request.Builder().url(dgBase() + "/speak?model=" + model);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = new JSONObject().put("text", request.getInput()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builderPost = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json")));
        String apiKey = getApiKey();
        if (apiKey == null) {
            apiKey = "";
        }
        Request req = builderPost.header(HttpHeaders.AUTHORIZATION, "Token " + apiKey).build();
        return executeRequest(req, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceInputRequest(VoiceInputRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String model = request.getModel();
        if (model == null) {
            model = DEFAULT_ASR_MODEL;
        } else {
            if (!(model.length() > 0)) {
                model = null;
            }
            if (model == null) {
                model = DEFAULT_ASR_MODEL;
            }
        }
        Object qs = "model=" + model + "&smart_format=true";
        String it = request.getLanguage();
        if (it != null) {
            String it2 = it.length() > 0 ? it : null;
            if (it2 != null) {
                qs = qs + "&language=" + it2;
            }
        }
        Request.Builder builderPost = new Request.Builder().url(dgBase() + "/listen?" + qs).post(RequestBody.Companion.create$default(RequestBody.INSTANCE, request.getAudioData(), MediaType.INSTANCE.get("audio/wav"), 0, 0, 6, (Object) null));
        String apiKey = getApiKey();
        if (apiKey == null) {
            apiKey = "";
        }
        return builderPost.header(HttpHeaders.AUTHORIZATION, "Token " + apiKey).build();
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public VoiceInputResponse parseVoiceInputResponse(byte[] data, VoiceInputRequest request) throws VoiceProviderException.Parse {
        Object objM13175constructorimpl;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject3;
        String transcript;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            Result.Companion companion = Result.INSTANCE;
            DeepgramVoiceProvider deepgramVoiceProvider = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(new String(data, Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM13175constructorimpl;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("results")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("channels")) == null || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("alternatives")) == null || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (transcript = jSONObjectOptJSONObject3.optString("transcript")) == null) {
            throw new VoiceProviderException.Parse("Unexpected Deepgram ASR response");
        }
        return new VoiceInputResponse(transcript, request.getLanguage(), null, 4, null);
    }
}

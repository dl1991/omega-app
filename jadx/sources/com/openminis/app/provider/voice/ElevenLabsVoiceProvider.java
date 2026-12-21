package com.openminis.app.provider.voice;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/provider/voice/ElevenLabsVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "supportsVoiceInput", "", "getSupportsVoiceInput", "()Z", "synthesize", "", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ElevenLabsVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;
    private static final String DEFAULT_VOICE_ID = "21m00Tcm4TlvDq8ikWAM";
    private static final String MODEL_ID = "eleven_multilingual_v2";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElevenLabsVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public boolean getSupportsVoiceInput() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) throws JSONException {
        String voiceId = request.getModel();
        if (voiceId == null) {
            voiceId = request.getVoice();
            if (voiceId != null) {
                if (!(voiceId.length() > 0)) {
                    voiceId = null;
                }
            } else {
                voiceId = null;
            }
            if (voiceId == null) {
                voiceId = DEFAULT_VOICE_ID;
            }
        } else {
            if (!(voiceId.length() > 0)) {
                voiceId = null;
            }
            if (voiceId == null) {
                voiceId = request.getVoice();
                if (voiceId != null) {
                    if (!(voiceId.length() > 0)) {
                        voiceId = null;
                    }
                } else {
                    voiceId = null;
                }
                if (voiceId == null) {
                    voiceId = DEFAULT_VOICE_ID;
                }
            }
        }
        String base = effectiveBaseURL();
        if (!StringsKt.contains$default((CharSequence) base, (CharSequence) "/v1", false, 2, (Object) null)) {
            base = base + "/v1";
        }
        JSONObject body = new JSONObject().put("text", request.getInput()).put("model_id", MODEL_ID).put("voice_settings", new JSONObject().put("stability", 0.5d).put("similarity_boost", 0.75d));
        Request.Builder builderUrl = new Request.Builder().url(base + "/text-to-speech/" + voiceId);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builderPost = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json")));
        String apiKey = getApiKey();
        if (apiKey == null) {
            apiKey = "";
        }
        Request req = builderPost.header("xi-api-key", apiKey).header(HttpHeaders.ACCEPT, "audio/mpeg").build();
        return executeRequest(req, continuation);
    }
}

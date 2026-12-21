package com.openminis.app.provider.voice;

import android.util.Base64;
import com.openminis.app.ui.chat.LargeContentGuardKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0002R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/provider/voice/MiniMaxVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "supportsVoiceInput", "", "getSupportsVoiceInput", "()Z", "effectiveBaseURL", "voiceOutputEndpointPath", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "buildVoiceOutputRequest", "Lokhttp3/Request;", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "synthesize", "", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeHex", "s", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MiniMaxVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.MiniMaxVoiceProvider$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.MiniMaxVoiceProvider", f = "VoiceProviderVendors.kt", i = {0}, l = {221}, m = "synthesize", n = {"this"}, s = {"L$0"})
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
            return MiniMaxVoiceProvider.this.synthesize(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniMaxVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public boolean getSupportsVoiceInput() {
        return false;
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String effectiveBaseURL() {
        String base = StringsKt.trimEnd(super.effectiveBaseURL(), IOUtils.DIR_SEPARATOR_UNIX);
        for (String suffix : CollectionsKt.listOf((Object[]) new String[]{"/v1", "/anthropic"})) {
            if (StringsKt.endsWith$default(base, suffix, false, 2, (Object) null)) {
                base = StringsKt.dropLast(base, suffix.length());
            }
        }
        return StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX);
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String voiceOutputEndpointPath() {
        return "/v1/t2a_v2";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "speech-2.8-hd";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputVoice() {
        return "female-shaonv";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceOutputRequest(VoiceOutputRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        String url = composedUrlString(voiceOutputEndpointPath());
        Float speed = request.getSpeed();
        int speedInt = (int) ((speed != null ? speed.floatValue() : 1.0f) * 100);
        String requestedVoice = Intrinsics.areEqual(request.getVoice(), request.getModel()) ? null : request.getVoice();
        JSONObject $this$buildVoiceOutputRequest_u24lambda_u240 = new JSONObject();
        String model = request.getModel();
        if (model == null) {
            model = defaultVoiceOutputModel();
        }
        $this$buildVoiceOutputRequest_u24lambda_u240.put("model", model);
        $this$buildVoiceOutputRequest_u24lambda_u240.put("text", request.getInput());
        $this$buildVoiceOutputRequest_u24lambda_u240.put("stream", false);
        $this$buildVoiceOutputRequest_u24lambda_u240.put("voice_setting", new JSONObject().put("voice_id", requestedVoice == null ? defaultVoiceOutputVoice() : requestedVoice).put("speed", speedInt).put("vol", 100).put("pitch", 0));
        $this$buildVoiceOutputRequest_u24lambda_u240.put("audio_setting", new JSONObject().put("sample_rate", LargeContentGuardKt.LARGE_MESSAGE_THRESHOLD_CHARS).put("bitrate", 128000).put("format", request.getResponseFormat().getWireValue()));
        Request.Builder builderUrl = new Request.Builder().url(url);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = $this$buildVoiceOutputRequest_u24lambda_u240.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builder = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json")));
        applyVoiceAuth(builder);
        return builder.build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) throws JSONException, VoiceProviderException.Parse {
        AnonymousClass1 anonymousClass1;
        MiniMaxVoiceProvider miniMaxVoiceProvider;
        Object objExecuteRequest;
        Object objM13175constructorimpl;
        JSONObject jSONObjectOptJSONObject;
        String b64;
        Object objM13175constructorimpl2;
        JSONObject jSONObjectOptJSONObject2;
        String it;
        Object objM13175constructorimpl3;
        JSONObject base;
        int code;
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
                miniMaxVoiceProvider = this;
                Request requestBuildVoiceOutputRequest = miniMaxVoiceProvider.buildVoiceOutputRequest(request);
                anonymousClass1.L$0 = miniMaxVoiceProvider;
                anonymousClass1.label = 1;
                objExecuteRequest = miniMaxVoiceProvider.executeRequest(requestBuildVoiceOutputRequest, anonymousClass1);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                MiniMaxVoiceProvider miniMaxVoiceProvider2 = (MiniMaxVoiceProvider) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                miniMaxVoiceProvider = miniMaxVoiceProvider2;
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
        if (json != null && (base = json.optJSONObject("base_resp")) != null && (code = base.optInt("status_code", 0)) != 0) {
            String strOptString = base.optString("status_msg");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = "unknown error";
            }
            String msg = strOptString;
            throw new VoiceProviderException.Parse("MiniMax TTS error [" + code + "]: " + msg);
        }
        if (json != null && (jSONObjectOptJSONObject2 = json.optJSONObject("data")) != null && (it = jSONObjectOptJSONObject2.optString("audio")) != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                String enc = it;
                byte[] it2 = miniMaxVoiceProvider.decodeHex(enc);
                if (it2 != null) {
                    return it2;
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(Base64.decode(enc, 0));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                byte[] it3 = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl3) ? null : objM13175constructorimpl3);
                if (it3 != null) {
                    return it3;
                }
                throw new VoiceProviderException.Parse("MiniMax TTS: data.audio is neither hex nor base64");
            }
        }
        if (json != null && (jSONObjectOptJSONObject = json.optJSONObject("audio")) != null && (b64 = jSONObjectOptJSONObject.optString("audio")) != null) {
            if (!(b64.length() > 0)) {
                b64 = null;
            }
            if (b64 != null) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Base64.decode(b64, 0));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                byte[] bArr = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
                if (bArr != null) {
                    return bArr;
                }
                throw new VoiceProviderException.Parse("Unexpected MiniMax TTS response format");
            }
        }
        throw new VoiceProviderException.Parse("Unexpected MiniMax TTS response format");
    }

    private final byte[] decodeHex(String s) {
        if (s.length() % 2 == 0) {
            if (!(s.length() == 0)) {
                byte[] out = new byte[s.length() / 2];
                int length = out.length;
                for (int i = 0; i < length; i++) {
                    int hi = Character.digit(s.charAt(i * 2), 16);
                    int lo = Character.digit(s.charAt((i * 2) + 1), 16);
                    if (hi < 0 || lo < 0) {
                        return null;
                    }
                    out[i] = (byte) ((hi << 4) | lo);
                }
                return out;
            }
        }
        return null;
    }
}

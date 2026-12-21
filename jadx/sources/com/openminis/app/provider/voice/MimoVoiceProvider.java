package com.openminis.app.provider.voice;

import android.util.Base64;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.DebugKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/provider/voice/MimoVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "defaultVoiceInputModel", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "transcribe", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "request", "Lcom/openminis/app/provider/voice/VoiceInputRequest;", "(Lcom/openminis/app/provider/voice/VoiceInputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesize", "", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MimoVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;
    private static final String TAG = "MimoVoice";
    private static final Set<String> API_MODELS = SetsKt.setOf((Object[]) new String[]{"mimo-v2.5-tts", "mimo-v2.5-tts-voicedesign", "mimo-v2.5-tts-voiceclone"});

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.MimoVoiceProvider$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.MimoVoiceProvider", f = "VoiceProviderVendors.kt", i = {0}, l = {875}, m = "synthesize", n = {"this"}, s = {"L$0"})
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
            return MimoVoiceProvider.this.synthesize(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.MimoVoiceProvider$transcribe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.MimoVoiceProvider", f = "VoiceProviderVendors.kt", i = {0}, l = {831}, m = "transcribe", n = {"this"}, s = {"L$0"})
    static final class C16721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16721(Continuation<? super C16721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MimoVoiceProvider.this.transcribe(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimoVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceInputModel() {
        return "mimo-v2.5-asr";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "mimo-v2.5-tts";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputVoice() {
        return "mimo_default";
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0192  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object transcribe(VoiceInputRequest request, Continuation<? super VoiceInputResponse> continuation) throws JSONException, VoiceProviderException.Parse {
        C16721 c16721;
        Object objExecuteRequest;
        MimoVoiceProvider mimoVoiceProvider;
        Object objM13175constructorimpl;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String text;
        Double seconds;
        if (continuation instanceof C16721) {
            c16721 = (C16721) continuation;
            if ((c16721.label & Integer.MIN_VALUE) != 0) {
                c16721.label -= Integer.MIN_VALUE;
            } else {
                c16721 = new C16721(continuation);
            }
        } else {
            c16721 = new C16721(continuation);
        }
        C16721 c16722 = c16721;
        Object $result = c16722.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16722.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String url = composedUrlString("/v1/chat/completions");
                String audioBase64 = Base64.encodeToString(request.getAudioData(), 2);
                String lang = VoiceProvider.INSTANCE.iso6391(request.getLanguage());
                if (lang == null) {
                    lang = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                }
                JSONObject $this$transcribe_u24lambda_u240 = new JSONObject();
                String model = request.getModel();
                if (model == null) {
                    model = defaultVoiceInputModel();
                }
                $this$transcribe_u24lambda_u240.put("model", model);
                $this$transcribe_u24lambda_u240.put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", new JSONArray().put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_audio").put("input_audio", new JSONObject().put("data", audioBase64).put("format", "wav"))))));
                $this$transcribe_u24lambda_u240.put("asr_options", new JSONObject().put("language", lang));
                Request.Builder builderUrl = new Request.Builder().url(url);
                RequestBody.Companion companion = RequestBody.INSTANCE;
                String string = $this$transcribe_u24lambda_u240.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Request.Builder builder = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json")));
                applyVoiceAuth(builder);
                Request requestBuild = builder.build();
                c16722.L$0 = this;
                c16722.label = 1;
                objExecuteRequest = executeRequest(requestBuild, c16722);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mimoVoiceProvider = this;
                break;
            case 1:
                mimoVoiceProvider = (MimoVoiceProvider) c16722.L$0;
                ResultKt.throwOnFailure($result);
                objExecuteRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] data = (byte[]) objExecuteRequest;
        try {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(new String(data, Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject json = (JSONObject) objM13175constructorimpl;
        if (json == null || (jSONArrayOptJSONArray = json.optJSONArray("choices")) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) == null || (text = jSONObjectOptJSONObject2.optString("content")) == null) {
            throw new VoiceProviderException.Parse("Unexpected MiMo ASR response format");
        }
        JSONObject json2 = json.optJSONObject("usage");
        if (json2 != null) {
            Double dBoxDouble = Boxing.boxDouble(json2.optDouble("seconds"));
            double it = dBoxDouble.doubleValue();
            if (Double.isNaN(it)) {
                seconds = null;
            } else {
                seconds = dBoxDouble;
            }
        } else {
            seconds = null;
        }
        return new VoiceInputResponse(text, null, seconds, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) throws JSONException, VoiceProviderException.Parse {
        AnonymousClass1 anonymousClass1;
        MimoVoiceProvider mimoVoiceProvider;
        String apiModel;
        boolean z;
        Object objExecuteRequest;
        Object objM13175constructorimpl;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String b64;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mimoVoiceProvider = this;
                String url = mimoVoiceProvider.composedUrlString("/v1/chat/completions");
                String rawModel = request.getModel();
                if (rawModel == null) {
                    rawModel = mimoVoiceProvider.defaultVoiceOutputModel();
                }
                if (API_MODELS.contains(rawModel)) {
                    apiModel = request.getVoice();
                } else {
                    String str = rawModel;
                    rawModel = "mimo-v2.5-tts";
                    apiModel = str;
                }
                JSONObject audioParams = new JSONObject().put("format", "wav");
                if (!Intrinsics.areEqual(rawModel, "mimo-v2.5-tts-voicedesign") && apiModel != null) {
                    audioParams.put(VoiceCorrectionDb.SOURCE_VOICE, apiModel);
                }
                JSONObject $this$synthesize_u24lambda_u243 = new JSONObject();
                $this$synthesize_u24lambda_u243.put("model", rawModel);
                $this$synthesize_u24lambda_u243.put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "")).put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "assistant").put("content", request.getInput())));
                $this$synthesize_u24lambda_u243.put("audio", audioParams);
                Request.Builder builderUrl = new Request.Builder().url(url);
                RequestBody.Companion companion = RequestBody.INSTANCE;
                String string = $this$synthesize_u24lambda_u243.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Request.Builder builder = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json")));
                mimoVoiceProvider.applyVoiceAuth(builder);
                Request requestBuild = builder.build();
                anonymousClass2.L$0 = mimoVoiceProvider;
                z = true;
                anonymousClass2.label = 1;
                objExecuteRequest = mimoVoiceProvider.executeRequest(requestBuild, anonymousClass2);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                MimoVoiceProvider mimoVoiceProvider2 = (MimoVoiceProvider) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                mimoVoiceProvider = mimoVoiceProvider2;
                objExecuteRequest = $result;
                z = true;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] data = (byte[]) objExecuteRequest;
        try {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(new String(data, Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM13175constructorimpl;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("choices")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("audio")) != null && (b64 = jSONObjectOptJSONObject3.optString("data")) != null) {
            if (b64.length() <= 0) {
                z = false;
            }
            if (!z) {
                b64 = null;
            }
            if (b64 != null) {
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Base64.decode(b64, 0));
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                byte[] bArr = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
                if (bArr != null) {
                    return bArr;
                }
                throw new VoiceProviderException.Parse("Unexpected MiMo TTS response format");
            }
        }
        throw new VoiceProviderException.Parse("Unexpected MiMo TTS response format");
    }
}

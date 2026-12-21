package com.openminis.app.provider.voice;

import android.util.Base64;
import android.util.Log;
import com.mibot.settings.FeatureFlags;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0018H\u0016¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/provider/voice/DoubaoVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "applyVoiceAuth", "", "builder", "Lokhttp3/Request$Builder;", "voiceOutputEndpointPath", "defaultVoiceInputModel", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "buildVoiceOutputRequest", "Lokhttp3/Request;", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "synthesize", "", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voiceInputEndpointPath", "buildVoiceInputRequest", "Lcom/openminis/app/provider/voice/VoiceInputRequest;", "transcribe", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "(Lcom/openminis/app/provider/voice/VoiceInputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseVoiceInputResponse", "data", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubaoVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.DoubaoVoiceProvider$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.DoubaoVoiceProvider", f = "VoiceProviderVendors.kt", i = {0}, l = {312}, m = "synthesize", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoubaoVoiceProvider.this.synthesize(null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubaoVoiceProvider(String providerId, String apiKey) {
        super(providerId, "https://openspeech.bytedance.com", apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public void applyVoiceAuth(Request.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        String key = getApiKey();
        if (key != null) {
            if (!(key.length() > 0)) {
                key = null;
            }
            if (key == null) {
                return;
            }
            builder.header("X-Api-Key", key);
        }
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String voiceOutputEndpointPath() {
        return "/api/v3/tts/unidirectional";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceInputModel() {
        return "bigmodel";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "zh_female_cancan_uranus_bigtts";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputVoice() {
        return "zh_female_cancan_uranus_bigtts";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceOutputRequest(VoiceOutputRequest request) throws JSONException {
        String resourceId;
        Intrinsics.checkNotNullParameter(request, "request");
        String url = composedUrlString(voiceOutputEndpointPath());
        String raw = request.getModel();
        if (raw == null && (raw = request.getVoice()) == null) {
            raw = defaultVoiceOutputVoice();
        }
        String speaker = StringsKt.startsWith$default(raw, "seed-tts-", false, 2, (Object) null) ? defaultVoiceOutputVoice() : raw;
        if (StringsKt.contains$default(speaker, "_uranus_", false, 2, (Object) null) || StringsKt.startsWith$default(speaker, "saturn_", false, 2, (Object) null)) {
            resourceId = "seed-tts-2.0";
        } else {
            resourceId = "seed-tts-1.0";
        }
        JSONObject body = new JSONObject().put("req_params", new JSONObject().put("text", request.getInput()).put("speaker", speaker).put("audio_params", new JSONObject().put("format", request.getResponseFormat() == VoiceOutputFormat.WAV ? "wav" : "mp3").put("sample_rate", 24000)));
        Request.Builder builderUrl = new Request.Builder().url(url);
        RequestBody.Companion companion = RequestBody.Companion;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builder = builderUrl.post(companion.create(string, MediaType.Companion.get("application/json"))).header("X-Api-Resource-Id", resourceId).header("Connection", "keep-alive");
        applyVoiceAuth(builder);
        return builder.build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) throws JSONException, VoiceProviderException.Parse {
        AnonymousClass1 anonymousClass1;
        DoubaoVoiceProvider doubaoVoiceProvider;
        Object objExecuteRequest;
        Object obj;
        Object obj2;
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
                doubaoVoiceProvider = this;
                Request requestBuildVoiceOutputRequest = doubaoVoiceProvider.buildVoiceOutputRequest(request);
                anonymousClass1.L$0 = doubaoVoiceProvider;
                anonymousClass1.label = 1;
                objExecuteRequest = doubaoVoiceProvider.executeRequest(requestBuildVoiceOutputRequest, anonymousClass1);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                DoubaoVoiceProvider doubaoVoiceProvider2 = (DoubaoVoiceProvider) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                doubaoVoiceProvider = doubaoVoiceProvider2;
                objExecuteRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] raw = (byte[]) objExecuteRequest;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (String line : StringsKt.split$default(new String(raw, Charsets.UTF_8), new char[]{'\n'}, false, 0, 6, (Object) null)) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(new JSONObject(line));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject frame = (JSONObject) obj;
            if (frame != null && frame.optInt("code", -1) == 0) {
                String it = frame.optString("data");
                Intrinsics.checkNotNull(it);
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it != null) {
                    String b64 = it;
                    try {
                        Result.Companion companion3 = Result.Companion;
                        obj2 = Result.constructor-impl(Base64.decode(b64, 0));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    byte[] chunk = (byte[]) (Result.isFailure-impl(obj2) ? null : obj2);
                    if (chunk != null) {
                        out.write(chunk);
                    }
                }
            }
        }
        byte[] audio = out.toByteArray();
        Intrinsics.checkNotNull(audio);
        if (audio.length == 0) {
            String preview = new String(ArraysKt.copyOfRange(raw, 0, Math.min(raw.length, FeatureFlags.MAX_TASK_STEP_LIMIT)), Charsets.UTF_8);
            throw new VoiceProviderException.Parse("Doubao v3 TTS: no audio frames in response. Raw: " + preview);
        }
        return audio;
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String voiceInputEndpointPath() {
        return "/api/v3/auc/bigmodel/recognize/flash";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceInputRequest(VoiceInputRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Request.Builder builderUrl = new Request.Builder().url(composedUrlString(voiceInputEndpointPath()));
        RequestBody.Companion companion = RequestBody.Companion;
        String string = CloudAsrProtocols.INSTANCE.doubaoBody(request.getAudioData()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builderHeader = builderUrl.post(companion.create(string, MediaType.Companion.get("application/json"))).header("X-Api-Resource-Id", CloudAsrProtocols.INSTANCE.doubaoResource(request.getModel()));
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Request.Builder builder = builderHeader.header("X-Api-Request-Id", string2).header("X-Api-Sequence", "-1");
        applyVoiceAuth(builder);
        return builder.build();
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object transcribe(VoiceInputRequest request, Continuation<? super VoiceInputResponse> continuation) {
        Request req = buildVoiceInputRequest(request);
        String strHeader = req.header("X-Api-Resource-Id");
        if (strHeader == null) {
            strHeader = "";
        }
        String resource = strHeader;
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(req, request, resource, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.DoubaoVoiceProvider$transcribe$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.DoubaoVoiceProvider$transcribe$2", f = "VoiceProviderVendors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VoiceInputResponse>, Object> {
        final /* synthetic */ Request $req;
        final /* synthetic */ VoiceInputRequest $request;
        final /* synthetic */ String $resource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, VoiceInputRequest voiceInputRequest, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$req = request;
            this.$request = voiceInputRequest;
            this.$resource = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DoubaoVoiceProvider.this.new AnonymousClass2(this.$req, this.$request, this.$resource, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VoiceInputResponse> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            byte[] body;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Response response = (Closeable) DoubaoVoiceProvider.this.getHttpClient().newCall(this.$req).execute();
                    VoiceInputRequest voiceInputRequest = this.$request;
                    String str = this.$resource;
                    DoubaoVoiceProvider doubaoVoiceProvider = DoubaoVoiceProvider.this;
                    try {
                        Response response2 = response;
                        String status = Response.header$default(response2, "X-Api-Status-Code", (String) null, 2, (Object) null);
                        String message = Response.header$default(response2, "X-Api-Message", (String) null, 2, (Object) null);
                        ResponseBody responseBodyBody = response2.body();
                        if (responseBodyBody == null || (body = responseBodyBody.bytes()) == null) {
                            body = new byte[0];
                        }
                        if (Intrinsics.areEqual(status, "20000003")) {
                            VoiceInputResponse voiceInputResponse = new VoiceInputResponse("", voiceInputRequest.getLanguage(), null, 4, null);
                            CloseableKt.closeFinally(response, (Throwable) null);
                            return voiceInputResponse;
                        }
                        if (response2.isSuccessful() && (status == null || Intrinsics.areEqual(status, "20000000"))) {
                            VoiceInputResponse voiceInputResponse2 = doubaoVoiceProvider.parseVoiceInputResponse(body, voiceInputRequest);
                            CloseableKt.closeFinally(response, (Throwable) null);
                            return voiceInputResponse2;
                        }
                        Log.e("DoubaoASR", "flash failed: HTTP " + response2.code() + " status=" + status + " message=" + message);
                        if (response2.code() != 401 && !Intrinsics.areEqual(status, "45000010")) {
                            throw new VoiceProviderException.Service(CloudAsrProtocols.INSTANCE.doubaoFailure(status, message, response2.code(), str));
                        }
                        throw new VoiceProviderException.Auth();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(response, th);
                            throw th2;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public VoiceInputResponse parseVoiceInputResponse(byte[] data, VoiceInputRequest request) throws VoiceProviderException.Parse {
        Object obj;
        JSONObject jSONObjectOptJSONObject;
        String text;
        Double durationMs;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            Result.Companion companion = Result.Companion;
            DoubaoVoiceProvider doubaoVoiceProvider = this;
            obj = Result.constructor-impl(new JSONObject(new String(data, Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject json = (JSONObject) obj;
        if (json == null || (jSONObjectOptJSONObject = json.optJSONObject("result")) == null || (text = jSONObjectOptJSONObject.optString("text")) == null) {
            throw new VoiceProviderException.Parse("Unexpected Doubao v3 ASR response format");
        }
        JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("audio_info");
        if (jSONObjectOptJSONObject2 != null) {
            durationMs = Double.valueOf(jSONObjectOptJSONObject2.optDouble("duration"));
            double it = durationMs.doubleValue();
            if (Double.isNaN(it)) {
                durationMs = null;
            }
        } else {
            durationMs = null;
        }
        return new VoiceInputResponse(text, request.getLanguage(), durationMs != null ? Double.valueOf(durationMs.doubleValue() / ((double) 1000)) : null);
    }
}

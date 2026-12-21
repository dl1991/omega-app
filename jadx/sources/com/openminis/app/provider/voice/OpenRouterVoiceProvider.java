package com.openminis.app.provider.voice;

import android.util.Base64;
import android.util.Log;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.VoiceModality;
import com.openminis.app.data.model.VoiceModalityKt;
import com.openminis.app.data.model.VoiceRole;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
import okio.BufferedSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001d¨\u0006 "}, d2 = {"Lcom/openminis/app/provider/voice/OpenRouterVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isAuthFailure", "", "code", "", "body", "", "applyVoiceAuth", "", "builder", "Lokhttp3/Request$Builder;", "usesChatBasedASR", "model", "Lcom/openminis/app/data/model/LLMModel;", "resolvedVoice", "requested", "modelId", "buildVoiceOutputRequest", "Lokhttp3/Request;", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "synthesize", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TtsRoute", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenRouterVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;
    private static final int PCM_SAMPLE_RATE = 24000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> KNOWN_VOICES = SetsKt.setOf(new String[]{"alloy", "echo", "fable", "onyx", "nova", "shimmer", "coral", "verse", "ballad", "ash", "sage", "marin", "cedar"});
    private static final List<String> AUTH_FAILURE_PHRASES = CollectionsKt.listOf(new String[]{"user not found", "no auth credentials", "invalid api key", "invalid_api_key"});

    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TtsRoute.values().length];
            try {
                iArr[TtsRoute.SPEECH_ENDPOINT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TtsRoute.UNSUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TtsRoute.CHAT_AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.OpenRouterVoiceProvider$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.OpenRouterVoiceProvider", f = "VoiceProviderVendors.kt", i = {1, 1, 1}, l = {1113, 1150}, m = "synthesize", n = {"modelId", "pcm", "transcript"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenRouterVoiceProvider.this.synthesize(null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenRouterVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/voice/OpenRouterVoiceProvider$TtsRoute;", "", "<init>", "(Ljava/lang/String;I)V", "SPEECH_ENDPOINT", "CHAT_AUDIO", "UNSUPPORTED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum TtsRoute {
        SPEECH_ENDPOINT,
        CHAT_AUDIO,
        UNSUPPORTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<TtsRoute> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\bJ\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/provider/voice/OpenRouterVoiceProvider$Companion;", "", "<init>", "()V", "PCM_SAMPLE_RATE", "", "KNOWN_VOICES", "", "", "AUTH_FAILURE_PHRASES", "", "isDedicatedTranscriptionModel", "", "modelId", "looksLikeChatAudio", "ttsRoute", "Lcom/openminis/app/provider/voice/OpenRouterVoiceProvider$TtsRoute;", "model", "Lcom/openminis/app/data/model/LLMModel;", "routesAsrThroughChat", "speechVoice", "requested", "isAuthFailureBody", "code", "body", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isDedicatedTranscriptionModel(String modelId) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String id = modelId.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
            return StringsKt.contains$default(id, "whisper", false, 2, (Object) null) || StringsKt.contains$default(id, "transcribe", false, 2, (Object) null) || StringsKt.contains$default(id, "deepgram/", false, 2, (Object) null);
        }

        private final boolean looksLikeChatAudio(String modelId) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String id = modelId.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
            if (StringsKt.contains$default(id, "audio", false, 2, (Object) null)) {
                return StringsKt.contains$default(id, "gpt", false, 2, (Object) null) || StringsKt.contains$default(id, "openai", false, 2, (Object) null);
            }
            return false;
        }

        public final TtsRoute ttsRoute(String modelId, LLMModel model) {
            String displayName;
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            if (VoiceRole.INSTANCE.getOPENROUTER_CHAT_AUDIO_MODELS().contains(modelId)) {
                return TtsRoute.CHAT_AUDIO;
            }
            String voiceRole = model != null ? model.getVoiceRole() : null;
            if (Intrinsics.areEqual(voiceRole, "tts")) {
                return TtsRoute.SPEECH_ENDPOINT;
            }
            if (voiceRole != null) {
                return TtsRoute.UNSUPPORTED;
            }
            if (looksLikeChatAudio(modelId)) {
                return TtsRoute.CHAT_AUDIO;
            }
            boolean declaresAudioOut = false;
            if (model != null && VoiceModalityKt.getHasAudioOutput(model)) {
                declaresAudioOut = true;
            }
            VoiceModality voiceModality = VoiceModality.INSTANCE;
            if (model == null || (displayName = model.getDisplayName()) == null) {
                displayName = modelId;
            }
            Pair pairInferDedicatedVoiceModality = voiceModality.inferDedicatedVoiceModality(modelId, displayName);
            boolean nameSaysTts = Intrinsics.areEqual(pairInferDedicatedVoiceModality != null ? (List) pairInferDedicatedVoiceModality.getSecond() : null, CollectionsKt.listOf("audio"));
            return (declaresAudioOut || nameSaysTts) ? TtsRoute.SPEECH_ENDPOINT : TtsRoute.UNSUPPORTED;
        }

        public final boolean routesAsrThroughChat(LLMModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            if (VoiceRole.INSTANCE.getOPENROUTER_CHAT_AUDIO_MODELS().contains(model.getId())) {
                return true;
            }
            String it = model.getVoiceRole();
            if (it != null) {
                return true ^ Intrinsics.areEqual(it, "stt");
            }
            return !isDedicatedTranscriptionModel(model.getId());
        }

        public final String speechVoice(String requested, String modelId) {
            String it;
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            if (requested == null || (it = StringsKt.trim(requested).toString()) == null) {
                return null;
            }
            if ((it.length() > 0) && !Intrinsics.areEqual(it, modelId)) {
                return it;
            }
            return null;
        }

        public final boolean isAuthFailureBody(int code, byte[] body) {
            if ((code == 401 || code == 403) && body != null) {
                String str = new String(body, Charsets.UTF_8);
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String text = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
                if (text != null) {
                    Iterable $this$any$iv = OpenRouterVoiceProvider.AUTH_FAILURE_PHRASES;
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        return false;
                    }
                    for (Object element$iv : $this$any$iv) {
                        String it = (String) element$iv;
                        if (StringsKt.contains$default(text, it, false, 2, (Object) null)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            return false;
        }
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public boolean isAuthFailure(int code, byte[] body) {
        return INSTANCE.isAuthFailureBody(code, body);
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public void applyVoiceAuth(Request.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        super.applyVoiceAuth(builder);
        builder.header("HTTP-Referer", "https://github.com/OpenMinis/OpenMinis");
        builder.header("X-Title", "OmegaBot");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public boolean usesChatBasedASR(LLMModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return INSTANCE.routesAsrThroughChat(model);
    }

    private final String resolvedVoice(String requested, String modelId) {
        if (requested != null) {
            String want = requested.length() > 0 ? requested : null;
            if (want != null) {
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowered = want.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowered, "toLowerCase(...)");
                if (KNOWN_VOICES.contains(lowered)) {
                    return lowered;
                }
                Log.i("VoiceProvider", "OpenRouter chat-audio: ignoring non-voice '" + want + "' for " + modelId + ", using " + defaultVoiceOutputVoice());
                return defaultVoiceOutputVoice();
            }
        }
        return defaultVoiceOutputVoice();
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceOutputRequest(VoiceOutputRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        String modelId = request.getModel();
        if (modelId == null) {
            modelId = defaultVoiceOutputModel();
        }
        JSONObject body = new JSONObject();
        body.put("model", modelId);
        body.put("input", request.getInput());
        String it = INSTANCE.speechVoice(request.getVoice(), modelId);
        if (it != null) {
            body.put("voice", it);
        }
        body.put("response_format", request.getResponseFormat().getWireValue());
        Float speed = request.getSpeed();
        if (speed != null) {
            body.put("speed", speed.floatValue());
        }
        Request.Builder builderUrl = new Request.Builder().url(composedUrlString(voiceOutputEndpointPath()));
        RequestBody.Companion companion = RequestBody.Companion;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builder = builderUrl.post(companion.create(string, MediaType.Companion.get("application/json")));
        applyVoiceAuth(builder);
        return builder.build();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) throws JSONException, NoWhenBranchMatchedException, VoiceProviderException.Parse, VoiceProviderException.Unsupported {
        AnonymousClass1 anonymousClass1;
        String modelId;
        ByteArrayOutputStream pcm;
        StringBuilder transcript;
        String str;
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
                String model = request.getModel();
                if (model == null) {
                    model = defaultVoiceOutputModel();
                }
                String modelId2 = model;
                switch (WhenMappings.$EnumSwitchMapping$0[INSTANCE.ttsRoute(modelId2, request.getResolvedModel()).ordinal()]) {
                    case 1:
                        Request requestBuildVoiceOutputRequest = buildVoiceOutputRequest(request);
                        anonymousClass1.label = 1;
                        Object objExecuteRequest = executeRequest(requestBuildVoiceOutputRequest, anonymousClass1);
                        if (objExecuteRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objExecuteRequest;
                    case 2:
                        LLMModel resolvedModel = request.getResolvedModel();
                        Log.w("VoiceProvider", "OpenRouter TTS: " + modelId2 + " is not a speech model (voiceRole=" + (resolvedModel != null ? resolvedModel.getVoiceRole() : null) + ")");
                        throw new VoiceProviderException.Unsupported(modelId2 + " does not support speech synthesis on OpenRouter. Pick a text-to-speech model.");
                    case 3:
                        String url = composedUrlString("/v1/chat/completions");
                        JSONObject $this$synthesize_u24lambda_u244 = new JSONObject();
                        $this$synthesize_u24lambda_u244.put("model", modelId2);
                        $this$synthesize_u24lambda_u244.put("modalities", new JSONArray().put("text").put("audio"));
                        $this$synthesize_u24lambda_u244.put("audio", new JSONObject().put("voice", resolvedVoice(request.getVoice(), modelId2)).put("format", "pcm16"));
                        $this$synthesize_u24lambda_u244.put("stream", true);
                        $this$synthesize_u24lambda_u244.put("messages", new JSONArray().put(new JSONObject().put("role", MainScreenWatch.KEY_USER).put("content", request.getInput())));
                        Request.Builder builderUrl = new Request.Builder().url(url);
                        RequestBody.Companion companion = RequestBody.Companion;
                        String string = $this$synthesize_u24lambda_u244.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Request.Builder builder = builderUrl.post(companion.create(string, MediaType.Companion.get("application/json")));
                        applyVoiceAuth(builder);
                        ByteArrayOutputStream pcm2 = new ByteArrayOutputStream();
                        StringBuilder transcript2 = new StringBuilder();
                        CoroutineContext io = Dispatchers.getIO();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(builder, pcm2, transcript2, null);
                        anonymousClass1.L$0 = modelId2;
                        anonymousClass1.L$1 = pcm2;
                        anonymousClass1.L$2 = transcript2;
                        anonymousClass1.label = 2;
                        if (BuildersKt.withContext(io, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        modelId = modelId2;
                        pcm = pcm2;
                        transcript = transcript2;
                        break;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                transcript = (StringBuilder) anonymousClass1.L$2;
                pcm = (ByteArrayOutputStream) anonymousClass1.L$1;
                modelId = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] pcmBytes = pcm.toByteArray();
        Intrinsics.checkNotNull(pcmBytes);
        if (pcmBytes.length == 0) {
            if (transcript.length() == 0) {
                str = "";
            } else {
                str = " (transcript: " + ((Object) StringsKt.take(transcript, 80)) + ")";
            }
            throw new VoiceProviderException.Parse("OpenRouter returned no audio data for " + modelId + str);
        }
        Log.i("VoiceProvider", "OpenRouter chat-audio ok model=" + modelId + " pcmBytes=" + pcmBytes.length + " transcriptChars=" + transcript.length());
        return VoiceProvider.INSTANCE.wrapPcm16InWav(pcmBytes, PCM_SAMPLE_RATE);
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.OpenRouterVoiceProvider$synthesize$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.OpenRouterVoiceProvider$synthesize$2", f = "VoiceProviderVendors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Request.Builder $builder;
        final /* synthetic */ ByteArrayOutputStream $pcm;
        final /* synthetic */ StringBuilder $transcript;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request.Builder builder, ByteArrayOutputStream byteArrayOutputStream, StringBuilder sb, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$builder = builder;
            this.$pcm = byteArrayOutputStream;
            this.$transcript = sb;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = OpenRouterVoiceProvider.this.new AnonymousClass2(this.$builder, this.$pcm, this.$transcript, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            BufferedSource source;
            Object obj2;
            JSONArray choices;
            JSONObject jSONObjectOptJSONObject;
            JSONObject audio;
            Object obj3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Response response = (Closeable) OpenRouterVoiceProvider.this.getHttpClient().newCall(this.$builder.build()).execute();
                    OpenRouterVoiceProvider openRouterVoiceProvider = OpenRouterVoiceProvider.this;
                    ByteArrayOutputStream byteArrayOutputStream = this.$pcm;
                    StringBuilder sb = this.$transcript;
                    try {
                        Response response2 = response;
                        if (!response2.isSuccessful()) {
                            ResponseBody responseBodyBody = response2.body();
                            byte[] errBody = responseBodyBody != null ? responseBodyBody.bytes() : null;
                            if (openRouterVoiceProvider.isAuthFailure(response2.code(), errBody)) {
                                Log.e("VoiceProvider", "OpenRouter voice auth failed: HTTP " + response2.code());
                                throw new VoiceProviderException.Auth();
                            }
                            int iCode = response2.code();
                            String str = errBody != null ? new String(errBody, Charsets.UTF_8) : null;
                            if (str == null) {
                                str = "";
                            }
                            Log.e("VoiceProvider", "OpenRouter chat-audio failed: HTTP " + iCode + " body=" + str);
                            throw new VoiceProviderException.Http(response2.code(), errBody);
                        }
                        ResponseBody responseBodyBody2 = response2.body();
                        if (responseBodyBody2 == null || (source = responseBodyBody2.source()) == null) {
                            throw new VoiceProviderException.Parse("OpenRouter returned an empty body");
                        }
                        while (true) {
                            String line = source.readUtf8Line();
                            if (line != null) {
                                if (StringsKt.startsWith$default(line, "data:", false, 2, (Object) null)) {
                                    String payload = StringsKt.trim(StringsKt.removePrefix(line, "data:")).toString();
                                    if (!Intrinsics.areEqual(payload, "[DONE]")) {
                                        try {
                                            Result.Companion companion = Result.Companion;
                                            obj2 = Result.constructor-impl(new JSONObject(payload));
                                        } catch (Throwable th) {
                                            Result.Companion companion2 = Result.Companion;
                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isFailure-impl(obj2)) {
                                            obj2 = null;
                                        }
                                        JSONObject obj4 = (JSONObject) obj2;
                                        if (obj4 != null && (choices = obj4.optJSONArray("choices")) != null) {
                                            int length = choices.length();
                                            for (int i = 0; i < length; i++) {
                                                JSONObject jSONObjectOptJSONObject2 = choices.optJSONObject(i);
                                                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("delta")) != null && (audio = jSONObjectOptJSONObject.optJSONObject("audio")) != null) {
                                                    String b64 = audio.optString("data");
                                                    Intrinsics.checkNotNull(b64);
                                                    boolean z = true;
                                                    if (!(b64.length() > 0)) {
                                                        b64 = null;
                                                    }
                                                    if (b64 != null) {
                                                        try {
                                                            Result.Companion companion3 = Result.Companion;
                                                            obj3 = Result.constructor-impl(Base64.decode(b64, 0));
                                                        } catch (Throwable th2) {
                                                            Result.Companion companion4 = Result.Companion;
                                                            obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
                                                        }
                                                        if (Result.isFailure-impl(obj3)) {
                                                            obj3 = null;
                                                        }
                                                        byte[] it = (byte[]) obj3;
                                                        if (it != null) {
                                                            byteArrayOutputStream.write(it);
                                                        }
                                                    }
                                                    String it2 = audio.optString("transcript");
                                                    Intrinsics.checkNotNull(it2);
                                                    if (it2.length() <= 0) {
                                                        z = false;
                                                    }
                                                    if (!z) {
                                                        it2 = null;
                                                    }
                                                    if (it2 != null) {
                                                        sb.append(it2);
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(response, (Throwable) null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(response, th3);
                            throw th4;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}

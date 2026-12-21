package com.openminis.app.provider.voice;

import android.util.Base64;
import android.util.Log;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.provider.MinisUserAgent;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.ToolDurationWire;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProvider.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 B2\u00020\u0001:\u0001BB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\b\u0010'\u001a\u00020\u0003H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016J\b\u0010)\u001a\u00020\u0003H\u0016J\b\u0010*\u001a\u00020\u0003H\u0016J\b\u0010+\u001a\u00020\u0003H\u0016J\u0010\u0010,\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010.\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u001fH\u0016J\u0018\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0003H\u0016J\u000e\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0003J\u001a\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u001eH\u0016J\u0016\u0010<\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020-H\u0086@¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020\"2\u0006\u0010?\u001a\u00020@H\u0016J\u0016\u0010A\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010!\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006C"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProvider;", "", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProviderId", "()Ljava/lang/String;", "getBaseURL", "getApiKey", "customUserAgent", "getCustomUserAgent", "setCustomUserAgent", "(Ljava/lang/String;)V", "baseHttpClient", "Lokhttp3/OkHttpClient;", "getBaseHttpClient", "()Lokhttp3/OkHttpClient;", "baseHttpClient$delegate", "Lkotlin/Lazy;", "httpClient", "getHttpClient", "transcribe", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "request", "Lcom/openminis/app/provider/voice/VoiceInputRequest;", "(Lcom/openminis/app/provider/voice/VoiceInputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesize", "", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "supportsVoiceInput", "", "getSupportsVoiceInput", "()Z", "supportsVoiceOutput", "getSupportsVoiceOutput", "voiceInputEndpointPath", "voiceOutputEndpointPath", "defaultVoiceInputModel", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "buildVoiceInputRequest", "Lokhttp3/Request;", "buildVoiceOutputRequest", "parseVoiceInputResponse", "data", "applyVoiceAuth", "", "builder", "Lokhttp3/Request$Builder;", "effectiveBaseURL", "composedUrlString", "path", "isAuthFailure", "code", "", ChatSearchUnits.BODY, "executeRequest", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "usesChatBasedASR", "model", "Lcom/openminis/app/data/model/LLMModel;", "transcribeChatBased", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class VoiceProvider {
    private static final String TAG = "VoiceProvider";
    private final String apiKey;

    /* JADX INFO: renamed from: baseHttpClient$delegate, reason: from kotlin metadata */
    private final Lazy baseHttpClient;
    private final String baseURL;
    private String customUserAgent;
    private final String providerId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final OkHttpClient httpClient = new OkHttpClient.Builder().connectTimeout(30, TimeUnit.SECONDS).readTimeout(120, TimeUnit.SECONDS).writeTimeout(120, TimeUnit.SECONDS).build();

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.VoiceProvider$transcribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.VoiceProvider", f = "VoiceProvider.kt", i = {1, 1}, l = {116, 122}, m = "transcribe$suspendImpl", n = {"$this", "request"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceProvider.transcribe$suspendImpl(VoiceProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.VoiceProvider$transcribeChatBased$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.VoiceProvider", f = "VoiceProvider.kt", i = {0}, l = {324}, m = "transcribeChatBased$suspendImpl", n = {"$this"}, s = {"L$0"})
    static final class C16731 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16731(Continuation<? super C16731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceProvider.transcribeChatBased$suspendImpl(VoiceProvider.this, null, this);
        }
    }

    public Object synthesize(VoiceOutputRequest voiceOutputRequest, Continuation<? super byte[]> continuation) {
        return synthesize$suspendImpl(this, voiceOutputRequest, continuation);
    }

    public Object transcribe(VoiceInputRequest voiceInputRequest, Continuation<? super VoiceInputResponse> continuation) {
        return transcribe$suspendImpl(this, voiceInputRequest, continuation);
    }

    public Object transcribeChatBased(VoiceInputRequest voiceInputRequest, Continuation<? super VoiceInputResponse> continuation) {
        return transcribeChatBased$suspendImpl(this, voiceInputRequest, continuation);
    }

    public VoiceProvider(String providerId, String baseURL, String apiKey) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        this.providerId = providerId;
        this.baseURL = baseURL;
        this.apiKey = apiKey;
        this.baseHttpClient = LazyKt.lazy(new Function0() { // from class: com.openminis.app.provider.voice.VoiceProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceProvider.baseHttpClient_delegate$lambda$2(this.f$0);
            }
        });
    }

    public /* synthetic */ VoiceProvider(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getCustomUserAgent() {
        return this.customUserAgent;
    }

    public final void setCustomUserAgent(String str) {
        this.customUserAgent = str;
    }

    private final OkHttpClient getBaseHttpClient() {
        return (OkHttpClient) this.baseHttpClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient baseHttpClient_delegate$lambda$2(final VoiceProvider this$0) {
        OkHttpClient.Builder this_$iv = httpClient.newBuilder();
        return this_$iv.addInterceptor(new Interceptor() { // from class: com.openminis.app.provider.voice.VoiceProvider$baseHttpClient_delegate$lambda$2$$inlined$-addInterceptor$1
            /* JADX WARN: Code duplicated, block: B:12:0x0031  */
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                String it;
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request request = chain.request();
                String customUserAgent = this.this$0.getCustomUserAgent();
                String ua = null;
                if (customUserAgent == null || (it = StringsKt.trim((CharSequence) customUserAgent).toString()) == null) {
                    it = null;
                } else {
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                }
                if (it == null) {
                    if (request.header(HttpHeaders.USER_AGENT) == null) {
                        ua = MinisUserAgent.INSTANCE.getDEFAULT();
                    }
                } else {
                    ua = it;
                }
                return chain.proceed(ua == null ? request : request.newBuilder().header(HttpHeaders.USER_AGENT, ua).build());
            }
        }).build();
    }

    public final OkHttpClient getHttpClient() {
        return NetworkHttp.INSTANCE.client("default", getBaseHttpClient());
    }

    /* JADX INFO: compiled from: VoiceProvider.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProvider$Companion;", "", "<init>", "()V", "TAG", "", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "iso6391", "tag", "wrapPcm16InWav", "", "pcm", "sampleRate", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OkHttpClient getHttpClient() {
            return VoiceProvider.httpClient;
        }

        public final String iso6391(String tag) {
            String trimmed;
            String str;
            if (tag != null && (trimmed = StringsKt.trim((CharSequence) tag).toString()) != null) {
                if (!(trimmed.length() > 0)) {
                    trimmed = null;
                }
                if (trimmed == null || (str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) trimmed, new char[]{Soundex.SILENT_MARKER, '_'}, false, 0, 6, (Object) null))) == null) {
                    return null;
                }
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = str.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            }
            return null;
        }

        public final byte[] wrapPcm16InWav(byte[] pcm, int sampleRate) {
            Intrinsics.checkNotNullParameter(pcm, "pcm");
            int byteRate = ((sampleRate * 1) * 16) / 8;
            int blockAlign = (1 * 16) / 8;
            int dataSize = pcm.length;
            ByteBuffer header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
            byte[] bytes = "RIFF".getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            header.put(bytes);
            header.putInt(dataSize + 36);
            byte[] bytes2 = "WAVE".getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            header.put(bytes2);
            byte[] bytes3 = "fmt ".getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            header.put(bytes3);
            header.putInt(16);
            header.putShort((short) 1);
            header.putShort((short) 1);
            header.putInt(sampleRate);
            header.putInt(byteRate);
            header.putShort((short) blockAlign);
            header.putShort((short) 16);
            byte[] bytes4 = "data".getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            header.put(bytes4);
            header.putInt(dataSize);
            byte[] bArrArray = header.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            return ArraysKt.plus(bArrArray, pcm);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    static /* synthetic */ Object transcribe$suspendImpl(VoiceProvider $this, VoiceInputRequest request, Continuation<? super VoiceInputResponse> continuation) throws VoiceProviderException.Unsupported {
        AnonymousClass1 anonymousClass1;
        Object objExecuteRequest;
        VoiceProvider $this2;
        VoiceInputRequest request2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = $this.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = $this.new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                LLMModel model = request.getResolvedModel();
                if (model != null && $this.usesChatBasedASR(model)) {
                    Log.i(TAG, "Using chat-based ASR for " + model.getDisplayName());
                    anonymousClass1.label = 1;
                    Object objTranscribeChatBased = $this.transcribeChatBased(request, anonymousClass1);
                    return objTranscribeChatBased == coroutine_suspended ? coroutine_suspended : objTranscribeChatBased;
                }
                if (!$this.getSupportsVoiceInput()) {
                    throw new VoiceProviderException.Unsupported($this.getClass().getSimpleName() + " does not support voice input");
                }
                Request req = $this.buildVoiceInputRequest(request);
                anonymousClass1.L$0 = $this;
                anonymousClass1.L$1 = request;
                anonymousClass1.label = 2;
                objExecuteRequest = $this.executeRequest(req, anonymousClass1);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this2 = $this;
                request2 = request;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                request2 = (VoiceInputRequest) anonymousClass1.L$1;
                $this2 = (VoiceProvider) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objExecuteRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] data = (byte[]) objExecuteRequest;
        return $this2.parseVoiceInputResponse(data, request2);
    }

    static /* synthetic */ Object synthesize$suspendImpl(VoiceProvider $this, VoiceOutputRequest request, Continuation<? super byte[]> continuation) throws JSONException, VoiceProviderException.Unsupported {
        if (!$this.getSupportsVoiceOutput()) {
            throw new VoiceProviderException.Unsupported($this.getClass().getSimpleName() + " does not support voice output");
        }
        Request req = $this.buildVoiceOutputRequest(request);
        return $this.executeRequest(req, continuation);
    }

    public boolean getSupportsVoiceInput() {
        return true;
    }

    public boolean getSupportsVoiceOutput() {
        return true;
    }

    public String voiceInputEndpointPath() {
        return "/v1/audio/transcriptions";
    }

    public String voiceOutputEndpointPath() {
        return "/v1/audio/speech";
    }

    public String defaultVoiceInputModel() {
        return "whisper-1";
    }

    public String defaultVoiceOutputModel() {
        return "tts-1";
    }

    public String defaultVoiceOutputVoice() {
        return "alloy";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request buildVoiceInputRequest(VoiceInputRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String strComposedUrlString = composedUrlString(voiceInputEndpointPath());
        MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder(null, 1, 0 == true ? 1 : 0).setType(MultipartBody.FORM).addFormDataPart("file", "voice.wav", RequestBody.Companion.create$default(RequestBody.INSTANCE, request.getAudioData(), MediaType.INSTANCE.get("audio/wav"), 0, 0, 6, (Object) null));
        String model = request.getModel();
        if (model == null) {
            model = defaultVoiceInputModel();
        }
        MultipartBody.Builder builderAddFormDataPart2 = builderAddFormDataPart.addFormDataPart("model", model);
        String strIso6391 = INSTANCE.iso6391(request.getLanguage());
        if (strIso6391 != null) {
            builderAddFormDataPart2.addFormDataPart("language", strIso6391);
        }
        builderAddFormDataPart2.addFormDataPart("response_format", request.getResponseFormat().getWireValue());
        String prompt = request.getPrompt();
        if (prompt != null) {
            builderAddFormDataPart2.addFormDataPart(PageDialog.PROMPT, prompt);
        }
        Request.Builder builderPost = new Request.Builder().url(strComposedUrlString).post(builderAddFormDataPart2.build());
        applyVoiceAuth(builderPost);
        return builderPost.build();
    }

    public Request buildVoiceOutputRequest(VoiceOutputRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        String url = composedUrlString(voiceOutputEndpointPath());
        JSONObject body = new JSONObject();
        String model = request.getModel();
        if (model == null) {
            model = defaultVoiceOutputModel();
        }
        body.put("model", model);
        body.put("input", request.getInput());
        String voice = request.getVoice();
        if (voice == null) {
            voice = defaultVoiceOutputVoice();
        }
        body.put(VoiceCorrectionDb.SOURCE_VOICE, voice);
        body.put("response_format", request.getResponseFormat().getWireValue());
        Float speed = request.getSpeed();
        if (speed != null) {
            float it = speed.floatValue();
            body.put("speed", it);
        }
        Request.Builder builderUrl = new Request.Builder().url(url);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builder = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json")));
        applyVoiceAuth(builder);
        return builder.build();
    }

    public VoiceInputResponse parseVoiceInputResponse(byte[] data, VoiceInputRequest request) throws VoiceProviderException.Parse {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(request, "request");
        String text = new String(data, Charsets.UTF_8);
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceProvider voiceProvider = this;
            JSONObject obj = new JSONObject(text);
            if (!obj.has("text")) {
                Result.m13175constructorimpl(Unit.INSTANCE);
                if (text.length() > 0) {
                    return new VoiceInputResponse(text, null, null, 6, null);
                }
                throw new VoiceProviderException.Parse("Empty or undecodable ASR response");
            }
            String string = obj.getString("text");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String it = obj.optString("language");
            Intrinsics.checkNotNull(it);
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            return new VoiceInputResponse(string, it, obj.has(ToolDurationWire.KEY) ? Double.valueOf(obj.optDouble(ToolDurationWire.KEY)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public void applyVoiceAuth(Request.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        String key = this.apiKey;
        if (key != null) {
            if (!(key.length() > 0)) {
                key = null;
            }
            if (key == null) {
                return;
            }
            builder.header(HttpHeaders.AUTHORIZATION, "Bearer " + key);
        }
    }

    public String effectiveBaseURL() {
        return StringsKt.trimEnd(this.baseURL, IOUtils.DIR_SEPARATOR_UNIX);
    }

    public final String composedUrlString(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String base = effectiveBaseURL();
        String p = path;
        for (String version : CollectionsKt.listOf((Object[]) new String[]{"/v1", "/v2", "/v3"})) {
            if (StringsKt.endsWith$default(base, version, false, 2, (Object) null) && StringsKt.startsWith$default(p, version + "/", false, 2, (Object) null)) {
                p = StringsKt.removePrefix(p, (CharSequence) version);
                break;
            }
        }
        return base + p;
    }

    public boolean isAuthFailure(int code, byte[] body) {
        return code == 401 || code == 403;
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.VoiceProvider$executeRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.VoiceProvider$executeRequest$2", f = "VoiceProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceProvider.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Response responseExecute = VoiceProvider.this.getHttpClient().newCall(this.$request).execute();
                    VoiceProvider voiceProvider = VoiceProvider.this;
                    try {
                        Response response = responseExecute;
                        ResponseBody responseBodyBody = response.body();
                        byte[] body = responseBodyBody != null ? responseBodyBody.bytes() : null;
                        if (!response.isSuccessful()) {
                            if (voiceProvider.isAuthFailure(response.code(), body)) {
                                Log.e(VoiceProvider.TAG, "Voice auth failed: HTTP " + response.code());
                                throw new VoiceProviderException.Auth();
                            }
                            Log.e(VoiceProvider.TAG, "Voice request failed: HTTP " + response.code());
                            throw new VoiceProviderException.Http(response.code(), body);
                        }
                        if (body == null) {
                            body = new byte[0];
                        }
                        CloseableKt.closeFinally(responseExecute, null);
                        return body;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(responseExecute, th);
                            throw th2;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object executeRequest(Request request, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(request, null), continuation);
    }

    public boolean usesChatBasedASR(LLMModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String id = model.getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) id, (CharSequence) "omni", false, 2, (Object) null)) {
            return true;
        }
        if (StringsKt.contains$default((CharSequence) id, (CharSequence) "audio", false, 2, (Object) null)) {
            return StringsKt.contains$default((CharSequence) id, (CharSequence) "gpt", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) id, (CharSequence) "qwen", false, 2, (Object) null);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    static /* synthetic */ Object transcribeChatBased$suspendImpl(VoiceProvider $this, VoiceInputRequest request, Continuation<? super VoiceInputResponse> continuation) throws JSONException, VoiceProviderException.Parse {
        C16731 c16731;
        Object objExecuteRequest;
        Object objM13175constructorimpl;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        String string;
        if (continuation instanceof C16731) {
            c16731 = (C16731) continuation;
            if ((c16731.label & Integer.MIN_VALUE) != 0) {
                c16731.label -= Integer.MIN_VALUE;
            } else {
                c16731 = $this.new C16731(continuation);
            }
        } else {
            c16731 = $this.new C16731(continuation);
        }
        C16731 c16732 = c16731;
        Object $result = c16732.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16732.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String url = $this.composedUrlString("/v1/chat/completions");
                String audioBase64 = Base64.encodeToString(request.getAudioData(), 2);
                String langHint = INSTANCE.iso6391(request.getLanguage());
                if (langHint == null) {
                    langHint = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                }
                JSONObject $this$transcribeChatBased_u24lambda_u2410 = new JSONObject();
                String model = request.getModel();
                if (model == null) {
                    model = "gpt-4o-mini-audio-preview";
                }
                $this$transcribeChatBased_u24lambda_u2410.put("model", model);
                $this$transcribeChatBased_u24lambda_u2410.put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "system").put("content", "You are a speech-to-text transcription engine. Output ONLY the exact verbatim transcription of the audio. No commentary, no punctuation corrections, no translations, no markdown, no extra text. If the audio is empty or unintelligible, output an empty string. Language hint: " + langHint + ".")).put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", new JSONArray().put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_audio").put("input_audio", new JSONObject().put("data", audioBase64).put("format", "wav"))))));
                $this$transcribeChatBased_u24lambda_u2410.put("max_tokens", 4096);
                $this$transcribeChatBased_u24lambda_u2410.put("temperature", 0);
                Request.Builder builderUrl = new Request.Builder().url(url);
                RequestBody.Companion companion = RequestBody.INSTANCE;
                String string2 = $this$transcribeChatBased_u24lambda_u2410.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Request.Builder builder = builderUrl.post(companion.create(string2, MediaType.INSTANCE.get("application/json")));
                $this.applyVoiceAuth(builder);
                Request requestBuild = builder.build();
                c16732.L$0 = $this;
                c16732.label = 1;
                objExecuteRequest = $this.executeRequest(requestBuild, c16732);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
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
        JSONObject obj = (JSONObject) objM13175constructorimpl;
        if (obj == null) {
            throw new VoiceProviderException.Parse("Undecodable chat ASR response");
        }
        JSONArray jSONArrayOptJSONArray = obj.optJSONArray("choices");
        String text = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) == null || (strOptString = jSONObjectOptJSONObject2.optString("content")) == null || (string = StringsKt.trim((CharSequence) strOptString).toString()) == null) ? "" : string;
        return new VoiceInputResponse(text, null, null, 6, null);
    }
}

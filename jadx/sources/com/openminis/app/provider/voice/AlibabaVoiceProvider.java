package com.openminis.app.provider.voice;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/provider/voice/AlibabaVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "defaultVoiceInputModel", "transcribe", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "request", "Lcom/openminis/app/provider/voice/VoiceInputRequest;", "(Lcom/openminis/app/provider/voice/VoiceInputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlibabaVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.AlibabaVoiceProvider$transcribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.AlibabaVoiceProvider", f = "VoiceProviderVendors.kt", i = {0}, l = {65}, m = "transcribe", n = {"request"}, s = {"L$0"})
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
            return AlibabaVoiceProvider.this.transcribe(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlibabaVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceInputModel() {
        return CloudAsrProtocols.BAILIAN_ASR_MODEL;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object transcribe(VoiceInputRequest request, Continuation<? super VoiceInputResponse> continuation) throws JSONException, VoiceProviderException.Parse {
        AnonymousClass1 anonymousClass1;
        Object objExecuteRequest;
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
                String model = CloudAsrProtocols.INSTANCE.bailianModel(request.getModel());
                JSONObject body = CloudAsrProtocols.INSTANCE.bailianBody(model, request.getAudioData(), request.getLanguage());
                Request.Builder builderUrl = new Request.Builder().url(composedUrlString("/v1/chat/completions"));
                RequestBody.Companion companion = RequestBody.INSTANCE;
                String string = body.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Request.Builder builder = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json")));
                applyVoiceAuth(builder);
                Request requestBuild = builder.build();
                anonymousClass1.L$0 = request;
                anonymousClass1.label = 1;
                objExecuteRequest = executeRequest(requestBuild, anonymousClass1);
                if (objExecuteRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                request = (VoiceInputRequest) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objExecuteRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byte[] data = (byte[]) objExecuteRequest;
        Pair<String, Double> pairBailianParse = CloudAsrProtocols.INSTANCE.bailianParse(new String(data, Charsets.UTF_8));
        if (pairBailianParse == null) {
            throw new VoiceProviderException.Parse("Unexpected Bailian ASR response format");
        }
        String text = pairBailianParse.component1();
        Double seconds = pairBailianParse.component2();
        return new VoiceInputResponse(text, request.getLanguage(), seconds);
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "cosyvoice-v2";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputVoice() {
        return "longxiaochun";
    }
}

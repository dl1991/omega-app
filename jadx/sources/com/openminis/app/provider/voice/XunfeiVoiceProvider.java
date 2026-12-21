package com.openminis.app.provider.voice;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0082@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/openminis/app/provider/voice/XunfeiVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "appId", "apiKey", "apiSecret", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "applyVoiceAuth", "", "builder", "Lokhttp3/Request$Builder;", "transcribe", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "request", "Lcom/openminis/app/provider/voice/VoiceInputRequest;", "(Lcom/openminis/app/provider/voice/VoiceInputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dictate", "frames", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesize", "", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "(Lcom/openminis/app/provider/voice/VoiceOutputRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildSignedURL", "host", "path", "date", "Ljava/util/Date;", "hmacSha256Base64", "data", "key", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XunfeiVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;
    private static final String DEFAULT_TTS_VOICE = "xiaoyan";
    private final String apiSecret;
    private final String appId;

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.XunfeiVoiceProvider$dictate$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.XunfeiVoiceProvider", f = "VoiceProviderVendors.kt", i = {0, 0, 1}, l = {473, 475}, m = "dictate", n = {"done", "socket", "socket"}, s = {"L$0", "L$1", "L$0"})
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
            return XunfeiVoiceProvider.this.dictate(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.XunfeiVoiceProvider$transcribe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.XunfeiVoiceProvider", f = "VoiceProviderVendors.kt", i = {0, 0, 0, 0, 0}, l = {419}, m = "transcribe", n = {"this", "request", "pcm", "language", "text"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C00681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00681(Continuation<? super C00681> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XunfeiVoiceProvider.this.transcribe(null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XunfeiVoiceProvider(String providerId, String appId, String apiKey, String apiSecret) {
        super(providerId, "https://iat-api.xfyun.cn", apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(apiSecret, "apiSecret");
        this.appId = appId;
        this.apiSecret = apiSecret;
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public void applyVoiceAuth(Request.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ae -> B:22:0x00b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public java.lang.Object transcribe(com.openminis.app.provider.voice.VoiceInputRequest r14, kotlin.coroutines.Continuation<? super com.openminis.app.provider.voice.VoiceInputResponse> r15) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.provider.voice.XunfeiVoiceProvider.transcribe(com.openminis.app.provider.voice.VoiceInputRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa A[Catch: all -> 0x00ec, TryCatch #1 {all -> 0x00ec, blocks: (B:23:0x00a4, B:25:0x00aa, B:27:0x00b6, B:31:0x00cc), top: B:44:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6 A[Catch: all -> 0x00ec, TryCatch #1 {all -> 0x00ec, blocks: (B:23:0x00a4, B:25:0x00aa, B:27:0x00b6, B:31:0x00cc), top: B:44:0x00a4 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c8 -> B:30:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dictate(java.util.List<java.lang.String> r19, kotlin.coroutines.Continuation<? super java.lang.String> r20) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.provider.voice.XunfeiVoiceProvider.dictate(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.voice.XunfeiVoiceProvider$dictate$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.voice.XunfeiVoiceProvider$dictate$2", f = "VoiceProviderVendors.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ CompletableDeferred<String> $done;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CompletableDeferred<String> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$done = completableDeferred;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$done, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$done.await((Continuation) this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Object synthesize(VoiceOutputRequest request, Continuation<? super byte[]> continuation) {
        String signedUrl = StringsKt.replaceFirst$default(buildSignedURL("tts-api.xfyun.cn", "/v2/tts", new Date()), "https://", "wss://", false, 4, (Object) null);
        String voice = request.getVoice();
        if (voice == null) {
            voice = DEFAULT_TTS_VOICE;
        } else {
            if (!(voice.length() > 0)) {
                voice = null;
            }
            if (voice == null) {
                voice = DEFAULT_TTS_VOICE;
            }
        }
        byte[] bytes = request.getInput().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String textB64 = Base64.encodeToString(bytes, 2);
        final String payload = new JSONObject().put("common", new JSONObject().put("app_id", this.appId)).put("business", new JSONObject().put("aue", "raw").put("auf", "audio/L16;rate=16000").put("vcn", voice).put("tte", "UTF8")).put("data", new JSONObject().put("status", 2).put("text", textB64)).toString();
        Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation cont = cancellableContinuationImpl;
        final ByteArrayOutputStream pcm = new ByteArrayOutputStream();
        Request wsRequest = new Request.Builder().url(signedUrl).build();
        final WebSocket socket = getHttpClient().newWebSocket(wsRequest, new WebSocketListener() { // from class: com.openminis.app.provider.voice.XunfeiVoiceProvider$synthesize$2$socket$1
            public void onOpen(WebSocket webSocket, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                webSocket.send(payload);
            }

            public void onMessage(WebSocket webSocket, String text) {
                Object obj;
                Object obj2;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                try {
                    Result.Companion companion = Result.Companion;
                    XunfeiVoiceProvider$synthesize$2$socket$1 xunfeiVoiceProvider$synthesize$2$socket$1 = this;
                    obj = Result.constructor-impl(new JSONObject(text));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                JSONObject json = (JSONObject) obj;
                if (json == null) {
                    return;
                }
                int code = json.optInt("code", 0);
                if (code != 0) {
                    webSocket.cancel();
                    if (cont.isActive()) {
                        Continuation continuation2 = cont;
                        Result.Companion companion3 = Result.Companion;
                        continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(new VoiceProviderException.Parse("Xunfei TTS error code " + code + ": " + json.optString("message")))));
                        return;
                    }
                    return;
                }
                JSONObject dataObj = json.optJSONObject("data");
                if (dataObj == null) {
                    return;
                }
                String b64 = dataObj.optString("audio");
                Intrinsics.checkNotNull(b64);
                if (!(b64.length() > 0)) {
                    b64 = null;
                }
                if (b64 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = pcm;
                    try {
                        Result.Companion companion4 = Result.Companion;
                        XunfeiVoiceProvider$synthesize$2$socket$1 xunfeiVoiceProvider$synthesize$2$socket$2 = this;
                        obj2 = Result.constructor-impl(Base64.decode(b64, 0));
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    byte[] p0 = (byte[]) obj2;
                    if (p0 != null) {
                        byteArrayOutputStream.write(p0);
                    }
                }
                if (dataObj.optInt("status", 0) == 2) {
                    webSocket.close(1000, (String) null);
                    if (cont.isActive()) {
                        byte[] bytes2 = pcm.toByteArray();
                        Intrinsics.checkNotNull(bytes2);
                        if (bytes2.length == 0) {
                            Continuation continuation3 = cont;
                            Result.Companion companion6 = Result.Companion;
                            continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(new VoiceProviderException.Parse("Xunfei TTS empty audio"))));
                        } else {
                            Continuation continuation4 = cont;
                            Result.Companion companion7 = Result.Companion;
                            continuation4.resumeWith(Result.constructor-impl(VoiceProvider.INSTANCE.wrapPcm16InWav(bytes2, CloudAsrProtocols.PCM_RATE)));
                        }
                    }
                }
            }

            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                if (cont.isActive()) {
                    Continuation continuation2 = cont;
                    Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(t)));
                }
            }
        });
        cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.provider.voice.XunfeiVoiceProvider$synthesize$2$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((Throwable) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable it) {
                socket.cancel();
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private final String buildSignedURL(String host, String path, Date date) throws NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        SimpleDateFormat formatter = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        formatter.setTimeZone(TimeZone.getTimeZone("GMT"));
        String dateStr = formatter.format(date);
        String signatureOrigin = "host: " + host + "\ndate: " + dateStr + "\nGET " + path + " HTTP/1.1";
        String signatureB64 = hmacSha256Base64(signatureOrigin, this.apiSecret);
        String apiKey = getApiKey();
        if (apiKey == null) {
            apiKey = "";
        }
        String authOrigin = "api_key=\"" + apiKey + "\", algorithm=\"hmac-sha256\", headers=\"host date request-line\", signature=\"" + signatureB64 + "\"";
        byte[] bytes = authOrigin.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String authB64 = Base64.encodeToString(bytes, 2);
        String encodedDate = URLEncoder.encode(dateStr, "UTF-8");
        return "https://" + host + path + "?authorization=" + authB64 + "&date=" + encodedDate + "&host=" + host;
    }

    private final String hmacSha256Base64(String data, String key) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] bytes = key.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        byte[] bytes2 = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(mac.doFinal(bytes2), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}

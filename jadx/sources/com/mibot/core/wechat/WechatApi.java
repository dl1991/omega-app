package com.mibot.core.wechat;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J0\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005JR\u0010\u001d\u001a\u0002H\u001e\"\u0006\b\u0000\u0010\u001f\u0018\u0001\"\u0006\b\u0001\u0010\u001e\u0018\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u0002H\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001f0#2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u001e0%H\u0082\b¢\u0006\u0002\u0010&J)\u0010'\u001a\u0002H\u001f\"\u0004\b\u0000\u0010\u001f2\u0006\u0010(\u001a\u00020\u00162\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u001f0%H\u0002¢\u0006\u0002\u0010*J*\u0010+\u001a\u0002H\u001f\"\u0004\b\u0000\u0010\u001f2\u0006\u0010(\u001a\u00020\u00162\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u001f0%H\u0082@¢\u0006\u0002\u0010,J)\u0010-\u001a\u0002H\u001f\"\u0004\b\u0000\u0010\u001f2\u0006\u0010.\u001a\u00020/2\f\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u001f0%H\u0002¢\u0006\u0002\u00100J\u0018\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0014\u00104\u001a\u0002052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0002J\b\u00109\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/mibot/core/wechat/WechatApi;", "", "client", "Lokhttp3/OkHttpClient;", "channelVersion", "", "defaultBaseUrl", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;)V", "startLogin", "Lcom/mibot/core/wechat/WechatQrStart;", "pollLogin", "Lcom/mibot/core/wechat/WechatQrStatus;", "qrcode", "updates", "Lcom/mibot/core/wechat/WechatUpdates;", "account", "Lcom/mibot/core/wechat/WechatAccount;", "cursor", "updatesCancellable", "(Lcom/mibot/core/wechat/WechatAccount;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatesRequest", "Lokhttp3/Request;", "sendText", "", "peerId", "clientId", "text", "contextToken", "post", "R", "T", "path", "body", "bodySerializer", "Lkotlinx/serialization/SerializationStrategy;", "responseSerializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lcom/mibot/core/wechat/WechatAccount;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "execute", "request", "serializer", "(Lokhttp3/Request;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "executeCancellable", "(Lokhttp3/Request;Lkotlinx/serialization/DeserializationStrategy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decode", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "endpoint", "Lokhttp3/HttpUrl;", "base", "headers", "Lokhttp3/Headers;", "token", "encodeVersion", "version", "randomUin", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatApi {
    private final String channelVersion;
    private final OkHttpClient client;
    private final String defaultBaseUrl;

    public WechatApi(OkHttpClient client, String channelVersion, String defaultBaseUrl) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(channelVersion, "channelVersion");
        Intrinsics.checkNotNullParameter(defaultBaseUrl, "defaultBaseUrl");
        this.client = client;
        this.channelVersion = channelVersion;
        this.defaultBaseUrl = defaultBaseUrl;
    }

    public /* synthetic */ WechatApi(OkHttpClient okHttpClient, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, str, (i & 4) != 0 ? "https://ilinkai.weixin.qq.com" : str2);
    }

    public final WechatQrStart startLogin() {
        HttpUrl url = endpoint(this.defaultBaseUrl, "get_bot_qrcode").newBuilder().addQueryParameter("bot_type", "3").build();
        Request request = new Request.Builder().url(url).headers(headers$default(this, null, 1, null)).post(RequestBody.Companion.create$default(RequestBody.Companion, new byte[0], (MediaType) null, 0, 0, 6, (Object) null)).build();
        return (WechatQrStart) execute(request, WechatQrStart.INSTANCE.serializer());
    }

    public final WechatQrStatus pollLogin(String qrcode) {
        Intrinsics.checkNotNullParameter(qrcode, "qrcode");
        HttpUrl url = endpoint(this.defaultBaseUrl, "get_qrcode_status").newBuilder().addQueryParameter("qrcode", qrcode).build();
        return (WechatQrStatus) execute(new Request.Builder().url(url).headers(headers$default(this, null, 1, null)).get().build(), WechatQrStatus.INSTANCE.serializer());
    }

    public final WechatUpdates updates(WechatAccount account, String cursor) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return (WechatUpdates) execute(updatesRequest(account, cursor), WechatUpdates.INSTANCE.serializer());
    }

    public final Object updatesCancellable(WechatAccount account, String cursor, Continuation<? super WechatUpdates> continuation) {
        return executeCancellable(updatesRequest(account, cursor), WechatUpdates.INSTANCE.serializer(), continuation);
    }

    private final Request updatesRequest(WechatAccount account, String cursor) {
        UpdatesRequest body = new UpdatesRequest(cursor, new WechatBaseInfo(this.channelVersion));
        RequestBody payload = RequestBody.Companion.create(WechatApiKt.json.encodeToString(UpdatesRequest.INSTANCE.serializer(), body), WechatApiKt.jsonBody);
        return new Request.Builder().url(endpoint(account.getBaseUrl(), "getupdates")).headers(headers(account.getToken())).post(payload).build();
    }

    public final void sendText(WechatAccount account, String peerId, String clientId, String text, String contextToken) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(text, "text");
        WechatMessage message = new WechatMessage((String) null, "", peerId, clientId, 0L, 2, 2, CollectionsKt.listOf(new WechatItem(1, new WechatText(text))), contextToken, 17, (DefaultConstructorMarker) null);
        SendRequest body = new SendRequest(message, new WechatBaseInfo(this.channelVersion));
        SerializationStrategy bodySerializer$iv = SendRequest.INSTANCE.serializer();
        DeserializationStrategy responseSerializer$iv = WechatQrStart.INSTANCE.serializer();
        RequestBody payload$iv = RequestBody.Companion.create(WechatApiKt.json.encodeToString(bodySerializer$iv, body), WechatApiKt.jsonBody);
        Request request$iv = new Request.Builder().url(endpoint(account.getBaseUrl(), "sendmessage")).headers(headers(account.getToken())).post(payload$iv).build();
        execute(request$iv, responseSerializer$iv);
    }

    private final /* synthetic */ <T, R> R post(WechatAccount account, String path, T body, SerializationStrategy<? super T> bodySerializer, DeserializationStrategy<? extends R> responseSerializer) {
        return (R) execute(new Request.Builder().url(endpoint(account.getBaseUrl(), path)).headers(headers(account.getToken())).post(RequestBody.Companion.create(WechatApiKt.json.encodeToString(bodySerializer, body), WechatApiKt.jsonBody)).build(), responseSerializer);
    }

    private final <T> T execute(Request request, DeserializationStrategy<? extends T> serializer) {
        Closeable closeableExecute = this.client.newCall(request).execute();
        try {
            T t = (T) decode((Response) closeableExecute, serializer);
            CloseableKt.closeFinally(closeableExecute, (Throwable) null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(closeableExecute, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object executeCancellable(Request request, final DeserializationStrategy<? extends T> deserializationStrategy, Continuation<? super T> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation continuation2 = cancellableContinuationImpl;
        final Call call = this.client.newCall(request);
        continuation2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mibot.core.wechat.WechatApi$executeCancellable$2$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((Throwable) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable it) {
                call.cancel();
            }
        });
        call.enqueue(new Callback() { // from class: com.mibot.core.wechat.WechatApi$executeCancellable$2$2
            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (continuation2.isActive()) {
                    Continuation continuation3 = continuation2;
                    Result.Companion companion = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                }
            }

            public void onResponse(Call call2, Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = (Closeable) response;
                WechatApi wechatApi = this;
                DeserializationStrategy<T> deserializationStrategy2 = deserializationStrategy;
                Continuation continuation3 = continuation2;
                try {
                    Response it = response2;
                    try {
                        Object result = wechatApi.decode(it, deserializationStrategy2);
                        if (continuation3.isActive()) {
                            Result.Companion companion = Result.Companion;
                            continuation3.resumeWith(Result.constructor-impl(result));
                        }
                    } catch (Exception e) {
                        if (continuation3.isActive()) {
                            Result.Companion companion2 = Result.Companion;
                            continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(response2, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(response2, th);
                        throw th2;
                    }
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T decode(Response response, DeserializationStrategy<? extends T> serializer) throws IOException {
        Pair pair;
        ResponseBody responseBodyBody = response.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (strString == null) {
            strString = "";
        }
        if (!response.isSuccessful()) {
            throw new WechatHttpException(response.code());
        }
        if (!StringsKt.isBlank(strString)) {
            T t = (T) WechatApiKt.json.decodeFromString(serializer, strString);
            if (t instanceof WechatQrStart) {
                pair = TuplesKt.to(Integer.valueOf(((WechatQrStart) t).getRet()), ((WechatQrStart) t).getErrmsg());
            } else if (t instanceof WechatQrStatus) {
                pair = TuplesKt.to(Integer.valueOf(((WechatQrStatus) t).getRet()), ((WechatQrStatus) t).getErrmsg());
            } else {
                pair = t instanceof WechatUpdates ? TuplesKt.to(Integer.valueOf(((WechatUpdates) t).getRet()), ((WechatUpdates) t).getErrmsg()) : TuplesKt.to(0, (Object) null);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            String str = (String) pair.component2();
            if (iIntValue != 0) {
                throw new WechatApiException(iIntValue, str == null ? "WeChat API error " + iIntValue : str);
            }
            return t;
        }
        throw new IOException("WeChat returned an empty response");
    }

    private final HttpUrl endpoint(String base, String path) {
        return HttpUrl.Companion.get(StringsKt.trimEnd(base, new char[]{'/'})).newBuilder().addPathSegments("ilink/bot/" + path).build();
    }

    private final Headers headers(String token) {
        Headers.Builder $this$headers_u24lambda_u242 = new Headers.Builder();
        $this$headers_u24lambda_u242.add("iLink-App-Id", "bot");
        $this$headers_u24lambda_u242.add("iLink-App-ClientVersion", encodeVersion(this.channelVersion));
        if (token != null) {
            $this$headers_u24lambda_u242.add("AuthorizationType", "ilink_bot_token");
            $this$headers_u24lambda_u242.add("Authorization", "Bearer " + token);
            $this$headers_u24lambda_u242.add("X-WECHAT-UIN", randomUin());
        }
        return $this$headers_u24lambda_u242.build();
    }

    static /* synthetic */ Headers headers$default(WechatApi wechatApi, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return wechatApi.headers(str);
    }

    private final String encodeVersion(String version) throws IOException {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String $this$filterTo$iv$iv = version;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
        String strTake = StringsKt.take($this$filter$iv, 8);
        if (strTake.length() == 0) {
            strTake = "1";
        }
        String str = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf((int) Long.parseLong(strTake))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String randomUin() {
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] it = new byte[4];
        Random.Default.nextBytes(it);
        String strEncodeToString = encoder.encodeToString(it);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}

package com.mibot.core.remote;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import java.io.Closeable;
import java.io.IOException;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.json.Json;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: RelayGateway.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ \u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/remote/RelayGateway;", "", "url", "Lokhttp3/HttpUrl;", "http", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/HttpUrl;Lokhttp3/OkHttpClient;)V", "getUrl", "()Lokhttp3/HttpUrl;", "pair", "Lcom/mibot/core/remote/RelayPairing;", "code", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unpair", "", "deviceToken", "exchange", "request", "Lokhttp3/Request;", "acceptRevoked", "", "(Lokhttp3/Request;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Failure", "Companion", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class RelayGateway {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OkHttpClient http;
    private final HttpUrl url;

    /* JADX INFO: renamed from: com.mibot.core.remote.RelayGateway$pair$1, reason: invalid class name */
    /* JADX INFO: compiled from: RelayGateway.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.remote.RelayGateway", f = "RelayGateway.kt", i = {0}, l = {28}, m = "pair", n = {"this"}, s = {"L$0"})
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
            return RelayGateway.this.pair(null, (Continuation) this);
        }
    }

    /* JADX INFO: compiled from: RelayGateway.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/remote/RelayGateway$Failure;", "Ljava/io/IOException;", "unauthorized", "", "<init>", "(Z)V", "getUnauthorized", "()Z", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public static final class Failure extends IOException {
        private final boolean unauthorized;

        public Failure() {
            this(false, 1, null);
        }

        public Failure(boolean unauthorized) {
            super("Remote gateway request failed");
            this.unauthorized = unauthorized;
        }

        public /* synthetic */ Failure(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getUnauthorized() {
            return this.unauthorized;
        }
    }

    public RelayGateway(HttpUrl url, OkHttpClient http) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(http, "http");
        this.url = url;
        this.http = http;
    }

    public final HttpUrl getUrl() {
        return this.url;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pair(String code, Continuation<? super RelayPairing> continuation) throws Failure {
        AnonymousClass1 anonymousClass1;
        RelayGateway relayGateway;
        Object objExchange$default;
        Object obj;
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
        int i = 1;
        boolean z = false;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                relayGateway = this;
                int length = code.length();
                if (!(8 <= length && length < 65)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                Request.Builder builderUrl = new Request.Builder().url(relayGateway.url.newBuilder().encodedPath("/pair").build());
                RequestBody.Companion companion = RequestBody.Companion;
                StringFormat $this$encodeToString$iv = Json.Default;
                Object value$iv = new PairRequest(code);
                $this$encodeToString$iv.getSerializersModule();
                Request request = builderUrl.post(companion.create($this$encodeToString$iv.encodeToString(PairRequest.INSTANCE.serializer(), value$iv), MediaType.Companion.get("application/json"))).build();
                anonymousClass1.L$0 = relayGateway;
                anonymousClass1.label = 1;
                objExchange$default = exchange$default(relayGateway, request, false, anonymousClass1, 2, null);
                if (objExchange$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case RunRecordExport.FORMAT /* 1 */:
                RelayGateway relayGateway2 = (RelayGateway) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                relayGateway = relayGateway2;
                objExchange$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String result = (String) objExchange$default;
        try {
            Result.Companion companion2 = Result.Companion;
            Json this_$iv = Json.Default;
            this_$iv.getSerializersModule();
            obj = Result.constructor-impl((PairResponse) this_$iv.decodeFromString(PairResponse.INSTANCE.serializer(), result));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (Result.exceptionOrNull-impl(obj) != null) {
            throw new Failure(z, i, defaultConstructorMarker);
        }
        PairResponse paired = (PairResponse) obj;
        if (new Regex("[A-Za-z0-9_-]{43}").matches(paired.getDeviceToken()) && Intrinsics.areEqual(paired.getMcpUrl(), relayGateway.url.newBuilder().encodedPath("/mcp").build().toString())) {
            return new RelayPairing(relayGateway.url.toString(), paired.getDeviceToken());
        }
        throw new Failure(z, i, defaultConstructorMarker);
    }

    public final Object unpair(String deviceToken, Continuation<? super Unit> continuation) {
        Object objExchange = exchange(Request.Builder.delete$default(new Request.Builder().url(this.url.newBuilder().encodedPath("/device").build()).header("Authorization", "Bearer " + deviceToken), (RequestBody) null, 1, (Object) null).build(), true, continuation);
        return objExchange == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExchange : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object exchange(Request request, final boolean acceptRevoked, Continuation<? super String> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation cont = cancellableContinuationImpl;
        final Call call = this.http.newCall(request);
        cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mibot.core.remote.RelayGateway$exchange$2$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((Throwable) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable it) {
                call.cancel();
            }
        });
        call.enqueue(new Callback() { // from class: com.mibot.core.remote.RelayGateway$exchange$2$2
            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cont.isActive()) {
                    Continuation continuation2 = cont;
                    Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(new RelayGateway.Failure(false, 1, null))));
                }
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0047 A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:17:0x004d A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:18:0x0052  */
            /* JADX WARN: Code duplicated, block: B:21:0x005a A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:23:0x0060 A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:24:0x0065  */
            /* JADX WARN: Code duplicated, block: B:29:0x0072  */
            /* JADX WARN: Code duplicated, block: B:31:0x0075 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:32:0x0077 A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:33:0x007c  */
            /* JADX WARN: Code duplicated, block: B:35:0x007f  */
            /* JADX WARN: Code duplicated, block: B:36:0x0080  */
            /* JADX WARN: Code duplicated, block: B:39:0x0089 A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:41:0x008f A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:42:0x009c A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:44:0x00a2 A[Catch: Exception -> 0x00cf, all -> 0x00fb, TryCatch #0 {Exception -> 0x00cf, blocks: (B:6:0x0025, B:8:0x002b, B:10:0x0031, B:13:0x0041, B:15:0x0047, B:17:0x004d, B:21:0x005a, B:23:0x0060, B:26:0x0068, B:32:0x0077, B:37:0x0081, B:39:0x0089, B:41:0x008f, B:42:0x009c, B:43:0x00a1, B:44:0x00a2, B:45:0x00a7, B:46:0x00a8, B:47:0x00ce), top: B:65:0x0025, outer: #1 }] */
            public void onResponse(Call call2, Response response) {
                ResponseBody responseBodyBody;
                long jContentLength;
                ResponseBody responseBodyBody2;
                BufferedSource source;
                boolean z;
                String utf8;
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = (Closeable) response;
                boolean z2 = acceptRevoked;
                Continuation continuation2 = cont;
                try {
                    Response it = response2;
                    String body = "";
                    int i = 1;
                    boolean z3 = false;
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    if (z2) {
                        try {
                            if (it.code() == 401) {
                                if (continuation2.isActive()) {
                                    Result.Companion companion = Result.Companion;
                                    continuation2.resumeWith(Result.constructor-impl(""));
                                }
                                CloseableKt.closeFinally(response2, (Throwable) null);
                                return;
                            }
                            if (it.isSuccessful()) {
                                responseBodyBody = it.body();
                                if (responseBodyBody != null) {
                                    jContentLength = responseBodyBody.contentLength();
                                } else {
                                    jContentLength = 0;
                                }
                                if (jContentLength <= 16384) {
                                    responseBodyBody2 = it.body();
                                    if (responseBodyBody2 != null) {
                                        source = responseBodyBody2.source();
                                    } else {
                                        source = null;
                                    }
                                    if (source == null && source.request(16385L)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z) {
                                        throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                    }
                                    if (source != null) {
                                        utf8 = source.readUtf8();
                                    } else {
                                        utf8 = null;
                                    }
                                    if (utf8 == null) {
                                        body = utf8;
                                    }
                                    if (body.length() <= 16384) {
                                        throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                    }
                                    if (continuation2.isActive()) {
                                        Result.Companion companion2 = Result.Companion;
                                        continuation2.resumeWith(Result.constructor-impl(body));
                                    }
                                }
                            }
                            throw new RelayGateway.Failure(CollectionsKt.listOf(new Integer[]{401, 403}).contains(Integer.valueOf(it.code())));
                        } catch (Exception e) {
                            if (continuation2.isActive()) {
                                Continuation continuation3 = continuation2;
                                Result.Companion companion3 = Result.Companion;
                                continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(e instanceof RelayGateway.Failure ? (RelayGateway.Failure) e : new RelayGateway.Failure(z3, i, defaultConstructorMarker))));
                            }
                        }
                    } else {
                        if (it.isSuccessful()) {
                            responseBodyBody = it.body();
                            if (responseBodyBody != null) {
                                jContentLength = responseBodyBody.contentLength();
                            } else {
                                jContentLength = 0;
                            }
                            if (jContentLength <= 16384) {
                                responseBodyBody2 = it.body();
                                if (responseBodyBody2 != null) {
                                    source = responseBodyBody2.source();
                                } else {
                                    source = null;
                                }
                                if (source == null) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                }
                                if (source != null) {
                                    utf8 = source.readUtf8();
                                } else {
                                    utf8 = null;
                                }
                                if (utf8 == null) {
                                    body = utf8;
                                }
                                if (body.length() <= 16384) {
                                    throw new RelayGateway.Failure(z3, i, defaultConstructorMarker);
                                }
                                if (continuation2.isActive()) {
                                    Result.Companion companion4 = Result.Companion;
                                    continuation2.resumeWith(Result.constructor-impl(body));
                                }
                            }
                        }
                        throw new RelayGateway.Failure(CollectionsKt.listOf(new Integer[]{401, 403}).contains(Integer.valueOf(it.code())));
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

    static /* synthetic */ Object exchange$default(RelayGateway relayGateway, Request request, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return relayGateway.exchange(request, z, continuation);
    }

    /* JADX INFO: compiled from: RelayGateway.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/remote/RelayGateway$Companion;", "", "<init>", "()V", "parse", "Lokhttp3/HttpUrl;", "raw", "", "allowLoopbackHttp", "", "http", "Lokhttp3/OkHttpClient;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ HttpUrl parse$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.parse(str, z);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0054  */
        public final HttpUrl parse(String raw, boolean allowLoopbackHttp) {
            boolean z;
            Intrinsics.checkNotNullParameter(raw, "raw");
            HttpUrl u = HttpUrl.Companion.get(StringsKt.trim(raw).toString());
            boolean z2 = true;
            if (u.username().length() == 0) {
                if ((u.password().length() == 0) && u.query() == null && u.fragment() == null && Intrinsics.areEqual(u.encodedPath(), "/")) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("Use an HTTPS gateway origin".toString());
            }
            if (!u.isHttps() && (!allowLoopbackHttp || !SetsKt.setOf(new String[]{"127.0.0.1", "::1"}).contains(u.host()) || !Intrinsics.areEqual(u.scheme(), "http"))) {
                z2 = false;
            }
            if (z2) {
                return u;
            }
            throw new IllegalArgumentException("Use HTTPS".toString());
        }

        public final OkHttpClient http() {
            OkHttpClient.Builder builderFollowSslRedirects = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false);
            Duration durationOfSeconds = Duration.ofSeconds(20L);
            Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
            return builderFollowSslRedirects.callTimeout(durationOfSeconds).build();
        }
    }
}

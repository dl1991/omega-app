package com.mibot.core.model;

import com.mibot.core.context.StepSummary;
import com.mibot.core.net.NetProxy;
import com.mibot.core.net.ProxyFailure;
import com.mibot.core.trace.TraceCall;
import com.mibot.core.usage.ModelHttpAttempts;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: HttpSupport.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J0\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0018\u00010\u0015R\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0014H\u0082H¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\u0019J,\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0018\u00010\u0015R\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001cJ2\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0014H\u0086@¢\u0006\u0002\u0010!J@\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0018\u00010\u0015R\u00020\u00162\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0014H\u0082@¢\u0006\u0002\u0010#J\u0017\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010'¨\u0006("}, d2 = {"Lcom/mibot/core/model/HttpSupport;", "", "<init>", "()V", "execute", "Lcom/mibot/core/model/RawResponse;", "http", "Lokhttp3/OkHttpClient;", "req", "Lokhttp3/Request;", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireProxyAccepted", "", "raw", "networkError", "Lcom/mibot/core/model/ModelError;", "e", "Ljava/io/IOException;", "observe", "send", "Lkotlin/Function1;", "Lcom/mibot/core/trace/TraceCall$Attempt;", "Lcom/mibot/core/trace/TraceCall;", "(Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countAttempt", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRaw", "attempt", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lcom/mibot/core/trace/TraceCall$Attempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stream", "onEvent", "", "", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamRaw", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lcom/mibot/core/trace/TraceCall$Attempt;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryAfterMs", "", "header", "(Ljava/lang/String;)Ljava/lang/Long;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpSupport {
    public static final HttpSupport INSTANCE = new HttpSupport();

    /* JADX INFO: renamed from: com.mibot.core.model.HttpSupport$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.HttpSupport", f = "HttpSupport.kt", i = {0, 1, 2, 3, 3, 3}, l = {31, 31, 31, 31}, m = "execute", n = {"this", "this", "this", "this", "call$iv", "attempt$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1", "L$2"})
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
            return HttpSupport.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.HttpSupport$executeRaw$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.HttpSupport", f = "HttpSupport.kt", i = {0, 0, 0, 1, 1, 1}, l = {63, 158}, m = "executeRaw", n = {"http", "req", "attempt", "http", "req", "attempt"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C00041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00041(Continuation<? super C00041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpSupport.this.executeRaw(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.HttpSupport$stream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.HttpSupport", f = "HttpSupport.kt", i = {0, 1, 2, 3, 3, 3}, l = {95, 95, 95, 95}, m = "stream", n = {"this", "this", "this", "this", "call$iv", "attempt$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1", "L$2"})
    static final class C00051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00051(Continuation<? super C00051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpSupport.this.stream(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.HttpSupport$streamRaw$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.HttpSupport", f = "HttpSupport.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {98, 158}, m = "streamRaw", n = {"http", "req", "attempt", "onEvent", "http", "req", "attempt", "onEvent"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C00061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00061(Continuation<? super C00061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpSupport.this.streamRaw(null, null, null, null, (Continuation) this);
        }
    }

    private HttpSupport() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0107  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object execute(OkHttpClient http, Request req, Continuation<? super RawResponse> continuation) throws ModelError.Proxy {
        AnonymousClass1 anonymousClass1;
        HttpSupport httpSupport;
        TraceCall.Attempt attempt$iv;
        Object obj;
        TraceCall call$iv;
        Object obj2;
        Object obj3;
        Object obj4;
        RawResponse rawResponseCopy$default;
        RawResponse response$iv;
        int status;
        boolean z;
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
                httpSupport = this;
                InferenceRequest wire$iv = (InferenceRequest) req.tag(InferenceRequest.class);
                if (wire$iv == null) {
                    HttpSupport httpSupport2 = INSTANCE;
                    anonymousClass1.L$0 = httpSupport;
                    anonymousClass1.label = 1;
                    Object objExecuteRaw = httpSupport2.executeRaw(http, req, null, anonymousClass1);
                    if (objExecuteRaw == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj4 = objExecuteRaw;
                    rawResponseCopy$default = (RawResponse) obj4;
                    RawResponse p0 = rawResponseCopy$default;
                    httpSupport.requireProxyAccepted(p0);
                    return rawResponseCopy$default;
                }
                TraceCall call$iv2 = anonymousClass1.getContext().get(TraceCall.Key);
                if (call$iv2 == null) {
                    HttpSupport httpSupport3 = INSTANCE;
                    anonymousClass1.L$0 = httpSupport;
                    anonymousClass1.label = 2;
                    Object objExecuteRaw2 = httpSupport3.executeRaw(http, req, null, anonymousClass1);
                    if (objExecuteRaw2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj3 = objExecuteRaw2;
                    rawResponseCopy$default = (RawResponse) obj3;
                    RawResponse p1 = rawResponseCopy$default;
                    httpSupport.requireProxyAccepted(p1);
                    return rawResponseCopy$default;
                }
                attempt$iv = call$iv2.sending(wire$iv);
                if (attempt$iv == null) {
                    HttpSupport httpSupport4 = INSTANCE;
                    anonymousClass1.L$0 = httpSupport;
                    anonymousClass1.label = 3;
                    Object objExecuteRaw3 = httpSupport4.executeRaw(http, req, null, anonymousClass1);
                    if (objExecuteRaw3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = objExecuteRaw3;
                    rawResponseCopy$default = (RawResponse) obj2;
                    RawResponse p2 = rawResponseCopy$default;
                    httpSupport.requireProxyAccepted(p2);
                    return rawResponseCopy$default;
                }
                HttpSupport httpSupport5 = INSTANCE;
                anonymousClass1.L$0 = httpSupport;
                anonymousClass1.L$1 = call$iv2;
                anonymousClass1.L$2 = attempt$iv;
                anonymousClass1.label = 4;
                Object objExecuteRaw4 = httpSupport5.executeRaw(http, req, attempt$iv, anonymousClass1);
                if (objExecuteRaw4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objExecuteRaw4;
                call$iv = call$iv2;
                response$iv = (RawResponse) obj;
                status = response$iv.getStatus();
                if (200 <= status || status >= 300) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    if (response$iv.getBody().length() > 0) {
                        attempt$iv.packet(response$iv.getBody());
                        rawResponseCopy$default = RawResponse.copy$default(response$iv, 0, null, null, new AnonymousClass2(attempt$iv), 7, null);
                    }
                    RawResponse p3 = rawResponseCopy$default;
                    httpSupport.requireProxyAccepted(p3);
                    return rawResponseCopy$default;
                }
                call$iv.finish("error", (ModelReply) null);
                rawResponseCopy$default = response$iv;
                RawResponse p4 = rawResponseCopy$default;
                httpSupport.requireProxyAccepted(p4);
                return rawResponseCopy$default;
            case 1:
                HttpSupport httpSupport6 = (HttpSupport) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                httpSupport = httpSupport6;
                obj4 = $result;
                rawResponseCopy$default = (RawResponse) obj4;
                RawResponse p5 = rawResponseCopy$default;
                httpSupport.requireProxyAccepted(p5);
                return rawResponseCopy$default;
            case 2:
                HttpSupport httpSupport7 = (HttpSupport) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                httpSupport = httpSupport7;
                obj3 = $result;
                rawResponseCopy$default = (RawResponse) obj3;
                RawResponse p6 = rawResponseCopy$default;
                httpSupport.requireProxyAccepted(p6);
                return rawResponseCopy$default;
            case 3:
                HttpSupport httpSupport8 = (HttpSupport) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                httpSupport = httpSupport8;
                obj2 = $result;
                rawResponseCopy$default = (RawResponse) obj2;
                RawResponse p7 = rawResponseCopy$default;
                httpSupport.requireProxyAccepted(p7);
                return rawResponseCopy$default;
            case StepSummary.MAX_FACT_VALUES /* 4 */:
                TraceCall.Attempt attempt$iv2 = (TraceCall.Attempt) anonymousClass1.L$2;
                call$iv = (TraceCall) anonymousClass1.L$1;
                httpSupport = (HttpSupport) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                attempt$iv = attempt$iv2;
                obj = $result;
                response$iv = (RawResponse) obj;
                status = response$iv.getStatus();
                if (200 <= status) {
                    z = false;
                } else {
                    z = false;
                }
                if (!z) {
                    if (response$iv.getBody().length() > 0) {
                        attempt$iv.packet(response$iv.getBody());
                        rawResponseCopy$default = RawResponse.copy$default(response$iv, 0, null, null, new AnonymousClass2(attempt$iv), 7, null);
                    }
                    RawResponse p8 = rawResponseCopy$default;
                    httpSupport.requireProxyAccepted(p8);
                    return rawResponseCopy$default;
                }
                call$iv.finish("error", (ModelReply) null);
                rawResponseCopy$default = response$iv;
                RawResponse p9 = rawResponseCopy$default;
                httpSupport.requireProxyAccepted(p9);
                return rawResponseCopy$default;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void requireProxyAccepted(RawResponse raw) throws ModelError.Proxy {
        if (raw.getStatus() == 407) {
            throw new ModelError.Proxy(ProxyFailure.AuthFailed, null, 2, null);
        }
    }

    public final ModelError networkError(OkHttpClient http, Request req, IOException e) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(e, "e");
        ProxyFailure it = NetProxy.Companion.failure(http, req.url(), e);
        return it != null ? new ModelError.Proxy(it, e) : new ModelError.Network(e);
    }

    private final Object observe(Request req, Function1<? super TraceCall.Attempt, RawResponse> function1, Continuation<? super RawResponse> continuation) {
        Continuation continuation2 = null;
        if (((InferenceRequest) req.tag(InferenceRequest.class)) == null) {
            return function1.invoke((Object) null);
        }
        InlineMarker.mark(3);
        continuation2.getContext();
        throw null;
    }

    /* JADX INFO: renamed from: com.mibot.core.model.HttpSupport$observe$2, reason: invalid class name */
    /* JADX INFO: compiled from: HttpSupport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, TraceCall.Attempt.class, "packet", "packet(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke((String) p1);
            return Unit.INSTANCE;
        }

        public final void invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TraceCall.Attempt) this.receiver).packet(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object countAttempt(Request req, Continuation<? super Unit> continuation) {
        ModelHttpAttempts modelHttpAttempts;
        if (req.tag(InferenceRequest.class) != null && (modelHttpAttempts = continuation.getContext().get(ModelHttpAttempts.Key)) != null) {
            modelHttpAttempts.start();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object executeRaw(OkHttpClient okHttpClient, Request request, TraceCall.Attempt attempt, Continuation<? super RawResponse> continuation) {
        C00041 c00041;
        final Request req;
        final OkHttpClient http;
        final TraceCall.Attempt attempt2;
        if (continuation instanceof C00041) {
            c00041 = (C00041) continuation;
            if ((c00041.label & Integer.MIN_VALUE) != 0) {
                c00041.label -= Integer.MIN_VALUE;
            } else {
                c00041 = new C00041(continuation);
            }
        } else {
            c00041 = new C00041(continuation);
        }
        Object $result = c00041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00041.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                req = request;
                http = okHttpClient;
                c00041.L$0 = http;
                c00041.L$1 = req;
                c00041.L$2 = attempt;
                c00041.label = 1;
                if (countAttempt(req, c00041) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                attempt2 = attempt;
                break;
                break;
            case 1:
                attempt2 = (TraceCall.Attempt) c00041.L$2;
                req = (Request) c00041.L$1;
                http = (OkHttpClient) c00041.L$0;
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c00041.L$0 = http;
        c00041.L$1 = req;
        c00041.L$2 = attempt2;
        c00041.label = 2;
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted((Continuation) c00041), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation cont = cancellableContinuationImpl;
        final Call call = http.newCall(req);
        cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mibot.core.model.HttpSupport$executeRaw$2$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((Throwable) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable it) {
                call.cancel();
            }
        });
        call.enqueue(new Callback() { // from class: com.mibot.core.model.HttpSupport$executeRaw$2$2
            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cont.isActive()) {
                    Continuation continuation2 = cont;
                    Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(HttpSupport.INSTANCE.networkError(http, req, e))));
                }
            }

            public void onResponse(Call call2, Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = (Closeable) response;
                TraceCall.Attempt attempt3 = attempt2;
                Continuation continuation2 = cont;
                try {
                    Response it = response2;
                    if (attempt3 != null) {
                        attempt3.httpStatus(it.code());
                    }
                    try {
                        int iCode = it.code();
                        String strHeader$default = Response.header$default(it, "retry-after", (String) null, 2, (Object) null);
                        ResponseBody responseBodyBody = it.body();
                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (strString == null) {
                            strString = "";
                        }
                        RawResponse raw = new RawResponse(iCode, strHeader$default, strString, null, 8, null);
                        if (continuation2.isActive()) {
                            Result.Companion companion = Result.Companion;
                            continuation2.resumeWith(Result.constructor-impl(raw));
                        }
                    } catch (IOException e) {
                        if (continuation2.isActive()) {
                            Result.Companion companion2 = Result.Companion;
                            continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(new ModelError.Network(e))));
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
            DebugProbesKt.probeCoroutineSuspended((Continuation) c00041);
        }
        if (result == coroutine_suspended) {
            return coroutine_suspended;
        }
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x012e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0131  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object stream(OkHttpClient http, Request req, Function1<? super String, Boolean> function1, Continuation<? super RawResponse> continuation) throws ModelError.Proxy {
        C00051 c00051;
        HttpSupport httpSupport;
        TraceCall.Attempt attempt$iv;
        TraceCall call$iv;
        Object obj;
        Object objStreamRaw;
        HttpSupport httpSupport2;
        Object objStreamRaw2;
        Object objStreamRaw3;
        RawResponse rawResponseCopy$default;
        RawResponse response$iv;
        int status;
        boolean z;
        if (continuation instanceof C00051) {
            c00051 = (C00051) continuation;
            if ((c00051.label & Integer.MIN_VALUE) != 0) {
                c00051.label -= Integer.MIN_VALUE;
            } else {
                c00051 = new C00051(continuation);
            }
        } else {
            c00051 = new C00051(continuation);
        }
        Object $result = c00051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                InferenceRequest wire$iv = (InferenceRequest) req.tag(InferenceRequest.class);
                if (wire$iv == null) {
                    HttpSupport httpSupport3 = INSTANCE;
                    c00051.L$0 = this;
                    c00051.label = 1;
                    objStreamRaw3 = httpSupport3.streamRaw(http, req, null, function1, c00051);
                    if (objStreamRaw3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    httpSupport2 = this;
                    rawResponseCopy$default = (RawResponse) objStreamRaw3;
                    RawResponse p0 = rawResponseCopy$default;
                    httpSupport2.requireProxyAccepted(p0);
                    return rawResponseCopy$default;
                }
                TraceCall call$iv2 = c00051.getContext().get(TraceCall.Key);
                if (call$iv2 == null) {
                    HttpSupport httpSupport4 = INSTANCE;
                    c00051.L$0 = this;
                    c00051.label = 2;
                    objStreamRaw2 = httpSupport4.streamRaw(http, req, null, function1, c00051);
                    if (objStreamRaw2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    httpSupport2 = this;
                    rawResponseCopy$default = (RawResponse) objStreamRaw2;
                    RawResponse p1 = rawResponseCopy$default;
                    httpSupport2.requireProxyAccepted(p1);
                    return rawResponseCopy$default;
                }
                TraceCall.Attempt attempt$iv2 = call$iv2.sending(wire$iv);
                if (attempt$iv2 == null) {
                    HttpSupport httpSupport5 = INSTANCE;
                    c00051.L$0 = this;
                    c00051.label = 3;
                    objStreamRaw = httpSupport5.streamRaw(http, req, null, function1, c00051);
                    if (objStreamRaw == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    httpSupport2 = this;
                    rawResponseCopy$default = (RawResponse) objStreamRaw;
                    RawResponse p2 = rawResponseCopy$default;
                    httpSupport2.requireProxyAccepted(p2);
                    return rawResponseCopy$default;
                }
                HttpSupport httpSupport6 = INSTANCE;
                c00051.L$0 = this;
                c00051.L$1 = call$iv2;
                c00051.L$2 = attempt$iv2;
                c00051.label = 4;
                httpSupport = this;
                Object objStreamRaw4 = httpSupport6.streamRaw(http, req, attempt$iv2, function1, c00051);
                if (objStreamRaw4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                attempt$iv = attempt$iv2;
                call$iv = call$iv2;
                obj = objStreamRaw4;
                response$iv = (RawResponse) obj;
                status = response$iv.getStatus();
                if (200 <= status || status >= 300) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    if (response$iv.getBody().length() > 0) {
                        attempt$iv.packet(response$iv.getBody());
                        rawResponseCopy$default = RawResponse.copy$default(response$iv, 0, null, null, new AnonymousClass2(attempt$iv), 7, null);
                        httpSupport2 = httpSupport;
                    }
                    RawResponse p3 = rawResponseCopy$default;
                    httpSupport2.requireProxyAccepted(p3);
                    return rawResponseCopy$default;
                }
                call$iv.finish("error", (ModelReply) null);
                httpSupport2 = httpSupport;
                rawResponseCopy$default = response$iv;
                RawResponse p4 = rawResponseCopy$default;
                httpSupport2.requireProxyAccepted(p4);
                return rawResponseCopy$default;
            case 1:
                httpSupport2 = (HttpSupport) c00051.L$0;
                ResultKt.throwOnFailure($result);
                objStreamRaw3 = $result;
                rawResponseCopy$default = (RawResponse) objStreamRaw3;
                RawResponse p5 = rawResponseCopy$default;
                httpSupport2.requireProxyAccepted(p5);
                return rawResponseCopy$default;
            case 2:
                httpSupport2 = (HttpSupport) c00051.L$0;
                ResultKt.throwOnFailure($result);
                objStreamRaw2 = $result;
                rawResponseCopy$default = (RawResponse) objStreamRaw2;
                RawResponse p6 = rawResponseCopy$default;
                httpSupport2.requireProxyAccepted(p6);
                return rawResponseCopy$default;
            case 3:
                httpSupport2 = (HttpSupport) c00051.L$0;
                ResultKt.throwOnFailure($result);
                objStreamRaw = $result;
                rawResponseCopy$default = (RawResponse) objStreamRaw;
                RawResponse p7 = rawResponseCopy$default;
                httpSupport2.requireProxyAccepted(p7);
                return rawResponseCopy$default;
            case StepSummary.MAX_FACT_VALUES /* 4 */:
                TraceCall.Attempt attempt$iv3 = (TraceCall.Attempt) c00051.L$2;
                TraceCall call$iv3 = (TraceCall) c00051.L$1;
                HttpSupport httpSupport7 = (HttpSupport) c00051.L$0;
                ResultKt.throwOnFailure($result);
                httpSupport = httpSupport7;
                call$iv = call$iv3;
                attempt$iv = attempt$iv3;
                obj = $result;
                response$iv = (RawResponse) obj;
                status = response$iv.getStatus();
                if (200 <= status) {
                    z = false;
                } else {
                    z = false;
                }
                if (!z) {
                    if (response$iv.getBody().length() > 0) {
                        attempt$iv.packet(response$iv.getBody());
                        rawResponseCopy$default = RawResponse.copy$default(response$iv, 0, null, null, new AnonymousClass2(attempt$iv), 7, null);
                        httpSupport2 = httpSupport;
                    }
                    RawResponse p8 = rawResponseCopy$default;
                    httpSupport2.requireProxyAccepted(p8);
                    return rawResponseCopy$default;
                }
                call$iv.finish("error", (ModelReply) null);
                httpSupport2 = httpSupport;
                rawResponseCopy$default = response$iv;
                RawResponse p9 = rawResponseCopy$default;
                httpSupport2.requireProxyAccepted(p9);
                return rawResponseCopy$default;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object streamRaw(OkHttpClient okHttpClient, Request request, TraceCall.Attempt attempt, Function1<? super String, Boolean> function1, Continuation<? super RawResponse> continuation) {
        C00061 c00061;
        Request req;
        OkHttpClient http;
        Function1<? super String, Boolean> function2;
        TraceCall.Attempt attempt2;
        if (continuation instanceof C00061) {
            c00061 = (C00061) continuation;
            if ((c00061.label & Integer.MIN_VALUE) != 0) {
                c00061.label -= Integer.MIN_VALUE;
            } else {
                c00061 = new C00061(continuation);
            }
        } else {
            c00061 = new C00061(continuation);
        }
        Object $result = c00061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00061.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                req = request;
                http = okHttpClient;
                c00061.L$0 = http;
                c00061.L$1 = req;
                c00061.L$2 = attempt;
                c00061.L$3 = function1;
                c00061.label = 1;
                if (countAttempt(req, c00061) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function2 = function1;
                attempt2 = attempt;
                break;
                break;
            case 1:
                function2 = (Function1) c00061.L$3;
                attempt2 = (TraceCall.Attempt) c00061.L$2;
                req = (Request) c00061.L$1;
                http = (OkHttpClient) c00061.L$0;
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c00061.L$0 = http;
        c00061.L$1 = req;
        c00061.L$2 = attempt2;
        c00061.L$3 = function2;
        c00061.label = 2;
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted((Continuation) c00061), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation cont = cancellableContinuationImpl;
        final Call call = http.newCall(req);
        cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mibot.core.model.HttpSupport$streamRaw$2$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((Throwable) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable it) {
                call.cancel();
            }
        });
        final OkHttpClient okHttpClient2 = http;
        final Request request2 = req;
        final TraceCall.Attempt attempt3 = attempt2;
        final Function1<? super String, Boolean> function3 = function2;
        call.enqueue(new Callback() { // from class: com.mibot.core.model.HttpSupport$streamRaw$2$2
            public void onFailure(Call call2, IOException e) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cont.isActive()) {
                    Continuation continuation2 = cont;
                    Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(HttpSupport.INSTANCE.networkError(okHttpClient2, request2, e))));
                }
            }

            /* JADX WARN: Code duplicated, block: B:100:0x01ea A[Catch: all -> 0x0213, TryCatch #1 {all -> 0x0213, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x002c, B:16:0x0042, B:18:0x0052, B:23:0x005f, B:25:0x0070, B:30:0x0086, B:32:0x008c, B:37:0x00a0, B:39:0x00a6, B:41:0x00bb, B:46:0x00c8, B:49:0x00e1, B:51:0x00e7, B:53:0x00ed, B:54:0x00f9, B:56:0x00ff, B:74:0x0157, B:76:0x015d, B:78:0x0168, B:82:0x017a, B:85:0x0182, B:89:0x018e, B:90:0x01ac, B:91:0x01ad, B:105:0x020b, B:59:0x0108, B:64:0x011e, B:69:0x012f, B:71:0x0135, B:98:0x01e4, B:100:0x01ea, B:102:0x01f2, B:104:0x01fe, B:92:0x01d3, B:93:0x01de), top: B:115:0x001d }] */
            /* JADX WARN: Code duplicated, block: B:102:0x01f2 A[Catch: all -> 0x0213, TryCatch #1 {all -> 0x0213, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x002c, B:16:0x0042, B:18:0x0052, B:23:0x005f, B:25:0x0070, B:30:0x0086, B:32:0x008c, B:37:0x00a0, B:39:0x00a6, B:41:0x00bb, B:46:0x00c8, B:49:0x00e1, B:51:0x00e7, B:53:0x00ed, B:54:0x00f9, B:56:0x00ff, B:74:0x0157, B:76:0x015d, B:78:0x0168, B:82:0x017a, B:85:0x0182, B:89:0x018e, B:90:0x01ac, B:91:0x01ad, B:105:0x020b, B:59:0x0108, B:64:0x011e, B:69:0x012f, B:71:0x0135, B:98:0x01e4, B:100:0x01ea, B:102:0x01f2, B:104:0x01fe, B:92:0x01d3, B:93:0x01de), top: B:115:0x001d }] */
            /* JADX WARN: Code duplicated, block: B:103:0x01fd  */
            public void onResponse(Call call2, Response response) {
                ModelError.Network network;
                BufferedSource source;
                String line;
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                Response response2 = (Closeable) response;
                TraceCall.Attempt attempt4 = attempt3;
                Continuation continuation2 = cont;
                Function1<String, Boolean> function4 = function3;
                try {
                    Response it = response2;
                    int i = 0;
                    if (attempt4 != null) {
                        attempt4.httpStatus(it.code());
                    }
                    try {
                        int iCode = it.code();
                        String str = "";
                        try {
                            if (!(200 <= iCode && iCode < 300)) {
                                int iCode2 = it.code();
                                String strHeader$default = Response.header$default(it, "retry-after", (String) null, 2, (Object) null);
                                ResponseBody responseBodyBody = it.body();
                                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                                RawResponse error = new RawResponse(iCode2, strHeader$default, strString == null ? "" : strString, null, 8, null);
                                if (continuation2.isActive()) {
                                    Result.Companion companion = Result.Companion;
                                    continuation2.resumeWith(Result.constructor-impl(error));
                                }
                                CloseableKt.closeFinally(response2, (Throwable) null);
                                return;
                            }
                            String strHeader$default2 = Response.header$default(it, "Content-Type", (String) null, 2, (Object) null);
                            if (strHeader$default2 != null && StringsKt.contains(strHeader$default2, "application/json", true)) {
                                if (continuation2.isActive()) {
                                    Continuation continuation3 = continuation2;
                                    int iCode3 = it.code();
                                    String strHeader$default3 = Response.header$default(it, "retry-after", (String) null, 2, (Object) null);
                                    ResponseBody responseBodyBody2 = it.body();
                                    String strString2 = responseBodyBody2 != null ? responseBodyBody2.string() : null;
                                    RawResponse rawResponse = new RawResponse(iCode3, strHeader$default3, strString2 == null ? "" : strString2, null, 8, null);
                                    Result.Companion companion2 = Result.Companion;
                                    continuation3.resumeWith(Result.constructor-impl(rawResponse));
                                }
                                CloseableKt.closeFinally(response2, (Throwable) null);
                                return;
                            }
                            ResponseBody responseBodyBody3 = it.body();
                            try {
                                if (responseBodyBody3 == null || (source = responseBodyBody3.source()) == null) {
                                    throw new ModelError.BadResponse("流式响应没有内容", null, 2, null);
                                }
                                List data = new ArrayList();
                                Ref.IntRef events = new Ref.IntRef();
                                while (continuation2.isActive() && (line = source.readUtf8Line()) != null) {
                                    if (!(line.length() == 0)) {
                                        int i2 = i;
                                        if (StringsKt.startsWith$default(line, "data:", false, 2, (Object) null)) {
                                            data.add(StringsKt.removePrefix(StringsKt.removePrefix(line, "data:"), " "));
                                        }
                                        i = i2;
                                    } else if (onResponse$lambda$0$dispatch(data, events, attempt4, function4)) {
                                        break;
                                    }
                                }
                                if (continuation2.isActive()) {
                                    onResponse$lambda$0$dispatch(data, events, attempt4, function4);
                                    String strHeader$default4 = Response.header$default(it, "Content-Type", (String) null, 2, (Object) null);
                                    boolean eventStream = strHeader$default4 != null && StringsKt.contains(strHeader$default4, "event-stream", true);
                                    if (events.element == 0 && !eventStream) {
                                        String strHeader$default5 = Response.header$default(it, "Content-Type", (String) null, 2, (Object) null);
                                        if (strHeader$default5 != null) {
                                            str = strHeader$default5;
                                        }
                                        throw new ModelError.BadResponse("返回的不是流式内容(Content-Type: " + str + ")", null, 2, null);
                                    }
                                    Result.Companion companion3 = Result.Companion;
                                    continuation2.resumeWith(Result.constructor-impl(new RawResponse(it.code(), Response.header$default(it, "retry-after", (String) null, 2, (Object) null), "", null, 8, null)));
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(response2, (Throwable) null);
                            } catch (Exception e) {
                                e = e;
                                if (continuation2.isActive()) {
                                    Continuation continuation4 = continuation2;
                                    Result.Companion companion4 = Result.Companion;
                                    if (e instanceof IOException) {
                                        network = new ModelError.Network(e);
                                    } else {
                                        network = e;
                                    }
                                    continuation4.resumeWith(Result.constructor-impl(ResultKt.createFailure(network)));
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                    if (continuation2.isActive()) {
                        Continuation continuation5 = continuation2;
                        Result.Companion companion5 = Result.Companion;
                        if (e instanceof IOException) {
                            network = new ModelError.Network(e);
                        } else {
                            network = e;
                        }
                        continuation5.resumeWith(Result.constructor-impl(ResultKt.createFailure(network)));
                    }
                    Unit unit2 = Unit.INSTANCE;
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

            private static final boolean onResponse$lambda$0$dispatch(List<String> list, Ref.IntRef events, TraceCall.Attempt $attempt, Function1<? super String, Boolean> function4) {
                if (list.isEmpty()) {
                    return false;
                }
                events.element++;
                String event = CollectionsKt.joinToString$default(list, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if ($attempt != null) {
                    $attempt.packet(event);
                }
                boolean terminal = ((Boolean) function4.invoke(event)).booleanValue();
                list.clear();
                return terminal;
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended((Continuation) c00061);
        }
        if (result == coroutine_suspended) {
            return coroutine_suspended;
        }
        return result;
    }

    public final Long retryAfterMs(String header) {
        String string;
        Double doubleOrNull;
        if (header == null || (string = StringsKt.trim(header).toString()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) {
            return null;
        }
        double it = doubleOrNull.doubleValue();
        return Long.valueOf((long) (((double) 1000) * it));
    }
}

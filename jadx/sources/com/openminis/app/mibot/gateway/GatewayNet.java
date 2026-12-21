package com.openminis.app.mibot.gateway;

import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkRoute;
import com.openminis.app.network.NetworkRuntime;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.chat.SessionEnteringDots;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Dns;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: GatewayNet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003)*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u000e\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002JV\u0010\u0013\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\rJ\u0016\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\rJ\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\rR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayNet;", "", "<init>", "()V", "base", "Lokhttp3/OkHttpClient;", "getBase", "()Lokhttp3/OkHttpClient;", "base$delegate", "Lkotlin/Lazy;", "isRouted", "", "instanceId", "", "clientFor", "doh", "dohBase", "getDohBase", "dohBase$delegate", "request", "Lcom/openminis/app/mibot/gateway/GatewayNet$Outcome;", "url", "method", "headers", "", "jsonBody", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "describe", "e", "", "classifyError", "Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;", "regionPattern", "Lkotlin/text/Regex;", "isRegionError", "text", "classify", "code", "", "body", "classifyText", "Kind", "Outcome", "DohDns", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class GatewayNet {
    public static final GatewayNet INSTANCE = new GatewayNet();

    /* JADX INFO: renamed from: base$delegate, reason: from kotlin metadata */
    private static final Lazy base = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.gateway.GatewayNet$$ExternalSyntheticLambda0
        public final Object invoke() {
            return GatewayNet.base_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: dohBase$delegate, reason: from kotlin metadata */
    private static final Lazy dohBase = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.gateway.GatewayNet$$ExternalSyntheticLambda1
        public final Object invoke() {
            return GatewayNet.dohBase_delegate$lambda$3();
        }
    });
    private static final Regex regionPattern = new Regex("没有可用的.{0,8}账号|no available account|no account available|region.{0,20}unavailable", RegexOption.IGNORE_CASE);
    public static final int $stable = 8;

    private GatewayNet() {
    }

    /* JADX INFO: compiled from: GatewayNet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "NETWORK", "AUTH", "RATE", "QUOTA", "REGION", "SERVER", "NOT_FOUND", "UNSUPPORTED", "OTHER", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public enum Kind {
        OK,
        NETWORK,
        AUTH,
        RATE,
        QUOTA,
        REGION,
        SERVER,
        NOT_FOUND,
        UNSUPPORTED,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: GatewayNet.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JB\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayNet$Outcome;", "", "kind", "Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;", "code", "", "latencyMs", "", "detail", "", "body", "<init>", "(Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLatencyMs", "()J", "getDetail", "()Ljava/lang/String;", "getBody", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;)Lcom/openminis/app/mibot/gateway/GatewayNet$Outcome;", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Outcome {
        public static final int $stable = 0;
        private final String body;
        private final Integer code;
        private final String detail;
        private final Kind kind;
        private final long latencyMs;

        public static /* synthetic */ Outcome copy$default(Outcome outcome, Kind kind, Integer num, long j, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                kind = outcome.kind;
            }
            if ((i & 2) != 0) {
                num = outcome.code;
            }
            Integer num2 = num;
            if ((i & 4) != 0) {
                j = outcome.latencyMs;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str = outcome.detail;
            }
            String str3 = str;
            if ((i & 16) != 0) {
                str2 = outcome.body;
            }
            return outcome.copy(kind, num2, j2, str3, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getLatencyMs() {
            return this.latencyMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final Outcome copy(Kind kind, Integer code, long latencyMs, String detail, String body) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(detail, "detail");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Outcome(kind, code, latencyMs, detail, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Outcome)) {
                return false;
            }
            Outcome outcome = (Outcome) other;
            return this.kind == outcome.kind && Intrinsics.areEqual(this.code, outcome.code) && this.latencyMs == outcome.latencyMs && Intrinsics.areEqual(this.detail, outcome.detail) && Intrinsics.areEqual(this.body, outcome.body);
        }

        public int hashCode() {
            return (((((((this.kind.hashCode() * 31) + (this.code == null ? 0 : this.code.hashCode())) * 31) + Long.hashCode(this.latencyMs)) * 31) + this.detail.hashCode()) * 31) + this.body.hashCode();
        }

        public String toString() {
            return "Outcome(kind=" + this.kind + ", code=" + this.code + ", latencyMs=" + this.latencyMs + ", detail=" + this.detail + ", body=" + this.body + ")";
        }

        public Outcome(Kind kind, Integer code, long latencyMs, String detail, String body) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(detail, "detail");
            Intrinsics.checkNotNullParameter(body, "body");
            this.kind = kind;
            this.code = code;
            this.latencyMs = latencyMs;
            this.detail = detail;
            this.body = body;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Outcome(Kind kind, Integer num, long j, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str3;
            if ((i & 16) == 0) {
                str3 = str2;
            } else {
                str3 = "";
            }
            this(kind, num, j, str, str3);
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final Integer getCode() {
            return this.code;
        }

        public final long getLatencyMs() {
            return this.latencyMs;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getBody() {
            return this.body;
        }
    }

    private final OkHttpClient getBase() {
        return (OkHttpClient) base.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient base_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(12L, TimeUnit.SECONDS).readTimeout(45L, TimeUnit.SECONDS).callTimeout(60L, TimeUnit.SECONDS).retryOnConnectionFailure(true).build();
    }

    public final boolean isRouted(String instanceId) {
        Object obj;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        String tag = NetworkRuntime.INSTANCE.providerTag(instanceId);
        try {
            Result.Companion companion = Result.Companion;
            GatewayNet gatewayNet = this;
            obj = Result.constructor-impl(Boolean.valueOf(!Intrinsics.areEqual(NetworkRuntime.INSTANCE.getSnapshot().route(tag), NetworkRoute.Direct.INSTANCE)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient clientFor(String instanceId, boolean doh) {
        String it;
        if (instanceId == null || (it = NetworkRuntime.INSTANCE.providerTag(instanceId)) == null) {
            it = "default";
        }
        OkHttpClient b = doh ? getDohBase() : getBase();
        return NetworkHttp.INSTANCE.client(it, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient dohBase_delegate$lambda$3() {
        return INSTANCE.getBase().newBuilder().dns(DohDns.INSTANCE).build();
    }

    private final OkHttpClient getDohBase() {
        return (OkHttpClient) dohBase.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.gateway.GatewayNet$request$2, reason: invalid class name */
    /* JADX INFO: compiled from: GatewayNet.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/gateway/GatewayNet$Outcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.gateway.GatewayNet$request$2", f = "GatewayNet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Outcome>, Object> {
        final /* synthetic */ boolean $doh;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ String $jsonBody;
        final /* synthetic */ String $method;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Map<String, String> map, String str2, String str3, String str4, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$headers = map;
            this.$method = str2;
            this.$jsonBody = str3;
            this.$instanceId = str4;
            this.$doh = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$url, this.$headers, this.$method, this.$jsonBody, this.$instanceId, this.$doh, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Outcome> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    long start = System.nanoTime();
                    try {
                        Request.Builder rb = new Request.Builder().url(this.$url);
                        for (Map.Entry<String, String> entry : this.$headers.entrySet()) {
                            String k = entry.getKey();
                            String v = entry.getValue();
                            rb.header(k, v);
                        }
                        if (Intrinsics.areEqual(this.$method, "POST")) {
                            RequestBody.Companion companion = RequestBody.Companion;
                            String str = this.$jsonBody;
                            if (str == null) {
                                str = "{}";
                            }
                            rb.post(companion.create(str, MediaType.Companion.get("application/json")));
                        } else {
                            rb.get();
                        }
                        Response response = (Closeable) GatewayNet.INSTANCE.clientFor(this.$instanceId, this.$doh).newCall(rb.build()).execute();
                        try {
                            Response resp = response;
                            ResponseBody responseBodyBody = resp.body();
                            String text = responseBodyBody != null ? responseBodyBody.string() : null;
                            String str2 = "";
                            if (text == null) {
                                text = "";
                            }
                            long jNanoTime = (System.nanoTime() - start) / ((long) 1000000);
                            Kind kind = GatewayNet.INSTANCE.classify(resp.code(), text);
                            Integer numBoxInt = Boxing.boxInt(resp.code());
                            int iCode = resp.code();
                            if (kind != Kind.OK) {
                                str2 = ": " + StringsKt.replace$default(StringsKt.take(text, SessionEnteringDots.STAGGER_MS), '\n', ' ', false, 4, (Object) null);
                            }
                            Outcome outcome = new Outcome(kind, numBoxInt, jNanoTime, "HTTP " + iCode + str2, text);
                            CloseableKt.closeFinally(response, (Throwable) null);
                            return outcome;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(response, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                        long ms = (System.nanoTime() - start) / ((long) 1000000);
                        return new Outcome(GatewayNet.INSTANCE.classifyError(e), null, ms, "error: " + GatewayNet.INSTANCE.describe(e), null, 16, null);
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object request(String instanceId, String url, String method, Map<String, String> map, String jsonBody, boolean doh, Continuation<? super Outcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(url, map, method, jsonBody, instanceId, doh, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    public final String describe(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof UnknownHostException) {
            String message = e.getMessage();
            if (message == null) {
                message = "unknown host";
            }
            return "DNS: " + message;
        }
        if (e instanceof SocketTimeoutException) {
            return "timeout";
        }
        if (e instanceof SSLException) {
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = e.getClass().getSimpleName();
            }
            return "TLS: " + message2;
        }
        String it = e.getMessage();
        if (it == null) {
            it = e.getClass().getSimpleName();
        } else {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it == null) {
                it = e.getClass().getSimpleName();
            }
        }
        Intrinsics.checkNotNull(it);
        return it;
    }

    public final Kind classifyError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof IOException) {
            return Kind.NETWORK;
        }
        return e instanceof IllegalArgumentException ? Kind.UNSUPPORTED : Kind.OTHER;
    }

    public final boolean isRegionError(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return regionPattern.containsMatchIn(text);
    }

    public final Kind classify(int code, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String b = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(b, "toLowerCase(...)");
        if (200 <= code && code < 300) {
            return Kind.OK;
        }
        if (isRegionError(body)) {
            return Kind.REGION;
        }
        if (code == 401) {
            return Kind.AUTH;
        }
        if (code == 403 && (StringsKt.contains$default(b, "key", false, 2, (Object) null) || StringsKt.contains$default(b, "auth", false, 2, (Object) null) || StringsKt.contains$default(b, "permission", false, 2, (Object) null) || StringsKt.contains$default(b, "forbidden", false, 2, (Object) null) || StringsKt.isBlank(b))) {
            return Kind.AUTH;
        }
        if (code == 402 || StringsKt.contains$default(b, "insufficient", false, 2, (Object) null) || StringsKt.contains$default(body, "余额", false, 2, (Object) null) || StringsKt.contains$default(b, "balance", false, 2, (Object) null) || (StringsKt.contains$default(b, "quota", false, 2, (Object) null) && code != 429)) {
            return Kind.QUOTA;
        }
        if (code == 429) {
            return Kind.RATE;
        }
        if (code == 404 || StringsKt.contains$default(b, "model_not_found", false, 2, (Object) null) || StringsKt.contains$default(b, "does not exist", false, 2, (Object) null) || StringsKt.contains$default(body, "模型不存在", false, 2, (Object) null)) {
            return Kind.NOT_FOUND;
        }
        if (code == 403) {
            return Kind.AUTH;
        }
        return code >= 500 ? Kind.SERVER : Kind.OTHER;
    }

    public final Kind classifyText(String text) {
        String it;
        List groupValues;
        String str;
        Intrinsics.checkNotNullParameter(text, "text");
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(?:HTTP |\\[|^)(\\d{3})(?:\\]|\\b)"), text, 0, 2, (Object) null);
        boolean z = true;
        Integer code = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = (String) groupValues.get(1)) == null) ? null : StringsKt.toIntOrNull(str);
        String l = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(l, "toLowerCase(...)");
        if (isRegionError(text)) {
            return Kind.REGION;
        }
        if (code != null) {
            return classify(code.intValue(), text);
        }
        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"connection closed", "connection reset", "timeout", "timed out", "unknown host", "unable to resolve", "dns", "tls", "ssl", "handshake", "failed to connect", "network is unreachable", "eof", "refused"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it2.next();
                it = (String) element$iv;
            } while (!StringsKt.contains$default(l, it, false, 2, (Object) null));
        } else {
            z = false;
        }
        if (z) {
            return Kind.NETWORK;
        }
        if (StringsKt.contains$default(l, "rate limit", false, 2, (Object) null) || StringsKt.contains$default(l, "rate-limit", false, 2, (Object) null)) {
            return Kind.RATE;
        }
        return Kind.OTHER;
    }

    /* JADX INFO: compiled from: GatewayNet.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayNet$DohDns;", "Lokhttp3/Dns;", "<init>", "()V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/mibot/gateway/GatewayNet$DohDns$Entry;", "plain", "Lokhttp3/OkHttpClient;", "getPlain", "()Lokhttp3/OkHttpClient;", "plain$delegate", "Lkotlin/Lazy;", "resolvers", "", "lookup", "Ljava/net/InetAddress;", "hostname", "Entry", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class DohDns implements Dns {
        public static final DohDns INSTANCE = new DohDns();
        private static final ConcurrentHashMap<String, Entry> cache = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: plain$delegate, reason: from kotlin metadata */
        private static final Lazy plain = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.gateway.GatewayNet$DohDns$$ExternalSyntheticLambda0
            public final Object invoke() {
                return GatewayNet.DohDns.plain_delegate$lambda$0();
            }
        });
        private static final List<String> resolvers = CollectionsKt.listOf(new String[]{"https://223.5.5.5/resolve?type=1&name=", "https://1.1.1.1/dns-query?type=A&name=", "https://1.0.0.1/dns-query?type=A&name="});
        public static final int $stable = 8;

        /* JADX INFO: compiled from: GatewayNet.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayNet$DohDns$Entry;", "", "at", "", "addrs", "", "Ljava/net/InetAddress;", "<init>", "(JLjava/util/List;)V", "getAt", "()J", "getAddrs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        private static final /* data */ class Entry {
            private final List<InetAddress> addrs;
            private final long at;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Entry copy$default(Entry entry, long j, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = entry.at;
                }
                if ((i & 2) != 0) {
                    list = entry.addrs;
                }
                return entry.copy(j, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getAt() {
                return this.at;
            }

            public final List<InetAddress> component2() {
                return this.addrs;
            }

            public final Entry copy(long at, List<? extends InetAddress> addrs) {
                Intrinsics.checkNotNullParameter(addrs, "addrs");
                return new Entry(at, addrs);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Entry)) {
                    return false;
                }
                Entry entry = (Entry) other;
                return this.at == entry.at && Intrinsics.areEqual(this.addrs, entry.addrs);
            }

            public int hashCode() {
                return (Long.hashCode(this.at) * 31) + this.addrs.hashCode();
            }

            public String toString() {
                return "Entry(at=" + this.at + ", addrs=" + this.addrs + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Entry(long at, List<? extends InetAddress> list) {
                Intrinsics.checkNotNullParameter(list, "addrs");
                this.at = at;
                this.addrs = list;
            }

            public final List<InetAddress> getAddrs() {
                return this.addrs;
            }

            public final long getAt() {
                return this.at;
            }
        }

        private DohDns() {
        }

        private final OkHttpClient getPlain() {
            return (OkHttpClient) plain.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OkHttpClient plain_delegate$lambda$0() {
            return new OkHttpClient.Builder().connectTimeout(6L, TimeUnit.SECONDS).readTimeout(6L, TimeUnit.SECONDS).build();
        }

        public List<InetAddress> lookup(String hostname) {
            int i;
            boolean z;
            Object obj;
            Object objEmptyList;
            Object obj2;
            InetAddress inetAddress;
            Collection destination$iv$iv;
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            String $this$all$iv = hostname;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = 1;
                if (i3 >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv = $this$all$iv.charAt(i3);
                if (((Character.isDigit(element$iv) || element$iv == '.' || element$iv == ':') ? (char) 1 : (char) 0) == 0) {
                    z = false;
                    break;
                }
                i3++;
            }
            if (z) {
                return Dns.SYSTEM.lookup(hostname);
            }
            Entry it = cache.get(hostname);
            if (it != null && System.currentTimeMillis() - it.getAt() < 300000) {
                return it.getAddrs();
            }
            for (String r : resolvers) {
                try {
                    Result.Companion companion = Result.Companion;
                    DohDns $this$lookup_u24lambda_u246 = this;
                    Response response = (Closeable) $this$lookup_u24lambda_u246.getPlain().newCall(new Request.Builder().url(r + hostname).header("Accept", "application/dns-json").build()).execute();
                    try {
                        Response resp = response;
                        ResponseBody responseBodyBody = resp.body();
                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (strString == null) {
                            strString = "";
                        }
                        JSONArray ans = new JSONObject(strString).optJSONArray("Answer");
                        if (ans == null) {
                            objEmptyList = CollectionsKt.emptyList();
                        } else {
                            Iterable $this$mapNotNull$iv = RangesKt.until(i2, ans.length());
                            Collection destination$iv$iv2 = new ArrayList();
                            Collection destination$iv$iv3 = destination$iv$iv2;
                            IntIterator it2 = $this$mapNotNull$iv.iterator();
                            while (it2.hasNext()) {
                                int element$iv$iv$iv = it2.nextInt();
                                JSONObject a = ans.getJSONObject(element$iv$iv$iv);
                                if (a.optInt("type") == i) {
                                    try {
                                        Result.Companion companion2 = Result.Companion;
                                        obj2 = Result.constructor-impl(InetAddress.getByName(a.optString("data")));
                                    } catch (Throwable th) {
                                        Result.Companion companion3 = Result.Companion;
                                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    if (Result.isFailure-impl(obj2)) {
                                        obj2 = null;
                                    }
                                    inetAddress = (InetAddress) obj2;
                                } else {
                                    inetAddress = null;
                                }
                                if (inetAddress != null) {
                                    destination$iv$iv = destination$iv$iv3;
                                    destination$iv$iv.add(inetAddress);
                                } else {
                                    destination$iv$iv = destination$iv$iv3;
                                }
                                destination$iv$iv3 = destination$iv$iv;
                                i = 1;
                            }
                            objEmptyList = (List) destination$iv$iv3;
                        }
                        CloseableKt.closeFinally(response, (Throwable) null);
                        obj = Result.constructor-impl(objEmptyList);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(response, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th4));
                }
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj)) {
                    obj = listEmptyList;
                }
                List<InetAddress> list = (List) obj;
                if (!list.isEmpty()) {
                    cache.put(hostname, new Entry(System.currentTimeMillis(), list));
                    return list;
                }
                i2 = 0;
                i = 1;
            }
            return Dns.SYSTEM.lookup(hostname);
        }
    }
}

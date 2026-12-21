package com.mibot.core.cap.mcp;

import com.mibot.core.oauth.Pkce;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.RestoreWish;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: McpOAuth.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001LB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fJ8\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010#J$\u0010$\u001a\u0004\u0018\u00010%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150'2\u0006\u0010\u001a\u001a\u00020\u001bJ\"\u0010(\u001a\u00020\u00152\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150'2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010)\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015J0\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0082@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f002\u0006\u00101\u001a\u00020\u000fH\u0002J\u001e\u00102\u001a\u0004\u0018\u0001032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f00H\u0082@¢\u0006\u0002\u00105J\u0018\u00106\u001a\u0004\u0018\u0001032\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u000fH\u0002J\u0016\u0010:\u001a\u00020,2\u0006\u00109\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010J\u001e\u0010;\u001a\u00020,2\u0006\u00109\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=H\u0082@¢\u0006\u0002\u0010>J&\u0010?\u001a\u00020,2\u0006\u00109\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020EH\u0082@¢\u0006\u0002\u0010FJ\u0012\u0010G\u001a\u0004\u0018\u0001032\u0006\u0010H\u001a\u00020\u0015H\u0002J\u0010\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/mibot/core/cap/mcp/McpOAuth;", "", "http", "Lokhttp3/OkHttpClient;", "now", "Lkotlin/Function0;", "", "<init>", "(Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function0;)V", "json", "Lkotlinx/serialization/json/Json;", "client", "discover", "Lcom/mibot/core/cap/mcp/McpOAuthServer;", "serverUrl", "Lokhttp3/HttpUrl;", "(Lokhttp3/HttpUrl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/mibot/core/cap/mcp/McpOAuthRegistration;", "server", "redirectUri", "", "clientName", "(Lcom/mibot/core/cap/mcp/McpOAuthServer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorizeUrl", "registration", "attempt", "Lcom/mibot/core/cap/mcp/McpOAuthAttempt;", "resource", "exchange", "Lcom/mibot/core/cap/mcp/McpOAuthTokens;", "code", "(Lcom/mibot/core/cap/mcp/McpOAuthServer;Lcom/mibot/core/cap/mcp/McpOAuthRegistration;Ljava/lang/String;Lcom/mibot/core/cap/mcp/McpOAuthAttempt;Lokhttp3/HttpUrl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "tokens", "(Lcom/mibot/core/cap/mcp/McpOAuthTokens;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCallbackError", "Lcom/mibot/core/cap/mcp/McpOAuthException;", "params", "", "readCode", "newAttempt", "readTokens", "response", "Lcom/mibot/core/cap/mcp/McpOAuth$OAuthHttp;", "tokenEndpoint", "(Lcom/mibot/core/cap/mcp/McpOAuth$OAuthHttp;Lcom/mibot/core/cap/mcp/McpOAuthRegistration;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authServerMetadataUrls", "", "issuer", "fetchMetadata", "Lkotlinx/serialization/json/JsonObject;", "urls", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeResourceMetadata", "requireSafeEndpoint", "", "url", "get", "postForm", "form", "Lokhttp3/FormBody;", "(Lokhttp3/HttpUrl;Lokhttp3/FormBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postJson", "body", "type", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRaw", "request", "Lokhttp3/Request;", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseObject", "text", "isLoopbackHost", "", "host", "OAuthHttp", ObservationKt.CORE_SOURCE}, k = RestoreWish.REVIVE, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
public final class McpOAuth {
    private final OkHttpClient client;
    private final OkHttpClient http;
    private final Json json;
    private final Function0<Long> now;

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$discover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0, 0, RestoreWish.REVIVE, RestoreWish.REVIVE, 2, 2, 2}, l = {81, 87, 92}, m = "discover", n = {"this", "serverUrl", "this", "serverUrl", "this", "serverUrl", "resourceMetadata"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C00101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00101(Continuation<? super C00101> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.discover(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$exchange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0, 0, 0}, l = {163, 163}, m = "exchange", n = {"server", "registration", "resource"}, s = {"L$0", "L$1", "L$2"})
    static final class C00111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00111(Continuation<? super C00111> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.exchange(null, null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$fetchMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0}, l = {247}, m = "fetchMetadata", n = {"this"}, s = {"L$0"})
    static final class C00121 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00121(Continuation<? super C00121> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.fetchMetadata(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$probeResourceMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0}, l = {260, 271}, m = "probeResourceMetadata", n = {"this"}, s = {"L$0"})
    static final class C00131 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00131(Continuation<? super C00131> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.probeResourceMetadata(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0, 0, 0, 0, RestoreWish.REVIVE}, l = {179, 179}, m = "refresh", n = {"tokens", "refresh", "endpoint", "registration", "refresh"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C00141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00141(Continuation<? super C00141> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.refresh(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$register$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpOAuth", f = "McpOAuth.kt", i = {0}, l = {122}, m = "register", n = {"this"}, s = {"L$0"})
    static final class C00151 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00151(Continuation<? super C00151> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpOAuth.this.register(null, null, null, (Continuation) this);
        }
    }

    public McpOAuth(OkHttpClient http, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(function0, "now");
        this.http = http;
        this.now = function0;
        this.json = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.cap.mcp.McpOAuth$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return McpOAuth.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, (Object) null);
        this.client = this.http.newBuilder().callTimeout(20L, TimeUnit.SECONDS).followRedirects(false).followSslRedirects(false).build();
    }

    public /* synthetic */ McpOAuth(OkHttpClient okHttpClient, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m20invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x0109  */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:46:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:58:0x0159 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x015a  */
    /* JADX WARN: Code duplicated, block: B:62:0x015f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0169  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object discover(HttpUrl serverUrl, Continuation<? super McpOAuthServer> continuation) throws McpOAuthException {
        C00101 c00101;
        Object objFetchMetadata;
        McpOAuth mcpOAuth;
        HttpUrl serverUrl2;
        JsonObject resourceMetadata;
        Object objProbeResourceMetadata;
        JsonElement jsonElement;
        JsonArray jsonArray;
        HttpUrl httpUrlBuild;
        Object objFetchMetadata2;
        JsonObject resourceMetadata2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonObject metadata;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive2;
        String contentOrNull2;
        HttpUrl authorization;
        JsonPrimitive jsonPrimitive3;
        String contentOrNull3;
        HttpUrl token;
        HttpUrl registration;
        String scopes;
        String contentOrNull4;
        HttpUrl httpUrl;
        JsonPrimitive jsonPrimitive4;
        String contentOrNull5;
        HttpUrl p0;
        if (continuation instanceof C00101) {
            c00101 = (C00101) continuation;
            if ((c00101.label & Integer.MIN_VALUE) != 0) {
                c00101.label -= Integer.MIN_VALUE;
            } else {
                c00101 = new C00101(continuation);
            }
        } else {
            c00101 = new C00101(continuation);
        }
        Object $result = c00101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00101.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpUrl[] httpUrlArr = new HttpUrl[2];
                httpUrlArr[0] = serverUrl.newBuilder().encodedPath("/.well-known/oauth-protected-resource").query((String) null).build();
                HttpUrl httpUrlBuild2 = serverUrl.newBuilder().encodedPath("/.well-known/oauth-protected-resource" + serverUrl.encodedPath()).query((String) null).build();
                if (((!(serverUrl.encodedPath().length() > 0) || Intrinsics.areEqual(serverUrl.encodedPath(), "/")) ? 0 : 1) == 0) {
                    httpUrlBuild2 = null;
                }
                httpUrlArr[1] = httpUrlBuild2;
                List<HttpUrl> listListOfNotNull = CollectionsKt.listOfNotNull(httpUrlArr);
                c00101.L$0 = this;
                c00101.L$1 = serverUrl;
                c00101.label = 1;
                objFetchMetadata = fetchMetadata(listListOfNotNull, c00101);
                if (objFetchMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mcpOAuth = this;
                serverUrl2 = serverUrl;
                resourceMetadata = (JsonObject) objFetchMetadata;
                if (resourceMetadata == null) {
                    c00101.L$0 = mcpOAuth;
                    c00101.L$1 = serverUrl2;
                    c00101.label = 2;
                    objProbeResourceMetadata = mcpOAuth.probeResourceMetadata(serverUrl2, c00101);
                    if (objProbeResourceMetadata == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    resourceMetadata = (JsonObject) objProbeResourceMetadata;
                }
                if (resourceMetadata != null) {
                    jsonElement = (JsonElement) resourceMetadata.get("authorization_servers");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonArray) {
                    jsonArray = (JsonArray) jsonElement;
                } else {
                    jsonArray = null;
                }
                if (jsonArray != null || (jsonElement2 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray)) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (httpUrlBuild = HttpUrl.Companion.parse(contentOrNull)) == null) {
                    httpUrlBuild = serverUrl2.newBuilder().encodedPath("/").query((String) null).build();
                }
                HttpUrl authServer = httpUrlBuild;
                List<HttpUrl> listAuthServerMetadataUrls = mcpOAuth.authServerMetadataUrls(authServer);
                c00101.L$0 = mcpOAuth;
                c00101.L$1 = serverUrl2;
                c00101.L$2 = resourceMetadata;
                c00101.label = 3;
                objFetchMetadata2 = mcpOAuth.fetchMetadata(listAuthServerMetadataUrls, c00101);
                if (objFetchMetadata2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resourceMetadata2 = resourceMetadata;
                metadata = (JsonObject) objFetchMetadata2;
                if (metadata != null) {
                    throw new McpOAuthException("oauth_server_metadata_missing", null, 2, null);
                }
                jsonElement3 = (JsonElement) metadata.get("authorization_endpoint");
                if (jsonElement3 != null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null || (authorization = HttpUrl.Companion.parse(contentOrNull2)) == null) {
                    throw new McpOAuthException("oauth_authorization_endpoint_missing", null, 2, null);
                }
                JsonElement jsonElement4 = (JsonElement) metadata.get("token_endpoint");
                if (jsonElement4 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null || (token = HttpUrl.Companion.parse(contentOrNull3)) == null) {
                    throw new McpOAuthException("oauth_token_endpoint_missing", null, 2, null);
                }
                mcpOAuth.requireSafeEndpoint(authorization);
                mcpOAuth.requireSafeEndpoint(token);
                JsonElement jsonElement5 = (JsonElement) metadata.get("registration_endpoint");
                if (jsonElement5 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (contentOrNull5 = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null || (p0 = HttpUrl.Companion.parse(contentOrNull5)) == null) {
                    registration = null;
                } else {
                    mcpOAuth.requireSafeEndpoint(p0);
                    registration = p0;
                }
                JsonElement jsonElement6 = resourceMetadata2 != null ? (JsonElement) resourceMetadata2.get("resource") : null;
                JsonPrimitive jsonPrimitive5 = jsonElement6 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement6 : null;
                HttpUrl resource = (jsonPrimitive5 == null || (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null || (httpUrl = HttpUrl.Companion.parse(contentOrNull4)) == null) ? serverUrl2 : httpUrl;
                JsonElement jsonElement7 = resourceMetadata2 != null ? (JsonElement) resourceMetadata2.get("scopes_supported") : null;
                JsonArray jsonArray2 = jsonElement7 instanceof JsonArray ? (JsonArray) jsonElement7 : null;
                if (jsonArray2 != null) {
                    Iterable $this$forEach$iv$iv$iv = (Iterable) jsonArray2;
                    Collection destination$iv$iv = new ArrayList();
                    Iterator it = $this$forEach$iv$iv$iv.iterator();
                    while (it.hasNext()) {
                        String contentOrNull6 = JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement) it.next()));
                        if (contentOrNull6 != null) {
                            destination$iv$iv.add(contentOrNull6);
                        }
                    }
                    Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        if (!StringsKt.isBlank((String) element$iv$iv)) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    String it2 = CollectionsKt.joinToString$default((List) destination$iv$iv2, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    if (it2 != null) {
                        scopes = it2.length() > 0 ? it2 : null;
                    } else {
                        scopes = null;
                    }
                } else {
                    scopes = null;
                }
                return new McpOAuthServer(authorization, token, registration, resource, scopes);
            case RestoreWish.REVIVE /* 1 */:
                serverUrl2 = (HttpUrl) c00101.L$1;
                mcpOAuth = (McpOAuth) c00101.L$0;
                ResultKt.throwOnFailure($result);
                objFetchMetadata = $result;
                resourceMetadata = (JsonObject) objFetchMetadata;
                if (resourceMetadata == null) {
                    c00101.L$0 = mcpOAuth;
                    c00101.L$1 = serverUrl2;
                    c00101.label = 2;
                    objProbeResourceMetadata = mcpOAuth.probeResourceMetadata(serverUrl2, c00101);
                    if (objProbeResourceMetadata == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    resourceMetadata = (JsonObject) objProbeResourceMetadata;
                }
                if (resourceMetadata != null) {
                    jsonElement = (JsonElement) resourceMetadata.get("authorization_servers");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonArray) {
                    jsonArray = (JsonArray) jsonElement;
                } else {
                    jsonArray = null;
                }
                if (jsonArray != null) {
                    httpUrlBuild = serverUrl2.newBuilder().encodedPath("/").query((String) null).build();
                } else {
                    httpUrlBuild = serverUrl2.newBuilder().encodedPath("/").query((String) null).build();
                }
                HttpUrl authServer2 = httpUrlBuild;
                List<HttpUrl> listAuthServerMetadataUrls2 = mcpOAuth.authServerMetadataUrls(authServer2);
                c00101.L$0 = mcpOAuth;
                c00101.L$1 = serverUrl2;
                c00101.L$2 = resourceMetadata;
                c00101.label = 3;
                objFetchMetadata2 = mcpOAuth.fetchMetadata(listAuthServerMetadataUrls2, c00101);
                if (objFetchMetadata2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resourceMetadata2 = resourceMetadata;
                metadata = (JsonObject) objFetchMetadata2;
                if (metadata != null) {
                    throw new McpOAuthException("oauth_server_metadata_missing", null, 2, null);
                }
                jsonElement3 = (JsonElement) metadata.get("authorization_endpoint");
                if (jsonElement3 != null) {
                    break;
                }
                throw new McpOAuthException("oauth_authorization_endpoint_missing", null, 2, null);
            case 2:
                serverUrl2 = (HttpUrl) c00101.L$1;
                mcpOAuth = (McpOAuth) c00101.L$0;
                ResultKt.throwOnFailure($result);
                objProbeResourceMetadata = $result;
                resourceMetadata = (JsonObject) objProbeResourceMetadata;
                if (resourceMetadata != null) {
                    jsonElement = (JsonElement) resourceMetadata.get("authorization_servers");
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonArray) {
                    jsonArray = (JsonArray) jsonElement;
                } else {
                    jsonArray = null;
                }
                if (jsonArray != null) {
                    httpUrlBuild = serverUrl2.newBuilder().encodedPath("/").query((String) null).build();
                } else {
                    httpUrlBuild = serverUrl2.newBuilder().encodedPath("/").query((String) null).build();
                }
                HttpUrl authServer3 = httpUrlBuild;
                List<HttpUrl> listAuthServerMetadataUrls3 = mcpOAuth.authServerMetadataUrls(authServer3);
                c00101.L$0 = mcpOAuth;
                c00101.L$1 = serverUrl2;
                c00101.L$2 = resourceMetadata;
                c00101.label = 3;
                objFetchMetadata2 = mcpOAuth.fetchMetadata(listAuthServerMetadataUrls3, c00101);
                if (objFetchMetadata2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resourceMetadata2 = resourceMetadata;
                metadata = (JsonObject) objFetchMetadata2;
                if (metadata != null) {
                    throw new McpOAuthException("oauth_server_metadata_missing", null, 2, null);
                }
                jsonElement3 = (JsonElement) metadata.get("authorization_endpoint");
                if (jsonElement3 != null) {
                    break;
                }
                throw new McpOAuthException("oauth_authorization_endpoint_missing", null, 2, null);
            case 3:
                resourceMetadata2 = (JsonObject) c00101.L$2;
                serverUrl2 = (HttpUrl) c00101.L$1;
                McpOAuth mcpOAuth2 = (McpOAuth) c00101.L$0;
                ResultKt.throwOnFailure($result);
                mcpOAuth = mcpOAuth2;
                objFetchMetadata2 = $result;
                metadata = (JsonObject) objFetchMetadata2;
                if (metadata != null) {
                    throw new McpOAuthException("oauth_server_metadata_missing", null, 2, null);
                }
                jsonElement3 = (JsonElement) metadata.get("authorization_endpoint");
                if (jsonElement3 != null) {
                    break;
                }
                throw new McpOAuthException("oauth_authorization_endpoint_missing", null, 2, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object register$default(McpOAuth mcpOAuth, McpOAuthServer mcpOAuthServer, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "Omega";
        }
        return mcpOAuth.register(mcpOAuthServer, str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x014f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object register(McpOAuthServer server, String redirectUri, String clientName, Continuation<? super McpOAuthRegistration> continuation) throws McpOAuthException {
        C00151 c00151;
        Object objPostJson;
        McpOAuth mcpOAuth;
        JsonPrimitive jsonPrimitive;
        String it;
        String str;
        JsonPrimitive jsonPrimitive2;
        String it2;
        if (continuation instanceof C00151) {
            c00151 = (C00151) continuation;
            if ((c00151.label & Integer.MIN_VALUE) != 0) {
                c00151.label -= Integer.MIN_VALUE;
            } else {
                c00151 = new C00151(continuation);
            }
        } else {
            c00151 = new C00151(continuation);
        }
        Object $result = c00151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00151.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpUrl endpoint = server.getRegistrationEndpoint();
                if (endpoint == null) {
                    throw new McpOAuthException("oauth_registration_unsupported", null, 2, null);
                }
                requireSafeEndpoint(endpoint);
                JsonObject body = new JsonObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("client_name", JsonElementKt.JsonPrimitive(clientName)), TuplesKt.to("redirect_uris", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive(redirectUri)))), TuplesKt.to("grant_types", new JsonArray(CollectionsKt.listOf(new JsonPrimitive[]{JsonElementKt.JsonPrimitive("authorization_code"), JsonElementKt.JsonPrimitive("refresh_token")}))), TuplesKt.to("response_types", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("code")))), TuplesKt.to("token_endpoint_auth_method", JsonElementKt.JsonPrimitive("none"))}));
                String string = body.toString();
                c00151.L$0 = this;
                c00151.label = 1;
                objPostJson = postJson(endpoint, string, "application/json", c00151);
                if (objPostJson == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mcpOAuth = this;
                break;
                break;
            case RestoreWish.REVIVE /* 1 */:
                mcpOAuth = (McpOAuth) c00151.L$0;
                ResultKt.throwOnFailure($result);
                objPostJson = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OAuthHttp oAuthHttp = (OAuthHttp) objPostJson;
        int status = oAuthHttp.getCode();
        String text = oAuthHttp.getBody();
        if (!(200 <= status && status < 300)) {
            throw new McpOAuthException("oauth_registration_http_" + status, null, 2, null);
        }
        JsonObject root = mcpOAuth.parseObject(text);
        if (root == null) {
            throw new McpOAuthException("oauth_registration_invalid", null, 2, null);
        }
        JsonElement jsonElement = (JsonElement) root.get("client_id");
        if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (it = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            if (!(!StringsKt.isBlank(it))) {
                it = null;
            }
            if (it != null) {
                JsonElement jsonElement2 = (JsonElement) root.get("client_secret");
                if (jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (it2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                    str = null;
                } else if (StringsKt.isBlank(it2) ? false : true) {
                    str = it2;
                } else {
                    str = null;
                }
                return new McpOAuthRegistration(it, str);
            }
        }
        throw new McpOAuthException("oauth_registration_no_client", null, 2, null);
    }

    public final String authorizeUrl(McpOAuthServer server, McpOAuthRegistration registration, McpOAuthAttempt attempt, HttpUrl resource) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(registration, "registration");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        HttpUrl.Builder $this$authorizeUrl_u24lambda_u248 = server.getAuthorizationEndpoint().newBuilder().addQueryParameter("response_type", "code").addQueryParameter("client_id", registration.getClientId()).addQueryParameter("redirect_uri", attempt.getRedirectUri()).addQueryParameter("code_challenge", attempt.getChallenge()).addQueryParameter("code_challenge_method", "S256").addQueryParameter("state", attempt.getState());
        if (resource != null) {
            $this$authorizeUrl_u24lambda_u248.addQueryParameter("resource", resource.toString());
        }
        String it = server.getScope();
        if (it != null) {
            $this$authorizeUrl_u24lambda_u248.addQueryParameter("scope", it);
        }
        return $this$authorizeUrl_u24lambda_u248.build().toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object exchange(McpOAuthServer server, McpOAuthRegistration registration, String code, McpOAuthAttempt attempt, HttpUrl httpUrl, Continuation<? super McpOAuthTokens> continuation) throws McpOAuthException {
        C00111 c00111;
        McpOAuth mcpOAuth;
        HttpUrl resource;
        Object objPostForm;
        McpOAuthRegistration registration2;
        McpOAuthServer server2;
        if (continuation instanceof C00111) {
            c00111 = (C00111) continuation;
            if ((c00111.label & Integer.MIN_VALUE) != 0) {
                c00111.label -= Integer.MIN_VALUE;
            } else {
                c00111 = new C00111(continuation);
            }
        } else {
            c00111 = new C00111(continuation);
        }
        Object $result = c00111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mcpOAuth = this;
                resource = httpUrl;
                FormBody.Builder $this$exchange_u24lambda_u2412 = new FormBody.Builder((Charset) null, 1, (DefaultConstructorMarker) null).add("grant_type", "authorization_code").add("code", code).add("redirect_uri", attempt.getRedirectUri()).add("client_id", registration.getClientId()).add("code_verifier", attempt.getVerifier());
                if (resource != null) {
                    $this$exchange_u24lambda_u2412.add("resource", resource.toString());
                }
                FormBody form = $this$exchange_u24lambda_u2412.build();
                HttpUrl tokenEndpoint = server.getTokenEndpoint();
                c00111.L$0 = server;
                c00111.L$1 = registration;
                c00111.L$2 = resource;
                c00111.L$3 = mcpOAuth;
                c00111.label = 1;
                objPostForm = mcpOAuth.postForm(tokenEndpoint, form, c00111);
                if (objPostForm == coroutine_suspended) {
                    return coroutine_suspended;
                }
                registration2 = registration;
                server2 = server;
                break;
                break;
            case RestoreWish.REVIVE /* 1 */:
                mcpOAuth = (McpOAuth) c00111.L$3;
                HttpUrl resource2 = (HttpUrl) c00111.L$2;
                McpOAuthRegistration registration3 = (McpOAuthRegistration) c00111.L$1;
                McpOAuthServer server3 = (McpOAuthServer) c00111.L$0;
                ResultKt.throwOnFailure($result);
                resource = resource2;
                registration2 = registration3;
                server2 = server3;
                objPostForm = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HttpUrl tokenEndpoint2 = server2.getTokenEndpoint();
        c00111.L$0 = null;
        c00111.L$1 = null;
        c00111.L$2 = null;
        c00111.L$3 = null;
        c00111.label = 2;
        Object tokens = mcpOAuth.readTokens((OAuthHttp) objPostForm, registration2, tokenEndpoint2, resource, c00111);
        if (tokens == coroutine_suspended) {
            return coroutine_suspended;
        }
        return tokens;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:39:0x0103  */
    /* JADX WARN: Code duplicated, block: B:42:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object refresh(McpOAuthTokens tokens, Continuation<? super McpOAuthTokens> continuation) throws McpOAuthException {
        C00141 c00141;
        McpOAuth mcpOAuth;
        McpOAuthRegistration registration;
        Object objPostForm;
        String refresh;
        HttpUrl httpUrl;
        McpOAuthTokens tokens2;
        String resource;
        HttpUrl httpUrl2;
        Object tokens3;
        String refreshToken;
        String str;
        if (continuation instanceof C00141) {
            c00141 = (C00141) continuation;
            if ((c00141.label & Integer.MIN_VALUE) != 0) {
                c00141.label -= Integer.MIN_VALUE;
            } else {
                c00141 = new C00141(continuation);
            }
        } else {
            c00141 = new C00141(continuation);
        }
        Object $result = c00141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00141.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mcpOAuth = this;
                String refresh2 = tokens.getRefreshToken();
                if (refresh2 != null) {
                    if (!(!StringsKt.isBlank(refresh2))) {
                        refresh2 = null;
                    }
                    if (refresh2 != null) {
                        HttpUrl endpoint = HttpUrl.Companion.parse(tokens.getTokenEndpoint());
                        if (endpoint == null) {
                            throw new McpOAuthException("oauth_token_endpoint_invalid", null, 2, null);
                        }
                        mcpOAuth.requireSafeEndpoint(endpoint);
                        FormBody.Builder $this$refresh_u24lambda_u2416 = new FormBody.Builder((Charset) null, 1, (DefaultConstructorMarker) null).add("grant_type", "refresh_token").add("refresh_token", refresh2).add("client_id", tokens.getClientId());
                        String it = tokens.getClientSecret();
                        if (it != null) {
                            $this$refresh_u24lambda_u2416.add("client_secret", it);
                        }
                        String it2 = tokens.getResource();
                        if (it2 != null) {
                            $this$refresh_u24lambda_u2416.add("resource", it2);
                        }
                        FormBody form = $this$refresh_u24lambda_u2416.build();
                        registration = new McpOAuthRegistration(tokens.getClientId(), tokens.getClientSecret());
                        c00141.L$0 = tokens;
                        c00141.L$1 = refresh2;
                        c00141.L$2 = endpoint;
                        c00141.L$3 = registration;
                        c00141.L$4 = mcpOAuth;
                        c00141.label = 1;
                        objPostForm = mcpOAuth.postForm(endpoint, form, c00141);
                        if (objPostForm == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        refresh = refresh2;
                        httpUrl = endpoint;
                        tokens2 = tokens;
                        OAuthHttp oAuthHttp = (OAuthHttp) objPostForm;
                        resource = tokens2.getResource();
                        if (resource != null) {
                            httpUrl2 = HttpUrl.Companion.parse(resource);
                        } else {
                            httpUrl2 = null;
                        }
                        c00141.L$0 = refresh;
                        c00141.L$1 = null;
                        c00141.L$2 = null;
                        c00141.L$3 = null;
                        c00141.L$4 = null;
                        c00141.label = 2;
                        tokens3 = mcpOAuth.readTokens(oAuthHttp, registration, httpUrl, httpUrl2, c00141);
                        if (tokens3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        McpOAuthTokens next = (McpOAuthTokens) tokens3;
                        refreshToken = next.getRefreshToken();
                        if (refreshToken == null) {
                            str = refresh;
                        } else {
                            str = refreshToken;
                        }
                        return McpOAuthTokens.copy$default(next, null, str, null, null, null, null, null, 125, null);
                    }
                }
                throw new McpOAuthException("oauth_refresh_missing", null, 2, null);
            case RestoreWish.REVIVE /* 1 */:
                mcpOAuth = (McpOAuth) c00141.L$4;
                McpOAuthRegistration registration2 = (McpOAuthRegistration) c00141.L$3;
                HttpUrl endpoint2 = (HttpUrl) c00141.L$2;
                String refresh3 = (String) c00141.L$1;
                McpOAuthTokens tokens4 = (McpOAuthTokens) c00141.L$0;
                ResultKt.throwOnFailure($result);
                registration = registration2;
                httpUrl = endpoint2;
                objPostForm = $result;
                tokens2 = tokens4;
                refresh = refresh3;
                OAuthHttp oAuthHttp2 = (OAuthHttp) objPostForm;
                resource = tokens2.getResource();
                if (resource != null) {
                    httpUrl2 = HttpUrl.Companion.parse(resource);
                } else {
                    httpUrl2 = null;
                }
                c00141.L$0 = refresh;
                c00141.L$1 = null;
                c00141.L$2 = null;
                c00141.L$3 = null;
                c00141.L$4 = null;
                c00141.label = 2;
                tokens3 = mcpOAuth.readTokens(oAuthHttp2, registration, httpUrl, httpUrl2, c00141);
                if (tokens3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                McpOAuthTokens next2 = (McpOAuthTokens) tokens3;
                refreshToken = next2.getRefreshToken();
                if (refreshToken == null) {
                    str = refresh;
                } else {
                    str = refreshToken;
                }
                return McpOAuthTokens.copy$default(next2, null, str, null, null, null, null, null, 125, null);
            case 2:
                String refresh4 = (String) c00141.L$0;
                ResultKt.throwOnFailure($result);
                refresh = refresh4;
                tokens3 = $result;
                McpOAuthTokens next3 = (McpOAuthTokens) tokens3;
                refreshToken = next3.getRefreshToken();
                if (refreshToken == null) {
                    str = refresh;
                } else {
                    str = refreshToken;
                }
                return McpOAuthTokens.copy$default(next3, null, str, null, null, null, null, null, 125, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final McpOAuthException readCallbackError(Map<String, String> params, McpOAuthAttempt attempt) {
        String strTake;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        String state = params.get("state");
        if (!Intrinsics.areEqual(state, attempt.getState())) {
            return new McpOAuthException("oauth_state_mismatch", null, 2, null);
        }
        String code = params.get("code");
        if (code == null || StringsKt.isBlank(code)) {
            code = null;
        }
        if (code != null) {
            return null;
        }
        String str = params.get("error");
        if (str == null || (strTake = StringsKt.take(str, 40)) == null) {
            strTake = "no_code";
        }
        return new McpOAuthException("oauth_denied_" + strTake, null, 2, null);
    }

    public final String readCode(Map<String, String> params, McpOAuthAttempt attempt) throws McpOAuthException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if (!Intrinsics.areEqual(params.get("state"), attempt.getState())) {
            throw new McpOAuthException("oauth_state_mismatch", null, 2, null);
        }
        String it = params.get("code");
        if (it != null) {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                return it;
            }
        }
        throw new McpOAuthException("oauth_no_code", null, 2, null);
    }

    public final McpOAuthAttempt newAttempt(String redirectUri) {
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new McpOAuthAttempt(Pkce.INSTANCE.state(), Pkce.verifier$default(Pkce.INSTANCE, 0, 1, (Object) null), redirectUri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:71:0x013b  */
    public final Object readTokens(OAuthHttp response, McpOAuthRegistration registration, HttpUrl tokenEndpoint, HttpUrl resource, Continuation<? super McpOAuthTokens> continuation) throws McpOAuthException {
        Object obj;
        String it;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        String it2;
        Long lBoxLong;
        JsonPrimitive jsonPrimitive3;
        String it3;
        JsonPrimitive jsonPrimitive4;
        int code = response.getCode();
        if (!(200 <= code && code < 300)) {
            try {
                Result.Companion companion = Result.Companion;
                McpOAuth $this$readTokens_u24lambda_u2421 = this;
                JsonObject object = $this$readTokens_u24lambda_u2421.parseObject(response.getBody());
                obj = Result.constructor-impl((object == null || (jsonElement = (JsonElement) object.get("error")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String error = (String) obj;
            int code2 = response.getCode();
            if (error == null || (it = "_" + error) == null) {
                it = "";
            }
            throw new McpOAuthException("oauth_token_http_" + code2 + it, null, 2, null);
        }
        JsonObject root = parseObject(response.getBody());
        if (root == null) {
            throw new McpOAuthException("oauth_token_invalid", null, 2, null);
        }
        JsonElement jsonElement2 = (JsonElement) root.get("access_token");
        if (jsonElement2 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (it2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
            String access = !StringsKt.isBlank(it2) ? it2 : null;
            if (access != null) {
                JsonElement jsonElement3 = (JsonElement) root.get("expires_in");
                Long expiresIn = (jsonElement3 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? null : JsonElementKt.getLongOrNull(jsonPrimitive4);
                JsonElement jsonElement4 = (JsonElement) root.get("refresh_token");
                String str = (jsonElement4 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (it3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null || StringsKt.isBlank(it3)) ? null : it3;
                if (expiresIn != null) {
                    long it4 = expiresIn.longValue();
                    Long l = it4 > 0 ? expiresIn : null;
                    if (l != null) {
                        long it5 = l.longValue();
                        lBoxLong = Boxing.boxLong((((Number) this.now.invoke()).longValue() + (((long) 1000) * it5)) - ((long) 30000));
                    } else {
                        lBoxLong = null;
                    }
                } else {
                    lBoxLong = null;
                }
                return new McpOAuthTokens(access, str, lBoxLong, registration.getClientId(), registration.getClientSecret(), tokenEndpoint.toString(), resource != null ? resource.toString() : null);
            }
        }
        throw new McpOAuthException("oauth_token_missing", null, 2, null);
    }

    private final List<HttpUrl> authServerMetadataUrls(HttpUrl issuer) {
        String path = StringsKt.trimEnd(issuer.encodedPath(), new char[]{'/'});
        HttpUrl[] httpUrlArr = new HttpUrl[3];
        httpUrlArr[0] = authServerMetadataUrls$at(issuer, "/.well-known/oauth-authorization-server" + path);
        httpUrlArr[1] = authServerMetadataUrls$at(issuer, "/.well-known/openid-configuration" + path);
        httpUrlArr[2] = path.length() == 0 ? null : authServerMetadataUrls$at(issuer, path + "/.well-known/openid-configuration");
        return CollectionsKt.listOfNotNull(httpUrlArr);
    }

    private static final HttpUrl authServerMetadataUrls$at(HttpUrl $issuer, String p) {
        return $issuer.newBuilder().encodedPath(p).query((String) null).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007d -> B:46:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetchMetadata(java.util.List<okhttp3.HttpUrl> r10, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonObject> r11) throws com.mibot.core.cap.mcp.McpOAuthException {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.mibot.core.cap.mcp.McpOAuth.C00121
            if (r0 == 0) goto L14
            r0 = r11
            com.mibot.core.cap.mcp.McpOAuth$fetchMetadata$1 r0 = (com.mibot.core.cap.mcp.McpOAuth.C00121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.mibot.core.cap.mcp.McpOAuth$fetchMetadata$1 r0 = new com.mibot.core.cap.mcp.McpOAuth$fetchMetadata$1
            r0.<init>(r11)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            r4 = 1
            switch(r3) {
                case 0: goto L3f;
                case 1: goto L2d;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L2d:
            java.lang.Object r10 = r0.L$1
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r3 = r0.L$0
            com.mibot.core.cap.mcp.McpOAuth r3 = (com.mibot.core.cap.mcp.McpOAuth) r3
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.io.IOException -> L3c
            r5 = r3
            r3 = r2
            r2 = r1
            goto L81
        L3c:
            r5 = move-exception
            goto La5
        L3f:
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r9
            java.util.Iterator r5 = r10.iterator()
            r10 = r5
        L48:
            boolean r5 = r10.hasNext()
            r6 = 0
            if (r5 == 0) goto La6
            java.lang.Object r5 = r10.next()
            okhttp3.HttpUrl r5 = (okhttp3.HttpUrl) r5
            boolean r7 = r5.isHttps()
            if (r7 != 0) goto L6f
            java.lang.String r7 = r5.host()
            boolean r7 = r3.isLoopbackHost(r7)
            if (r7 == 0) goto L66
            goto L6f
        L66:
            com.mibot.core.cap.mcp.McpOAuthException r10 = new com.mibot.core.cap.mcp.McpOAuthException
            java.lang.String r2 = "oauth_insecure_endpoint"
            r3 = 2
            r10.<init>(r2, r6, r3, r6)
            throw r10
        L6f:
            r0.L$0 = r3     // Catch: java.io.IOException -> L3c
            r0.L$1 = r10     // Catch: java.io.IOException -> L3c
            r0.label = r4     // Catch: java.io.IOException -> L3c
            java.lang.Object r6 = r3.get(r5, r0)     // Catch: java.io.IOException -> L3c
            if (r6 != r2) goto L7d
            return r2
        L7d:
            r5 = r3
            r3 = r2
            r2 = r1
            r1 = r6
        L81:
            com.mibot.core.cap.mcp.McpOAuth$OAuthHttp r1 = (com.mibot.core.cap.mcp.McpOAuth.OAuthHttp) r1     // Catch: java.io.IOException -> La1
            int r6 = r1.getCode()
            r7 = 200(0xc8, float:2.8E-43)
            r8 = 0
            if (r7 > r6) goto L92
            r7 = 300(0x12c, float:4.2E-43)
            if (r6 >= r7) goto L92
            r8 = r4
        L92:
            if (r8 == 0) goto L9d
            java.lang.String r10 = r1.getBody()
            kotlinx.serialization.json.JsonObject r10 = r5.parseObject(r10)
            return r10
        L9d:
            r1 = r2
            r2 = r3
            r3 = r5
            goto L48
        La1:
            r1 = move-exception
            r1 = r2
            r2 = r3
            r3 = r5
        La5:
            goto L48
        La6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.mcp.McpOAuth.fetchMetadata(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object probeResourceMetadata(HttpUrl serverUrl, Continuation<? super JsonObject> continuation) throws McpOAuthException {
        C00131 c00131;
        McpOAuth mcpOAuth;
        Object objExecuteRaw;
        String header;
        MatchResult match;
        if (continuation instanceof C00131) {
            c00131 = (C00131) continuation;
            if ((c00131.label & Integer.MIN_VALUE) != 0) {
                c00131.label -= Integer.MIN_VALUE;
            } else {
                c00131 = new C00131(continuation);
            }
        } else {
            c00131 = new C00131(continuation);
        }
        Object $result = c00131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00131.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mcpOAuth = this;
                    Request requestBuild = new Request.Builder().url(serverUrl).header("Accept", "application/json, text/event-stream").get().build();
                    c00131.L$0 = mcpOAuth;
                    c00131.label = 1;
                    objExecuteRaw = mcpOAuth.executeRaw(requestBuild, c00131);
                    if (objExecuteRaw == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case RestoreWish.REVIVE /* 1 */:
                    McpOAuth mcpOAuth2 = (McpOAuth) c00131.L$0;
                    ResultKt.throwOnFailure($result);
                    mcpOAuth = mcpOAuth2;
                    objExecuteRaw = $result;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            OAuthHttp response = (OAuthHttp) objExecuteRaw;
            if (response.getCode() != 401 || (header = response.getHeaders().get("WWW-Authenticate")) == null || (match = Regex.find$default(new Regex("resource_metadata=(?:\"([^\"]+)\"|([^,\\s]+))"), header, 0, 2, (Object) null)) == null) {
                return null;
            }
            HttpUrl.Companion companion = HttpUrl.Companion;
            CharSequence charSequence = (CharSequence) match.getGroupValues().get(1);
            if (charSequence.length() == 0) {
                charSequence = (String) match.getGroupValues().get(2);
            }
            HttpUrl url = companion.parse((String) charSequence);
            if (url == null) {
                return null;
            }
            List<HttpUrl> listListOf = CollectionsKt.listOf(url);
            c00131.L$0 = null;
            c00131.label = 2;
            Object objFetchMetadata = mcpOAuth.fetchMetadata(listListOf, c00131);
            if (objFetchMetadata == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objFetchMetadata;
        } catch (IOException e) {
            return null;
        }
    }

    private final void requireSafeEndpoint(HttpUrl url) throws McpOAuthException {
        if (url.isHttps() || isLoopbackHost(url.host())) {
        } else {
            throw new McpOAuthException("oauth_insecure_endpoint", null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object get(HttpUrl url, Continuation<? super OAuthHttp> continuation) {
        return executeRaw(new Request.Builder().url(url).header("Accept", "application/json").get().build(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object postForm(HttpUrl url, FormBody form, Continuation<? super OAuthHttp> continuation) {
        return executeRaw(new Request.Builder().url(url).header("Accept", "application/json").post((RequestBody) form).build(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object postJson(HttpUrl url, String body, String type, Continuation<? super OAuthHttp> continuation) {
        return executeRaw(new Request.Builder().url(url).header("Accept", "application/json").post(RequestBody.Companion.create(body, MediaType.Companion.get(type))).build(), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpOAuth$executeRaw$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/mcp/McpOAuth$OAuthHttp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpOAuth$executeRaw$2", f = "McpOAuth.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OAuthHttp>, Object> {
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return McpOAuth.this.new AnonymousClass2(this.$request, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OAuthHttp> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Response response = (Closeable) McpOAuth.this.client.newCall(this.$request).execute();
                    try {
                        Response it = response;
                        int iCode = it.code();
                        ResponseBody responseBodyBody = it.body();
                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (strString == null) {
                            strString = "";
                        }
                        OAuthHttp oAuthHttp = new OAuthHttp(iCode, strString, it.headers());
                        CloseableKt.closeFinally(response, (Throwable) null);
                        return oAuthHttp;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeRaw(Request request, Continuation<? super OAuthHttp> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(request, null), continuation);
    }

    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/mcp/McpOAuth$OAuthHttp;", "", "code", "", "body", "", "headers", "Lokhttp3/Headers;", "<init>", "(ILjava/lang/String;Lokhttp3/Headers;)V", "getCode", "()I", "getBody", "()Ljava/lang/String;", "getHeaders", "()Lokhttp3/Headers;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = RestoreWish.REVIVE, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    private static final /* data */ class OAuthHttp {
        private final String body;
        private final int code;
        private final Headers headers;

        public static /* synthetic */ OAuthHttp copy$default(OAuthHttp oAuthHttp, int i, String str, Headers headers, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = oAuthHttp.code;
            }
            if ((i2 & 2) != 0) {
                str = oAuthHttp.body;
            }
            if ((i2 & 4) != 0) {
                headers = oAuthHttp.headers;
            }
            return oAuthHttp.copy(i, str, headers);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Headers getHeaders() {
            return this.headers;
        }

        public final OAuthHttp copy(int code, String body, Headers headers) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new OAuthHttp(code, body, headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OAuthHttp)) {
                return false;
            }
            OAuthHttp oAuthHttp = (OAuthHttp) other;
            return this.code == oAuthHttp.code && Intrinsics.areEqual(this.body, oAuthHttp.body) && Intrinsics.areEqual(this.headers, oAuthHttp.headers);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.code) * 31) + this.body.hashCode()) * 31) + this.headers.hashCode();
        }

        public String toString() {
            return "OAuthHttp(code=" + this.code + ", body=" + this.body + ", headers=" + this.headers + ")";
        }

        public OAuthHttp(int code, String body, Headers headers) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.code = code;
            this.body = body;
            this.headers = headers;
        }

        public final String getBody() {
            return this.body;
        }

        public final int getCode() {
            return this.code;
        }

        public final Headers getHeaders() {
            return this.headers;
        }
    }

    private final JsonObject parseObject(String text) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            McpOAuth $this$parseObject_u24lambda_u2428 = this;
            JsonObject toJsonElement = $this$parseObject_u24lambda_u2428.json.parseToJsonElement(text);
            obj = Result.constructor-impl(toJsonElement instanceof JsonObject ? toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final boolean isLoopbackHost(String host) {
        return Intrinsics.areEqual(host, "localhost") || Intrinsics.areEqual(host, "127.0.0.1") || Intrinsics.areEqual(host, "::1") || Intrinsics.areEqual(host, "[::1]");
    }
}

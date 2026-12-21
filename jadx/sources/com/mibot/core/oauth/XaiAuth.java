package com.mibot.core.oauth;

import com.mibot.core.memory.MemoryContext;
import com.mibot.core.model.HttpSupport;
import com.mibot.core.model.ModelError;
import com.mibot.core.model.RawResponse;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: XaiAuth.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 22\u00020\u0001:\u00012BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013Jl\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u00172$\b\u0002\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010#J\f\u0010$\u001a\u00020\u001a*\u00020\u001aH\u0002J,\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&2\b\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010(\u001a\u00020)H\u0082@¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010.J\u0012\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/mibot/core/oauth/XaiAuth;", "", "http", "Lokhttp3/OkHttpClient;", "issuer", "", "clientId", "issuerHosts", "", "verifyHosts", "now", "Lkotlin/Function0;", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Lkotlin/jvm/functions/Function0;)V", "json", "Lkotlinx/serialization/json/Json;", "discover", "Lcom/mibot/core/oauth/XaiEndpoints;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signIn", "Lcom/mibot/core/oauth/AccountSession;", "openBrowser", "Lkotlin/Function1;", "", "onChallenge", "Lcom/mibot/core/oauth/DeviceChallenge;", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "clock", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "Lcom/mibot/core/oauth/OauthTokenResult;", "session", "(Lcom/mibot/core/oauth/AccountSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withVerifiedHosts", "identity", "Lkotlin/Pair;", "userinfoUrl", "tokens", "Lcom/mibot/core/oauth/OauthTokens;", "(Ljava/lang/String;Lcom/mibot/core/oauth/OauthTokens;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lcom/mibot/core/model/RawResponse;", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "body", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XaiAuth {
    public static final String API_BASE = "https://api.x.ai/v1";
    public static final String CLIENT_ID = "b1a00492-073a-47ea-816f-4c329264a828";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FALLBACK_VERIFY = "https://accounts.x.ai/oauth2/device";
    public static final String HOST = "auth.x.ai";
    public static final String ISSUER = "https://auth.x.ai";
    public static final String PROVIDER = "xai";
    public static final String SCOPES = "openid profile email offline_access grok-cli:access api:access";
    public static final String SCOPE_API = "api:access";
    public static final String SCOPE_CLI = "grok-cli:access";
    private final String clientId;
    private final OkHttpClient http;
    private final String issuer;
    private final Set<String> issuerHosts;
    private final Json json;
    private final Function0<Long> now;
    private final Set<String> verifyHosts;

    /* JADX INFO: renamed from: com.mibot.core.oauth.XaiAuth$discover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = MemoryContext.MAX_PROCEDURES, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.XaiAuth", f = "XaiAuth.kt", i = {0}, l = {37}, m = "discover", n = {"this"}, s = {"L$0"})
    static final class C00031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00031(Continuation<? super C00031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.discover((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.XaiAuth$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = MemoryContext.MAX_PROCEDURES, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.XaiAuth", f = "XaiAuth.kt", i = {}, l = {158}, m = "get", n = {}, s = {})
    static final class C00041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00041(Continuation<? super C00041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.get(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.XaiAuth$identity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = MemoryContext.MAX_PROCEDURES, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.XaiAuth", f = "XaiAuth.kt", i = {0, 0}, l = {137}, m = "identity", n = {"this", "tokens"}, s = {"L$0", "L$1"})
    static final class C00051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00051(Continuation<? super C00051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.identity(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.XaiAuth$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = MemoryContext.MAX_PROCEDURES, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.XaiAuth", f = "XaiAuth.kt", i = {0}, l = {100}, m = "refresh", n = {"this"}, s = {"L$0"})
    static final class C00061 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00061(Continuation<? super C00061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.refresh(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.XaiAuth$signIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = MemoryContext.MAX_PROCEDURES, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.XaiAuth", f = "XaiAuth.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, MemoryContext.MAX_PROCEDURES, MemoryContext.MAX_PROCEDURES, MemoryContext.MAX_PROCEDURES, MemoryContext.MAX_PROCEDURES}, l = {57, 59, 64, 68}, m = "signIn", n = {"this", "openBrowser", "onChallenge", "sleep", "clock", "this", "openBrowser", "onChallenge", "sleep", "clock", "endpoints", "client", "this", "clock", "endpoints", "this", "clock", "endpoints", "tokens"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C00071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00071(Continuation<? super C00071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.signIn(null, null, null, null, (Continuation) this);
        }
    }

    public XaiAuth(OkHttpClient http, String issuer, String clientId, Set<String> set, Set<String> set2, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(set, "issuerHosts");
        Intrinsics.checkNotNullParameter(set2, "verifyHosts");
        Intrinsics.checkNotNullParameter(function0, "now");
        this.http = http;
        this.issuer = issuer;
        this.clientId = clientId;
        this.issuerHosts = set;
        this.verifyHosts = set2;
        this.now = function0;
        this.json = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.oauth.XaiAuth$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return XaiAuth.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, (Object) null);
    }

    public /* synthetic */ XaiAuth(OkHttpClient okHttpClient, String str, String str2, Set set, Set set2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? ISSUER : str, (i & 4) != 0 ? CLIENT_ID : str2, (i & 8) != 0 ? SetsKt.setOf(HOST) : set, (i & 16) != 0 ? SetsKt.setOf(new String[]{HOST, "accounts.x.ai"}) : set2, (i & 32) != 0 ? AnonymousClass1.INSTANCE : function0);
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.XaiAuth$1, reason: invalid class name */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = MemoryContext.MAX_PROCEDURES, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m16invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object discover(Continuation<? super XaiEndpoints> continuation) throws AccountSignInException {
        C00031 c00031;
        Object obj;
        XaiAuth xaiAuth;
        if (continuation instanceof C00031) {
            c00031 = (C00031) continuation;
            if ((c00031.label & Integer.MIN_VALUE) != 0) {
                c00031.label -= Integer.MIN_VALUE;
            } else {
                c00031 = new C00031(continuation);
            }
        } else {
            c00031 = new C00031(continuation);
        }
        Object $result = c00031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00031.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HttpUrl docUrl = OauthUrls.INSTANCE.check(StringsKt.trimEnd(this.issuer, new char[]{'/'}) + "/.well-known/openid-configuration", this.issuerHosts);
                String string = docUrl.toString();
                c00031.L$0 = this;
                c00031.label = 1;
                obj = get(string, c00031);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xaiAuth = this;
                break;
                break;
            case 1:
                xaiAuth = (XaiAuth) c00031.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RawResponse raw = (RawResponse) obj;
        if (raw.getStatus() != 200) {
            throw new AccountSignInException(AccountSignInFailure.Network, "http_" + raw.getStatus(), null, 4, null);
        }
        JsonObject root = xaiAuth.jsonObject(raw.getBody());
        if (root != null) {
            String str = XaiAuthKt.str(root, "issuer");
            String str2 = null;
            String found = str != null ? StringsKt.trimEnd(str, new char[]{'/'}) : null;
            if (Intrinsics.areEqual(found, StringsKt.trimEnd(xaiAuth.issuer, new char[]{'/'}))) {
                String device = XaiAuthKt.str(root, "device_authorization_endpoint");
                if (device != null) {
                    String token = XaiAuthKt.str(root, "token_endpoint");
                    if (token == null) {
                        throw new AccountSignInException(AccountSignInFailure.BadIssuer, "no_token", null, 4, null);
                    }
                    OauthUrls.INSTANCE.check(device, xaiAuth.issuerHosts);
                    OauthUrls.INSTANCE.check(token, xaiAuth.issuerHosts);
                    String it = XaiAuthKt.str(root, "userinfo_endpoint");
                    if (it != null && OauthUrls.INSTANCE.allowed(it, xaiAuth.issuerHosts)) {
                        str2 = it;
                    }
                    String userinfo = str2;
                    return new XaiEndpoints(device, token, userinfo);
                }
                throw new AccountSignInException(AccountSignInFailure.BadIssuer, "no_device", null, 4, null);
            }
            throw new AccountSignInException(AccountSignInFailure.BadIssuer, "issuer", null, 4, null);
        }
        throw new AccountSignInException(AccountSignInFailure.BadIssuer, "discovery", null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object signIn$default(XaiAuth xaiAuth, Function1 function1, Function1 function2, Function2 function3, Function0 function0, Continuation continuation, int i, Object obj) {
        Function2 function4;
        Function0 function5;
        if ((i & 4) == 0) {
            function4 = function3;
        } else {
            function4 = AnonymousClass2.INSTANCE;
        }
        if ((i & 8) == 0) {
            function5 = function0;
        } else {
            function5 = xaiAuth.now;
        }
        return xaiAuth.signIn(function1, function2, function4, function5, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:26:0x0119  */
    /* JADX WARN: Code duplicated, block: B:29:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0152  */
    /* JADX WARN: Code duplicated, block: B:34:0x015d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0168  */
    /* JADX WARN: Code duplicated, block: B:40:0x0172  */
    /* JADX WARN: Code duplicated, block: B:42:0x0181  */
    /* JADX WARN: Code duplicated, block: B:46:0x018c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0195  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:0: B:38:0x016c->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object signIn(Function1<? super String, Unit> function1, Function1<? super DeviceChallenge, Unit> function2, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function3, Function0<Long> function0, Continuation<? super AccountSession> continuation) throws NoWhenBranchMatchedException, AccountSignInException {
        C00071 c00071;
        Function0<Long> function4;
        Object objDiscover;
        XaiAuth xaiAuth;
        Function1<? super String, Unit> function5;
        Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function6;
        Function1<? super DeviceChallenge, Unit> function7;
        XaiEndpoints endpoints;
        DeviceCodeClient client;
        Object objStart;
        Function1<? super String, Unit> function8;
        DeviceCodeClient client2;
        DeviceChallenge challenge;
        String verificationUriComplete;
        Object objAwaitDeviceGrant;
        OauthTokens tokens;
        Object objIdentity;
        OauthTokens tokens2;
        XaiEndpoints endpoints2;
        Function0<Long> function9;
        XaiAuth xaiAuth2;
        Iterable $this$none$iv;
        Iterator it;
        boolean z;
        String it2;
        boolean z2;
        CharSequence charSequence;
        String refreshToken;
        if (continuation instanceof C00071) {
            c00071 = (C00071) continuation;
            if ((c00071.label & Integer.MIN_VALUE) != 0) {
                c00071.label -= Integer.MIN_VALUE;
            } else {
                c00071 = new C00071(continuation);
            }
        } else {
            c00071 = new C00071(continuation);
        }
        Object $result = c00071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00071.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                function4 = function0;
                c00071.L$0 = this;
                c00071.L$1 = function1;
                c00071.L$2 = function2;
                c00071.L$3 = function3;
                c00071.L$4 = function4;
                c00071.label = 1;
                objDiscover = discover(c00071);
                if (objDiscover == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xaiAuth = this;
                function5 = function1;
                function6 = function3;
                function7 = function2;
                endpoints = (XaiEndpoints) objDiscover;
                client = new DeviceCodeClient(xaiAuth.http, endpoints.getDeviceUrl(), endpoints.getTokenUrl(), xaiAuth.clientId, SCOPES, xaiAuth.issuerHosts, null, 64, null);
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function5;
                c00071.L$2 = function7;
                c00071.L$3 = function6;
                c00071.L$4 = function4;
                c00071.L$5 = endpoints;
                c00071.L$6 = client;
                c00071.label = 2;
                objStart = client.start(c00071);
                if (objStart == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function8 = function5;
                client2 = client;
                DeviceGrant published = (DeviceGrant) objStart;
                challenge = xaiAuth.withVerifiedHosts(published.getChallenge());
                function7.invoke(challenge);
                verificationUriComplete = challenge.getVerificationUriComplete();
                if (verificationUriComplete == null) {
                    verificationUriComplete = challenge.getVerificationUri();
                }
                function8.invoke(verificationUriComplete);
                DeviceGrant grant = (DeviceGrant) objStart;
                XaiAuth$signIn$tokens$1 xaiAuth$signIn$tokens$1 = new XaiAuth$signIn$tokens$1(client2, null);
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function4;
                c00071.L$2 = endpoints;
                c00071.L$3 = null;
                c00071.L$4 = null;
                c00071.L$5 = null;
                c00071.L$6 = null;
                c00071.label = 3;
                objAwaitDeviceGrant = DeviceCodeKt.awaitDeviceGrant(grant, function4, function6, xaiAuth$signIn$tokens$1, c00071);
                if (objAwaitDeviceGrant == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokens = (OauthTokens) objAwaitDeviceGrant;
                if (!tokens.getScopes().isEmpty()) {
                    $this$none$iv = tokens.getScopes();
                    if (($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                it2 = (String) element$iv;
                                if (!Intrinsics.areEqual(it2, SCOPE_CLI) || Intrinsics.areEqual(it2, SCOPE_API)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    } else {
                        z = true;
                    }
                    if (z) {
                        throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                    }
                }
                String userinfoUrl = endpoints.getUserinfoUrl();
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function4;
                c00071.L$2 = endpoints;
                c00071.L$3 = tokens;
                c00071.label = 4;
                objIdentity = xaiAuth.identity(userinfoUrl, tokens, c00071);
                if (objIdentity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokens2 = tokens;
                endpoints2 = endpoints;
                function9 = function4;
                xaiAuth2 = xaiAuth;
                Pair who = (Pair) objIdentity;
                charSequence = (CharSequence) who.getFirst();
                if (StringsKt.isBlank(charSequence)) {
                    charSequence = PROVIDER;
                }
                String str = (String) charSequence;
                String str2 = (String) who.getSecond();
                String accessToken = tokens2.getAccessToken();
                refreshToken = tokens2.getRefreshToken();
                if (refreshToken == null) {
                    refreshToken = "";
                }
                return new AccountSession(PROVIDER, str, str2, accessToken, refreshToken, ((Number) function9.invoke()).longValue() + (tokens2.getExpiresInSec() * ((long) 1000)), tokens2.getScopes(), API_BASE, xaiAuth2.clientId, StringsKt.trimEnd(xaiAuth2.issuer, new char[]{'/'}), endpoints2.getTokenUrl());
            case 1:
                Function0<Long> function10 = (Function0) c00071.L$4;
                Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function11 = (Function2) c00071.L$3;
                Function1<? super DeviceChallenge, Unit> function12 = (Function1) c00071.L$2;
                Function1<? super String, Unit> function13 = (Function1) c00071.L$1;
                XaiAuth xaiAuth3 = (XaiAuth) c00071.L$0;
                ResultKt.throwOnFailure($result);
                objDiscover = $result;
                xaiAuth = xaiAuth3;
                function7 = function12;
                function4 = function10;
                function5 = function13;
                function6 = function11;
                endpoints = (XaiEndpoints) objDiscover;
                client = new DeviceCodeClient(xaiAuth.http, endpoints.getDeviceUrl(), endpoints.getTokenUrl(), xaiAuth.clientId, SCOPES, xaiAuth.issuerHosts, null, 64, null);
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function5;
                c00071.L$2 = function7;
                c00071.L$3 = function6;
                c00071.L$4 = function4;
                c00071.L$5 = endpoints;
                c00071.L$6 = client;
                c00071.label = 2;
                objStart = client.start(c00071);
                if (objStart == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function8 = function5;
                client2 = client;
                DeviceGrant published2 = (DeviceGrant) objStart;
                challenge = xaiAuth.withVerifiedHosts(published2.getChallenge());
                function7.invoke(challenge);
                verificationUriComplete = challenge.getVerificationUriComplete();
                if (verificationUriComplete == null) {
                    verificationUriComplete = challenge.getVerificationUri();
                }
                function8.invoke(verificationUriComplete);
                DeviceGrant grant2 = (DeviceGrant) objStart;
                XaiAuth$signIn$tokens$1 xaiAuth$signIn$tokens$2 = new XaiAuth$signIn$tokens$1(client2, null);
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function4;
                c00071.L$2 = endpoints;
                c00071.L$3 = null;
                c00071.L$4 = null;
                c00071.L$5 = null;
                c00071.L$6 = null;
                c00071.label = 3;
                objAwaitDeviceGrant = DeviceCodeKt.awaitDeviceGrant(grant2, function4, function6, xaiAuth$signIn$tokens$2, c00071);
                if (objAwaitDeviceGrant == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokens = (OauthTokens) objAwaitDeviceGrant;
                if (!tokens.getScopes().isEmpty()) {
                    $this$none$iv = tokens.getScopes();
                    if ($this$none$iv instanceof Collection) {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv2 = it.next();
                                it2 = (String) element$iv2;
                                if (Intrinsics.areEqual(it2, SCOPE_CLI)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    } else {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv3 = it.next();
                                it2 = (String) element$iv3;
                                if (Intrinsics.areEqual(it2, SCOPE_CLI)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                    }
                }
                String userinfoUrl2 = endpoints.getUserinfoUrl();
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function4;
                c00071.L$2 = endpoints;
                c00071.L$3 = tokens;
                c00071.label = 4;
                objIdentity = xaiAuth.identity(userinfoUrl2, tokens, c00071);
                if (objIdentity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokens2 = tokens;
                endpoints2 = endpoints;
                function9 = function4;
                xaiAuth2 = xaiAuth;
                Pair who2 = (Pair) objIdentity;
                charSequence = (CharSequence) who2.getFirst();
                if (StringsKt.isBlank(charSequence)) {
                    charSequence = PROVIDER;
                }
                String str3 = (String) charSequence;
                String str4 = (String) who2.getSecond();
                String accessToken2 = tokens2.getAccessToken();
                refreshToken = tokens2.getRefreshToken();
                if (refreshToken == null) {
                    refreshToken = "";
                }
                return new AccountSession(PROVIDER, str3, str4, accessToken2, refreshToken, ((Number) function9.invoke()).longValue() + (tokens2.getExpiresInSec() * ((long) 1000)), tokens2.getScopes(), API_BASE, xaiAuth2.clientId, StringsKt.trimEnd(xaiAuth2.issuer, new char[]{'/'}), endpoints2.getTokenUrl());
            case 2:
                client2 = (DeviceCodeClient) c00071.L$6;
                endpoints = (XaiEndpoints) c00071.L$5;
                function4 = (Function0) c00071.L$4;
                function6 = (Function2) c00071.L$3;
                function7 = (Function1) c00071.L$2;
                Function1<? super String, Unit> function14 = (Function1) c00071.L$1;
                xaiAuth = (XaiAuth) c00071.L$0;
                ResultKt.throwOnFailure($result);
                function8 = function14;
                objStart = $result;
                DeviceGrant published3 = (DeviceGrant) objStart;
                challenge = xaiAuth.withVerifiedHosts(published3.getChallenge());
                function7.invoke(challenge);
                verificationUriComplete = challenge.getVerificationUriComplete();
                if (verificationUriComplete == null) {
                    verificationUriComplete = challenge.getVerificationUri();
                }
                function8.invoke(verificationUriComplete);
                DeviceGrant grant3 = (DeviceGrant) objStart;
                XaiAuth$signIn$tokens$1 xaiAuth$signIn$tokens$3 = new XaiAuth$signIn$tokens$1(client2, null);
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function4;
                c00071.L$2 = endpoints;
                c00071.L$3 = null;
                c00071.L$4 = null;
                c00071.L$5 = null;
                c00071.L$6 = null;
                c00071.label = 3;
                objAwaitDeviceGrant = DeviceCodeKt.awaitDeviceGrant(grant3, function4, function6, xaiAuth$signIn$tokens$3, c00071);
                if (objAwaitDeviceGrant == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokens = (OauthTokens) objAwaitDeviceGrant;
                if (!tokens.getScopes().isEmpty()) {
                    $this$none$iv = tokens.getScopes();
                    if ($this$none$iv instanceof Collection) {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv4 = it.next();
                                it2 = (String) element$iv4;
                                if (Intrinsics.areEqual(it2, SCOPE_CLI)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    } else {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv5 = it.next();
                                it2 = (String) element$iv5;
                                if (Intrinsics.areEqual(it2, SCOPE_CLI)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                    }
                }
                String userinfoUrl3 = endpoints.getUserinfoUrl();
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function4;
                c00071.L$2 = endpoints;
                c00071.L$3 = tokens;
                c00071.label = 4;
                objIdentity = xaiAuth.identity(userinfoUrl3, tokens, c00071);
                if (objIdentity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokens2 = tokens;
                endpoints2 = endpoints;
                function9 = function4;
                xaiAuth2 = xaiAuth;
                Pair who3 = (Pair) objIdentity;
                charSequence = (CharSequence) who3.getFirst();
                if (StringsKt.isBlank(charSequence)) {
                    charSequence = PROVIDER;
                }
                String str5 = (String) charSequence;
                String str6 = (String) who3.getSecond();
                String accessToken3 = tokens2.getAccessToken();
                refreshToken = tokens2.getRefreshToken();
                if (refreshToken == null) {
                    refreshToken = "";
                }
                return new AccountSession(PROVIDER, str5, str6, accessToken3, refreshToken, ((Number) function9.invoke()).longValue() + (tokens2.getExpiresInSec() * ((long) 1000)), tokens2.getScopes(), API_BASE, xaiAuth2.clientId, StringsKt.trimEnd(xaiAuth2.issuer, new char[]{'/'}), endpoints2.getTokenUrl());
            case MemoryContext.MAX_PROCEDURES /* 3 */:
                XaiEndpoints endpoints3 = (XaiEndpoints) c00071.L$2;
                Function0<Long> function15 = (Function0) c00071.L$1;
                XaiAuth xaiAuth4 = (XaiAuth) c00071.L$0;
                ResultKt.throwOnFailure($result);
                xaiAuth = xaiAuth4;
                function4 = function15;
                endpoints = endpoints3;
                objAwaitDeviceGrant = $result;
                tokens = (OauthTokens) objAwaitDeviceGrant;
                if (!tokens.getScopes().isEmpty()) {
                    $this$none$iv = tokens.getScopes();
                    if ($this$none$iv instanceof Collection) {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv6 = it.next();
                                it2 = (String) element$iv6;
                                if (Intrinsics.areEqual(it2, SCOPE_CLI)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    } else {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv7 = it.next();
                                it2 = (String) element$iv7;
                                if (Intrinsics.areEqual(it2, SCOPE_CLI)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                    }
                }
                String userinfoUrl4 = endpoints.getUserinfoUrl();
                c00071.L$0 = xaiAuth;
                c00071.L$1 = function4;
                c00071.L$2 = endpoints;
                c00071.L$3 = tokens;
                c00071.label = 4;
                objIdentity = xaiAuth.identity(userinfoUrl4, tokens, c00071);
                if (objIdentity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokens2 = tokens;
                endpoints2 = endpoints;
                function9 = function4;
                xaiAuth2 = xaiAuth;
                Pair who4 = (Pair) objIdentity;
                charSequence = (CharSequence) who4.getFirst();
                if (StringsKt.isBlank(charSequence)) {
                    charSequence = PROVIDER;
                }
                String str7 = (String) charSequence;
                String str8 = (String) who4.getSecond();
                String accessToken4 = tokens2.getAccessToken();
                refreshToken = tokens2.getRefreshToken();
                if (refreshToken == null) {
                    refreshToken = "";
                }
                return new AccountSession(PROVIDER, str7, str8, accessToken4, refreshToken, ((Number) function9.invoke()).longValue() + (tokens2.getExpiresInSec() * ((long) 1000)), tokens2.getScopes(), API_BASE, xaiAuth2.clientId, StringsKt.trimEnd(xaiAuth2.issuer, new char[]{'/'}), endpoints2.getTokenUrl());
            case 4:
                tokens2 = (OauthTokens) c00071.L$3;
                endpoints2 = (XaiEndpoints) c00071.L$2;
                function9 = (Function0) c00071.L$1;
                xaiAuth2 = (XaiAuth) c00071.L$0;
                ResultKt.throwOnFailure($result);
                objIdentity = $result;
                Pair who5 = (Pair) objIdentity;
                charSequence = (CharSequence) who5.getFirst();
                if (StringsKt.isBlank(charSequence)) {
                    charSequence = PROVIDER;
                }
                String str9 = (String) charSequence;
                String str10 = (String) who5.getSecond();
                String accessToken5 = tokens2.getAccessToken();
                refreshToken = tokens2.getRefreshToken();
                if (refreshToken == null) {
                    refreshToken = "";
                }
                return new AccountSession(PROVIDER, str9, str10, accessToken5, refreshToken, ((Number) function9.invoke()).longValue() + (tokens2.getExpiresInSec() * ((long) 1000)), tokens2.getScopes(), API_BASE, xaiAuth2.clientId, StringsKt.trimEnd(xaiAuth2.issuer, new char[]{'/'}), endpoints2.getTokenUrl());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.XaiAuth$signIn$2, reason: invalid class name */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = MemoryContext.MAX_PROCEDURES, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Long, Continuation<? super Unit>, Object>, SuspendFunction {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(2, DeviceCodeKt.class, "oauthSleep", "oauthSleep(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        public final Object invoke(long p0, Continuation<? super Unit> continuation) {
            return DeviceCodeKt.oauthSleep(p0, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object $completion) {
            return invoke(((Number) p1).longValue(), (Continuation<? super Unit>) $completion);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a1  */
    public final Object refresh(AccountSession session, Continuation<? super OauthTokenResult> continuation) {
        C00061 c00061;
        Object objExecute;
        XaiAuth xaiAuth;
        long jLongValue;
        ArrayList arrayList;
        Iterable iterableSplit$default;
        Long longOrNull;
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
        C00061 c00062 = c00061;
        Object $result = c00062.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00062.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (session.getRefreshToken().length() == 0) {
                        return new OauthTokenResult.Rejected("no_refresh_token", true);
                    }
                    String issuer = session.getIssuer();
                    if (StringsKt.isBlank(issuer)) {
                        issuer = this.issuer;
                    }
                    String issuer2 = StringsKt.trimEnd(issuer, new char[]{'/'});
                    String tokenUrl = session.getTokenUrl();
                    if (StringsKt.isBlank(tokenUrl)) {
                        tokenUrl = issuer2 + "/oauth2/token";
                    }
                    String tokenUrl2 = tokenUrl;
                    try {
                        HttpUrl url = OauthUrls.INSTANCE.check(tokenUrl2, this.issuerHosts);
                        FormBody.Builder builderAdd = new FormBody.Builder((Charset) null, 1, (DefaultConstructorMarker) null).add("grant_type", "refresh_token").add("refresh_token", session.getRefreshToken());
                        String clientId = session.getClientId();
                        if (StringsKt.isBlank(clientId)) {
                            clientId = this.clientId;
                        }
                        RequestBody requestBodyBuild = builderAdd.add("client_id", clientId).build();
                        HttpSupport httpSupport = HttpSupport.INSTANCE;
                        OkHttpClient okHttpClient = this.http;
                        Request requestBuild = new Request.Builder().url(url).header("Accept", "application/json").post(requestBodyBuild).build();
                        c00062.L$0 = this;
                        c00062.label = 1;
                        objExecute = httpSupport.execute(okHttpClient, requestBuild, c00062);
                        if (objExecute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        xaiAuth = this;
                    } catch (AccountSignInException e) {
                        String code = e.getCode();
                        if (code == null) {
                            code = "host";
                        }
                        return new OauthTokenResult.Rejected(code, true);
                    }
                    break;
                    break;
                case 1:
                    xaiAuth = (XaiAuth) c00062.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RawResponse raw = (RawResponse) objExecute;
            int status = raw.getStatus();
            if (500 <= status && status < 600) {
                return new OauthTokenResult.Failed(new ModelError.Server(raw.getStatus()));
            }
            JsonObject root = xaiAuth.jsonObject(raw.getBody());
            String err = root != null ? XaiAuthKt.str(root, "error") : null;
            if (raw.getStatus() != 200 || err != null || root == null) {
                if (err == null) {
                    err = "http_" + raw.getStatus();
                }
                String code2 = err;
                return new OauthTokenResult.Rejected(code2, DeviceCodeKt.getTERMINAL_REFRESH().contains(code2) || raw.getStatus() == 401);
            }
            String str = XaiAuthKt.str(root, "access_token");
            if (str == null) {
                return new OauthTokenResult.Rejected("no_access_token", false);
            }
            String str2 = XaiAuthKt.str(root, "refresh_token");
            String str3 = XaiAuthKt.str(root, "id_token");
            Object obj = root.get("expires_in");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) {
                jLongValue = 3600;
            } else {
                long it = longOrNull.longValue();
                if (!(it > 0)) {
                    longOrNull = null;
                }
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 3600;
                }
            }
            long j = jLongValue;
            String str4 = XaiAuthKt.str(root, "scope");
            if (str4 == null || (iterableSplit$default = StringsKt.split$default(str4, new char[]{' '}, false, 0, 6, (Object) null)) == null) {
                arrayList = null;
            } else {
                Iterable $this$filterTo$iv$iv = iterableSplit$default;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    String it2 = (String) element$iv$iv;
                    if (it2.length() > 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                arrayList = (List) destination$iv$iv;
            }
            return new OauthTokenResult.Ok(new OauthTokens(str, str2, str3, j, arrayList == null ? CollectionsKt.emptyList() : arrayList, API_BASE));
        } catch (ModelError e2) {
            return new OauthTokenResult.Failed(e2);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    private final DeviceChallenge withVerifiedHosts(DeviceChallenge $this$withVerifiedHosts) throws AccountSignInException {
        String verify = OauthUrls.INSTANCE.allowed($this$withVerifiedHosts.getVerificationUri(), this.verifyHosts) ? $this$withVerifiedHosts.getVerificationUri() : FALLBACK_VERIFY;
        if (!OauthUrls.INSTANCE.allowed(verify, this.verifyHosts)) {
            throw new AccountSignInException(AccountSignInFailure.BadIssuer, "verify", null, 4, null);
        }
        String it = $this$withVerifiedHosts.getVerificationUriComplete();
        String complete = (it == null || !OauthUrls.INSTANCE.allowed(it, this.verifyHosts)) ? null : it;
        return DeviceChallenge.copy$default($this$withVerifiedHosts, null, verify, complete, 0L, 0L, 25, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f2, code lost:
    
        if (r5 != false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object identity(String userinfoUrl, OauthTokens tokens, Continuation<? super Pair<String, String>> continuation) {
        C00051 c00051;
        XaiAuth xaiAuth;
        Object objExecute;
        XaiAuth xaiAuth2;
        OauthTokens tokens2;
        RawResponse it;
        JsonObject root;
        String sub;
        String str;
        String str2;
        boolean z;
        String str3;
        boolean z2;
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
        JsonObject jsonObject = null;
        try {
            switch (c00051.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    xaiAuth = this;
                    if (userinfoUrl != null) {
                        try {
                            HttpSupport httpSupport = HttpSupport.INSTANCE;
                            OkHttpClient okHttpClient = xaiAuth.http;
                            Request requestBuild = new Request.Builder().url(userinfoUrl).header("Accept", "application/json").header("Authorization", "Bearer " + tokens.getAccessToken()).get().build();
                            c00051.L$0 = xaiAuth;
                            c00051.L$1 = tokens;
                            c00051.label = 1;
                            objExecute = httpSupport.execute(okHttpClient, requestBuild, c00051);
                            if (objExecute == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            it = (RawResponse) objExecute;
                        } catch (Exception e) {
                            tokens2 = tokens;
                            xaiAuth2 = xaiAuth;
                            xaiAuth = xaiAuth2;
                            tokens = tokens2;
                            it = null;
                        }
                        if (it != null) {
                            if (it.getStatus() == 200) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                it = null;
                            }
                            if (it != null) {
                                jsonObject = xaiAuth.jsonObject(it.getBody());
                            }
                        }
                        root = jsonObject;
                        if (root != null) {
                            sub = XaiAuthKt.str(root, "sub");
                            str = "";
                            if (sub == null) {
                                sub = "";
                            }
                            str2 = XaiAuthKt.str(root, "email");
                            if (str2 == null) {
                                str3 = XaiAuthKt.str(root, "preferred_username");
                                if (str3 != null) {
                                    str = str3;
                                }
                            } else {
                                str = str2;
                            }
                            String email = str;
                            if (sub.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                break;
                            }
                            return TuplesKt.to(sub, email);
                        }
                        break;
                    }
                    return INSTANCE.idClaims(tokens.getIdToken());
                case 1:
                    tokens2 = (OauthTokens) c00051.L$1;
                    xaiAuth2 = (XaiAuth) c00051.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        xaiAuth = xaiAuth2;
                        tokens = tokens2;
                        objExecute = $result;
                        it = (RawResponse) objExecute;
                        break;
                    } catch (Exception e2) {
                        xaiAuth = xaiAuth2;
                        tokens = tokens2;
                        it = null;
                    }
                    if (it != null) {
                        if (it.getStatus() == 200) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            it = null;
                        }
                        if (it != null) {
                            jsonObject = xaiAuth.jsonObject(it.getBody());
                        }
                    }
                    root = jsonObject;
                    if (root != null) {
                        sub = XaiAuthKt.str(root, "sub");
                        str = "";
                        if (sub == null) {
                            sub = "";
                        }
                        str2 = XaiAuthKt.str(root, "email");
                        if (str2 == null) {
                            str3 = XaiAuthKt.str(root, "preferred_username");
                            if (str3 != null) {
                                str = str3;
                            }
                        } else {
                            str = str2;
                        }
                        String email2 = str;
                        if (sub.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (email2.length() > 0) {
                            }
                            break;
                        }
                        return TuplesKt.to(sub, email2);
                    }
                    return INSTANCE.idClaims(tokens.getIdToken());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object get(String url, Continuation<? super RawResponse> continuation) throws AccountSignInException {
        C00041 c00041;
        Object objExecute;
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
        try {
            switch (c00041.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    Request requestBuild = new Request.Builder().url(url).header("Accept", "application/json").get().build();
                    c00041.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, requestBuild, c00041);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (RawResponse) objExecute;
        } catch (CancellationException e) {
            throw e;
        } catch (ModelError e2) {
            throw new AccountSignInException(AccountSignInFailure.Network, "http", e2);
        }
    }

    private final JsonObject jsonObject(String body) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            XaiAuth $this$jsonObject_u24lambda_u2413 = this;
            JsonObject toJsonElement = $this$jsonObject_u24lambda_u2413.json.parseToJsonElement(body);
            obj = Result.constructor-impl(toJsonElement instanceof JsonObject ? toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/oauth/XaiAuth$Companion;", "", "<init>", "()V", "PROVIDER", "", "HOST", "ISSUER", "CLIENT_ID", "SCOPE_CLI", "SCOPE_API", "SCOPES", "API_BASE", "FALLBACK_VERIFY", "idClaims", "Lkotlin/Pair;", "idToken", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Pair<String, String> idClaims(String idToken) {
            List listSplit$default;
            String payload;
            Object obj;
            Object obj2;
            if (idToken == null || (listSplit$default = StringsKt.split$default(idToken, new char[]{'.'}, false, 0, 6, (Object) null)) == null || (payload = (String) CollectionsKt.getOrNull(listSplit$default, 1)) == null) {
                return TuplesKt.to("", "");
            }
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                obj = Result.constructor-impl(Base64.getUrlDecoder().decode(StringsKt.trimEnd(payload, new char[]{'='})));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            byte[] bytes = (byte[]) obj;
            if (bytes == null) {
                return TuplesKt.to("", "");
            }
            try {
                Result.Companion companion4 = Result.Companion;
                Companion companion5 = this;
                JsonObject toJsonElement = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.oauth.XaiAuth$Companion$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj3) {
                        return XaiAuth.Companion.idClaims$lambda$2$lambda$1((JsonBuilder) obj3);
                    }
                }, 1, (Object) null).parseToJsonElement(new String(bytes, Charsets.UTF_8));
                obj2 = Result.constructor-impl(toJsonElement instanceof JsonObject ? toJsonElement : null);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            JsonObject obj3 = (JsonObject) obj2;
            if (obj3 != null) {
                String str = XaiAuthKt.str(obj3, "email");
                if (str == null) {
                    Object obj4 = obj3.get("https://api.x.ai/profile");
                    JsonObject jsonObject = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                    String str2 = jsonObject != null ? XaiAuthKt.str(jsonObject, "email") : null;
                    str = str2 == null ? "" : str2;
                }
                String email = str;
                String str3 = XaiAuthKt.str(obj3, "sub");
                return TuplesKt.to(str3 != null ? str3 : "", email);
            }
            return TuplesKt.to("", "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit idClaims$lambda$2$lambda$1(JsonBuilder $this$Json) {
            Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
            $this$Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }
    }
}

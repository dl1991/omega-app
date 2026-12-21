package com.mibot.core.chatgpt;

import androidx.webkit.ProxyConfig;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.model.HttpSupport;
import com.mibot.core.model.ModelError;
import com.mibot.core.model.RawResponse;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.RSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ChatGptAuth.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J8\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005J8\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J&\u0010!\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010'J\u0016\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u0010-J&\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00102J\"\u00103\u001a\u0004\u0018\u00010\u00142\b\u00104\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020)H\u0082@¢\u0006\u0002\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u00142\u0006\u00107\u001a\u00020\u0005H\u0002J\u0012\u00108\u001a\u00020\u00052\b\b\u0002\u00109\u001a\u00020:H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/mibot/core/chatgpt/ChatGptAuth;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "issuer", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "random", "Ljava/security/SecureRandom;", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/security/SecureRandom;)V", "json", "Lkotlinx/serialization/json/Json;", "tokenUrl", "revokeUrl", "jwksUrl", "jwks", "", "Lkotlinx/serialization/json/JsonObject;", "newAttempt", "Lcom/mibot/core/chatgpt/SignInAttempt;", "redirectUri", "authorizeUrl", "attempt", "clientId", "hostId", "idTokenHint", "loginHint", "readCallback", "Lkotlin/Pair;", "params", "exchange", "Lcom/mibot/core/chatgpt/TokenResult;", "code", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/chatgpt/SignInAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "refreshToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revoke", "", HelperHandoff.KEY_TOKEN, "form", "Lokhttp3/FormBody;", "(Lokhttp3/FormBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyIdToken", "Lcom/mibot/core/chatgpt/IdClaims;", "idToken", HelperHandoff.KEY_NONCE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jwk", "kid", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeJson", "part", "randomString", "bytes", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatGptAuth {
    public static final String API_BASE = "https://api.openai.com/v1";
    public static final String APP_NAME = "Mika";
    private static final long CLOCK_SKEW_MS = 120000;
    private static final long DEFAULT_EXPIRES_SEC = 3600;
    public static final String ISSUER = "https://auth.openai.com";
    public static final String PLAN_SCOPE = "chatgpt.tokens.use.direct";
    private static final String PROFILE_CLAIM = "https://api.openai.com/profile";
    public static final String REGISTER_CLIENT_ID = "dynamic_agent_client";
    public static final String RESOURCE = "https://api.openai.com/v1";
    public static final String SCOPES = "openid profile email offline_access resource.invoke chatgpt.tokens.use.direct";
    public static final String USAGE_URL = "https://chatgpt.com/settings/usage";
    private final OkHttpClient http;
    private final String issuer;
    private final Json json;
    private volatile Map<String, JsonObject> jwks;
    private final String jwksUrl;
    private final Function0<Long> now;
    private final SecureRandom random;
    private final String revokeUrl;
    private final String tokenUrl;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> TERMINAL_REFRESH_ERRORS = SetsKt.setOf((Object[]) new String[]{"invalid_grant", "invalid_refresh_token", "token_expired", "refresh_token_expired", "refresh_token_invalidated", "refresh_token_reused"});
    private static final Set<String> DENIED_ERRORS = SetsKt.setOf((Object[]) new String[]{"access_denied", "consent_required", "login_required", "interaction_required"});
    private static final Set<String> PLAN_ERRORS = SetsKt.setOf((Object[]) new String[]{"invalid_scope", "insufficient_scope", "subscription_sharing_user_not_eligible"});
    private static final Regex REGION = new Regex("unsupported_country|region|territor", RegexOption.IGNORE_CASE);
    private static final Regex PLAN = new Regex("(?<![a-z])(plan|subscription|scope)s?(?![a-z])", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptAuth$jwk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {0, 0}, l = {218}, m = "jwk", n = {"this", "kid"}, s = {"L$0", "L$1"})
    static final class C12101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12101(Continuation<? super C12101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.jwk(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptAuth$revoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {}, l = {145}, m = "revoke", n = {}, s = {})
    static final class C12111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12111(Continuation<? super C12111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.revoke(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptAuth$token$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {0}, l = {154}, m = HelperHandoff.KEY_TOKEN, n = {"this"}, s = {"L$0"})
    static final class C12121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12121(Continuation<? super C12121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.token(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptAuth$verifyIdToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {188, 188}, m = "verifyIdToken", n = {"this", "clientId", HelperHandoff.KEY_NONCE, "pieces", "claims", "kid", "this", "clientId", HelperHandoff.KEY_NONCE, "pieces", "claims"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C12131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C12131(Continuation<? super C12131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.verifyIdToken(null, null, null, this);
        }
    }

    public ChatGptAuth(OkHttpClient http, String issuer, Function0<Long> now, SecureRandom random) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(random, "random");
        this.http = http;
        this.issuer = issuer;
        this.now = now;
        this.random = random;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.chatgpt.ChatGptAuth$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatGptAuth.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.tokenUrl = this.issuer + "/api/accounts/oauth/token";
        this.revokeUrl = this.issuer + "/api/accounts/oauth/revoke";
        this.jwksUrl = this.issuer + "/.well-known/jwks.json";
        this.jwks = MapsKt.emptyMap();
    }

    public /* synthetic */ ChatGptAuth(OkHttpClient okHttpClient, String str, AnonymousClass1 anonymousClass1, SecureRandom secureRandom, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? ISSUER : str, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 8) != 0 ? new SecureRandom() : secureRandom);
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptAuth$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final SignInAttempt newAttempt(String redirectUri) {
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new SignInAttempt(randomString$default(this, 0, 1, null), randomString$default(this, 0, 1, null), randomString(48), redirectUri);
    }

    public final String authorizeUrl(SignInAttempt attempt, String clientId, String hostId, String idTokenHint, String loginHint) {
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        Intrinsics.checkNotNullParameter(hostId, "hostId");
        HttpUrl.Builder $this$authorizeUrl_u24lambda_u241 = HttpUrl.INSTANCE.get(this.issuer + "/api/accounts/authorize").newBuilder().addQueryParameter("client_id", clientId == null ? REGISTER_CLIENT_ID : clientId);
        if (clientId == null) {
            $this$authorizeUrl_u24lambda_u241.addQueryParameter("agent_name_hint", APP_NAME);
        }
        HttpUrl.Builder $this$authorizeUrl_u24lambda_u242 = $this$authorizeUrl_u24lambda_u241.addQueryParameter("ext_agent_host_id", hostId);
        if (clientId != null) {
            String str = idTokenHint;
            if (!(str == null || str.length() == 0)) {
                $this$authorizeUrl_u24lambda_u242.addQueryParameter("id_token_hint", idTokenHint);
            }
        }
        if (clientId != null) {
            String str2 = loginHint;
            if (!(str2 == null || str2.length() == 0)) {
                $this$authorizeUrl_u24lambda_u242.addQueryParameter("login_hint", loginHint);
            }
        }
        return $this$authorizeUrl_u24lambda_u242.addQueryParameter("response_type", "code").addQueryParameter("redirect_uri", attempt.getRedirectUri()).addQueryParameter("scope", SCOPES).addQueryParameter("resource", "https://api.openai.com/v1").addQueryParameter("state", attempt.getState()).addQueryParameter(HelperHandoff.KEY_NONCE, attempt.getNonce()).addQueryParameter("code_challenge_method", "S256").addQueryParameter("code_challenge", attempt.getChallenge()).build().getUrl();
    }

    public final Pair<String, String> readCallback(Map<String, String> params, SignInAttempt attempt, String clientId) throws SignInException {
        String id;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if (!Intrinsics.areEqual(params.get("state"), attempt.getState())) {
            throw new SignInException(SignInFailure.StateMismatch, null, null, null, 14, null);
        }
        String err = params.get("error");
        if (err != null) {
            SignInFailure f = Companion.failureOf$default(INSTANCE, err, params.get("error_description"), false, 4, null);
            throw new SignInException((f == SignInFailure.Region || f == SignInFailure.NoPlanScope) ? f : SignInFailure.Denied, err, null, err, 4, null);
        }
        String code = params.get("code");
        if (code != null) {
            String issued = null;
            if (!(code.length() > 0)) {
                code = null;
            }
            if (code != null) {
                String it = params.get("client_id");
                if (it != null) {
                    if (it.length() > 0) {
                        issued = it;
                    }
                }
                if (clientId != null && issued != null && !Intrinsics.areEqual(issued, clientId)) {
                    throw new SignInException(SignInFailure.ClientMismatch, null, null, null, 14, null);
                }
                if (issued != null) {
                    id = issued;
                } else {
                    if (clientId == null) {
                        throw new SignInException(SignInFailure.NoClientId, null, null, null, 14, null);
                    }
                    id = clientId;
                }
                return TuplesKt.to(code, id);
            }
        }
        throw new SignInException(SignInFailure.Exchange, "no code", null, "no_code", 4, null);
    }

    public final Object exchange(String clientId, String code, SignInAttempt attempt, Continuation<? super TokenResult> continuation) {
        return token(new FormBody.Builder(null, 1, null).add("grant_type", "authorization_code").add("client_id", clientId).add("code", code).add("code_verifier", attempt.getVerifier()).add("redirect_uri", attempt.getRedirectUri()).add("resource", "https://api.openai.com/v1").build(), continuation);
    }

    public final Object refresh(String clientId, String refreshToken, Continuation<? super TokenResult> continuation) {
        return token(new FormBody.Builder(null, 1, null).add("grant_type", "refresh_token").add("client_id", clientId).add("refresh_token", refreshToken).add("resource", "https://api.openai.com/v1").build(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object revoke(String clientId, String refreshToken, Continuation<? super Boolean> continuation) {
        C12111 c12111;
        Object objExecute;
        if (continuation instanceof C12111) {
            c12111 = (C12111) continuation;
            if ((c12111.label & Integer.MIN_VALUE) != 0) {
                c12111.label -= Integer.MIN_VALUE;
            } else {
                c12111 = new C12111(continuation);
            }
        } else {
            c12111 = new C12111(continuation);
        }
        Object $result = c12111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = false;
        try {
            switch (c12111.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    FormBody form = new FormBody.Builder(null, 1, null).add(HelperHandoff.KEY_TOKEN, refreshToken).add("token_type_hint", "refresh_token").add("client_id", clientId).build();
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    Request requestBuild = new Request.Builder().url(this.revokeUrl).post(form).build();
                    c12111.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, requestBuild, c12111);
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
            if (((RawResponse) objExecute).getStatus() == 200) {
                z = true;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object token(FormBody formBody, Continuation<? super TokenResult> continuation) {
        C12121 c12121;
        Object objExecute;
        ChatGptAuth chatGptAuth;
        Object objM13175constructorimpl;
        String str;
        List listSplit$default;
        Long longOrNull;
        String str2;
        if (continuation instanceof C12121) {
            c12121 = (C12121) continuation;
            if ((c12121.label & Integer.MIN_VALUE) != 0) {
                c12121.label -= Integer.MIN_VALUE;
            } else {
                c12121 = new C12121(continuation);
            }
        } else {
            c12121 = new C12121(continuation);
        }
        C12121 c12122 = c12121;
        Object obj = c12122.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12122.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    Request requestBuild = new Request.Builder().url(this.tokenUrl).post(formBody).build();
                    c12122.L$0 = this;
                    c12122.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, requestBuild, c12122);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    chatGptAuth = this;
                    break;
                    break;
                case 1:
                    chatGptAuth = (ChatGptAuth) c12122.L$0;
                    ResultKt.throwOnFailure(obj);
                    objExecute = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RawResponse rawResponse = (RawResponse) objExecute;
            ArrayList arrayList = null;
            str = null;
            String str3 = null;
            arrayList = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                JsonElement toJsonElement = chatGptAuth.json.parseToJsonElement(rawResponse.getBody());
                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM13175constructorimpl;
            int status = rawResponse.getStatus();
            if ((500 <= status && status < 600) != false) {
                return new TokenResult.Failed(new ModelError.Server(rawResponse.getStatus()));
            }
            if (rawResponse.getStatus() != 200) {
                if (jsonObject != null) {
                    Object obj2 = jsonObject.get((Object) "error");
                    JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                    if ((jsonObject2 == null || (str2 = ChatGptAuthKt.str(jsonObject2, "code")) == null) && (str2 = ChatGptAuthKt.str(jsonObject, "error")) == null) {
                        str2 = ChatGptAuthKt.str(jsonObject, "code");
                    }
                    if (str2 == null) {
                        str2 = "http_" + rawResponse.getStatus();
                    }
                } else {
                    str2 = "http_" + rawResponse.getStatus();
                }
                String str4 = str2;
                if (jsonObject != null) {
                    String str5 = ChatGptAuthKt.str(jsonObject, "error_description");
                    if (str5 == null) {
                        Object obj3 = jsonObject.get((Object) "error");
                        JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                        if (jsonObject3 != null) {
                            str3 = ChatGptAuthKt.str(jsonObject3, "message");
                        }
                    } else {
                        str3 = str5;
                    }
                }
                return new TokenResult.Rejected(str4, TERMINAL_REFRESH_ERRORS.contains(str4), str3, jsonObject == null);
            }
            if (jsonObject != null && (str = ChatGptAuthKt.str(jsonObject, "access_token")) != null) {
                String str6 = ChatGptAuthKt.str(jsonObject, "refresh_token");
                String str7 = ChatGptAuthKt.str(jsonObject, "id_token");
                Object obj4 = jsonObject.get((Object) "expires_in");
                JsonPrimitive jsonPrimitive = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                long jLongValue = (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) ? DEFAULT_EXPIRES_SEC : longOrNull.longValue();
                String str8 = ChatGptAuthKt.str(jsonObject, "scope");
                if (str8 != null && (listSplit$default = StringsKt.split$default((CharSequence) str8, new char[]{' '}, false, 0, 6, (Object) null)) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : listSplit$default) {
                        if ((((String) obj5).length() > 0) != false) {
                            arrayList2.add(obj5);
                        }
                    }
                    arrayList = arrayList2;
                }
                return new TokenResult.Ok(new TokenSet(str, str6, str7, jLongValue, arrayList == null ? CollectionsKt.emptyList() : arrayList));
            }
            return new TokenResult.Failed(new ModelError.BadResponse("换令牌的返回里没有 access_token", null, 2, null));
        } catch (ModelError e) {
            return new TokenResult.Failed(e);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:136:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[LOOP:0: B:61:0x0209->B:138:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:34:0x0101  */
    /* JADX WARN: Code duplicated, block: B:35:0x0103  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x01be  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x0205  */
    /* JADX WARN: Code duplicated, block: B:63:0x020f  */
    /* JADX WARN: Code duplicated, block: B:65:0x021a  */
    /* JADX WARN: Code duplicated, block: B:66:0x021e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0221  */
    /* JADX WARN: Code duplicated, block: B:69:0x0226  */
    /* JADX WARN: Code duplicated, block: B:74:0x0231  */
    /* JADX WARN: Code duplicated, block: B:77:0x0235  */
    /* JADX WARN: Code duplicated, block: B:79:0x023f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0242  */
    /* JADX WARN: Code duplicated, block: B:82:0x0245  */
    public final Object verifyIdToken(String idToken, String clientId, String nonce, Continuation<? super IdClaims> continuation) throws SignInException {
        C12131 c12131;
        List pieces;
        JsonObject claims;
        Object objJwk;
        String clientId2;
        String nonce2;
        ChatGptAuth chatGptAuth;
        String kid;
        JsonObject jsonObject;
        Object objJwk2;
        JsonObject claims2;
        Object objM13175constructorimpl;
        Boolean boolBoxBoolean;
        boolean verified;
        Object obj;
        boolean zAreEqual;
        Iterable $this$any$iv;
        Iterator it;
        JsonElement it2;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        boolean audOk;
        Object obj2;
        JsonPrimitive jsonPrimitive2;
        Long longOrNull;
        if (continuation instanceof C12131) {
            c12131 = (C12131) continuation;
            if ((c12131.label & Integer.MIN_VALUE) != 0) {
                c12131.label -= Integer.MIN_VALUE;
            } else {
                c12131 = new C12131(continuation);
            }
        } else {
            c12131 = new C12131(continuation);
        }
        C12131 c12132 = c12131;
        Object $result = c12132.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12132.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                pieces = StringsKt.split$default((CharSequence) idToken, new char[]{'.'}, false, 0, 6, (Object) null);
                if (pieces.size() != 3) {
                    verifyIdToken$fail("not a JWT");
                    throw new KotlinNothingValueException();
                }
                JsonObject header = decodeJson((String) pieces.get(0));
                if (header == null) {
                    verifyIdToken$fail("bad header");
                    throw new KotlinNothingValueException();
                }
                claims = decodeJson((String) pieces.get(1));
                if (claims != null) {
                    if (!Intrinsics.areEqual(ChatGptAuthKt.str(header, "alg"), "RS256")) {
                        verifyIdToken$fail("alg " + ChatGptAuthKt.str(header, "alg"));
                        throw new KotlinNothingValueException();
                    }
                    String kid2 = ChatGptAuthKt.str(header, "kid");
                    c12132.L$0 = this;
                    c12132.L$1 = clientId;
                    c12132.L$2 = nonce;
                    c12132.L$3 = pieces;
                    c12132.L$4 = claims;
                    c12132.L$5 = kid2;
                    c12132.label = 1;
                    objJwk = jwk(kid2, false, c12132);
                    if (objJwk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    clientId2 = clientId;
                    nonce2 = nonce;
                    chatGptAuth = this;
                    kid = kid2;
                    jsonObject = (JsonObject) objJwk;
                    if (jsonObject == null) {
                        c12132.L$0 = chatGptAuth;
                        c12132.L$1 = clientId2;
                        c12132.L$2 = nonce2;
                        c12132.L$3 = pieces;
                        c12132.L$4 = claims;
                        c12132.L$5 = null;
                        c12132.label = 2;
                        objJwk2 = chatGptAuth.jwk(kid, true, c12132);
                        if (objJwk2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        claims2 = claims;
                        jsonObject = (JsonObject) objJwk2;
                        if (jsonObject == null) {
                            verifyIdToken$fail("unknown key");
                            throw new KotlinNothingValueException();
                        }
                        claims = claims2;
                    }
                    JsonObject key = jsonObject;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Companion companion2 = INSTANCE;
                        String str = ChatGptAuthKt.str(key, "n");
                        Intrinsics.checkNotNull(str);
                        BigInteger n = new BigInteger(1, companion2.b64urlDecode(str));
                        Companion companion3 = INSTANCE;
                        String str2 = ChatGptAuthKt.str(key, "e");
                        Intrinsics.checkNotNull(str2);
                        BigInteger e = new BigInteger(1, companion3.b64urlDecode(str2));
                        PublicKey pub = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(n, e));
                        Signature $this$verifyIdToken_u24lambda_u2411_u24lambda_u2410 = Signature.getInstance("SHA256withRSA");
                        $this$verifyIdToken_u24lambda_u2411_u24lambda_u2410.initVerify(pub);
                        byte[] bytes = (pieces.get(0) + "." + pieces.get(1)).getBytes(Charsets.US_ASCII);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        $this$verifyIdToken_u24lambda_u2411_u24lambda_u2410.update(bytes);
                        objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean($this$verifyIdToken_u24lambda_u2411_u24lambda_u2410.verify(INSTANCE.b64urlDecode((String) pieces.get(2)))));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = boolBoxBoolean;
                    }
                    verified = ((Boolean) objM13175constructorimpl).booleanValue();
                    if (verified) {
                        if (!Intrinsics.areEqual(ChatGptAuthKt.str(claims, "iss"), chatGptAuth.issuer)) {
                            verifyIdToken$fail("issuer");
                            throw new KotlinNothingValueException();
                        }
                        obj = (JsonElement) claims.get((Object) "aud");
                        if (obj instanceof JsonPrimitive) {
                            zAreEqual = Intrinsics.areEqual(JsonElementKt.getContentOrNull((JsonPrimitive) obj), clientId2);
                        } else if (!(obj instanceof JsonArray)) {
                            zAreEqual = false;
                        } else {
                            $this$any$iv = (Iterable) obj;
                            if (!($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                zAreEqual = false;
                            } else {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object element$iv = it.next();
                                        it2 = (JsonElement) element$iv;
                                        if (it2 instanceof JsonPrimitive) {
                                            jsonPrimitive = (JsonPrimitive) it2;
                                        } else {
                                            jsonPrimitive = null;
                                        }
                                        if (jsonPrimitive != null) {
                                            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                                        } else {
                                            contentOrNull = null;
                                        }
                                        if (Intrinsics.areEqual(contentOrNull, clientId2)) {
                                            zAreEqual = true;
                                        }
                                    } else {
                                        zAreEqual = false;
                                    }
                                }
                            }
                        }
                        audOk = zAreEqual;
                        if (!audOk) {
                            verifyIdToken$fail("audience");
                            throw new KotlinNothingValueException();
                        }
                        obj2 = claims.get((Object) "exp");
                        if (obj2 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) obj2;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive2)) == null) {
                            verifyIdToken$fail("no exp");
                            throw new KotlinNothingValueException();
                        }
                        long exp = longOrNull.longValue();
                        if ((((long) 1000) * exp) + 120000 >= chatGptAuth.now.invoke().longValue()) {
                            if (Intrinsics.areEqual(ChatGptAuthKt.str(claims, HelperHandoff.KEY_NONCE), nonce2)) {
                                String sub = ChatGptAuthKt.str(claims, "sub");
                                if (sub != null) {
                                    if (!(sub.length() > 0)) {
                                        sub = null;
                                    }
                                    if (sub != null) {
                                        String str3 = ChatGptAuthKt.str(claims, "email");
                                        if (str3 == null) {
                                            Object obj3 = claims.get((Object) PROFILE_CLAIM);
                                            JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                                            String str4 = jsonObject2 != null ? ChatGptAuthKt.str(jsonObject2, "email") : null;
                                            str3 = str4 == null ? "" : str4;
                                        }
                                        String email = str3;
                                        return new IdClaims(sub, email);
                                    }
                                }
                                verifyIdToken$fail("no sub");
                                throw new KotlinNothingValueException();
                            }
                            verifyIdToken$fail(HelperHandoff.KEY_NONCE);
                            throw new KotlinNothingValueException();
                        }
                        verifyIdToken$fail("expired");
                        throw new KotlinNothingValueException();
                    }
                    verifyIdToken$fail("signature");
                    throw new KotlinNothingValueException();
                }
                verifyIdToken$fail("bad payload");
                throw new KotlinNothingValueException();
            case 1:
                kid = (String) c12132.L$5;
                JsonObject claims3 = (JsonObject) c12132.L$4;
                pieces = (List) c12132.L$3;
                String nonce3 = (String) c12132.L$2;
                clientId2 = (String) c12132.L$1;
                ChatGptAuth chatGptAuth2 = (ChatGptAuth) c12132.L$0;
                ResultKt.throwOnFailure($result);
                objJwk = $result;
                claims = claims3;
                nonce2 = nonce3;
                chatGptAuth = chatGptAuth2;
                jsonObject = (JsonObject) objJwk;
                if (jsonObject == null) {
                    c12132.L$0 = chatGptAuth;
                    c12132.L$1 = clientId2;
                    c12132.L$2 = nonce2;
                    c12132.L$3 = pieces;
                    c12132.L$4 = claims;
                    c12132.L$5 = null;
                    c12132.label = 2;
                    objJwk2 = chatGptAuth.jwk(kid, true, c12132);
                    if (objJwk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    claims2 = claims;
                    jsonObject = (JsonObject) objJwk2;
                    if (jsonObject == null) {
                        verifyIdToken$fail("unknown key");
                        throw new KotlinNothingValueException();
                    }
                    claims = claims2;
                }
                JsonObject key2 = jsonObject;
                Result.Companion companion5 = Result.INSTANCE;
                Companion companion6 = INSTANCE;
                String str5 = ChatGptAuthKt.str(key2, "n");
                Intrinsics.checkNotNull(str5);
                BigInteger n2 = new BigInteger(1, companion6.b64urlDecode(str5));
                Companion companion7 = INSTANCE;
                String str6 = ChatGptAuthKt.str(key2, "e");
                Intrinsics.checkNotNull(str6);
                BigInteger e2 = new BigInteger(1, companion7.b64urlDecode(str6));
                PublicKey pub2 = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(n2, e2));
                Signature $this$verifyIdToken_u24lambda_u2411_u24lambda_u2411 = Signature.getInstance("SHA256withRSA");
                $this$verifyIdToken_u24lambda_u2411_u24lambda_u2411.initVerify(pub2);
                byte[] bytes2 = (pieces.get(0) + "." + pieces.get(1)).getBytes(Charsets.US_ASCII);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                $this$verifyIdToken_u24lambda_u2411_u24lambda_u2411.update(bytes2);
                objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean($this$verifyIdToken_u24lambda_u2411_u24lambda_u2411.verify(INSTANCE.b64urlDecode((String) pieces.get(2)))));
                boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = boolBoxBoolean;
                }
                verified = ((Boolean) objM13175constructorimpl).booleanValue();
                if (verified) {
                    if (!Intrinsics.areEqual(ChatGptAuthKt.str(claims, "iss"), chatGptAuth.issuer)) {
                        verifyIdToken$fail("issuer");
                        throw new KotlinNothingValueException();
                    }
                    obj = (JsonElement) claims.get((Object) "aud");
                    if (obj instanceof JsonPrimitive) {
                        zAreEqual = Intrinsics.areEqual(JsonElementKt.getContentOrNull((JsonPrimitive) obj), clientId2);
                    } else if (!(obj instanceof JsonArray)) {
                        zAreEqual = false;
                    } else {
                        $this$any$iv = (Iterable) obj;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv2 = it.next();
                                    it2 = (JsonElement) element$iv2;
                                    if (it2 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) it2;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                                    } else {
                                        contentOrNull = null;
                                    }
                                    if (Intrinsics.areEqual(contentOrNull, clientId2)) {
                                        zAreEqual = true;
                                    }
                                } else {
                                    zAreEqual = false;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv3 = it.next();
                                    it2 = (JsonElement) element$iv3;
                                    if (it2 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) it2;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                                    } else {
                                        contentOrNull = null;
                                    }
                                    if (Intrinsics.areEqual(contentOrNull, clientId2)) {
                                        zAreEqual = true;
                                    }
                                } else {
                                    zAreEqual = false;
                                }
                            }
                        }
                    }
                    audOk = zAreEqual;
                    if (!audOk) {
                        verifyIdToken$fail("audience");
                        throw new KotlinNothingValueException();
                    }
                    obj2 = claims.get((Object) "exp");
                    if (obj2 instanceof JsonPrimitive) {
                        jsonPrimitive2 = (JsonPrimitive) obj2;
                    } else {
                        jsonPrimitive2 = null;
                    }
                    if (jsonPrimitive2 != null) {
                        break;
                    }
                    verifyIdToken$fail("no exp");
                    throw new KotlinNothingValueException();
                }
                verifyIdToken$fail("signature");
                throw new KotlinNothingValueException();
            case 2:
                claims2 = (JsonObject) c12132.L$4;
                List pieces2 = (List) c12132.L$3;
                nonce2 = (String) c12132.L$2;
                String clientId3 = (String) c12132.L$1;
                chatGptAuth = (ChatGptAuth) c12132.L$0;
                ResultKt.throwOnFailure($result);
                clientId2 = clientId3;
                pieces = pieces2;
                objJwk2 = $result;
                jsonObject = (JsonObject) objJwk2;
                if (jsonObject == null) {
                    verifyIdToken$fail("unknown key");
                    throw new KotlinNothingValueException();
                }
                claims = claims2;
                JsonObject key3 = jsonObject;
                Result.Companion companion8 = Result.INSTANCE;
                Companion companion9 = INSTANCE;
                String str7 = ChatGptAuthKt.str(key3, "n");
                Intrinsics.checkNotNull(str7);
                BigInteger n3 = new BigInteger(1, companion9.b64urlDecode(str7));
                Companion companion10 = INSTANCE;
                String str8 = ChatGptAuthKt.str(key3, "e");
                Intrinsics.checkNotNull(str8);
                BigInteger e3 = new BigInteger(1, companion10.b64urlDecode(str8));
                PublicKey pub3 = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(n3, e3));
                Signature $this$verifyIdToken_u24lambda_u2411_u24lambda_u2412 = Signature.getInstance("SHA256withRSA");
                $this$verifyIdToken_u24lambda_u2411_u24lambda_u2412.initVerify(pub3);
                byte[] bytes3 = (pieces.get(0) + "." + pieces.get(1)).getBytes(Charsets.US_ASCII);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                $this$verifyIdToken_u24lambda_u2411_u24lambda_u2412.update(bytes3);
                objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean($this$verifyIdToken_u24lambda_u2411_u24lambda_u2412.verify(INSTANCE.b64urlDecode((String) pieces.get(2)))));
                boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = boolBoxBoolean;
                }
                verified = ((Boolean) objM13175constructorimpl).booleanValue();
                if (verified) {
                    if (!Intrinsics.areEqual(ChatGptAuthKt.str(claims, "iss"), chatGptAuth.issuer)) {
                        verifyIdToken$fail("issuer");
                        throw new KotlinNothingValueException();
                    }
                    obj = (JsonElement) claims.get((Object) "aud");
                    if (obj instanceof JsonPrimitive) {
                        zAreEqual = Intrinsics.areEqual(JsonElementKt.getContentOrNull((JsonPrimitive) obj), clientId2);
                    } else if (!(obj instanceof JsonArray)) {
                        zAreEqual = false;
                    } else {
                        $this$any$iv = (Iterable) obj;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv4 = it.next();
                                    it2 = (JsonElement) element$iv4;
                                    if (it2 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) it2;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                                    } else {
                                        contentOrNull = null;
                                    }
                                    if (Intrinsics.areEqual(contentOrNull, clientId2)) {
                                        zAreEqual = true;
                                    }
                                } else {
                                    zAreEqual = false;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv5 = it.next();
                                    it2 = (JsonElement) element$iv5;
                                    if (it2 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) it2;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                                    } else {
                                        contentOrNull = null;
                                    }
                                    if (Intrinsics.areEqual(contentOrNull, clientId2)) {
                                        zAreEqual = true;
                                    }
                                } else {
                                    zAreEqual = false;
                                }
                            }
                        }
                    }
                    audOk = zAreEqual;
                    if (!audOk) {
                        verifyIdToken$fail("audience");
                        throw new KotlinNothingValueException();
                    }
                    obj2 = claims.get((Object) "exp");
                    if (obj2 instanceof JsonPrimitive) {
                        jsonPrimitive2 = (JsonPrimitive) obj2;
                    } else {
                        jsonPrimitive2 = null;
                    }
                    if (jsonPrimitive2 != null) {
                        break;
                    }
                    verifyIdToken$fail("no exp");
                    throw new KotlinNothingValueException();
                }
                verifyIdToken$fail("signature");
                throw new KotlinNothingValueException();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final Void verifyIdToken$fail(String why) throws SignInException {
        throw new SignInException(SignInFailure.IdToken, why, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    /* JADX WARN: Code duplicated, block: B:50:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x0152  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:80:0x0146 A[SYNTHETIC] */
    public final Object jwk(String kid, boolean refresh, Continuation<? super JsonObject> continuation) throws SignInException {
        C12101 c12101;
        ChatGptAuth chatGptAuth;
        Object objExecute;
        Map<String, JsonObject> map;
        Object objSingleOrNull;
        Object objM13175constructorimpl;
        List keys;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        Map destination$iv$iv3;
        String str;
        JsonObject it;
        if (continuation instanceof C12101) {
            c12101 = (C12101) continuation;
            if ((c12101.label & Integer.MIN_VALUE) != 0) {
                c12101.label -= Integer.MIN_VALUE;
            } else {
                c12101 = new C12101(continuation);
            }
        } else {
            c12101 = new C12101(continuation);
        }
        Object $result = c12101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12101.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    chatGptAuth = this;
                    if (refresh || chatGptAuth.jwks.isEmpty()) {
                        HttpSupport httpSupport = HttpSupport.INSTANCE;
                        OkHttpClient okHttpClient = chatGptAuth.http;
                        Request requestBuild = new Request.Builder().url(chatGptAuth.jwksUrl).get().build();
                        c12101.L$0 = chatGptAuth;
                        c12101.L$1 = kid;
                        c12101.label = 1;
                        objExecute = httpSupport.execute(okHttpClient, requestBuild, c12101);
                        if (objExecute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        RawResponse raw = (RawResponse) objExecute;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            ChatGptAuth $this$jwk_u24lambda_u2414 = chatGptAuth;
                            JsonElement toJsonElement = $this$jwk_u24lambda_u2414.json.parseToJsonElement(raw.getBody());
                            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                            Object obj = ((JsonObject) toJsonElement).get((Object) "keys");
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
                            objM13175constructorimpl = Result.m13175constructorimpl((JsonArray) obj);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        keys = (List) objM13175constructorimpl;
                        if (keys == null) {
                            keys = CollectionsKt.emptyList();
                        }
                        List $this$filterIsInstanceTo$iv$iv = keys;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                            if (element$iv$iv instanceof JsonObject) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
                        destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                            it = (JsonObject) element$iv$iv2;
                            if (Intrinsics.areEqual(ChatGptAuthKt.str(it, "kty"), "RSA")) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$associateBy$iv = (List) destination$iv$iv2;
                        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                        destination$iv$iv3 = new LinkedHashMap(capacity$iv);
                        for (Object element$iv$iv3 : $this$associateBy$iv) {
                            JsonObject it2 = (JsonObject) element$iv$iv3;
                            str = ChatGptAuthKt.str(it2, "kid");
                            if (str == null) {
                                str = "";
                            }
                            destination$iv$iv3.put(str, element$iv$iv3);
                        }
                        chatGptAuth.jwks = destination$iv$iv3;
                        break;
                    }
                    map = chatGptAuth.jwks;
                    if (kid == null) {
                        objSingleOrNull = CollectionsKt.singleOrNull(map.values());
                    } else {
                        objSingleOrNull = map.get(kid);
                    }
                    return (JsonObject) objSingleOrNull;
                case 1:
                    kid = (String) c12101.L$1;
                    ChatGptAuth chatGptAuth2 = (ChatGptAuth) c12101.L$0;
                    ResultKt.throwOnFailure($result);
                    chatGptAuth = chatGptAuth2;
                    objExecute = $result;
                    RawResponse raw2 = (RawResponse) objExecute;
                    Result.Companion companion3 = Result.INSTANCE;
                    ChatGptAuth $this$jwk_u24lambda_u2415 = chatGptAuth;
                    JsonElement toJsonElement2 = $this$jwk_u24lambda_u2415.json.parseToJsonElement(raw2.getBody());
                    Intrinsics.checkNotNull(toJsonElement2, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                    Object obj2 = ((JsonObject) toJsonElement2).get((Object) "keys");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
                    objM13175constructorimpl = Result.m13175constructorimpl((JsonArray) obj2);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    keys = (List) objM13175constructorimpl;
                    if (keys == null) {
                        keys = CollectionsKt.emptyList();
                    }
                    List $this$filterIsInstanceTo$iv$iv2 = keys;
                    destination$iv$iv = new ArrayList();
                    while (r6.hasNext()) {
                        if (element$iv$iv instanceof JsonObject) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList();
                    while (r6.hasNext()) {
                        it = (JsonObject) element$iv$iv2;
                        if (Intrinsics.areEqual(ChatGptAuthKt.str(it, "kty"), "RSA")) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Iterable $this$associateBy$iv2 = (List) destination$iv$iv2;
                    int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                    destination$iv$iv3 = new LinkedHashMap(capacity$iv2);
                    while (r6.hasNext()) {
                        JsonObject it3 = (JsonObject) element$iv$iv3;
                        str = ChatGptAuthKt.str(it3, "kid");
                        if (str == null) {
                            str = "";
                        }
                        destination$iv$iv3.put(str, element$iv$iv3);
                    }
                    chatGptAuth.jwks = destination$iv$iv3;
                    map = chatGptAuth.jwks;
                    if (kid == null) {
                        objSingleOrNull = CollectionsKt.singleOrNull(map.values());
                    } else {
                        objSingleOrNull = map.get(kid);
                    }
                    return (JsonObject) objSingleOrNull;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            throw new SignInException(SignInFailure.Network, "jwks", e2, null, 8, null);
        }
    }

    private final JsonObject decodeJson(String part) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatGptAuth $this$decodeJson_u24lambda_u2417 = this;
            JsonElement toJsonElement = $this$decodeJson_u24lambda_u2417.json.parseToJsonElement(new String(INSTANCE.b64urlDecode(part), Charsets.UTF_8));
            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final String randomString(int bytes) {
        byte[] p0 = new byte[bytes];
        this.random.nextBytes(p0);
        return INSTANCE.b64url(p0);
    }

    static /* synthetic */ String randomString$default(ChatGptAuth chatGptAuth, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 32;
        }
        return chatGptAuth.randomString(i);
    }

    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mibot/core/chatgpt/ChatGptAuth$Companion;", "", "<init>", "()V", "ISSUER", "", "REGISTER_CLIENT_ID", "APP_NAME", "PLAN_SCOPE", "SCOPES", "RESOURCE", "API_BASE", "USAGE_URL", "PROFILE_CLAIM", "DEFAULT_EXPIRES_SEC", "", "CLOCK_SKEW_MS", "TERMINAL_REFRESH_ERRORS", "", "getTERMINAL_REFRESH_ERRORS", "()Ljava/util/Set;", "DENIED_ERRORS", "PLAN_ERRORS", "REGION", "Lkotlin/text/Regex;", "PLAN", "failureOf", "Lcom/mibot/core/chatgpt/SignInFailure;", "code", "detail", "nonJson", "", "rejected", "Lcom/mibot/core/chatgpt/SignInException;", "r", "Lcom/mibot/core/chatgpt/TokenResult$Rejected;", "b64url", "b", "", "b64urlDecode", "s", "newHostId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getTERMINAL_REFRESH_ERRORS() {
            return ChatGptAuth.TERMINAL_REFRESH_ERRORS;
        }

        public static /* synthetic */ SignInFailure failureOf$default(Companion companion, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.failureOf(str, str2, z);
        }

        public final SignInFailure failureOf(String code, String detail, boolean nonJson) {
            Intrinsics.checkNotNullParameter(code, "code");
            String text = code + StringUtils.SPACE + (detail == null ? "" : detail);
            if (nonJson && (Intrinsics.areEqual(code, "http_403") || Intrinsics.areEqual(code, "http_429"))) {
                return SignInFailure.Blocked;
            }
            if (ChatGptAuth.REGION.containsMatchIn(text)) {
                return SignInFailure.Region;
            }
            if (Intrinsics.areEqual(code, "invalid_grant")) {
                return SignInFailure.CodeExpired;
            }
            if (ChatGptAuth.DENIED_ERRORS.contains(code)) {
                return SignInFailure.Denied;
            }
            if (ChatGptAuth.PLAN_ERRORS.contains(code) || ChatGptAuth.PLAN.containsMatchIn(text)) {
                return SignInFailure.NoPlanScope;
            }
            return SignInFailure.Exchange;
        }

        public final SignInException rejected(TokenResult.Rejected r) {
            Intrinsics.checkNotNullParameter(r, "r");
            return new SignInException(failureOf(r.getCode(), r.getDetail(), r.getNonJson()), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{r.getCode(), r.getDetail()}), " — ", null, null, 0, null, null, 62, null), null, r.getCode(), 4, null);
        }

        public final String b64url(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(b);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }

        public final byte[] b64urlDecode(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            byte[] bArrDecode = Base64.getUrlDecoder().decode(StringsKt.trimEnd(s, '='));
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return bArrDecode;
        }

        public final String newHostId() {
            return "urn:uuid:" + UUID.randomUUID();
        }
    }
}

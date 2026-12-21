package com.mibot.core.oauth;

import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.mibot.core.model.HttpSupport;
import com.mibot.core.model.ModelError;
import com.mibot.core.model.RawResponse;
import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: OpenRouterAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fJ\"\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u000f\u001a\u00020\fJ\"\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u000f\u001a\u00020\fJ\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/oauth/OpenRouterAuth;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "authUrl", "", "keysUrl", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;)V", "json", "Lkotlinx/serialization/json/Json;", "newAttempt", "Lcom/mibot/core/oauth/OpenRouterAttempt;", "callbackUrl", "authorizeUrl", "attempt", "accepts", "", "params", "", "readCallback", "exchange", "code", "(Ljava/lang/String;Lcom/mibot/core/oauth/OpenRouterAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenRouterAuth {
    public static final String API_BASE = "https://openrouter.ai/api/v1";
    public static final String AUTH_URL = "https://openrouter.ai/auth";
    public static final String CALLBACK_HOST = "localhost";
    private static final MediaType JSON_TYPE = MediaType.INSTANCE.get("application/json");
    public static final String KEYS_PAGE = "https://openrouter.ai/settings/keys";
    public static final String KEYS_URL = "https://openrouter.ai/api/v1/auth/keys";
    public static final String KEY_LABEL = "Omega";
    private final String authUrl;
    private final OkHttpClient http;
    private final Json json;
    private final String keysUrl;

    /* JADX INFO: renamed from: com.mibot.core.oauth.OpenRouterAuth$exchange$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenRouterAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.OpenRouterAuth", f = "OpenRouterAuth.kt", i = {0}, l = {80}, m = "exchange", n = {"this"}, s = {"L$0"})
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
            return OpenRouterAuth.this.exchange(null, null, this);
        }
    }

    public OpenRouterAuth(OkHttpClient http, String authUrl, String keysUrl) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(authUrl, "authUrl");
        Intrinsics.checkNotNullParameter(keysUrl, "keysUrl");
        this.http = http;
        this.authUrl = authUrl;
        this.keysUrl = keysUrl;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.oauth.OpenRouterAuth$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenRouterAuth.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ OpenRouterAuth(OkHttpClient okHttpClient, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? AUTH_URL : str, (i & 4) != 0 ? KEYS_URL : str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final OpenRouterAttempt newAttempt(String callbackUrl) {
        Intrinsics.checkNotNullParameter(callbackUrl, "callbackUrl");
        return new OpenRouterAttempt(Pkce.INSTANCE.state(), Pkce.verifier$default(Pkce.INSTANCE, 0, 1, null), callbackUrl);
    }

    public final String authorizeUrl(OpenRouterAttempt attempt) {
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        return HttpUrl.INSTANCE.get(this.authUrl).newBuilder().addQueryParameter("callback_url", attempt.getCallbackUrl()).addQueryParameter("code_challenge", attempt.getChallenge()).addQueryParameter("code_challenge_method", "S256").addQueryParameter("key_label", KEY_LABEL).addQueryParameter("state", attempt.getState()).build().getUrl();
    }

    public final boolean accepts(Map<String, String> params, OpenRouterAttempt attempt) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        String state = params.get("state");
        if (state != null) {
            return Intrinsics.areEqual(state, attempt.getState());
        }
        String str = params.get("code");
        if (!(str == null || str.length() == 0)) {
            return false;
        }
        String str2 = params.get("error");
        return !(str2 == null || str2.length() == 0);
    }

    public final String readCallback(Map<String, String> params, OpenRouterAttempt attempt) throws AccountSignInException {
        String strTake;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        String state = params.get("state");
        if (state != null && !Intrinsics.areEqual(state, attempt.getState())) {
            throw new AccountSignInException(AccountSignInFailure.Rejected, "state", null, 4, null);
        }
        String code = params.get("code");
        if (code != null) {
            if (!(code.length() > 0)) {
                code = null;
            }
            if (code != null) {
                if (state == null) {
                    throw new AccountSignInException(AccountSignInFailure.Rejected, "state", null, 4, null);
                }
                return code;
            }
        }
        AccountSignInFailure accountSignInFailure = AccountSignInFailure.Denied;
        String str = params.get("error");
        if (str == null || (strTake = StringsKt.take(str, 40)) == null) {
            strTake = "no_code";
        }
        throw new AccountSignInException(accountSignInFailure, strTake, null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object exchange(String code, OpenRouterAttempt attempt, Continuation<? super String> continuation) throws AccountSignInException {
        AnonymousClass1 anonymousClass1;
        Object objExecute;
        OpenRouterAuth openRouterAuth;
        Object objM13175constructorimpl;
        String it;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "code", code);
                    JsonElementBuildersKt.put(builder$iv, "code_verifier", attempt.getVerifier());
                    JsonElementBuildersKt.put(builder$iv, "code_challenge_method", "S256");
                    RequestBody body = companion.create(builder$iv.build().toString(), JSON_TYPE);
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    Request requestBuild = new Request.Builder().url(this.keysUrl).header(HttpHeaders.ACCEPT, "application/json").post(body).build();
                    anonymousClass2.L$0 = this;
                    anonymousClass2.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, requestBuild, anonymousClass2);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    openRouterAuth = this;
                    break;
                    break;
                case 1:
                    openRouterAuth = (OpenRouterAuth) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RawResponse raw = (RawResponse) objExecute;
            if (raw.getStatus() == 403) {
                throw new AccountSignInException(AccountSignInFailure.Expired, "http_403", null, 4, null);
            }
            if (raw.getStatus() != 429) {
                int status = raw.getStatus();
                if (!(500 <= status && status < 600)) {
                    if (raw.getStatus() == 200) {
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            OpenRouterAuth $this$exchange_u24lambda_u243 = openRouterAuth;
                            JsonElement toJsonElement = $this$exchange_u24lambda_u243.json.parseToJsonElement(raw.getBody());
                            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        JsonObject root = (JsonObject) objM13175constructorimpl;
                        JsonElement jsonElement = root != null ? (JsonElement) root.get((Object) "key") : null;
                        JsonPrimitive it2 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                        if (it2 != null) {
                            if (!it2.getIsString()) {
                                it2 = null;
                            }
                            if (it2 != null && (it = JsonElementKt.getContentOrNull(it2)) != null) {
                                String str = StringsKt.isBlank(it) ? false : true ? it : null;
                                if (str != null) {
                                    return str;
                                }
                            }
                        }
                        throw new AccountSignInException(AccountSignInFailure.Rejected, "no_key", null, 4, null);
                    }
                    throw new AccountSignInException(AccountSignInFailure.Rejected, "http_" + raw.getStatus(), null, 4, null);
                }
            }
            throw new AccountSignInException(AccountSignInFailure.Network, "http_" + raw.getStatus(), null, 4, null);
        } catch (ModelError e) {
            throw new AccountSignInException(AccountSignInFailure.Network, ProxyConfig.MATCH_HTTP, e);
        } catch (CancellationException e2) {
            throw e2;
        }
    }
}

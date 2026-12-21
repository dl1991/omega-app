package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.oauth.LoopbackCallback;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkHttp;
import java.net.InetAddress;
import java.net.ProxySelector;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenAIOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002>?B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\fJ\b\u0010\u001e\u001a\u00020\u0005H\u0016J\n\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0094@¢\u0006\u0002\u0010-J\u0016\u0010.\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0094@¢\u0006\u0002\u0010-J\u0015\u0010/\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b0J\u0010\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0002J\u0010\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u0005H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u0017X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR(\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010#R(\u0010$\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010#R\u001b\u00108\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b:\u0010;¨\u0006@"}, d2 = {"Lcom/openminis/app/auth/OpenAIOAuthManager;", "Lcom/openminis/app/auth/OAuthManager;", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "loginCallbackServer", "Lcom/openminis/app/auth/OAuthCallbackServer;", "expectedState", "performLogin", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authURL", "getAuthURL", "()Ljava/lang/String;", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "buildAuthorizationUrl", "value", "accountId", "getAccountId", "setAccountId", "(Ljava/lang/String;)V", "planType", "getPlanType", "setPlanType", "backfill", "Lcom/openminis/app/auth/OpenAIOAuthManager$IdTokenClaims;", "onTokensReceived", "", "json", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTokensRefreshed", "recordAccountClaims", "recordAccountClaims$app_githubDebug", "exchangeCodeJson", "code", "wrapIfNetworkError", "", "e", "logNetworkEnvironment", ImagesContract.URL, "systemAwareHttpClient", "Lokhttp3/OkHttpClient;", "getSystemAwareHttpClient", "()Lokhttp3/OkHttpClient;", "systemAwareHttpClient$delegate", "Lkotlin/Lazy;", "Companion", "IdTokenClaims", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAIOAuthManager extends OAuthManager {
    private static final String TAG = "CodexOAuth";
    private final String authURL;
    private final int callbackPort;
    private final String clientId;
    private final String clientSecret;
    private String expectedState;
    private OAuthCallbackServer loginCallbackServer;
    private final String redirectPath;
    private final String scopes;

    /* JADX INFO: renamed from: systemAwareHttpClient$delegate, reason: from kotlin metadata */
    private final Lazy systemAwareHttpClient;
    private final String tokenURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.auth.OpenAIOAuthManager$performLogin$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAIOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.OpenAIOAuthManager", f = "OpenAIOAuthManager.kt", i = {0}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "performLogin", n = {"this"}, s = {"L$0"})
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
            return OpenAIOAuthManager.this.performLogin(null, this);
        }
    }

    /* JADX INFO: compiled from: OpenAIOAuthManager.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\tJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ&\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/auth/OpenAIOAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "claimsFromIdToken", "Lcom/openminis/app/auth/OpenAIOAuthManager$IdTokenClaims;", HelperHandoff.KEY_TOKEN, "claimsFromIdToken$app_githubDebug", "claimsFromTokens", "json", "Lorg/json/JSONObject;", "claimsFromTokens$app_githubDebug", "login", "context", "Landroid/content/Context;", "instanceId", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroid/content/Context;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IdTokenClaims claimsFromIdToken$app_githubDebug(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            List parts = StringsKt.split$default((CharSequence) token, new String[]{"."}, false, 0, 6, (Object) null);
            if (parts.size() < 2) {
                return null;
            }
            byte[] bArrDecode = Base64.getUrlDecoder().decode((String) parts.get(1));
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            JSONObject payload = new JSONObject(new String(bArrDecode, Charsets.UTF_8));
            JSONObject auth = payload.optJSONObject("https://api.openai.com/auth");
            return new IdTokenClaims(claimsFromIdToken$claim(auth, payload, "chatgpt_account_id"), claimsFromIdToken$claim(auth, payload, "chatgpt_plan_type"), null, 4, null);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001f  */
        /* JADX WARN: Code duplicated, block: B:17:0x0032  */
        /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
        private static final String claimsFromIdToken$claim(JSONObject auth, JSONObject payload, String name) {
            String it;
            if (auth == null || (it = auth.optString(name)) == null) {
                it = payload.optString(name);
                Intrinsics.checkNotNull(it);
                if (!(it.length() > 0)) {
                    return null;
                }
            } else {
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it == null) {
                    it = payload.optString(name);
                    Intrinsics.checkNotNull(it);
                    if (!(it.length() > 0)) {
                        return null;
                    }
                }
            }
            return it;
        }

        private static final IdTokenClaims claimsFromTokens$of(JSONObject $json, String field) {
            Object objM13175constructorimpl;
            String it = $json.optString(field, "");
            Intrinsics.checkNotNull(it);
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it == null) {
                return null;
            }
            Companion $this$claimsFromTokens_u24of_u24lambda_u244_u24lambda_u243 = OpenAIOAuthManager.INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl($this$claimsFromTokens_u24of_u24lambda_u244_u24lambda_u243.claimsFromIdToken$app_githubDebug(it));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return (IdTokenClaims) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }

        public final IdTokenClaims claimsFromTokens$app_githubDebug(JSONObject json) {
            String accountId;
            String planType;
            Intrinsics.checkNotNullParameter(json, "json");
            String source = "id_token";
            IdTokenClaims id = claimsFromTokens$of(json, "id_token");
            IdTokenClaims access = claimsFromTokens$of(json, "access_token");
            if (id == null || (accountId = id.getAccountId()) == null) {
                accountId = access != null ? access.getAccountId() : null;
            }
            if (id == null || (planType = id.getPlanType()) == null) {
                planType = access != null ? access.getPlanType() : null;
            }
            if (accountId == null && planType == null) {
                return null;
            }
            if ((id != null ? id.getAccountId() : null) == null) {
                if ((access != null ? access.getAccountId() : null) != null) {
                    source = "access_token";
                } else {
                    source = null;
                }
            }
            return new IdTokenClaims(accountId, planType, source);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object login(Context context, String instanceId, ProviderRepository providerRepository, Continuation<? super String> continuation) {
            OpenAIOAuthManager$Companion$login$1 openAIOAuthManager$Companion$login$1;
            Object objPerformLogin;
            if (continuation instanceof OpenAIOAuthManager$Companion$login$1) {
                openAIOAuthManager$Companion$login$1 = (OpenAIOAuthManager$Companion$login$1) continuation;
                if ((openAIOAuthManager$Companion$login$1.label & Integer.MIN_VALUE) != 0) {
                    openAIOAuthManager$Companion$login$1.label -= Integer.MIN_VALUE;
                } else {
                    openAIOAuthManager$Companion$login$1 = new OpenAIOAuthManager$Companion$login$1(this, continuation);
                }
            } else {
                openAIOAuthManager$Companion$login$1 = new OpenAIOAuthManager$Companion$login$1(this, continuation);
            }
            Object $result = openAIOAuthManager$Companion$login$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (openAIOAuthManager$Companion$login$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    OpenAIOAuthManager manager = new OpenAIOAuthManager(context, instanceId);
                    openAIOAuthManager$Companion$login$1.L$0 = instanceId;
                    openAIOAuthManager$Companion$login$1.L$1 = providerRepository;
                    openAIOAuthManager$Companion$login$1.label = 1;
                    objPerformLogin = manager.performLogin(context, openAIOAuthManager$Companion$login$1);
                    if (objPerformLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ProviderRepository providerRepository2 = (ProviderRepository) openAIOAuthManager$Companion$login$1.L$1;
                    instanceId = (String) openAIOAuthManager$Companion$login$1.L$0;
                    ResultKt.throwOnFailure($result);
                    providerRepository = providerRepository2;
                    objPerformLogin = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String token = (String) objPerformLogin;
            providerRepository.saveApiKey(instanceId, token);
            return token;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAIOAuthManager(Context context, String instanceId) {
        super(context, instanceId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.authURL = "https://auth.openai.com/oauth/authorize";
        this.tokenURL = "https://auth.openai.com/oauth/token";
        this.clientId = "app_EMoamEEZ73f0CkXaXp7hrann";
        this.callbackPort = 1455;
        this.redirectPath = LoopbackCallback.PATH;
        this.scopes = "openid profile email offline_access";
        this.systemAwareHttpClient = LazyKt.lazy(new Function0() { // from class: com.openminis.app.auth.OpenAIOAuthManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OpenAIOAuthManager.systemAwareHttpClient_delegate$lambda$8();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object performLogin(Context context, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        OpenAIOAuthManager openAIOAuthManager;
        Object objWithContext;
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
                openAIOAuthManager = this;
                AppLogger.INSTANCE.info(TAG, "=== OAuth login started (instance=" + openAIOAuthManager.getInstanceId() + ") ===");
                OAuthCallbackServer oAuthCallbackServer = openAIOAuthManager.loginCallbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                openAIOAuthManager.loginCallbackServer = null;
                String authUrl = openAIOAuthManager.buildAuthorizationUrl();
                String redactedAuthUrl = OAuthLogRedaction.INSTANCE.url(authUrl);
                AppLogger.INSTANCE.info(TAG, "authorize URL: " + redactedAuthUrl);
                AppLogger.INSTANCE.info(TAG, "redirect_uri=" + openAIOAuthManager.getRedirectUri() + " callbackPort=" + openAIOAuthManager.getCallbackPort());
                CoroutineDispatcher io2 = Dispatchers.getIO();
                OpenAIOAuthManager$performLogin$accessToken$1 openAIOAuthManager$performLogin$accessToken$1 = new OpenAIOAuthManager$performLogin$accessToken$1(openAIOAuthManager, context, authUrl, null);
                anonymousClass1.L$0 = openAIOAuthManager;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io2, openAIOAuthManager$performLogin$accessToken$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                OpenAIOAuthManager openAIOAuthManager2 = (OpenAIOAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                openAIOAuthManager = openAIOAuthManager2;
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String accessToken = (String) objWithContext;
        AppLogger.INSTANCE.info(TAG, "=== OAuth login complete (instance=" + openAIOAuthManager.getInstanceId() + " tokenLen=" + accessToken.length() + ") ===");
        return accessToken;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getAuthURL() {
        return this.authURL;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getTokenURL() {
        return this.tokenURL;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getClientId() {
        return this.clientId;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getClientSecret() {
        return this.clientSecret;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public int getCallbackPort() {
        return this.callbackPort;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getRedirectPath() {
        return this.redirectPath;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getScopes() {
        return this.scopes;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String buildAuthorizationUrl() {
        Pair<String, String> pairGeneratePKCE = generatePKCE();
        String verifier = pairGeneratePKCE.component1();
        String challenge = pairGeneratePKCE.component2();
        saveOAuthString("verifier", verifier);
        String state = generateState();
        this.expectedState = state;
        AppLogger.INSTANCE.debug(TAG, "PKCE: verifierLen=" + verifier.length() + " stateLen=" + state.length());
        return getAuthURL() + "?" + CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{"client_id=" + getClientId(), "redirect_uri=" + Uri.encode(getRedirectUri()), "response_type=code", "scope=" + Uri.encode(getScopes()), "state=" + state, "code_challenge=" + challenge, "code_challenge_method=S256", "codex_cli_simplified_flow=true", "originator=codex_cli_rs", "id_token_add_organizations=true"}), "&", null, null, 0, null, null, 62, null);
    }

    public final String getAccountId() {
        String strLoadOAuthString = loadOAuthString("account_id");
        if (strLoadOAuthString != null) {
            return strLoadOAuthString;
        }
        IdTokenClaims idTokenClaimsBackfill = backfill();
        if (idTokenClaimsBackfill != null) {
            return idTokenClaimsBackfill.getAccountId();
        }
        return null;
    }

    private final void setAccountId(String value) {
        if (value != null) {
            saveOAuthString("account_id", value);
        }
    }

    public final String getPlanType() {
        String strLoadOAuthString = loadOAuthString("plan_type");
        if (strLoadOAuthString != null) {
            return strLoadOAuthString;
        }
        IdTokenClaims idTokenClaimsBackfill = backfill();
        if (idTokenClaimsBackfill != null) {
            return idTokenClaimsBackfill.getPlanType();
        }
        return null;
    }

    private final void setPlanType(String value) {
        if (value != null) {
            saveOAuthString("plan_type", value);
        }
    }

    private final IdTokenClaims backfill() {
        IdTokenClaims claims;
        Companion companion = INSTANCE;
        JSONObject jSONObjectLoadStoredTokens = loadStoredTokens();
        if (jSONObjectLoadStoredTokens == null || (claims = companion.claimsFromTokens$app_githubDebug(jSONObjectLoadStoredTokens)) == null) {
            return null;
        }
        boolean wrote = false;
        if (claims.getAccountId() != null && loadOAuthString("account_id") == null) {
            setAccountId(claims.getAccountId());
            wrote = true;
        }
        if (claims.getPlanType() != null && loadOAuthString("plan_type") == null) {
            setPlanType(claims.getPlanType());
            wrote = true;
        }
        if (wrote) {
            AppLogger.INSTANCE.info(TAG, "account claims backfilled (instance=" + getInstanceId() + " hasAccountId=" + (claims.getAccountId() != null) + " source=" + claims.getSource() + ")");
        }
        return claims;
    }

    @Override // com.openminis.app.auth.OAuthManager
    protected Object onTokensReceived(JSONObject json, Continuation<? super Unit> continuation) {
        recordAccountClaims$app_githubDebug(json);
        return Unit.INSTANCE;
    }

    @Override // com.openminis.app.auth.OAuthManager
    protected Object onTokensRefreshed(JSONObject json, Continuation<? super Unit> continuation) {
        recordAccountClaims$app_githubDebug(json);
        return Unit.INSTANCE;
    }

    public final void recordAccountClaims$app_githubDebug(JSONObject json) {
        String it;
        String it2;
        Intrinsics.checkNotNullParameter(json, "json");
        IdTokenClaims claims = INSTANCE.claimsFromTokens$app_githubDebug(json);
        if (claims != null && (it2 = claims.getAccountId()) != null) {
            setAccountId(it2);
        }
        if (claims != null && (it = claims.getPlanType()) != null) {
            setPlanType(it);
        }
        AppLogger.INSTANCE.info(TAG, "account claims (instance=" + getInstanceId() + " hasAccountId=" + ((claims != null ? claims.getAccountId() : null) != null) + " source=" + (claims != null ? claims.getSource() : null) + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exchangeCodeJson(String code) throws Exception {
        String responseBody;
        Class<?> cls;
        JSONObject $this$exchangeCodeJson_u24lambda_u244 = new JSONObject();
        $this$exchangeCodeJson_u24lambda_u244.put("grant_type", "authorization_code");
        $this$exchangeCodeJson_u24lambda_u244.put("client_id", getClientId());
        $this$exchangeCodeJson_u24lambda_u244.put("code", code);
        $this$exchangeCodeJson_u24lambda_u244.put("redirect_uri", getRedirectUri());
        String strLoadOAuthString = loadOAuthString("verifier");
        if (strLoadOAuthString == null) {
            strLoadOAuthString = "";
        }
        $this$exchangeCodeJson_u24lambda_u244.put("code_verifier", strLoadOAuthString);
        JSONObject jsonBody = $this$exchangeCodeJson_u24lambda_u244;
        AppLogger.INSTANCE.info(TAG, "token exchange POST " + getTokenURL() + " bodyLen=" + jsonBody.toString().length());
        logNetworkEnvironment(getTokenURL());
        Request.Builder builderUrl = new Request.Builder().url(getTokenURL());
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = jsonBody.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request request = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json"))).build();
        Response response = null;
        int attempt = 1;
        Exception lastError = null;
        while (attempt < 4) {
            try {
                response = NetworkHttp.INSTANCE.client(getNetTag(), getSystemAwareHttpClient()).newCall(request).execute();
                lastError = null;
                break;
            } catch (Exception e) {
                JSONObject jsonBody2 = jsonBody;
                Request request2 = request;
                AppLogger.INSTANCE.warning(TAG, "token exchange attempt " + attempt + " failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                lastError = e;
                if (attempt < 3) {
                    Thread.sleep(((long) attempt) * 1000);
                }
                attempt++;
                jsonBody = jsonBody2;
                request = request2;
            }
        }
        if (response == null) {
            AppLogger.INSTANCE.error(TAG, "token exchange failed after 3 attempts: " + ((lastError == null || (cls = lastError.getClass()) == null) ? null : cls.getSimpleName()) + ": " + (lastError != null ? lastError.getMessage() : null));
            if (lastError != null) {
                Exception it = lastError;
                Throwable thWrapIfNetworkError = wrapIfNetworkError(it);
                if (thWrapIfNetworkError != null) {
                    throw thWrapIfNetworkError;
                }
            }
            throw new Exception("Token exchange failed");
        }
        int responseCode = response.code();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (responseBody = responseBodyBody.string()) == null) {
            responseBody = "";
        }
        response.close();
        AppLogger.INSTANCE.info(TAG, "token exchange response: " + responseCode + " bodyLen=" + responseBody.length() + " body[0..500]=" + StringsKt.take(OAuthLogRedaction.INSTANCE.jsonBody(responseBody), 500));
        if (!(200 <= responseCode && responseCode < 300)) {
            AppLogger.INSTANCE.error(TAG, "token exchange non-2xx: " + responseCode);
            throw new Exception("Token exchange failed (" + responseCode + "): " + responseBody);
        }
        JSONObject json = new JSONObject(responseBody);
        String accessToken = json.optString("access_token", "");
        Intrinsics.checkNotNull(accessToken);
        if (accessToken.length() == 0) {
            AppLogger.INSTANCE.error(TAG, "no access_token field in response");
            throw new Exception("No access_token in response");
        }
        long expiresIn = json.optLong("expires_in", 0L);
        if (expiresIn > 0) {
            json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
        }
        String string2 = json.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        saveOAuthString("tokens", string2);
        recordAccountClaims$app_githubDebug(json);
        AppLogger.INSTANCE.info(TAG, "token exchange OK accessTokenLen=" + accessToken.length() + " expiresIn=" + expiresIn + "s hasRefresh=" + json.has("refresh_token"));
        return accessToken;
    }

    private final Throwable wrapIfNetworkError(Throwable e) {
        if ((e instanceof UnknownHostException) || (e instanceof SocketTimeoutException)) {
            return new OAuthNetworkUnreachableException(e);
        }
        return e;
    }

    private final void logNetworkEnvironment(String url) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OpenAIOAuthManager openAIOAuthManager = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(url).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String host = (String) objM13175constructorimpl;
        if (host == null) {
            return;
        }
        try {
            InetAddress addr = InetAddress.getByName(host);
            AppLogger.INSTANCE.info(TAG, "dns: " + host + " → " + addr.getHostAddress());
        } catch (Exception e) {
            AppLogger.INSTANCE.warning(TAG, "dns lookup FAILED for " + host + ": " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            AppLogger.INSTANCE.info(TAG, "proxy chain for " + host + ": " + ProxySelector.getDefault().select(new URI(url)));
        } catch (Exception e2) {
            AppLogger.INSTANCE.warning(TAG, "proxy lookup failed: " + e2.getMessage());
        }
    }

    private final OkHttpClient getSystemAwareHttpClient() {
        return (OkHttpClient) this.systemAwareHttpClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient systemAwareHttpClient_delegate$lambda$8() {
        OkHttpClient.Builder timeout = new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS);
        ProxySelector proxySelector = ProxySelector.getDefault();
        Intrinsics.checkNotNullExpressionValue(proxySelector, "getDefault(...)");
        OkHttpClient.Builder this_$iv = timeout.proxySelector(proxySelector);
        return this_$iv.addNetworkInterceptor(new Interceptor() { // from class: com.openminis.app.auth.OpenAIOAuthManager$systemAwareHttpClient_delegate$lambda$8$$inlined$-addNetworkInterceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request req = chain.request();
                Connection connection = chain.connection();
                Route route = connection != null ? connection.getRoute() : null;
                AppLogger.INSTANCE.info("CodexOAuth", "okhttp connect: url=" + req.url() + " via proxy=" + (route != null ? route.proxy() : null) + " socket=" + (route != null ? route.socketAddress() : null));
                return chain.proceed(req);
            }
        }).build();
    }

    /* JADX INFO: compiled from: OpenAIOAuthManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/auth/OpenAIOAuthManager$IdTokenClaims;", "", "accountId", "", "planType", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountId", "()Ljava/lang/String;", "getPlanType", "getSource", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IdTokenClaims {
        public static final int $stable = 0;
        private final String accountId;
        private final String planType;
        private final String source;

        public static /* synthetic */ IdTokenClaims copy$default(IdTokenClaims idTokenClaims, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = idTokenClaims.accountId;
            }
            if ((i & 2) != 0) {
                str2 = idTokenClaims.planType;
            }
            if ((i & 4) != 0) {
                str3 = idTokenClaims.source;
            }
            return idTokenClaims.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccountId() {
            return this.accountId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPlanType() {
            return this.planType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public final IdTokenClaims copy(String accountId, String planType, String source) {
            return new IdTokenClaims(accountId, planType, source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdTokenClaims)) {
                return false;
            }
            IdTokenClaims idTokenClaims = (IdTokenClaims) other;
            return Intrinsics.areEqual(this.accountId, idTokenClaims.accountId) && Intrinsics.areEqual(this.planType, idTokenClaims.planType) && Intrinsics.areEqual(this.source, idTokenClaims.source);
        }

        public int hashCode() {
            return ((((this.accountId == null ? 0 : this.accountId.hashCode()) * 31) + (this.planType == null ? 0 : this.planType.hashCode())) * 31) + (this.source != null ? this.source.hashCode() : 0);
        }

        public String toString() {
            return "IdTokenClaims(accountId=" + this.accountId + ", planType=" + this.planType + ", source=" + this.source + ")";
        }

        public IdTokenClaims(String accountId, String planType, String source) {
            this.accountId = accountId;
            this.planType = planType;
            this.source = source;
        }

        public /* synthetic */ IdTokenClaims(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }

        public final String getAccountId() {
            return this.accountId;
        }

        public final String getPlanType() {
            return this.planType;
        }

        public final String getSource() {
            return this.source;
        }
    }
}

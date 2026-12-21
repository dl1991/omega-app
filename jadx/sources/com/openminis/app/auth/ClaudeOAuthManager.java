package com.openminis.app.auth;

import android.content.Context;
import android.util.Log;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.repository.ProviderRepository;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: ClaudeOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u000e\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\u001fJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010\u001fJ\u0014\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$H\u0016J\b\u0010%\u001a\u00020\u0005H\u0016R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\n¨\u0006("}, d2 = {"Lcom/openminis/app/auth/ClaudeOAuthManager;", "Lcom/openminis/app/auth/OAuthManager;", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "authURL", "getAuthURL", "()Ljava/lang/String;", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "performLogin", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeCodeJson", "code", "refreshToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshTokenClassified", "Lcom/openminis/app/auth/ClaudeOAuthManager$RefreshOutcome;", "validAccessToken", "generateAndSavePKCE", "Lkotlin/Pair;", "generateAndSaveState", "Companion", "RefreshOutcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClaudeOAuthManager extends OAuthManager {
    public static final int $stable = 0;
    private static final long REFRESH_BUFFER_MS = 300000;
    private static final String TAG = "ClaudeOAuth";
    private static OAuthCallbackServer callbackServer;
    private final String authURL;
    private final int callbackPort;
    private final String clientId;
    private final String clientSecret;
    private final String redirectPath;
    private final String scopes;
    private final String tokenURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, Mutex> refreshMutexes = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.openminis.app.auth.ClaudeOAuthManager$performLogin$1, reason: invalid class name */
    /* JADX INFO: compiled from: ClaudeOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.ClaudeOAuthManager", f = "ClaudeOAuthManager.kt", i = {0}, l = {142}, m = "performLogin", n = {"this"}, s = {"L$0"})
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
            return ClaudeOAuthManager.this.performLogin(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.ClaudeOAuthManager$refreshToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ClaudeOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.ClaudeOAuthManager", f = "ClaudeOAuthManager.kt", i = {}, l = {276}, m = "refreshToken", n = {}, s = {})
    static final class C14041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14041(Continuation<? super C14041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClaudeOAuthManager.this.refreshToken(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClaudeOAuthManager(Context context, String instanceId) {
        super(context, instanceId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.authURL = "https://claude.ai/oauth/authorize";
        this.tokenURL = "https://claude.ai/v1/oauth/token";
        this.clientId = "9d1c250a-e61b-44d9-88ed-5944d1962f5e";
        this.callbackPort = 54545;
        this.redirectPath = XAIOAuthManager.CALLBACK_PATH;
        this.scopes = "org:create_api_key user:profile user:inference";
    }

    /* JADX INFO: compiled from: ClaudeOAuthManager.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J&\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/auth/ClaudeOAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "ANTHROPIC_OAUTH_IDENTIFIER_PROMPT", "getANTHROPIC_OAUTH_IDENTIFIER_PROMPT", "()Ljava/lang/String;", "REFRESH_BUFFER_MS", "", "callbackServer", "Lcom/openminis/app/auth/OAuthCallbackServer;", "refreshMutexes", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "mutexFor", "instanceId", "login", "context", "Landroid/content/Context;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroid/content/Context;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getANTHROPIC_OAUTH_IDENTIFIER_PROMPT() {
            if (!(str.length() == 0)) {
                return str;
            }
            throw new IllegalStateException("ANTHROPIC_OAUTH_IDENTIFIER_PROMPT is not configured. Copy app/provider-customization.properties.example to app/provider-customization.properties and set ANTHROPIC_OAUTH_IDENTIFIER_PROMPT before using Claude Code OAuth.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Mutex mutexFor(String instanceId) {
            Object objPutIfAbsent;
            ConcurrentMap $this$getOrPut$iv = ClaudeOAuthManager.refreshMutexes;
            Object default$iv = $this$getOrPut$iv.get(instanceId);
            if (default$iv == null && (objPutIfAbsent = $this$getOrPut$iv.putIfAbsent(instanceId, (default$iv = MutexKt.Mutex$default(false, 1, null)))) != null) {
                default$iv = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(default$iv, "getOrPut(...)");
            return (Mutex) default$iv;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object login(Context context, String instanceId, ProviderRepository providerRepository, Continuation<? super String> continuation) {
            ClaudeOAuthManager$Companion$login$1 claudeOAuthManager$Companion$login$1;
            Object objPerformLogin;
            if (continuation instanceof ClaudeOAuthManager$Companion$login$1) {
                claudeOAuthManager$Companion$login$1 = (ClaudeOAuthManager$Companion$login$1) continuation;
                if ((claudeOAuthManager$Companion$login$1.label & Integer.MIN_VALUE) != 0) {
                    claudeOAuthManager$Companion$login$1.label -= Integer.MIN_VALUE;
                } else {
                    claudeOAuthManager$Companion$login$1 = new ClaudeOAuthManager$Companion$login$1(this, continuation);
                }
            } else {
                claudeOAuthManager$Companion$login$1 = new ClaudeOAuthManager$Companion$login$1(this, continuation);
            }
            Object $result = claudeOAuthManager$Companion$login$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (claudeOAuthManager$Companion$login$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ClaudeOAuthManager manager = new ClaudeOAuthManager(context, instanceId);
                    claudeOAuthManager$Companion$login$1.L$0 = instanceId;
                    claudeOAuthManager$Companion$login$1.L$1 = providerRepository;
                    claudeOAuthManager$Companion$login$1.label = 1;
                    objPerformLogin = manager.performLogin(context, claudeOAuthManager$Companion$login$1);
                    if (objPerformLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ProviderRepository providerRepository2 = (ProviderRepository) claudeOAuthManager$Companion$login$1.L$1;
                    instanceId = (String) claudeOAuthManager$Companion$login$1.L$0;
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

    /* JADX INFO: compiled from: ClaudeOAuthManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/auth/ClaudeOAuthManager$RefreshOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "INVALID_GRANT", "TRANSIENT", "NO_TOKEN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum RefreshOutcome {
        SUCCESS,
        INVALID_GRANT,
        TRANSIENT,
        NO_TOKEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<RefreshOutcome> getEntries() {
            return $ENTRIES;
        }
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object performLogin(Context context, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        ClaudeOAuthManager claudeOAuthManager;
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
                claudeOAuthManager = this;
                Log.i(TAG, "=== Anthropic OAuth login started (instance: " + claudeOAuthManager.getInstanceId() + ") ===");
                OAuthCallbackServer oAuthCallbackServer = callbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                callbackServer = null;
                String authUrl = claudeOAuthManager.buildAuthorizationUrl();
                CoroutineDispatcher io2 = Dispatchers.getIO();
                ClaudeOAuthManager$performLogin$accessToken$1 claudeOAuthManager$performLogin$accessToken$1 = new ClaudeOAuthManager$performLogin$accessToken$1(claudeOAuthManager, context, authUrl, null);
                anonymousClass1.L$0 = claudeOAuthManager;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io2, claudeOAuthManager$performLogin$accessToken$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ClaudeOAuthManager claudeOAuthManager2 = (ClaudeOAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                claudeOAuthManager = claudeOAuthManager2;
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String accessToken = (String) objWithContext;
        Log.i(TAG, "=== Anthropic OAuth login complete (instance: " + claudeOAuthManager.getInstanceId() + ") ===");
        return accessToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exchangeCodeJson(String code) throws Exception {
        String responseBody;
        JSONObject $this$exchangeCodeJson_u24lambda_u240 = new JSONObject();
        $this$exchangeCodeJson_u24lambda_u240.put("grant_type", "authorization_code");
        $this$exchangeCodeJson_u24lambda_u240.put("client_id", getClientId());
        $this$exchangeCodeJson_u24lambda_u240.put("code", code);
        $this$exchangeCodeJson_u24lambda_u240.put("redirect_uri", getRedirectUri());
        String strLoadOAuthString = loadOAuthString("verifier");
        if (strLoadOAuthString == null) {
            strLoadOAuthString = "";
        }
        $this$exchangeCodeJson_u24lambda_u240.put("code_verifier", strLoadOAuthString);
        String strLoadOAuthString2 = loadOAuthString("state");
        if (strLoadOAuthString2 == null) {
            strLoadOAuthString2 = "";
        }
        $this$exchangeCodeJson_u24lambda_u240.put("state", strLoadOAuthString2);
        Log.d(TAG, "Token exchange: POST " + getTokenURL());
        Request.Builder builderApplyClaudeCliMimicryHeaders = ClaudeCliMimicryHeadersKt.applyClaudeCliMimicryHeaders(new Request.Builder().url(getTokenURL()));
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = $this$exchangeCodeJson_u24lambda_u240.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request request = builderApplyClaudeCliMimicryHeaders.post(companion.create(string, MediaType.INSTANCE.get("application/json"))).build();
        Response response = null;
        IOException lastError = null;
        for (int attempt = 1; attempt < 4; attempt++) {
            try {
                response = getHttpClient().newCall(request).execute();
                lastError = null;
                break;
            } catch (IOException e) {
                Log.w(TAG, "Token exchange attempt " + attempt + " failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                lastError = e;
                if (attempt < 3) {
                    Thread.sleep(((long) attempt) * 1000);
                }
            }
        }
        if (response == null) {
            Exception e2 = lastError == null ? new Exception("Token exchange failed") : lastError;
            if ((e2 instanceof UnknownHostException) || (e2 instanceof SocketTimeoutException)) {
                throw new OAuthNetworkUnreachableException(e2);
            }
            throw e2;
        }
        int responseCode = response.code();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (responseBody = responseBodyBody.string()) == null) {
            responseBody = "";
        }
        response.close();
        if (!(200 <= responseCode && responseCode < 300)) {
            Log.e(TAG, "Token exchange failed: " + responseCode + StringUtils.SPACE + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null));
            throw new Exception("Token exchange failed (" + responseCode + "): " + responseBody);
        }
        JSONObject json = new JSONObject(responseBody);
        String accessToken = json.optString("access_token", "");
        Intrinsics.checkNotNull(accessToken);
        if (accessToken.length() == 0) {
            throw new Exception("No access_token in response");
        }
        long expiresIn = json.optLong("expires_in", 0L);
        if (expiresIn > 0) {
            json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
        }
        String string2 = json.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        saveOAuthString("tokens", string2);
        Log.i(TAG, "Token exchange successful. Expires in " + expiresIn + "s, has refresh: " + json.has("refresh_token"));
        return accessToken;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.auth.OAuthManager
    public Object refreshToken(Continuation<? super Boolean> continuation) {
        C14041 c14041;
        Object objRefreshTokenClassified;
        if (continuation instanceof C14041) {
            c14041 = (C14041) continuation;
            if ((c14041.label & Integer.MIN_VALUE) != 0) {
                c14041.label -= Integer.MIN_VALUE;
            } else {
                c14041 = new C14041(continuation);
            }
        } else {
            c14041 = new C14041(continuation);
        }
        Object $result = c14041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14041.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c14041.label = 1;
                objRefreshTokenClassified = refreshTokenClassified(c14041);
                if (objRefreshTokenClassified == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objRefreshTokenClassified = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(objRefreshTokenClassified == RefreshOutcome.SUCCESS);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.ClaudeOAuthManager$refreshTokenClassified$2, reason: invalid class name */
    /* JADX INFO: compiled from: ClaudeOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/auth/ClaudeOAuthManager$RefreshOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.ClaudeOAuthManager$refreshTokenClassified$2", f = "ClaudeOAuthManager.kt", i = {0}, l = {429}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RefreshOutcome>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ClaudeOAuthManager.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RefreshOutcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x0151  */
        /* JADX WARN: Code duplicated, block: B:54:0x0154 A[Catch: Exception -> 0x023b, all -> 0x0252, TRY_LEAVE, TryCatch #2 {all -> 0x0252, blocks: (B:12:0x005c, B:18:0x006b, B:26:0x0083, B:38:0x00b4, B:47:0x0144, B:54:0x0154, B:57:0x0162, B:59:0x016e), top: B:87:0x005c }] */
        /* JADX WARN: Code duplicated, block: B:56:0x015f A[Catch: all -> 0x0067, Exception -> 0x013e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x013e, blocks: (B:40:0x0134, B:56:0x015f), top: B:85:0x0134 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x016e A[Catch: Exception -> 0x023b, all -> 0x0252, TRY_LEAVE, TryCatch #2 {all -> 0x0252, blocks: (B:12:0x005c, B:18:0x006b, B:26:0x0083, B:38:0x00b4, B:47:0x0144, B:54:0x0154, B:57:0x0162, B:59:0x016e), top: B:87:0x005c }] */
        /* JADX WARN: Code duplicated, block: B:62:0x017c  */
        /* JADX WARN: Code duplicated, block: B:64:0x01ab A[Catch: Exception -> 0x0239, all -> 0x0250, TRY_LEAVE, TryCatch #0 {all -> 0x0250, blocks: (B:61:0x0178, B:63:0x017d, B:74:0x023d, B:64:0x01ab, B:67:0x01d5, B:68:0x020a), top: B:84:0x00b4 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x01d5 A[Catch: Exception -> 0x0239, all -> 0x0250, TRY_ENTER, TryCatch #0 {all -> 0x0250, blocks: (B:61:0x0178, B:63:0x017d, B:74:0x023d, B:64:0x01ab, B:67:0x01d5, B:68:0x020a), top: B:84:0x00b4 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x020a A[Catch: Exception -> 0x0239, all -> 0x0250, TRY_LEAVE, TryCatch #0 {all -> 0x0250, blocks: (B:61:0x0178, B:63:0x017d, B:74:0x023d, B:64:0x01ab, B:67:0x01d5, B:68:0x020a), top: B:84:0x00b4 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Mutex $this$withLock_u24default$iv;
            Object $result2;
            Object owner$iv;
            ClaudeOAuthManager claudeOAuthManager;
            RefreshOutcome refreshOutcome;
            String responseBody;
            boolean z;
            boolean isInvalidGrant;
            JSONObject json;
            long expiresIn;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex mutex = ClaudeOAuthManager.INSTANCE.mutexFor(ClaudeOAuthManager.this.getInstanceId());
                    ClaudeOAuthManager claudeOAuthManager2 = ClaudeOAuthManager.this;
                    $this$withLock_u24default$iv = mutex;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = claudeOAuthManager2;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = $result;
                    owner$iv = null;
                    claudeOAuthManager = claudeOAuthManager2;
                    break;
                    break;
                case 1:
                    $result2 = $result;
                    claudeOAuthManager = (ClaudeOAuthManager) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                JSONObject stored = claudeOAuthManager.loadStoredTokens();
                try {
                    if (stored == null) {
                        refreshOutcome = RefreshOutcome.NO_TOKEN;
                    } else {
                        String strOptString = stored.optString("refresh_token", "");
                        if (strOptString.length() == 0) {
                            refreshOutcome = RefreshOutcome.NO_TOKEN;
                        } else {
                            String refreshTokenValue = strOptString;
                            ClaudeOAuthManager claudeOAuthManager3 = claudeOAuthManager;
                            long priorExpireAt = stored.optLong("expire_at", 0L);
                            JSONObject stored2 = claudeOAuthManager3.loadStoredTokens();
                            long freshCheck = stored2 != null ? stored2.optLong("expire_at", 0L) : 0L;
                            if (freshCheck > priorExpireAt && freshCheck > System.currentTimeMillis()) {
                                Log.d(ClaudeOAuthManager.TAG, "Refresh skipped — fresher token already present (concurrent refresh coalesced)");
                                refreshOutcome = RefreshOutcome.SUCCESS;
                            } else {
                                try {
                                    try {
                                        JSONObject $this$invokeSuspend_u24lambda_u242_u24lambda_u241 = new JSONObject();
                                        $this$invokeSuspend_u24lambda_u242_u24lambda_u241.put("grant_type", "refresh_token");
                                        $this$invokeSuspend_u24lambda_u242_u24lambda_u241.put("client_id", claudeOAuthManager3.getClientId());
                                        $this$invokeSuspend_u24lambda_u242_u24lambda_u241.put("refresh_token", refreshTokenValue);
                                        Log.d(ClaudeOAuthManager.TAG, "Refreshing OAuth token via JSON POST to " + claudeOAuthManager3.getTokenURL());
                                        Request.Builder builderApplyClaudeCliMimicryHeaders = ClaudeCliMimicryHeadersKt.applyClaudeCliMimicryHeaders(new Request.Builder().url(claudeOAuthManager3.getTokenURL()));
                                        RequestBody.Companion companion = RequestBody.INSTANCE;
                                        String string = $this$invokeSuspend_u24lambda_u242_u24lambda_u241.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        String str = "";
                                        Request request = builderApplyClaudeCliMimicryHeaders.post(companion.create(string, MediaType.INSTANCE.get("application/json"))).build();
                                        Response response = claudeOAuthManager3.getHttpClient().newCall(request).execute();
                                        int responseCode = response.code();
                                        ResponseBody responseBodyBody = response.body();
                                        if (responseBodyBody != null) {
                                            try {
                                                String strString = responseBodyBody.string();
                                                if (strString != null) {
                                                    str = strString;
                                                }
                                                responseBody = str;
                                                response.close();
                                                if (200 <= responseCode || responseCode >= 300) {
                                                    z = false;
                                                } else {
                                                    z = true;
                                                }
                                                try {
                                                    if (z) {
                                                        json = new JSONObject(responseBody);
                                                        if (!json.has("refresh_token")) {
                                                            json.put("refresh_token", refreshTokenValue);
                                                        }
                                                        expiresIn = json.optLong("expires_in", 0L);
                                                        if (expiresIn > 0) {
                                                            json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
                                                        }
                                                        String string2 = json.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                        claudeOAuthManager3.saveOAuthString("tokens", string2);
                                                        Log.i(ClaudeOAuthManager.TAG, "Token refresh successful. Expires in " + expiresIn + "s");
                                                        refreshOutcome = RefreshOutcome.SUCCESS;
                                                    } else {
                                                        isInvalidGrant = OAuthManager.INSTANCE.isRefreshRejected(responseCode, responseBody, SetsKt.setOf((Object[]) new String[]{"invalid_grant", "invalid_token", "invalid_request", "unauthorized_client"}));
                                                        if (isInvalidGrant) {
                                                            Log.e(ClaudeOAuthManager.TAG, "Refresh token invalid (" + responseCode + "): " + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null) + " — marking for re-login");
                                                            Intrinsics.checkNotNull(refreshTokenValue);
                                                            claudeOAuthManager3.markNeedsReauth(refreshTokenValue);
                                                            refreshOutcome = RefreshOutcome.INVALID_GRANT;
                                                        } else {
                                                            Log.w(ClaudeOAuthManager.TAG, "Token refresh transient failure (" + responseCode + "): " + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null) + " — keeping token");
                                                            refreshOutcome = RefreshOutcome.TRANSIENT;
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    Log.w(ClaudeOAuthManager.TAG, "Token refresh transient error — keeping token", e);
                                                    refreshOutcome = RefreshOutcome.TRANSIENT;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                Log.w(ClaudeOAuthManager.TAG, "Token refresh transient error — keeping token", e);
                                                refreshOutcome = RefreshOutcome.TRANSIENT;
                                                $this$withLock_u24default$iv.unlock(owner$iv);
                                                return refreshOutcome;
                                            }
                                        } else {
                                            responseBody = str;
                                            response.close();
                                            if (200 <= responseCode) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                json = new JSONObject(responseBody);
                                                if (!json.has("refresh_token")) {
                                                    json.put("refresh_token", refreshTokenValue);
                                                }
                                                expiresIn = json.optLong("expires_in", 0L);
                                                if (expiresIn > 0) {
                                                    json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
                                                }
                                                String string3 = json.toString();
                                                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                                claudeOAuthManager3.saveOAuthString("tokens", string3);
                                                Log.i(ClaudeOAuthManager.TAG, "Token refresh successful. Expires in " + expiresIn + "s");
                                                refreshOutcome = RefreshOutcome.SUCCESS;
                                            } else {
                                                isInvalidGrant = OAuthManager.INSTANCE.isRefreshRejected(responseCode, responseBody, SetsKt.setOf((Object[]) new String[]{"invalid_grant", "invalid_token", "invalid_request", "unauthorized_client"}));
                                                if (isInvalidGrant) {
                                                    Log.e(ClaudeOAuthManager.TAG, "Refresh token invalid (" + responseCode + "): " + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null) + " — marking for re-login");
                                                    Intrinsics.checkNotNull(refreshTokenValue);
                                                    claudeOAuthManager3.markNeedsReauth(refreshTokenValue);
                                                    refreshOutcome = RefreshOutcome.INVALID_GRANT;
                                                } else {
                                                    Log.w(ClaudeOAuthManager.TAG, "Token refresh transient failure (" + responseCode + "): " + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null) + " — keeping token");
                                                    refreshOutcome = RefreshOutcome.TRANSIENT;
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        $this$withLock_u24default$iv.unlock(owner$iv);
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            }
                        }
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return refreshOutcome;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final Object refreshTokenClassified(Continuation<? super RefreshOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.ClaudeOAuthManager$validAccessToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ClaudeOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.ClaudeOAuthManager$validAccessToken$2", f = "ClaudeOAuthManager.kt", i = {0, 0, 0}, l = {389}, m = "invokeSuspend", n = {HelperHandoff.KEY_TOKEN, "expireAt", MainScreenWatch.KEY_NOW}, s = {"L$0", "J$0", "J$1"})
    static final class C14052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        long J$0;
        long J$1;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.auth.ClaudeOAuthManager$validAccessToken$2$WhenMappings */
        /* JADX INFO: compiled from: ClaudeOAuthManager.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[RefreshOutcome.values().length];
                try {
                    iArr[RefreshOutcome.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[RefreshOutcome.INVALID_GRANT.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[RefreshOutcome.TRANSIENT.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[RefreshOutcome.NO_TOKEN.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C14052(Continuation<? super C14052> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ClaudeOAuthManager.this.new C14052(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C14052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String token;
            long expireAt;
            long now;
            Object $result;
            String strOptString;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String str = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    JSONObject stored = ClaudeOAuthManager.this.loadStoredTokens();
                    if (stored == null) {
                        return null;
                    }
                    String strOptString2 = stored.optString("access_token", "");
                    if (strOptString2.length() == 0) {
                        return null;
                    }
                    token = strOptString2;
                    expireAt = stored.optLong("expire_at", 0L);
                    now = System.currentTimeMillis();
                    boolean needsRefresh = expireAt > 0 && expireAt - now <= 300000;
                    if (!needsRefresh) {
                        return token;
                    }
                    this.L$0 = token;
                    this.J$0 = expireAt;
                    this.J$1 = now;
                    this.label = 1;
                    Object objRefreshTokenClassified = ClaudeOAuthManager.this.refreshTokenClassified(this);
                    if (objRefreshTokenClassified == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRefreshTokenClassified;
                    break;
                case 1:
                    $result = obj;
                    long now2 = this.J$1;
                    expireAt = this.J$0;
                    String token2 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    now = now2;
                    token = token2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[((RefreshOutcome) $result).ordinal()]) {
                case 1:
                    JSONObject jSONObjectLoadStoredTokens = ClaudeOAuthManager.this.loadStoredTokens();
                    if (jSONObjectLoadStoredTokens == null || (strOptString = jSONObjectLoadStoredTokens.optString("access_token", "")) == null) {
                        return null;
                    }
                    String str2 = strOptString;
                    if (!(str2.length() == 0)) {
                        str = str2;
                    }
                    return str;
                case 2:
                case 4:
                    return null;
                case 3:
                    if (expireAt <= 0 || now < expireAt) {
                        return token;
                    }
                    return null;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // com.openminis.app.auth.OAuthManager
    public Object validAccessToken(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14052(null), continuation);
    }

    @Override // com.openminis.app.auth.OAuthManager
    public Pair<String, String> generateAndSavePKCE() {
        Pair<String, String> pairGeneratePKCE = generatePKCE(96);
        String verifier = pairGeneratePKCE.component1();
        String challenge = pairGeneratePKCE.component2();
        saveOAuthString("verifier", verifier);
        return TuplesKt.to(verifier, challenge);
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String generateAndSaveState() {
        String state = super.generateAndSaveState();
        saveOAuthString("state", state);
        return state;
    }
}

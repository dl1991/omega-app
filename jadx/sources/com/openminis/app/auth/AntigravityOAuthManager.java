package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.network.NetworkUrlRequest;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: AntigravityOAuthManager.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0094@¢\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020&H\u0082@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020-H\u0086@¢\u0006\u0002\u0010+J\u001a\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0002R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR(\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001eR(\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\u001eR(\u0010\"\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\u001e¨\u00062"}, d2 = {"Lcom/openminis/app/auth/AntigravityOAuthManager;", "Lcom/openminis/app/auth/OAuthManager;", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "authURL", "getAuthURL", "()Ljava/lang/String;", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "buildAuthorizationUrl", "value", "email", "getEmail", "setEmail", "(Ljava/lang/String;)V", "gcpProjectId", "getGcpProjectId", "setGcpProjectId", "activeBaseURL", "getActiveBaseURL", "setActiveBaseURL", "onTokensReceived", "", "json", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUserEmail", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "discoverProjectIfNeeded", "", "loadCodeAssist", "token", "baseURL", "Companion", "app_githubDebug"}, k = BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
public final class AntigravityOAuthManager extends OAuthManager {
    public static final int $stable = 0;
    private static final String TAG = "AntigravityOAuth";
    private static final String USER_AGENT = "antigravity/1.107.0 android/aarch64";
    private final String authURL;
    private final int callbackPort;
    private final String clientId;
    private final String clientSecret;
    private final String redirectPath;
    private final String scopes;
    private final String tokenURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> cloudCodeBaseURLs = CollectionsKt.listOf(new String[]{"https://daily-cloudcode-pa.sandbox.googleapis.com", "https://cloudcode-pa.googleapis.com"});

    /* JADX INFO: renamed from: com.openminis.app.auth.AntigravityOAuthManager$onTokensReceived$1, reason: invalid class name */
    /* JADX INFO: compiled from: AntigravityOAuthManager.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.AntigravityOAuthManager", f = "AntigravityOAuthManager.kt", i = {0}, l = {99, 100}, m = "onTokensReceived", n = {"this"}, s = {"L$0"})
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
            return AntigravityOAuthManager.this.onTokensReceived(null, (Continuation) this);
        }
    }

    /* JADX INFO: compiled from: AntigravityOAuthManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/auth/AntigravityOAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "USER_AGENT", "cloudCodeBaseURLs", "", "getCloudCodeBaseURLs", "()Ljava/util/List;", "app_githubDebug"}, k = BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getCloudCodeBaseURLs() {
            return AntigravityOAuthManager.cloudCodeBaseURLs;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AntigravityOAuthManager(Context context, String instanceId) {
        super(context, instanceId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.authURL = "https://accounts.google.com/o/oauth2/v2/auth";
        this.tokenURL = "https://oauth2.googleapis.com/token";
        this.clientId = "1071006060591-tmhssin2h21lcre235vtolojh4g403ep.apps.googleusercontent.com";
        this.clientSecret = "REDACTED-GOOGLE-OAUTH-CLIENT-SECRET";
        this.callbackPort = 8086;
        this.redirectPath = "/oauth2callback";
        this.scopes = CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"https://www.googleapis.com/auth/cloud-platform", "https://www.googleapis.com/auth/userinfo.email", "https://www.googleapis.com/auth/userinfo.profile", "https://www.googleapis.com/auth/cclog", "https://www.googleapis.com/auth/experimentsandconfigs"}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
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
        String challenge = (String) generateHexPKCE().component2();
        String state = generateState();
        return getAuthURL() + "?" + CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"client_id=" + getClientId(), "redirect_uri=" + Uri.encode(getRedirectUri()), "response_type=code", "scope=" + Uri.encode(getScopes()), "state=" + state, "code_challenge=" + challenge, "code_challenge_method=S256", "access_type=offline", "prompt=consent"}), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final String getEmail() {
        return loadOAuthString("email");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEmail(String value) {
        if (value != null) {
            saveOAuthString("email", value);
        }
    }

    public final String getGcpProjectId() {
        return loadOAuthString("gcp_project");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGcpProjectId(String value) {
        if (value != null) {
            saveOAuthString("gcp_project", value);
        }
    }

    public final String getActiveBaseURL() {
        return loadOAuthString("base_url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setActiveBaseURL(String value) {
        if (value != null) {
            saveOAuthString("base_url", value);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.auth.OAuthManager
    protected Object onTokensReceived(JSONObject jSONObject, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        AntigravityOAuthManager antigravityOAuthManager;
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
                antigravityOAuthManager = this;
                anonymousClass1.L$0 = antigravityOAuthManager;
                anonymousClass1.label = 1;
                if (antigravityOAuthManager.fetchUserEmail(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
                if (antigravityOAuthManager.discoverProjectIfNeeded(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                antigravityOAuthManager = (AntigravityOAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
                if (antigravityOAuthManager.discoverProjectIfNeeded(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.AntigravityOAuthManager$fetchUserEmail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AntigravityOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.AntigravityOAuthManager$fetchUserEmail$2", f = "AntigravityOAuthManager.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    static final class C00002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00002(Continuation<? super C00002> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AntigravityOAuthManager.this.new C00002(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objValidAccessToken = AntigravityOAuthManager.this.validAccessToken((Continuation) this);
                    if (objValidAccessToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objValidAccessToken;
                    break;
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String token = (String) $result;
            if (token == null) {
                return Unit.INSTANCE;
            }
            try {
                NetworkUrlRequest.Response response = (Closeable) NetworkUrlRequest.open$default(NetworkUrlRequest.INSTANCE, AntigravityOAuthManager.this.getNetTag(), "https://www.googleapis.com/oauth2/v1/userinfo", (String) null, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + token)), (byte[]) null, (Integer) null, (Integer) null, 116, (Object) null);
                AntigravityOAuthManager antigravityOAuthManager = AntigravityOAuthManager.this;
                try {
                    NetworkUrlRequest.Response r = response;
                    if (r.getCode() == 200) {
                        antigravityOAuthManager.setEmail(new JSONObject(r.text()).optString("email"));
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(response, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(response, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Log.w(AntigravityOAuthManager.TAG, "Failed to fetch email", e);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchUserEmail(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C00002(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.AntigravityOAuthManager$discoverProjectIfNeeded$2, reason: invalid class name */
    /* JADX INFO: compiled from: AntigravityOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.AntigravityOAuthManager$discoverProjectIfNeeded$2", f = "AntigravityOAuthManager.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AntigravityOAuthManager.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String gcpProjectId = AntigravityOAuthManager.this.getGcpProjectId();
                    if (!(gcpProjectId == null || gcpProjectId.length() == 0)) {
                        String activeBaseURL = AntigravityOAuthManager.this.getActiveBaseURL();
                        if (!(activeBaseURL == null || activeBaseURL.length() == 0)) {
                            return Boxing.boxBoolean(true);
                        }
                    }
                    this.label = 1;
                    Object objValidAccessToken = AntigravityOAuthManager.this.validAccessToken((Continuation) this);
                    if (objValidAccessToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objValidAccessToken;
                    break;
                    break;
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String token = (String) $result;
            if (token == null) {
                return Boxing.boxBoolean(false);
            }
            for (String baseURL : AntigravityOAuthManager.INSTANCE.getCloudCodeBaseURLs()) {
                String projectId = AntigravityOAuthManager.this.loadCodeAssist(token, baseURL);
                String str = projectId;
                if (!(str == null || str.length() == 0)) {
                    AntigravityOAuthManager.this.setGcpProjectId(projectId);
                    AntigravityOAuthManager.this.setActiveBaseURL(baseURL);
                    Log.i(AntigravityOAuthManager.TAG, "Antigravity project discovered via " + baseURL);
                    return Boxing.boxBoolean(true);
                }
            }
            Log.w(AntigravityOAuthManager.TAG, "Antigravity project discovery failed on all base URLs");
            return Boxing.boxBoolean(false);
        }
    }

    public final Object discoverProjectIfNeeded(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String loadCodeAssist(String token, String baseURL) {
        ResponseBody responseBodyBody;
        try {
            Request req = new Request.Builder().url(baseURL + "/v1internal:loadCodeAssist").post(RequestBody.Companion.create("{}", MediaType.Companion.get("application/json"))).header("Authorization", "Bearer " + token).header("User-Agent", USER_AGENT).header("X-Client-Name", "antigravity").header("X-Client-Version", "1.107.0").build();
            Response response = getHttpClient().newCall(req).execute();
            String body = (!response.isSuccessful() || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
            response.close();
            if (body == null) {
                return null;
            }
            String it = body;
            String strOptString = new JSONObject(it).optString("gcpProjectId");
            if (strOptString.length() == 0) {
                strOptString = null;
            }
            return strOptString;
        } catch (Exception e) {
            Log.d(TAG, "loadCodeAssist failed on " + baseURL + ": " + e.getMessage());
            return null;
        }
    }
}

package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.network.NetworkUrlRequest;
import java.io.Closeable;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeminiOAuthManager.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 82\u00020\u0001:\u000289B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0094@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020#H\u0082@¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010(J$\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050,2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010$\u001a\u00020*H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0018\u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00100J \u00101\u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00103J\u000e\u00104\u001a\u00020*H\u0096@¢\u0006\u0002\u0010(J\u000e\u00105\u001a\u000206H\u0086@¢\u0006\u0002\u0010(J\u0010\u00107\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010(R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR(\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001eR(\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\u001e¨\u0006:"}, d2 = {"Lcom/openminis/app/auth/GeminiOAuthManager;", "Lcom/openminis/app/auth/OAuthManager;", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "authURL", "getAuthURL", "()Ljava/lang/String;", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "buildAuthorizationUrl", "value", "email", "getEmail", "setEmail", "(Ljava/lang/String;)V", "gcpProjectId", "getGcpProjectId", "setGcpProjectId", "onTokensReceived", "", "json", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUserEmail", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "discoverProjectIfNeeded", "", "cloudCodeHeaders", "", "token", "loadCodeAssist", "onboardUser", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollOperation", "operationName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "refreshTokenClassified", "Lcom/openminis/app/auth/GeminiOAuthManager$RefreshOutcome;", "validAccessToken", "Companion", "RefreshOutcome", "app_githubDebug"}, k = BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
public final class GeminiOAuthManager extends OAuthManager {
    public static final int $stable = 0;
    private static final long REFRESH_BUFFER_MS = 300000;
    private static final String TAG = "GeminiOAuth";
    private static final String USER_AGENT = "GeminiCLI/0.30.0 (android; aarch64)";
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

    /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$fetchUserEmail$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.GeminiOAuthManager", f = "GeminiOAuthManager.kt", i = {0}, l = {81}, m = "fetchUserEmail", n = {"this"}, s = {"L$0"})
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
            return GeminiOAuthManager.this.fetchUserEmail((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$onboardUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.GeminiOAuthManager", f = "GeminiOAuthManager.kt", i = {}, l = {135}, m = "onboardUser", n = {}, s = {})
    static final class C00071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00071(Continuation<? super C00071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiOAuthManager.this.onboardUser(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$pollOperation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.GeminiOAuthManager", f = "GeminiOAuthManager.kt", i = {0, 0, 0, 0}, l = {148}, m = "pollOperation", n = {"this", "token", "operationName", "i"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C00081 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00081(Continuation<? super C00081> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiOAuthManager.this.pollOperation(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$refreshToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.GeminiOAuthManager", f = "GeminiOAuthManager.kt", i = {}, l = {169}, m = "refreshToken", n = {}, s = {})
    static final class C00091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00091(Continuation<? super C00091> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiOAuthManager.this.refreshToken((Continuation) this);
        }
    }

    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/auth/GeminiOAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "USER_AGENT", "REFRESH_BUFFER_MS", "", "refreshMutexes", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "mutexFor", "instanceId", "app_githubDebug"}, k = BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Mutex mutexFor(String instanceId) {
            Object objPutIfAbsent;
            ConcurrentMap $this$getOrPut$iv = GeminiOAuthManager.refreshMutexes;
            Object default$iv = $this$getOrPut$iv.get(instanceId);
            if (default$iv == null && (objPutIfAbsent = $this$getOrPut$iv.putIfAbsent(instanceId, (default$iv = MutexKt.Mutex$default(false, 1, (Object) null)))) != null) {
                default$iv = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(default$iv, "getOrPut(...)");
            return (Mutex) default$iv;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiOAuthManager(Context context, String instanceId) {
        super(context, instanceId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.authURL = "https://accounts.google.com/o/oauth2/v2/auth";
        this.tokenURL = "https://oauth2.googleapis.com/token";
        this.clientId = "681255809395-oo8ft2oprdrnp9e3aqf6av3hmdib135j.apps.googleusercontent.com";
        this.clientSecret = "REDACTED-GOOGLE-OAUTH-CLIENT-SECRET";
        this.callbackPort = 8085;
        this.redirectPath = "/oauth2callback";
        this.scopes = "https://www.googleapis.com/auth/cloud-platform https://www.googleapis.com/auth/userinfo.email https://www.googleapis.com/auth/userinfo.profile";
    }

    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/auth/GeminiOAuthManager$RefreshOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "INVALID_GRANT", "TRANSIENT", "NO_TOKEN", "app_githubDebug"}, k = BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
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

    @Override // com.openminis.app.auth.OAuthManager
    public String buildAuthorizationUrl() {
        String challenge = (String) generateHexPKCE().component2();
        String state = generateState();
        return getAuthURL() + "?" + CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"client_id=" + getClientId(), "redirect_uri=" + Uri.encode(getRedirectUri()), "response_type=code", "scope=" + Uri.encode(getScopes()), "state=" + state, "code_challenge=" + challenge, "code_challenge_method=S256", "access_type=offline", "prompt=consent"}), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final String getEmail() {
        return loadOAuthString("email");
    }

    private final void setEmail(String value) {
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

    @Override // com.openminis.app.auth.OAuthManager
    protected Object onTokensReceived(JSONObject json, Continuation<? super Unit> continuation) {
        Object objFetchUserEmail = fetchUserEmail(continuation);
        return objFetchUserEmail == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchUserEmail : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchUserEmail(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objValidAccessToken;
        GeminiOAuthManager geminiOAuthManager;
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
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objValidAccessToken = validAccessToken(anonymousClass1);
                if (objValidAccessToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                geminiOAuthManager = this;
                break;
                break;
            case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                geminiOAuthManager = (GeminiOAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objValidAccessToken = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String token = (String) objValidAccessToken;
        if (token == null) {
            return Unit.INSTANCE;
        }
        try {
            NetworkUrlRequest.Response response = (Closeable) NetworkUrlRequest.open$default(NetworkUrlRequest.INSTANCE, geminiOAuthManager.getNetTag(), "https://www.googleapis.com/oauth2/v1/userinfo", (String) null, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + token)), (byte[]) null, (Integer) null, (Integer) null, 116, (Object) null);
            try {
                NetworkUrlRequest.Response r = response;
                if (r.getCode() == 200) {
                    geminiOAuthManager.setEmail(new JSONObject(r.text()).optString("email"));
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
            Log.w(TAG, "Failed to fetch email", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$discoverProjectIfNeeded$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.GeminiOAuthManager$discoverProjectIfNeeded$2", f = "GeminiOAuthManager.kt", i = {}, l = {95, 98}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiOAuthManager.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0050  */
        /* JADX WARN: Code duplicated, block: B:26:0x0055  */
        /* JADX WARN: Code duplicated, block: B:28:0x005d  */
        /* JADX WARN: Code duplicated, block: B:30:0x006b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0072  */
        /* JADX WARN: Code duplicated, block: B:36:0x007c  */
        public final Object invokeSuspend(Object $result) {
            String token;
            String strLoadCodeAssist;
            String projectId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String gcpProjectId = GeminiOAuthManager.this.getGcpProjectId();
                    if (!(gcpProjectId == null || gcpProjectId.length() == 0)) {
                        return Boxing.boxBoolean(true);
                    }
                    this.label = 1;
                    Object objValidAccessToken = GeminiOAuthManager.this.validAccessToken((Continuation) this);
                    if (objValidAccessToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objValidAccessToken;
                    token = (String) $result;
                    if (token == null) {
                        return Boxing.boxBoolean(false);
                    }
                    strLoadCodeAssist = GeminiOAuthManager.this.loadCodeAssist(token);
                    if (strLoadCodeAssist == null) {
                        this.label = 2;
                        $result = GeminiOAuthManager.this.onboardUser(token, (Continuation) this);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        strLoadCodeAssist = (String) $result;
                    }
                    projectId = strLoadCodeAssist;
                    if (projectId != null) {
                        GeminiOAuthManager.this.setGcpProjectId(projectId);
                        return Boxing.boxBoolean(true);
                    }
                    return Boxing.boxBoolean(false);
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    ResultKt.throwOnFailure($result);
                    token = (String) $result;
                    if (token == null) {
                        return Boxing.boxBoolean(false);
                    }
                    strLoadCodeAssist = GeminiOAuthManager.this.loadCodeAssist(token);
                    if (strLoadCodeAssist == null) {
                        this.label = 2;
                        $result = GeminiOAuthManager.this.onboardUser(token, (Continuation) this);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        strLoadCodeAssist = (String) $result;
                    }
                    projectId = strLoadCodeAssist;
                    if (projectId != null) {
                        GeminiOAuthManager.this.setGcpProjectId(projectId);
                        return Boxing.boxBoolean(true);
                    }
                    return Boxing.boxBoolean(false);
                case 2:
                    ResultKt.throwOnFailure($result);
                    strLoadCodeAssist = (String) $result;
                    projectId = strLoadCodeAssist;
                    if (projectId != null) {
                        GeminiOAuthManager.this.setGcpProjectId(projectId);
                        return Boxing.boxBoolean(true);
                    }
                    return Boxing.boxBoolean(false);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object discoverProjectIfNeeded(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    private final Map<String, String> cloudCodeHeaders(String token, boolean json) {
        Map $this$cloudCodeHeaders_u24lambda_u243 = MapsKt.createMapBuilder();
        $this$cloudCodeHeaders_u24lambda_u243.put("Authorization", "Bearer " + token);
        $this$cloudCodeHeaders_u24lambda_u243.put("User-Agent", USER_AGENT);
        if (json) {
            $this$cloudCodeHeaders_u24lambda_u243.put("Content-Type", "application/json");
        }
        return MapsKt.build($this$cloudCodeHeaders_u24lambda_u243);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String loadCodeAssist(String token) {
        try {
            NetworkUrlRequest networkUrlRequest = NetworkUrlRequest.INSTANCE;
            String netTag = getNetTag();
            boolean z = true;
            Map<String, String> mapCloudCodeHeaders = cloudCodeHeaders(token, true);
            byte[] bytes = "{}".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            NetworkUrlRequest.Response response = (Closeable) NetworkUrlRequest.open$default(networkUrlRequest, netTag, "https://cloudcode-pa.googleapis.com/v1internal:loadCodeAssist", "POST", mapCloudCodeHeaders, bytes, (Integer) null, (Integer) null, 96, (Object) null);
            try {
                NetworkUrlRequest.Response r = response;
                String strText = r.getCode() == 200 ? r.text() : null;
                CloseableKt.closeFinally(response, (Throwable) null);
                String response2 = strText;
                if (response2 == null) {
                    return null;
                }
                String strOptString = new JSONObject(response2).optString("gcpProjectId");
                if (strOptString.length() != 0) {
                    z = false;
                }
                if (z) {
                    strOptString = null;
                }
                return strOptString;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.d(TAG, "loadCodeAssist failed: " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object onboardUser(String token, Continuation<? super String> continuation) {
        C00071 c00071;
        String strText;
        Object objPollOperation;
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
        C00071 c00072 = c00071;
        Object $result = c00072.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00072.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    NetworkUrlRequest networkUrlRequest = NetworkUrlRequest.INSTANCE;
                    String netTag = getNetTag();
                    Map<String, String> mapCloudCodeHeaders = cloudCodeHeaders(token, true);
                    byte[] bytes = "{\"setupMetadata\":{\"ideType\":\"NEOVIM\",\"platforms\":[\"LINUX\"]}}".getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    NetworkUrlRequest.Response response = (Closeable) NetworkUrlRequest.open$default(networkUrlRequest, netTag, "https://cloudcode-pa.googleapis.com/v1internal:onboardUser", "POST", mapCloudCodeHeaders, bytes, (Integer) null, (Integer) null, 96, (Object) null);
                    try {
                        NetworkUrlRequest.Response r = response;
                        if (r.getCode() == 200) {
                            strText = r.text();
                            break;
                        } else {
                            strText = null;
                        }
                        CloseableKt.closeFinally(response, (Throwable) null);
                        String body = strText;
                        if (body == null) {
                            return null;
                        }
                        JSONObject json = new JSONObject(body);
                        String opName = json.optString("name");
                        Intrinsics.checkNotNull(opName);
                        if (opName.length() > 0) {
                            c00072.label = 1;
                            objPollOperation = pollOperation(token, opName, c00072);
                            if (objPollOperation == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (String) objPollOperation;
                        }
                        String strOptString = json.optString("gcpProjectId");
                        if (strOptString.length() == 0) {
                            strOptString = null;
                        }
                        return strOptString;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(response, th);
                            throw th2;
                        }
                    }
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    ResultKt.throwOnFailure($result);
                    objPollOperation = $result;
                    return (String) objPollOperation;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            Log.w(TAG, "onboardUser failed", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b8 A[Catch: all -> 0x00f5, TRY_LEAVE, TryCatch #1 {all -> 0x00f5, blocks: (B:22:0x00ac, B:24:0x00b8), top: B:55:0x00ac, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4 A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:21:0x007d, B:27:0x00be, B:29:0x00c4, B:31:0x00d2, B:33:0x00da, B:35:0x00e2, B:41:0x00f1, B:49:0x00fa, B:50:0x00fd, B:22:0x00ac, B:24:0x00b8, B:46:0x00f7), top: B:54:0x007d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2 A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:21:0x007d, B:27:0x00be, B:29:0x00c4, B:31:0x00d2, B:33:0x00da, B:35:0x00e2, B:41:0x00f1, B:49:0x00fa, B:50:0x00fd, B:22:0x00ac, B:24:0x00b8, B:46:0x00f7), top: B:54:0x007d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00da A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:21:0x007d, B:27:0x00be, B:29:0x00c4, B:31:0x00d2, B:33:0x00da, B:35:0x00e2, B:41:0x00f1, B:49:0x00fa, B:50:0x00fd, B:22:0x00ac, B:24:0x00b8, B:46:0x00f7), top: B:54:0x007d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0074 -> B:54:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object pollOperation(java.lang.String r24, java.lang.String r25, kotlin.coroutines.Continuation<? super java.lang.String> r26) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.auth.GeminiOAuthManager.pollOperation(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.auth.OAuthManager
    public Object refreshToken(Continuation<? super Boolean> continuation) {
        C00091 c00091;
        Object objRefreshTokenClassified;
        if (continuation instanceof C00091) {
            c00091 = (C00091) continuation;
            if ((c00091.label & Integer.MIN_VALUE) != 0) {
                c00091.label -= Integer.MIN_VALUE;
            } else {
                c00091 = new C00091(continuation);
            }
        } else {
            c00091 = new C00091(continuation);
        }
        Object $result = c00091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00091.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00091.label = 1;
                objRefreshTokenClassified = refreshTokenClassified(c00091);
                if (objRefreshTokenClassified == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                ResultKt.throwOnFailure($result);
                objRefreshTokenClassified = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(objRefreshTokenClassified == RefreshOutcome.SUCCESS);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$refreshTokenClassified$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/auth/GeminiOAuthManager$RefreshOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.GeminiOAuthManager$refreshTokenClassified$2", f = "GeminiOAuthManager.kt", i = {0}, l = {287}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C00102 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RefreshOutcome>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00102(Continuation<? super C00102> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiOAuthManager.this.new C00102(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RefreshOutcome> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            Object owner$iv;
            GeminiOAuthManager geminiOAuthManager;
            RefreshOutcome refreshOutcome;
            String strString;
            String responseBody = "";
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex mutex = GeminiOAuthManager.INSTANCE.mutexFor(GeminiOAuthManager.this.getInstanceId());
                    GeminiOAuthManager geminiOAuthManager2 = GeminiOAuthManager.this;
                    $this$withLock_u24default$iv = mutex;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = geminiOAuthManager2;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv = null;
                    geminiOAuthManager = geminiOAuthManager2;
                    break;
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    geminiOAuthManager = (GeminiOAuthManager) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                JSONObject stored = geminiOAuthManager.loadStoredTokens();
                if (stored == null) {
                    refreshOutcome = RefreshOutcome.NO_TOKEN;
                } else {
                    String strOptString = stored.optString("refresh_token", "");
                    if (strOptString.length() == 0) {
                        refreshOutcome = RefreshOutcome.NO_TOKEN;
                    } else {
                        String refreshTokenValue = strOptString;
                        long priorExpireAt = stored.optLong("expire_at", 0L);
                        JSONObject stored2 = geminiOAuthManager.loadStoredTokens();
                        long freshCheck = stored2 != null ? stored2.optLong("expire_at", 0L) : 0L;
                        if (freshCheck <= priorExpireAt || freshCheck <= System.currentTimeMillis()) {
                            try {
                                Pair[] pairArr = new Pair[4];
                                pairArr[0] = TuplesKt.to("grant_type", "refresh_token");
                                pairArr[1] = TuplesKt.to("refresh_token", refreshTokenValue);
                                pairArr[2] = TuplesKt.to("client_id", geminiOAuthManager.getClientId());
                                String clientSecret = geminiOAuthManager.getClientSecret();
                                pairArr[3] = TuplesKt.to("client_secret", clientSecret == null ? "" : clientSecret);
                                Map params = MapsKt.mapOf(pairArr);
                                String formBody = CollectionsKt.joinToString$default(params.entrySet(), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.auth.GeminiOAuthManager$refreshTokenClassified$2$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return GeminiOAuthManager.C00102.invokeSuspend$lambda$2$lambda$1((Map.Entry) obj);
                                    }
                                }, 30, (Object) null);
                                Request request = new Request.Builder().url(geminiOAuthManager.getTokenURL()).post(RequestBody.Companion.create(formBody, MediaType.Companion.get("application/x-www-form-urlencoded"))).build();
                                Response response = geminiOAuthManager.getHttpClient().newCall(request).execute();
                                int responseCode = response.code();
                                ResponseBody responseBodyBody = response.body();
                                if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                                    responseBody = strString;
                                }
                                response.close();
                                if (200 <= responseCode && responseCode < 300) {
                                    JSONObject json = new JSONObject(responseBody);
                                    if (!json.has("refresh_token")) {
                                        json.put("refresh_token", refreshTokenValue);
                                    }
                                    long expiresIn = json.optLong("expires_in", 0L);
                                    if (expiresIn > 0) {
                                        json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
                                    }
                                    String string = json.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    geminiOAuthManager.saveOAuthString("tokens", string);
                                    Log.i(GeminiOAuthManager.TAG, "Gemini token refresh successful. Expires in " + expiresIn + "s");
                                    refreshOutcome = RefreshOutcome.SUCCESS;
                                } else {
                                    String bodyLower = responseBody.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(bodyLower, "toLowerCase(...)");
                                    boolean isInvalidGrant = responseCode == 400 || responseCode == 401 || responseCode == 403 || StringsKt.contains$default(bodyLower, "invalid_grant", false, 2, (Object) null) || StringsKt.contains$default(bodyLower, "invalid_token", false, 2, (Object) null);
                                    if (isInvalidGrant) {
                                        Log.e(GeminiOAuthManager.TAG, "Refresh token invalid (" + responseCode + "): " + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null) + " — marking for re-login");
                                        Intrinsics.checkNotNull(refreshTokenValue);
                                        geminiOAuthManager.markNeedsReauth(refreshTokenValue);
                                        refreshOutcome = RefreshOutcome.INVALID_GRANT;
                                    } else {
                                        Log.w(GeminiOAuthManager.TAG, "Gemini token refresh transient failure (" + responseCode + "): " + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null) + " — keeping token");
                                        refreshOutcome = RefreshOutcome.TRANSIENT;
                                    }
                                }
                            } catch (Exception e) {
                                Log.w(GeminiOAuthManager.TAG, "Gemini token refresh transient error — keeping token", e);
                                refreshOutcome = RefreshOutcome.TRANSIENT;
                            }
                        } else {
                            Log.d(GeminiOAuthManager.TAG, "Refresh skipped — fresher token already present (concurrent refresh coalesced)");
                            refreshOutcome = RefreshOutcome.SUCCESS;
                        }
                    }
                }
                $this$withLock_u24default$iv.unlock(owner$iv);
                return refreshOutcome;
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$2$lambda$1(Map.Entry it) {
            return it.getKey() + "=" + Uri.encode((String) it.getValue());
        }
    }

    public final Object refreshTokenClassified(Continuation<? super RefreshOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00102(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$validAccessToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.GeminiOAuthManager$validAccessToken$2", f = "GeminiOAuthManager.kt", i = {0, 0, 0}, l = {271}, m = "invokeSuspend", n = {"token", "expireAt", "now"}, s = {"L$0", "J$0", "J$1"})
    static final class C00112 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        long J$0;
        long J$1;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.auth.GeminiOAuthManager$validAccessToken$2$WhenMappings */
        /* JADX INFO: compiled from: GeminiOAuthManager.kt */
        @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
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

        C00112(Continuation<? super C00112> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiOAuthManager.this.new C00112(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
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
                    JSONObject stored = GeminiOAuthManager.this.loadStoredTokens();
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
                    Object objRefreshTokenClassified = GeminiOAuthManager.this.refreshTokenClassified((Continuation) this);
                    if (objRefreshTokenClassified == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRefreshTokenClassified;
                    break;
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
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
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    JSONObject jSONObjectLoadStoredTokens = GeminiOAuthManager.this.loadStoredTokens();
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
        return BuildersKt.withContext(Dispatchers.getIO(), new C00112(null), continuation);
    }
}

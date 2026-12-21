package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mibot.core.oauth.XaiAuth;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.repository.ProviderRepository;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: XAIOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+H\u0016J\u001a\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+H\u0082@¢\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010-J\u000e\u0010/\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010-J\b\u00100\u001a\u00020\u0005H\u0002J\u000e\u00101\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010-J\u001c\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005032\u0006\u00104\u001a\u00020\u0005H\u0014J\u0016\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00106J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0002J\u0016\u0010;\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0094@¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u0002082\u0006\u0010>\u001a\u00020\u0005H\u0002J\u000e\u0010?\u001a\u00020)H\u0096@¢\u0006\u0002\u0010-J\u0016\u0010@\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010AJ\b\u0010D\u001a\u000208H\u0002J\b\u0010E\u001a\u000208H\u0002R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR\u0014\u0010\u0019\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\nR(\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001fR(\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\u001fR(\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\u001fR\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/openminis/app/auth/XAIOAuthManager;", "Lcom/openminis/app/auth/OAuthManager;", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "authURL", "getAuthURL", "()Ljava/lang/String;", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "redirectUri", "getRedirectUri", "value", "accountId", "getAccountId", "setAccountId", "(Ljava/lang/String;)V", "email", "getEmail", "setEmail", "displayName", "getDisplayName", "setDisplayName", "loginCallbackServer", "Lcom/openminis/app/auth/OAuthCallbackServer;", "isAuthenticating", "", "generateAndSavePKCE", "Lkotlin/Pair;", "fetchDiscoveryEndpoints", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAuthEndpoint", "resolveTokenEndpoint", "generateNonce", "buildXAIAuthorizationUrl", "buildTokenParams", "", "code", "exchangeCodeForToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTokensJson", "", "json", "Lorg/json/JSONObject;", "onTokensReceived", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseIdToken", "idToken", "refreshToken", "performLogin", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismissalObserver", "Landroidx/lifecycle/DefaultLifecycleObserver;", "armDismissalDetector", "disarmDismissalDetector", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XAIOAuthManager extends OAuthManager {
    public static final String CALLBACK_PATH = "/callback";
    public static final int CALLBACK_PORT = 56121;
    public static final String DISCOVERY_URL = "https://auth.x.ai/.well-known/openid-configuration";
    public static final String OAUTH_CLIENT_ID = "b1a00492-073a-47ea-816f-4c329264a828";
    private static final String TAG = "XAIOAuth";
    private final String authURL;
    private final int callbackPort;
    private final String clientId;
    private final String clientSecret;
    private DefaultLifecycleObserver dismissalObserver;
    private volatile boolean isAuthenticating;
    private OAuthCallbackServer loginCallbackServer;
    private final String redirectPath;
    private final String scopes;
    private final String tokenURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$buildXAIAuthorizationUrl$1, reason: invalid class name */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager", f = "XAIOAuthManager.kt", i = {0, 0, 0, 0}, l = {206}, m = "buildXAIAuthorizationUrl", n = {"this", "challenge", "state", HelperHandoff.KEY_NONCE}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XAIOAuthManager.this.buildXAIAuthorizationUrl(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$exchangeCodeForToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager", f = "XAIOAuthManager.kt", i = {}, l = {244}, m = "exchangeCodeForToken", n = {}, s = {})
    static final class C14201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14201(Continuation<? super C14201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XAIOAuthManager.this.exchangeCodeForToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$onTokensReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager", f = "XAIOAuthManager.kt", i = {}, l = {304}, m = "onTokensReceived", n = {}, s = {})
    static final class C14221 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14221(Continuation<? super C14221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XAIOAuthManager.this.onTokensReceived(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$performLogin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager", f = "XAIOAuthManager.kt", i = {0, 1, 1, 2}, l = {414, 427, 430}, m = "performLogin", n = {"this", "this", "context", "this"}, s = {"L$0", "L$0", "L$1", "L$0"})
    static final class C14231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14231(Continuation<? super C14231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XAIOAuthManager.this.performLogin(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$resolveAuthEndpoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager", f = "XAIOAuthManager.kt", i = {}, l = {181}, m = "resolveAuthEndpoint", n = {}, s = {})
    static final class C14251 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14251(Continuation<? super C14251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XAIOAuthManager.this.resolveAuthEndpoint(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$resolveTokenEndpoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager", f = "XAIOAuthManager.kt", i = {}, l = {185}, m = "resolveTokenEndpoint", n = {}, s = {})
    static final class C14261 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14261(Continuation<? super C14261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XAIOAuthManager.this.resolveTokenEndpoint(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XAIOAuthManager(Context context, String instanceId) {
        super(context, instanceId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.authURL = "https://auth.x.ai/oauth/authorize";
        this.tokenURL = "https://auth.x.ai/oauth/token";
        this.clientId = "b1a00492-073a-47ea-816f-4c329264a828";
        this.callbackPort = CALLBACK_PORT;
        this.redirectPath = CALLBACK_PATH;
        this.scopes = XaiAuth.SCOPES;
    }

    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/auth/XAIOAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "OAUTH_CLIENT_ID", "DISCOVERY_URL", "CALLBACK_PORT", "", "CALLBACK_PATH", "login", "context", "Landroid/content/Context;", "instanceId", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroid/content/Context;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object login(Context context, String instanceId, ProviderRepository providerRepository, Continuation<? super String> continuation) throws Exception {
            XAIOAuthManager$Companion$login$1 xAIOAuthManager$Companion$login$1;
            Object objPerformLogin;
            if (continuation instanceof XAIOAuthManager$Companion$login$1) {
                xAIOAuthManager$Companion$login$1 = (XAIOAuthManager$Companion$login$1) continuation;
                if ((xAIOAuthManager$Companion$login$1.label & Integer.MIN_VALUE) != 0) {
                    xAIOAuthManager$Companion$login$1.label -= Integer.MIN_VALUE;
                } else {
                    xAIOAuthManager$Companion$login$1 = new XAIOAuthManager$Companion$login$1(this, continuation);
                }
            } else {
                xAIOAuthManager$Companion$login$1 = new XAIOAuthManager$Companion$login$1(this, continuation);
            }
            Object $result = xAIOAuthManager$Companion$login$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (xAIOAuthManager$Companion$login$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    XAIOAuthManager manager = new XAIOAuthManager(context, instanceId);
                    xAIOAuthManager$Companion$login$1.L$0 = instanceId;
                    xAIOAuthManager$Companion$login$1.L$1 = providerRepository;
                    xAIOAuthManager$Companion$login$1.label = 1;
                    objPerformLogin = manager.performLogin(context, xAIOAuthManager$Companion$login$1);
                    if (objPerformLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ProviderRepository providerRepository2 = (ProviderRepository) xAIOAuthManager$Companion$login$1.L$1;
                    instanceId = (String) xAIOAuthManager$Companion$login$1.L$0;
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
    public String getRedirectUri() {
        return "http://127.0.0.1:" + getCallbackPort() + getRedirectPath();
    }

    public final String getAccountId() {
        return loadOAuthString("account_id");
    }

    private final void setAccountId(String value) {
        if (value != null) {
            saveOAuthString("account_id", value);
        }
    }

    public final String getEmail() {
        return loadOAuthString("email");
    }

    private final void setEmail(String value) {
        if (value != null) {
            saveOAuthString("email", value);
        }
    }

    public final String getDisplayName() {
        return loadOAuthString("display_name");
    }

    private final void setDisplayName(String value) {
        if (value != null) {
            saveOAuthString("display_name", value);
        }
    }

    @Override // com.openminis.app.auth.OAuthManager
    public Pair<String, String> generateAndSavePKCE() {
        Pair<String, String> pairGenerateHexPKCE = generateHexPKCE();
        String verifier = pairGenerateHexPKCE.component1();
        String challenge = pairGenerateHexPKCE.component2();
        saveOAuthString("verifier", verifier);
        saveOAuthString("challenge", challenge);
        return TuplesKt.to(verifier, challenge);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$fetchDiscoveryEndpoints$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager$fetchDiscoveryEndpoints$2", f = "XAIOAuthManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14212 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
        int label;

        C14212(Continuation<? super C14212> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XAIOAuthManager.this.new C14212(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<String, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
            return ((C14212) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            String body;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Request req = new Request.Builder().url(XAIOAuthManager.DISCOVERY_URL).get().build();
                    Response resp = XAIOAuthManager.this.getHttpClient().newCall(req).execute();
                    int code = resp.code();
                    ResponseBody responseBodyBody = resp.body();
                    if (responseBodyBody == null || (body = responseBodyBody.string()) == null) {
                        body = "";
                    }
                    resp.close();
                    if (200 <= code && code < 300) {
                        if (!(body.length() == 0)) {
                            JSONObject json = new JSONObject(body);
                            String authEndpoint = json.optString("authorization_endpoint", "");
                            String tokenEndpoint = json.optString("token_endpoint", "");
                            Intrinsics.checkNotNull(authEndpoint);
                            if (!(authEndpoint.length() == 0)) {
                                Intrinsics.checkNotNull(tokenEndpoint);
                                if (!(tokenEndpoint.length() == 0)) {
                                    String host = Uri.parse(authEndpoint).getHost();
                                    if (!(host != null && StringsKt.endsWith$default(host, ".x.ai", false, 2, (Object) null))) {
                                        throw new IllegalArgumentException(("xAI OAuth discovery returned untrusted authorization endpoint: " + authEndpoint).toString());
                                    }
                                    String host2 = Uri.parse(tokenEndpoint).getHost();
                                    if (!(host2 != null && StringsKt.endsWith$default(host2, ".x.ai", false, 2, (Object) null))) {
                                        throw new IllegalArgumentException(("xAI OAuth discovery returned untrusted token endpoint: " + tokenEndpoint).toString());
                                    }
                                    XAIOAuthManager.this.saveOAuthString("auth_endpoint", authEndpoint);
                                    XAIOAuthManager.this.saveOAuthString("token_endpoint", tokenEndpoint);
                                    return TuplesKt.to(authEndpoint, tokenEndpoint);
                                }
                            }
                            throw new IllegalStateException("xAI OIDC discovery missing endpoints");
                        }
                    }
                    throw new IllegalStateException("xAI OIDC discovery failed: HTTP " + code);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchDiscoveryEndpoints(Continuation<? super Pair<String, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14212(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object resolveAuthEndpoint(Continuation<? super String> continuation) {
        C14251 c14251;
        Object objFetchDiscoveryEndpoints;
        if (continuation instanceof C14251) {
            c14251 = (C14251) continuation;
            if ((c14251.label & Integer.MIN_VALUE) != 0) {
                c14251.label -= Integer.MIN_VALUE;
            } else {
                c14251 = new C14251(continuation);
            }
        } else {
            c14251 = new C14251(continuation);
        }
        Object $result = c14251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14251.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String it = loadOAuthString("auth_endpoint");
                if (it != null) {
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    if (it != null) {
                        return it;
                    }
                }
                c14251.label = 1;
                objFetchDiscoveryEndpoints = fetchDiscoveryEndpoints(c14251);
                if (objFetchDiscoveryEndpoints == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFetchDiscoveryEndpoints = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (String) ((Pair) objFetchDiscoveryEndpoints).getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object resolveTokenEndpoint(Continuation<? super String> continuation) {
        C14261 c14261;
        Object objFetchDiscoveryEndpoints;
        if (continuation instanceof C14261) {
            c14261 = (C14261) continuation;
            if ((c14261.label & Integer.MIN_VALUE) != 0) {
                c14261.label -= Integer.MIN_VALUE;
            } else {
                c14261 = new C14261(continuation);
            }
        } else {
            c14261 = new C14261(continuation);
        }
        Object $result = c14261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14261.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String it = loadOAuthString("token_endpoint");
                if (it != null) {
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    if (it != null) {
                        return it;
                    }
                }
                c14261.label = 1;
                objFetchDiscoveryEndpoints = fetchDiscoveryEndpoints(c14261);
                if (objFetchDiscoveryEndpoints == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFetchDiscoveryEndpoints = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (String) ((Pair) objFetchDiscoveryEndpoints).getSecond();
    }

    private final String generateNonce() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object buildXAIAuthorizationUrl(Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        XAIOAuthManager xAIOAuthManager;
        String challenge;
        String state;
        Object objResolveAuthEndpoint;
        String nonce;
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
                xAIOAuthManager = this;
                challenge = xAIOAuthManager.generateAndSavePKCE().component2();
                state = xAIOAuthManager.generateState();
                xAIOAuthManager.saveOAuthString("state", state);
                String nonce2 = xAIOAuthManager.generateNonce();
                anonymousClass1.L$0 = xAIOAuthManager;
                anonymousClass1.L$1 = challenge;
                anonymousClass1.L$2 = state;
                anonymousClass1.L$3 = nonce2;
                anonymousClass1.label = 1;
                objResolveAuthEndpoint = xAIOAuthManager.resolveAuthEndpoint(anonymousClass1);
                if (objResolveAuthEndpoint == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nonce = nonce2;
                break;
            case 1:
                nonce = (String) anonymousClass1.L$3;
                state = (String) anonymousClass1.L$2;
                challenge = (String) anonymousClass1.L$1;
                xAIOAuthManager = (XAIOAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objResolveAuthEndpoint = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String authEndpoint = (String) objResolveAuthEndpoint;
        return authEndpoint + "?" + CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{"response_type=code", "client_id=" + xAIOAuthManager.getClientId(), "redirect_uri=" + Uri.encode(xAIOAuthManager.getRedirectUri()), "scope=" + Uri.encode(xAIOAuthManager.getScopes()), "state=" + state, "nonce=" + nonce, "code_challenge=" + challenge, "code_challenge_method=S256", "plan=generic", "referrer=minis"}), "&", null, null, 0, null, null, 62, null);
    }

    @Override // com.openminis.app.auth.OAuthManager
    protected Map<String, String> buildTokenParams(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("grant_type", "authorization_code");
        pairArr[1] = TuplesKt.to("code", code);
        pairArr[2] = TuplesKt.to("redirect_uri", getRedirectUri());
        pairArr[3] = TuplesKt.to("client_id", getClientId());
        String strLoadOAuthString = loadOAuthString("verifier");
        if (strLoadOAuthString == null) {
            strLoadOAuthString = "";
        }
        pairArr[4] = TuplesKt.to("code_verifier", strLoadOAuthString);
        String strLoadOAuthString2 = loadOAuthString("challenge");
        pairArr[5] = TuplesKt.to("code_challenge", strLoadOAuthString2 != null ? strLoadOAuthString2 : "");
        pairArr[6] = TuplesKt.to("code_challenge_method", "S256");
        return MapsKt.mapOf(pairArr);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$exchangeCodeForToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager$exchangeCodeForToken$2", f = "XAIOAuthManager.kt", i = {1, 1, 1}, l = {245, 272}, m = "invokeSuspend", n = {"json", "accessToken", "expiresIn"}, s = {"L$0", "L$1", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $code;
        long J$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XAIOAuthManager.this.new AnonymousClass2(this.$code, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:21:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:24:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:27:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:34:0x0109 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x010a  */
        /* JADX WARN: Code duplicated, block: B:38:0x0134  */
        /* JADX WARN: Code duplicated, block: B:40:0x013c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Exception {
            Object $result2;
            Object objResolveTokenEndpoint;
            int code0;
            ResponseBody responseBodyBody;
            String body;
            boolean z;
            JSONObject json;
            Object accessToken;
            long expiresIn;
            Object $result3;
            long expiresIn2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    this.label = 1;
                    objResolveTokenEndpoint = XAIOAuthManager.this.resolveTokenEndpoint(this);
                    if (objResolveTokenEndpoint == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String tokenEndpoint = (String) objResolveTokenEndpoint;
                    String formBody = CollectionsKt.joinToString$default(XAIOAuthManager.this.buildTokenParams(this.$code).entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.XAIOAuthManager$exchangeCodeForToken$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return XAIOAuthManager.AnonymousClass2.invokeSuspend$lambda$0((Map.Entry) obj);
                        }
                    }, 30, null);
                    Request req = new Request.Builder().url(tokenEndpoint).post(RequestBody.INSTANCE.create(formBody, MediaType.INSTANCE.get(ShareTarget.ENCODING_TYPE_URL_ENCODED))).build();
                    Response resp = XAIOAuthManager.this.getHttpClient().newCall(req).execute();
                    code0 = resp.code();
                    responseBodyBody = resp.body();
                    if (responseBodyBody != null || (body = responseBodyBody.string()) == null) {
                        body = "";
                    }
                    resp.close();
                    if (200 <= code0 || code0 >= 300) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        Log.e(XAIOAuthManager.TAG, "xAI token exchange failed: " + code0 + StringUtils.SPACE + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, body, 0, 2, null));
                        throw new Exception("xAI token exchange failed (" + code0 + "): " + body);
                    }
                    json = new JSONObject(body);
                    accessToken = json.optString("access_token", "");
                    Intrinsics.checkNotNull(accessToken);
                    if (!(((CharSequence) accessToken).length() == 0)) {
                        throw new Exception("xAI token exchange: no access_token in response");
                    }
                    expiresIn = json.optLong("expires_in", 0L);
                    if (expiresIn > 0) {
                        json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
                    }
                    XAIOAuthManager.this.saveTokensJson(json);
                    this.L$0 = json;
                    this.L$1 = accessToken;
                    this.J$0 = expiresIn;
                    this.label = 2;
                    if (XAIOAuthManager.this.onTokensReceived(json, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result3 = accessToken;
                    expiresIn2 = expiresIn;
                    Log.i(XAIOAuthManager.TAG, "xAI token exchange OK, expires in " + expiresIn2 + "s, has refresh: " + json.has("refresh_token"));
                    return $result3;
                case 1:
                    $result2 = $result;
                    ResultKt.throwOnFailure($result2);
                    objResolveTokenEndpoint = $result2;
                    String tokenEndpoint2 = (String) objResolveTokenEndpoint;
                    String formBody2 = CollectionsKt.joinToString$default(XAIOAuthManager.this.buildTokenParams(this.$code).entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.XAIOAuthManager$exchangeCodeForToken$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return XAIOAuthManager.AnonymousClass2.invokeSuspend$lambda$0((Map.Entry) obj);
                        }
                    }, 30, null);
                    Request req2 = new Request.Builder().url(tokenEndpoint2).post(RequestBody.INSTANCE.create(formBody2, MediaType.INSTANCE.get(ShareTarget.ENCODING_TYPE_URL_ENCODED))).build();
                    Response resp2 = XAIOAuthManager.this.getHttpClient().newCall(req2).execute();
                    code0 = resp2.code();
                    responseBodyBody = resp2.body();
                    if (responseBodyBody != null) {
                        body = "";
                    } else {
                        body = "";
                    }
                    resp2.close();
                    if (200 <= code0) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Log.e(XAIOAuthManager.TAG, "xAI token exchange failed: " + code0 + StringUtils.SPACE + OAuthManager.Companion.sanitizeBody$default(OAuthManager.INSTANCE, body, 0, 2, null));
                        throw new Exception("xAI token exchange failed (" + code0 + "): " + body);
                    }
                    json = new JSONObject(body);
                    accessToken = json.optString("access_token", "");
                    Intrinsics.checkNotNull(accessToken);
                    if (!(((CharSequence) accessToken).length() == 0)) {
                        throw new Exception("xAI token exchange: no access_token in response");
                    }
                    expiresIn = json.optLong("expires_in", 0L);
                    if (expiresIn > 0) {
                        json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
                    }
                    XAIOAuthManager.this.saveTokensJson(json);
                    this.L$0 = json;
                    this.L$1 = accessToken;
                    this.J$0 = expiresIn;
                    this.label = 2;
                    if (XAIOAuthManager.this.onTokensReceived(json, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result3 = accessToken;
                    expiresIn2 = expiresIn;
                    Log.i(XAIOAuthManager.TAG, "xAI token exchange OK, expires in " + expiresIn2 + "s, has refresh: " + json.has("refresh_token"));
                    return $result3;
                case 2:
                    expiresIn2 = this.J$0;
                    $result3 = (String) this.L$1;
                    json = (JSONObject) this.L$0;
                    ResultKt.throwOnFailure($result);
                    Log.i(XAIOAuthManager.TAG, "xAI token exchange OK, expires in " + expiresIn2 + "s, has refresh: " + json.has("refresh_token"));
                    return $result3;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0(Map.Entry it) {
            return it.getKey() + "=" + Uri.encode((String) it.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object exchangeCodeForToken(String code, Continuation<? super String> continuation) {
        C14201 c14201;
        Object objWithContext;
        if (continuation instanceof C14201) {
            c14201 = (C14201) continuation;
            if ((c14201.label & Integer.MIN_VALUE) != 0) {
                c14201.label -= Integer.MIN_VALUE;
            } else {
                c14201 = new C14201(continuation);
            }
        } else {
            c14201 = new C14201(continuation);
        }
        Object $result = c14201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14201.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(code, null);
                c14201.label = 1;
                objWithContext = BuildersKt.withContext(io2, anonymousClass2, c14201);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveTokensJson(JSONObject json) {
        getContext().getSharedPreferences("dummy", 0);
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        saveOAuthString("tokens", string);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.openminis.app.auth.OAuthManager
    protected Object onTokensReceived(JSONObject json, Continuation<? super Unit> continuation) {
        C14221 c14221;
        Object objResolveTokenEndpoint;
        if (continuation instanceof C14221) {
            c14221 = (C14221) continuation;
            if ((c14221.label & Integer.MIN_VALUE) != 0) {
                c14221.label -= Integer.MIN_VALUE;
            } else {
                c14221 = new C14221(continuation);
            }
        } else {
            c14221 = new C14221(continuation);
        }
        Object $result = c14221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c14221.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String idToken = json.optString("id_token", "");
                    Intrinsics.checkNotNull(idToken);
                    if (idToken.length() > 0) {
                        parseIdToken(idToken);
                    }
                    Result.Companion companion = Result.INSTANCE;
                    XAIOAuthManager $this$onTokensReceived_u24lambda_u245 = this;
                    c14221.label = 1;
                    objResolveTokenEndpoint = $this$onTokensReceived_u24lambda_u245.resolveTokenEndpoint(c14221);
                    if (objResolveTokenEndpoint == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objResolveTokenEndpoint = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result.m13175constructorimpl((String) objResolveTokenEndpoint);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    private final void parseIdToken(String idToken) {
        try {
            boolean z = true;
            List parts = StringsKt.split$default((CharSequence) idToken, new String[]{"."}, false, 0, 6, (Object) null);
            if (parts.size() < 2) {
                return;
            }
            byte[] bArrDecode = Base64.getUrlDecoder().decode((String) parts.get(1));
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            String payload = new String(bArrDecode, Charsets.UTF_8);
            JSONObject json = new JSONObject(payload);
            String it = json.optString("email");
            Intrinsics.checkNotNull(it);
            String it2 = null;
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                setEmail(it);
            }
            String it3 = json.optString(HintConstants.AUTOFILL_HINT_NAME);
            Intrinsics.checkNotNull(it3);
            if (!(it3.length() > 0)) {
                it3 = null;
            }
            if (it3 != null) {
                setDisplayName(it3);
            }
            String it4 = json.optString("account_id");
            Intrinsics.checkNotNull(it4);
            if (!(it4.length() > 0)) {
                it4 = null;
            }
            if (it4 == null) {
                String it5 = json.optString("sub");
                Intrinsics.checkNotNull(it5);
                if (it5.length() <= 0) {
                    z = false;
                }
                if (z) {
                    it2 = it5;
                }
            } else {
                it2 = it4;
            }
            if (it2 != null) {
                setAccountId(it2);
            }
        } catch (Exception e) {
            Log.w(TAG, "Failed to parse xAI id_token: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.XAIOAuthManager$refreshToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XAIOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager$refreshToken$2", f = "XAIOAuthManager.kt", i = {0}, l = {349}, m = "invokeSuspend", n = {"refresh"}, s = {"L$0"})
    static final class C14242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        Object L$0;
        int label;

        C14242(Continuation<? super C14242> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XAIOAuthManager.this.new C14242(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C14242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v12, types: [okhttp3.Response] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r8v0 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String refresh;
            Object $result2;
            Object $result3;
            String strString;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? Execute = this.label;
            String body = "";
            boolean z = true;
            try {
                switch (Execute) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        String it = XAIOAuthManager.this.loadOAuthString("tokens");
                        String str = it;
                        if (str == null || str.length() == 0) {
                            it = null;
                        }
                        if (it == null) {
                            return Boxing.boxBoolean(false);
                        }
                        JSONObject stored = new JSONObject(it);
                        String strOptString = stored.optString("refresh_token", "");
                        if (strOptString.length() == 0) {
                            return Boxing.boxBoolean(false);
                        }
                        String refresh2 = strOptString;
                        this.L$0 = refresh2;
                        this.label = 1;
                        Object objResolveTokenEndpoint = XAIOAuthManager.this.resolveTokenEndpoint(this);
                        if (objResolveTokenEndpoint == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        refresh = refresh2;
                        $result2 = $result;
                        $result3 = objResolveTokenEndpoint;
                        break;
                    case 1:
                        $result3 = $result;
                        refresh = (String) this.L$0;
                        ResultKt.throwOnFailure($result3);
                        $result2 = $result3;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    String tokenEndpoint = (String) $result3;
                    Map params = MapsKt.mapOf(TuplesKt.to("grant_type", "refresh_token"), TuplesKt.to("refresh_token", refresh), TuplesKt.to("client_id", XAIOAuthManager.this.getClientId()));
                    String formBody = CollectionsKt.joinToString$default(params.entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.XAIOAuthManager$refreshToken$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return XAIOAuthManager.C14242.invokeSuspend$lambda$2((Map.Entry) obj);
                        }
                    }, 30, null);
                    Request req = new Request.Builder().url(tokenEndpoint).post(RequestBody.INSTANCE.create(formBody, MediaType.INSTANCE.get(ShareTarget.ENCODING_TYPE_URL_ENCODED))).build();
                    Execute = XAIOAuthManager.this.getHttpClient().newCall(req).execute();
                    int code = Execute.code();
                    ResponseBody responseBodyBody = Execute.body();
                    if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                        body = strString;
                    }
                    Execute.close();
                    if (code == 403) {
                        Log.w(XAIOAuthManager.TAG, "xAI refresh returned 403 — preserving token (subscription tier issue)");
                        return Boxing.boxBoolean(false);
                    }
                    if (!(200 <= code && code < 300)) {
                        Log.e(XAIOAuthManager.TAG, "xAI refresh failed: " + code);
                        if (OAuthManager.INSTANCE.isRefreshRejected(code, body, OAuthManager.INSTANCE.getDEFAULT_FATAL_REFRESH_CODES())) {
                            XAIOAuthManager xAIOAuthManager = XAIOAuthManager.this;
                            Intrinsics.checkNotNull(refresh);
                            xAIOAuthManager.markNeedsReauth(refresh);
                        }
                        return Boxing.boxBoolean(false);
                    }
                    JSONObject json = new JSONObject(body);
                    if (!json.has("refresh_token")) {
                        json.put("refresh_token", refresh);
                    }
                    long expiresIn = json.optLong("expires_in", 0L);
                    if (expiresIn > 0) {
                        json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
                    }
                    XAIOAuthManager.this.saveTokensJson(json);
                    return Boxing.boxBoolean(z);
                } catch (Exception e) {
                    e = e;
                    Execute = $result2;
                    Log.e(XAIOAuthManager.TAG, "xAI refresh error", e);
                    z = false;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$2(Map.Entry it) {
            return it.getKey() + "=" + Uri.encode((String) it.getValue());
        }
    }

    @Override // com.openminis.app.auth.OAuthManager
    public Object refreshToken(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14242(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:55:0x011d  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:0: B:26:0x0091->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.openminis.app.auth.XAIOAuthManager] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    public final Object performLogin(Context context, Continuation<? super String> continuation) throws Exception {
        C14231 c14231;
        Context context2;
        Object objBuildXAIAuthorizationUrl;
        XAIOAuthManager xAIOAuthManager;
        String strLoadOAuthString;
        String strOptString;
        String str;
        XAIOAuthManager xAIOAuthManager2;
        String strLoadOAuthString2;
        String str2;
        Object objWithContext;
        if (continuation instanceof C14231) {
            c14231 = (C14231) continuation;
            if ((c14231.label & Integer.MIN_VALUE) != 0) {
                c14231.label -= Integer.MIN_VALUE;
            } else {
                c14231 = new C14231(continuation);
            }
        } else {
            c14231 = new C14231(continuation);
        }
        C14231 c14232 = c14231;
        Object obj = c14232.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        XAIOAuthManager xAIOAuthManager3 = c14232.label;
        try {
            switch (xAIOAuthManager3) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    XAIOAuthManager xAIOAuthManager4 = this;
                    context2 = context;
                    if (xAIOAuthManager4.isAuthenticating) {
                        Log.w(TAG, "xAI login already in progress — ignoring re-entrant call (instance: " + xAIOAuthManager4.getInstanceId() + ")");
                        xAIOAuthManager = xAIOAuthManager4;
                        while (xAIOAuthManager.isAuthenticating) {
                            c14232.L$0 = xAIOAuthManager;
                            c14232.label = 1;
                            if (DelayKt.delay(100L, c14232) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        strLoadOAuthString = xAIOAuthManager.loadOAuthString("tokens");
                        if (strLoadOAuthString != null && (strOptString = new JSONObject(strLoadOAuthString).optString("access_token", "")) != null) {
                            str = strOptString.length() > 0 ? strOptString : null;
                            if (str != null) {
                                return str;
                            }
                        }
                        throw new Exception("xAI login: prior re-entrant call finished without a token");
                    }
                    xAIOAuthManager4.isAuthenticating = true;
                    Log.i(TAG, "=== xAI OAuth login started (instance: " + xAIOAuthManager4.getInstanceId() + ") ===");
                    OAuthCallbackServer oAuthCallbackServer = xAIOAuthManager4.loginCallbackServer;
                    if (oAuthCallbackServer != null) {
                        oAuthCallbackServer.stop();
                    }
                    xAIOAuthManager4.loginCallbackServer = null;
                    c14232.L$0 = xAIOAuthManager4;
                    c14232.L$1 = context2;
                    c14232.label = 2;
                    objBuildXAIAuthorizationUrl = xAIOAuthManager4.buildXAIAuthorizationUrl(c14232);
                    xAIOAuthManager2 = xAIOAuthManager4;
                    if (objBuildXAIAuthorizationUrl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str3 = (String) objBuildXAIAuthorizationUrl;
                    strLoadOAuthString2 = xAIOAuthManager2.loadOAuthString("state");
                    if (strLoadOAuthString2 == null) {
                        str2 = "";
                    } else {
                        str2 = strLoadOAuthString2;
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    XAIOAuthManager$performLogin$accessToken$1 xAIOAuthManager$performLogin$accessToken$1 = new XAIOAuthManager$performLogin$accessToken$1(xAIOAuthManager2, str2, context2, str3, null);
                    c14232.L$0 = xAIOAuthManager2;
                    c14232.L$1 = null;
                    c14232.label = 3;
                    objWithContext = BuildersKt.withContext(io2, xAIOAuthManager$performLogin$accessToken$1, c14232);
                    xAIOAuthManager3 = xAIOAuthManager2;
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str4 = (String) objWithContext;
                    Log.i(TAG, "=== xAI OAuth login complete (instance: " + xAIOAuthManager3.getInstanceId() + ") ===");
                    xAIOAuthManager3.isAuthenticating = false;
                    xAIOAuthManager3.disarmDismissalDetector();
                    return str4;
                case 1:
                    XAIOAuthManager xAIOAuthManager5 = (XAIOAuthManager) c14232.L$0;
                    ResultKt.throwOnFailure(obj);
                    xAIOAuthManager = xAIOAuthManager5;
                    while (xAIOAuthManager.isAuthenticating) {
                        c14232.L$0 = xAIOAuthManager;
                        c14232.label = 1;
                        if (DelayKt.delay(100L, c14232) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    strLoadOAuthString = xAIOAuthManager.loadOAuthString("tokens");
                    if (strLoadOAuthString != null) {
                        if (strOptString.length() > 0) {
                        }
                        if (str != null) {
                            return str;
                        }
                    }
                    throw new Exception("xAI login: prior re-entrant call finished without a token");
                case 2:
                    Context context3 = (Context) c14232.L$1;
                    XAIOAuthManager xAIOAuthManager6 = (XAIOAuthManager) c14232.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        context2 = context3;
                        xAIOAuthManager2 = xAIOAuthManager6;
                        objBuildXAIAuthorizationUrl = obj;
                        String str5 = (String) objBuildXAIAuthorizationUrl;
                        strLoadOAuthString2 = xAIOAuthManager2.loadOAuthString("state");
                        if (strLoadOAuthString2 == null) {
                            str2 = "";
                        } else {
                            str2 = strLoadOAuthString2;
                        }
                        CoroutineDispatcher io3 = Dispatchers.getIO();
                        XAIOAuthManager$performLogin$accessToken$1 xAIOAuthManager$performLogin$accessToken$2 = new XAIOAuthManager$performLogin$accessToken$1(xAIOAuthManager2, str2, context2, str5, null);
                        c14232.L$0 = xAIOAuthManager2;
                        c14232.L$1 = null;
                        c14232.label = 3;
                        objWithContext = BuildersKt.withContext(io3, xAIOAuthManager$performLogin$accessToken$2, c14232);
                        xAIOAuthManager3 = xAIOAuthManager2;
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str6 = (String) objWithContext;
                        Log.i(TAG, "=== xAI OAuth login complete (instance: " + xAIOAuthManager3.getInstanceId() + ") ===");
                        xAIOAuthManager3.isAuthenticating = false;
                        xAIOAuthManager3.disarmDismissalDetector();
                        return str6;
                    } catch (Throwable th) {
                        th = th;
                        xAIOAuthManager3 = xAIOAuthManager6;
                        xAIOAuthManager3.isAuthenticating = false;
                        xAIOAuthManager3.disarmDismissalDetector();
                        throw th;
                    }
                case 3:
                    XAIOAuthManager xAIOAuthManager7 = (XAIOAuthManager) c14232.L$0;
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    xAIOAuthManager3 = xAIOAuthManager7;
                    String str7 = (String) objWithContext;
                    Log.i(TAG, "=== xAI OAuth login complete (instance: " + xAIOAuthManager3.getInstanceId() + ") ===");
                    xAIOAuthManager3.isAuthenticating = false;
                    xAIOAuthManager3.disarmDismissalDetector();
                    return str7;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.openminis.app.auth.XAIOAuthManager$armDismissalDetector$observer$1] */
    public final void armDismissalDetector() {
        disarmDismissalDetector();
        final ?? r0 = new DefaultLifecycleObserver() { // from class: com.openminis.app.auth.XAIOAuthManager$armDismissalDetector$observer$1
            private volatile boolean sawBackgrounded;

            public final boolean getSawBackgrounded() {
                return this.sawBackgrounded;
            }

            public final void setSawBackgrounded(boolean z) {
                this.sawBackgrounded = z;
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.sawBackgrounded = true;
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStop(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.sawBackgrounded = true;
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                if (this.sawBackgrounded) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new XAIOAuthManager$armDismissalDetector$observer$1$onResume$1(this.this$0, null), 3, null);
                }
            }
        };
        this.dismissalObserver = (DefaultLifecycleObserver) r0;
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.auth.XAIOAuthManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    XAIOAuthManager.armDismissalDetector$lambda$15(r0);
                }
            });
        } catch (Exception e) {
            Log.w(TAG, "armDismissalDetector failed to attach observer: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void armDismissalDetector$lambda$15(XAIOAuthManager$armDismissalDetector$observer$1 $observer) {
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver($observer);
    }

    private final void disarmDismissalDetector() {
        final DefaultLifecycleObserver observer = this.dismissalObserver;
        if (observer == null) {
            return;
        }
        this.dismissalObserver = null;
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.auth.XAIOAuthManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    XAIOAuthManager.disarmDismissalDetector$lambda$16(observer);
                }
            });
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void disarmDismissalDetector$lambda$16(DefaultLifecycleObserver $observer) {
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().removeObserver($observer);
    }
}

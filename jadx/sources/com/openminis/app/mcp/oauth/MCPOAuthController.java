package com.openminis.app.mcp.oauth;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.webkit.ProxyConfig;
import com.openminis.app.auth.OAuthCallbackException;
import com.openminis.app.auth.OAuthCallbackServer;
import com.openminis.app.auth.OAuthForegroundGate;
import com.openminis.app.auth.OAuthTabLauncher;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.acra.ACRAConstants;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPOAuthController.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 M2\u00020\u0001:\u0006HIJKLMB¨\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u001e\b\u0002\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012/\b\u0002\u0010\u0014\u001a)\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00150\r¢\u0006\u0004\b\u0019\u0010\u001aJD\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0086@¢\u0006\u0002\u0010*J@\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u000e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0082@¢\u0006\u0002\u0010*J:\u0010,\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\u0006\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u000e2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0002JF\u00101\u001a\u0002022\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000e2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u000f0\rH\u0086@¢\u0006\u0002\u00106J\u0016\u00107\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000eJ\u000e\u00109\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000eJ\u000e\u0010:\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000eJ\u000e\u0010;\u001a\u00020<2\u0006\u0010$\u001a\u00020\u000eJ(\u0010=\u001a\u00020>2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010?J \u0010@\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010A\u001a\u0004\u0018\u00010\u000b2\u0006\u0010$\u001a\u00020\u000eJ\u0012\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010$\u001a\u00020\u000eH\u0002J,\u0010D\u001a\u0004\u0018\u00010\u000e2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010\u000e2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010\u0014\u001a)\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00150\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController;", "", "context", "Landroid/content/Context;", "secrets", "Lcom/openminis/app/mcp/oauth/McpOAuthSecrets;", "dcrCache", "Lcom/openminis/app/mcp/oauth/McpDcrCache;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "bridgeDir", "Ljava/io/File;", "openBrowser", "Lkotlin/Function1;", "", "", "awaitForeground", "Lkotlin/coroutines/Continuation;", "callbackTimeoutMs", "", "watchDismissal", "Lkotlin/Function0;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "onDismissed", "<init>", "(Landroid/content/Context;Lcom/openminis/app/mcp/oauth/McpOAuthSecrets;Lcom/openminis/app/mcp/oauth/McpDcrCache;Lokhttp3/OkHttpClient;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JLkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "discovery", "Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery;", "getDiscovery", "()Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery;", "callbackServer", "Lcom/openminis/app/auth/OAuthCallbackServer;", "authorize", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "server", "serverUrl", "oauth", "Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "expectedIssuer", "onExchange", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorizeUnchecked", "exchangeCode", "redirect", "resource", "code", "verifier", "signIn", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome;", "persist", NotificationCompat.CATEGORY_PROGRESS, "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInPhase;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetSignIn", "clientId", "signOut", "purge", "isAuthorized", "", "freshness", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Freshness;", "(Ljava/lang/String;Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshBridgeIfAuthorized", "bridgeFile", "readBridge", "Lorg/json/JSONObject;", "materializeBridge", "tokens", "Lcom/openminis/app/mcp/oauth/MCPOAuthStore$StoredTokens;", "redirectUri", "Result", "SignInPhase", "SignInOutcome", "Freshness", "Callback", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MCPOAuthController {
    public static final long CALLBACK_TIMEOUT_MS = 300000;
    public static final String DEFAULT_REDIRECT_URI = "http://localhost:54546/callback";
    private static final long DISMISSAL_GRACE_MS = 1500;
    public static final int LOOPBACK_PORT = 54546;
    private static final String TAG = "MCPOAuthController";
    private final Function1<Continuation<? super Unit>, Object> awaitForeground;
    private final File bridgeDir;
    private volatile OAuthCallbackServer callbackServer;
    private final long callbackTimeoutMs;
    private final Context context;
    private final MCPOAuthDiscovery discovery;
    private final OkHttpClient http;
    private final Function1<String, Unit> openBrowser;
    private final McpOAuthSecrets secrets;
    private final Function1<Function0<Unit>, Function0<Unit>> watchDismissal;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final MediaType FORM = MediaType.INSTANCE.get(ShareTarget.ENCODING_TYPE_URL_ENCODED);
    private static final Lazy<OkHttpClient> defaultHttp$delegate = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MCPOAuthController.defaultHttp_delegate$lambda$21();
        }
    });

    /* JADX INFO: renamed from: com.openminis.app.mcp.oauth.MCPOAuthController$authorize$1, reason: invalid class name */
    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mcp.oauth.MCPOAuthController", f = "MCPOAuthController.kt", i = {0}, l = {161}, m = "authorize", n = {"server"}, s = {"L$0"})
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
            return MCPOAuthController.this.authorize(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mcp.oauth.MCPOAuthController$signIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mcp.oauth.MCPOAuthController", f = "MCPOAuthController.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {359, 377}, m = "signIn", n = {"this", "server", "serverUrl", "persist", NotificationCompat.CATEGORY_PROGRESS, "attempt", "this", "server", "serverUrl", "persist", NotificationCompat.CATEGORY_PROGRESS, "outcome", "attempt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
    static final class C15951 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C15951(Continuation<? super C15951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MCPOAuthController.this.signIn(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MCPOAuthController(Context context, McpOAuthSecrets secrets, McpDcrCache dcrCache, OkHttpClient http, File bridgeDir, Function1<? super String, Unit> openBrowser, Function1<? super Continuation<? super Unit>, ? extends Object> awaitForeground, long callbackTimeoutMs, Function1<? super Function0<Unit>, ? extends Function0<Unit>> watchDismissal) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secrets, "secrets");
        Intrinsics.checkNotNullParameter(dcrCache, "dcrCache");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(bridgeDir, "bridgeDir");
        Intrinsics.checkNotNullParameter(openBrowser, "openBrowser");
        Intrinsics.checkNotNullParameter(awaitForeground, "awaitForeground");
        Intrinsics.checkNotNullParameter(watchDismissal, "watchDismissal");
        this.context = context;
        this.secrets = secrets;
        this.http = http;
        this.bridgeDir = bridgeDir;
        this.openBrowser = openBrowser;
        this.awaitForeground = awaitForeground;
        this.callbackTimeoutMs = callbackTimeoutMs;
        this.watchDismissal = watchDismissal;
        this.discovery = new MCPOAuthDiscovery(this.secrets, dcrCache, this.http, null, 8, null);
    }

    public /* synthetic */ MCPOAuthController(final Context context, McpOAuthSecrets mcpOAuthSecrets, McpDcrCache mcpDcrCache, OkHttpClient okHttpClient, File file, Function1 function1, Function1 function2, long j, Function1 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new StoreMcpOAuthSecrets(context) : mcpOAuthSecrets, (i & 4) != 0 ? new PrefsMcpDcrCache(context) : mcpDcrCache, (i & 8) != 0 ? INSTANCE.getDefaultHttp() : okHttpClient, (i & 16) != 0 ? INSTANCE.defaultBridgeDir(context) : file, (i & 32) != 0 ? new Function1() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MCPOAuthController._init_$lambda$0(context, (String) obj);
            }
        } : function1, (i & 64) != 0 ? new AnonymousClass2(null) : function2, (i & 128) != 0 ? 300000L : j, (i & 256) != 0 ? new AnonymousClass3(INSTANCE) : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Context $context, String authUrl) {
        Intrinsics.checkNotNullParameter(authUrl, "authUrl");
        OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
        Uri uri = Uri.parse(authUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        OAuthTabLauncher.launch$default(oAuthTabLauncher, $context, uri, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.openminis.app.mcp.oauth.MCPOAuthController$2, reason: invalid class name */
    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mcp.oauth.MCPOAuthController$2", f = "MCPOAuthController.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (OAuthForegroundGate.INSTANCE.awaitForeground(MCPOAuthController.TAG, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.openminis.app.mcp.oauth.MCPOAuthController$3, reason: invalid class name */
    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Function0<? extends Unit>> {
        AnonymousClass3(Object obj) {
            super(1, obj, Companion.class, "watchForReturnWithoutCallback", "watchForReturnWithoutCallback(Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Function0<? extends Unit> invoke(Function0<? extends Unit> function0) {
            return invoke2((Function0<Unit>) function0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Function0<Unit> invoke2(Function0<Unit> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((Companion) this.receiver).watchForReturnWithoutCallback(p0);
        }
    }

    public final MCPOAuthDiscovery getDiscovery() {
        return this.discovery;
    }

    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "", "<init>", "()V", "Success", "Cancelled", "Denied", "TimedOut", "ClientRejected", "GrantRejected", "Failed", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Cancelled;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$ClientRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Denied;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Failed;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$GrantRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Success;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$TimedOut;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Result {
        public static final int $stable = 0;

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Success;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Success extends Result {
            public static final int $stable = 0;
            public static final Success INSTANCE = new Success();

            private Success() {
                super(null);
            }
        }

        private Result() {
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Cancelled;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Cancelled extends Result {
            public static final int $stable = 0;
            public static final Cancelled INSTANCE = new Cancelled();

            private Cancelled() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Denied;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Denied extends Result {
            public static final int $stable = 0;
            public static final Denied INSTANCE = new Denied();

            private Denied() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$TimedOut;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class TimedOut extends Result {
            public static final int $stable = 0;
            public static final TimedOut INSTANCE = new TimedOut();

            private TimedOut() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$ClientRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ClientRejected extends Result {
            public static final int $stable = 0;
            public static final ClientRejected INSTANCE = new ClientRejected();

            private ClientRejected() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$GrantRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class GrantRejected extends Result {
            public static final int $stable = 0;
            public static final GrantRejected INSTANCE = new GrantRejected();

            private GrantRejected() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result$Failed;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Result {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Failed copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failed(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.message, ((Failed) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Failed(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInPhase;", "", "<init>", "(Ljava/lang/String;I)V", "DISCOVERING", "REGISTERING_AGAIN", "WAITING_FOR_BROWSER", "FINISHING", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum SignInPhase {
        DISCOVERING,
        REGISTERING_AGAIN,
        WAITING_FOR_BROWSER,
        FINISHING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<SignInPhase> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome;", "", "<init>", "()V", "SignedIn", "DiscoveryFailed", "NotSignedIn", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome$DiscoveryFailed;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome$NotSignedIn;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome$SignedIn;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class SignInOutcome {
        public static final int $stable = 0;

        public /* synthetic */ SignInOutcome(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome$SignedIn;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome;", "config", "Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "<init>", "(Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;)V", "getConfig", "()Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SignedIn extends SignInOutcome {
            public static final int $stable = 0;
            private final MCPOAuthConfig config;

            public static /* synthetic */ SignedIn copy$default(SignedIn signedIn, MCPOAuthConfig mCPOAuthConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    mCPOAuthConfig = signedIn.config;
                }
                return signedIn.copy(mCPOAuthConfig);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MCPOAuthConfig getConfig() {
                return this.config;
            }

            public final SignedIn copy(MCPOAuthConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return new SignedIn(config);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SignedIn) && Intrinsics.areEqual(this.config, ((SignedIn) other).config);
            }

            public int hashCode() {
                return this.config.hashCode();
            }

            public String toString() {
                return "SignedIn(config=" + this.config + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SignedIn(MCPOAuthConfig config) {
                super(null);
                Intrinsics.checkNotNullParameter(config, "config");
                this.config = config;
            }

            public final MCPOAuthConfig getConfig() {
                return this.config;
            }
        }

        private SignInOutcome() {
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome$DiscoveryFailed;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome;", "error", "Lcom/openminis/app/mcp/oauth/McpDiscoveryException;", "<init>", "(Lcom/openminis/app/mcp/oauth/McpDiscoveryException;)V", "getError", "()Lcom/openminis/app/mcp/oauth/McpDiscoveryException;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class DiscoveryFailed extends SignInOutcome {
            public static final int $stable = 0;
            private final McpDiscoveryException error;

            public static /* synthetic */ DiscoveryFailed copy$default(DiscoveryFailed discoveryFailed, McpDiscoveryException mcpDiscoveryException, int i, Object obj) {
                if ((i & 1) != 0) {
                    mcpDiscoveryException = discoveryFailed.error;
                }
                return discoveryFailed.copy(mcpDiscoveryException);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final McpDiscoveryException getError() {
                return this.error;
            }

            public final DiscoveryFailed copy(McpDiscoveryException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new DiscoveryFailed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DiscoveryFailed) && Intrinsics.areEqual(this.error, ((DiscoveryFailed) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "DiscoveryFailed(error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiscoveryFailed(McpDiscoveryException error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final McpDiscoveryException getError() {
                return this.error;
            }
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome$NotSignedIn;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$SignInOutcome;", "result", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "<init>", "(Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;)V", "getResult", "()Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotSignedIn extends SignInOutcome {
            public static final int $stable = 0;
            private final Result result;

            public static /* synthetic */ NotSignedIn copy$default(NotSignedIn notSignedIn, Result result, int i, Object obj) {
                if ((i & 1) != 0) {
                    result = notSignedIn.result;
                }
                return notSignedIn.copy(result);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Result getResult() {
                return this.result;
            }

            public final NotSignedIn copy(Result result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new NotSignedIn(result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotSignedIn) && Intrinsics.areEqual(this.result, ((NotSignedIn) other).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "NotSignedIn(result=" + this.result + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotSignedIn(Result result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final Result getResult() {
                return this.result;
            }
        }
    }

    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Freshness;", "", "<init>", "(Ljava/lang/String;I)V", "FRESH", "RENEWED", "NEEDS_SIGN_IN", "UNKNOWN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Freshness {
        FRESH,
        RENEWED,
        NEEDS_SIGN_IN,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Freshness> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback;", "", "<init>", "()V", AttributeLayout.ATTRIBUTE_CODE, "Cancelled", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback$Cancelled;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback$Code;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static abstract class Callback {
        public /* synthetic */ Callback(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback$Code;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback;", "code", "", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getState", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Code extends Callback {
            public static final int $stable = 0;
            private final String code;
            private final String state;

            public static /* synthetic */ Code copy$default(Code code, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = code.code;
                }
                if ((i & 2) != 0) {
                    str2 = code.state;
                }
                return code.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getState() {
                return this.state;
            }

            public final Code copy(String code, String state) {
                Intrinsics.checkNotNullParameter(code, "code");
                return new Code(code, state);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Code)) {
                    return false;
                }
                Code code = (Code) other;
                return Intrinsics.areEqual(this.code, code.code) && Intrinsics.areEqual(this.state, code.state);
            }

            public int hashCode() {
                return (this.code.hashCode() * 31) + (this.state == null ? 0 : this.state.hashCode());
            }

            public String toString() {
                return "Code(code=" + this.code + ", state=" + this.state + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Code(String code, String state) {
                super(null);
                Intrinsics.checkNotNullParameter(code, "code");
                this.code = code;
                this.state = state;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getState() {
                return this.state;
            }
        }

        private Callback() {
        }

        /* JADX INFO: compiled from: MCPOAuthController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback$Cancelled;", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Cancelled extends Callback {
            public static final int $stable = 0;
            public static final Cancelled INSTANCE = new Cancelled();

            private Cancelled() {
                super(null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object authorize$default(MCPOAuthController mCPOAuthController, String str, String str2, MCPOAuthConfig mCPOAuthConfig, String str3, Function0 function0, Continuation continuation, int i, Object obj) {
        String str4;
        Function0 function1;
        if ((i & 8) == 0) {
            str4 = str3;
        } else {
            str4 = null;
        }
        if ((i & 16) == 0) {
            function1 = function0;
        } else {
            function1 = new Function0() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return mCPOAuthController.authorize(str, str2, mCPOAuthConfig, str4, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object authorize(String server, String serverUrl, MCPOAuthConfig oauth, String expectedIssuer, Function0<Unit> function0, Continuation<? super Result> continuation) {
        AnonymousClass1 anonymousClass1;
        String server2;
        Object objAuthorizeUnchecked;
        String message;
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
                    if (!INSTANCE.isBridgeSafeName(server)) {
                        return new Result.Failed("This server's name can't be used for sign-in. Rename it without '/' and try again.");
                    }
                    try {
                        anonymousClass2.L$0 = server;
                        anonymousClass2.label = 1;
                        objAuthorizeUnchecked = authorizeUnchecked(server, serverUrl, oauth, expectedIssuer, function0, anonymousClass2);
                        if (objAuthorizeUnchecked == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        server2 = server;
                        return (Result) objAuthorizeUnchecked;
                    } catch (Exception e) {
                        e = e;
                        server2 = server;
                        AppLogger.INSTANCE.error(TAG, "[Authorize] '" + server2 + "' failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        return new Result.Failed(message);
                    }
                case 1:
                    server2 = (String) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objAuthorizeUnchecked = $result;
                        return (Result) objAuthorizeUnchecked;
                    } catch (Exception e2) {
                        e = e2;
                        AppLogger.INSTANCE.error(TAG, "[Authorize] '" + server2 + "' failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        return new Result.Failed(message);
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object authorizeUnchecked(String server, String serverUrl, MCPOAuthConfig oauth, String expectedIssuer, Function0<Unit> function0, Continuation<? super Result> continuation) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        String lowerCase;
        if (oauth.isConfigured()) {
            String redirect = redirectUri(oauth);
            try {
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                MCPOAuthController mCPOAuthController = this;
                String host = new URI(redirect).getHost();
                if (host != null) {
                    lowerCase = host.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(lowerCase);
            } catch (Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String redirectHost = (String) objM13175constructorimpl;
            if (!Intrinsics.areEqual(redirectHost, "localhost") && !Intrinsics.areEqual(redirectHost, "127.0.0.1")) {
                return new Result.Failed("Redirect URI must be a loopback address, e.g. http://localhost:54546/callback.");
            }
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.INSTANCE;
                MCPOAuthController mCPOAuthController2 = this;
                Integer numBoxInt = Boxing.boxInt(new URI(redirect).getPort());
                int it = numBoxInt.intValue();
                if (!(it > 0)) {
                    numBoxInt = null;
                }
                objM13175constructorimpl2 = kotlin.Result.m13175constructorimpl(numBoxInt);
            } catch (Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.INSTANCE;
                objM13175constructorimpl2 = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Integer num = (Integer) (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
            int port = num != null ? num.intValue() : LOOPBACK_PORT;
            String resource = McpPkce.INSTANCE.canonicalResourceUri(serverUrl);
            McpPkce.PkceParams pkce = McpPkce.INSTANCE.newPkce();
            String authUrl = McpPkce.INSTANCE.buildAuthorizationUrl(oauth.getAuthorizationEndpoint(), oauth.getClientId(), redirect, pkce, resource, oauth.getScopes());
            return BuildersKt.withContext(Dispatchers.getIO(), new C15932(server, pkce, expectedIssuer, function0, oauth, redirect, resource, port, authUrl, null), continuation);
        }
        return new Result.Failed("OAuth is not fully configured (client id + endpoints required).");
    }

    /* JADX INFO: renamed from: com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2", f = "MCPOAuthController.kt", i = {0, 1}, l = {203, 271}, m = "invokeSuspend", n = {"stopWatching", "answer"}, s = {"L$0", "L$0"})
    static final class C15932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ String $authUrl;
        final /* synthetic */ String $expectedIssuer;
        final /* synthetic */ MCPOAuthConfig $oauth;
        final /* synthetic */ Function0<Unit> $onExchange;
        final /* synthetic */ McpPkce.PkceParams $pkce;
        final /* synthetic */ int $port;
        final /* synthetic */ String $redirect;
        final /* synthetic */ String $resource;
        final /* synthetic */ String $server;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15932(String str, McpPkce.PkceParams pkceParams, String str2, Function0<Unit> function0, MCPOAuthConfig mCPOAuthConfig, String str3, String str4, int i, String str5, Continuation<? super C15932> continuation) {
            super(2, continuation);
            this.$server = str;
            this.$pkce = pkceParams;
            this.$expectedIssuer = str2;
            this.$onExchange = function0;
            this.$oauth = mCPOAuthConfig;
            this.$redirect = str3;
            this.$resource = str4;
            this.$port = i;
            this.$authUrl = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MCPOAuthController.this.new C15932(this.$server, this.$pkce, this.$expectedIssuer, this.$onExchange, this.$oauth, this.$redirect, this.$resource, this.$port, this.$authUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((C15932) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:24:0x0091  */
        /* JADX WARN: Code duplicated, block: B:27:0x009e  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:31:0x00db  */
        /* JADX WARN: Code duplicated, block: B:33:0x00de  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:43:0x012a  */
        /* JADX WARN: Code duplicated, block: B:46:0x0166 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x0167  */
        /* JADX WARN: Code duplicated, block: B:50:0x0182  */
        /* JADX WARN: Code duplicated, block: B:65:0x01e2 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, OAuthCallbackException -> 0x0031, blocks: (B:8:0x0029, B:21:0x0080, B:52:0x0188, B:53:0x01be, B:66:0x01e7, B:68:0x01ef, B:69:0x01f7, B:55:0x01c2, B:65:0x01e2, B:58:0x01cb, B:61:0x01d4, B:62:0x01d9, B:18:0x0056), top: B:80:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:68:0x01ef A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, OAuthCallbackException -> 0x0031, blocks: (B:8:0x0029, B:21:0x0080, B:52:0x0188, B:53:0x01be, B:66:0x01e7, B:68:0x01ef, B:69:0x01f7, B:55:0x01c2, B:65:0x01e2, B:58:0x01cb, B:61:0x01d4, B:62:0x01d9, B:18:0x0056), top: B:80:0x000d }] */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Type inference failed for: r7v1, types: [T, com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$$ExternalSyntheticLambda0] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Result.Denied failed;
            String message;
            Object $result2;
            Ref.ObjectRef stopWatching;
            Object objWithTimeoutOrNull;
            Callback callback;
            OAuthCallbackServer oAuthCallbackServer;
            Callback.Code answer;
            String str;
            Function1 function1;
            Callback.Code answer2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $result2 = $result;
                        OAuthCallbackServer oAuthCallbackServer2 = MCPOAuthController.this.callbackServer;
                        if (oAuthCallbackServer2 != null) {
                            oAuthCallbackServer2.stop();
                        }
                        MCPOAuthController.this.callbackServer = null;
                        stopWatching = new Ref.ObjectRef();
                        stopWatching.element = new Function0() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        this.L$0 = stopWatching;
                        this.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(MCPOAuthController.this.callbackTimeoutMs, new MCPOAuthController$authorizeUnchecked$2$callback$1(this.$port, MCPOAuthController.this, this.$server, this.$authUrl, stopWatching, null), this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        callback = (Callback) objWithTimeoutOrNull;
                        ((Function0) stopWatching.element).invoke();
                        oAuthCallbackServer = MCPOAuthController.this.callbackServer;
                        if (oAuthCallbackServer != null) {
                            oAuthCallbackServer.stop();
                        }
                        MCPOAuthController.this.callbackServer = null;
                        if (callback == null) {
                            AppLogger.INSTANCE.error(MCPOAuthController.TAG, "[Authorize] '" + this.$server + "' no answer from the sign-in page in " + (MCPOAuthController.this.callbackTimeoutMs / ((long) 1000)) + "s");
                            return Result.TimedOut.INSTANCE;
                        }
                        if (Intrinsics.areEqual(callback, Callback.Cancelled.INSTANCE)) {
                            return Result.Cancelled.INSTANCE;
                        }
                        if (callback instanceof Callback.Code) {
                            throw new NoWhenBranchMatchedException();
                        }
                        answer = (Callback.Code) callback;
                        if (answer.getState() == null && !Intrinsics.areEqual(answer.getState(), this.$pkce.getState())) {
                            AppLogger.INSTANCE.warning(MCPOAuthController.TAG, "[Authorize] '" + this.$server + "' state mismatch");
                            return new Result.Failed("State mismatch in the OAuth callback.");
                        }
                        AppLogger appLogger = AppLogger.INSTANCE;
                        String str2 = this.$server;
                        str = this.$expectedIssuer;
                        if (str == null) {
                            str = "-";
                        }
                        appLogger.info(MCPOAuthController.TAG, "[Authorize] '" + str2 + "' answered (issuer=" + str + ")");
                        this.$onExchange.invoke();
                        function1 = MCPOAuthController.this.awaitForeground;
                        this.L$0 = answer;
                        this.label = 2;
                        if (function1.invoke(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        answer2 = answer;
                        return MCPOAuthController.this.exchangeCode(this.$server, this.$oauth, this.$redirect, this.$resource, answer2.getCode(), this.$pkce.getVerifier());
                    case 1:
                        $result2 = $result;
                        stopWatching = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure($result2);
                        objWithTimeoutOrNull = $result2;
                        callback = (Callback) objWithTimeoutOrNull;
                        ((Function0) stopWatching.element).invoke();
                        oAuthCallbackServer = MCPOAuthController.this.callbackServer;
                        if (oAuthCallbackServer != null) {
                            oAuthCallbackServer.stop();
                        }
                        MCPOAuthController.this.callbackServer = null;
                        if (callback == null) {
                            AppLogger.INSTANCE.error(MCPOAuthController.TAG, "[Authorize] '" + this.$server + "' no answer from the sign-in page in " + (MCPOAuthController.this.callbackTimeoutMs / ((long) 1000)) + "s");
                            return Result.TimedOut.INSTANCE;
                        }
                        if (Intrinsics.areEqual(callback, Callback.Cancelled.INSTANCE)) {
                            return Result.Cancelled.INSTANCE;
                        }
                        if (callback instanceof Callback.Code) {
                            throw new NoWhenBranchMatchedException();
                        }
                        answer = (Callback.Code) callback;
                        if (answer.getState() == null) {
                            break;
                        }
                        AppLogger appLogger2 = AppLogger.INSTANCE;
                        String str3 = this.$server;
                        str = this.$expectedIssuer;
                        if (str == null) {
                            str = "-";
                        }
                        appLogger2.info(MCPOAuthController.TAG, "[Authorize] '" + str3 + "' answered (issuer=" + str + ")");
                        this.$onExchange.invoke();
                        function1 = MCPOAuthController.this.awaitForeground;
                        this.L$0 = answer;
                        this.label = 2;
                        if (function1.invoke(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        answer2 = answer;
                        return MCPOAuthController.this.exchangeCode(this.$server, this.$oauth, this.$redirect, this.$resource, answer2.getCode(), this.$pkce.getVerifier());
                    case 2:
                        answer2 = (Callback.Code) this.L$0;
                        ResultKt.throwOnFailure($result);
                        return MCPOAuthController.this.exchangeCode(this.$server, this.$oauth, this.$redirect, this.$resource, answer2.getCode(), this.$pkce.getVerifier());
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (OAuthCallbackException e) {
                AppLogger.INSTANCE.warning(MCPOAuthController.TAG, "[Authorize] '" + this.$server + "' callback error: " + e.getCallbackError().getError());
                String error = e.getCallbackError().getError();
                switch (error.hashCode()) {
                    case -632018157:
                        if (!error.equals("invalid_client")) {
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getCallbackError().getError();
                            }
                            failed = new Result.Failed(message);
                        } else {
                            failed = Result.ClientRejected.INSTANCE;
                        }
                        break;
                    case -444618026:
                        if (!error.equals("access_denied")) {
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getCallbackError().getError();
                            }
                            failed = new Result.Failed(message);
                        } else {
                            failed = Result.Denied.INSTANCE;
                        }
                        break;
                    case 1330404726:
                        if (!error.equals("unauthorized_client")) {
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getCallbackError().getError();
                            }
                            failed = new Result.Failed(message);
                        } else {
                            failed = Result.ClientRejected.INSTANCE;
                        }
                        break;
                    default:
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getCallbackError().getError();
                        }
                        failed = new Result.Failed(message);
                        break;
                }
                return failed;
            } finally {
                ((Function0) stopWatching.element).invoke();
                OAuthCallbackServer oAuthCallbackServer3 = MCPOAuthController.this.callbackServer;
                if (oAuthCallbackServer3 != null) {
                    oAuthCallbackServer3.stop();
                }
                MCPOAuthController.this.callbackServer = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result exchangeCode(String server, MCPOAuthConfig oauth, String redirect, String resource, String code, String verifier) throws JSONException {
        Throwable th;
        String strString;
        Object objM13175constructorimpl;
        String str;
        String strOptString;
        String body = INSTANCE.buildTokenExchangeBody$app_githubDebug(code, redirect, oauth.getClientId(), verifier, this.secrets.clientSecret(server), resource);
        Request request = new Request.Builder().url(oauth.getTokenEndpoint()).post(RequestBody.INSTANCE.create(body, FORM)).build();
        try {
            Response responseExecute = this.http.newCall(request).execute();
            try {
                Response it = responseExecute;
                Integer numValueOf = Integer.valueOf(it.code());
                ResponseBody responseBodyBody = it.body();
                if (responseBodyBody != null) {
                    try {
                        strString = responseBodyBody.string();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            try {
                                CloseableKt.closeFinally(responseExecute, th);
                                throw th3;
                            } catch (Throwable th4) {
                                t = th4;
                                AppLogger.INSTANCE.error(TAG, "[Authorize] '" + server + "' token exchange failed: " + t.getMessage());
                                return new Result.Failed("Token exchange failed: " + t.getMessage());
                            }
                        }
                    }
                } else {
                    strString = null;
                }
                if (strString == null) {
                    strString = "";
                }
                Pair pair = TuplesKt.to(numValueOf, strString);
                CloseableKt.closeFinally(responseExecute, null);
                int status = ((Number) pair.component1()).intValue();
                String text = (String) pair.component2();
                if (status >= 400) {
                    MCPOAuthSignInLogic.TokenFailure failure = MCPOAuthSignInLogic.INSTANCE.tokenFailure(text, status);
                    if (Intrinsics.areEqual(failure, MCPOAuthSignInLogic.TokenFailure.ClientRejected.INSTANCE)) {
                        AppLogger.INSTANCE.error(TAG, "[Authorize] '" + server + "' token exchange HTTP " + status + ": the client was rejected");
                        return Result.ClientRejected.INSTANCE;
                    }
                    if (Intrinsics.areEqual(failure, MCPOAuthSignInLogic.TokenFailure.GrantRejected.INSTANCE)) {
                        AppLogger.INSTANCE.error(TAG, "[Authorize] '" + server + "' token exchange HTTP " + status + ": invalid_grant - tokens cleared");
                        signOut(server);
                        return Result.GrantRejected.INSTANCE;
                    }
                    if (!(failure instanceof MCPOAuthSignInLogic.TokenFailure.Other)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AppLogger.INSTANCE.error(TAG, "[Authorize] '" + server + "' token exchange HTTP " + status);
                    return new Result.Failed("Token exchange failed: " + ((MCPOAuthSignInLogic.TokenFailure.Other) failure).getDetail());
                }
                try {
                    kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                    MCPOAuthController mCPOAuthController = this;
                    objM13175constructorimpl = kotlin.Result.m13175constructorimpl(new JSONObject(text));
                } catch (Throwable th5) {
                    kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                    objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th5));
                }
                if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                JSONObject json = (JSONObject) objM13175constructorimpl;
                String access = json != null ? json.optString("access_token", "") : null;
                if (access == null) {
                    access = "";
                }
                if (access.length() == 0) {
                    return new Result.Failed("Token endpoint returned no access_token.");
                }
                long jCurrentTimeMillis = 0;
                long expiresIn = json != null ? json.optLong("expires_in", 0L) : 0L;
                if (json == null || (strOptString = json.optString("refresh_token", "")) == null) {
                    str = null;
                } else {
                    String str2 = strOptString;
                    if (StringsKt.isBlank(str2)) {
                        str2 = null;
                    }
                    str = str2;
                }
                if (expiresIn > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() + (((long) 1000) * expiresIn);
                }
                MCPOAuthStore.StoredTokens stored = new MCPOAuthStore.StoredTokens(access, str, jCurrentTimeMillis);
                this.secrets.setTokens(server, stored);
                String it2 = materializeBridge(server, oauth, resource, stored);
                if (it2 != null) {
                    return new Result.Failed(it2);
                }
                AppLogger.INSTANCE.info(TAG, "[Authorize] '" + server + "' OK (hasRefresh=" + (stored.getRefreshToken() != null) + ", expiresIn=" + expiresIn + "s)");
                return Result.Success.INSTANCE;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            t = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0129  */
    /* JADX WARN: Code duplicated, block: B:47:0x0146  */
    /* JADX WARN: Code duplicated, block: B:49:0x014a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0129 -> B:43:0x0135). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object signIn(java.lang.String r24, java.lang.String r25, kotlin.jvm.functions.Function1<? super com.openminis.app.mcp.oauth.MCPOAuthConfig, kotlin.Unit> r26, kotlin.jvm.functions.Function1<? super com.openminis.app.mcp.oauth.MCPOAuthController.SignInPhase, kotlin.Unit> r27, kotlin.coroutines.Continuation<? super com.openminis.app.mcp.oauth.MCPOAuthController.SignInOutcome> r28) {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mcp.oauth.MCPOAuthController.signIn(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit signIn$lambda$9(Function1 $progress) {
        $progress.invoke(SignInPhase.FINISHING);
        return Unit.INSTANCE;
    }

    public final void resetSignIn(String server, String clientId) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        purge(server);
        int forgotten = this.discovery.forgetClient(clientId);
        AppLogger.INSTANCE.info(TAG, "[SignIn] reset for '" + server + "' (registrations forgotten: " + forgotten + ")");
    }

    public final void signOut(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        this.secrets.signOut(server);
        File fileBridgeFile = bridgeFile(server);
        if (fileBridgeFile != null) {
            fileBridgeFile.delete();
        }
    }

    public final void purge(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        this.secrets.purge(server);
        File fileBridgeFile = bridgeFile(server);
        if (fileBridgeFile != null) {
            fileBridgeFile.delete();
        }
    }

    public final boolean isAuthorized(String server) {
        String accessToken;
        Intrinsics.checkNotNullParameter(server, "server");
        MCPOAuthStore.StoredTokens storedTokens = this.secrets.tokens(server);
        if (storedTokens == null || (accessToken = storedTokens.getAccessToken()) == null) {
            return false;
        }
        return accessToken.length() > 0;
    }

    /* JADX INFO: renamed from: com.openminis.app.mcp.oauth.MCPOAuthController$freshness$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Freshness;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mcp.oauth.MCPOAuthController$freshness$2", f = "MCPOAuthController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15942 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Freshness>, Object> {
        final /* synthetic */ MCPOAuthConfig $oauth;
        final /* synthetic */ String $server;
        final /* synthetic */ String $serverUrl;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15942(String str, String str2, MCPOAuthConfig mCPOAuthConfig, Continuation<? super C15942> continuation) {
            super(2, continuation);
            this.$server = str;
            this.$serverUrl = str2;
            this.$oauth = mCPOAuthConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15942 c15942 = MCPOAuthController.this.new C15942(this.$server, this.$serverUrl, this.$oauth, continuation);
            c15942.L$0 = obj;
            return c15942;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Freshness> continuation) {
            return ((C15942) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v58, types: [T, com.openminis.app.mcp.oauth.MCPOAuthStore$StoredTokens] */
        /* JADX WARN: Type inference failed for: r2v60, types: [java.lang.CharSequence] */
        /* JADX WARN: Type inference failed for: r2v63, types: [java.lang.CharSequence] */
        /* JADX WARN: Type inference failed for: r2v67, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v70, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v2, types: [T, com.openminis.app.mcp.oauth.MCPOAuthStore$StoredTokens] */
        /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            String strOptString;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef stored = new Ref.ObjectRef();
                    ?? r4 = MCPOAuthController.this.secrets.tokens(this.$server);
                    if (r4 == 0) {
                        return Freshness.NEEDS_SIGN_IN;
                    }
                    stored.element = r4;
                    Ref.ObjectRef clientSecret = new Ref.ObjectRef();
                    clientSecret.element = MCPOAuthController.this.secrets.clientSecret(this.$server);
                    Ref.ObjectRef resource = new Ref.ObjectRef();
                    resource.element = McpPkce.INSTANCE.canonicalResourceUri(this.$serverUrl);
                    JSONObject b = MCPOAuthController.this.readBridge(this.$server);
                    String str = "access_token";
                    String str2 = "refresh_token";
                    if (b != null) {
                        String access = b.optString("access_token", "");
                        Intrinsics.checkNotNull(access);
                        if (access.length() > 0) {
                            MCPOAuthStore.StoredTokens storedTokens = (MCPOAuthStore.StoredTokens) stored.element;
                            String strOptString2 = b.optString("refresh_token", "");
                            if (strOptString2.length() == 0) {
                                strOptString2 = ((MCPOAuthStore.StoredTokens) stored.element).getRefreshToken();
                            }
                            stored.element = storedTokens.copy(access, strOptString2, b.has("expires_at") ? b.optLong("expires_at") * ((long) 1000) : ((MCPOAuthStore.StoredTokens) stored.element).getExpiresAtMs());
                            String strOptString3 = b.optString("client_secret", "");
                            if (strOptString3.length() == 0) {
                                strOptString3 = (String) clientSecret.element;
                            }
                            clientSecret.element = strOptString3;
                            String strOptString4 = b.optString("resource", "");
                            if (strOptString4.length() == 0) {
                                strOptString4 = (String) resource.element;
                            }
                            resource.element = strOptString4;
                        } else {
                            str = "access_token";
                            str2 = "refresh_token";
                        }
                    } else {
                        str = "access_token";
                        str2 = "refresh_token";
                    }
                    if (((MCPOAuthStore.StoredTokens) stored.element).getExpiresAtMs() <= 0 || System.currentTimeMillis() <= ((MCPOAuthStore.StoredTokens) stored.element).getExpiresAtMs() - ((long) 60000)) {
                        return Freshness.FRESH;
                    }
                    String refresh = ((MCPOAuthStore.StoredTokens) stored.element).getRefreshToken();
                    String str3 = refresh;
                    if ((str3 == null || str3.length() == 0) || StringsKt.isBlank(this.$oauth.getTokenEndpoint()) || StringsKt.isBlank(this.$oauth.getClientId())) {
                        AppLogger.INSTANCE.info(MCPOAuthController.TAG, "[Refresh] '" + this.$server + "' expired and has nothing to renew it with");
                        MCPOAuthController.this.signOut(this.$server);
                        return Freshness.NEEDS_SIGN_IN;
                    }
                    String str4 = str2;
                    LinkedHashMap form = MapsKt.linkedMapOf(TuplesKt.to("grant_type", str4), TuplesKt.to(str4, refresh), TuplesKt.to("client_id", this.$oauth.getClientId()));
                    CharSequence charSequence = (CharSequence) clientSecret.element;
                    if (!(charSequence == null || charSequence.length() == 0)) {
                        T t = clientSecret.element;
                        Intrinsics.checkNotNull(t);
                        form.put("client_secret", t);
                    }
                    CharSequence charSequence2 = (CharSequence) resource.element;
                    if (!(charSequence2 == null || charSequence2.length() == 0)) {
                        T t2 = resource.element;
                        Intrinsics.checkNotNull(t2);
                        form.put("resource", t2);
                    }
                    MCPOAuthConfig mCPOAuthConfig = this.$oauth;
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(new Request.Builder().url(mCPOAuthConfig.getTokenEndpoint()).post(RequestBody.INSTANCE.create(MCPOAuthController.INSTANCE.formBody(form), MCPOAuthController.FORM)).build());
                    } catch (Throwable th) {
                        kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    Request request = (Request) objM13175constructorimpl;
                    if (request == null) {
                        return Freshness.UNKNOWN;
                    }
                    try {
                        Response responseExecute = MCPOAuthController.this.http.newCall(request).execute();
                        try {
                            Response it = responseExecute;
                            Integer numBoxInt = Boxing.boxInt(it.code());
                            ResponseBody responseBodyBody = it.body();
                            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                            if (strString == null) {
                                strString = "";
                            }
                            Pair pair = TuplesKt.to(numBoxInt, strString);
                            CloseableKt.closeFinally(responseExecute, null);
                            int status = ((Number) pair.component1()).intValue();
                            String text = (String) pair.component2();
                            if (status >= 400) {
                                MCPOAuthSignInLogic.TokenFailure tokenFailure = MCPOAuthSignInLogic.INSTANCE.tokenFailure(text, status);
                                if (Intrinsics.areEqual(tokenFailure, MCPOAuthSignInLogic.TokenFailure.ClientRejected.INSTANCE) || Intrinsics.areEqual(tokenFailure, MCPOAuthSignInLogic.TokenFailure.GrantRejected.INSTANCE)) {
                                    AppLogger.INSTANCE.error(MCPOAuthController.TAG, "[Refresh] '" + this.$server + "' HTTP " + status + ": the sign-in is no longer accepted - signed out");
                                    MCPOAuthController.this.signOut(this.$server);
                                    return Freshness.NEEDS_SIGN_IN;
                                }
                                if (!(tokenFailure instanceof MCPOAuthSignInLogic.TokenFailure.Other)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                AppLogger.INSTANCE.error(MCPOAuthController.TAG, "[Refresh] '" + this.$server + "' HTTP " + status);
                                return Freshness.UNKNOWN;
                            }
                            try {
                                kotlin.Result.Companion companion3 = kotlin.Result.INSTANCE;
                                objM13175constructorimpl2 = kotlin.Result.m13175constructorimpl(new JSONObject(text));
                                break;
                            } catch (Throwable th2) {
                                kotlin.Result.Companion companion4 = kotlin.Result.INSTANCE;
                                objM13175constructorimpl2 = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                objM13175constructorimpl2 = null;
                            }
                            JSONObject obj2 = (JSONObject) objM13175constructorimpl2;
                            String access2 = obj2 != null ? obj2.optString(str, "") : null;
                            if (access2 == null) {
                                access2 = "";
                            }
                            if (access2.length() == 0) {
                                AppLogger.INSTANCE.error(MCPOAuthController.TAG, "[Refresh] '" + this.$server + "' answered without an access_token");
                                return Freshness.UNKNOWN;
                            }
                            long expiresIn = obj2 != null ? obj2.optLong("expires_in", 0L) : 0L;
                            if (obj2 != null && (strOptString = obj2.optString(str4, "")) != null) {
                                String str5 = strOptString;
                                if (str5.length() == 0) {
                                    str5 = null;
                                }
                                String str6 = str5;
                                if (str6 != null) {
                                    refresh = str6;
                                }
                            }
                            MCPOAuthStore.StoredTokens renewed = new MCPOAuthStore.StoredTokens(access2, refresh, expiresIn > 0 ? System.currentTimeMillis() + (((long) 1000) * expiresIn) : 0L);
                            MCPOAuthController.this.secrets.setTokens(this.$server, renewed);
                            String it2 = MCPOAuthController.this.materializeBridge(this.$server, this.$oauth, (String) resource.element, renewed);
                            if (it2 != null) {
                                AppLogger.INSTANCE.error(MCPOAuthController.TAG, "[Refresh] '" + this.$server + "' renewed but the sandbox copy failed: " + it2);
                            }
                            AppLogger.INSTANCE.info(MCPOAuthController.TAG, "[Refresh] '" + this.$server + "' renewed (expiresIn=" + expiresIn + "s)");
                            return Freshness.RENEWED;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(responseExecute, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        AppLogger.INSTANCE.info(MCPOAuthController.TAG, "[Refresh] '" + this.$server + "' could not reach the token endpoint");
                        return Freshness.UNKNOWN;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object freshness(String server, MCPOAuthConfig oauth, String serverUrl, Continuation<? super Freshness> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15942(server, serverUrl, oauth, null), continuation);
    }

    public final void refreshBridgeIfAuthorized(String server, MCPOAuthConfig oauth, String serverUrl) {
        String it;
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(oauth, "oauth");
        MCPOAuthStore.StoredTokens t = this.secrets.tokens(server);
        if (t != null && (it = materializeBridge(server, oauth, McpPkce.INSTANCE.canonicalResourceUri(serverUrl), t)) != null) {
            AppLogger.INSTANCE.error(TAG, "[Bridge] refresh for '" + server + "' failed: " + it);
        }
    }

    public final File bridgeFile(String server) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(server, "server");
        if (!INSTANCE.isBridgeSafeName(server)) {
            return null;
        }
        File file = new File(this.bridgeDir, server + ".json");
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            MCPOAuthController $this$bridgeFile_u24lambda_u2411 = this;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(Boolean.valueOf(Intrinsics.areEqual(file.getCanonicalFile().getParentFile(), $this$bridgeFile_u24lambda_u2411.bridgeDir.getCanonicalFile())));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        boolean inDir = ((Boolean) objM13175constructorimpl).booleanValue();
        if (inDir) {
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject readBridge(String server) {
        Object objM13175constructorimpl;
        File f = bridgeFile(server);
        if (f == null) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            MCPOAuthController mCPOAuthController = this;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(new JSONObject(FilesKt.readText$default(f, null, 1, null)));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (JSONObject) (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String materializeBridge(String server, MCPOAuthConfig oauth, String resource, MCPOAuthStore.StoredTokens tokens) throws JSONException {
        JSONObject $this$materializeBridge_u24lambda_u2418 = new JSONObject();
        $this$materializeBridge_u24lambda_u2418.put("access_token", tokens.getAccessToken());
        long j = 1000;
        $this$materializeBridge_u24lambda_u2418.put("expires_at", tokens.getExpiresAtMs() / j);
        $this$materializeBridge_u24lambda_u2418.put("token_endpoint", oauth.getTokenEndpoint());
        $this$materializeBridge_u24lambda_u2418.put("client_id", oauth.getClientId());
        String it = tokens.getRefreshToken();
        if (it != null) {
            $this$materializeBridge_u24lambda_u2418.put("refresh_token", it);
        }
        String it2 = this.secrets.clientSecret(server);
        if (it2 != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                $this$materializeBridge_u24lambda_u2418.put("client_secret", it2);
            }
        }
        if (resource != null) {
            $this$materializeBridge_u24lambda_u2418.put("resource", resource);
        }
        File fileBridgeFile = bridgeFile(server);
        if (fileBridgeFile == null) {
            AppLogger.INSTANCE.error(TAG, "[Bridge] refused server name '" + server + "': not a file name in the bridge directory");
            return "This server's name can't be used for sign-in. Rename it without '/' and try again.";
        }
        try {
            File parentFile = fileBridgeFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File tmp = new File(fileBridgeFile.getParentFile(), fileBridgeFile.getName() + ".tmp");
            String string = $this$materializeBridge_u24lambda_u2418.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(tmp, string, null, 2, null);
            tmp.setReadable(false, false);
            tmp.setReadable(true, true);
            tmp.setWritable(false, false);
            tmp.setWritable(true, true);
            if (!tmp.renameTo(fileBridgeFile)) {
                fileBridgeFile.delete();
                if (!tmp.renameTo(fileBridgeFile)) {
                    throw new IOException("could not move " + tmp.getName() + " into place");
                }
            }
            JSONObject bridge = readBridge(server);
            String readBack = bridge != null ? bridge.optString("access_token", "") : null;
            if (Intrinsics.areEqual(readBack, tokens.getAccessToken())) {
                AppLogger.INSTANCE.info(TAG, "[Bridge] materialized + verified for '" + server + "' (expiresAt=" + (tokens.getExpiresAtMs() / j) + ")");
                return null;
            }
            AppLogger.INSTANCE.error(TAG, "[Bridge] verify failed for '" + server + "' at " + fileBridgeFile.getPath());
            return "The saved authorization could not be verified.";
        } catch (Exception e) {
            AppLogger.INSTANCE.error(TAG, "[Bridge] write failed for '" + server + "': " + e.getMessage());
            return "Could not save the authorization for the sandbox to read. (" + e.getMessage() + ")";
        }
    }

    private final String redirectUri(MCPOAuthConfig oauth) {
        String it;
        String redirectUri = oauth.getRedirectUri();
        if (redirectUri != null && (it = StringsKt.trim((CharSequence) redirectUri).toString()) != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                return it;
            }
        }
        return DEFAULT_REDIRECT_URI;
    }

    /* JADX INFO: compiled from: MCPOAuthController.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJA\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b#J\u001c\u0010$\u001a\u00020\u00052\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010'\u001a\u00020(X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthController$Companion;", "", "<init>", "()V", "TAG", "", "DISMISSAL_GRACE_MS", "", "watchForReturnWithoutCallback", "Lkotlin/Function0;", "", "onDismissed", "FORM", "Lokhttp3/MediaType;", "CALLBACK_TIMEOUT_MS", "defaultHttp", "Lokhttp3/OkHttpClient;", "getDefaultHttp", "()Lokhttp3/OkHttpClient;", "defaultHttp$delegate", "Lkotlin/Lazy;", "isBridgeSafeName", "", "server", "defaultBridgeDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "buildTokenExchangeBody", "code", "redirect", "clientId", "verifier", "clientSecret", "resource", "buildTokenExchangeBody$app_githubDebug", "formBody", "form", "", "LOOPBACK_PORT", "", "DEFAULT_REDIRECT_URI", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Function0<Unit> watchForReturnWithoutCallback(Function0<Unit> onDismissed) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(onDismissed, "onDismissed");
            final Handler main = new Handler(Looper.getMainLooper());
            final MCPOAuthController$Companion$watchForReturnWithoutCallback$observer$1 observer = new MCPOAuthController$Companion$watchForReturnWithoutCallback$observer$1(main, onDismissed);
            try {
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ProcessLifecycleOwner.INSTANCE.get().getLifecycle());
            } catch (Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.INSTANCE;
                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            final Lifecycle lifecycle = (Lifecycle) objM13175constructorimpl;
            if (lifecycle == null) {
                return new Function0() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            main.post(new Runnable() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$Companion$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MCPOAuthController.Companion.watchForReturnWithoutCallback$lambda$2(lifecycle, observer);
                }
            });
            return new Function0() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MCPOAuthController.Companion.watchForReturnWithoutCallback$lambda$4(main, lifecycle, observer);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void watchForReturnWithoutCallback$lambda$2(Lifecycle $lifecycle, MCPOAuthController$Companion$watchForReturnWithoutCallback$observer$1 $observer) {
            $lifecycle.addObserver($observer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit watchForReturnWithoutCallback$lambda$4(Handler $main, final Lifecycle $lifecycle, final MCPOAuthController$Companion$watchForReturnWithoutCallback$observer$1 $observer) {
            $main.post(new Runnable() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$Companion$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MCPOAuthController.Companion.watchForReturnWithoutCallback$lambda$4$lambda$3($lifecycle, $observer);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void watchForReturnWithoutCallback$lambda$4$lambda$3(Lifecycle $lifecycle, MCPOAuthController$Companion$watchForReturnWithoutCallback$observer$1 $observer) {
            $lifecycle.removeObserver($observer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OkHttpClient getDefaultHttp() {
            return (OkHttpClient) MCPOAuthController.defaultHttp$delegate.getValue();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0049  */
        /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
        public final boolean isBridgeSafeName(String server) {
            boolean z;
            Intrinsics.checkNotNullParameter(server, "server");
            if (StringsKt.isBlank(server) || Intrinsics.areEqual(server, ".") || Intrinsics.areEqual(server, "..")) {
                return false;
            }
            String $this$none$iv = server;
            for (int i = 0; i < $this$none$iv.length(); i++) {
                char element$iv = $this$none$iv.charAt(i);
                char it = (element$iv == '/' || element$iv == '\\' || element$iv == 0) ? (char) 1 : (char) 0;
                if (it != 0) {
                    z = false;
                    if (z) {
                        return true;
                    }
                    return false;
                }
            }
            z = true;
            if (z) {
                return true;
            }
            return false;
        }

        public final File defaultBridgeDir(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new File(context.getFilesDir(), "minis-global/mcp-servers/oauth");
        }

        public final String buildTokenExchangeBody$app_githubDebug(String code, String redirect, String clientId, String verifier, String clientSecret, String resource) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(redirect, "redirect");
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(verifier, "verifier");
            LinkedHashMap form = MapsKt.linkedMapOf(TuplesKt.to("grant_type", "authorization_code"), TuplesKt.to("code", code), TuplesKt.to("redirect_uri", redirect), TuplesKt.to("client_id", clientId), TuplesKt.to("code_verifier", verifier));
            String str = clientSecret;
            if (!(str == null || str.length() == 0)) {
                form.put("client_secret", clientSecret);
            }
            String str2 = resource;
            if (!(str2 == null || str2.length() == 0)) {
                form.put("resource", resource);
            }
            return formBody(form);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String formBody(Map<String, String> form) {
            return CollectionsKt.joinToString$default(form.entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MCPOAuthController.Companion.formBody$lambda$6((Map.Entry) obj);
                }
            }, 30, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence formBody$lambda$6(Map.Entry entry) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            String k = (String) entry.getKey();
            String v = (String) entry.getValue();
            return k + "=" + URLEncoder.encode(v, ACRAConstants.UTF8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient defaultHttp_delegate$lambda$21() {
        return new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).build();
    }
}

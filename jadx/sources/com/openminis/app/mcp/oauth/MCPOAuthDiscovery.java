package com.openminis.app.mcp.oauth;

import com.omegabot.core.OmegaControl;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkScope;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPOAuthDiscovery.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 .2\u00020\u0001:\u0003,-.B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0010J(\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0010H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u0018\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0010H\u0002J\b\u0010+\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery;", "", "secrets", "Lcom/openminis/app/mcp/oauth/McpOAuthSecrets;", "cache", "Lcom/openminis/app/mcp/oauth/McpDcrCache;", "http", "Lokhttp3/OkHttpClient;", "now", "Lkotlin/Function0;", "", "<init>", "(Lcom/openminis/app/mcp/oauth/McpOAuthSecrets;Lcom/openminis/app/mcp/oauth/McpDcrCache;Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function0;)V", "cachedClient", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$ClientRecord;", "issuer", "", "defaultRedirectUri", "cacheClient", "", "record", "forgetClientId", "forgetClient", "", "clientId", "discover", "Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery$Outcome;", "serverUrl", "redirectUri", "forceRegister", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeForResourceMetadata", "mcpUrl", "fetchAsMetadata", "Lorg/json/JSONObject;", "asBase", "register", "Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery$Registration;", "endpoint", "getJson", "url", "label", "routedHttp", "Outcome", "Registration", "Companion", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class MCPOAuthDiscovery {
    private static final String PROBE_BODY = "{\"jsonrpc\":\"2.0\",\"id\":1,\"method\":\"initialize\",\"params\":{}}";
    private static final String TAG = "MCPOAuthDCR";
    private final McpDcrCache cache;
    private final OkHttpClient http;
    private final Function0<Double> now;
    private final McpOAuthSecrets secrets;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final MediaType JSON = MediaType.Companion.get("application/json");
    private static final Lazy<OkHttpClient> defaultClient$delegate = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mcp.oauth.MCPOAuthDiscovery$$ExternalSyntheticLambda1
        public final Object invoke() {
            return MCPOAuthDiscovery.defaultClient_delegate$lambda$19();
        }
    });

    public MCPOAuthDiscovery(McpOAuthSecrets secrets, McpDcrCache cache, OkHttpClient http, Function0<Double> function0) {
        Intrinsics.checkNotNullParameter(secrets, "secrets");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(function0, "now");
        this.secrets = secrets;
        this.cache = cache;
        this.http = http;
        this.now = function0;
    }

    public /* synthetic */ MCPOAuthDiscovery(McpOAuthSecrets mcpOAuthSecrets, McpDcrCache mcpDcrCache, OkHttpClient okHttpClient, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mcpOAuthSecrets, mcpDcrCache, (i & 4) != 0 ? INSTANCE.getDefaultClient() : okHttpClient, (i & 8) != 0 ? new Function0() { // from class: com.openminis.app.mcp.oauth.MCPOAuthDiscovery$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Double.valueOf(MCPOAuthDiscovery._init_$lambda$0());
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$0() {
        return System.currentTimeMillis() / 1000.0d;
    }

    /* JADX INFO: compiled from: MCPOAuthDiscovery.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery$Outcome;", "", "config", "Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "issuer", "", "reusedCachedClient", "", "clientSecret", "<init>", "(Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;Ljava/lang/String;ZLjava/lang/String;)V", "getConfig", "()Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "getIssuer", "()Ljava/lang/String;", "getReusedCachedClient", "()Z", "getClientSecret", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class Outcome {
        public static final int $stable = 0;
        private final String clientSecret;
        private final MCPOAuthConfig config;
        private final String issuer;
        private final boolean reusedCachedClient;

        public static /* synthetic */ Outcome copy$default(Outcome outcome, MCPOAuthConfig mCPOAuthConfig, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                mCPOAuthConfig = outcome.config;
            }
            if ((i & 2) != 0) {
                str = outcome.issuer;
            }
            if ((i & 4) != 0) {
                z = outcome.reusedCachedClient;
            }
            if ((i & 8) != 0) {
                str2 = outcome.clientSecret;
            }
            return outcome.copy(mCPOAuthConfig, str, z, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MCPOAuthConfig getConfig() {
            return this.config;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIssuer() {
            return this.issuer;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getReusedCachedClient() {
            return this.reusedCachedClient;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getClientSecret() {
            return this.clientSecret;
        }

        public final Outcome copy(MCPOAuthConfig config, String issuer, boolean reusedCachedClient, String clientSecret) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(issuer, "issuer");
            return new Outcome(config, issuer, reusedCachedClient, clientSecret);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Outcome)) {
                return false;
            }
            Outcome outcome = (Outcome) other;
            return Intrinsics.areEqual(this.config, outcome.config) && Intrinsics.areEqual(this.issuer, outcome.issuer) && this.reusedCachedClient == outcome.reusedCachedClient && Intrinsics.areEqual(this.clientSecret, outcome.clientSecret);
        }

        public int hashCode() {
            return (((((this.config.hashCode() * 31) + this.issuer.hashCode()) * 31) + Boolean.hashCode(this.reusedCachedClient)) * 31) + (this.clientSecret == null ? 0 : this.clientSecret.hashCode());
        }

        public String toString() {
            return "Outcome(config=" + this.config + ", issuer=" + this.issuer + ", reusedCachedClient=" + this.reusedCachedClient + ", clientSecret=" + this.clientSecret + ")";
        }

        public Outcome(MCPOAuthConfig config, String issuer, boolean reusedCachedClient, String clientSecret) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(issuer, "issuer");
            this.config = config;
            this.issuer = issuer;
            this.reusedCachedClient = reusedCachedClient;
            this.clientSecret = clientSecret;
        }

        public final MCPOAuthConfig getConfig() {
            return this.config;
        }

        public final String getIssuer() {
            return this.issuer;
        }

        public final boolean getReusedCachedClient() {
            return this.reusedCachedClient;
        }

        public final String getClientSecret() {
            return this.clientSecret;
        }
    }

    public final MCPOAuthSignInLogic.ClientRecord cachedClient(String issuer, String defaultRedirectUri) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(defaultRedirectUri, "defaultRedirectUri");
        return MCPOAuthSignInLogic.INSTANCE.record(issuer, this.cache.v2(), this.cache.v1(), defaultRedirectUri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheClient(MCPOAuthSignInLogic.ClientRecord record, String issuer) throws JSONException {
        JSONObject map = this.cache.v2();
        if (map == null) {
            map = new JSONObject();
        }
        map.put(issuer, record.toJson());
        this.cache.setV2(map);
    }

    public final void forgetClientId(String issuer) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        JSONObject it = this.cache.v2();
        if (it != null) {
            if (!it.has(issuer)) {
                it = null;
            }
            if (it != null) {
                it.remove(issuer);
                this.cache.setV2(it);
            }
        }
        JSONObject it2 = this.cache.v1();
        if (it2 != null) {
            if (!it2.has(issuer)) {
                it2 = null;
            }
            if (it2 != null) {
                it2.remove(issuer);
                this.cache.setV1(it2);
            }
        }
        this.secrets.setRegistrationSecret(issuer, null);
        AppLogger.INSTANCE.info(TAG, "[DCR] dropped cached client for issuer=" + issuer);
    }

    public final int forgetClient(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        List<String> listIssuers = MCPOAuthSignInLogic.INSTANCE.issuers(clientId, this.cache.v2(), this.cache.v1());
        List<String> $this$forEach$iv = listIssuers;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            forgetClientId(it);
        }
        return listIssuers.size();
    }

    /* JADX INFO: renamed from: com.openminis.app.mcp.oauth.MCPOAuthDiscovery$discover$2, reason: invalid class name */
    /* JADX INFO: compiled from: MCPOAuthDiscovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery$Outcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mcp.oauth.MCPOAuthDiscovery$discover$2", f = "MCPOAuthDiscovery.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Outcome>, Object> {
        final /* synthetic */ boolean $forceRegister;
        final /* synthetic */ String $redirectUri;
        final /* synthetic */ String $serverUrl;
        int label;
        final /* synthetic */ MCPOAuthDiscovery this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, MCPOAuthDiscovery mCPOAuthDiscovery, String str2, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$serverUrl = str;
            this.this$0 = mCPOAuthDiscovery;
            this.$redirectUri = str2;
            this.$forceRegister = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$serverUrl, this.this$0, this.$redirectUri, this.$forceRegister, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Outcome> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:129:0x037a  */
        public final Object invokeSuspend(Object obj) throws JSONException, McpDiscoveryException, NoWhenBranchMatchedException {
            boolean reused;
            String clientId;
            String clientId2;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    HttpUrl mcpUrl = HttpUrl.Companion.parse(StringsKt.trim(this.$serverUrl).toString());
                    if (mcpUrl == null) {
                        throw new McpDiscoveryException(McpDiscoveryException.Kind.BAD_SERVER_URL, null, 0, 6, null);
                    }
                    AppLogger.INSTANCE.info(MCPOAuthDiscovery.TAG, "[DCR] probing " + mcpUrl);
                    String resourceMetaUrl = this.this$0.probeForResourceMetadata(mcpUrl.toString());
                    JSONObject resourceMeta = this.this$0.getJson(resourceMetaUrl, "protected-resource");
                    JSONArray servers = resourceMeta.optJSONArray("authorization_servers");
                    String asBase = servers != null ? servers.optString(0, "") : null;
                    if (asBase == null) {
                        asBase = "";
                    }
                    boolean z2 = true;
                    if (asBase.length() == 0) {
                        throw new McpDiscoveryException(McpDiscoveryException.Kind.NO_AUTHORIZATION_SERVER, null, 0, 6, null);
                    }
                    if ((servers != null ? servers.length() : 0) > 1) {
                        AppLogger.INSTANCE.info(MCPOAuthDiscovery.TAG, "[DCR] " + (servers != null ? Boxing.boxInt(servers.length()) : null) + " authorization servers offered - using the first: " + asBase);
                    }
                    JSONObject meta = this.this$0.fetchAsMetadata(asBase);
                    String strOptString = meta.optString("issuer", "");
                    if (!(strOptString.length() == 0)) {
                        asBase = strOptString;
                    }
                    String issuer = asBase;
                    String authEndpoint = meta.optString("authorization_endpoint", "");
                    String tokenEndpoint = meta.optString("token_endpoint", "");
                    Intrinsics.checkNotNull(authEndpoint);
                    if (!(authEndpoint.length() == 0)) {
                        Intrinsics.checkNotNull(tokenEndpoint);
                        if (!(tokenEndpoint.length() == 0)) {
                            JSONArray methods = meta.optJSONArray("code_challenge_methods_supported");
                            if (methods != null) {
                                Iterable $this$none$iv = RangesKt.until(0, methods.length());
                                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                                    IntIterator it = $this$none$iv.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            int element$iv = it.nextInt();
                                            if (Intrinsics.areEqual(methods.optString(element$iv), "S256")) {
                                                z2 = false;
                                            }
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                }
                                if (z2) {
                                    throw new McpDiscoveryException(McpDiscoveryException.Kind.NO_PKCE, null, 0, 6, null);
                                }
                            }
                            String registration = meta.optString("registration_endpoint", "");
                            Intrinsics.checkNotNull(registration);
                            if (registration.length() == 0) {
                                AppLogger.INSTANCE.info(MCPOAuthDiscovery.TAG, "[DCR] issuer=" + issuer + " advertises no registration_endpoint - manual fallback");
                                throw new McpDiscoveryException(McpDiscoveryException.Kind.DCR_UNSUPPORTED, issuer, 0, 4, null);
                            }
                            MCPOAuthDiscovery mCPOAuthDiscovery = this.this$0;
                            Intrinsics.checkNotNull(issuer);
                            MCPOAuthSignInLogic.ClientRecord cached = mCPOAuthDiscovery.cachedClient(issuer, this.$redirectUri);
                            MCPOAuthSignInLogic.Reuse.RegisterAgain decision = this.$forceRegister ? new MCPOAuthSignInLogic.Reuse.RegisterAgain("the authorization server rejected the cached client") : MCPOAuthSignInLogic.INSTANCE.reuse(cached, this.$redirectUri, ((Number) this.this$0.now.invoke()).doubleValue());
                            if (decision instanceof MCPOAuthSignInLogic.Reuse.Cached) {
                                AppLogger.INSTANCE.info(MCPOAuthDiscovery.TAG, "[DCR] reusing cached client for issuer=" + issuer);
                                String clientId3 = cached != null ? cached.getClientId() : null;
                                String clientId4 = clientId3 != null ? clientId3 : "";
                                clientId2 = this.this$0.secrets.registrationSecret(issuer);
                                reused = true;
                                if (cached != null) {
                                    MCPOAuthSignInLogic.ClientRecord.Companion companion = MCPOAuthSignInLogic.ClientRecord.INSTANCE;
                                    JSONObject jSONObjectV2 = this.this$0.cache.v2();
                                    if (companion.fromJson(jSONObjectV2 != null ? jSONObjectV2.opt(issuer) : null) == null) {
                                        this.this$0.cacheClient(cached, issuer);
                                        AppLogger.INSTANCE.info(MCPOAuthDiscovery.TAG, "[DCR] carried the v1 registration for issuer=" + issuer + " over to v2");
                                    }
                                }
                                clientId = clientId4;
                            } else {
                                if (!(decision instanceof MCPOAuthSignInLogic.Reuse.RegisterAgain)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (cached != null) {
                                    AppLogger.INSTANCE.info(MCPOAuthDiscovery.TAG, "[DCR] not reusing the cached client for issuer=" + issuer + ": " + ((MCPOAuthSignInLogic.Reuse.RegisterAgain) decision).getReason());
                                }
                                Registration made = this.this$0.register(registration, this.$redirectUri);
                                String clientId5 = made.getClientId();
                                String clientSecret = made.getClientSecret();
                                reused = false;
                                this.this$0.cacheClient(new MCPOAuthSignInLogic.ClientRecord(made.getClientId(), this.$redirectUri, ((Number) this.this$0.now.invoke()).doubleValue(), made.getSecretExpiresAt()), issuer);
                                this.this$0.secrets.setRegistrationSecret(issuer, made.getClientSecret());
                                AppLogger.INSTANCE.info(MCPOAuthDiscovery.TAG, "[DCR] registered new client for issuer=" + issuer + " (secret=" + (made.getClientSecret() != null) + ")");
                                clientId = clientId5;
                                clientId2 = clientSecret;
                            }
                            JSONArray arr = meta.optJSONArray("scopes_supported");
                            if (arr != null) {
                                z = false;
                                Iterable $this$forEach$iv$iv$iv = RangesKt.until(0, arr.length());
                                Collection destination$iv$iv = new ArrayList();
                                IntIterator it2 = $this$forEach$iv$iv$iv.iterator();
                                while (it2.hasNext()) {
                                    String strOptString2 = arr.optString(it2.nextInt());
                                    if ((strOptString2.length() == 0 ? 1 : 0) != 0) {
                                        strOptString2 = null;
                                    }
                                    String str = strOptString2;
                                    if (str != null) {
                                        destination$iv$iv.add(str);
                                    }
                                }
                                List it3 = (List) destination$iv$iv;
                                if (!(!it3.isEmpty())) {
                                    it3 = null;
                                }
                                String strJoinToString$default = it3 != null ? CollectionsKt.joinToString$default(it3, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
                                MCPOAuthConfig mCPOAuthConfig = new MCPOAuthConfig(MCPOAuthConfig.MODE_DYNAMIC, clientId, authEndpoint, tokenEndpoint, strJoinToString$default, this.$redirectUri);
                                if (reused) {
                                    z = true;
                                }
                                return new Outcome(mCPOAuthConfig, issuer, z, clientId2);
                            }
                            z = false;
                            MCPOAuthConfig mCPOAuthConfig2 = new MCPOAuthConfig(MCPOAuthConfig.MODE_DYNAMIC, clientId, authEndpoint, tokenEndpoint, strJoinToString$default, this.$redirectUri);
                            if (reused) {
                                z = true;
                            }
                            return new Outcome(mCPOAuthConfig2, issuer, z, clientId2);
                        }
                    }
                    throw new McpDiscoveryException(McpDiscoveryException.Kind.METADATA_INCOMPLETE, null, 0, 6, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ Object discover$default(MCPOAuthDiscovery mCPOAuthDiscovery, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return mCPOAuthDiscovery.discover(str, str2, z, continuation);
    }

    public final Object discover(String serverUrl, String redirectUri, boolean forceRegister, Continuation<? super Outcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(serverUrl, this, redirectUri, forceRegister, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String probeForResourceMetadata(String mcpUrl) throws McpDiscoveryException {
        Request req = new Request.Builder().url(mcpUrl).post(RequestBody.Companion.create(PROBE_BODY, JSON)).header("Accept", "application/json, text/event-stream").build();
        try {
            Response response = (Closeable) routedHttp().newCall(req).execute();
            try {
                Response it = response;
                Integer numValueOf = Integer.valueOf(it.code());
                String strHeader$default = Response.header$default(it, "WWW-Authenticate", (String) null, 2, (Object) null);
                if (strHeader$default == null) {
                    strHeader$default = "";
                }
                Pair pair = TuplesKt.to(numValueOf, strHeader$default);
                CloseableKt.closeFinally(response, (Throwable) null);
                int status = ((Number) pair.component1()).intValue();
                String header = (String) pair.component2();
                if (status != 401 && status != 403) {
                    throw new McpDiscoveryException(McpDiscoveryException.Kind.NOT_PROTECTED, null, 0, 6, null);
                }
                String it2 = INSTANCE.resourceMetadataUrl(header);
                if (it2 != null) {
                    return it2;
                }
                AppLogger.INSTANCE.info(TAG, "[DCR] " + status + " without a usable WWW-Authenticate - trying the well-known path");
                HttpUrl url = HttpUrl.Companion.parse(mcpUrl);
                if (url == null) {
                    throw new McpDiscoveryException(McpDiscoveryException.Kind.BAD_SERVER_URL, null, 0, 6, null);
                }
                return url.newBuilder().encodedPath("/.well-known/oauth-protected-resource").query((String) null).fragment((String) null).build().toString();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            McpDiscoveryException.Kind kind = McpDiscoveryException.Kind.NETWORK;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new McpDiscoveryException(kind, message, 0, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject fetchAsMetadata(String asBase) throws McpDiscoveryException {
        HttpUrl base = HttpUrl.Companion.parse(asBase);
        if (base == null) {
            throw new McpDiscoveryException(McpDiscoveryException.Kind.BAD_AUTHORIZATION_SERVER_URL, null, 0, 6, null);
        }
        String basePath = StringsKt.trimEnd(base.encodedPath(), new char[]{'/'});
        for (String suffix : CollectionsKt.listOf(new String[]{"/.well-known/oauth-authorization-server", "/.well-known/openid-configuration"})) {
            HttpUrl url = base.newBuilder().encodedPath(basePath + suffix).query((String) null).fragment((String) null).build();
            try {
                try {
                    return getJson(url.toString(), "as-metadata");
                } catch (McpDiscoveryException e) {
                    e = e;
                    AppLogger appLogger = AppLogger.INSTANCE;
                    McpDiscoveryException.Kind kind = e.getKind();
                    String detail = e.getDetail();
                    if (detail == null) {
                        detail = "";
                    }
                    appLogger.info(TAG, "[DCR] " + suffix + " did not resolve - " + kind + " " + detail);
                }
            } catch (McpDiscoveryException e2) {
                e = e2;
            }
        }
        throw new McpDiscoveryException(McpDiscoveryException.Kind.METADATA_UNREADABLE, null, 0, 6, null);
    }

    /* JADX INFO: compiled from: MCPOAuthDiscovery.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery$Registration;", "", "clientId", "", "clientSecret", "secretExpiresAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getClientId", "()Ljava/lang/String;", "getClientSecret", "getSecretExpiresAt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    private static final class Registration {
        private final String clientId;
        private final String clientSecret;
        private final Double secretExpiresAt;

        public Registration(String clientId, String clientSecret, Double secretExpiresAt) {
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            this.clientId = clientId;
            this.clientSecret = clientSecret;
            this.secretExpiresAt = secretExpiresAt;
        }

        public final String getClientId() {
            return this.clientId;
        }

        public final String getClientSecret() {
            return this.clientSecret;
        }

        public final Double getSecretExpiresAt() {
            return this.secretExpiresAt;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x0124  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Registration register(String endpoint, String redirectUri) throws JSONException, McpDiscoveryException {
        Object obj;
        String str;
        String strOptString;
        Object obj2;
        String strOptString2;
        String str2;
        String strOptString3;
        HttpUrl httpUrl = HttpUrl.Companion.parse(endpoint);
        if (httpUrl == null) {
            throw new McpDiscoveryException(McpDiscoveryException.Kind.BAD_REGISTRATION_ENDPOINT, null, 0, 6, null);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("redirect_uris", new JSONArray().put(redirectUri));
        jSONObject.put("client_name", "Omega");
        jSONObject.put("grant_types", new JSONArray().put("authorization_code").put("refresh_token"));
        jSONObject.put("response_types", new JSONArray().put("code"));
        jSONObject.put("token_endpoint_auth_method", "none");
        jSONObject.put("application_type", "native");
        Request.Builder builderUrl = new Request.Builder().url(httpUrl);
        RequestBody.Companion companion = RequestBody.Companion;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        try {
            Response response = (Closeable) routedHttp().newCall(builderUrl.post(companion.create(string, JSON)).header("Accept", "application/json").build()).execute();
            try {
                Response response2 = response;
                Integer numValueOf = Integer.valueOf(response2.code());
                ResponseBody responseBodyBody = response2.body();
                Double d = null;
                String str3 = null;
                str = null;
                String str4 = null;
                d = null;
                d = null;
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (strString == null) {
                    strString = "";
                }
                Pair pair = TuplesKt.to(numValueOf, strString);
                CloseableKt.closeFinally(response, (Throwable) null);
                int iIntValue = ((Number) pair.component1()).intValue();
                String str5 = (String) pair.component2();
                if ((200 <= iIntValue && iIntValue < 202) == true) {
                    try {
                        Result.Companion companion2 = Result.Companion;
                        MCPOAuthDiscovery mCPOAuthDiscovery = this;
                        obj = Result.constructor-impl(new JSONObject(str5));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) obj;
                    String strOptString4 = jSONObject2 != null ? jSONObject2.optString("client_id", "") : null;
                    if (strOptString4 == null) {
                        strOptString4 = "";
                    }
                    if ((strOptString4.length() == 0) == true) {
                        throw new McpDiscoveryException(McpDiscoveryException.Kind.REGISTRATION_UNREADABLE, null, 0, 6, null);
                    }
                    if (jSONObject2 == null || (strOptString = jSONObject2.optString("client_secret", "")) == null) {
                        str = null;
                    } else {
                        String str6 = strOptString;
                        if (str6.length() == 0) {
                            str6 = null;
                        }
                        str = str6;
                    }
                    if (jSONObject2 != null) {
                        JSONObject jSONObject3 = jSONObject2.has("client_secret_expires_at") ? jSONObject2 : null;
                        if (jSONObject3 != null) {
                            Double dValueOf = Double.valueOf(jSONObject3.optDouble("client_secret_expires_at"));
                            if (!Double.isNaN(dValueOf.doubleValue())) {
                                d = dValueOf;
                            }
                        }
                    }
                    return new Registration(strOptString4, str, d);
                }
                try {
                    Result.Companion companion4 = Result.Companion;
                    MCPOAuthDiscovery mCPOAuthDiscovery2 = this;
                    obj2 = Result.constructor-impl(new JSONObject(str5));
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                JSONObject jSONObject4 = (JSONObject) obj2;
                if (jSONObject4 != null && (strOptString3 = jSONObject4.optString("error_description", "")) != null) {
                    String str7 = strOptString3;
                    if ((str7.length() == 0) != false) {
                        str7 = null;
                    }
                    String str8 = str7;
                    if (str8 != null) {
                        str4 = str8;
                    } else if (jSONObject4 != null) {
                        str2 = strOptString2;
                        if (str2.length() == 0) {
                            str3 = str2;
                        }
                        str4 = str3;
                    }
                } else if (jSONObject4 != null && (strOptString2 = jSONObject4.optString("error", "")) != null) {
                    str2 = strOptString2;
                    if (str2.length() == 0) {
                        str3 = str2;
                    }
                    str4 = str3;
                }
                throw new McpDiscoveryException(McpDiscoveryException.Kind.REGISTRATION_REJECTED, str4, iIntValue);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(response, th3);
                    throw th4;
                }
            }
        } catch (Exception e) {
            McpDiscoveryException.Kind kind = McpDiscoveryException.Kind.NETWORK;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new McpDiscoveryException(kind, message, 0, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject getJson(String url, String label) throws McpDiscoveryException {
        Object obj;
        Request req = new Request.Builder().url(url).get().header("Accept", "application/json").build();
        try {
            Response response = (Closeable) routedHttp().newCall(req).execute();
            try {
                Response it = response;
                Integer numValueOf = Integer.valueOf(it.code());
                ResponseBody responseBodyBody = it.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (strString == null) {
                    strString = "";
                }
                Pair pair = TuplesKt.to(numValueOf, strString);
                CloseableKt.closeFinally(response, (Throwable) null);
                int status = ((Number) pair.component1()).intValue();
                String text = (String) pair.component2();
                boolean z = false;
                if (200 <= status && status < 300) {
                    z = true;
                }
                if (!z) {
                    throw new McpDiscoveryException(McpDiscoveryException.Kind.HTTP_STATUS, label, status);
                }
                try {
                    Result.Companion companion = Result.Companion;
                    MCPOAuthDiscovery mCPOAuthDiscovery = this;
                    obj = Result.constructor-impl(new JSONObject(text));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                JSONObject jSONObject = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
                if (jSONObject != null) {
                    return jSONObject;
                }
                throw new McpDiscoveryException(McpDiscoveryException.Kind.UNREADABLE, label, 0, 4, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(response, th2);
                    throw th3;
                }
            }
        } catch (Exception e) {
            McpDiscoveryException.Kind kind = McpDiscoveryException.Kind.NETWORK;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new McpDiscoveryException(kind, message, 0, 4, null);
        }
    }

    private final OkHttpClient routedHttp() {
        return NetworkHttp.INSTANCE.client(NetworkScope.MCP.getTag(), this.http);
    }

    /* JADX INFO: compiled from: MCPOAuthDiscovery.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthDiscovery$Companion;", "", "<init>", "()V", "TAG", "", "JSON", "Lokhttp3/MediaType;", "PROBE_BODY", "defaultClient", "Lokhttp3/OkHttpClient;", "getDefaultClient", "()Lokhttp3/OkHttpClient;", "defaultClient$delegate", "Lkotlin/Lazy;", "resourceMetadataUrl", "header", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OkHttpClient getDefaultClient() {
            return (OkHttpClient) MCPOAuthDiscovery.defaultClient$delegate.getValue();
        }

        public final String resourceMetadataUrl(String header) {
            String strSubstring;
            Intrinsics.checkNotNullParameter(header, "header");
            int at = StringsKt.indexOf$default(header, "resource_metadata", 0, true, 2, (Object) null);
            if (at < 0) {
                return null;
            }
            String strSubstring2 = header.substring(at + 17);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String rest = StringsKt.trimStart(strSubstring2, new char[]{' '});
            if (!StringsKt.startsWith$default(rest, "=", false, 2, (Object) null)) {
                return null;
            }
            String strSubstring3 = rest.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String rest2 = StringsKt.trimStart(strSubstring3, new char[]{' '});
            if (StringsKt.startsWith$default(rest2, "\"", false, 2, (Object) null)) {
                int end = StringsKt.indexOf$default(rest2, '\"', 1, false, 4, (Object) null);
                if (end < 0) {
                    return null;
                }
                strSubstring = rest2.substring(1, end);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                int index$iv = 0;
                int length = rest2.length();
                while (true) {
                    if (index$iv < length) {
                        char it = rest2.charAt(index$iv);
                        if (((it == ',' || it == ' ') ? (char) 0 : (char) 1) != 0) {
                            index$iv++;
                        } else {
                            strSubstring = rest2.substring(0, index$iv);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            break;
                        }
                    } else {
                        strSubstring = rest2;
                        break;
                    }
                }
            }
            String value = strSubstring;
            if (HttpUrl.Companion.parse(value) != null) {
                return value;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient defaultClient_delegate$lambda$19() {
        return new OkHttpClient.Builder().connectTimeout(20L, TimeUnit.SECONDS).readTimeout(20L, TimeUnit.SECONDS).callTimeout(30L, TimeUnit.SECONDS).build();
    }
}

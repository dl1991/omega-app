package com.openminis.app.auth;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkRuntime;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.util.EncryptedPrefsFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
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
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 [2\u00020\u0001:\u0001[B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&H\u0004J\u001c\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&2\u0006\u0010'\u001a\u00020\u001bH\u0004J\u0014\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&H\u0004J\b\u0010)\u001a\u00020\u0005H\u0004J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016J\b\u0010/\u001a\u00020\u0005H\u0016J\"\u00100\u001a\u0002012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020103H\u0086@¢\u0006\u0002\u00105J\u0016\u00106\u001a\u0002042\u0006\u00107\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00108J\u001c\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050:2\u0006\u00107\u001a\u00020\u0005H\u0014J\u000e\u0010;\u001a\u000204H\u0096@¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010<J\b\u0010>\u001a\u000204H\u0016J\u0006\u0010?\u001a\u000201J\u0006\u0010@\u001a\u000204J\u0010\u0010A\u001a\u0002012\u0006\u0010B\u001a\u00020\u0005H\u0004J\b\u0010C\u001a\u000201H\u0002J\u0010\u0010D\u001a\u0002012\u0006\u0010E\u001a\u00020FH\u0002J\n\u0010G\u001a\u0004\u0018\u00010FH\u0004J\u0018\u0010H\u001a\u0002012\u0006\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u0005H\u0004J\u0012\u0010K\u001a\u0004\u0018\u00010\u00052\u0006\u0010I\u001a\u00020\u0005H\u0004J\u000e\u0010L\u001a\u0002012\u0006\u0010M\u001a\u00020\u0005J\b\u0010N\u001a\u0004\u0018\u00010\u0005J\u0006\u0010O\u001a\u000201J\b\u0010P\u001a\u0004\u0018\u00010\u0005J\u000e\u0010Q\u001a\u0002012\u0006\u0010E\u001a\u00020\u0005J\u0010\u0010R\u001a\u00020F2\u0006\u0010S\u001a\u00020FH\u0002J\u0010\u0010T\u001a\u0004\u0018\u00010\u00052\u0006\u0010I\u001a\u00020\u0005J\u0016\u0010U\u001a\u0002012\u0006\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u0005J\b\u0010V\u001a\u00020WH\u0002J\u0016\u0010X\u001a\u0002012\u0006\u0010E\u001a\u00020FH\u0094@¢\u0006\u0002\u0010YJ\u0016\u0010Z\u001a\u0002012\u0006\u0010E\u001a\u00020FH\u0094@¢\u0006\u0002\u0010YR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0012\u0010\u0014\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0012\u0010\u0016\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0012\u0010 \u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0014\u0010\"\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u000bR\u0010\u0010$\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/openminis/app/auth/OAuthManager;", "", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getInstanceId", "()Ljava/lang/String;", "netTag", "getNetTag", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "authURL", "getAuthURL", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "redirectUri", "getRedirectUri", "codeVerifier", "generatePKCE", "Lkotlin/Pair;", "byteLength", "generateHexPKCE", "generateState", "generateAndSavePKCE", "generateAndSaveState", "currentState", "callbackServer", "Lcom/openminis/app/auth/OAuthCallbackServer;", "buildAuthorizationUrl", "startLogin", "", "onComplete", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeCode", "code", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildTokenParams", "", "refreshToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validAccessToken", "isAuthenticated", "logout", "needsReauth", "markNeedsReauth", "staleRefreshToken", "clearNeedsReauth", "saveTokens", "json", "Lorg/json/JSONObject;", "loadStoredTokens", "saveOAuthString", "key", "value", "loadOAuthString", "saveManualBearerToken", HelperHandoff.KEY_TOKEN, "loadManualBearerToken", "deleteManualBearerToken", "exportStoredTokensJson", "importStoredTokensJson", "normalizeCamelToSnake", "obj", "exportOAuthString", "importOAuthString", "getEncryptedPrefs", "Landroid/content/SharedPreferences;", "onTokensReceived", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTokensRefreshed", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class OAuthManager {
    private static final String KEY_MANUAL_BEARER = "manual_bearer_token";
    private static final String TAG = "OAuthManager";
    private OAuthCallbackServer callbackServer;
    private String codeVerifier;
    private final Context context;
    private String currentState;
    private final String instanceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> DEFAULT_FATAL_REFRESH_CODES = SetsKt.setOf((Object[]) new String[]{"invalid_grant", "invalid_token", "invalid_request", "unauthorized_client", "refresh_token_reused"});
    private static final OkHttpClient baseHttpClient = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build();

    /* JADX INFO: renamed from: com.openminis.app.auth.OAuthManager$validAccessToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.OAuthManager", f = "OAuthManager.kt", i = {0, 0, 0, 0}, l = {369}, m = "validAccessToken$suspendImpl", n = {"$this", HelperHandoff.KEY_TOKEN, "expireAt", MainScreenWatch.KEY_NOW}, s = {"L$0", "L$1", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OAuthManager.validAccessToken$suspendImpl(OAuthManager.this, this);
        }
    }

    public abstract String getAuthURL();

    public abstract int getCallbackPort();

    public abstract String getClientId();

    public abstract String getClientSecret();

    public abstract String getRedirectPath();

    public abstract String getScopes();

    public abstract String getTokenURL();

    protected Object onTokensReceived(JSONObject jSONObject, Continuation<? super Unit> continuation) {
        return onTokensReceived$suspendImpl(this, jSONObject, continuation);
    }

    protected Object onTokensRefreshed(JSONObject jSONObject, Continuation<? super Unit> continuation) {
        return onTokensRefreshed$suspendImpl(this, jSONObject, continuation);
    }

    public Object refreshToken(Continuation<? super Boolean> continuation) {
        return refreshToken$suspendImpl(this, continuation);
    }

    public Object validAccessToken(Continuation<? super String> continuation) {
        return validAccessToken$suspendImpl(this, continuation);
    }

    public OAuthManager(Context context, String instanceId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.context = context;
        this.instanceId = instanceId;
    }

    protected final Context getContext() {
        return this.context;
    }

    protected final String getInstanceId() {
        return this.instanceId;
    }

    protected final String getNetTag() {
        return NetworkRuntime.INSTANCE.providerTag(this.instanceId);
    }

    protected final OkHttpClient getHttpClient() {
        return NetworkHttp.INSTANCE.client(getNetTag(), baseHttpClient);
    }

    /* JADX INFO: compiled from: OAuthManager.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0005H\u0000¢\u0006\u0002\b!J$\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0018\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006)"}, d2 = {"Lcom/openminis/app/auth/OAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "KEY_MANUAL_BEARER", "DEFAULT_FATAL_REFRESH_CODES", "", "getDEFAULT_FATAL_REFRESH_CODES", "()Ljava/util/Set;", "baseHttpClient", "Lokhttp3/OkHttpClient;", "getBaseHttpClient$app_githubDebug", "()Lokhttp3/OkHttpClient;", "sanitizeBody", ChatSearchUnits.BODY, "maxLen", "", "hasStoredCredential", "", "context", "Landroid/content/Context;", "instanceId", "needsReauth", "needsReauthKey", "tokenFingerprint", "blob", "refreshedTokens", "Lorg/json/JSONObject;", "stored", "response", "usedRefreshToken", "refreshedTokens$app_githubDebug", "isRefreshRejected", NotificationCompat.CATEGORY_STATUS, "fatalErrorCodes", "forInstance", "Lcom/openminis/app/auth/OAuthManager;", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: OAuthManager.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProviderType.values().length];
                try {
                    iArr[ProviderType.anthropic.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ProviderType.openAI.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ProviderType.xAI.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ProviderType.kimiCode.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[ProviderType.githubCopilot.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getDEFAULT_FATAL_REFRESH_CODES() {
            return OAuthManager.DEFAULT_FATAL_REFRESH_CODES;
        }

        public final OkHttpClient getBaseHttpClient$app_githubDebug() {
            return OAuthManager.baseHttpClient;
        }

        public static /* synthetic */ String sanitizeBody$default(Companion companion, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 300;
            }
            return companion.sanitizeBody(str, i);
        }

        public final String sanitizeBody(String body, int maxLen) {
            Intrinsics.checkNotNullParameter(body, "body");
            String masked = new Regex("\"(access_token|refresh_token|id_token|api_key|key|client_secret|device_code|user_code|code_verifier)\"\\s*:\\s*\"[^\"]*\"").replace(body, new Function1() { // from class: com.openminis.app.auth.OAuthManager$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OAuthManager.Companion.sanitizeBody$lambda$0((MatchResult) obj);
                }
            });
            if (masked.length() <= maxLen) {
                return masked;
            }
            return StringsKt.take(masked, maxLen) + "…(" + masked.length() + " chars)";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence sanitizeBody$lambda$0(MatchResult m) {
            Intrinsics.checkNotNullParameter(m, "m");
            return "\"" + ((Object) m.getGroupValues().get(1)) + "\":\"***\"";
        }

        public final boolean hasStoredCredential(Context context, String instanceId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            SharedPreferences prefs = EncryptedPrefsFactory.INSTANCE.safeCreate(context, "oauth_prefs");
            String string = prefs.getString("oauth_tokens_" + instanceId, null);
            if (!(string == null || string.length() == 0)) {
                return true;
            }
            String string2 = prefs.getString("oauth_manual_bearer_token_" + instanceId, null);
            return !(string2 == null || string2.length() == 0);
        }

        public final boolean needsReauth(Context context, String instanceId) {
            String blob;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            SharedPreferences prefs = EncryptedPrefsFactory.INSTANCE.safeCreate(context, "oauth_prefs");
            String mark = prefs.getString(needsReauthKey(instanceId), null);
            if (mark == null || (blob = prefs.getString("oauth_tokens_" + instanceId, null)) == null || !Intrinsics.areEqual(tokenFingerprint(blob), mark)) {
                return false;
            }
            String string = prefs.getString("oauth_manual_bearer_token_" + instanceId, null);
            return string == null || string.length() == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String needsReauthKey(String instanceId) {
            return "oauth_needs_reauth_" + instanceId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String tokenFingerprint(String blob) throws NoSuchAlgorithmException {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = blob.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.auth.OAuthManager$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OAuthManager.Companion.tokenFingerprint$lambda$1(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence tokenFingerprint$lambda$1(byte it) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final JSONObject refreshedTokens$app_githubDebug(JSONObject stored, JSONObject response, String usedRefreshToken) throws JSONException {
            Intrinsics.checkNotNullParameter(stored, "stored");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(usedRefreshToken, "usedRefreshToken");
            if (!response.has("refresh_token")) {
                response.put("refresh_token", usedRefreshToken);
            }
            String idToken = stored.optString("id_token", "");
            String strOptString = response.optString("id_token", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (strOptString.length() == 0) {
                Intrinsics.checkNotNull(idToken);
                if (idToken.length() > 0) {
                    response.put("id_token", idToken);
                }
            }
            return response;
        }

        public final boolean isRefreshRejected(int status, String body, Set<String> fatalErrorCodes) {
            String code = "";
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(fatalErrorCodes, "fatalErrorCodes");
            switch (status) {
                case 400:
                case 401:
                case 403:
                    return true;
                case 402:
                default:
                    try {
                        code = new JSONObject(body).optString("error", "");
                        break;
                    } catch (Exception e) {
                    }
                    Intrinsics.checkNotNull(code);
                    String lowerCase = code.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    return fatalErrorCodes.contains(lowerCase);
            }
        }

        public final OAuthManager forInstance(Context context, ProviderInstance instance) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(instance, "instance");
            switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
                case 1:
                    return new ClaudeOAuthManager(context, instance.getId());
                case 2:
                    return new OpenAIOAuthManager(context, instance.getId());
                case 3:
                    return new XAIOAuthManager(context, instance.getId());
                case 4:
                    return new KimiOAuthManager(context, instance.getId());
                case 5:
                    return new CopilotOAuthManager(context, instance.getId());
                default:
                    return null;
            }
        }
    }

    public String getRedirectUri() {
        return "http://localhost:" + getCallbackPort() + getRedirectPath();
    }

    protected final Pair<String, String> generatePKCE() {
        return generatePKCE(64);
    }

    protected final Pair<String, String> generatePKCE(int byteLength) throws NoSuchAlgorithmException {
        byte[] bytes = new byte[byteLength];
        new SecureRandom().nextBytes(bytes);
        String verifier = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        this.codeVerifier = verifier;
        Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        Intrinsics.checkNotNull(verifier);
        byte[] bytes2 = verifier.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String challenge = encoderWithoutPadding.encodeToString(messageDigest.digest(bytes2));
        return TuplesKt.to(verifier, challenge);
    }

    protected final Pair<String, String> generateHexPKCE() throws NoSuchAlgorithmException {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        String verifier = ArraysKt.joinToString$default(bytes, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.auth.OAuthManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OAuthManager.generateHexPKCE$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        this.codeVerifier = verifier;
        Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes2 = verifier.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String challenge = encoderWithoutPadding.encodeToString(messageDigest.digest(bytes2));
        return TuplesKt.to(verifier, challenge);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateHexPKCE$lambda$0(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    protected final String generateState() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public Pair<String, String> generateAndSavePKCE() {
        return generatePKCE();
    }

    public String generateAndSaveState() {
        return generateState();
    }

    public String buildAuthorizationUrl() {
        String challenge = generateAndSavePKCE().component2();
        this.currentState = generateAndSaveState();
        return getAuthURL() + "?" + CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{"client_id=" + getClientId(), "redirect_uri=" + Uri.encode(getRedirectUri()), "response_type=code", "scope=" + Uri.encode(getScopes()), "state=" + this.currentState, "code_challenge=" + challenge, "code_challenge_method=S256"}), "&", null, null, 0, null, null, 62, null);
    }

    public final Object startLogin(final Function1<? super Boolean, Unit> function1, Continuation<? super Unit> continuation) {
        OAuthCallbackServer oAuthCallbackServer = this.callbackServer;
        if (oAuthCallbackServer != null) {
            oAuthCallbackServer.stop();
        }
        this.callbackServer = new OAuthCallbackServer(getCallbackPort(), null, new Function1() { // from class: com.openminis.app.auth.OAuthManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OAuthManager.startLogin$lambda$1(function1, (OAuthCallbackError) obj);
            }
        }, new Function2() { // from class: com.openminis.app.auth.OAuthManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return OAuthManager.startLogin$lambda$2(this.f$0, function1, (String) obj, (String) obj2);
            }
        }, 2, null);
        OAuthCallbackServer oAuthCallbackServer2 = this.callbackServer;
        if (oAuthCallbackServer2 != null) {
            oAuthCallbackServer2.start();
        }
        String url = buildAuthorizationUrl();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        intent.addFlags(268435456);
        this.context.startActivity(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startLogin$lambda$1(Function1 $onComplete, OAuthCallbackError err) {
        Intrinsics.checkNotNullParameter(err, "err");
        Log.w(TAG, "OAuth callback error: " + err.getError());
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new OAuthManager$startLogin$2$1($onComplete, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startLogin$lambda$2(OAuthManager this$0, Function1 $onComplete, String code, String state) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (state == null || Intrinsics.areEqual(state, this$0.currentState)) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new OAuthManager$startLogin$3$1(this$0, code, $onComplete, null), 2, null);
            return Unit.INSTANCE;
        }
        Log.w(TAG, "State mismatch");
        $onComplete.invoke(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.OAuthManager$exchangeCode$2, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.OAuthManager$exchangeCode$2", f = "OAuthManager.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $code;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OAuthManager.this.new AnonymousClass2(this.$code, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String responseBody;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z = true;
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            String formBody = CollectionsKt.joinToString$default(OAuthManager.this.buildTokenParams(this.$code).entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.OAuthManager$exchangeCode$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OAuthManager.AnonymousClass2.invokeSuspend$lambda$0((Map.Entry) obj);
                                }
                            }, 30, null);
                            Request request = new Request.Builder().url(OAuthManager.this.getTokenURL()).post(RequestBody.INSTANCE.create(formBody, MediaType.INSTANCE.get(ShareTarget.ENCODING_TYPE_URL_ENCODED))).build();
                            Response response = OAuthManager.this.getHttpClient().newCall(request).execute();
                            int responseCode = response.code();
                            ResponseBody responseBodyBody = response.body();
                            if (responseBodyBody == null || (responseBody = responseBodyBody.string()) == null) {
                                responseBody = "";
                            }
                            response.close();
                            if (!(200 <= responseCode && responseCode < 300)) {
                                Log.e(OAuthManager.TAG, "Token exchange failed: " + responseCode + StringUtils.SPACE + Companion.sanitizeBody$default(OAuthManager.INSTANCE, responseBody, 0, 2, null));
                                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                OAuthCallbackServer oAuthCallbackServer = OAuthManager.this.callbackServer;
                                if (oAuthCallbackServer != null) {
                                    oAuthCallbackServer.stop();
                                }
                                OAuthManager.this.callbackServer = null;
                                return boolBoxBoolean;
                            }
                            JSONObject json = new JSONObject(responseBody);
                            OAuthManager.this.saveTokens(json);
                            this.label = 1;
                            if (OAuthManager.this.onTokensReceived(json, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    OAuthCallbackServer oAuthCallbackServer2 = OAuthManager.this.callbackServer;
                    if (oAuthCallbackServer2 != null) {
                        oAuthCallbackServer2.stop();
                    }
                    OAuthManager.this.callbackServer = null;
                } catch (Exception e) {
                    Log.e(OAuthManager.TAG, "Token exchange error", e);
                    OAuthCallbackServer oAuthCallbackServer3 = OAuthManager.this.callbackServer;
                    if (oAuthCallbackServer3 != null) {
                        oAuthCallbackServer3.stop();
                    }
                    OAuthManager.this.callbackServer = null;
                    z = false;
                }
                return Boxing.boxBoolean(z);
            } catch (Throwable th) {
                OAuthCallbackServer oAuthCallbackServer4 = OAuthManager.this.callbackServer;
                if (oAuthCallbackServer4 != null) {
                    oAuthCallbackServer4.stop();
                }
                OAuthManager.this.callbackServer = null;
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0(Map.Entry it) {
            return it.getKey() + "=" + Uri.encode((String) it.getValue());
        }
    }

    public final Object exchangeCode(String code, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(code, null), continuation);
    }

    protected Map<String, String> buildTokenParams(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("grant_type", "authorization_code");
        pairArr[1] = TuplesKt.to("code", code);
        pairArr[2] = TuplesKt.to("redirect_uri", getRedirectUri());
        pairArr[3] = TuplesKt.to("client_id", getClientId());
        String str = this.codeVerifier;
        if (str == null) {
            str = "";
        }
        pairArr[4] = TuplesKt.to("code_verifier", str);
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
        String it = getClientSecret();
        if (it != null) {
            mapMutableMapOf.put("client_secret", it);
        }
        return mapMutableMapOf;
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.OAuthManager$refreshToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.OAuthManager$refreshToken$2", f = "OAuthManager.kt", i = {}, l = {349}, m = "invokeSuspend", n = {}, s = {})
    static final class C14192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        C14192(Continuation<? super C14192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OAuthManager.this.new C14192(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C14192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String strString;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z = true;
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        JSONObject stored = OAuthManager.this.loadStoredTokens();
                        if (stored == null) {
                            return Boxing.boxBoolean(false);
                        }
                        String responseBody = "";
                        String strOptString = stored.optString("refresh_token", "");
                        if (strOptString.length() == 0) {
                            return Boxing.boxBoolean(false);
                        }
                        String refreshToken = strOptString;
                        Map params = MapsKt.mutableMapOf(TuplesKt.to("grant_type", "refresh_token"), TuplesKt.to("refresh_token", refreshToken), TuplesKt.to("client_id", OAuthManager.this.getClientId()));
                        String it = OAuthManager.this.getClientSecret();
                        if (it != null) {
                            params.put("client_secret", it);
                        }
                        String formBody = CollectionsKt.joinToString$default(params.entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.OAuthManager$refreshToken$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OAuthManager.C14192.invokeSuspend$lambda$2((Map.Entry) obj);
                            }
                        }, 30, null);
                        Request request = new Request.Builder().url(OAuthManager.this.getTokenURL()).post(RequestBody.INSTANCE.create(formBody, MediaType.INSTANCE.get(ShareTarget.ENCODING_TYPE_URL_ENCODED))).build();
                        Response response = OAuthManager.this.getHttpClient().newCall(request).execute();
                        int responseCode = response.code();
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                            responseBody = strString;
                        }
                        response.close();
                        if (!(200 <= responseCode && responseCode < 300)) {
                            Log.e(OAuthManager.TAG, "Token refresh failed: " + responseCode);
                            if (OAuthManager.INSTANCE.isRefreshRejected(responseCode, responseBody, OAuthManager.INSTANCE.getDEFAULT_FATAL_REFRESH_CODES())) {
                                OAuthManager oAuthManager = OAuthManager.this;
                                Intrinsics.checkNotNull(refreshToken);
                                oAuthManager.markNeedsReauth(refreshToken);
                            }
                            return Boxing.boxBoolean(false);
                        }
                        Companion companion = OAuthManager.INSTANCE;
                        JSONObject jSONObject = new JSONObject(responseBody);
                        Intrinsics.checkNotNull(refreshToken);
                        JSONObject json = companion.refreshedTokens$app_githubDebug(stored, jSONObject, refreshToken);
                        OAuthManager.this.saveTokens(json);
                        this.label = 1;
                        if (OAuthManager.this.onTokensRefreshed(json, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e) {
                Log.e(OAuthManager.TAG, "Token refresh error", e);
                z = false;
            }
            return Boxing.boxBoolean(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$2(Map.Entry it) {
            return it.getKey() + "=" + Uri.encode((String) it.getValue());
        }
    }

    static /* synthetic */ Object refreshToken$suspendImpl(OAuthManager $this, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), $this.new C14192(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    static /* synthetic */ Object validAccessToken$suspendImpl(OAuthManager oAuthManager, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        OAuthManager $this;
        String token;
        long expireAt;
        long now;
        Object objRefreshToken;
        JSONObject jSONObjectLoadStoredTokens;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = oAuthManager.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = oAuthManager.new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this = oAuthManager;
                String it = $this.loadManualBearerToken();
                if (it != null) {
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    if (it != null) {
                        return it;
                    }
                }
                JSONObject stored = $this.loadStoredTokens();
                if (stored == null) {
                    return null;
                }
                String strOptString = stored.optString("access_token", "");
                if (strOptString.length() == 0) {
                    return null;
                }
                token = strOptString;
                expireAt = stored.optLong("expire_at", 0L);
                now = System.currentTimeMillis();
                if (expireAt > 0 && expireAt - now < 14400000) {
                    anonymousClass1.L$0 = $this;
                    anonymousClass1.L$1 = token;
                    anonymousClass1.J$0 = expireAt;
                    anonymousClass1.J$1 = now;
                    anonymousClass1.label = 1;
                    objRefreshToken = $this.refreshToken(anonymousClass1);
                    if (objRefreshToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objRefreshToken).booleanValue()) {
                        jSONObjectLoadStoredTokens = $this.loadStoredTokens();
                        if (jSONObjectLoadStoredTokens != null) {
                            return jSONObjectLoadStoredTokens.optString("access_token");
                        }
                        return null;
                    }
                    if (expireAt > 0 && now >= expireAt) {
                        Log.w(TAG, "Token expired and refresh failed — keeping credentials");
                        return null;
                    }
                }
                return token;
            case 1:
                long now2 = anonymousClass1.J$1;
                long expireAt2 = anonymousClass1.J$0;
                String token2 = (String) anonymousClass1.L$1;
                $this = (OAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                expireAt = expireAt2;
                objRefreshToken = $result;
                now = now2;
                token = token2;
                if (((Boolean) objRefreshToken).booleanValue()) {
                    jSONObjectLoadStoredTokens = $this.loadStoredTokens();
                    if (jSONObjectLoadStoredTokens != null) {
                        return jSONObjectLoadStoredTokens.optString("access_token");
                    }
                    return null;
                }
                if (expireAt > 0) {
                    Log.w(TAG, "Token expired and refresh failed — keeping credentials");
                    return null;
                }
                return token;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public boolean isAuthenticated() {
        boolean z;
        String strLoadManualBearerToken = loadManualBearerToken();
        if (strLoadManualBearerToken == null) {
            z = false;
        } else {
            if (strLoadManualBearerToken.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            return true;
        }
        JSONObject stored = loadStoredTokens();
        if (stored == null) {
            return false;
        }
        String strOptString = stored.optString("access_token", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString.length() > 0;
    }

    public final void logout() {
        getEncryptedPrefs().edit().remove("oauth_tokens_" + this.instanceId).remove("oauth_manual_bearer_token_" + this.instanceId).remove(INSTANCE.needsReauthKey(this.instanceId)).apply();
    }

    public final boolean needsReauth() {
        return INSTANCE.needsReauth(this.context, this.instanceId);
    }

    protected final void markNeedsReauth(String staleRefreshToken) {
        String current = "";
        Intrinsics.checkNotNullParameter(staleRefreshToken, "staleRefreshToken");
        String blob = loadOAuthString("tokens");
        if (blob == null) {
            return;
        }
        try {
            current = new JSONObject(blob).optString("refresh_token", "");
        } catch (Exception e) {
        }
        if (!Intrinsics.areEqual(current, staleRefreshToken)) {
            Log.w(TAG, "Stale refresh rejection ignored — token already rotated; not marking");
        } else {
            getEncryptedPrefs().edit().putString(INSTANCE.needsReauthKey(this.instanceId), INSTANCE.tokenFingerprint(blob)).apply();
            Log.w(TAG, "Refresh token rejected — marked for re-login, credentials kept");
        }
    }

    private final void clearNeedsReauth() {
        getEncryptedPrefs().edit().remove(INSTANCE.needsReauthKey(this.instanceId)).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveTokens(JSONObject json) throws JSONException {
        long expiresIn = json.optLong("expires_in", 0L);
        if (expiresIn > 0) {
            json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresIn));
        }
        getEncryptedPrefs().edit().putString("oauth_tokens_" + this.instanceId, json.toString()).remove(INSTANCE.needsReauthKey(this.instanceId)).apply();
    }

    protected final JSONObject loadStoredTokens() {
        String str = getEncryptedPrefs().getString("oauth_tokens_" + this.instanceId, null);
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            return null;
        }
    }

    protected final void saveOAuthString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        getEncryptedPrefs().edit().putString("oauth_" + key + "_" + this.instanceId, value).apply();
        if (Intrinsics.areEqual(key, "tokens")) {
            clearNeedsReauth();
        }
    }

    protected final String loadOAuthString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getEncryptedPrefs().getString("oauth_" + key + "_" + this.instanceId, null);
    }

    public final void saveManualBearerToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        saveOAuthString(KEY_MANUAL_BEARER, token);
        QuotaStore.INSTANCE.credentialsChanged();
    }

    public final String loadManualBearerToken() {
        return loadOAuthString(KEY_MANUAL_BEARER);
    }

    public final void deleteManualBearerToken() {
        getEncryptedPrefs().edit().remove("oauth_manual_bearer_token_" + this.instanceId).apply();
        QuotaStore.INSTANCE.credentialsChanged();
    }

    public final String exportStoredTokensJson() {
        JSONObject jSONObjectLoadStoredTokens = loadStoredTokens();
        if (jSONObjectLoadStoredTokens != null) {
            return jSONObjectLoadStoredTokens.toString();
        }
        return null;
    }

    public final void importStoredTokensJson(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            JSONObject obj = new JSONObject(json);
            JSONObject normalized = normalizeCamelToSnake(obj);
            getEncryptedPrefs().edit().putString("oauth_tokens_" + this.instanceId, normalized.toString()).remove(INSTANCE.needsReauthKey(this.instanceId)).apply();
        } catch (Exception e) {
        }
    }

    private final JSONObject normalizeCamelToSnake(JSONObject obj) throws JSONException {
        String it;
        Long lValueOf;
        boolean z = false;
        Map keyMap = MapsKt.mapOf(TuplesKt.to("accessToken", "access_token"), TuplesKt.to("refreshToken", "refresh_token"), TuplesKt.to("idToken", "id_token"), TuplesKt.to("expireDate", "expire_at"), TuplesKt.to("lastRefresh", "last_refresh"), TuplesKt.to("accountId", "account_id"), TuplesKt.to("planType", "plan_type"), TuplesKt.to("tokenEndpoint", "token_endpoint"));
        Iterable $this$none$iv = keyMap.keySet();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it2 = $this$none$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv = it2.next();
                it = (String) element$iv;
            } while (!obj.has(it));
        } else {
            z = true;
        }
        if (z) {
            return obj;
        }
        JSONObject result = new JSONObject();
        Iterator<String> itKeys = obj.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String mapped = (String) keyMap.get(key);
            if (mapped == null) {
                mapped = key;
            }
            Object value = obj.get(key);
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            if (Intrinsics.areEqual(mapped, "expire_at") && (value instanceof Number)) {
                double v = ((Number) value).doubleValue();
                if (v < 2.0E9d) {
                    lValueOf = Long.valueOf(((long) (((double) 1000) * v)) + 978307200000L);
                } else {
                    lValueOf = v < 2.0E12d ? Long.valueOf((long) v) : Long.valueOf((long) v);
                }
                value = lValueOf;
            }
            result.put(mapped, value);
        }
        return result;
    }

    public final String exportOAuthString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return loadOAuthString(key);
    }

    public final void importOAuthString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        saveOAuthString(key, value);
    }

    private final SharedPreferences getEncryptedPrefs() {
        return EncryptedPrefsFactory.INSTANCE.safeCreate(this.context, "oauth_prefs");
    }

    static /* synthetic */ Object onTokensReceived$suspendImpl(OAuthManager $this, JSONObject json, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object onTokensRefreshed$suspendImpl(OAuthManager $this, JSONObject json, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}

package com.openminis.app.auth;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.FormBody;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CopilotOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0005J0\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020\u00052\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050%H\u0002J\u000e\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020'H\u0086@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0010\u00100\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010(J\u0006\u00101\u001a\u00020\u001eJ \u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!03H\u0086@¢\u0006\u0002\u0010(J\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020503H\u0086@¢\u0006\u0002\u0010(R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\n¨\u00067"}, d2 = {"Lcom/openminis/app/auth/CopilotOAuthManager;", "Lcom/openminis/app/auth/OAuthManager;", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "authURL", "getAuthURL", "()Ljava/lang/String;", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "hasGithubToken", "", "isAuthenticated", "exportCopilotTokensJson", "importCopilotTokensJson", "", "json", "postForm", "Lkotlin/Pair;", "Lorg/json/JSONObject;", ImagesContract.URL, "fields", "", "requestDeviceAuthorization", "Lcom/openminis/app/auth/CopilotDeviceFlow$DeviceAuthorization;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollForToken", "auth", "(Lcom/openminis/app/auth/CopilotDeviceFlow$DeviceAuthorization;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeSessionToken", "githubToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeSessionTokenBlocking", "validAccessToken", "logoutCopilot", "fetchModels", "", "fetchModelsDetailed", "Lcom/openminis/app/auth/CopilotDeviceFlow$CopilotModel;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CopilotOAuthManager extends OAuthManager {
    public static final int $stable = 0;
    private static final String KEY_GITHUB_TOKEN = "copilot_github_token";
    private static final String KEY_SESSION_EXPIRES = "copilot_session_expires_at";
    private static final String KEY_SESSION_TOKEN = "copilot_session_token";
    private static final String TAG = "CopilotOAuth";
    private final String authURL;
    private final String scopes;
    private final String tokenURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, Mutex> refreshMutexes = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.openminis.app.auth.CopilotOAuthManager$fetchModels$1, reason: invalid class name */
    /* JADX INFO: compiled from: CopilotOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.CopilotOAuthManager", f = "CopilotOAuthManager.kt", i = {}, l = {399}, m = "fetchModels", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CopilotOAuthManager.this.fetchModels(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopilotOAuthManager(Context context, String instanceId) {
        super(context, instanceId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.authURL = CopilotDeviceFlow.DEVICE_CODE_URL;
        this.tokenURL = CopilotDeviceFlow.ACCESS_TOKEN_URL;
        this.scopes = CopilotDeviceFlow.SCOPE;
    }

    /* JADX INFO: compiled from: CopilotOAuthManager.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H\u0002J2\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/auth/CopilotOAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "KEY_GITHUB_TOKEN", "KEY_SESSION_TOKEN", "KEY_SESSION_EXPIRES", "refreshMutexes", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "mutexFor", "instanceId", "login", "context", "Landroid/content/Context;", "onDeviceCode", "Lkotlin/Function1;", "Lcom/openminis/app/auth/CopilotDeviceFlow$DeviceAuthorization;", "", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Mutex mutexFor(String instanceId) {
            Object objPutIfAbsent;
            ConcurrentMap $this$getOrPut$iv = CopilotOAuthManager.refreshMutexes;
            Object default$iv = $this$getOrPut$iv.get(instanceId);
            if (default$iv == null && (objPutIfAbsent = $this$getOrPut$iv.putIfAbsent(instanceId, (default$iv = MutexKt.Mutex$default(false, 1, null)))) != null) {
                default$iv = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(default$iv, "getOrPut(...)");
            return (Mutex) default$iv;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0092 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object login(Context context, String instanceId, Function1<? super CopilotDeviceFlow.DeviceAuthorization, Unit> function1, Continuation<? super String> continuation) throws Exception {
            CopilotOAuthManager$Companion$login$1 copilotOAuthManager$Companion$login$1;
            CopilotOAuthManager mgr;
            Object objRequestDeviceAuthorization;
            String instanceId2;
            Function1<? super CopilotDeviceFlow.DeviceAuthorization, Unit> function2;
            Object objPollForToken;
            String githubToken;
            Object objExchangeSessionToken;
            String githubToken2;
            String githubToken3;
            if (continuation instanceof CopilotOAuthManager$Companion$login$1) {
                copilotOAuthManager$Companion$login$1 = (CopilotOAuthManager$Companion$login$1) continuation;
                if ((copilotOAuthManager$Companion$login$1.label & Integer.MIN_VALUE) != 0) {
                    copilotOAuthManager$Companion$login$1.label -= Integer.MIN_VALUE;
                } else {
                    copilotOAuthManager$Companion$login$1 = new CopilotOAuthManager$Companion$login$1(this, continuation);
                }
            } else {
                copilotOAuthManager$Companion$login$1 = new CopilotOAuthManager$Companion$login$1(this, continuation);
            }
            Object $result = copilotOAuthManager$Companion$login$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (copilotOAuthManager$Companion$login$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        mgr = new CopilotOAuthManager(context, instanceId);
                        copilotOAuthManager$Companion$login$1.L$0 = instanceId;
                        copilotOAuthManager$Companion$login$1.L$1 = function1;
                        copilotOAuthManager$Companion$login$1.L$2 = mgr;
                        copilotOAuthManager$Companion$login$1.label = 1;
                        objRequestDeviceAuthorization = mgr.requestDeviceAuthorization(copilotOAuthManager$Companion$login$1);
                        if (objRequestDeviceAuthorization == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        instanceId2 = instanceId;
                        function2 = function1;
                        CopilotDeviceFlow.DeviceAuthorization auth = (CopilotDeviceFlow.DeviceAuthorization) objRequestDeviceAuthorization;
                        function2.invoke(auth);
                        copilotOAuthManager$Companion$login$1.L$0 = instanceId2;
                        copilotOAuthManager$Companion$login$1.L$1 = mgr;
                        copilotOAuthManager$Companion$login$1.L$2 = null;
                        copilotOAuthManager$Companion$login$1.label = 2;
                        objPollForToken = mgr.pollForToken(auth, copilotOAuthManager$Companion$login$1);
                        if (objPollForToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        githubToken = (String) objPollForToken;
                        mgr.saveOAuthString(CopilotOAuthManager.KEY_GITHUB_TOKEN, githubToken);
                        copilotOAuthManager$Companion$login$1.L$0 = instanceId2;
                        copilotOAuthManager$Companion$login$1.L$1 = githubToken;
                        copilotOAuthManager$Companion$login$1.label = 3;
                        objExchangeSessionToken = mgr.exchangeSessionToken(githubToken, copilotOAuthManager$Companion$login$1);
                        if (objExchangeSessionToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        githubToken2 = githubToken;
                        githubToken3 = instanceId2;
                        Log.i(CopilotOAuthManager.TAG, "Copilot login complete (instance: " + githubToken3 + ")");
                        return githubToken2;
                    case 1:
                        mgr = (CopilotOAuthManager) copilotOAuthManager$Companion$login$1.L$2;
                        function2 = (Function1) copilotOAuthManager$Companion$login$1.L$1;
                        instanceId2 = (String) copilotOAuthManager$Companion$login$1.L$0;
                        ResultKt.throwOnFailure($result);
                        objRequestDeviceAuthorization = $result;
                        CopilotDeviceFlow.DeviceAuthorization auth2 = (CopilotDeviceFlow.DeviceAuthorization) objRequestDeviceAuthorization;
                        function2.invoke(auth2);
                        copilotOAuthManager$Companion$login$1.L$0 = instanceId2;
                        copilotOAuthManager$Companion$login$1.L$1 = mgr;
                        copilotOAuthManager$Companion$login$1.L$2 = null;
                        copilotOAuthManager$Companion$login$1.label = 2;
                        objPollForToken = mgr.pollForToken(auth2, copilotOAuthManager$Companion$login$1);
                        if (objPollForToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        githubToken = (String) objPollForToken;
                        mgr.saveOAuthString(CopilotOAuthManager.KEY_GITHUB_TOKEN, githubToken);
                        copilotOAuthManager$Companion$login$1.L$0 = instanceId2;
                        copilotOAuthManager$Companion$login$1.L$1 = githubToken;
                        copilotOAuthManager$Companion$login$1.label = 3;
                        objExchangeSessionToken = mgr.exchangeSessionToken(githubToken, copilotOAuthManager$Companion$login$1);
                        if (objExchangeSessionToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        githubToken2 = githubToken;
                        githubToken3 = instanceId2;
                        Log.i(CopilotOAuthManager.TAG, "Copilot login complete (instance: " + githubToken3 + ")");
                        return githubToken2;
                    case 2:
                        mgr = (CopilotOAuthManager) copilotOAuthManager$Companion$login$1.L$1;
                        String instanceId3 = (String) copilotOAuthManager$Companion$login$1.L$0;
                        ResultKt.throwOnFailure($result);
                        instanceId2 = instanceId3;
                        objPollForToken = $result;
                        githubToken = (String) objPollForToken;
                        mgr.saveOAuthString(CopilotOAuthManager.KEY_GITHUB_TOKEN, githubToken);
                        copilotOAuthManager$Companion$login$1.L$0 = instanceId2;
                        copilotOAuthManager$Companion$login$1.L$1 = githubToken;
                        copilotOAuthManager$Companion$login$1.label = 3;
                        objExchangeSessionToken = mgr.exchangeSessionToken(githubToken, copilotOAuthManager$Companion$login$1);
                        if (objExchangeSessionToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        githubToken2 = githubToken;
                        githubToken3 = instanceId2;
                        Log.i(CopilotOAuthManager.TAG, "Copilot login complete (instance: " + githubToken3 + ")");
                        return githubToken2;
                    case 3:
                        githubToken2 = (String) copilotOAuthManager$Companion$login$1.L$1;
                        githubToken3 = (String) copilotOAuthManager$Companion$login$1.L$0;
                        ResultKt.throwOnFailure($result);
                        objExchangeSessionToken = $result;
                        Log.i(CopilotOAuthManager.TAG, "Copilot login complete (instance: " + githubToken3 + ")");
                        return githubToken2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Log.e(CopilotOAuthManager.TAG, "[Copilot] signed in, but the session-token exchange failed", e2);
                String message = e2.getMessage();
                if (message == null) {
                    message = "Signed in to GitHub, but could not obtain a Copilot token (" + e2.getClass().getSimpleName() + ").";
                }
                throw new Exception(message, e2);
            }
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
        return CopilotDeviceFlow.CLIENT_ID;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getClientSecret() {
        return null;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public int getCallbackPort() {
        return 0;
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getRedirectPath() {
        return "";
    }

    @Override // com.openminis.app.auth.OAuthManager
    public String getScopes() {
        return this.scopes;
    }

    public final boolean hasGithubToken() {
        String strLoadOAuthString = loadOAuthString(KEY_GITHUB_TOKEN);
        return !(strLoadOAuthString == null || strLoadOAuthString.length() == 0);
    }

    @Override // com.openminis.app.auth.OAuthManager
    public boolean isAuthenticated() {
        return hasGithubToken();
    }

    public final String exportCopilotTokensJson() throws JSONException {
        Long longOrNull;
        String github = loadOAuthString(KEY_GITHUB_TOKEN);
        String str = github;
        if (str == null || str.length() == 0) {
            return null;
        }
        JSONObject $this$exportCopilotTokensJson_u24lambda_u243 = new JSONObject();
        $this$exportCopilotTokensJson_u24lambda_u243.put("githubToken", github);
        String it = loadOAuthString(KEY_SESSION_TOKEN);
        if (it != null) {
            String it2 = it.length() > 0 ? it : null;
            if (it2 != null) {
                $this$exportCopilotTokensJson_u24lambda_u243.put("sessionToken", it2);
            }
        }
        String strLoadOAuthString = loadOAuthString(KEY_SESSION_EXPIRES);
        if (strLoadOAuthString != null && (longOrNull = StringsKt.toLongOrNull(strLoadOAuthString)) != null) {
            $this$exportCopilotTokensJson_u24lambda_u243.put("sessionExpiresAt", longOrNull.longValue());
        }
        return $this$exportCopilotTokensJson_u24lambda_u243.toString();
    }

    public final void importCopilotTokensJson(String json) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Result.Companion companion = Result.INSTANCE;
            CopilotOAuthManager copilotOAuthManager = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(json));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject obj = (JSONObject) objM13175constructorimpl;
        if (obj == null) {
            return;
        }
        String github = obj.optString("githubToken", "");
        Intrinsics.checkNotNull(github);
        if (github.length() == 0) {
            return;
        }
        saveOAuthString(KEY_GITHUB_TOKEN, github);
        String it = obj.optString("sessionToken", "");
        Intrinsics.checkNotNull(it);
        if (!(it.length() > 0)) {
            it = null;
        }
        if (it != null) {
            saveOAuthString(KEY_SESSION_TOKEN, it);
        }
        Long lValueOf = Long.valueOf(obj.optLong("sessionExpiresAt", 0L));
        Long l = lValueOf.longValue() > 0 ? lValueOf : null;
        if (l != null) {
            saveOAuthString(KEY_SESSION_EXPIRES, String.valueOf(l.longValue()));
        }
        Log.i(TAG, "[Copilot] credentials restored from backup (instance: " + getInstanceId() + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Integer, JSONObject> postForm(String url, Map<String, String> fields) throws IOException {
        JSONObject jSONObject;
        FormBody.Builder builder = new FormBody.Builder(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            builder.add(entry.getKey(), entry.getValue());
        }
        Response responseExecute = getHttpClient().newCall(new Request.Builder().url(url).post(builder.build()).header(HttpHeaders.ACCEPT, "application/json").header(HttpHeaders.USER_AGENT, CopilotDeviceFlow.USER_AGENT).build()).execute();
        int iCode = responseExecute.code();
        ResponseBody responseBodyBody = responseExecute.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (strString == null) {
            strString = "";
        }
        responseExecute.close();
        try {
            jSONObject = new JSONObject(strString);
        } catch (Exception e) {
            jSONObject = new JSONObject();
        }
        return TuplesKt.to(Integer.valueOf(iCode), jSONObject);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.CopilotOAuthManager$requestDeviceAuthorization$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CopilotOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/auth/CopilotDeviceFlow$DeviceAuthorization;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.CopilotOAuthManager$requestDeviceAuthorization$2", f = "CopilotOAuthManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CopilotDeviceFlow.DeviceAuthorization>, Object> {
        int label;

        C14082(Continuation<? super C14082> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CopilotOAuthManager.this.new C14082(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CopilotDeviceFlow.DeviceAuthorization> continuation) {
            return ((C14082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Log.i(CopilotOAuthManager.TAG, "Requesting device code (instance: " + CopilotOAuthManager.this.getInstanceId() + ")");
                    Pair pairPostForm = CopilotOAuthManager.this.postForm(CopilotDeviceFlow.DEVICE_CODE_URL, MapsKt.mapOf(TuplesKt.to("client_id", CopilotOAuthManager.this.getClientId()), TuplesKt.to("scope", CopilotDeviceFlow.SCOPE)));
                    int status = ((Number) pairPostForm.component1()).intValue();
                    JSONObject json = (JSONObject) pairPostForm.component2();
                    if (((200 > status || status >= 300) ? 0 : 1) == 0) {
                        String strOptString = json.optString("error_description", "");
                        if (strOptString.length() == 0) {
                            strOptString = json.optString("error", "device authorization failed");
                        }
                        String desc = strOptString;
                        Log.e(CopilotOAuthManager.TAG, "device/code failed: " + desc);
                        throw new Exception("GitHub device authorization failed: " + desc);
                    }
                    CopilotDeviceFlow.DeviceAuthorization deviceAuthorization = CopilotDeviceFlow.INSTANCE.parseDeviceAuthorization(json);
                    if (deviceAuthorization != null) {
                        return deviceAuthorization;
                    }
                    throw new Exception("GitHub device authorization response missing required fields");
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object requestDeviceAuthorization(Continuation<? super CopilotDeviceFlow.DeviceAuthorization> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14082(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.CopilotOAuthManager$pollForToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CopilotOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.CopilotOAuthManager$pollForToken$2", f = "CopilotOAuthManager.kt", i = {0, 0}, l = {233}, m = "invokeSuspend", n = {"deadline", "interval"}, s = {"J$0", "J$1"})
    static final class C14072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ CopilotDeviceFlow.DeviceAuthorization $auth;
        long J$0;
        long J$1;
        int label;
        final /* synthetic */ CopilotOAuthManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14072(CopilotDeviceFlow.DeviceAuthorization deviceAuthorization, CopilotOAuthManager copilotOAuthManager, Continuation<? super C14072> continuation) {
            super(2, continuation);
            this.$auth = deviceAuthorization;
            this.this$0 = copilotOAuthManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14072(this.$auth, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C14072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x008a  */
        /* JADX WARN: Code duplicated, block: B:12:0x009b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:16:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:19:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:21:0x0102 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:23:0x0106  */
        /* JADX WARN: Code duplicated, block: B:25:0x0109  */
        /* JADX WARN: Code duplicated, block: B:26:0x010c  */
        /* JADX WARN: Code duplicated, block: B:30:0x016c  */
        /* JADX WARN: Code duplicated, block: B:33:0x0172  */
        /* JADX WARN: Code duplicated, block: B:38:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:40:0x01af  */
        /* JADX WARN: Code duplicated, block: B:42:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:43:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:45:0x01e6  */
        /* JADX WARN: Code duplicated, block: B:47:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:49:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:51:0x022b  */
        /* JADX WARN: Code duplicated, block: B:53:0x0231  */
        /* JADX WARN: Code duplicated, block: B:55:0x023c  */
        /* JADX WARN: Code duplicated, block: B:57:0x0279  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0099 -> B:13:0x009c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 688
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.auth.CopilotOAuthManager.C14072.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object pollForToken(CopilotDeviceFlow.DeviceAuthorization auth, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14072(auth, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.CopilotOAuthManager$exchangeSessionToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: CopilotOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.CopilotOAuthManager$exchangeSessionToken$2", f = "CopilotOAuthManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $githubToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$githubToken = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CopilotOAuthManager.this.new AnonymousClass2(this.$githubToken, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return CopilotOAuthManager.this.exchangeSessionTokenBlocking(this.$githubToken);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object exchangeSessionToken(String githubToken, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(githubToken, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exchangeSessionTokenBlocking(String githubToken) throws Exception {
        JSONObject json;
        String str;
        Request.Builder builder = new Request.Builder().url(CopilotDeviceFlow.COPILOT_TOKEN_URL).get();
        for (Map.Entry<String, String> entry : CopilotDeviceFlow.INSTANCE.tokenExchangeHeaders(githubToken).entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            builder.header(k, v);
        }
        Response response = getHttpClient().newCall(builder.build()).execute();
        int status = response.code();
        ResponseBody responseBodyBody = response.body();
        String body = responseBodyBody != null ? responseBodyBody.string() : null;
        if (body == null) {
            body = "";
        }
        response.close();
        boolean z = false;
        if (200 <= status && status < 300) {
            z = true;
        }
        if (!z) {
            Log.e(TAG, "Copilot token exchange failed: HTTP " + status);
            switch (status) {
                case 401:
                case 403:
                    str = "This GitHub account does not have Copilot access (HTTP " + status + ").";
                    break;
                case 402:
                default:
                    str = "Copilot token exchange failed (HTTP " + status + ").";
                    break;
            }
            throw new Exception(str);
        }
        try {
            json = new JSONObject(body);
        } catch (Exception e) {
            json = new JSONObject();
        }
        long now = System.currentTimeMillis() / ((long) 1000);
        CopilotDeviceFlow.SessionToken session = CopilotDeviceFlow.INSTANCE.parseSessionToken(json, now);
        if (session == null) {
            throw new Exception("Copilot token exchange returned no usable token.");
        }
        saveOAuthString(KEY_SESSION_TOKEN, session.getToken());
        saveOAuthString(KEY_SESSION_EXPIRES, String.valueOf(session.getExpiresAtEpochSeconds()));
        Log.i(TAG, "Copilot session token refreshed (expires_at=" + session.getExpiresAtEpochSeconds() + ")");
        return session.getToken();
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.CopilotOAuthManager$validAccessToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CopilotOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.CopilotOAuthManager$validAccessToken$2", f = "CopilotOAuthManager.kt", i = {0, 0, 0, 1}, l = {478, 372}, m = "invokeSuspend", n = {"$this$withContext", "githubToken", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class C14092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C14092(Continuation<? super C14092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14092 c14092 = CopilotOAuthManager.this.new C14092(continuation);
            c14092.L$0 = obj;
            return c14092;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C14092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:116:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:57:0x0112  */
        /* JADX WARN: Code duplicated, block: B:67:0x0131  */
        /* JADX WARN: Code duplicated, block: B:73:0x0149 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:74:0x014a  */
        /* JADX WARN: Code duplicated, block: B:87:0x0172 A[Catch: all -> 0x01a4, TryCatch #0 {all -> 0x01a4, blocks: (B:85:0x016c, B:87:0x0172, B:88:0x018f, B:92:0x0198, B:84:0x0162), top: B:102:0x0162 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x0195  */
        /* JADX WARN: Code duplicated, block: B:91:0x0197  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object $result;
            String githubToken;
            CopilotOAuthManager copilotOAuthManager;
            Object owner$iv;
            boolean z;
            Mutex $this$withLock_u24default$iv;
            Mutex $this$withLock_u24default$iv2;
            String strLoadOAuthString;
            Long freshExpiry;
            String freshToken;
            String str;
            boolean z2;
            Object $result2;
            Mutex mutex;
            Object obj2;
            Object owner$iv2;
            Object objExchangeSessionToken;
            Object $result3;
            Object objM13175constructorimpl;
            Throwable it;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str2 = CopilotOAuthManager.KEY_SESSION_TOKEN;
            switch (i) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    githubToken = CopilotOAuthManager.this.loadOAuthString(CopilotOAuthManager.KEY_GITHUB_TOKEN);
                    String str3 = githubToken;
                    if (str3 == null || str3.length() == 0) {
                        return null;
                    }
                    String cached = CopilotOAuthManager.this.loadOAuthString(CopilotOAuthManager.KEY_SESSION_TOKEN);
                    String strLoadOAuthString2 = CopilotOAuthManager.this.loadOAuthString(CopilotOAuthManager.KEY_SESSION_EXPIRES);
                    Long expiresAt = strLoadOAuthString2 != null ? StringsKt.toLongOrNull(strLoadOAuthString2) : null;
                    long now = System.currentTimeMillis() / ((long) 1000);
                    String str4 = cached;
                    if (!(str4 == null || str4.length() == 0) && expiresAt != null) {
                        if (!new CopilotDeviceFlow.SessionToken(cached, expiresAt.longValue()).needsRefresh(now)) {
                            return cached;
                        }
                    }
                    Mutex $this$withLock_u24default$iv3 = CopilotOAuthManager.INSTANCE.mutexFor(CopilotOAuthManager.this.getInstanceId());
                    copilotOAuthManager = CopilotOAuthManager.this;
                    owner$iv = null;
                    this.L$0 = $this$withContext;
                    this.L$1 = githubToken;
                    this.L$2 = $this$withLock_u24default$iv3;
                    this.L$3 = copilotOAuthManager;
                    z = true;
                    this.label = 1;
                    if ($this$withLock_u24default$iv3.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    $this$withLock_u24default$iv2 = null;
                    try {
                        strLoadOAuthString = copilotOAuthManager.loadOAuthString(CopilotOAuthManager.KEY_SESSION_EXPIRES);
                        if (strLoadOAuthString != null) {
                            try {
                                freshExpiry = StringsKt.toLongOrNull(strLoadOAuthString);
                            } catch (Throwable th) {
                                th = th;
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                throw th;
                            }
                        } else {
                            freshExpiry = null;
                        }
                        freshToken = copilotOAuthManager.loadOAuthString(str2);
                        long nowInner = System.currentTimeMillis() / ((long) 1000);
                        str = freshToken;
                        if (str != null || str.length() == 0) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        try {
                            try {
                                if (z2 && freshExpiry != null) {
                                    $result2 = $result;
                                    mutex = $this$withLock_u24default$iv2;
                                    try {
                                        if (!new CopilotDeviceFlow.SessionToken(freshToken, freshExpiry.longValue()).needsRefresh(nowInner)) {
                                        }
                                        $this$withLock_u24default$iv.unlock(owner$iv);
                                        return freshToken;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        $this$withLock_u24default$iv.unlock(owner$iv);
                                        throw th;
                                    }
                                }
                                $result2 = $result;
                                mutex = $this$withLock_u24default$iv2;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 2;
                                objExchangeSessionToken = copilotOAuthManager.exchangeSessionToken(githubToken, this);
                                if (objExchangeSessionToken == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result3 = objExchangeSessionToken;
                                owner$iv2 = owner$iv;
                                try {
                                    objM13175constructorimpl = Result.m13175constructorimpl((String) $result3);
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    } catch (Throwable th4) {
                                        th = th4;
                                        owner$iv = owner$iv2;
                                        $this$withLock_u24default$iv.unlock(owner$iv);
                                        throw th;
                                    }
                                }
                                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it != null) {
                                    Log.e(CopilotOAuthManager.TAG, "Session refresh failed: " + it.getMessage());
                                }
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    obj3 = obj2;
                                } else {
                                    obj3 = objM13175constructorimpl;
                                }
                                freshToken = (String) obj3;
                                owner$iv = owner$iv2;
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return freshToken;
                            } catch (Throwable th5) {
                                th = th5;
                                owner$iv2 = owner$iv;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it != null) {
                                    Log.e(CopilotOAuthManager.TAG, "Session refresh failed: " + it.getMessage());
                                }
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    obj3 = obj2;
                                } else {
                                    obj3 = objM13175constructorimpl;
                                }
                                freshToken = (String) obj3;
                                owner$iv = owner$iv2;
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return freshToken;
                            }
                            Result.Companion companion3 = Result.INSTANCE;
                            this.L$0 = $this$withLock_u24default$iv;
                            obj2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            obj2 = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    break;
                case 1:
                    $result = obj;
                    copilotOAuthManager = (CopilotOAuthManager) this.L$3;
                    Mutex $this$withLock_u24default$iv4 = (Mutex) this.L$2;
                    githubToken = (String) this.L$1;
                    ResultKt.throwOnFailure($result);
                    str2 = CopilotOAuthManager.KEY_SESSION_TOKEN;
                    $this$withLock_u24default$iv2 = null;
                    owner$iv = null;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                    z = true;
                    strLoadOAuthString = copilotOAuthManager.loadOAuthString(CopilotOAuthManager.KEY_SESSION_EXPIRES);
                    if (strLoadOAuthString != null) {
                        freshExpiry = StringsKt.toLongOrNull(strLoadOAuthString);
                    } else {
                        freshExpiry = null;
                    }
                    freshToken = copilotOAuthManager.loadOAuthString(str2);
                    long nowInner2 = System.currentTimeMillis() / ((long) 1000);
                    str = freshToken;
                    if (str != null) {
                        z2 = z;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        $result2 = $result;
                        mutex = $this$withLock_u24default$iv2;
                        Result.Companion companion4 = Result.INSTANCE;
                        this.L$0 = $this$withLock_u24default$iv;
                        obj2 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        objExchangeSessionToken = copilotOAuthManager.exchangeSessionToken(githubToken, this);
                        if (objExchangeSessionToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result3 = objExchangeSessionToken;
                        owner$iv2 = owner$iv;
                        objM13175constructorimpl = Result.m13175constructorimpl((String) $result3);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e(CopilotOAuthManager.TAG, "Session refresh failed: " + it.getMessage());
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            obj3 = obj2;
                        } else {
                            obj3 = objM13175constructorimpl;
                        }
                        freshToken = (String) obj3;
                        owner$iv = owner$iv2;
                    } else {
                        $result2 = $result;
                        mutex = $this$withLock_u24default$iv2;
                        Result.Companion companion5 = Result.INSTANCE;
                        this.L$0 = $this$withLock_u24default$iv;
                        obj2 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        objExchangeSessionToken = copilotOAuthManager.exchangeSessionToken(githubToken, this);
                        if (objExchangeSessionToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result3 = objExchangeSessionToken;
                        owner$iv2 = owner$iv;
                        objM13175constructorimpl = Result.m13175constructorimpl((String) $result3);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e(CopilotOAuthManager.TAG, "Session refresh failed: " + it.getMessage());
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            obj3 = obj2;
                        } else {
                            obj3 = objM13175constructorimpl;
                        }
                        freshToken = (String) obj3;
                        owner$iv = owner$iv2;
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return freshToken;
                case 2:
                    $result3 = obj;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result3);
                        $result2 = $result3;
                        mutex = null;
                        obj2 = null;
                        objM13175constructorimpl = Result.m13175constructorimpl((String) $result3);
                    } catch (Throwable th8) {
                        th = th8;
                        mutex = null;
                        obj2 = null;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e(CopilotOAuthManager.TAG, "Session refresh failed: " + it.getMessage());
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            obj3 = obj2;
                        } else {
                            obj3 = objM13175constructorimpl;
                        }
                        freshToken = (String) obj3;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return freshToken;
                    }
                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        Log.e(CopilotOAuthManager.TAG, "Session refresh failed: " + it.getMessage());
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        obj3 = obj2;
                    } else {
                        obj3 = objM13175constructorimpl;
                    }
                    freshToken = (String) obj3;
                    owner$iv = owner$iv2;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return freshToken;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.auth.OAuthManager
    public Object validAccessToken(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14092(null), continuation);
    }

    public final void logoutCopilot() {
        saveOAuthString(KEY_GITHUB_TOKEN, "");
        saveOAuthString(KEY_SESSION_TOKEN, "");
        saveOAuthString(KEY_SESSION_EXPIRES, "");
        logout();
        Log.i(TAG, "Copilot credentials cleared (instance: " + getInstanceId() + ")");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchModels(Continuation<? super List<Pair<String, String>>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objFetchModelsDetailed;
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
                anonymousClass1.label = 1;
                objFetchModelsDetailed = fetchModelsDetailed(anonymousClass1);
                if (objFetchModelsDetailed == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFetchModelsDetailed = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable $this$map$iv = (Iterable) objFetchModelsDetailed;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CopilotDeviceFlow.CopilotModel it = (CopilotDeviceFlow.CopilotModel) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it.getId(), it.getDisplayName()));
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.CopilotOAuthManager$fetchModelsDetailed$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CopilotOAuthManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/auth/CopilotDeviceFlow$CopilotModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.CopilotOAuthManager$fetchModelsDetailed$2", f = "CopilotOAuthManager.kt", i = {0}, l = {415}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    static final class C14062 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CopilotDeviceFlow.CopilotModel>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C14062(Continuation<? super C14062> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14062 c14062 = CopilotOAuthManager.this.new C14062(continuation);
            c14062.L$0 = obj;
            return c14062;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CopilotDeviceFlow.CopilotModel>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<CopilotDeviceFlow.CopilotModel>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<CopilotDeviceFlow.CopilotModel>> continuation) {
            return ((C14062) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            Object result;
            List<CopilotDeviceFlow.CopilotModel> models;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    this.L$0 = $this$withContext;
                    this.label = 1;
                    Object objValidAccessToken = CopilotOAuthManager.this.validAccessToken(this);
                    if (objValidAccessToken == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objValidAccessToken;
                    break;
                    break;
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String session = (String) $result;
            if (session == null) {
                Log.w(CopilotOAuthManager.TAG, "[Copilot] /models skipped — no valid session token");
                return CollectionsKt.emptyList();
            }
            Request.Builder builder = new Request.Builder().url("https://api.githubcopilot.com/models").get().header(HttpHeaders.AUTHORIZATION, "Bearer " + session);
            for (Map.Entry<String, String> entry : CopilotDeviceFlow.INSTANCE.staticChatHeaders().entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                builder.header(k, v);
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            builder.header("X-Request-Id", string);
            CopilotOAuthManager copilotOAuthManager = CopilotOAuthManager.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                Response response = copilotOAuthManager.getHttpClient().newCall(builder.build()).execute();
                boolean ok = response.isSuccessful();
                int code = response.code();
                ResponseBody responseBodyBody = response.body();
                String body = responseBodyBody != null ? responseBodyBody.string() : null;
                if (body == null) {
                    body = "";
                }
                response.close();
                if (!ok) {
                    Log.e(CopilotOAuthManager.TAG, "[Copilot] /models returned HTTP " + code);
                    models = CollectionsKt.emptyList();
                } else {
                    CopilotDeviceFlow.ParsedModels parsed = CopilotDeviceFlow.INSTANCE.parseModelsDetailed(new JSONObject(body));
                    Log.i(CopilotOAuthManager.TAG, "[Copilot] " + parsed.getModels().size() + " selectable models of " + parsed.getTotalReturned() + " returned; ids=[" + CollectionsKt.joinToString$default(parsed.getModels(), ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.CopilotOAuthManager$fetchModelsDetailed$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CopilotOAuthManager.C14062.invokeSuspend$lambda$2$lambda$1((CopilotDeviceFlow.CopilotModel) obj2);
                        }
                    }, 30, null) + "]");
                    if (!parsed.getHiddenByPolicy().isEmpty()) {
                        Log.i(CopilotOAuthManager.TAG, "[Copilot] hidden by model_picker_enabled=false: " + CollectionsKt.joinToString$default(parsed.getHiddenByPolicy(), ",", null, null, 0, null, null, 62, null));
                    }
                    if (!parsed.getDroppedByType().isEmpty()) {
                        Log.i(CopilotOAuthManager.TAG, "[Copilot] dropped by capabilities.type != chat: " + CollectionsKt.joinToString$default(parsed.getDroppedByType(), ",", null, null, 0, null, null, 62, null));
                    }
                    if (parsed.getModels().isEmpty()) {
                        Log.e(CopilotOAuthManager.TAG, "[Copilot] model list is EMPTY after filtering — " + parsed.getTotalReturned() + " entries returned by /models");
                    }
                    models = parsed.getModels();
                }
                result = Result.m13175constructorimpl(models);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                result = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(result);
            if (it != null) {
                Log.e(CopilotOAuthManager.TAG, "[Copilot] /models fetch failed: " + it.getMessage());
            }
            return Result.m13181isFailureimpl(result) ? CollectionsKt.emptyList() : result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$2$lambda$1(CopilotDeviceFlow.CopilotModel it) {
            return it.getId();
        }
    }

    public final Object fetchModelsDetailed(Continuation<? super List<CopilotDeviceFlow.CopilotModel>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14062(null), continuation);
    }
}

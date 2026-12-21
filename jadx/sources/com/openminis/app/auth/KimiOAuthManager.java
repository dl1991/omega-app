package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.repository.ProviderRepository;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: KimiOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u000234B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u00052\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!H\u0002J\u000e\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020#H\u0086@¢\u0006\u0002\u0010'J\"\u0010(\u001a\u00020\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020+0*H\u0086@¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/H\u0002J\u000e\u00100\u001a\u000201H\u0086@¢\u0006\u0002\u0010$J\u0010\u00102\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010$R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001b¨\u00065"}, d2 = {"Lcom/openminis/app/auth/KimiOAuthManager;", "Lcom/openminis/app/auth/OAuthManager;", "context", "Landroid/content/Context;", "instanceId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "authURL", "getAuthURL", "()Ljava/lang/String;", "tokenURL", "getTokenURL", "clientId", "getClientId", "clientSecret", "getClientSecret", "callbackPort", "", "getCallbackPort", "()I", "redirectPath", "getRedirectPath", "scopes", "getScopes", "isLoginAvailable", "", "()Z", "postForm", "Lkotlin/Pair;", "Lorg/json/JSONObject;", ImagesContract.URL, "params", "", "requestDeviceAuthorization", "Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollForToken", "auth", "(Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performDeviceLogin", "onDeviceCode", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persistLoginSuccess", "result", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Success;", "refreshTokenClassified", "Lcom/openminis/app/auth/KimiOAuthManager$RefreshOutcome;", "validAccessToken", "Companion", "RefreshOutcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KimiOAuthManager extends OAuthManager {
    public static final int $stable = 0;
    public static final String OFFICIAL_CLIENT_ID = "17e5f671-d194-4dfb-9706-5516cb48c098";
    private static final long REFRESH_BUFFER_MS = 300000;
    private static final String TAG = "KimiOAuth";
    private final String authURL;
    private final int callbackPort;
    private final String clientSecret;
    private final String redirectPath;
    private final String scopes;
    private final String tokenURL;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, Mutex> refreshMutexes = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.openminis.app.auth.KimiOAuthManager$performDeviceLogin$1, reason: invalid class name */
    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.KimiOAuthManager", f = "KimiOAuthManager.kt", i = {0, 0, 1, 1}, l = {189, 191, 192}, m = "performDeviceLogin", n = {"this", "onDeviceCode", "this", "auth"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return KimiOAuthManager.this.performDeviceLogin(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KimiOAuthManager(Context context, String instanceId) {
        super(context, instanceId);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.authURL = KimiDeviceFlow.AUTH_HOST;
        this.tokenURL = KimiDeviceFlow.TOKEN_URL;
        this.redirectPath = "";
        this.scopes = "";
    }

    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H\u0002J:\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0086@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/auth/KimiOAuthManager$Companion;", "", "<init>", "()V", "TAG", "", "OFFICIAL_CLIENT_ID", "REFRESH_BUFFER_MS", "", "refreshMutexes", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "mutexFor", "instanceId", "login", "context", "Landroid/content/Context;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onDeviceCode", "Lkotlin/Function1;", "Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;", "", "(Landroid/content/Context;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Mutex mutexFor(String instanceId) {
            Object objPutIfAbsent;
            ConcurrentMap $this$getOrPut$iv = KimiOAuthManager.refreshMutexes;
            Object default$iv = $this$getOrPut$iv.get(instanceId);
            if (default$iv == null && (objPutIfAbsent = $this$getOrPut$iv.putIfAbsent(instanceId, (default$iv = MutexKt.Mutex$default(false, 1, null)))) != null) {
                default$iv = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(default$iv, "getOrPut(...)");
            return (Mutex) default$iv;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object login(Context context, String instanceId, ProviderRepository providerRepository, Function1<? super KimiDeviceFlow.DeviceAuthorization, Unit> function1, Continuation<? super String> continuation) {
            KimiOAuthManager$Companion$login$1 kimiOAuthManager$Companion$login$1;
            Object objPerformDeviceLogin;
            if (continuation instanceof KimiOAuthManager$Companion$login$1) {
                kimiOAuthManager$Companion$login$1 = (KimiOAuthManager$Companion$login$1) continuation;
                if ((kimiOAuthManager$Companion$login$1.label & Integer.MIN_VALUE) != 0) {
                    kimiOAuthManager$Companion$login$1.label -= Integer.MIN_VALUE;
                } else {
                    kimiOAuthManager$Companion$login$1 = new KimiOAuthManager$Companion$login$1(this, continuation);
                }
            } else {
                kimiOAuthManager$Companion$login$1 = new KimiOAuthManager$Companion$login$1(this, continuation);
            }
            Object $result = kimiOAuthManager$Companion$login$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (kimiOAuthManager$Companion$login$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    KimiOAuthManager manager = new KimiOAuthManager(context, instanceId);
                    kimiOAuthManager$Companion$login$1.L$0 = instanceId;
                    kimiOAuthManager$Companion$login$1.L$1 = providerRepository;
                    kimiOAuthManager$Companion$login$1.label = 1;
                    objPerformDeviceLogin = manager.performDeviceLogin(function1, kimiOAuthManager$Companion$login$1);
                    if (objPerformDeviceLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ProviderRepository providerRepository2 = (ProviderRepository) kimiOAuthManager$Companion$login$1.L$1;
                    instanceId = (String) kimiOAuthManager$Companion$login$1.L$0;
                    ResultKt.throwOnFailure($result);
                    providerRepository = providerRepository2;
                    objPerformDeviceLogin = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String token = (String) objPerformDeviceLogin;
            providerRepository.saveApiKey(instanceId, token);
            return token;
        }
    }

    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/auth/KimiOAuthManager$RefreshOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "INVALID_GRANT", "TRANSIENT", "NO_TOKEN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        String meta = null;
        try {
            Bundle bundle = getContext().getPackageManager().getApplicationInfo(getContext().getPackageName(), 128).metaData;
            if (bundle != null) {
                meta = bundle.getString("KimiOAuthClientID");
            }
        } catch (Exception e) {
        }
        return meta == null ? OFFICIAL_CLIENT_ID : meta;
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

    public final boolean isLoginAvailable() {
        return getClientId().length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, JSONObject> postForm(String url, Map<String, String> params) throws IOException {
        String body;
        JSONObject json;
        String formBody = CollectionsKt.joinToString$default(params.entrySet(), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.auth.KimiOAuthManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KimiOAuthManager.postForm$lambda$0((Map.Entry) obj);
            }
        }, 30, null);
        Request request = new Request.Builder().url(url).post(RequestBody.INSTANCE.create(formBody, MediaType.INSTANCE.get(ShareTarget.ENCODING_TYPE_URL_ENCODED))).build();
        Response response = getHttpClient().newCall(request).execute();
        int code = response.code();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (body = responseBodyBody.string()) == null) {
            body = "";
        }
        response.close();
        try {
            json = new JSONObject(body);
        } catch (Exception e) {
            json = new JSONObject();
        }
        return TuplesKt.to(Integer.valueOf(code), json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence postForm$lambda$0(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + Uri.encode((String) it.getValue());
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.KimiOAuthManager$requestDeviceAuthorization$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.KimiOAuthManager$requestDeviceAuthorization$2", f = "KimiOAuthManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super KimiDeviceFlow.DeviceAuthorization>, Object> {
        int label;

        C14172(Continuation<? super C14172> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KimiOAuthManager.this.new C14172(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super KimiDeviceFlow.DeviceAuthorization> continuation) {
            return ((C14172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (KimiOAuthManager.this.isLoginAvailable()) {
                        Log.i(KimiOAuthManager.TAG, "Requesting device authorization (instance: " + KimiOAuthManager.this.getInstanceId() + ")");
                        Pair pairPostForm = KimiOAuthManager.this.postForm(KimiDeviceFlow.DEVICE_AUTHORIZATION_URL, MapsKt.mapOf(TuplesKt.to("client_id", KimiOAuthManager.this.getClientId())));
                        int status = ((Number) pairPostForm.component1()).intValue();
                        JSONObject json = (JSONObject) pairPostForm.component2();
                        if (((200 > status || status >= 300) ? 0 : 1) == 0) {
                            String strOptString = json.optString("error_description", "");
                            if (strOptString.length() == 0) {
                                strOptString = json.optString("error", "device authorization failed");
                            }
                            String desc = strOptString;
                            Log.e(KimiOAuthManager.TAG, "device_authorization failed: " + desc);
                            throw new Exception("Kimi device authorization failed: " + desc);
                        }
                        KimiDeviceFlow.DeviceAuthorization deviceAuthorization = KimiDeviceFlow.INSTANCE.parseDeviceAuthorization(json);
                        if (deviceAuthorization == null) {
                            Exception exc = new Exception("Kimi device authorization response missing required fields");
                            OAuthManager.Companion companion = OAuthManager.INSTANCE;
                            String string = json.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            Log.e(KimiOAuthManager.TAG, "device_authorization parse failure: " + OAuthManager.Companion.sanitizeBody$default(companion, string, 0, 2, null));
                            throw exc;
                        }
                        return deviceAuthorization;
                    }
                    throw new Exception("Kimi login unavailable — client id override is empty");
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object requestDeviceAuthorization(Continuation<? super KimiDeviceFlow.DeviceAuthorization> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14172(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.KimiOAuthManager$pollForToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.KimiOAuthManager$pollForToken$2", f = "KimiOAuthManager.kt", i = {0, 0}, l = {154}, m = "invokeSuspend", n = {"deadline", "interval"}, s = {"J$0", "J$1"})
    static final class C14152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ KimiDeviceFlow.DeviceAuthorization $auth;
        long J$0;
        long J$1;
        int label;
        final /* synthetic */ KimiOAuthManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14152(KimiDeviceFlow.DeviceAuthorization deviceAuthorization, KimiOAuthManager kimiOAuthManager, Continuation<? super C14152> continuation) {
            super(2, continuation);
            this.$auth = deviceAuthorization;
            this.this$0 = kimiOAuthManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14152(this.$auth, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C14152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0047  */
        /* JADX WARN: Code duplicated, block: B:12:0x0058 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:24:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:26:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:27:0x0126  */
        /* JADX WARN: Code duplicated, block: B:29:0x012a  */
        /* JADX WARN: Code duplicated, block: B:31:0x012e  */
        /* JADX WARN: Code duplicated, block: B:33:0x0132  */
        /* JADX WARN: Code duplicated, block: B:35:0x0152  */
        /* JADX WARN: Code duplicated, block: B:37:0x0158  */
        /* JADX WARN: Code duplicated, block: B:39:0x0178  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0056 -> B:13:0x0059). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 424
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.auth.KimiOAuthManager.C14152.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object pollForToken(KimiDeviceFlow.DeviceAuthorization auth, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14152(auth, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object performDeviceLogin(Function1<? super KimiDeviceFlow.DeviceAuthorization, Unit> function1, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        KimiOAuthManager kimiOAuthManager;
        Object objRequestDeviceAuthorization;
        KimiDeviceFlow.DeviceAuthorization auth;
        MainCoroutineDispatcher main;
        AnonymousClass2 anonymousClass2;
        KimiDeviceFlow.DeviceAuthorization auth2;
        Object objPollForToken;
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
                kimiOAuthManager = this;
                anonymousClass1.L$0 = kimiOAuthManager;
                anonymousClass1.L$1 = function1;
                anonymousClass1.label = 1;
                objRequestDeviceAuthorization = kimiOAuthManager.requestDeviceAuthorization(anonymousClass1);
                if (objRequestDeviceAuthorization == coroutine_suspended) {
                    return coroutine_suspended;
                }
                auth = (KimiDeviceFlow.DeviceAuthorization) objRequestDeviceAuthorization;
                Log.i(TAG, "Device code issued — user_code=" + OAuthLogRedaction.INSTANCE.secret(auth.getUserCode()) + " interval=" + auth.getIntervalSeconds() + "s expires=" + auth.getExpiresInSeconds() + "s");
                main = Dispatchers.getMain();
                anonymousClass2 = new AnonymousClass2(function1, auth, null);
                anonymousClass1.L$0 = kimiOAuthManager;
                anonymousClass1.L$1 = auth;
                anonymousClass1.label = 2;
                if (BuildersKt.withContext(main, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                auth2 = auth;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objPollForToken = kimiOAuthManager.pollForToken(auth2, anonymousClass1);
                if (objPollForToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objPollForToken;
            case 1:
                function1 = (Function1) anonymousClass1.L$1;
                kimiOAuthManager = (KimiOAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objRequestDeviceAuthorization = $result;
                auth = (KimiDeviceFlow.DeviceAuthorization) objRequestDeviceAuthorization;
                Log.i(TAG, "Device code issued — user_code=" + OAuthLogRedaction.INSTANCE.secret(auth.getUserCode()) + " interval=" + auth.getIntervalSeconds() + "s expires=" + auth.getExpiresInSeconds() + "s");
                main = Dispatchers.getMain();
                anonymousClass2 = new AnonymousClass2(function1, auth, null);
                anonymousClass1.L$0 = kimiOAuthManager;
                anonymousClass1.L$1 = auth;
                anonymousClass1.label = 2;
                if (BuildersKt.withContext(main, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                auth2 = auth;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objPollForToken = kimiOAuthManager.pollForToken(auth2, anonymousClass1);
                if (objPollForToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objPollForToken;
            case 2:
                auth2 = (KimiDeviceFlow.DeviceAuthorization) anonymousClass1.L$1;
                kimiOAuthManager = (KimiOAuthManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objPollForToken = kimiOAuthManager.pollForToken(auth2, anonymousClass1);
                if (objPollForToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objPollForToken;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.KimiOAuthManager$performDeviceLogin$2, reason: invalid class name */
    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.KimiOAuthManager$performDeviceLogin$2", f = "KimiOAuthManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ KimiDeviceFlow.DeviceAuthorization $auth;
        final /* synthetic */ Function1<KimiDeviceFlow.DeviceAuthorization, Unit> $onDeviceCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super KimiDeviceFlow.DeviceAuthorization, Unit> function1, KimiDeviceFlow.DeviceAuthorization deviceAuthorization, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onDeviceCode = function1;
            this.$auth = deviceAuthorization;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onDeviceCode, this.$auth, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$onDeviceCode.invoke(this.$auth);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persistLoginSuccess(KimiDeviceFlow.PollResult.Success result) throws JSONException {
        JSONObject json = new JSONObject();
        json.put("access_token", result.getAccessToken());
        String it = result.getRefreshToken();
        if (it != null) {
            json.put("refresh_token", it);
        }
        Long expiresInSeconds = result.getExpiresInSeconds();
        if (expiresInSeconds != null) {
            json.put("expire_at", System.currentTimeMillis() + (((long) 1000) * expiresInSeconds.longValue()));
        }
        json.put("device_id", UUID.randomUUID().toString());
        json.put("last_refresh", System.currentTimeMillis());
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        saveOAuthString("tokens", string);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.KimiOAuthManager$refreshTokenClassified$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/auth/KimiOAuthManager$RefreshOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.KimiOAuthManager$refreshTokenClassified$2", f = "KimiOAuthManager.kt", i = {0}, l = {315}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C14162 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RefreshOutcome>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C14162(Continuation<? super C14162> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KimiOAuthManager.this.new C14162(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RefreshOutcome> continuation) {
            return ((C14162) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0240 A[Catch: all -> 0x0248, Exception -> 0x024c, TRY_LEAVE, TryCatch #12 {Exception -> 0x024c, all -> 0x0248, blocks: (B:71:0x0176, B:73:0x017c, B:78:0x01cd, B:84:0x01ee, B:86:0x01fe, B:93:0x0215, B:95:0x021b, B:96:0x021f, B:98:0x022b, B:99:0x0234, B:100:0x0240), top: B:131:0x011f }] */
        /* JADX WARN: Code duplicated, block: B:66:0x015c A[Catch: all -> 0x01c1, Exception -> 0x01c8, TRY_ENTER, TryCatch #13 {Exception -> 0x01c8, all -> 0x01c1, blocks: (B:49:0x0121, B:54:0x0138, B:67:0x015f, B:69:0x016b, B:66:0x015c), top: B:129:0x0121 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x01cd A[Catch: all -> 0x0248, Exception -> 0x024c, TryCatch #12 {Exception -> 0x024c, all -> 0x0248, blocks: (B:71:0x0176, B:73:0x017c, B:78:0x01cd, B:84:0x01ee, B:86:0x01fe, B:93:0x0215, B:95:0x021b, B:96:0x021f, B:98:0x022b, B:99:0x0234, B:100:0x0240), top: B:131:0x011f }] */
        /* JADX WARN: Code duplicated, block: B:93:0x0215 A[Catch: all -> 0x0248, Exception -> 0x024c, TryCatch #12 {Exception -> 0x024c, all -> 0x0248, blocks: (B:71:0x0176, B:73:0x017c, B:78:0x01cd, B:84:0x01ee, B:86:0x01fe, B:93:0x0215, B:95:0x021b, B:96:0x021f, B:98:0x022b, B:99:0x0234, B:100:0x0240), top: B:131:0x011f }] */
        /* JADX WARN: Code duplicated, block: B:95:0x021b A[Catch: all -> 0x0248, Exception -> 0x024c, TryCatch #12 {Exception -> 0x024c, all -> 0x0248, blocks: (B:71:0x0176, B:73:0x017c, B:78:0x01cd, B:84:0x01ee, B:86:0x01fe, B:93:0x0215, B:95:0x021b, B:96:0x021f, B:98:0x022b, B:99:0x0234, B:100:0x0240), top: B:131:0x011f }] */
        /* JADX WARN: Code duplicated, block: B:98:0x022b A[Catch: all -> 0x0248, Exception -> 0x024c, TryCatch #12 {Exception -> 0x024c, all -> 0x0248, blocks: (B:71:0x0176, B:73:0x017c, B:78:0x01cd, B:84:0x01ee, B:86:0x01fe, B:93:0x0215, B:95:0x021b, B:96:0x021f, B:98:0x022b, B:99:0x0234, B:100:0x0240), top: B:131:0x011f }] */
        /* JADX WARN: Code duplicated, block: B:99:0x0234 A[Catch: all -> 0x0248, Exception -> 0x024c, TryCatch #12 {Exception -> 0x024c, all -> 0x0248, blocks: (B:71:0x0176, B:73:0x017c, B:78:0x01cd, B:84:0x01ee, B:86:0x01fe, B:93:0x0215, B:95:0x021b, B:96:0x021f, B:98:0x022b, B:99:0x0234, B:100:0x0240), top: B:131:0x011f }] */
        /* JADX WARN: Instruction removed from duplicated block: B:78:0x01cd, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r20v0 */
        /* JADX WARN: Type inference failed for: r20v1, types: [long] */
        /* JADX WARN: Type inference failed for: r20v14 */
        /* JADX WARN: Type inference failed for: r20v16 */
        /* JADX WARN: Type inference failed for: r20v17 */
        /* JADX WARN: Type inference failed for: r20v18 */
        /* JADX WARN: Type inference failed for: r20v19 */
        /* JADX WARN: Type inference failed for: r20v20 */
        /* JADX WARN: Type inference failed for: r20v21 */
        /* JADX WARN: Type inference failed for: r20v22 */
        /* JADX WARN: Type inference failed for: r20v23 */
        /* JADX WARN: Type inference failed for: r20v3 */
        /* JADX WARN: Type inference failed for: r20v4 */
        /* JADX WARN: Type inference failed for: r20v6 */
        /* JADX WARN: Type inference failed for: r20v8 */
        /* JADX WARN: Type inference failed for: r20v9 */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r9v11 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v5 */
        /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2;
            Object obj3;
            Object obj4;
            KimiOAuthManager kimiOAuthManager;
            ?? r11;
            ?? r9;
            RefreshOutcome refreshOutcome;
            Object obj5;
            String strOptString;
            KimiDeviceFlow kimiDeviceFlow;
            ?? r20;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Mutex mutexMutexFor = KimiOAuthManager.INSTANCE.mutexFor(KimiOAuthManager.this.getInstanceId());
                    KimiOAuthManager kimiOAuthManager2 = KimiOAuthManager.this;
                    Mutex mutex = mutexMutexFor;
                    this.L$0 = mutex;
                    this.L$1 = kimiOAuthManager2;
                    this.label = 1;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj;
                    obj3 = null;
                    obj4 = null;
                    kimiOAuthManager = kimiOAuthManager2;
                    r11 = mutex;
                    break;
                case 1:
                    obj2 = obj;
                    obj3 = null;
                    kimiOAuthManager = (KimiOAuthManager) this.L$1;
                    obj4 = null;
                    Mutex mutex2 = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj2);
                    r11 = mutex2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                JSONObject jSONObjectLoadStoredTokens = kimiOAuthManager.loadStoredTokens();
                try {
                    if (jSONObjectLoadStoredTokens == null) {
                        refreshOutcome = RefreshOutcome.NO_TOKEN;
                        r20 = obj4;
                    } else {
                        String strOptString2 = jSONObjectLoadStoredTokens.optString("refresh_token", "");
                        if (strOptString2.length() == 0) {
                            refreshOutcome = RefreshOutcome.NO_TOKEN;
                            r20 = obj4;
                        } else {
                            String str = strOptString2;
                            KimiOAuthManager kimiOAuthManager3 = kimiOAuthManager;
                            long jOptLong = jSONObjectLoadStoredTokens.optLong("expire_at", 0L);
                            JSONObject jSONObjectLoadStoredTokens2 = kimiOAuthManager3.loadStoredTokens();
                            ?? OptLong = jSONObjectLoadStoredTokens2 != null ? jSONObjectLoadStoredTokens2.optLong("expire_at", 0L) : 0;
                            if (OptLong <= jOptLong || OptLong <= System.currentTimeMillis()) {
                                try {
                                    String tokenURL = kimiOAuthManager3.getTokenURL();
                                    Pair[] pairArr = new Pair[3];
                                    pairArr[0] = TuplesKt.to("grant_type", "refresh_token");
                                    boolean z = true;
                                    pairArr[1] = TuplesKt.to("refresh_token", str);
                                    try {
                                        pairArr[2] = TuplesKt.to("client_id", kimiOAuthManager3.getClientId());
                                        Pair pairPostForm = kimiOAuthManager3.postForm(tokenURL, MapsKt.mapOf(pairArr));
                                        int iIntValue = ((Number) pairPostForm.component1()).intValue();
                                        JSONObject jSONObject = (JSONObject) pairPostForm.component2();
                                        try {
                                            if (200 <= iIntValue && iIntValue < 300) {
                                                try {
                                                    String strOptString3 = jSONObject.optString("access_token", "");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                                    if (strOptString3.length() > 0) {
                                                        if (jSONObject.has("refresh_token")) {
                                                            try {
                                                                String strOptString4 = jSONObject.optString("refresh_token");
                                                                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                                                if (strOptString4.length() == 0) {
                                                                    jSONObject.put("refresh_token", str);
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                OptLong = obj4;
                                                                try {
                                                                    Log.w(KimiOAuthManager.TAG, "Token refresh transient error — keeping token: " + e.getMessage());
                                                                    refreshOutcome = RefreshOutcome.TRANSIENT;
                                                                    r20 = OptLong;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    r9 = OptLong;
                                                                    r11.unlock(r9);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                r9 = obj4;
                                                                r11.unlock(r9);
                                                                throw th;
                                                            }
                                                        } else {
                                                            jSONObject.put("refresh_token", str);
                                                        }
                                                        long jOptLong2 = jSONObject.optLong("expires_in", 0L);
                                                        if (jOptLong2 > 0) {
                                                            jSONObject.put("expire_at", System.currentTimeMillis() + (((long) 1000) * jOptLong2));
                                                        }
                                                        jSONObject.put("device_id", jSONObjectLoadStoredTokens.optString("device_id", UUID.randomUUID().toString()));
                                                        jSONObject.put("last_refresh", System.currentTimeMillis());
                                                        String string = jSONObject.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                        kimiOAuthManager3.saveOAuthString("tokens", string);
                                                        Log.i(KimiOAuthManager.TAG, "Token refresh successful (expires in " + jOptLong2 + "s)");
                                                        refreshOutcome = RefreshOutcome.SUCCESS;
                                                        r20 = obj4;
                                                    } else {
                                                        obj5 = obj4;
                                                        String string2 = jSONObject.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                        String lowerCase = string2.toLowerCase(Locale.ROOT);
                                                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                                        if (iIntValue != 400 && iIntValue != 401 && iIntValue != 403 && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "invalid_grant", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "refresh_token_reused", false, 2, (Object) null)) {
                                                            z = false;
                                                        }
                                                        if (z) {
                                                            JSONObject jSONObjectLoadStoredTokens3 = kimiOAuthManager3.loadStoredTokens();
                                                            strOptString = jSONObjectLoadStoredTokens3 != null ? jSONObjectLoadStoredTokens3.optString("refresh_token", "") : null;
                                                            kimiDeviceFlow = KimiDeviceFlow.INSTANCE;
                                                            Intrinsics.checkNotNull(str);
                                                            if (kimiDeviceFlow.shouldDeleteAfterInvalidGrant(str, strOptString)) {
                                                                Log.e(KimiOAuthManager.TAG, "Refresh token invalid — marking for re-login, credentials kept");
                                                                kimiOAuthManager3.markNeedsReauth(str);
                                                                refreshOutcome = RefreshOutcome.INVALID_GRANT;
                                                                r20 = obj5;
                                                            } else {
                                                                Log.w(KimiOAuthManager.TAG, "Stale invalid_grant ignored — refresh token was rotated concurrently; keeping new credentials");
                                                                refreshOutcome = RefreshOutcome.SUCCESS;
                                                                r20 = obj5;
                                                            }
                                                        } else {
                                                            Log.w(KimiOAuthManager.TAG, "Token refresh transient failure — keeping token");
                                                            refreshOutcome = RefreshOutcome.TRANSIENT;
                                                            r20 = obj5;
                                                        }
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    OptLong = obj4;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    r9 = obj4;
                                                }
                                            } else {
                                                obj5 = obj4;
                                                String string3 = jSONObject.toString();
                                                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                                String lowerCase2 = string3.toLowerCase(Locale.ROOT);
                                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                                if (iIntValue != 400) {
                                                    z = false;
                                                }
                                                if (z) {
                                                    JSONObject jSONObjectLoadStoredTokens4 = kimiOAuthManager3.loadStoredTokens();
                                                    if (jSONObjectLoadStoredTokens4 != null) {
                                                    }
                                                    kimiDeviceFlow = KimiDeviceFlow.INSTANCE;
                                                    Intrinsics.checkNotNull(str);
                                                    if (kimiDeviceFlow.shouldDeleteAfterInvalidGrant(str, strOptString)) {
                                                        Log.w(KimiOAuthManager.TAG, "Stale invalid_grant ignored — refresh token was rotated concurrently; keeping new credentials");
                                                        refreshOutcome = RefreshOutcome.SUCCESS;
                                                        r20 = obj5;
                                                    } else {
                                                        Log.e(KimiOAuthManager.TAG, "Refresh token invalid — marking for re-login, credentials kept");
                                                        kimiOAuthManager3.markNeedsReauth(str);
                                                        refreshOutcome = RefreshOutcome.INVALID_GRANT;
                                                        r20 = obj5;
                                                    }
                                                } else {
                                                    Log.w(KimiOAuthManager.TAG, "Token refresh transient failure — keeping token");
                                                    refreshOutcome = RefreshOutcome.TRANSIENT;
                                                    r20 = obj5;
                                                }
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            r9 = OptLong;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        OptLong = obj4;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        r9 = obj4;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    OptLong = obj4;
                                } catch (Throwable th6) {
                                    th = th6;
                                    r9 = obj4;
                                }
                            } else {
                                Log.d(KimiOAuthManager.TAG, "Refresh skipped — fresher token already present (coalesced)");
                                refreshOutcome = RefreshOutcome.SUCCESS;
                                r20 = obj4;
                            }
                        }
                    }
                    r11.unlock(r20);
                    return refreshOutcome;
                } catch (Throwable th7) {
                    th = th7;
                    r9 = obj4;
                }
            } catch (Throwable th8) {
                th = th8;
                r9 = obj4;
            }
        }
    }

    public final Object refreshTokenClassified(Continuation<? super RefreshOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14162(null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.auth.KimiOAuthManager$validAccessToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KimiOAuthManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.KimiOAuthManager$validAccessToken$2", f = "KimiOAuthManager.kt", i = {0, 0, 0}, l = {299}, m = "invokeSuspend", n = {HelperHandoff.KEY_TOKEN, "expireAt", MainScreenWatch.KEY_NOW}, s = {"L$0", "J$0", "J$1"})
    static final class C14182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        long J$0;
        long J$1;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.auth.KimiOAuthManager$validAccessToken$2$WhenMappings */
        /* JADX INFO: compiled from: KimiOAuthManager.kt */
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

        C14182(Continuation<? super C14182> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KimiOAuthManager.this.new C14182(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C14182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String token;
            long now;
            Object $result;
            long expireAt;
            String strOptString;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String it = KimiOAuthManager.this.loadManualBearerToken();
                    if (it != null) {
                        if (!(it.length() > 0)) {
                            it = null;
                        }
                        if (it != null) {
                            return it;
                        }
                    }
                    JSONObject stored = KimiOAuthManager.this.loadStoredTokens();
                    if (stored == null) {
                        return null;
                    }
                    String strOptString2 = stored.optString("access_token", "");
                    if (strOptString2.length() == 0) {
                        return null;
                    }
                    token = strOptString2;
                    long expireAt2 = stored.optLong("expire_at", 0L);
                    now = System.currentTimeMillis();
                    String strOptString3 = stored.optString("refresh_token", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    boolean needsRefresh = (strOptString3.length() > 0) && expireAt2 > 0 && expireAt2 - now <= 300000;
                    if (!needsRefresh) {
                        return token;
                    }
                    this.L$0 = token;
                    this.J$0 = expireAt2;
                    this.J$1 = now;
                    this.label = 1;
                    Object objRefreshTokenClassified = KimiOAuthManager.this.refreshTokenClassified(this);
                    if (objRefreshTokenClassified == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRefreshTokenClassified;
                    expireAt = expireAt2;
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
                    JSONObject jSONObjectLoadStoredTokens = KimiOAuthManager.this.loadStoredTokens();
                    if (jSONObjectLoadStoredTokens == null || (strOptString = jSONObjectLoadStoredTokens.optString("access_token", "")) == null) {
                        return null;
                    }
                    String str = strOptString;
                    return str.length() == 0 ? null : str;
                case 2:
                    return null;
                case 3:
                    if (1 <= expireAt && expireAt <= now) {
                        return null;
                    }
                    return token;
                case 4:
                    return null;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // com.openminis.app.auth.OAuthManager
    public Object validAccessToken(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14182(null), continuation);
    }
}

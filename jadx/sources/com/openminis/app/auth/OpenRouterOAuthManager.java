package com.openminis.app.auth;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.network.NetworkHttp;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenRouterOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J \u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/auth/OpenRouterOAuthManager;", "", "<init>", "()V", "TAG", "", "AUTH_BASE_URL", "KEYS_URL", "CALLBACK_PORT", "", "FALLBACK_PORTS", "", "callbackServer", "Lcom/openminis/app/auth/OAuthCallbackServer;", "login", "context", "Landroid/content/Context;", "instanceId", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroid/content/Context;Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthenticated", "", "logout", "", "generatePKCE", "Lkotlin/Pair;", "standardBase64ToUrlSafe", "bytes", "", "client", "Lokhttp3/OkHttpClient;", "exchangeCode", "code", "verifier", "netTag", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenRouterOAuthManager {
    private static final String AUTH_BASE_URL = "https://openrouter.ai/auth";
    private static final int CALLBACK_PORT = 3000;
    private static final String KEYS_URL = "https://openrouter.ai/api/v1/auth/keys";
    private static final String TAG = "OpenRouterOAuth";
    private static OAuthCallbackServer callbackServer;
    public static final OpenRouterOAuthManager INSTANCE = new OpenRouterOAuthManager();
    private static final List<Integer> FALLBACK_PORTS = CollectionsKt.listOf((Object[]) new Integer[]{3001, 3002});
    private static final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.auth.OpenRouterOAuthManager$login$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenRouterOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.OpenRouterOAuthManager", f = "OpenRouterOAuthManager.kt", i = {0, 0}, l = {59}, m = "login", n = {"instanceId", "providerRepository"}, s = {"L$0", "L$1"})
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
            return OpenRouterOAuthManager.this.login(null, null, null, this);
        }
    }

    private OpenRouterOAuthManager() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object login(Context context, String instanceId, ProviderRepository providerRepository, Continuation<? super String> continuation) throws NoSuchAlgorithmException {
        AnonymousClass1 anonymousClass1;
        Object objWithContext;
        String instanceId2;
        ProviderRepository providerRepository2;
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
                Log.i(TAG, "=== OpenRouter OAuth login started (instance: " + instanceId + ") ===");
                OAuthCallbackServer oAuthCallbackServer = callbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                callbackServer = null;
                Pair<String, String> pairGeneratePKCE = generatePKCE();
                String verifier = pairGeneratePKCE.component1();
                String challenge = pairGeneratePKCE.component2();
                Log.i(TAG, "PKCE generated — verifier length: " + verifier.length());
                CoroutineDispatcher io2 = Dispatchers.getIO();
                OpenRouterOAuthManager$login$apiKey$1 openRouterOAuthManager$login$apiKey$1 = new OpenRouterOAuthManager$login$apiKey$1(verifier, instanceId, challenge, context, null);
                anonymousClass1.L$0 = instanceId;
                anonymousClass1.L$1 = providerRepository;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io2, openRouterOAuthManager$login$apiKey$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instanceId2 = instanceId;
                providerRepository2 = providerRepository;
                break;
                break;
            case 1:
                providerRepository2 = (ProviderRepository) anonymousClass1.L$1;
                instanceId2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String apiKey = (String) objWithContext;
        providerRepository2.saveApiKey(instanceId2, apiKey);
        Log.i(TAG, "=== OpenRouter OAuth login complete (instance: " + instanceId2 + ") ===");
        return apiKey;
    }

    public final boolean isAuthenticated(String instanceId, ProviderRepository providerRepository) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        return providerRepository.loadApiKey(instanceId) != null;
    }

    public final void logout(String instanceId, ProviderRepository providerRepository) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        providerRepository.deleteApiKey(instanceId);
        Log.i(TAG, "Logout — cleared API key (instance: " + instanceId + ")");
    }

    private final Pair<String, String> generatePKCE() throws NoSuchAlgorithmException {
        byte[] bytes = new byte[96];
        new SecureRandom().nextBytes(bytes);
        String verifier = standardBase64ToUrlSafe(bytes);
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes2 = verifier.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byte[] hash = messageDigest.digest(bytes2);
        Intrinsics.checkNotNull(hash);
        String challenge = standardBase64ToUrlSafe(hash);
        Log.d(TAG, "PKCE verifier " + OAuthLogRedaction.INSTANCE.secret(verifier));
        Log.d(TAG, "PKCE challenge " + OAuthLogRedaction.INSTANCE.secret(challenge));
        return TuplesKt.to(verifier, challenge);
    }

    private final String standardBase64ToUrlSafe(byte[] bytes) {
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strEncodeToString, '+', Soundex.SILENT_MARKER, false, 4, (Object) null), IOUtils.DIR_SEPARATOR_UNIX, '_', false, 4, (Object) null), "=", "", false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exchangeCode(String code, String verifier, String netTag) throws Exception {
        String responseBody;
        JSONObject body = new JSONObject();
        body.put("code", code);
        body.put("code_verifier", verifier);
        body.put("code_challenge_method", "S256");
        Log.d(TAG, "Exchange request: code=" + OAuthLogRedaction.INSTANCE.secret(code) + " verifier=" + OAuthLogRedaction.INSTANCE.secret(verifier));
        Request.Builder builderUrl = new Request.Builder().url("https://openrouter.ai/api/v1/auth/keys");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request request = builderUrl.post(companion.create(string, MediaType.INSTANCE.get("application/json"))).header(HttpHeaders.CONTENT_TYPE, "application/json").header("HTTP-Referer", "https://github.com/OpenMinis/OpenMinis").header("X-Title", "OmegaBot").build();
        Response response = NetworkHttp.INSTANCE.client(netTag, client).newCall(request).execute();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (responseBody = responseBodyBody.string()) == null) {
            responseBody = "";
        }
        Log.i(TAG, "Response status: " + response.code());
        Log.d(TAG, "Response body received (len=" + responseBody.length() + ")");
        if (!response.isSuccessful()) {
            throw new Exception("OpenRouter key exchange failed (" + response.code() + "): " + responseBody);
        }
        JSONObject json = new JSONObject(responseBody);
        String string2 = json.getString("key");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }
}

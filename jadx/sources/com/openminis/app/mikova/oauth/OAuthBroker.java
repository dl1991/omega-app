package com.openminis.app.mikova.oauth;

import android.content.Context;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.auth.OAuthCallbackError;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.mibot.vault.Pkce;
import com.openminis.app.mikova.accounts.AccountStore;
import com.openminis.app.mikova.accounts.ConnectedAccount;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OAuthBroker.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nJ(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\nJ4\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/mikova/oauth/OAuthBroker;", "", "context", "Landroid/content/Context;", "store", "Lcom/openminis/app/mikova/accounts/AccountStore;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/mikova/accounts/AccountStore;)V", "beginAuthorize", "Lkotlin/Pair;", "", "provider", "Lcom/openminis/app/mikova/oauth/OAuthProvider;", "matchCallback", "Lcom/openminis/app/mibot/vault/Pkce$Callback;", ImagesContract.URL, "exchange", "Lcom/openminis/app/mikova/oauth/TokenResult;", "code", "codeVerifier", "(Lcom/openminis/app/mikova/oauth/OAuthProvider;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToken", "Lcom/openminis/app/mikova/accounts/ConnectedAccount;", HelperHandoff.KEY_TOKEN, "displayName", "runLoopbackFlow", "onStep", "Lkotlin/Function1;", "", "deadlineMs", "", "(Lcom/openminis/app/mikova/oauth/OAuthProvider;Lkotlin/jvm/functions/Function1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enc", "s", "parseForm", "Lorg/json/JSONObject;", "text", "OAuthError", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthBroker {
    private static volatile OAuthBroker shared;
    private final Context context;
    private final AccountStore store;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mikova.oauth.OAuthBroker$runLoopbackFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthBroker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.oauth.OAuthBroker", f = "OAuthBroker.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {240, 245, 246}, m = "runLoopbackFlow", n = {"this", "provider", "onStep", "verifier", "callbacks", "server", "deadlineMs", "t0", "this", "provider", "onStep", "verifier", "server", "code", "this", "provider", "onStep", "server"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OAuthBroker.this.runLoopbackFlow(null, null, 0L, this);
        }
    }

    public OAuthBroker(Context context, AccountStore store) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        this.context = context;
        this.store = store;
    }

    /* JADX INFO: compiled from: OAuthBroker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mikova/oauth/OAuthBroker$OAuthError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OAuthError extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OAuthError(String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public final Pair<String, String> beginAuthorize(OAuthProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Pkce pkce = Pkce.INSTANCE;
        byte[] it = new byte[64];
        new SecureRandom().nextBytes(it);
        String verifier = pkce.verifier(it);
        Pkce pkce2 = Pkce.INSTANCE;
        byte[] it2 = new byte[32];
        new SecureRandom().nextBytes(it2);
        String state = pkce2.verifier(it2);
        StringBuilder $this$beginAuthorize_u24lambda_u242 = new StringBuilder();
        $this$beginAuthorize_u24lambda_u242.append(provider.getAuthorizeUrl());
        $this$beginAuthorize_u24lambda_u242.append(StringsKt.contains$default((CharSequence) provider.getAuthorizeUrl(), '?', false, 2, (Object) null) ? Typography.amp : '?');
        $this$beginAuthorize_u24lambda_u242.append("client_id=").append(enc(provider.getClientId()));
        $this$beginAuthorize_u24lambda_u242.append("&redirect_uri=").append(enc(provider.getRedirectUri()));
        $this$beginAuthorize_u24lambda_u242.append("&response_type=code");
        if (!StringsKt.isBlank(provider.getScopes())) {
            $this$beginAuthorize_u24lambda_u242.append("&scope=").append(enc(provider.getScopes()));
        }
        $this$beginAuthorize_u24lambda_u242.append("&state=").append(enc(state));
        if (provider.getUsePkce()) {
            $this$beginAuthorize_u24lambda_u242.append("&code_challenge=").append(enc(Pkce.INSTANCE.challengeS256(verifier)));
            $this$beginAuthorize_u24lambda_u242.append("&code_challenge_method=S256");
        }
        $this$beginAuthorize_u24lambda_u242.append("&access_type=offline");
        String url = $this$beginAuthorize_u24lambda_u242.toString();
        return TuplesKt.to(url, verifier);
    }

    public final Pkce.Callback matchCallback(OAuthProvider provider, String url) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return Pkce.INSTANCE.parseCallback(url, provider.getRedirectUri());
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.oauth.OAuthBroker$exchange$2, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthBroker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mikova/oauth/TokenResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.oauth.OAuthBroker$exchange$2", f = "OAuthBroker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TokenResult>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $codeVerifier;
        final /* synthetic */ OAuthProvider $provider;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OAuthBroker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OAuthProvider oAuthProvider, OAuthBroker oAuthBroker, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$provider = oAuthProvider;
            this.this$0 = oAuthBroker;
            this.$code = str;
            this.$codeVerifier = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$provider, this.this$0, this.$code, this.$codeVerifier, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TokenResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, IOException {
            String text;
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    JSONObject body = new JSONObject();
                    String str = this.$code;
                    OAuthProvider oAuthProvider = this.$provider;
                    String str2 = this.$codeVerifier;
                    body.put("grant_type", "authorization_code");
                    body.put("code", str);
                    body.put("redirect_uri", oAuthProvider.getRedirectUri());
                    body.put("client_id", oAuthProvider.getClientId());
                    boolean z = true;
                    if (oAuthProvider.getUsePkce()) {
                        String str3 = str2;
                        if (!(str3 == null || StringsKt.isBlank(str3))) {
                            body.put("code_verifier", str2);
                        }
                    }
                    String clientSecret = oAuthProvider.getClientSecret();
                    if (!(clientSecret == null || StringsKt.isBlank(clientSecret))) {
                        body.put("client_secret", oAuthProvider.getClientSecret());
                    }
                    URLConnection uRLConnectionOpenConnection = new URL(this.$provider.getTokenUrl()).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
                    conn.setRequestMethod(ShareTarget.METHOD_POST);
                    conn.setDoOutput(true);
                    conn.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
                    conn.setReadTimeout(20000);
                    conn.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
                    conn.setRequestProperty(HttpHeaders.ACCEPT, "application/json");
                    try {
                        OutputStream it = conn.getOutputStream();
                        try {
                            String string = body.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            byte[] bytes = string.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            it.write(bytes);
                            Unit unit = Unit.INSTANCE;
                            Object obj2 = null;
                            CloseableKt.closeFinally(it, null);
                            int rc = conn.getResponseCode();
                            InputStream inputStream = 200 <= rc && rc < 300 ? conn.getInputStream() : conn.getErrorStream();
                            if (inputStream != null) {
                                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                                BufferedReader it2 = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                                try {
                                    text = TextStreamsKt.readText(it2);
                                    CloseableKt.closeFinally(it2, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(it2, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                text = null;
                            }
                            String str4 = "";
                            if (text == null) {
                                text = "";
                            }
                            String text2 = text;
                            if (!(200 <= rc && rc < 300)) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    JSONObject jSONObjectOptJSONObject = new JSONObject(text2).optJSONObject("error");
                                    objM13175constructorimpl = Result.m13175constructorimpl(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null);
                                    break;
                                } catch (Throwable th3) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                }
                                if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    obj2 = objM13175constructorimpl;
                                }
                                String str5 = (String) obj2;
                                if (str5 != null) {
                                    str4 = str5;
                                }
                                String msg = str4;
                                throw new OAuthError(StringsKt.trim((CharSequence) ("token HTTP " + rc + StringUtils.SPACE + StringsKt.take(msg, 120))).toString());
                            }
                            JSONObject json = StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) text2).toString(), "{", false, 2, (Object) null) ? new JSONObject(text2) : this.this$0.parseForm(text2);
                            String it3 = json.optString("access_token");
                            Intrinsics.checkNotNull(it3);
                            String str6 = !StringsKt.isBlank(it3) ? it3 : null;
                            if (str6 == null) {
                                throw new OAuthError("token 响应缺少 access_token");
                            }
                            String it4 = json.optString("refresh_token");
                            Intrinsics.checkNotNull(it4);
                            String str7 = !StringsKt.isBlank(it4) ? it4 : null;
                            long jOptLong = json.optLong("expires_in", 0L);
                            String it5 = json.optString("scope");
                            Intrinsics.checkNotNull(it5);
                            if (StringsKt.isBlank(it5)) {
                                z = false;
                            }
                            obj2 = z ? it5 : null;
                            TokenResult tokenResult = new TokenResult(str6, str7, jOptLong, obj2 == null ? this.$provider.getScopes() : obj2);
                            conn.disconnect();
                            return tokenResult;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                CloseableKt.closeFinally(it, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        conn.disconnect();
                        throw th6;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object exchange(OAuthProvider provider, String code, String codeVerifier, Continuation<? super TokenResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(provider, this, code, codeVerifier, null), continuation);
    }

    public final ConnectedAccount saveToken(OAuthProvider provider, TokenResult token, String displayName) throws JSONException {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(token, "token");
        JSONObject payload = new JSONObject();
        payload.put("access_token", token.getAccessToken());
        String it = token.getRefreshToken();
        if (it != null) {
            payload.put("refresh_token", it);
        }
        payload.put("expires_in", token.getExpiresInSeconds());
        if (!StringsKt.isBlank(token.getScope())) {
            payload.put("scope", token.getScope());
        }
        AccountStore accountStore = this.store;
        String strNewId = this.store.newId();
        String id = provider.getId();
        String string = StringsKt.trim((CharSequence) (displayName == null ? "" : displayName)).toString();
        if (StringsKt.isBlank(string)) {
            string = provider.getName();
        }
        String str = string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) token.getScope(), new char[]{' ', AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        ArrayList arrayList = (List) destination$iv$iv2;
        AccountStore accountStore2 = this.store;
        String string2 = payload.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return accountStore.add(new ConnectedAccount(strNewId, id, str, jCurrentTimeMillis, arrayList, accountStore2.seal(string2), HelperHandoff.KEY_TOKEN, token.getExpiresInSeconds() > 0 ? System.currentTimeMillis() + (token.getExpiresInSeconds() * ((long) 1000)) : 0L));
    }

    public static /* synthetic */ Object runLoopbackFlow$default(OAuthBroker oAuthBroker, OAuthProvider oAuthProvider, Function1 function1, long j, Continuation continuation, int i, Object obj) {
        long j2;
        if ((i & 4) == 0) {
            j2 = j;
        } else {
            j2 = 600000;
        }
        return oAuthBroker.runLoopbackFlow(oAuthProvider, function1, j2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0122 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #1 {all -> 0x0208, blocks: (B:31:0x0118, B:33:0x0122, B:42:0x0162, B:43:0x0169, B:44:0x016a, B:46:0x0172, B:49:0x0179, B:50:0x019b, B:51:0x019c, B:53:0x01a2, B:70:0x0200, B:71:0x0207), top: B:82:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0148  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [com.openminis.app.auth.OAuthCallbackServer] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0148 -> B:87:0x0151). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runLoopbackFlow(com.openminis.app.mikova.oauth.OAuthProvider r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, long r23, kotlin.coroutines.Continuation<? super com.openminis.app.mikova.accounts.ConnectedAccount> r25) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mikova.oauth.OAuthBroker.runLoopbackFlow(com.openminis.app.mikova.oauth.OAuthProvider, kotlin.jvm.functions.Function1, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runLoopbackFlow$lambda$8(Channel $callbacks, OAuthCallbackError err) {
        Intrinsics.checkNotNullParameter(err, "err");
        String description = err.getDescription();
        if (description == null) {
            description = err.getError();
        }
        $callbacks.mo14678trySendJP2dKIU(new Pkce.Callback(null, null, description));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runLoopbackFlow$lambda$9(Channel $callbacks, String code, String state) {
        Intrinsics.checkNotNullParameter(code, "code");
        $callbacks.mo14678trySendJP2dKIU(new Pkce.Callback(code, state, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.oauth.OAuthBroker$runLoopbackFlow$4, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthBroker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/vault/Pkce$Callback;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.oauth.OAuthBroker$runLoopbackFlow$4", f = "OAuthBroker.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pkce.Callback>, Object> {
        final /* synthetic */ Channel<Pkce.Callback> $callbacks;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Channel<Pkce.Callback> channel, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$callbacks = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$callbacks, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pkce.Callback> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objReceive = this.$callbacks.receive(this);
                    return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final String enc(String s) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(s, ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject parseForm(String text) throws JSONException, UnsupportedEncodingException {
        JSONObject $this$parseForm_u24lambda_u2412 = new JSONObject();
        int i = 0;
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) text, new char[]{Typography.amp}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            int i2 = i;
            if (StringsKt.contains$default((CharSequence) it, '=', false, 2, (Object) null)) {
                destination$iv$iv.add(element$iv$iv);
            }
            i = i2;
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            String kv = (String) element$iv;
            String k = URLDecoder.decode(StringsKt.substringBefore$default(kv, '=', (String) null, 2, (Object) null), ACRAConstants.UTF8);
            String v = URLDecoder.decode(StringsKt.substringAfter(kv, '=', ""), ACRAConstants.UTF8);
            $this$parseForm_u24lambda_u2412.put(k, v);
        }
        return $this$parseForm_u24lambda_u2412;
    }

    /* JADX INFO: compiled from: OAuthBroker.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/openminis/app/mikova/oauth/OAuthBroker$Companion;", "", "<init>", "()V", WebAppShortcutRepository.SCOPE_SHARED, "Lcom/openminis/app/mikova/oauth/OAuthBroker;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OAuthBroker shared(Context context) {
            OAuthBroker it;
            Intrinsics.checkNotNullParameter(context, "context");
            OAuthBroker oAuthBroker = OAuthBroker.shared;
            if (oAuthBroker == null) {
                synchronized (this) {
                    it = OAuthBroker.shared;
                    if (it == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        it = new OAuthBroker(applicationContext, AccountStore.INSTANCE.shared(context));
                        Companion companion = OAuthBroker.INSTANCE;
                        OAuthBroker.shared = it;
                    }
                }
                return it;
            }
            return oAuthBroker;
        }
    }
}

package com.openminis.app.mibot.vault;

import com.google.android.gms.common.internal.ImagesContract;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.acra.ACRAConstants;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002J2\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J$\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/openminis/app/mibot/vault/Pkce;", "", "<init>", "()V", "b64url", "", "b", "", "verifier", "random", "challengeS256", "enc", "s", "authUrl", "base", "callback", "challenge", "state", "keyLabel", "parseCallback", "Lcom/openminis/app/mibot/vault/Pkce$Callback;", ImagesContract.URL, "expected", "exchangeBody", "Lorg/json/JSONObject;", "code", "verifierFor", "cb", "attempts", "", "CALLBACK_KINDS", "", "getCALLBACK_KINDS", "()Ljava/util/Set;", "Callback", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pkce {
    public static final Pkce INSTANCE = new Pkce();
    private static final Set<String> CALLBACK_KINDS = SetsKt.setOf((Object[]) new String[]{"deeplink", "loopback"});
    public static final int $stable = 8;

    private Pkce() {
    }

    private final String b64url(byte[] b) {
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(b);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final String verifier(byte[] random) {
        Intrinsics.checkNotNullParameter(random, "random");
        int length = random.length;
        boolean z = false;
        if (32 <= length && length < 97) {
            z = true;
        }
        if (z) {
            return b64url(random);
        }
        throw new IllegalArgumentException("32..96 random bytes".toString());
    }

    public final String challengeS256(String verifier) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = verifier.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return b64url(bArrDigest);
    }

    private final String enc(String s) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(s, ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    public final String authUrl(String base, String callback, String challenge, String state, String keyLabel) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        StringBuilder $this$authUrl_u24lambda_u241 = new StringBuilder();
        $this$authUrl_u24lambda_u241.append(base).append(StringsKt.contains$default((CharSequence) base, '?', false, 2, (Object) null) ? Typography.amp : '?');
        $this$authUrl_u24lambda_u241.append("callback_url=").append(INSTANCE.enc(callback));
        $this$authUrl_u24lambda_u241.append("&code_challenge=").append(INSTANCE.enc(challenge)).append("&code_challenge_method=S256");
        String str = state;
        if (!(str == null || StringsKt.isBlank(str))) {
            $this$authUrl_u24lambda_u241.append("&state=").append(INSTANCE.enc(state));
        }
        String str2 = keyLabel;
        if (!(str2 == null || StringsKt.isBlank(str2))) {
            $this$authUrl_u24lambda_u241.append("&key_label=").append(INSTANCE.enc(keyLabel));
        }
        return $this$authUrl_u24lambda_u241.toString();
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/vault/Pkce$Callback;", "", "code", "", "state", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getState", "getError", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Callback {
        public static final int $stable = 0;
        private final String code;
        private final String error;
        private final String state;

        public static /* synthetic */ Callback copy$default(Callback callback, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = callback.code;
            }
            if ((i & 2) != 0) {
                str2 = callback.state;
            }
            if ((i & 4) != 0) {
                str3 = callback.error;
            }
            return callback.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Callback copy(String code, String state, String error) {
            return new Callback(code, state, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Callback)) {
                return false;
            }
            Callback callback = (Callback) other;
            return Intrinsics.areEqual(this.code, callback.code) && Intrinsics.areEqual(this.state, callback.state) && Intrinsics.areEqual(this.error, callback.error);
        }

        public int hashCode() {
            return ((((this.code == null ? 0 : this.code.hashCode()) * 31) + (this.state == null ? 0 : this.state.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0);
        }

        public String toString() {
            return "Callback(code=" + this.code + ", state=" + this.state + ", error=" + this.error + ")";
        }

        public Callback(String code, String state, String error) {
            this.code = code;
            this.state = state;
            this.error = error;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getError() {
            return this.error;
        }

        public final String getState() {
            return this.state;
        }
    }

    public final Callback parseCallback(String url, String expected) throws UnsupportedEncodingException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(expected, "expected");
        try {
            Result.Companion companion = Result.INSTANCE;
            Pkce pkce = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        URI u = (URI) objM13175constructorimpl;
        if (u == null) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Pkce pkce2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(new URI(StringsKt.trim((CharSequence) expected).toString()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        URI e = (URI) objM13175constructorimpl2;
        if (e == null || !StringsKt.equals(u.getScheme(), e.getScheme(), true)) {
            return null;
        }
        String host = u.getHost();
        if (host == null && (host = u.getAuthority()) == null) {
            host = "";
        }
        String host2 = e.getHost();
        if (host2 == null && (host2 = e.getAuthority()) == null) {
            host2 = "";
        }
        if (!StringsKt.equals(host, host2, true)) {
            return null;
        }
        String path = u.getPath();
        if (path == null) {
            path = "";
        }
        String strTrimEnd = StringsKt.trimEnd(path, IOUtils.DIR_SEPARATOR_UNIX);
        String path2 = e.getPath();
        if (path2 == null) {
            path2 = "";
        }
        if (!Intrinsics.areEqual(strTrimEnd, StringsKt.trimEnd(path2, IOUtils.DIR_SEPARATOR_UNIX))) {
            return null;
        }
        HashMap q = new HashMap();
        String rawQuery = u.getRawQuery();
        if (rawQuery == null) {
            rawQuery = "";
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) rawQuery, new char[]{Typography.amp}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            String kv = (String) element$iv;
            String k = URLDecoder.decode(StringsKt.substringBefore$default(kv, '=', (String) null, 2, (Object) null), ACRAConstants.UTF8);
            String v = URLDecoder.decode(StringsKt.substringAfter(kv, '=', ""), ACRAConstants.UTF8);
            q.putIfAbsent(k, v);
        }
        String it = (String) q.get("code");
        if (it == null || StringsKt.isBlank(it)) {
            it = null;
        }
        String it2 = (String) q.get("state");
        if (it2 == null || StringsKt.isBlank(it2)) {
            it2 = null;
        }
        String it3 = (String) q.get("error_description");
        if (it3 == null) {
            it3 = (String) q.get("error");
        }
        if (it3 != null && !StringsKt.isBlank(it3)) {
            str = it3;
        }
        return new Callback(it, it2, str);
    }

    public final JSONObject exchangeBody(String code, String verifier) throws JSONException {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        JSONObject jSONObjectPut = new JSONObject().put("code", code).put("code_verifier", verifier).put("code_challenge_method", "S256");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final String verifierFor(Callback cb, Map<String, String> attempts) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(attempts, "attempts");
        return (String) (cb.getState() != null ? attempts.get(cb.getState()) : CollectionsKt.singleOrNull(attempts.values()));
    }

    public final Set<String> getCALLBACK_KINDS() {
        return CALLBACK_KINDS;
    }
}

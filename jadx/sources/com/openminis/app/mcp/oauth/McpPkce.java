package com.openminis.app.mcp.oauth;

import com.mibot.core.uistate.PageDialog;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: McpPkce.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J:\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mcp/oauth/McpPkce;", "", "<init>", "()V", "URL_SAFE", "", "random", "Ljava/security/SecureRandom;", "randomUrlSafe", "length", "", "codeChallengeS256", "verifier", "newPkce", "Lcom/openminis/app/mcp/oauth/McpPkce$PkceParams;", "canonicalResourceUri", "raw", "buildAuthorizationUrl", "authorizationEndpoint", "clientId", "redirectUri", "pkce", "resource", "scopes", "enc", "v", "PkceParams", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpPkce {
    private static final String URL_SAFE = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~";
    public static final McpPkce INSTANCE = new McpPkce();
    private static final SecureRandom random = new SecureRandom();
    public static final int $stable = 8;

    private McpPkce() {
    }

    public final String randomUrlSafe(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(URL_SAFE.charAt(random.nextInt(66)));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String codeChallengeS256(String verifier) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = verifier.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(digest);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: compiled from: McpPkce.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mcp/oauth/McpPkce$PkceParams;", "", "verifier", "", "challenge", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVerifier", "()Ljava/lang/String;", "getChallenge", "getState", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PkceParams {
        public static final int $stable = 0;
        private final String challenge;
        private final String state;
        private final String verifier;

        public static /* synthetic */ PkceParams copy$default(PkceParams pkceParams, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pkceParams.verifier;
            }
            if ((i & 2) != 0) {
                str2 = pkceParams.challenge;
            }
            if ((i & 4) != 0) {
                str3 = pkceParams.state;
            }
            return pkceParams.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVerifier() {
            return this.verifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getChallenge() {
            return this.challenge;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getState() {
            return this.state;
        }

        public final PkceParams copy(String verifier, String challenge, String state) {
            Intrinsics.checkNotNullParameter(verifier, "verifier");
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            Intrinsics.checkNotNullParameter(state, "state");
            return new PkceParams(verifier, challenge, state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PkceParams)) {
                return false;
            }
            PkceParams pkceParams = (PkceParams) other;
            return Intrinsics.areEqual(this.verifier, pkceParams.verifier) && Intrinsics.areEqual(this.challenge, pkceParams.challenge) && Intrinsics.areEqual(this.state, pkceParams.state);
        }

        public int hashCode() {
            return (((this.verifier.hashCode() * 31) + this.challenge.hashCode()) * 31) + this.state.hashCode();
        }

        public String toString() {
            return "PkceParams(verifier=" + this.verifier + ", challenge=" + this.challenge + ", state=" + this.state + ")";
        }

        public PkceParams(String verifier, String challenge, String state) {
            Intrinsics.checkNotNullParameter(verifier, "verifier");
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            Intrinsics.checkNotNullParameter(state, "state");
            this.verifier = verifier;
            this.challenge = challenge;
            this.state = state;
        }

        public final String getChallenge() {
            return this.challenge;
        }

        public final String getState() {
            return this.state;
        }

        public final String getVerifier() {
            return this.verifier;
        }
    }

    public final PkceParams newPkce() {
        String verifier = randomUrlSafe(64);
        return new PkceParams(verifier, codeChallengeS256(verifier), randomUrlSafe(24));
    }

    public final String canonicalResourceUri(String raw) {
        Object objM13175constructorimpl;
        String string = raw != null ? StringsKt.trim((CharSequence) raw).toString() : null;
        if (string == null) {
            string = "";
        }
        String strDropLast = string;
        boolean z = true;
        if (strDropLast.length() == 0) {
            return null;
        }
        int hash = StringsKt.indexOf$default((CharSequence) strDropLast, '#', 0, false, 6, (Object) null);
        if (hash >= 0) {
            String strSubstring = strDropLast.substring(0, hash);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strDropLast = strSubstring;
        }
        while (StringsKt.endsWith$default(strDropLast, "/", false, 2, (Object) null)) {
            strDropLast = StringsKt.dropLast(strDropLast, 1);
        }
        if (strDropLast.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            McpPkce mcpPkce = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(strDropLast));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        URI uri = (URI) objM13175constructorimpl;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (!(scheme == null || scheme.length() == 0)) {
            String host = uri.getHost();
            if (host != null && host.length() != 0) {
                z = false;
            }
            if (!z) {
                return strDropLast;
            }
        }
        return null;
    }

    public final String buildAuthorizationUrl(String authorizationEndpoint, String clientId, String redirectUri, PkceParams pkce, String resource, String scopes) {
        Intrinsics.checkNotNullParameter(authorizationEndpoint, "authorizationEndpoint");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        Intrinsics.checkNotNullParameter(pkce, "pkce");
        List $this$buildAuthorizationUrl_u24lambda_u242 = CollectionsKt.createListBuilder();
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("response_type", "code"));
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("client_id", clientId));
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("redirect_uri", redirectUri));
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("state", pkce.getState()));
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("code_challenge", pkce.getChallenge()));
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("code_challenge_method", "S256"));
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("access_type", "offline"));
        $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to(PageDialog.PROMPT, "consent"));
        String str = resource;
        boolean z = true;
        if (!(str == null || str.length() == 0)) {
            $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("resource", resource));
        }
        String str2 = scopes;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            z = false;
        }
        if (!z) {
            $this$buildAuthorizationUrl_u24lambda_u242.add(TuplesKt.to("scope", StringsKt.trim((CharSequence) scopes).toString()));
        }
        List params = CollectionsKt.build($this$buildAuthorizationUrl_u24lambda_u242);
        String query = CollectionsKt.joinToString$default(params, "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.mcp.oauth.McpPkce$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpPkce.buildAuthorizationUrl$lambda$3((Pair) obj);
            }
        }, 30, null);
        String sep = StringsKt.contains$default((CharSequence) authorizationEndpoint, '?', false, 2, (Object) null) ? "&" : "?";
        return authorizationEndpoint + sep + query;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildAuthorizationUrl$lambda$3(Pair pair) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String k = (String) pair.component1();
        String v = (String) pair.component2();
        return k + "=" + INSTANCE.enc(v);
    }

    private final String enc(String v) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(v, ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }
}

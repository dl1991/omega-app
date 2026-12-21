package com.openminis.app.mikova.oauth;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthBroker.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006)"}, d2 = {"Lcom/openminis/app/mikova/oauth/OAuthProvider;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "authorizeUrl", "tokenUrl", "clientId", "scopes", "redirectUri", "usePkce", "", "clientSecret", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getAuthorizeUrl", "getTokenUrl", "getClientId", "getScopes", "getRedirectUri", "getUsePkce", "()Z", "getClientSecret", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OAuthProvider {
    public static final int $stable = 0;
    private final String authorizeUrl;
    private final String clientId;
    private final String clientSecret;
    private final String id;
    private final String name;
    private final String redirectUri;
    private final String scopes;
    private final String tokenUrl;
    private final boolean usePkce;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthorizeUrl() {
        return this.authorizeUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScopes() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getUsePkce() {
        return this.usePkce;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final OAuthProvider copy(String id, String name, String authorizeUrl, String tokenUrl, String clientId, String scopes, String redirectUri, boolean usePkce, String clientSecret) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(authorizeUrl, "authorizeUrl");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new OAuthProvider(id, name, authorizeUrl, tokenUrl, clientId, scopes, redirectUri, usePkce, clientSecret);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OAuthProvider)) {
            return false;
        }
        OAuthProvider oAuthProvider = (OAuthProvider) other;
        return Intrinsics.areEqual(this.id, oAuthProvider.id) && Intrinsics.areEqual(this.name, oAuthProvider.name) && Intrinsics.areEqual(this.authorizeUrl, oAuthProvider.authorizeUrl) && Intrinsics.areEqual(this.tokenUrl, oAuthProvider.tokenUrl) && Intrinsics.areEqual(this.clientId, oAuthProvider.clientId) && Intrinsics.areEqual(this.scopes, oAuthProvider.scopes) && Intrinsics.areEqual(this.redirectUri, oAuthProvider.redirectUri) && this.usePkce == oAuthProvider.usePkce && Intrinsics.areEqual(this.clientSecret, oAuthProvider.clientSecret);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.authorizeUrl.hashCode()) * 31) + this.tokenUrl.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.scopes.hashCode()) * 31) + this.redirectUri.hashCode()) * 31) + Boolean.hashCode(this.usePkce)) * 31) + (this.clientSecret == null ? 0 : this.clientSecret.hashCode());
    }

    public String toString() {
        return "OAuthProvider(id=" + this.id + ", name=" + this.name + ", authorizeUrl=" + this.authorizeUrl + ", tokenUrl=" + this.tokenUrl + ", clientId=" + this.clientId + ", scopes=" + this.scopes + ", redirectUri=" + this.redirectUri + ", usePkce=" + this.usePkce + ", clientSecret=" + this.clientSecret + ")";
    }

    public OAuthProvider(String id, String name, String authorizeUrl, String tokenUrl, String clientId, String scopes, String redirectUri, boolean usePkce, String clientSecret) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(authorizeUrl, "authorizeUrl");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        this.id = id;
        this.name = name;
        this.authorizeUrl = authorizeUrl;
        this.tokenUrl = tokenUrl;
        this.clientId = clientId;
        this.scopes = scopes;
        this.redirectUri = redirectUri;
        this.usePkce = usePkce;
        this.clientSecret = clientSecret;
    }

    public /* synthetic */ OAuthProvider(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? "http://localhost:8899/callback" : str7, (i & 128) != 0 ? true : z, (i & 256) != 0 ? null : str8);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getAuthorizeUrl() {
        return this.authorizeUrl;
    }

    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getScopes() {
        return this.scopes;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final boolean getUsePkce() {
        return this.usePkce;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }
}

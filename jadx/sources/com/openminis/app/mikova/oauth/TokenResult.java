package com.openminis.app.mikova.oauth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthBroker.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mikova/oauth/TokenResult;", "", "accessToken", "", "refreshToken", "expiresInSeconds", "", "scope", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getExpiresInSeconds", "()J", "getScope", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TokenResult {
    public static final int $stable = 0;
    private final String accessToken;
    private final long expiresInSeconds;
    private final String refreshToken;
    private final String scope;

    public static /* synthetic */ TokenResult copy$default(TokenResult tokenResult, String str, String str2, long j, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tokenResult.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = tokenResult.refreshToken;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            j = tokenResult.expiresInSeconds;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            str3 = tokenResult.scope;
        }
        return tokenResult.copy(str, str4, j2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpiresInSeconds() {
        return this.expiresInSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public final TokenResult copy(String accessToken, String refreshToken, long expiresInSeconds, String scope) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new TokenResult(accessToken, refreshToken, expiresInSeconds, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) other;
        return Intrinsics.areEqual(this.accessToken, tokenResult.accessToken) && Intrinsics.areEqual(this.refreshToken, tokenResult.refreshToken) && this.expiresInSeconds == tokenResult.expiresInSeconds && Intrinsics.areEqual(this.scope, tokenResult.scope);
    }

    public int hashCode() {
        return (((((this.accessToken.hashCode() * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + Long.hashCode(this.expiresInSeconds)) * 31) + this.scope.hashCode();
    }

    public String toString() {
        return "TokenResult(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", expiresInSeconds=" + this.expiresInSeconds + ", scope=" + this.scope + ")";
    }

    public TokenResult(String accessToken, String refreshToken, long expiresInSeconds, String scope) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresInSeconds = expiresInSeconds;
        this.scope = scope;
    }

    public /* synthetic */ TokenResult(String str, String str2, long j, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? "" : str3);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final long getExpiresInSeconds() {
        return this.expiresInSeconds;
    }

    public final String getScope() {
        return this.scope;
    }
}

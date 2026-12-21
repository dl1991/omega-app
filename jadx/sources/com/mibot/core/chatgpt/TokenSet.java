package com.mibot.core.chatgpt;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGptAuth.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/mibot/core/chatgpt/TokenSet;", "", "accessToken", "", "refreshToken", "idToken", "expiresInSec", "", "scopes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getIdToken", "getExpiresInSec", "()J", "getScopes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TokenSet {
    private final String accessToken;
    private final long expiresInSec;
    private final String idToken;
    private final String refreshToken;
    private final List<String> scopes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TokenSet copy$default(TokenSet tokenSet, String str, String str2, String str3, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tokenSet.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = tokenSet.refreshToken;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = tokenSet.idToken;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = tokenSet.expiresInSec;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            list = tokenSet.scopes;
        }
        return tokenSet.copy(str, str4, str5, j2, list);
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
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpiresInSec() {
        return this.expiresInSec;
    }

    public final List<String> component5() {
        return this.scopes;
    }

    public final TokenSet copy(String accessToken, String refreshToken, String idToken, long expiresInSec, List<String> scopes) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        return new TokenSet(accessToken, refreshToken, idToken, expiresInSec, scopes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenSet)) {
            return false;
        }
        TokenSet tokenSet = (TokenSet) other;
        return Intrinsics.areEqual(this.accessToken, tokenSet.accessToken) && Intrinsics.areEqual(this.refreshToken, tokenSet.refreshToken) && Intrinsics.areEqual(this.idToken, tokenSet.idToken) && this.expiresInSec == tokenSet.expiresInSec && Intrinsics.areEqual(this.scopes, tokenSet.scopes);
    }

    public int hashCode() {
        return (((((((this.accessToken.hashCode() * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + (this.idToken != null ? this.idToken.hashCode() : 0)) * 31) + Long.hashCode(this.expiresInSec)) * 31) + this.scopes.hashCode();
    }

    public String toString() {
        return "TokenSet(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", idToken=" + this.idToken + ", expiresInSec=" + this.expiresInSec + ", scopes=" + this.scopes + ")";
    }

    public TokenSet(String accessToken, String refreshToken, String idToken, long expiresInSec, List<String> scopes) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.idToken = idToken;
        this.expiresInSec = expiresInSec;
        this.scopes = scopes;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final long getExpiresInSec() {
        return this.expiresInSec;
    }

    public final List<String> getScopes() {
        return this.scopes;
    }
}

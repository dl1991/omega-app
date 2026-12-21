package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/mibot/core/oauth/OauthTokens;", "", "accessToken", "", "refreshToken", "idToken", "expiresInSec", "", "scopes", "", "apiBase", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getIdToken", "getExpiresInSec", "()J", "getScopes", "()Ljava/util/List;", "getApiBase", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OauthTokens {
    private final String accessToken;
    private final String apiBase;
    private final long expiresInSec;
    private final String idToken;
    private final String refreshToken;
    private final List<String> scopes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OauthTokens copy$default(OauthTokens oauthTokens, String str, String str2, String str3, long j, List list, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oauthTokens.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = oauthTokens.refreshToken;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = oauthTokens.idToken;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            j = oauthTokens.expiresInSec;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            list = oauthTokens.scopes;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            str4 = oauthTokens.apiBase;
        }
        return oauthTokens.copy(str, str5, str6, j2, list2, str4);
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApiBase() {
        return this.apiBase;
    }

    public final OauthTokens copy(String accessToken, String refreshToken, String idToken, long expiresInSec, List<String> scopes, String apiBase) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        return new OauthTokens(accessToken, refreshToken, idToken, expiresInSec, scopes, apiBase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OauthTokens)) {
            return false;
        }
        OauthTokens oauthTokens = (OauthTokens) other;
        return Intrinsics.areEqual(this.accessToken, oauthTokens.accessToken) && Intrinsics.areEqual(this.refreshToken, oauthTokens.refreshToken) && Intrinsics.areEqual(this.idToken, oauthTokens.idToken) && this.expiresInSec == oauthTokens.expiresInSec && Intrinsics.areEqual(this.scopes, oauthTokens.scopes) && Intrinsics.areEqual(this.apiBase, oauthTokens.apiBase);
    }

    public int hashCode() {
        return (((((((((this.accessToken.hashCode() * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + (this.idToken == null ? 0 : this.idToken.hashCode())) * 31) + Long.hashCode(this.expiresInSec)) * 31) + this.scopes.hashCode()) * 31) + (this.apiBase != null ? this.apiBase.hashCode() : 0);
    }

    public String toString() {
        return "OauthTokens(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", idToken=" + this.idToken + ", expiresInSec=" + this.expiresInSec + ", scopes=" + this.scopes + ", apiBase=" + this.apiBase + ")";
    }

    public OauthTokens(String accessToken, String refreshToken, String idToken, long expiresInSec, List<String> scopes, String apiBase) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.idToken = idToken;
        this.expiresInSec = expiresInSec;
        this.scopes = scopes;
        this.apiBase = apiBase;
    }

    public /* synthetic */ OauthTokens(String str, String str2, String str3, long j, List list, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? 3600L : j, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) == 0 ? str4 : null);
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

    public final String getApiBase() {
        return this.apiBase;
    }
}

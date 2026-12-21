package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: McpOAuth.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/cap/mcp/McpOAuthServer;", "", "authorizationEndpoint", "Lokhttp3/HttpUrl;", "tokenEndpoint", "registrationEndpoint", "resource", "scope", "", "<init>", "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Ljava/lang/String;)V", "getAuthorizationEndpoint", "()Lokhttp3/HttpUrl;", "getTokenEndpoint", "getRegistrationEndpoint", "getResource", "getScope", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpOAuthServer {
    private final HttpUrl authorizationEndpoint;
    private final HttpUrl registrationEndpoint;
    private final HttpUrl resource;
    private final String scope;
    private final HttpUrl tokenEndpoint;

    public static /* synthetic */ McpOAuthServer copy$default(McpOAuthServer mcpOAuthServer, HttpUrl httpUrl, HttpUrl httpUrl2, HttpUrl httpUrl3, HttpUrl httpUrl4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            httpUrl = mcpOAuthServer.authorizationEndpoint;
        }
        if ((i & 2) != 0) {
            httpUrl2 = mcpOAuthServer.tokenEndpoint;
        }
        HttpUrl httpUrl5 = httpUrl2;
        if ((i & 4) != 0) {
            httpUrl3 = mcpOAuthServer.registrationEndpoint;
        }
        HttpUrl httpUrl6 = httpUrl3;
        if ((i & 8) != 0) {
            httpUrl4 = mcpOAuthServer.resource;
        }
        HttpUrl httpUrl7 = httpUrl4;
        if ((i & 16) != 0) {
            str = mcpOAuthServer.scope;
        }
        return mcpOAuthServer.copy(httpUrl, httpUrl5, httpUrl6, httpUrl7, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HttpUrl getAuthorizationEndpoint() {
        return this.authorizationEndpoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HttpUrl getTokenEndpoint() {
        return this.tokenEndpoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HttpUrl getRegistrationEndpoint() {
        return this.registrationEndpoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HttpUrl getResource() {
        return this.resource;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public final McpOAuthServer copy(HttpUrl authorizationEndpoint, HttpUrl tokenEndpoint, HttpUrl registrationEndpoint, HttpUrl resource, String scope) {
        Intrinsics.checkNotNullParameter(authorizationEndpoint, "authorizationEndpoint");
        Intrinsics.checkNotNullParameter(tokenEndpoint, "tokenEndpoint");
        return new McpOAuthServer(authorizationEndpoint, tokenEndpoint, registrationEndpoint, resource, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpOAuthServer)) {
            return false;
        }
        McpOAuthServer mcpOAuthServer = (McpOAuthServer) other;
        return Intrinsics.areEqual(this.authorizationEndpoint, mcpOAuthServer.authorizationEndpoint) && Intrinsics.areEqual(this.tokenEndpoint, mcpOAuthServer.tokenEndpoint) && Intrinsics.areEqual(this.registrationEndpoint, mcpOAuthServer.registrationEndpoint) && Intrinsics.areEqual(this.resource, mcpOAuthServer.resource) && Intrinsics.areEqual(this.scope, mcpOAuthServer.scope);
    }

    public int hashCode() {
        return (((((((this.authorizationEndpoint.hashCode() * 31) + this.tokenEndpoint.hashCode()) * 31) + (this.registrationEndpoint == null ? 0 : this.registrationEndpoint.hashCode())) * 31) + (this.resource == null ? 0 : this.resource.hashCode())) * 31) + (this.scope != null ? this.scope.hashCode() : 0);
    }

    public String toString() {
        return "McpOAuthServer(authorizationEndpoint=" + this.authorizationEndpoint + ", tokenEndpoint=" + this.tokenEndpoint + ", registrationEndpoint=" + this.registrationEndpoint + ", resource=" + this.resource + ", scope=" + this.scope + ")";
    }

    public McpOAuthServer(HttpUrl authorizationEndpoint, HttpUrl tokenEndpoint, HttpUrl registrationEndpoint, HttpUrl resource, String scope) {
        Intrinsics.checkNotNullParameter(authorizationEndpoint, "authorizationEndpoint");
        Intrinsics.checkNotNullParameter(tokenEndpoint, "tokenEndpoint");
        this.authorizationEndpoint = authorizationEndpoint;
        this.tokenEndpoint = tokenEndpoint;
        this.registrationEndpoint = registrationEndpoint;
        this.resource = resource;
        this.scope = scope;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ McpOAuthServer(HttpUrl httpUrl, HttpUrl httpUrl2, HttpUrl httpUrl3, HttpUrl httpUrl4, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2;
        if ((i & 16) == 0) {
            str2 = str;
        } else {
            str2 = null;
        }
        this(httpUrl, httpUrl2, httpUrl3, httpUrl4, str2);
    }

    public final HttpUrl getAuthorizationEndpoint() {
        return this.authorizationEndpoint;
    }

    public final HttpUrl getTokenEndpoint() {
        return this.tokenEndpoint;
    }

    public final HttpUrl getRegistrationEndpoint() {
        return this.registrationEndpoint;
    }

    public final HttpUrl getResource() {
        return this.resource;
    }

    public final String getScope() {
        return this.scope;
    }
}

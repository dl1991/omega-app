package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpOAuth.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/cap/mcp/McpOAuthRegistration;", "", "clientId", "", "clientSecret", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "getClientSecret", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpOAuthRegistration {
    private final String clientId;
    private final String clientSecret;

    public static /* synthetic */ McpOAuthRegistration copy$default(McpOAuthRegistration mcpOAuthRegistration, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpOAuthRegistration.clientId;
        }
        if ((i & 2) != 0) {
            str2 = mcpOAuthRegistration.clientSecret;
        }
        return mcpOAuthRegistration.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final McpOAuthRegistration copy(String clientId, String clientSecret) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        return new McpOAuthRegistration(clientId, clientSecret);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpOAuthRegistration)) {
            return false;
        }
        McpOAuthRegistration mcpOAuthRegistration = (McpOAuthRegistration) other;
        return Intrinsics.areEqual(this.clientId, mcpOAuthRegistration.clientId) && Intrinsics.areEqual(this.clientSecret, mcpOAuthRegistration.clientSecret);
    }

    public int hashCode() {
        return (this.clientId.hashCode() * 31) + (this.clientSecret == null ? 0 : this.clientSecret.hashCode());
    }

    public String toString() {
        return "McpOAuthRegistration(clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ")";
    }

    public McpOAuthRegistration(String clientId, String clientSecret) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }
}

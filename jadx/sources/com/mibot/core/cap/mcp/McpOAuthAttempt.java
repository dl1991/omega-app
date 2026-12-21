package com.mibot.core.cap.mcp;

import com.mibot.core.oauth.Pkce;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpOAuth.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/mcp/McpOAuthAttempt;", "", "state", "", "verifier", "redirectUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getState", "()Ljava/lang/String;", "getVerifier", "getRedirectUri", "challenge", "getChallenge", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpOAuthAttempt {
    private final String redirectUri;
    private final String state;
    private final String verifier;

    public static /* synthetic */ McpOAuthAttempt copy$default(McpOAuthAttempt mcpOAuthAttempt, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpOAuthAttempt.state;
        }
        if ((i & 2) != 0) {
            str2 = mcpOAuthAttempt.verifier;
        }
        if ((i & 4) != 0) {
            str3 = mcpOAuthAttempt.redirectUri;
        }
        return mcpOAuthAttempt.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVerifier() {
        return this.verifier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final McpOAuthAttempt copy(String state, String verifier, String redirectUri) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new McpOAuthAttempt(state, verifier, redirectUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpOAuthAttempt)) {
            return false;
        }
        McpOAuthAttempt mcpOAuthAttempt = (McpOAuthAttempt) other;
        return Intrinsics.areEqual(this.state, mcpOAuthAttempt.state) && Intrinsics.areEqual(this.verifier, mcpOAuthAttempt.verifier) && Intrinsics.areEqual(this.redirectUri, mcpOAuthAttempt.redirectUri);
    }

    public int hashCode() {
        return (((this.state.hashCode() * 31) + this.verifier.hashCode()) * 31) + this.redirectUri.hashCode();
    }

    public String toString() {
        return "McpOAuthAttempt(state=" + this.state + ", verifier=" + this.verifier + ", redirectUri=" + this.redirectUri + ")";
    }

    public McpOAuthAttempt(String state, String verifier, String redirectUri) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        this.state = state;
        this.verifier = verifier;
        this.redirectUri = redirectUri;
    }

    public final String getState() {
        return this.state;
    }

    public final String getVerifier() {
        return this.verifier;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final String getChallenge() {
        return Pkce.INSTANCE.challenge(this.verifier);
    }
}

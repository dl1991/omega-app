package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenRouterAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/oauth/OpenRouterAttempt;", "", "state", "", "verifier", "callbackUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getState", "()Ljava/lang/String;", "getVerifier", "getCallbackUrl", "challenge", "getChallenge", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenRouterAttempt {
    private final String callbackUrl;
    private final String state;
    private final String verifier;

    public static /* synthetic */ OpenRouterAttempt copy$default(OpenRouterAttempt openRouterAttempt, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = openRouterAttempt.state;
        }
        if ((i & 2) != 0) {
            str2 = openRouterAttempt.verifier;
        }
        if ((i & 4) != 0) {
            str3 = openRouterAttempt.callbackUrl;
        }
        return openRouterAttempt.copy(str, str2, str3);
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
    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final OpenRouterAttempt copy(String state, String verifier, String callbackUrl) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(callbackUrl, "callbackUrl");
        return new OpenRouterAttempt(state, verifier, callbackUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenRouterAttempt)) {
            return false;
        }
        OpenRouterAttempt openRouterAttempt = (OpenRouterAttempt) other;
        return Intrinsics.areEqual(this.state, openRouterAttempt.state) && Intrinsics.areEqual(this.verifier, openRouterAttempt.verifier) && Intrinsics.areEqual(this.callbackUrl, openRouterAttempt.callbackUrl);
    }

    public int hashCode() {
        return (((this.state.hashCode() * 31) + this.verifier.hashCode()) * 31) + this.callbackUrl.hashCode();
    }

    public String toString() {
        return "OpenRouterAttempt(state=" + this.state + ", verifier=" + this.verifier + ", callbackUrl=" + this.callbackUrl + ")";
    }

    public OpenRouterAttempt(String state, String verifier, String callbackUrl) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(callbackUrl, "callbackUrl");
        this.state = state;
        this.verifier = verifier;
        this.callbackUrl = callbackUrl;
    }

    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final String getState() {
        return this.state;
    }

    public final String getVerifier() {
        return this.verifier;
    }

    public final String getChallenge() {
        return Pkce.INSTANCE.challenge(this.verifier);
    }
}

package com.mibot.core.chatgpt;

import com.mibot.core.oauth.Pkce;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGptAuth.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/chatgpt/SignInAttempt;", "", "state", "", HelperHandoff.KEY_NONCE, "verifier", "redirectUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getState", "()Ljava/lang/String;", "getNonce", "getVerifier", "getRedirectUri", "challenge", "getChallenge", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SignInAttempt {
    private final String nonce;
    private final String redirectUri;
    private final String state;
    private final String verifier;

    public static /* synthetic */ SignInAttempt copy$default(SignInAttempt signInAttempt, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = signInAttempt.state;
        }
        if ((i & 2) != 0) {
            str2 = signInAttempt.nonce;
        }
        if ((i & 4) != 0) {
            str3 = signInAttempt.verifier;
        }
        if ((i & 8) != 0) {
            str4 = signInAttempt.redirectUri;
        }
        return signInAttempt.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerifier() {
        return this.verifier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final SignInAttempt copy(String state, String nonce, String verifier, String redirectUri) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new SignInAttempt(state, nonce, verifier, redirectUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInAttempt)) {
            return false;
        }
        SignInAttempt signInAttempt = (SignInAttempt) other;
        return Intrinsics.areEqual(this.state, signInAttempt.state) && Intrinsics.areEqual(this.nonce, signInAttempt.nonce) && Intrinsics.areEqual(this.verifier, signInAttempt.verifier) && Intrinsics.areEqual(this.redirectUri, signInAttempt.redirectUri);
    }

    public int hashCode() {
        return (((((this.state.hashCode() * 31) + this.nonce.hashCode()) * 31) + this.verifier.hashCode()) * 31) + this.redirectUri.hashCode();
    }

    public String toString() {
        return "SignInAttempt(state=" + this.state + ", nonce=" + this.nonce + ", verifier=" + this.verifier + ", redirectUri=" + this.redirectUri + ")";
    }

    public SignInAttempt(String state, String nonce, String verifier, String redirectUri) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        this.state = state;
        this.nonce = nonce;
        this.verifier = verifier;
        this.redirectUri = redirectUri;
    }

    public final String getNonce() {
        return this.nonce;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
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

package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: Pkce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/oauth/Pkce;", "", "<init>", "()V", "random", "Ljava/security/SecureRandom;", "verifier", "", "bytes", "", "challenge", "state", "randomString", "b64url", "b", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pkce {
    public static final Pkce INSTANCE = new Pkce();
    private static final SecureRandom random = new SecureRandom();

    private Pkce() {
    }

    public static /* synthetic */ String verifier$default(Pkce pkce, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 32;
        }
        return pkce.verifier(i);
    }

    public final String verifier(int bytes) {
        return randomString(bytes);
    }

    public final String challenge(String verifier) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = verifier.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return b64url(bArrDigest);
    }

    public final String state() {
        return randomString(24);
    }

    private final String randomString(int bytes) {
        byte[] p0 = new byte[bytes];
        random.nextBytes(p0);
        return b64url(p0);
    }

    private final String b64url(byte[] b) {
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(b);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}

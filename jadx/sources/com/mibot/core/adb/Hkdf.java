package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingAuth.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/adb/Hkdf;", "", "<init>", "()V", "sha256", "", "ikm", "salt", "info", "length", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Hkdf {
    public static final Hkdf INSTANCE = new Hkdf();

    private Hkdf() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    public final byte[] sha256(byte[] ikm, byte[] salt, byte[] info, int length) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(ikm, "ikm");
        Intrinsics.checkNotNullParameter(info, "info");
        if (!(1 <= length && length < 8161)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        if (salt == null) {
            bArr = new byte[32];
        } else {
            if (salt.length == 0) {
                bArr = new byte[32];
            } else {
                bArr = salt;
            }
        }
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        byte[] prk = mac.doFinal(ikm);
        mac.init(new SecretKeySpec(prk, "HmacSHA256"));
        byte[] out = new byte[length];
        byte[] prev = new byte[0];
        int pos = 0;
        int counter = 1;
        while (pos < length) {
            mac.update(prev);
            mac.update(info);
            mac.update((byte) counter);
            prev = mac.doFinal();
            int n = Math.min(prev.length, length - pos);
            System.arraycopy(prev, 0, out, pos, n);
            pos += n;
            counter++;
        }
        return out;
    }
}

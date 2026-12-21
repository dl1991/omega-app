package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import com.mibot.settings.AesGcmKeyCipher;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PairingAuth.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/adb/PairingCipher;", "", "keyMaterial", "", "<init>", "([B)V", "key", "Ljavax/crypto/spec/SecretKeySpec;", "encSeq", "", "decSeq", "encrypt", "plain", "decrypt", "sealed", "run", "mode", "", "seq", "data", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingCipher {
    private static final byte[] INFO;
    private long decSeq;
    private long encSeq;
    private final SecretKeySpec key;

    public PairingCipher(byte[] keyMaterial) {
        Intrinsics.checkNotNullParameter(keyMaterial, "keyMaterial");
        this.key = new SecretKeySpec(Hkdf.INSTANCE.sha256(keyMaterial, null, INFO, 16), "AES");
    }

    public final byte[] encrypt(byte[] plain) {
        Intrinsics.checkNotNullParameter(plain, "plain");
        long j = this.encSeq;
        this.encSeq = 1 + j;
        return run(1, j, plain);
    }

    public final byte[] decrypt(byte[] sealed) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(sealed, "sealed");
        byte[] bArrRun = run(2, this.decSeq, sealed);
        this.decSeq++;
        return bArrRun;
    }

    private final byte[] run(int mode, long seq, byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] nonce = new byte[12];
        for (int i = 0; i < 8; i++) {
            nonce[i] = (byte) (seq >>> (i * 8));
        }
        Cipher c = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
        c.init(mode, this.key, new GCMParameterSpec(128, nonce));
        byte[] bArrDoFinal = c.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    static {
        byte[] bytes = "adb pairing_auth aes-128-gcm key".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        INFO = bytes;
    }
}

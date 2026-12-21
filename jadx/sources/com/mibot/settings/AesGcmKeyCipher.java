package com.mibot.settings;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyCipher.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mibot/settings/AesGcmKeyCipher;", "Lcom/mibot/settings/KeyCipher;", "key", "Lkotlin/Function0;", "Ljavax/crypto/SecretKey;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "encrypt", "", "plain", "decrypt", "data", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AesGcmKeyCipher implements KeyCipher {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int IV_BYTES = 12;

    @Deprecated
    public static final int TAG_BITS = 128;

    @Deprecated
    public static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private final Function0<SecretKey> key;

    /* JADX WARN: Multi-variable type inference failed */
    public AesGcmKeyCipher(Function0<? extends SecretKey> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }

    @Override // com.mibot.settings.KeyCipher
    public byte[] encrypt(byte[] plain) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(plain, "plain");
        Cipher c = Cipher.getInstance(TRANSFORMATION);
        c.init(1, this.key.invoke());
        byte[] iv = c.getIV();
        if (!(iv.length == 12)) {
            throw new IllegalStateException(("unexpected IV length " + iv.length).toString());
        }
        Intrinsics.checkNotNull(iv);
        byte[] bArrDoFinal = c.doFinal(plain);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return ArraysKt.plus(iv, bArrDoFinal);
    }

    @Override // com.mibot.settings.KeyCipher
    public byte[] decrypt(byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data.length > 12)) {
            throw new IllegalArgumentException("ciphertext too short".toString());
        }
        Cipher c = Cipher.getInstance(TRANSFORMATION);
        c.init(2, this.key.invoke(), new GCMParameterSpec(128, data, 0, 12));
        byte[] bArrDoFinal = c.doFinal(data, 12, data.length - 12);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    /* JADX INFO: compiled from: KeyCipher.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mibot/settings/AesGcmKeyCipher$Companion;", "", "<init>", "()V", "TRANSFORMATION", "", "IV_BYTES", "", "TAG_BITS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

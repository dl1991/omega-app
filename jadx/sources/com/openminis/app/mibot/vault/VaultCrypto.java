package com.openminis.app.mibot.vault;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VaultStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultCrypto;", "", "<init>", "()V", "ALIAS", "", "TRANSFORM", "key", "Ljavax/crypto/SecretKey;", "encrypt", "plain", "decrypt", "enc", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultCrypto {
    public static final int $stable = 0;
    private static final String ALIAS = "mibot_vault_v1";
    public static final VaultCrypto INSTANCE = new VaultCrypto();
    private static final String TRANSFORM = "AES/GCM/NoPadding";

    private VaultCrypto() {
    }

    private final SecretKey key() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        KeyStore.Entry entry = ks.getEntry(ALIAS, null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry == null) {
            KeyGenerator gen = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            gen.init(new KeyGenParameterSpec.Builder(ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            SecretKey secretKeyGenerateKey = gen.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
            return secretKeyGenerateKey;
        }
        KeyStore.SecretKeyEntry it = secretKeyEntry;
        SecretKey secretKey = it.getSecretKey();
        Intrinsics.checkNotNullExpressionValue(secretKey, "getSecretKey(...)");
        return secretKey;
    }

    public final String encrypt(String plain) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(plain, "plain");
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(1, key());
        byte[] bytes = plain.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] ct = c.doFinal(bytes);
        return Base64.encodeToString(c.getIV(), 2) + ":" + Base64.encodeToString(ct, 2);
    }

    public final String decrypt(String enc) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(enc, "enc");
        List parts = StringsKt.split$default((CharSequence) enc, new String[]{":"}, false, 0, 6, (Object) null);
        if (!(parts.size() == 2)) {
            throw new IllegalArgumentException("bad ciphertext".toString());
        }
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(2, key(), new GCMParameterSpec(128, Base64.decode((String) parts.get(0), 2)));
        byte[] bArrDoFinal = c.doFinal(Base64.decode((String) parts.get(1), 2));
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return new String(bArrDoFinal, Charsets.UTF_8);
    }
}

package com.openminis.app.backup;

import com.mibot.settings.AesGcmKeyCipher;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: BackupCrypto.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006;<=>?@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u000bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000bJ \u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0018\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J&\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0005J&\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0005J&\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0005J\u0018\u0010,\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0007H\u0002J\u0016\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bJ\u001e\u00100\u001a\u00020!2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u000bJ\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0012J\u001a\u00106\u001a\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020)2\u0006\u00107\u001a\u00020\u0007H\u0002J\"\u00108\u001a\u0002032\u0006\u0010(\u001a\u00020)2\u0006\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/openminis/app/backup/BackupCrypto;", "", "<init>", "()V", "SCHEME", "", "PBKDF2_ITERATIONS", "", "SALT_BYTES", "SEGMENT_SIZE", "MAGIC", "", "getMAGIC", "()[B", "NONCE_BYTES", "TAG_BITS", "makeSalt", "deriveKeys", "Lcom/openminis/app/backup/BackupCrypto$Keys;", "passphrase", "kdf", "Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;", "currentKDF", "salt", "pbkdf2", "iterations", "hkdfSha256", "ikm", "info", "hmacSha256", "key", "data", "encryptFile", "", "source", "Ljava/io/File;", "destination", "path", "decryptFile", "decryptStream", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "aad", "segment", "manifestMac", "rawBytes", "verifyManifestMac", "expected", "verifierMatches", "", "stored", "keys", "readUpTo", "max", "readFully", "buf", "offset", "CryptoException", "WrongPassphraseException", "ManifestTamperedException", "CorruptMemberException", "UnsupportedKDFException", "Keys", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupCrypto {
    private static final int NONCE_BYTES = 12;
    public static final int PBKDF2_ITERATIONS = 600000;
    public static final int SALT_BYTES = 16;
    public static final String SCHEME = "minisbak-enc/1";
    public static final int SEGMENT_SIZE = 4194304;
    private static final int TAG_BITS = 128;
    public static final BackupCrypto INSTANCE = new BackupCrypto();
    private static final byte[] MAGIC = {TarConstants.LF_MULTIVOLUME, 66, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_LINK};
    public static final int $stable = 8;

    private BackupCrypto() {
    }

    public final byte[] getMAGIC() {
        return MAGIC;
    }

    /* JADX INFO: compiled from: BackupCrypto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupCrypto$CryptoException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CryptoException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CryptoException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: BackupCrypto.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/backup/BackupCrypto$WrongPassphraseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WrongPassphraseException extends Exception {
        public static final int $stable = 0;

        public WrongPassphraseException() {
            super("Incorrect passphrase.");
        }
    }

    /* JADX INFO: compiled from: BackupCrypto.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/backup/BackupCrypto$ManifestTamperedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ManifestTamperedException extends Exception {
        public static final int $stable = 0;

        public ManifestTamperedException() {
            super("The backup's manifest failed authentication — it may have been modified.");
        }
    }

    /* JADX INFO: compiled from: BackupCrypto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupCrypto$CorruptMemberException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "path", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CorruptMemberException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CorruptMemberException(String path) {
            super("Encrypted content is damaged or was tampered with: " + path);
            Intrinsics.checkNotNullParameter(path, "path");
        }
    }

    /* JADX INFO: compiled from: BackupCrypto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupCrypto$UnsupportedKDFException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "alg", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UnsupportedKDFException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsupportedKDFException(String alg) {
            super("This backup uses an unsupported key-derivation algorithm (" + alg + "). Please update the app.");
            Intrinsics.checkNotNullParameter(alg, "alg");
        }
    }

    /* JADX INFO: compiled from: BackupCrypto.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/backup/BackupCrypto$Keys;", "", "kek", "", "<init>", "([B)V", "dataKey", "getDataKey", "()[B", "secretsKey", "getSecretsKey", "macKey", "getMacKey", "verifierKey", "getVerifierKey", "verifier", "", "getVerifier", "()Ljava/lang/String;", "destroy", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Keys {
        public static final int $stable = 8;
        private final byte[] dataKey;
        private final byte[] macKey;
        private final byte[] secretsKey;
        private final byte[] verifierKey;

        public Keys(byte[] kek) {
            Intrinsics.checkNotNullParameter(kek, "kek");
            this.dataKey = BackupCrypto.INSTANCE.hkdfSha256(kek, "minisbak/data");
            this.secretsKey = BackupCrypto.INSTANCE.hkdfSha256(kek, "minisbak/secrets");
            this.macKey = BackupCrypto.INSTANCE.hkdfSha256(kek, "minisbak/mac");
            this.verifierKey = BackupCrypto.INSTANCE.hkdfSha256(kek, "minisbak/verify");
            ArraysKt.fill$default(kek, (byte) 0, 0, 0, 6, (Object) null);
        }

        public final byte[] getDataKey() {
            return this.dataKey;
        }

        public final byte[] getSecretsKey() {
            return this.secretsKey;
        }

        public final byte[] getMacKey() {
            return this.macKey;
        }

        public final byte[] getVerifierKey() {
            return this.verifierKey;
        }

        public final String getVerifier() throws NoSuchAlgorithmException, InvalidKeyException {
            BackupCrypto backupCrypto = BackupCrypto.INSTANCE;
            byte[] bArr = this.verifierKey;
            byte[] bytes = "minisbak-v1".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] mac = backupCrypto.hmacSha256(bArr, bytes);
            Base64.Encoder encoder = Base64.getEncoder();
            byte[] bArrCopyOf = Arrays.copyOf(mac, 16);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            String strEncodeToString = encoder.encodeToString(bArrCopyOf);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }

        public final void destroy() {
            ArraysKt.fill$default(this.dataKey, (byte) 0, 0, 0, 6, (Object) null);
            ArraysKt.fill$default(this.secretsKey, (byte) 0, 0, 0, 6, (Object) null);
            ArraysKt.fill$default(this.macKey, (byte) 0, 0, 0, 6, (Object) null);
            ArraysKt.fill$default(this.verifierKey, (byte) 0, 0, 0, 6, (Object) null);
        }
    }

    public final byte[] makeSalt() {
        byte[] it = new byte[16];
        new SecureRandom().nextBytes(it);
        return it;
    }

    public final Keys deriveKeys(String passphrase, BackupManifest.Encryption.KDF kdf) throws UnsupportedKDFException, CorruptMemberException {
        Intrinsics.checkNotNullParameter(passphrase, "passphrase");
        Intrinsics.checkNotNullParameter(kdf, "kdf");
        try {
            byte[] salt = Base64.getDecoder().decode(kdf.getSalt());
            if (Intrinsics.areEqual(kdf.getAlg(), "pbkdf2-hmac-sha256")) {
                Integer iterations = kdf.getIterations();
                int iterations2 = iterations != null ? iterations.intValue() : PBKDF2_ITERATIONS;
                Intrinsics.checkNotNull(salt);
                return new Keys(pbkdf2(passphrase, salt, iterations2));
            }
            throw new UnsupportedKDFException(kdf.getAlg());
        } catch (IllegalArgumentException e) {
            throw new CorruptMemberException("manifest.encryption.kdf.salt");
        }
    }

    public final BackupManifest.Encryption.KDF currentKDF(byte[] salt) {
        Intrinsics.checkNotNullParameter(salt, "salt");
        String strEncodeToString = Base64.getEncoder().encodeToString(salt);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return new BackupManifest.Encryption.KDF("pbkdf2-hmac-sha256", strEncodeToString, (Integer) null, (Integer) null, (Integer) null, Integer.valueOf(PBKDF2_ITERATIONS), 28, (DefaultConstructorMarker) null);
    }

    private final byte[] pbkdf2(String passphrase, byte[] salt, int iterations) throws NoSuchAlgorithmException {
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        char[] charArray = passphrase.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        PBEKeySpec spec = new PBEKeySpec(charArray, salt, iterations, 256);
        try {
            byte[] encoded = factory.generateSecret(spec).getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
            return encoded;
        } finally {
            spec.clearPassword();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] hkdfSha256(byte[] ikm, String info) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] prk = hmacSha256(new byte[0], ikm);
        byte[] bytes = info.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return hmacSha256(prk, ArraysKt.plus(bytes, new byte[]{1}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] hmacSha256(byte[] key, byte[] data) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(key.length == 0 ? new byte[32] : key, "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public final void encryptFile(File source, File destination, byte[] key, String path) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        InputStream fileInputStream = new FileInputStream(source);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            OutputStream fileOutputStream = new FileOutputStream(destination);
            BufferedOutputStream bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192);
            try {
                BufferedOutputStream output = bufferedOutputStream;
                output.write(MAGIC);
                int index = 0;
                while (true) {
                    byte[] chunk = INSTANCE.readUpTo(input, 4194304);
                    if (chunk == null) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedInputStream, null);
                        return;
                    }
                    byte[] nonce = new byte[12];
                    new SecureRandom().nextBytes(nonce);
                    Cipher cipher = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
                    cipher.init(1, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, nonce));
                    cipher.updateAAD(INSTANCE.aad(path, index));
                    byte[] sealed = cipher.doFinal(chunk);
                    Intrinsics.checkNotNull(sealed);
                    byte[] combined = ArraysKt.plus(nonce, sealed);
                    output.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(combined.length).array());
                    output.write(combined);
                    index++;
                    try {
                        throw th;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(bufferedInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final void decryptFile(File source, File destination, byte[] key, String path) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        InputStream fileInputStream = new FileInputStream(source);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            byte[] header = new byte[MAGIC.length];
            if (!readFully$default(INSTANCE, input, header, 0, 4, null) || !Arrays.equals(header, MAGIC)) {
                throw new CorruptMemberException(path);
            }
            OutputStream fileOutputStream = new FileOutputStream(destination);
            BufferedOutputStream bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192);
            try {
                BufferedOutputStream output = bufferedOutputStream;
                INSTANCE.decryptStream(input, output, key, path);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedOutputStream, null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(bufferedInputStream, th3);
                throw th4;
            }
        }
    }

    public final void decryptStream(InputStream input, OutputStream output, byte[] key, String path) throws IOException, CorruptMemberException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        int index = 0;
        while (true) {
            byte[] lenBytes = new byte[4];
            int first = input.read();
            if (first >= 0) {
                lenBytes[0] = (byte) first;
                if (!readFully(input, lenBytes, 1)) {
                    throw new CorruptMemberException(path);
                }
                int length = ByteBuffer.wrap(lenBytes).order(ByteOrder.BIG_ENDIAN).getInt();
                if (length < 28 || length > 4194396) {
                    throw new CorruptMemberException(path);
                }
                byte[] body = new byte[length];
                if (!readFully$default(this, input, body, 0, 4, null)) {
                    throw new CorruptMemberException(path);
                }
                try {
                    Cipher cipher = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
                    try {
                        cipher.init(2, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, body, 0, 12));
                        cipher.updateAAD(aad(path, index));
                        output.write(cipher.doFinal(body, 12, body.length - 12));
                        index++;
                    } catch (Exception e) {
                        throw new CorruptMemberException(path);
                    }
                } catch (Exception e2) {
                }
            } else {
                return;
            }
        }
    }

    private final byte[] aad(String path, int segment) {
        byte[] bytes = (path + "#" + segment).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final String manifestMac(byte[] rawBytes, byte[] key) {
        Intrinsics.checkNotNullParameter(rawBytes, "rawBytes");
        Intrinsics.checkNotNullParameter(key, "key");
        String strEncodeToString = Base64.getEncoder().encodeToString(hmacSha256(key, rawBytes));
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final void verifyManifestMac(byte[] rawBytes, String expected, byte[] key) throws ManifestTamperedException {
        Intrinsics.checkNotNullParameter(rawBytes, "rawBytes");
        Intrinsics.checkNotNullParameter(expected, "expected");
        Intrinsics.checkNotNullParameter(key, "key");
        byte[] actual = Base64.getDecoder().decode(manifestMac(rawBytes, key));
        try {
            byte[] exp = Base64.getDecoder().decode(StringsKt.trim((CharSequence) expected).toString());
            if (!MessageDigest.isEqual(actual, exp)) {
                throw new ManifestTamperedException();
            }
        } catch (IllegalArgumentException e) {
            throw new ManifestTamperedException();
        }
    }

    public final boolean verifierMatches(String stored, Keys keys) {
        Intrinsics.checkNotNullParameter(stored, "stored");
        Intrinsics.checkNotNullParameter(keys, "keys");
        try {
            byte[] a = Base64.getDecoder().decode(stored);
            byte[] b = Base64.getDecoder().decode(keys.getVerifier());
            return MessageDigest.isEqual(a, b);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private final byte[] readUpTo(InputStream input, int max) throws IOException {
        byte[] buf = new byte[max];
        int read = 0;
        while (read < max) {
            int n = input.read(buf, read, max - read);
            if (n < 0) {
                break;
            }
            read += n;
        }
        if (read == 0) {
            return null;
        }
        if (read == max) {
            return buf;
        }
        byte[] bArrCopyOf = Arrays.copyOf(buf, read);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    static /* synthetic */ boolean readFully$default(BackupCrypto backupCrypto, InputStream inputStream, byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return backupCrypto.readFully(inputStream, bArr, i);
    }

    private final boolean readFully(InputStream input, byte[] buf, int offset) throws IOException {
        int read = offset;
        while (read < buf.length) {
            int n = input.read(buf, read, buf.length - read);
            if (n < 0) {
                return false;
            }
            read += n;
        }
        return true;
    }
}

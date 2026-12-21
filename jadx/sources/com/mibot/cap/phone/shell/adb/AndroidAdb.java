package com.mibot.cap.phone.shell.adb;

import android.content.Context;
import android.net.ssl.SSLSockets;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.mibot.core.adb.AdbIdentity;
import com.mibot.core.adb.AdbIdentitySource;
import com.mibot.core.adb.AdbKeyStore;
import com.mibot.core.adb.AdbTls;
import com.mibot.core.adb.KeyingMaterialExporter;
import com.mibot.core.adb.WrappedKeyFile;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidAdb.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/cap/phone/shell/adb/AndroidAdb;", "", "<init>", "()V", "KEYSTORE", "", "WRAP_ALIAS", "TAG", "exporter", "Lcom/mibot/core/adb/KeyingMaterialExporter;", "getExporter", "()Lcom/mibot/core/adb/KeyingMaterialExporter;", "source", "Lcom/mibot/core/adb/AdbIdentitySource;", "identities", "context", "Landroid/content/Context;", "identity", "Lcom/mibot/core/adb/AdbIdentity;", "pairingIdentity", "tls", "Lcom/mibot/core/adb/AdbTls;", "forget", "", "keyStore", "Lcom/mibot/core/adb/AdbKeyStore;", "wrappingKey", "Ljavax/crypto/SecretKey;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidAdb {
    private static final String KEYSTORE = "AndroidKeyStore";
    private static final String TAG = "MikaAdbKey";
    private static final String WRAP_ALIAS = "mika_adb_key_wrap";
    private static volatile AdbIdentitySource source;
    public static final AndroidAdb INSTANCE = new AndroidAdb();
    private static final KeyingMaterialExporter exporter = new KeyingMaterialExporter() { // from class: com.mibot.cap.phone.shell.adb.AndroidAdb$$ExternalSyntheticLambda0
        @Override // com.mibot.core.adb.KeyingMaterialExporter
        public final byte[] export(SSLSocket sSLSocket, String str, int i) {
            return AndroidAdb.exporter$lambda$0(sSLSocket, str, i);
        }
    };
    public static final int $stable = 8;

    private AndroidAdb() {
    }

    public final KeyingMaterialExporter getExporter() {
        return exporter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] exporter$lambda$0(SSLSocket socket, String label, int length) throws SSLException {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(label, "label");
        byte[] bArrExportKeyingMaterial = SSLSockets.exportKeyingMaterial(socket, label, new byte[0], length);
        if (bArrExportKeyingMaterial != null) {
            return bArrExportKeyingMaterial;
        }
        throw new SSLException("keying material export failed");
    }

    public final AdbIdentitySource identities(Context context) {
        AdbIdentitySource it;
        Intrinsics.checkNotNullParameter(context, "context");
        AdbIdentitySource adbIdentitySource = source;
        if (adbIdentitySource == null) {
            synchronized (this) {
                it = source;
                if (it == null) {
                    it = new AdbIdentitySource(INSTANCE.keyStore(context), new Function0() { // from class: com.mibot.cap.phone.shell.adb.AndroidAdb$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AndroidAdb.identities$lambda$4$lambda$1();
                        }
                    }, new Function2() { // from class: com.mibot.cap.phone.shell.adb.AndroidAdb$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AndroidAdb.identities$lambda$4$lambda$2((String) obj, (Throwable) obj2);
                        }
                    });
                    source = it;
                }
            }
            return it;
        }
        return adbIdentitySource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String identities$lambda$4$lambda$1() {
        return "mika@" + Build.MODEL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit identities$lambda$4$lambda$2(String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.w(TAG, msg, e);
        return Unit.INSTANCE;
    }

    public final AdbIdentity identity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return identities(context).forConnect();
    }

    public final AdbIdentity pairingIdentity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return identities(context).forPairing();
    }

    public final AdbTls tls(AdbIdentity identity) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        return new AdbTls(identity, exporter, null, 4, null);
    }

    public final void forget(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        identities(context).forget();
    }

    private final AdbKeyStore keyStore(Context context) {
        WrappedKeyFile file = new WrappedKeyFile(new File(context.getApplicationContext().getNoBackupFilesDir(), "adb/adbkey.bin"), new Function0() { // from class: com.mibot.cap.phone.shell.adb.AndroidAdb$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidAdb.keyStore$lambda$5();
            }
        });
        return new AdbKeyStore() { // from class: com.mibot.cap.phone.shell.adb.AndroidAdb.keyStore.1
            private final /* synthetic */ WrappedKeyFile $$delegate_0;

            @Override // com.mibot.core.adb.AdbKeyStore
            public byte[] read() {
                return this.$$delegate_0.read();
            }

            @Override // com.mibot.core.adb.AdbKeyStore
            public void write(byte[] pkcs8) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
                Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
                this.$$delegate_0.write(pkcs8);
            }

            {
                this.$$delegate_0 = this.$file;
            }

            @Override // com.mibot.core.adb.AdbKeyStore
            public void clear() {
                this.$file.clear();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AnonymousClass1 anonymousClass1 = this;
                    KeyStore $this$clear_u24lambda_u241_u24lambda_u240 = KeyStore.getInstance(AndroidAdb.KEYSTORE);
                    $this$clear_u24lambda_u241_u24lambda_u240.load(null);
                    $this$clear_u24lambda_u241_u24lambda_u240.deleteEntry(AndroidAdb.WRAP_ALIAS);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecretKey keyStore$lambda$5() {
        return INSTANCE.wrappingKey();
    }

    private final SecretKey wrappingKey() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore ks = KeyStore.getInstance(KEYSTORE);
        ks.load(null);
        Key key = ks.getKey(WRAP_ALIAS, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey == null) {
            KeyGenerator gen = KeyGenerator.getInstance("AES", KEYSTORE);
            gen.init(new KeyGenParameterSpec.Builder(WRAP_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            SecretKey secretKeyGenerateKey = gen.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
            return secretKeyGenerateKey;
        }
        SecretKey it = secretKey;
        return it;
    }
}

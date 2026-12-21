package com.mibot.core.adb;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Base64;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/adb/AdbIdentity;", "", "keyPair", "Ljava/security/KeyPair;", HintConstants.AUTOFILL_HINT_NAME, "", "<init>", "(Ljava/security/KeyPair;Ljava/lang/String;)V", "getKeyPair", "()Ljava/security/KeyPair;", "getName", "()Ljava/lang/String;", "publicKey", "Ljava/security/interfaces/RSAPublicKey;", "getPublicKey", "()Ljava/security/interfaces/RSAPublicKey;", "certificate", "Ljava/security/cert/X509Certificate;", "getCertificate", "()Ljava/security/cert/X509Certificate;", "certificate$delegate", "Lkotlin/Lazy;", "adbPublicKey", "getAdbPublicKey", "adbPublicKey$delegate", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbIdentity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BigInteger PUBLIC_EXPONENT;

    /* JADX INFO: renamed from: adbPublicKey$delegate, reason: from kotlin metadata */
    private final Lazy adbPublicKey;

    /* JADX INFO: renamed from: certificate$delegate, reason: from kotlin metadata */
    private final Lazy certificate;
    private final KeyPair keyPair;
    private final String name;

    public AdbIdentity(KeyPair keyPair, String name) {
        Intrinsics.checkNotNullParameter(keyPair, "keyPair");
        Intrinsics.checkNotNullParameter(name, "name");
        this.keyPair = keyPair;
        this.name = name;
        this.certificate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.adb.AdbIdentity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdbIdentity.certificate_delegate$lambda$0(this.f$0);
            }
        });
        this.adbPublicKey = LazyKt.lazy(new Function0() { // from class: com.mibot.core.adb.AdbIdentity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdbIdentity.adbPublicKey_delegate$lambda$1(this.f$0);
            }
        });
    }

    public final KeyPair getKeyPair() {
        return this.keyPair;
    }

    public final String getName() {
        return this.name;
    }

    public final RSAPublicKey getPublicKey() {
        PublicKey publicKey = this.keyPair.getPublic();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        return (RSAPublicKey) publicKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X509Certificate certificate_delegate$lambda$0(AdbIdentity this$0) {
        return SelfSignedCertificate.INSTANCE.create(this$0.keyPair);
    }

    public final X509Certificate getCertificate() {
        return (X509Certificate) this.certificate.getValue();
    }

    public final String getAdbPublicKey() {
        return (String) this.adbPublicKey.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String adbPublicKey_delegate$lambda$1(AdbIdentity this$0) {
        return Base64.getEncoder().encodeToString(AdbPublicKey.INSTANCE.encode(this$0.getPublicKey())) + StringUtils.SPACE + new Regex("\\s").replace(this$0.name, "_");
    }

    /* JADX INFO: compiled from: AdbIdentity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0012J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0005H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/adb/AdbIdentity$Companion;", "", "<init>", "()V", "PUBLIC_EXPONENT", "Ljava/math/BigInteger;", "getPUBLIC_EXPONENT", "()Ljava/math/BigInteger;", "generate", "Lcom/mibot/core/adb/AdbIdentity;", HintConstants.AUTOFILL_HINT_NAME, "", "fromPkcs8", "pkcs8", "", "publicExponent", "key", "Ljava/security/interfaces/RSAPrivateKey;", "publicExponent$core", "signsWith", "", "e", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BigInteger getPUBLIC_EXPONENT() {
            return AdbIdentity.PUBLIC_EXPONENT;
        }

        public final AdbIdentity generate(String name) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(name, "name");
            KeyPairGenerator g = KeyPairGenerator.getInstance("RSA");
            g.initialize(new RSAKeyGenParameterSpec(2048, getPUBLIC_EXPONENT()));
            KeyPair keyPairGenerateKeyPair = g.generateKeyPair();
            Intrinsics.checkNotNullExpressionValue(keyPairGenerateKeyPair, "generateKeyPair(...)");
            return new AdbIdentity(keyPairGenerateKeyPair, name);
        }

        public final AdbIdentity fromPkcs8(byte[] pkcs8, String name) throws InvalidKeySpecException, NoSuchAlgorithmException, AdbKeyUnreadableException {
            Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
            Intrinsics.checkNotNullParameter(name, "name");
            KeyFactory kf = KeyFactory.getInstance("RSA");
            try {
                PrivateKey priv = kf.generatePrivate(new PKCS8EncodedKeySpec(pkcs8));
                RSAPrivateKey rsa = priv instanceof RSAPrivateKey ? (RSAPrivateKey) priv : null;
                if (rsa == null) {
                    throw new AdbKeyUnreadableException("stored key is not RSA (" + priv.getClass().getSimpleName() + ")", null, 2, null);
                }
                PublicKey publicKeyGeneratePublic = kf.generatePublic(new RSAPublicKeySpec(rsa.getModulus(), publicExponent$core(rsa, pkcs8)));
                Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                RSAPublicKey pub = (RSAPublicKey) publicKeyGeneratePublic;
                return new AdbIdentity(new KeyPair(pub, rsa), name);
            } catch (Exception e) {
                throw new AdbKeyUnreadableException("stored key is not valid PKCS#8", e);
            }
        }

        public final BigInteger publicExponent$core(RSAPrivateKey key, byte[] pkcs8) throws AdbKeyUnreadableException {
            BigInteger it;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
            RSAPrivateCrtKey rSAPrivateCrtKey = key instanceof RSAPrivateCrtKey ? (RSAPrivateCrtKey) key : null;
            if (rSAPrivateCrtKey != null && (it = rSAPrivateCrtKey.getPublicExponent()) != null) {
                if (!(it.signum() > 0)) {
                    it = null;
                }
                if (it != null) {
                    return it;
                }
            }
            BigInteger it2 = Pkcs8Rsa.INSTANCE.publicExponent(pkcs8);
            if (it2 != null) {
                if (!(it2.signum() > 0)) {
                    it2 = null;
                }
                if (it2 != null) {
                    return it2;
                }
            }
            if (signsWith(key, getPUBLIC_EXPONENT())) {
                return getPUBLIC_EXPONENT();
            }
            throw new AdbKeyUnreadableException("cannot recover the public exponent of the stored key", null, 2, null);
        }

        private final boolean signsWith(RSAPrivateKey key, BigInteger e) {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                PublicKey pub = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(key.getModulus(), e));
                byte[] data = "mika-adb-key-check".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(data, "getBytes(...)");
                Signature $this$signsWith_u24lambda_u246_u24lambda_u244 = Signature.getInstance("SHA256withRSA");
                $this$signsWith_u24lambda_u246_u24lambda_u244.initSign(key);
                $this$signsWith_u24lambda_u246_u24lambda_u244.update(data);
                byte[] sig = $this$signsWith_u24lambda_u246_u24lambda_u244.sign();
                Signature $this$signsWith_u24lambda_u246_u24lambda_u245 = Signature.getInstance("SHA256withRSA");
                $this$signsWith_u24lambda_u246_u24lambda_u245.initVerify(pub);
                $this$signsWith_u24lambda_u246_u24lambda_u245.update(data);
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf($this$signsWith_u24lambda_u246_u24lambda_u245.verify(sig)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }
    }

    static {
        BigInteger F4 = RSAKeyGenParameterSpec.F4;
        Intrinsics.checkNotNullExpressionValue(F4, "F4");
        PUBLIC_EXPONENT = F4;
    }
}

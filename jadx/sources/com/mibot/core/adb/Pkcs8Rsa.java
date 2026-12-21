package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/mibot/core/adb/Pkcs8Rsa;", "", "<init>", "()V", "publicExponent", "Ljava/math/BigInteger;", "pkcs8", "", "Der", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pkcs8Rsa {
    public static final Pkcs8Rsa INSTANCE = new Pkcs8Rsa();

    private Pkcs8Rsa() {
    }

    public final BigInteger publicExponent(byte[] pkcs8) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
        try {
            Result.Companion companion = Result.INSTANCE;
            Pkcs8Rsa pkcs8Rsa = this;
            byte[] info = new Der(pkcs8).read(48);
            Der $this$publicExponent_u24lambda_u241_u24lambda_u240 = new Der(info);
            $this$publicExponent_u24lambda_u241_u24lambda_u240.read(2);
            $this$publicExponent_u24lambda_u241_u24lambda_u240.read(48);
            byte[] inner = $this$publicExponent_u24lambda_u241_u24lambda_u240.read(4);
            Der rsa = new Der(new Der(inner).read(48));
            rsa.read(2);
            rsa.read(2);
            objM13175constructorimpl = Result.m13175constructorimpl(new BigInteger(rsa.read(2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (BigInteger) objM13175constructorimpl;
    }

    /* JADX INFO: compiled from: AdbIdentity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mibot/core/adb/Pkcs8Rsa$Der;", "", "b", "", "<init>", "([B)V", "pos", "", "read", "tag", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Der {
        private final byte[] b;
        private int pos;

        public Der(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            this.b = b;
        }

        public final byte[] read(int tag) {
            byte[] bArr = this.b;
            int i = this.pos;
            this.pos = i + 1;
            if (!((bArr[i] & 255) == tag)) {
                throw new IllegalArgumentException("unexpected tag".toString());
            }
            byte[] bArr2 = this.b;
            int i2 = this.pos;
            this.pos = i2 + 1;
            int len = bArr2[i2] & 255;
            if (len >= 128) {
                int n = len & 127;
                if (!(1 <= n && n < 4)) {
                    throw new IllegalArgumentException("unsupported length".toString());
                }
                len = 0;
                for (int i3 = 0; i3 < n; i3++) {
                    byte[] bArr3 = this.b;
                    int i4 = this.pos;
                    this.pos = i4 + 1;
                    len = (len << 8) | (bArr3[i4] & 255);
                }
            }
            if (!(this.pos + len <= this.b.length)) {
                throw new IllegalArgumentException("truncated".toString());
            }
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(this.b, this.pos, this.pos + len);
            this.pos += len;
            return bArrCopyOfRange;
        }
    }
}

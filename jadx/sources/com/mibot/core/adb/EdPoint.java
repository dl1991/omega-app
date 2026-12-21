package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import java.math.BigInteger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: compiled from: Ed25519.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\t\u0010\u000b\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/adb/EdPoint;", "", "x", "Ljava/math/BigInteger;", "y", CompressorStreamFactory.Z, "t", "<init>", "(Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;)V", "plus", "o", "unaryMinus", "minus", "times", "k", "affine", "Lkotlin/Pair;", "encode", "", "equals", "", "other", "hashCode", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EdPoint {
    private static final EdPoint BASE;
    private static final BigInteger D;
    private static final BigInteger D2;
    private static final EdPoint IDENTITY;
    private static final BigInteger L;
    private static final BigInteger P;
    private static final BigInteger SQRT_M1;
    private final BigInteger t;
    private final BigInteger x;
    private final BigInteger y;
    private final BigInteger z;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BigInteger TWO = BigInteger.valueOf(2);

    public /* synthetic */ EdPoint(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DefaultConstructorMarker defaultConstructorMarker) {
        this(bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }

    private EdPoint(BigInteger x, BigInteger y, BigInteger z, BigInteger t) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.t = t;
    }

    public final EdPoint plus(EdPoint o) {
        Intrinsics.checkNotNullParameter(o, "o");
        BigInteger bigIntegerSubtract = this.y.subtract(this.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        BigInteger bigIntegerSubtract2 = o.y.subtract(o.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
        BigInteger bigIntegerMultiply = bigIntegerSubtract.multiply(bigIntegerSubtract2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger a = bigIntegerMultiply.remainder(P);
        Intrinsics.checkNotNullExpressionValue(a, "remainder(...)");
        BigInteger bigIntegerAdd = this.y.add(this.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
        BigInteger bigIntegerAdd2 = o.y.add(o.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd2, "add(...)");
        BigInteger bigIntegerMultiply2 = bigIntegerAdd.multiply(bigIntegerAdd2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        BigInteger b = bigIntegerMultiply2.remainder(P);
        Intrinsics.checkNotNullExpressionValue(b, "remainder(...)");
        BigInteger bigIntegerMultiply3 = this.t.multiply(D2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply3, "multiply(...)");
        BigInteger bigIntegerRemainder = bigIntegerMultiply3.remainder(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
        BigInteger bigIntegerMultiply4 = bigIntegerRemainder.multiply(o.t);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply4, "multiply(...)");
        BigInteger c = bigIntegerMultiply4.remainder(P);
        Intrinsics.checkNotNullExpressionValue(c, "remainder(...)");
        BigInteger bigInteger = this.z;
        BigInteger TWO2 = TWO;
        Intrinsics.checkNotNullExpressionValue(TWO2, "TWO");
        BigInteger bigIntegerMultiply5 = bigInteger.multiply(TWO2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply5, "multiply(...)");
        BigInteger bigIntegerMultiply6 = bigIntegerMultiply5.multiply(o.z);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply6, "multiply(...)");
        BigInteger d = bigIntegerMultiply6.remainder(P);
        Intrinsics.checkNotNullExpressionValue(d, "remainder(...)");
        BigInteger e = b.subtract(a);
        Intrinsics.checkNotNullExpressionValue(e, "subtract(...)");
        BigInteger f = d.subtract(c);
        Intrinsics.checkNotNullExpressionValue(f, "subtract(...)");
        BigInteger g = d.add(c);
        Intrinsics.checkNotNullExpressionValue(g, "add(...)");
        BigInteger h = b.add(a);
        Intrinsics.checkNotNullExpressionValue(h, "add(...)");
        BigInteger bigIntegerMultiply7 = e.multiply(f);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply7, "multiply(...)");
        BigInteger bigIntegerRemainder2 = bigIntegerMultiply7.remainder(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder2, "remainder(...)");
        BigInteger bigIntegerMultiply8 = g.multiply(h);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply8, "multiply(...)");
        BigInteger bigIntegerRemainder3 = bigIntegerMultiply8.remainder(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder3, "remainder(...)");
        BigInteger bigIntegerMultiply9 = f.multiply(g);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply9, "multiply(...)");
        BigInteger bigIntegerRemainder4 = bigIntegerMultiply9.remainder(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder4, "remainder(...)");
        BigInteger bigIntegerMultiply10 = e.multiply(h);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply10, "multiply(...)");
        BigInteger bigIntegerRemainder5 = bigIntegerMultiply10.remainder(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder5, "remainder(...)");
        return new EdPoint(bigIntegerRemainder2, bigIntegerRemainder3, bigIntegerRemainder4, bigIntegerRemainder5);
    }

    public final EdPoint unaryMinus() {
        BigInteger bigInteger = P;
        BigInteger bigIntegerMod = this.x.mod(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMod, "mod(...)");
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerMod);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        BigInteger bigInteger2 = this.y;
        BigInteger bigInteger3 = this.z;
        BigInteger bigInteger4 = P;
        BigInteger bigIntegerMod2 = this.t.mod(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMod2, "mod(...)");
        BigInteger bigIntegerSubtract2 = bigInteger4.subtract(bigIntegerMod2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
        return new EdPoint(bigIntegerSubtract, bigInteger2, bigInteger3, bigIntegerSubtract2);
    }

    public final EdPoint minus(EdPoint o) {
        Intrinsics.checkNotNullParameter(o, "o");
        return plus(o.unaryMinus());
    }

    public final EdPoint times(BigInteger k) {
        Intrinsics.checkNotNullParameter(k, "k");
        if (!(k.signum() >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        EdPoint acc = IDENTITY;
        for (int i = k.bitLength() - 1; -1 < i; i--) {
            acc = acc.plus(acc);
            if (k.testBit(i)) {
                acc = acc.plus(this);
            }
        }
        return acc;
    }

    public final Pair<BigInteger, BigInteger> affine() {
        BigInteger zi = this.z.mod(P).modInverse(P);
        BigInteger bigInteger = this.x;
        Intrinsics.checkNotNull(zi);
        BigInteger bigIntegerMultiply = bigInteger.multiply(zi);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(P);
        BigInteger bigIntegerMultiply2 = this.y.multiply(zi);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        return TuplesKt.to(bigIntegerMod, bigIntegerMultiply2.mod(P));
    }

    public final byte[] encode() {
        BigInteger zi = this.z.mod(P).modInverse(P);
        BigInteger bigInteger = this.x;
        Intrinsics.checkNotNull(zi);
        BigInteger bigIntegerMultiply = bigInteger.multiply(zi);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger ax = bigIntegerMultiply.remainder(P);
        Intrinsics.checkNotNullExpressionValue(ax, "remainder(...)");
        BigInteger bigIntegerMultiply2 = this.y.multiply(zi);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        BigInteger ay = bigIntegerMultiply2.mod(P);
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(ay);
        byte[] out = companion.toLe(ay, 32);
        if (ax.mod(P).testBit(0)) {
            out[31] = (byte) (out[31] | 128);
        }
        return out;
    }

    public boolean equals(Object other) {
        if (other instanceof EdPoint) {
            BigInteger bigIntegerMultiply = this.x.multiply(((EdPoint) other).z);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
            BigInteger bigIntegerMultiply2 = ((EdPoint) other).x.multiply(this.z);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
            BigInteger bigIntegerSubtract = bigIntegerMultiply.subtract(bigIntegerMultiply2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
            if (bigIntegerSubtract.mod(P).signum() == 0) {
                BigInteger bigIntegerMultiply3 = this.y.multiply(((EdPoint) other).z);
                Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply3, "multiply(...)");
                BigInteger bigIntegerMultiply4 = ((EdPoint) other).y.multiply(this.z);
                Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply4, "multiply(...)");
                BigInteger bigIntegerSubtract2 = bigIntegerMultiply3.subtract(bigIntegerMultiply4);
                Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
                if (bigIntegerSubtract2.mod(P).signum() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(encode());
    }

    /* JADX INFO: compiled from: Ed25519.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0018J\u0016\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\""}, d2 = {"Lcom/mibot/core/adb/EdPoint$Companion;", "", "<init>", "()V", "TWO", "Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "Ljava/math/BigInteger;", "P", "getP", "()Ljava/math/BigInteger;", "L", "getL", "D", "D2", "SQRT_M1", "IDENTITY", "Lcom/mibot/core/adb/EdPoint;", "getIDENTITY", "()Lcom/mibot/core/adb/EdPoint;", "BASE", "getBASE", "decode", "bytes", "", "fromLe", "b", "toLe", "n", "len", "", "hex", "s", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BigInteger getP() {
            return EdPoint.P;
        }

        public final BigInteger getL() {
            return EdPoint.L;
        }

        public final EdPoint getIDENTITY() {
            return EdPoint.IDENTITY;
        }

        public final EdPoint getBASE() {
            return EdPoint.BASE;
        }

        public final EdPoint decode(byte[] bytes) {
            BigInteger bigIntegerRemainder;
            boolean z;
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            if (bytes.length != 32) {
                return null;
            }
            byte[] raw = Arrays.copyOf(bytes, bytes.length);
            Intrinsics.checkNotNullExpressionValue(raw, "copyOf(...)");
            int sign = (raw[31] >>> 7) & 1;
            raw[31] = (byte) (raw[31] & 127);
            BigInteger y = fromLe(raw);
            if (y.compareTo(getP()) >= 0) {
                return null;
            }
            BigInteger bigIntegerMultiply = y.multiply(y);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
            BigInteger yy = bigIntegerMultiply.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(yy, "remainder(...)");
            BigInteger ONE = BigInteger.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
            BigInteger bigIntegerSubtract = yy.subtract(ONE);
            Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
            BigInteger u = bigIntegerSubtract.mod(getP());
            BigInteger bigIntegerMultiply2 = EdPoint.D.multiply(yy);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
            BigInteger ONE2 = BigInteger.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE2, "ONE");
            BigInteger bigIntegerAdd = bigIntegerMultiply2.add(ONE2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
            BigInteger v = bigIntegerAdd.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(v, "remainder(...)");
            BigInteger bigIntegerMultiply3 = v.multiply(v);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply3, "multiply(...)");
            BigInteger bigIntegerRemainder2 = bigIntegerMultiply3.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder2, "remainder(...)");
            BigInteger bigIntegerMultiply4 = bigIntegerRemainder2.multiply(v);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply4, "multiply(...)");
            BigInteger v3 = bigIntegerMultiply4.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(v3, "remainder(...)");
            BigInteger bigIntegerMultiply5 = v3.multiply(v3);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply5, "multiply(...)");
            BigInteger bigIntegerRemainder3 = bigIntegerMultiply5.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder3, "remainder(...)");
            BigInteger bigIntegerMultiply6 = bigIntegerRemainder3.multiply(v);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply6, "multiply(...)");
            BigInteger v7 = bigIntegerMultiply6.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(v7, "remainder(...)");
            Intrinsics.checkNotNull(u);
            BigInteger bigIntegerMultiply7 = u.multiply(v3);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply7, "multiply(...)");
            BigInteger bigIntegerRemainder4 = bigIntegerMultiply7.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder4, "remainder(...)");
            BigInteger bigIntegerMultiply8 = u.multiply(v7);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply8, "multiply(...)");
            BigInteger bigIntegerRemainder5 = bigIntegerMultiply8.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder5, "remainder(...)");
            BigInteger p = getP();
            BigInteger bigIntegerValueOf = BigInteger.valueOf(5L);
            Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
            BigInteger bigIntegerSubtract2 = p.subtract(bigIntegerValueOf);
            Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
            BigInteger bigIntegerModPow = bigIntegerRemainder5.modPow(bigIntegerSubtract2.shiftRight(3), getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerModPow, "modPow(...)");
            BigInteger bigIntegerMultiply9 = bigIntegerRemainder4.multiply(bigIntegerModPow);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply9, "multiply(...)");
            BigInteger x = bigIntegerMultiply9.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(x, "remainder(...)");
            BigInteger bigIntegerMultiply10 = v.multiply(x);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply10, "multiply(...)");
            BigInteger bigIntegerRemainder6 = bigIntegerMultiply10.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder6, "remainder(...)");
            BigInteger bigIntegerMultiply11 = bigIntegerRemainder6.multiply(x);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply11, "multiply(...)");
            BigInteger vxx = bigIntegerMultiply11.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(vxx, "remainder(...)");
            if (Intrinsics.areEqual(vxx, u)) {
                bigIntegerRemainder = x;
            } else {
                BigInteger bigIntegerSubtract3 = getP().subtract(u);
                Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract3, "subtract(...)");
                if (Intrinsics.areEqual(vxx, bigIntegerSubtract3.mod(getP()))) {
                    BigInteger bigIntegerMultiply12 = x.multiply(EdPoint.SQRT_M1);
                    Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply12, "multiply(...)");
                    bigIntegerRemainder = bigIntegerMultiply12.remainder(getP());
                    Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
                } else {
                    return null;
                }
            }
            BigInteger x2 = bigIntegerRemainder;
            if (x2.signum() == 0) {
                z = true;
                if (sign == 1) {
                    return null;
                }
            } else {
                z = true;
            }
            if (x2.testBit(0) != (sign == z ? z : false)) {
                BigInteger bigIntegerSubtract4 = getP().subtract(x2);
                Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract4, "subtract(...)");
                x2 = bigIntegerSubtract4;
            }
            BigInteger ONE3 = BigInteger.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE3, "ONE");
            BigInteger bigIntegerMultiply13 = x2.multiply(y);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply13, "multiply(...)");
            BigInteger bigIntegerRemainder7 = bigIntegerMultiply13.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder7, "remainder(...)");
            return new EdPoint(x2, y, ONE3, bigIntegerRemainder7, null);
        }

        public final BigInteger fromLe(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            return new BigInteger(1, ArraysKt.reversedArray(b));
        }

        public final byte[] toLe(BigInteger n, int len) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(n, "n");
            byte[] be = n.toByteArray();
            byte[] out = new byte[len];
            int i = 0;
            int iMin = Math.min(len, be.length);
            while (true) {
                z = true;
                if (i >= iMin) {
                    break;
                }
                out[i] = be[(be.length - 1) - i];
                i++;
            }
            int i2 = be.length;
            if (i2 > len) {
                Intrinsics.checkNotNull(be);
                byte[] $this$all$iv = ArraysKt.copyOfRange(be, 0, be.length - len);
                int length = $this$all$iv.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z2 = true;
                        break;
                    }
                    byte element$iv = $this$all$iv[i3];
                    byte it = element$iv == 0 ? (byte) 1 : (byte) 0;
                    if (it == 0) {
                        z2 = false;
                        break;
                    }
                    i3++;
                }
                if (!z2) {
                    z = false;
                }
            }
            if (z) {
                return out;
            }
            throw new IllegalArgumentException("value too large".toString());
        }

        public final byte[] hex(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            int length = s.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                String strSubstring = s.substring(i2, i2 + 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                bArr[i] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            }
            return bArr;
        }
    }

    static {
        BigInteger bigIntegerPow = TWO.pow(255);
        Intrinsics.checkNotNullExpressionValue(bigIntegerPow, "pow(...)");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(19L);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        BigInteger bigIntegerSubtract = bigIntegerPow.subtract(bigIntegerValueOf);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        P = bigIntegerSubtract;
        BigInteger bigIntegerPow2 = TWO.pow(252);
        Intrinsics.checkNotNullExpressionValue(bigIntegerPow2, "pow(...)");
        BigInteger bigIntegerAdd = bigIntegerPow2.add(new BigInteger("27742317777372353535851937790883648493"));
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
        L = bigIntegerAdd;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(-121665L);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf2, "valueOf(...)");
        BigInteger bigIntegerModInverse = BigInteger.valueOf(121666L).modInverse(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerModInverse, "modInverse(...)");
        BigInteger bigIntegerMultiply = bigIntegerValueOf2.multiply(bigIntegerModInverse);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMod, "mod(...)");
        D = bigIntegerMod;
        BigInteger bigInteger = D;
        BigInteger TWO2 = TWO;
        Intrinsics.checkNotNullExpressionValue(TWO2, "TWO");
        BigInteger bigIntegerMultiply2 = bigInteger.multiply(TWO2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        BigInteger bigIntegerRemainder = bigIntegerMultiply2.remainder(P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
        D2 = bigIntegerRemainder;
        BigInteger bigInteger2 = TWO;
        BigInteger bigInteger3 = P;
        BigInteger ONE = BigInteger.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        BigInteger bigIntegerSubtract2 = bigInteger3.subtract(ONE);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
        BigInteger bigIntegerModPow = bigInteger2.modPow(bigIntegerSubtract2.shiftRight(2), P);
        Intrinsics.checkNotNullExpressionValue(bigIntegerModPow, "modPow(...)");
        SQRT_M1 = bigIntegerModPow;
        BigInteger ZERO = BigInteger.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        BigInteger ONE2 = BigInteger.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE2, "ONE");
        BigInteger ONE3 = BigInteger.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE3, "ONE");
        BigInteger ZERO2 = BigInteger.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        IDENTITY = new EdPoint(ZERO, ONE2, ONE3, ZERO2);
        EdPoint edPointDecode = INSTANCE.decode(INSTANCE.hex("5866666666666666666666666666666666666666666666666666666666666666"));
        if (edPointDecode != null) {
            BASE = edPointDecode;
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}

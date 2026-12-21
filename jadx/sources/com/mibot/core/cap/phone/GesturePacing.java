package com.mibot.core.cap.phone;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.Pace;
import com.openminis.app.ui.chat.ToolDurationWire;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: GesturePacing.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0004,-./B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J2\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019J\"\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0019H\u0002J\u000e\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000fJJ\u0010%\u001a\u00020&2\u0018\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0\u00180(2\u0006\u0010$\u001a\u00020\u000f2\b\b\u0002\u0010*\u001a\u00020\u000b2\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u00060"}, d2 = {"Lcom/mibot/core/cap/phone/GesturePacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/phone/GesturePacing$Limits;", "<init>", "(Lkotlin/random/Random;Lcom/mibot/core/cap/phone/GesturePacing$Limits;)V", "getLimits", "()Lcom/mibot/core/cap/phone/GesturePacing$Limits;", "paced", "", "getPaced", "()Z", "approach", "", "press", "doublePress", "doubleGap", "pick", "r", "Lkotlin/ranges/LongRange;", "instant", "within", "Lkotlin/Pair;", "", "left", "top", "right", "bottom", "near", "x", "y", "offset", "reach", ToolDurationWire.KEY, "durationMs", "stroke", "Lcom/mibot/core/cap/phone/GesturePacing$Stroke;", "path", "", "", "bow", "bounds", "Limits", "Point", "Stroke", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GesturePacing {
    private static final int CURVE_SEGMENTS = 32;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final GesturePacing Instant = new GesturePacing(0 == true ? 1 : 0, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    public static final long TAP_MS = 50;
    private final Limits limits;
    private final Random random;

    public GesturePacing(Random random, Limits limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.random = random;
        this.limits = limits;
    }

    public /* synthetic */ GesturePacing(Random random, Limits limits, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Limits limits2;
        if ((i & 2) != 0) {
            limits2 = new Limits(null, null, null, null, 0.0d, 0, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, 0, 0L, null, 131071, null);
        } else {
            limits2 = limits;
        }
        this(random, limits2);
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\t\u0010?\u001a\u00020\u0015HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\b0\u0017HÆ\u0003J¹\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\nHÖ\u0001J\t\u0010F\u001a\u00020GHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006H"}, d2 = {"Lcom/mibot/core/cap/phone/GesturePacing$Limits;", "", "approachMs", "Lkotlin/ranges/LongRange;", "pressMs", "doublePressMs", "doubleGapMs", "jitterFraction", "", "maxJitterPx", "", "minJitterSpanPx", "pointJitterPx", "durationJitter", "holdStretch", "stillPx", "bowFraction", "maxBowPx", "sampleMs", "maxPoints", "dragMs", "", "flingEndSpeed", "Lkotlin/ranges/ClosedFloatingPointRange;", "<init>", "(Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;DIIIDDDDDLkotlin/ranges/LongRange;IJLkotlin/ranges/ClosedFloatingPointRange;)V", "getApproachMs", "()Lkotlin/ranges/LongRange;", "getPressMs", "getDoublePressMs", "getDoubleGapMs", "getJitterFraction", "()D", "getMaxJitterPx", "()I", "getMinJitterSpanPx", "getPointJitterPx", "getDurationJitter", "getHoldStretch", "getStillPx", "getBowFraction", "getMaxBowPx", "getSampleMs", "getMaxPoints", "getDragMs", "()J", "getFlingEndSpeed", "()Lkotlin/ranges/ClosedFloatingPointRange;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final LongRange approachMs;
        private final double bowFraction;
        private final LongRange doubleGapMs;
        private final LongRange doublePressMs;
        private final long dragMs;
        private final double durationJitter;
        private final ClosedFloatingPointRange<Double> flingEndSpeed;
        private final double holdStretch;
        private final double jitterFraction;
        private final double maxBowPx;
        private final int maxJitterPx;
        private final int maxPoints;
        private final int minJitterSpanPx;
        private final int pointJitterPx;
        private final LongRange pressMs;
        private final LongRange sampleMs;
        private final double stillPx;

        public Limits() {
            this(null, null, null, null, 0.0d, 0, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, 0, 0L, null, 131071, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LongRange getApproachMs() {
            return this.approachMs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final double getHoldStretch() {
            return this.holdStretch;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final double getStillPx() {
            return this.stillPx;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final double getBowFraction() {
            return this.bowFraction;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final double getMaxBowPx() {
            return this.maxBowPx;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final LongRange getSampleMs() {
            return this.sampleMs;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final int getMaxPoints() {
            return this.maxPoints;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final long getDragMs() {
            return this.dragMs;
        }

        public final ClosedFloatingPointRange<Double> component17() {
            return this.flingEndSpeed;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LongRange getPressMs() {
            return this.pressMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LongRange getDoublePressMs() {
            return this.doublePressMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LongRange getDoubleGapMs() {
            return this.doubleGapMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getJitterFraction() {
            return this.jitterFraction;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMaxJitterPx() {
            return this.maxJitterPx;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getMinJitterSpanPx() {
            return this.minJitterSpanPx;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getPointJitterPx() {
            return this.pointJitterPx;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final double getDurationJitter() {
            return this.durationJitter;
        }

        public final Limits copy(LongRange approachMs, LongRange pressMs, LongRange doublePressMs, LongRange doubleGapMs, double jitterFraction, int maxJitterPx, int minJitterSpanPx, int pointJitterPx, double durationJitter, double holdStretch, double stillPx, double bowFraction, double maxBowPx, LongRange sampleMs, int maxPoints, long dragMs, ClosedFloatingPointRange<Double> flingEndSpeed) {
            Intrinsics.checkNotNullParameter(approachMs, "approachMs");
            Intrinsics.checkNotNullParameter(pressMs, "pressMs");
            Intrinsics.checkNotNullParameter(doublePressMs, "doublePressMs");
            Intrinsics.checkNotNullParameter(doubleGapMs, "doubleGapMs");
            Intrinsics.checkNotNullParameter(sampleMs, "sampleMs");
            Intrinsics.checkNotNullParameter(flingEndSpeed, "flingEndSpeed");
            return new Limits(approachMs, pressMs, doublePressMs, doubleGapMs, jitterFraction, maxJitterPx, minJitterSpanPx, pointJitterPx, durationJitter, holdStretch, stillPx, bowFraction, maxBowPx, sampleMs, maxPoints, dragMs, flingEndSpeed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.approachMs, limits.approachMs) && Intrinsics.areEqual(this.pressMs, limits.pressMs) && Intrinsics.areEqual(this.doublePressMs, limits.doublePressMs) && Intrinsics.areEqual(this.doubleGapMs, limits.doubleGapMs) && Double.compare(this.jitterFraction, limits.jitterFraction) == 0 && this.maxJitterPx == limits.maxJitterPx && this.minJitterSpanPx == limits.minJitterSpanPx && this.pointJitterPx == limits.pointJitterPx && Double.compare(this.durationJitter, limits.durationJitter) == 0 && Double.compare(this.holdStretch, limits.holdStretch) == 0 && Double.compare(this.stillPx, limits.stillPx) == 0 && Double.compare(this.bowFraction, limits.bowFraction) == 0 && Double.compare(this.maxBowPx, limits.maxBowPx) == 0 && Intrinsics.areEqual(this.sampleMs, limits.sampleMs) && this.maxPoints == limits.maxPoints && this.dragMs == limits.dragMs && Intrinsics.areEqual(this.flingEndSpeed, limits.flingEndSpeed);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.approachMs.hashCode() * 31) + this.pressMs.hashCode()) * 31) + this.doublePressMs.hashCode()) * 31) + this.doubleGapMs.hashCode()) * 31) + Double.hashCode(this.jitterFraction)) * 31) + Integer.hashCode(this.maxJitterPx)) * 31) + Integer.hashCode(this.minJitterSpanPx)) * 31) + Integer.hashCode(this.pointJitterPx)) * 31) + Double.hashCode(this.durationJitter)) * 31) + Double.hashCode(this.holdStretch)) * 31) + Double.hashCode(this.stillPx)) * 31) + Double.hashCode(this.bowFraction)) * 31) + Double.hashCode(this.maxBowPx)) * 31) + this.sampleMs.hashCode()) * 31) + Integer.hashCode(this.maxPoints)) * 31) + Long.hashCode(this.dragMs)) * 31) + this.flingEndSpeed.hashCode();
        }

        public String toString() {
            return "Limits(approachMs=" + this.approachMs + ", pressMs=" + this.pressMs + ", doublePressMs=" + this.doublePressMs + ", doubleGapMs=" + this.doubleGapMs + ", jitterFraction=" + this.jitterFraction + ", maxJitterPx=" + this.maxJitterPx + ", minJitterSpanPx=" + this.minJitterSpanPx + ", pointJitterPx=" + this.pointJitterPx + ", durationJitter=" + this.durationJitter + ", holdStretch=" + this.holdStretch + ", stillPx=" + this.stillPx + ", bowFraction=" + this.bowFraction + ", maxBowPx=" + this.maxBowPx + ", sampleMs=" + this.sampleMs + ", maxPoints=" + this.maxPoints + ", dragMs=" + this.dragMs + ", flingEndSpeed=" + this.flingEndSpeed + ")";
        }

        public Limits(LongRange approachMs, LongRange pressMs, LongRange doublePressMs, LongRange doubleGapMs, double jitterFraction, int maxJitterPx, int minJitterSpanPx, int pointJitterPx, double durationJitter, double holdStretch, double stillPx, double bowFraction, double maxBowPx, LongRange sampleMs, int maxPoints, long dragMs, ClosedFloatingPointRange<Double> flingEndSpeed) {
            Intrinsics.checkNotNullParameter(approachMs, "approachMs");
            Intrinsics.checkNotNullParameter(pressMs, "pressMs");
            Intrinsics.checkNotNullParameter(doublePressMs, "doublePressMs");
            Intrinsics.checkNotNullParameter(doubleGapMs, "doubleGapMs");
            Intrinsics.checkNotNullParameter(sampleMs, "sampleMs");
            Intrinsics.checkNotNullParameter(flingEndSpeed, "flingEndSpeed");
            this.approachMs = approachMs;
            this.pressMs = pressMs;
            this.doublePressMs = doublePressMs;
            this.doubleGapMs = doubleGapMs;
            this.jitterFraction = jitterFraction;
            this.maxJitterPx = maxJitterPx;
            this.minJitterSpanPx = minJitterSpanPx;
            this.pointJitterPx = pointJitterPx;
            this.durationJitter = durationJitter;
            this.holdStretch = holdStretch;
            this.stillPx = stillPx;
            this.bowFraction = bowFraction;
            this.maxBowPx = maxBowPx;
            this.sampleMs = sampleMs;
            this.maxPoints = maxPoints;
            this.dragMs = dragMs;
            this.flingEndSpeed = flingEndSpeed;
        }

        public /* synthetic */ Limits(LongRange longRange, LongRange longRange2, LongRange longRange3, LongRange longRange4, double d, int i, int i2, int i3, double d2, double d3, double d4, double d5, double d6, LongRange longRange5, int i4, long j, ClosedFloatingPointRange closedFloatingPointRange, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? new LongRange(30L, 120L) : longRange, (i5 & 2) != 0 ? new LongRange(50L, 120L) : longRange2, (i5 & 4) != 0 ? new LongRange(40L, 90L) : longRange3, (i5 & 8) != 0 ? new LongRange(80L, 140L) : longRange4, (i5 & 16) != 0 ? 0.2d : d, (i5 & 32) != 0 ? 12 : i, (i5 & 64) != 0 ? 24 : i2, (i5 & 128) != 0 ? 3 : i3, (i5 & 256) != 0 ? 0.08d : d2, (i5 & 512) != 0 ? 0.12d : d3, (i5 & 1024) != 0 ? 3.0d : d4, (i5 & 2048) != 0 ? 0.06d : d5, (i5 & 4096) != 0 ? 30.0d : d6, (i5 & 8192) != 0 ? new LongRange(8L, 16L) : longRange5, (i5 & 16384) != 0 ? 600 : i4, (32768 & i5) != 0 ? 800L : j, (i5 & 65536) != 0 ? RangesKt.rangeTo(0.9d, 1.0d) : closedFloatingPointRange);
        }

        public final LongRange getApproachMs() {
            return this.approachMs;
        }

        public final LongRange getPressMs() {
            return this.pressMs;
        }

        public final LongRange getDoublePressMs() {
            return this.doublePressMs;
        }

        public final LongRange getDoubleGapMs() {
            return this.doubleGapMs;
        }

        public final double getJitterFraction() {
            return this.jitterFraction;
        }

        public final int getMaxJitterPx() {
            return this.maxJitterPx;
        }

        public final int getMinJitterSpanPx() {
            return this.minJitterSpanPx;
        }

        public final int getPointJitterPx() {
            return this.pointJitterPx;
        }

        public final double getDurationJitter() {
            return this.durationJitter;
        }

        public final double getHoldStretch() {
            return this.holdStretch;
        }

        public final double getStillPx() {
            return this.stillPx;
        }

        public final double getBowFraction() {
            return this.bowFraction;
        }

        public final double getMaxBowPx() {
            return this.maxBowPx;
        }

        public final LongRange getSampleMs() {
            return this.sampleMs;
        }

        public final int getMaxPoints() {
            return this.maxPoints;
        }

        public final long getDragMs() {
            return this.dragMs;
        }

        public final ClosedFloatingPointRange<Double> getFlingEndSpeed() {
            return this.flingEndSpeed;
        }
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/phone/GesturePacing$Point;", "", "x", "", "y", "t", "", "<init>", "(DDJ)V", "getX", "()D", "getY", "getT", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Point {
        private final long t;
        private final double x;
        private final double y;

        public static /* synthetic */ Point copy$default(Point point, double d, double d2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                d = point.x;
            }
            double d3 = d;
            if ((i & 2) != 0) {
                d2 = point.y;
            }
            double d4 = d2;
            if ((i & 4) != 0) {
                j = point.t;
            }
            return point.copy(d3, d4, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getT() {
            return this.t;
        }

        public final Point copy(double x, double y, long t) {
            return new Point(x, y, t);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return Double.compare(this.x, point.x) == 0 && Double.compare(this.y, point.y) == 0 && this.t == point.t;
        }

        public int hashCode() {
            return (((Double.hashCode(this.x) * 31) + Double.hashCode(this.y)) * 31) + Long.hashCode(this.t);
        }

        public String toString() {
            return "Point(x=" + this.x + ", y=" + this.y + ", t=" + this.t + ")";
        }

        public Point(double x, double y, long t) {
            this.x = x;
            this.y = y;
            this.t = t;
        }

        public final long getT() {
            return this.t;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/cap/phone/GesturePacing$Stroke;", "", "points", "", "Lcom/mibot/core/cap/phone/GesturePacing$Point;", "<init>", "(Ljava/util/List;)V", "getPoints", "()Ljava/util/List;", "durationMs", "", "getDurationMs", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Stroke {
        private final List<Point> points;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Stroke copy$default(Stroke stroke, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = stroke.points;
            }
            return stroke.copy(list);
        }

        public final List<Point> component1() {
            return this.points;
        }

        public final Stroke copy(List<Point> points) {
            Intrinsics.checkNotNullParameter(points, "points");
            return new Stroke(points);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stroke) && Intrinsics.areEqual(this.points, ((Stroke) other).points);
        }

        public int hashCode() {
            return this.points.hashCode();
        }

        public String toString() {
            return "Stroke(points=" + this.points + ")";
        }

        public Stroke(List<Point> points) {
            Intrinsics.checkNotNullParameter(points, "points");
            this.points = points;
        }

        public final List<Point> getPoints() {
            return this.points;
        }

        public final long getDurationMs() {
            return ((Point) CollectionsKt.last((List) this.points)).getT();
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public final long approach() {
        return pick(this.limits.getApproachMs(), 0L);
    }

    public final long press() {
        return pick(this.limits.getPressMs(), 50L);
    }

    public final long doublePress() {
        return pick(this.limits.getDoublePressMs(), 50L);
    }

    public final long doubleGap() {
        return pick(this.limits.getDoubleGapMs(), 120L);
    }

    private final long pick(LongRange r, long instant) {
        Random it = this.random;
        return it != null ? Pace.INSTANCE.pick(it, r) : instant;
    }

    public final Pair<Integer, Integer> within(int left, int top, int right, int bottom) {
        int cx = (left + right) >> 1;
        int cy = (top + bottom) >> 1;
        Random r = this.random;
        return r == null ? TuplesKt.to(Integer.valueOf(cx), Integer.valueOf(cy)) : TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(offset(r, within$reach(this, right - left)) + cx, left, Math.max(left, right - 1))), Integer.valueOf(RangesKt.coerceIn(offset(r, within$reach(this, bottom - top)) + cy, top, Math.max(top, bottom - 1))));
    }

    private static final int within$reach(GesturePacing this$0, int span) {
        if (span < this$0.limits.getMinJitterSpanPx()) {
            return 0;
        }
        return Math.min((int) (((double) span) * this$0.limits.getJitterFraction()), this$0.limits.getMaxJitterPx());
    }

    public final Pair<Integer, Integer> near(int x, int y) {
        Random r = this.random;
        return r == null ? TuplesKt.to(Integer.valueOf(x), Integer.valueOf(y)) : TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(offset(r, this.limits.getPointJitterPx()) + x, 0)), Integer.valueOf(RangesKt.coerceAtLeast(offset(r, this.limits.getPointJitterPx()) + y, 0)));
    }

    private final int offset(Random r, int reach) {
        if (reach <= 0) {
            return 0;
        }
        return RangesKt.coerceIn(MathKt.roundToInt(((r.nextDouble() + r.nextDouble()) - 1.0d) * ((double) reach)), -reach, reach);
    }

    public final long duration(long durationMs) {
        Random r = this.random;
        return r == null ? durationMs : RangesKt.coerceAtLeast(MathKt.roundToLong(durationMs * (((double) 1) + r.nextDouble(-this.limits.getDurationJitter(), this.limits.getDurationJitter()))), 1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Stroke stroke$default(GesturePacing gesturePacing, List list, long j, boolean z, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            pair = null;
        }
        return gesturePacing.stroke(list, j, z2, pair);
    }

    public final Stroke stroke(List<Pair<Double, Double>> path, long durationMs, boolean bow, Pair<Integer, Integer> bounds) {
        Random r;
        Pair<Double, Double> pair;
        Pair<Double, Double> pair2;
        List<Pair<Double, Double>> list;
        Random r2;
        double endSpeed;
        List list2;
        long t;
        long tm;
        Pair<Double, Double> pairAt;
        Intrinsics.checkNotNullParameter(path, "path");
        if (!(path.size() >= 2)) {
            throw new IllegalArgumentException("a stroke needs at least two points".toString());
        }
        long total = RangesKt.coerceAtLeast(durationMs, 1L);
        Random r3 = this.random;
        if (r3 != null) {
            Pair<Double, Double> pair3 = (Pair) CollectionsKt.first((List) path);
            Pair<Double, Double> pair4 = (Pair) CollectionsKt.last((List) path);
            double length = INSTANCE.lengthOf(path);
            if (length < this.limits.getStillPx()) {
                long hold = MathKt.roundToLong(total * (((double) 1) + r3.nextDouble(0.0d, this.limits.getHoldStretch())));
                return new Stroke(CollectionsKt.listOf((Object[]) new Point[]{new Point(pair3.getFirst().doubleValue(), pair3.getSecond().doubleValue(), 0L), new Point(pair4.getFirst().doubleValue(), pair4.getSecond().doubleValue(), hold)}));
            }
            long t2 = RangesKt.coerceAtLeast(MathKt.roundToLong(total * (((double) 1) + r3.nextDouble(-this.limits.getDurationJitter(), this.limits.getDurationJitter()))), 1L);
            if (!bow || path.size() != 2) {
                r = r3;
                pair = pair3;
                pair2 = pair4;
                list = path;
            } else {
                pair = pair3;
                pair2 = pair4;
                Pair<Double, Double> pairControl = Pace.INSTANCE.control(pair, pair2, Pace.INSTANCE.bow(r3, length, this.limits.getBowFraction(), this.limits.getMaxBowPx()));
                Iterable $this$map$iv = new IntRange(0, 32);
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it = $this$map$iv.iterator();
                while (it.hasNext()) {
                    Random r4 = r3;
                    Collection destination$iv$iv2 = destination$iv$iv;
                    destination$iv$iv2.add(Pace.INSTANCE.bezier(pair, pairControl, pair2, ((double) ((IntIterator) it).nextInt()) / ((double) 32)));
                    destination$iv$iv = destination$iv$iv2;
                    r3 = r4;
                    total = total;
                }
                r = r3;
                list = (List) destination$iv$iv;
            }
            if (t2 >= this.limits.getDragMs()) {
                r2 = r;
                endSpeed = 0.0d;
            } else {
                r2 = r;
                endSpeed = r2.nextDouble(this.limits.getFlingEndSpeed().getStart().doubleValue(), this.limits.getFlingEndSpeed().getEndInclusive().doubleValue());
            }
            long step = RangesKt.coerceAtLeast(Pace.INSTANCE.pick(r2, this.limits.getSampleMs()), 1L);
            int n = RangesKt.coerceIn((int) Math.ceil(t2 / step), 1, this.limits.getMaxPoints() - 1);
            double[] cum = INSTANCE.cumulative(list);
            Iterable $this$map$iv2 = new IntRange(0, n);
            int $i$f$map = 0;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv2;
            Iterator<Integer> it2 = $this$mapTo$iv$iv.iterator();
            while (it2.hasNext()) {
                int item$iv$iv = ((IntIterator) it2).nextInt();
                Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                if (item$iv$iv == n) {
                    t = t2;
                    tm = t;
                } else {
                    t = t2;
                    tm = MathKt.roundToLong((t2 * ((double) item$iv$iv)) / ((double) n));
                }
                if (item$iv$iv == 0) {
                    pairAt = pair;
                } else {
                    pairAt = item$iv$iv == n ? pair2 : INSTANCE.at(list, cum, ArraysKt.last(cum) * INSTANCE.progress$core(((double) item$iv$iv) / ((double) n), endSpeed));
                }
                double x = pairAt.component1().doubleValue();
                double y = pairAt.component2().doubleValue();
                destination$iv$iv3.add(new Point(x, y, tm));
                pair = pair;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                pair2 = pair2;
                t2 = t;
                step = step;
                $this$map$iv2 = $this$map$iv2;
                $i$f$map = $i$f$map;
            }
            List points = (List) destination$iv$iv3;
            if (bounds == null) {
                list2 = points;
            } else {
                List<Point> $this$map$iv3 = points;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                for (Point it3 : $this$map$iv3) {
                    destination$iv$iv4.add(Point.copy$default(it3, RangesKt.coerceIn(it3.getX(), 0.0d, bounds.getFirst().doubleValue() - 1.0d), RangesKt.coerceIn(it3.getY(), 0.0d, bounds.getSecond().doubleValue() - 1.0d), 0L, 4, null));
                }
                list2 = (List) destination$iv$iv4;
            }
            return new Stroke(list2);
        }
        return new Stroke(INSTANCE.uniform(path, total));
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0015J\"\u0010\u0016\u001a\u00020\u00122\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u0018H\u0002J\"\u0010\u001a\u001a\u00020\u001b2\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u0018H\u0002J>\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00192\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u00182\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002J0\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u00182\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Lcom/mibot/core/cap/phone/GesturePacing$Companion;", "", "<init>", "()V", "TAP_MS", "", "CURVE_SEGMENTS", "", "Instant", "Lcom/mibot/core/cap/phone/GesturePacing;", "getInstant", "()Lcom/mibot/core/cap/phone/GesturePacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/phone/GesturePacing$Limits;", NotificationCompat.CATEGORY_PROGRESS, "", "u", "endSpeed", "progress$core", "lengthOf", "path", "", "Lkotlin/Pair;", "cumulative", "", MainScreenWatch.KEY_AT, "cum", "s", "uniform", "Lcom/mibot/core/cap/phone/GesturePacing$Point;", "total", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GesturePacing getInstant() {
            return GesturePacing.Instant;
        }

        public static /* synthetic */ GesturePacing human$default(Companion companion, Random random, Limits limits, int i, Object obj) {
            Limits limits2;
            Random.Companion companion2 = (i & 1) != 0 ? Random.INSTANCE : random;
            if ((i & 2) != 0) {
                limits2 = new Limits(null, null, null, null, 0.0d, 0, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, 0, 0L, null, 131071, null);
            } else {
                limits2 = limits;
            }
            return companion.human(companion2, limits2);
        }

        public final GesturePacing human(Random random, Limits limits) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            return new GesturePacing(random, limits);
        }

        public final double progress$core(double u, double endSpeed) {
            double u2 = u * u;
            double u3 = u2 * u;
            return (((double) (-2)) * u3) + (((double) 3) * u2) + ((u3 - u2) * endSpeed);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double lengthOf(List<Pair<Double, Double>> path) {
            return ArraysKt.last(cumulative(path));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double[] cumulative(List<Pair<Double, Double>> path) {
            double[] out = new double[path.size()];
            int size = path.size();
            for (int i = 1; i < size; i++) {
                out[i] = out[i - 1] + Math.hypot(path.get(i).getFirst().doubleValue() - path.get(i - 1).getFirst().doubleValue(), path.get(i).getSecond().doubleValue() - path.get(i - 1).getSecond().doubleValue());
            }
            return out;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Pair<Double, Double> at(List<Pair<Double, Double>> path, double[] cum, double s) {
            int i = 1;
            while (i < path.size() - 1 && cum[i] < s) {
                i++;
            }
            double seg = cum[i] - cum[i - 1];
            double f = seg <= 0.0d ? 1.0d : RangesKt.coerceIn((s - cum[i - 1]) / seg, 0.0d, 1.0d);
            Pair<Double, Double> pair = path.get(i - 1);
            double x0 = pair.component1().doubleValue();
            double y0 = pair.component2().doubleValue();
            Pair<Double, Double> pair2 = path.get(i);
            double x1 = pair2.component1().doubleValue();
            double y1 = pair2.component2().doubleValue();
            return TuplesKt.to(Double.valueOf(((x1 - x0) * f) + x0), Double.valueOf(((y1 - y0) * f) + y0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<Point> uniform(List<Pair<Double, Double>> path, long total) {
            long t;
            double[] cum = cumulative(path);
            double length = ArraysKt.last(cum);
            List<Pair<Double, Double>> $this$mapIndexed$iv = path;
            int $i$f$mapIndexed = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int index$iv$iv = 0;
            for (Object item$iv$iv : $this$mapIndexed$iv) {
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) item$iv$iv;
                double x = ((Number) pair.component1()).doubleValue();
                double y = ((Number) pair.component2()).doubleValue();
                if (index$iv$iv == CollectionsKt.getLastIndex(path)) {
                    t = total;
                } else {
                    t = length <= 0.0d ? 0L : MathKt.roundToLong((total * cum[index$iv$iv]) / length);
                }
                destination$iv$iv.add(new Point(x, y, t));
                index$iv$iv = index$iv$iv2;
                $this$mapIndexed$iv = $this$mapIndexed$iv;
                $i$f$mapIndexed = $i$f$mapIndexed;
            }
            return (List) destination$iv$iv;
        }
    }
}

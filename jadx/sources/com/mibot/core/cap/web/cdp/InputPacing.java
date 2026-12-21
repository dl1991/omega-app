package com.mibot.core.cap.web.cdp;

import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.LaunchApp;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.Pace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: InputPacing.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fJ\u0006\u0010\u0015\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\"\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bJ@\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010#\u001a\u00020\u001bR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/mibot/core/cap/web/cdp/InputPacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/web/cdp/InputPacing$Limits;", "<init>", "(Lkotlin/random/Random;Lcom/mibot/core/cap/web/cdp/InputPacing$Limits;)V", "getLimits", "()Lcom/mibot/core/cap/web/cdp/InputPacing$Limits;", "paced", "", "getPaced", "()Z", "dwell", "", "press", "keyHold", "keyGap", "modifierGap", "moveStep", "wheelGap", "pick", "r", "Lkotlin/ranges/LongRange;", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lkotlin/Pair;", "", "x", "y", "path", "", MainScreenWatch.KEY_FROM, "to", "notches", "distance", "Limits", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InputPacing {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InputPacing Instant = new InputPacing(0 == true ? 1 : 0, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    private final Limits limits;
    private final Random random;

    public InputPacing(Random random, Limits limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.random = random;
        this.limits = limits;
    }

    public /* synthetic */ InputPacing(Random random, Limits limits, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Limits limits2;
        if ((i & 2) != 0) {
            limits2 = new Limits(null, null, null, 0.0d, 0.0d, null, null, null, null, null, 0.0d, 0, null, 0, 16383, null);
        } else {
            limits2 = limits;
        }
        this(random, limits2);
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: InputPacing.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\u0095\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0011HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0011HÖ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%¨\u0006="}, d2 = {"Lcom/mibot/core/cap/web/cdp/InputPacing$Limits;", "", "moveSteps", "Lkotlin/ranges/IntRange;", "moveStepMs", "Lkotlin/ranges/LongRange;", "approachPx", "bowFraction", "", "maxBowPx", "dwellMs", "pressMs", "keyHoldMs", "keyGapMs", "modifierGapMs", "wheelNotchPx", "maxNotches", "", "wheelGapMs", "maxKeyedChars", "<init>", "(Lkotlin/ranges/IntRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/IntRange;DDLkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;DILkotlin/ranges/LongRange;I)V", "getMoveSteps", "()Lkotlin/ranges/IntRange;", "getMoveStepMs", "()Lkotlin/ranges/LongRange;", "getApproachPx", "getBowFraction", "()D", "getMaxBowPx", "getDwellMs", "getPressMs", "getKeyHoldMs", "getKeyGapMs", "getModifierGapMs", "getWheelNotchPx", "getMaxNotches", "()I", "getWheelGapMs", "getMaxKeyedChars", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final IntRange approachPx;
        private final double bowFraction;
        private final LongRange dwellMs;
        private final LongRange keyGapMs;
        private final LongRange keyHoldMs;
        private final double maxBowPx;
        private final int maxKeyedChars;
        private final int maxNotches;
        private final LongRange modifierGapMs;
        private final LongRange moveStepMs;
        private final IntRange moveSteps;
        private final LongRange pressMs;
        private final LongRange wheelGapMs;
        private final double wheelNotchPx;

        public Limits() {
            this(null, null, null, 0.0d, 0.0d, null, null, null, null, null, 0.0d, 0, null, 0, 16383, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IntRange getMoveSteps() {
            return this.moveSteps;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final LongRange getModifierGapMs() {
            return this.modifierGapMs;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final double getWheelNotchPx() {
            return this.wheelNotchPx;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final int getMaxNotches() {
            return this.maxNotches;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final LongRange getWheelGapMs() {
            return this.wheelGapMs;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final int getMaxKeyedChars() {
            return this.maxKeyedChars;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LongRange getMoveStepMs() {
            return this.moveStepMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final IntRange getApproachPx() {
            return this.approachPx;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getBowFraction() {
            return this.bowFraction;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getMaxBowPx() {
            return this.maxBowPx;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LongRange getDwellMs() {
            return this.dwellMs;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LongRange getPressMs() {
            return this.pressMs;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final LongRange getKeyHoldMs() {
            return this.keyHoldMs;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final LongRange getKeyGapMs() {
            return this.keyGapMs;
        }

        public final Limits copy(IntRange moveSteps, LongRange moveStepMs, IntRange approachPx, double bowFraction, double maxBowPx, LongRange dwellMs, LongRange pressMs, LongRange keyHoldMs, LongRange keyGapMs, LongRange modifierGapMs, double wheelNotchPx, int maxNotches, LongRange wheelGapMs, int maxKeyedChars) {
            Intrinsics.checkNotNullParameter(moveSteps, "moveSteps");
            Intrinsics.checkNotNullParameter(moveStepMs, "moveStepMs");
            Intrinsics.checkNotNullParameter(approachPx, "approachPx");
            Intrinsics.checkNotNullParameter(dwellMs, "dwellMs");
            Intrinsics.checkNotNullParameter(pressMs, "pressMs");
            Intrinsics.checkNotNullParameter(keyHoldMs, "keyHoldMs");
            Intrinsics.checkNotNullParameter(keyGapMs, "keyGapMs");
            Intrinsics.checkNotNullParameter(modifierGapMs, "modifierGapMs");
            Intrinsics.checkNotNullParameter(wheelGapMs, "wheelGapMs");
            return new Limits(moveSteps, moveStepMs, approachPx, bowFraction, maxBowPx, dwellMs, pressMs, keyHoldMs, keyGapMs, modifierGapMs, wheelNotchPx, maxNotches, wheelGapMs, maxKeyedChars);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.moveSteps, limits.moveSteps) && Intrinsics.areEqual(this.moveStepMs, limits.moveStepMs) && Intrinsics.areEqual(this.approachPx, limits.approachPx) && Double.compare(this.bowFraction, limits.bowFraction) == 0 && Double.compare(this.maxBowPx, limits.maxBowPx) == 0 && Intrinsics.areEqual(this.dwellMs, limits.dwellMs) && Intrinsics.areEqual(this.pressMs, limits.pressMs) && Intrinsics.areEqual(this.keyHoldMs, limits.keyHoldMs) && Intrinsics.areEqual(this.keyGapMs, limits.keyGapMs) && Intrinsics.areEqual(this.modifierGapMs, limits.modifierGapMs) && Double.compare(this.wheelNotchPx, limits.wheelNotchPx) == 0 && this.maxNotches == limits.maxNotches && Intrinsics.areEqual(this.wheelGapMs, limits.wheelGapMs) && this.maxKeyedChars == limits.maxKeyedChars;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.moveSteps.hashCode() * 31) + this.moveStepMs.hashCode()) * 31) + this.approachPx.hashCode()) * 31) + Double.hashCode(this.bowFraction)) * 31) + Double.hashCode(this.maxBowPx)) * 31) + this.dwellMs.hashCode()) * 31) + this.pressMs.hashCode()) * 31) + this.keyHoldMs.hashCode()) * 31) + this.keyGapMs.hashCode()) * 31) + this.modifierGapMs.hashCode()) * 31) + Double.hashCode(this.wheelNotchPx)) * 31) + Integer.hashCode(this.maxNotches)) * 31) + this.wheelGapMs.hashCode()) * 31) + Integer.hashCode(this.maxKeyedChars);
        }

        public String toString() {
            return "Limits(moveSteps=" + this.moveSteps + ", moveStepMs=" + this.moveStepMs + ", approachPx=" + this.approachPx + ", bowFraction=" + this.bowFraction + ", maxBowPx=" + this.maxBowPx + ", dwellMs=" + this.dwellMs + ", pressMs=" + this.pressMs + ", keyHoldMs=" + this.keyHoldMs + ", keyGapMs=" + this.keyGapMs + ", modifierGapMs=" + this.modifierGapMs + ", wheelNotchPx=" + this.wheelNotchPx + ", maxNotches=" + this.maxNotches + ", wheelGapMs=" + this.wheelGapMs + ", maxKeyedChars=" + this.maxKeyedChars + ")";
        }

        public Limits(IntRange moveSteps, LongRange moveStepMs, IntRange approachPx, double bowFraction, double maxBowPx, LongRange dwellMs, LongRange pressMs, LongRange keyHoldMs, LongRange keyGapMs, LongRange modifierGapMs, double wheelNotchPx, int maxNotches, LongRange wheelGapMs, int maxKeyedChars) {
            Intrinsics.checkNotNullParameter(moveSteps, "moveSteps");
            Intrinsics.checkNotNullParameter(moveStepMs, "moveStepMs");
            Intrinsics.checkNotNullParameter(approachPx, "approachPx");
            Intrinsics.checkNotNullParameter(dwellMs, "dwellMs");
            Intrinsics.checkNotNullParameter(pressMs, "pressMs");
            Intrinsics.checkNotNullParameter(keyHoldMs, "keyHoldMs");
            Intrinsics.checkNotNullParameter(keyGapMs, "keyGapMs");
            Intrinsics.checkNotNullParameter(modifierGapMs, "modifierGapMs");
            Intrinsics.checkNotNullParameter(wheelGapMs, "wheelGapMs");
            this.moveSteps = moveSteps;
            this.moveStepMs = moveStepMs;
            this.approachPx = approachPx;
            this.bowFraction = bowFraction;
            this.maxBowPx = maxBowPx;
            this.dwellMs = dwellMs;
            this.pressMs = pressMs;
            this.keyHoldMs = keyHoldMs;
            this.keyGapMs = keyGapMs;
            this.modifierGapMs = modifierGapMs;
            this.wheelNotchPx = wheelNotchPx;
            this.maxNotches = maxNotches;
            this.wheelGapMs = wheelGapMs;
            this.maxKeyedChars = maxKeyedChars;
        }

        public /* synthetic */ Limits(IntRange intRange, LongRange longRange, IntRange intRange2, double d, double d2, LongRange longRange2, LongRange longRange3, LongRange longRange4, LongRange longRange5, LongRange longRange6, double d3, int i, LongRange longRange7, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? new IntRange(4, 9) : intRange, (i3 & 2) != 0 ? new LongRange(8L, 22L) : longRange, (i3 & 4) != 0 ? new IntRange(60, LaunchApp.MAX_WAIT_S) : intRange2, (i3 & 8) != 0 ? 0.12d : d, (i3 & 16) != 0 ? 40.0d : d2, (i3 & 32) != 0 ? new LongRange(40L, 120L) : longRange2, (i3 & 64) != 0 ? new LongRange(50L, 120L) : longRange3, (i3 & 128) != 0 ? new LongRange(25L, 70L) : longRange4, (i3 & 256) != 0 ? new LongRange(35L, 120L) : longRange5, (i3 & 512) != 0 ? new LongRange(15L, 45L) : longRange6, (i3 & 1024) != 0 ? 53.0d : d3, (i3 & 2048) != 0 ? 12 : i, (i3 & 4096) != 0 ? new LongRange(25L, 70L) : longRange7, (i3 & 8192) != 0 ? 30 : i2);
        }

        public final IntRange getMoveSteps() {
            return this.moveSteps;
        }

        public final LongRange getMoveStepMs() {
            return this.moveStepMs;
        }

        public final IntRange getApproachPx() {
            return this.approachPx;
        }

        public final double getBowFraction() {
            return this.bowFraction;
        }

        public final double getMaxBowPx() {
            return this.maxBowPx;
        }

        public final LongRange getDwellMs() {
            return this.dwellMs;
        }

        public final LongRange getPressMs() {
            return this.pressMs;
        }

        public final LongRange getKeyHoldMs() {
            return this.keyHoldMs;
        }

        public final LongRange getKeyGapMs() {
            return this.keyGapMs;
        }

        public final LongRange getModifierGapMs() {
            return this.modifierGapMs;
        }

        public final double getWheelNotchPx() {
            return this.wheelNotchPx;
        }

        public final int getMaxNotches() {
            return this.maxNotches;
        }

        public final LongRange getWheelGapMs() {
            return this.wheelGapMs;
        }

        public final int getMaxKeyedChars() {
            return this.maxKeyedChars;
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public final long dwell() {
        return pick(this.limits.getDwellMs());
    }

    public final long press() {
        return pick(this.limits.getPressMs());
    }

    public final long keyHold() {
        return pick(this.limits.getKeyHoldMs());
    }

    public final long keyGap() {
        return pick(this.limits.getKeyGapMs());
    }

    public final long modifierGap() {
        return pick(this.limits.getModifierGapMs());
    }

    public final long moveStep() {
        return pick(this.limits.getMoveStepMs());
    }

    public final long wheelGap() {
        return pick(this.limits.getWheelGapMs());
    }

    private final long pick(LongRange r) {
        Random it = this.random;
        if (it != null) {
            return Pace.INSTANCE.pick(it, r);
        }
        return 0L;
    }

    public final Pair<Double, Double> origin(double x, double y) {
        Random r = this.random;
        if (r == null) {
            return TuplesKt.to(Double.valueOf(x), Double.valueOf(y));
        }
        double dist = Pace.INSTANCE.pick(r, this.limits.getApproachPx());
        double angle = r.nextDouble(0.0d, 6.283185307179586d);
        return TuplesKt.to(Double.valueOf(RangesKt.coerceAtLeast((Math.cos(angle) * dist) + x, 0.0d)), Double.valueOf(RangesKt.coerceAtLeast((Math.sin(angle) * dist) + y, 0.0d)));
    }

    public final List<Pair<Double, Double>> path(Pair<Double, Double> from, Pair<Double, Double> to) {
        Pair<Double, Double> to2 = to;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        Random random = this.random;
        if (random == null) {
            return CollectionsKt.listOf(to);
        }
        Random r = random;
        double x0 = from.component1().doubleValue();
        double y0 = from.component2().doubleValue();
        double x1 = to.component1().doubleValue();
        double y1 = to.component2().doubleValue();
        double dist = Math.hypot(x1 - x0, y1 - y0);
        if (dist < 3.0d) {
            return CollectionsKt.listOf(to);
        }
        int n = Pace.INSTANCE.pick(r, this.limits.getMoveSteps());
        Pair<Double, Double> pairControl = Pace.INSTANCE.control(from, to2, Pace.INSTANCE.bow(r, dist, this.limits.getBowFraction(), this.limits.getMaxBowPx()));
        Iterable $this$map$iv = new IntRange(1, n);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(item$iv$iv == n ? to2 : Pace.INSTANCE.bezier(from, pairControl, to, Pace.INSTANCE.ease(((double) item$iv$iv) / ((double) n))));
            to2 = to;
            r = r;
            n = n;
        }
        return (List) destination$iv$iv;
    }

    public final List<Double> notches(double distance) {
        int i = 0;
        if (distance == 0.0d) {
            return CollectionsKt.emptyList();
        }
        if (this.random == null) {
            return CollectionsKt.listOf(Double.valueOf(distance));
        }
        double sign = distance < 0.0d ? -1.0d : 1.0d;
        double total = Math.abs(distance);
        int count = RangesKt.coerceAtLeast((int) Math.ceil((total / this.limits.getWheelNotchPx()) - 1.0E-9d), 1);
        if (count > this.limits.getMaxNotches()) {
            int maxNotches = this.limits.getMaxNotches();
            ArrayList arrayList = new ArrayList(maxNotches);
            while (i < maxNotches) {
                arrayList.add(Double.valueOf((sign * total) / ((double) this.limits.getMaxNotches())));
                i++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(count);
        while (i < count) {
            int i2 = i;
            arrayList2.add(Double.valueOf((i2 < count + (-1) ? this.limits.getWheelNotchPx() : total - (this.limits.getWheelNotchPx() * ((double) (count - 1)))) * sign));
            i++;
        }
        return arrayList2;
    }

    /* JADX INFO: compiled from: InputPacing.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/mibot/core/cap/web/cdp/InputPacing$Companion;", "", "<init>", "()V", "Instant", "Lcom/mibot/core/cap/web/cdp/InputPacing;", "getInstant", "()Lcom/mibot/core/cap/web/cdp/InputPacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/web/cdp/InputPacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InputPacing getInstant() {
            return InputPacing.Instant;
        }

        public static /* synthetic */ InputPacing human$default(Companion companion, Random random, Limits limits, int i, Object obj) {
            Limits limits2;
            Random.Companion companion2 = (i & 1) != 0 ? Random.INSTANCE : random;
            if ((i & 2) != 0) {
                limits2 = new Limits(null, null, null, 0.0d, 0.0d, null, null, null, null, null, 0.0d, 0, null, 0, 16383, null);
            } else {
                limits2 = limits;
            }
            return companion.human(companion2, limits2);
        }

        public final InputPacing human(Random random, Limits limits) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            return new InputPacing(random, limits);
        }
    }
}

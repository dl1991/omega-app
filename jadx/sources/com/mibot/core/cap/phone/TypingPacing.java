package com.mibot.core.cap.phone;

import androidx.core.view.MotionEventCompat;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.agent.StopSummary;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.Pace;
import com.mibot.core.uistate.TextField;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: TypingPacing.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0003\u001f !B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bJD\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122$\b\u0002\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0086@¢\u0006\u0002\u0010\u001eR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lcom/mibot/core/cap/phone/TypingPacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/phone/TypingPacing$Limits;", "<init>", "(Lkotlin/random/Random;Lcom/mibot/core/cap/phone/TypingPacing$Limits;)V", "getLimits", "()Lcom/mibot/core/cap/phone/TypingPacing$Limits;", "paced", "", "getPaced", "()Z", "plan", "", "Lcom/mibot/core/cap/phone/TypingPacing$Step;", "text", "", "forField", WebToolKt.WEB, "secret", "leadIn", "field", "Lcom/mibot/core/uistate/TextField;", "sleep", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "(Lcom/mibot/core/uistate/TextField;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Limits", "Step", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypingPacing {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TypingPacing Instant = new TypingPacing(0 == true ? 1 : 0, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    private static final int ZWJ = 8205;
    private final Limits limits;
    private final Random random;

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.TypingPacing$leadIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: TypingPacing.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.TypingPacing", f = "TypingPacing.kt", i = {0, 0, 0, 0, 0, 0}, l = {95, 103}, m = "leadIn", n = {"field", "text", "sleep", "steps", "s", "k"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TypingPacing.this.leadIn(null, null, null, this);
        }
    }

    public TypingPacing(Random random, Limits limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.random = random;
        this.limits = limits;
    }

    public /* synthetic */ TypingPacing(Random random, Limits limits, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Limits limits2;
        if ((i & 2) != 0) {
            limits2 = new Limits(null, null, null, 0.0d, null, 0, 0L, 127, null);
        } else {
            limits2 = limits;
        }
        this(random, limits2);
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: TypingPacing.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000bHÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/mibot/core/cap/phone/TypingPacing$Limits;", "", "latinMs", "Lkotlin/ranges/LongRange;", "cjkMs", "cjkGroup", "Lkotlin/ranges/IntRange;", "pauseChance", "", "pauseMs", "maxSteps", "", "maxTotalMs", "", "<init>", "(Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/IntRange;DLkotlin/ranges/LongRange;IJ)V", "getLatinMs", "()Lkotlin/ranges/LongRange;", "getCjkMs", "getCjkGroup", "()Lkotlin/ranges/IntRange;", "getPauseChance", "()D", "getPauseMs", "getMaxSteps", "()I", "getMaxTotalMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final IntRange cjkGroup;
        private final LongRange cjkMs;
        private final LongRange latinMs;
        private final int maxSteps;
        private final long maxTotalMs;
        private final double pauseChance;
        private final LongRange pauseMs;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Limits CAREFUL = new Limits(new LongRange(90, 230), new LongRange(220, 520), null, 0.1d, new LongRange(500, 1400), 60, StopSummary.DEFAULT_TIMEOUT_MS, 4, null);

        public Limits() {
            this(null, null, null, 0.0d, null, 0, 0L, 127, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LongRange getLatinMs() {
            return this.latinMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LongRange getCjkMs() {
            return this.cjkMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final IntRange getCjkGroup() {
            return this.cjkGroup;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getPauseChance() {
            return this.pauseChance;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LongRange getPauseMs() {
            return this.pauseMs;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMaxSteps() {
            return this.maxSteps;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getMaxTotalMs() {
            return this.maxTotalMs;
        }

        public final Limits copy(LongRange latinMs, LongRange cjkMs, IntRange cjkGroup, double pauseChance, LongRange pauseMs, int maxSteps, long maxTotalMs) {
            Intrinsics.checkNotNullParameter(latinMs, "latinMs");
            Intrinsics.checkNotNullParameter(cjkMs, "cjkMs");
            Intrinsics.checkNotNullParameter(cjkGroup, "cjkGroup");
            Intrinsics.checkNotNullParameter(pauseMs, "pauseMs");
            return new Limits(latinMs, cjkMs, cjkGroup, pauseChance, pauseMs, maxSteps, maxTotalMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.latinMs, limits.latinMs) && Intrinsics.areEqual(this.cjkMs, limits.cjkMs) && Intrinsics.areEqual(this.cjkGroup, limits.cjkGroup) && Double.compare(this.pauseChance, limits.pauseChance) == 0 && Intrinsics.areEqual(this.pauseMs, limits.pauseMs) && this.maxSteps == limits.maxSteps && this.maxTotalMs == limits.maxTotalMs;
        }

        public int hashCode() {
            return (((((((((((this.latinMs.hashCode() * 31) + this.cjkMs.hashCode()) * 31) + this.cjkGroup.hashCode()) * 31) + Double.hashCode(this.pauseChance)) * 31) + this.pauseMs.hashCode()) * 31) + Integer.hashCode(this.maxSteps)) * 31) + Long.hashCode(this.maxTotalMs);
        }

        public String toString() {
            return "Limits(latinMs=" + this.latinMs + ", cjkMs=" + this.cjkMs + ", cjkGroup=" + this.cjkGroup + ", pauseChance=" + this.pauseChance + ", pauseMs=" + this.pauseMs + ", maxSteps=" + this.maxSteps + ", maxTotalMs=" + this.maxTotalMs + ")";
        }

        public Limits(LongRange latinMs, LongRange cjkMs, IntRange cjkGroup, double pauseChance, LongRange pauseMs, int maxSteps, long maxTotalMs) {
            Intrinsics.checkNotNullParameter(latinMs, "latinMs");
            Intrinsics.checkNotNullParameter(cjkMs, "cjkMs");
            Intrinsics.checkNotNullParameter(cjkGroup, "cjkGroup");
            Intrinsics.checkNotNullParameter(pauseMs, "pauseMs");
            this.latinMs = latinMs;
            this.cjkMs = cjkMs;
            this.cjkGroup = cjkGroup;
            this.pauseChance = pauseChance;
            this.pauseMs = pauseMs;
            this.maxSteps = maxSteps;
            this.maxTotalMs = maxTotalMs;
        }

        public /* synthetic */ Limits(LongRange longRange, LongRange longRange2, IntRange intRange, double d, LongRange longRange3, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? new LongRange(60L, 170L) : longRange, (i2 & 2) != 0 ? new LongRange(160L, 380L) : longRange2, (i2 & 4) != 0 ? new IntRange(1, 3) : intRange, (i2 & 8) != 0 ? 0.05d : d, (i2 & 16) != 0 ? new LongRange(300L, 900L) : longRange3, (i2 & 32) != 0 ? 40 : i, (i2 & 64) != 0 ? AndroidScreen.SPILL_WINDOW_MS : j);
        }

        public final LongRange getLatinMs() {
            return this.latinMs;
        }

        public final LongRange getCjkMs() {
            return this.cjkMs;
        }

        public final IntRange getCjkGroup() {
            return this.cjkGroup;
        }

        public final double getPauseChance() {
            return this.pauseChance;
        }

        public final LongRange getPauseMs() {
            return this.pauseMs;
        }

        public final int getMaxSteps() {
            return this.maxSteps;
        }

        public final long getMaxTotalMs() {
            return this.maxTotalMs;
        }

        /* JADX INFO: compiled from: TypingPacing.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/phone/TypingPacing$Limits$Companion;", "", "<init>", "()V", "CAREFUL", "Lcom/mibot/core/cap/phone/TypingPacing$Limits;", "getCAREFUL", "()Lcom/mibot/core/cap/phone/TypingPacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Limits getCAREFUL() {
                return Limits.CAREFUL;
            }
        }
    }

    /* JADX INFO: compiled from: TypingPacing.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/cap/phone/TypingPacing$Step;", "", "end", "", "delayMs", "", "<init>", "(IJ)V", "getEnd", "()I", "getDelayMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Step {
        private final long delayMs;
        private final int end;

        public static /* synthetic */ Step copy$default(Step step, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = step.end;
            }
            if ((i2 & 2) != 0) {
                j = step.delayMs;
            }
            return step.copy(i, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        public final Step copy(int end, long delayMs) {
            return new Step(end, delayMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return this.end == step.end && this.delayMs == step.delayMs;
        }

        public int hashCode() {
            return (Integer.hashCode(this.end) * 31) + Long.hashCode(this.delayMs);
        }

        public String toString() {
            return "Step(end=" + this.end + ", delayMs=" + this.delayMs + ")";
        }

        public Step(int end, long delayMs) {
            this.end = end;
            this.delayMs = delayMs;
        }

        public final long getDelayMs() {
            return this.delayMs;
        }

        public final int getEnd() {
            return this.end;
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public final List<Step> plan(String text) {
        int k;
        Intrinsics.checkNotNullParameter(text, "text");
        Random r = this.random;
        if (r == null) {
            return CollectionsKt.listOf(new Step(text.length(), 0L));
        }
        List<Integer> listUnits$core = INSTANCE.units$core(text);
        int i = 1;
        if (listUnits$core.size() <= 1) {
            return CollectionsKt.listOf(new Step(text.length(), Pace.INSTANCE.pick(r, this.limits.getLatinMs())));
        }
        int per = RangesKt.coerceAtLeast((int) Math.ceil(((double) listUnits$core.size()) / ((double) this.limits.getMaxSteps())), 1);
        List steps = new ArrayList();
        int i2 = 0;
        while (i2 < listUnits$core.size()) {
            if (INSTANCE.isCjk(text, listUnits$core.get(i2).intValue())) {
                int want = Pace.INSTANCE.pick(r, this.limits.getCjkGroup());
                k = 1;
                while (k < want && i2 + k < listUnits$core.size() && INSTANCE.isCjk(text, listUnits$core.get(i2 + k).intValue())) {
                    k++;
                }
            } else {
                k = i;
            }
            int group = k;
            int upto = Math.min(Math.max(group, per) + i2, listUnits$core.size());
            long wait = 0;
            for (int j = i2; j < upto; j++) {
                wait += Pace.INSTANCE.pick(r, INSTANCE.isCjk(text, listUnits$core.get(j).intValue()) ? this.limits.getCjkMs() : this.limits.getLatinMs());
            }
            int end = upto == listUnits$core.size() ? text.length() : listUnits$core.get(upto).intValue();
            int last = text.codePointBefore(end);
            List steps2 = steps;
            if (r.nextDouble() < this.limits.getPauseChance() * ((double) (((Character.isWhitespace(last) || INSTANCE.isPunctuation(last)) ? i : 0) != 0 ? 2 : i))) {
                wait += Pace.INSTANCE.pick(r, this.limits.getPauseMs());
            }
            steps2.add(new Step(end, wait));
            i2 = upto;
            steps = steps2;
            i = 1;
        }
        List steps3 = steps;
        Iterator it = steps3.iterator();
        long delayMs = 0;
        while (it.hasNext()) {
            delayMs += ((Step) it.next()).getDelayMs();
        }
        long total = delayMs;
        if (total <= this.limits.getMaxTotalMs()) {
            return steps3;
        }
        double scale = this.limits.getMaxTotalMs() / total;
        List $this$map$iv = steps3;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Step it2 = (Step) item$iv$iv;
            destination$iv$iv.add(Step.copy$default(it2, 0, MathKt.roundToLong(it2.getDelayMs() * scale), 1, null));
        }
        return (List) destination$iv$iv;
    }

    public final TypingPacing forField(boolean web, boolean secret) {
        return (web || secret) ? Instant : this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.mibot.core.cap.phone.TypingPacing$leadIn$2, reason: invalid class name */
    /* JADX INFO: compiled from: TypingPacing.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.TypingPacing$leadIn$2", f = "TypingPacing.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.J$0 = ((Number) obj).longValue();
            return anonymousClass2;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    long it = this.J$0;
                    this.label = 1;
                    if (DelayKt.delay(it, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object leadIn$default(TypingPacing typingPacing, TextField textField, String str, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = new AnonymousClass2(null);
        }
        return typingPacing.leadIn(textField, str, function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:39:0x0106  */
    /* JADX WARN: Code duplicated, block: B:44:0x0132  */
    /* JADX WARN: Code duplicated, block: B:46:0x0142  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:52:0x015f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00b3 -> B:25:0x00b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:50:0x0159
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object leadIn(com.mibot.core.uistate.TextField r21, java.lang.String r22, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r23, kotlin.coroutines.Continuation<? super java.lang.Boolean> r24) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.phone.TypingPacing.leadIn(com.mibot.core.uistate.TextField, java.lang.String, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: TypingPacing.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0018\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/cap/phone/TypingPacing$Companion;", "", "<init>", "()V", "Instant", "Lcom/mibot/core/cap/phone/TypingPacing;", "getInstant", "()Lcom/mibot/core/cap/phone/TypingPacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/phone/TypingPacing$Limits;", "units", "", "", "text", "", "units$core", "ZWJ", "attaches", "", "cp", "isCjk", MainScreenWatch.KEY_AT, "isPunctuation", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: TypingPacing.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Character.UnicodeScript.values().length];
                try {
                    iArr[Character.UnicodeScript.HAN.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[Character.UnicodeScript.HIRAGANA.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[Character.UnicodeScript.KATAKANA.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[Character.UnicodeScript.HANGUL.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TypingPacing getInstant() {
            return TypingPacing.Instant;
        }

        public static /* synthetic */ TypingPacing human$default(Companion companion, Random random, Limits limits, int i, Object obj) {
            Limits limits2;
            Random.Companion companion2 = (i & 1) != 0 ? Random.INSTANCE : random;
            if ((i & 2) != 0) {
                limits2 = new Limits(null, null, null, 0.0d, null, 0, 0L, 127, null);
            } else {
                limits2 = limits;
            }
            return companion.human(companion2, limits2);
        }

        public final TypingPacing human(Random random, Limits limits) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            return new TypingPacing(random, limits);
        }

        public final List<Integer> units$core(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            List out = new ArrayList();
            int i = 0;
            boolean joinNext = false;
            while (i < text.length()) {
                int cp = text.codePointAt(i);
                boolean z = true;
                boolean attach = !out.isEmpty() && (joinNext || attaches(cp));
                if (!attach) {
                    out.add(Integer.valueOf(i));
                }
                if (cp != TypingPacing.ZWJ) {
                    z = false;
                }
                joinNext = z;
                i += Character.charCount(cp);
            }
            return out;
        }

        private final boolean attaches(int cp) {
            switch (Character.getType(cp)) {
                case 6:
                case 7:
                case 8:
                    return true;
                default:
                    if (cp == TypingPacing.ZWJ) {
                        return true;
                    }
                    if (65024 <= cp && cp < 65040) {
                        return true;
                    }
                    return 127995 <= cp && cp < 128000;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isCjk(String text, int at) {
            Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(text.codePointAt(at));
            switch (unicodeScriptOf == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unicodeScriptOf.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return true;
                default:
                    return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isPunctuation(int cp) {
            switch (Character.getType(cp)) {
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 29:
                case 30:
                    return true;
                case 25:
                case 26:
                case 27:
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                default:
                    return false;
            }
        }
    }
}

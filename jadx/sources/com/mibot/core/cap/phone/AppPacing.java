package com.mibot.core.cap.phone;

import com.mibot.cap.phone.a11y.StillFrameRead;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolGroups;
import com.mibot.core.uistate.Pace;
import com.mibot.core.uistate.PlacePace;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppPacing.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 02\u00020\u0001:\u0003./0B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ4\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u001aJ\u0018\u0010&\u001a\u00020!2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010'\u001a\u00020\bJ\u0006\u0010(\u001a\u00020\u001aJ\u000e\u0010)\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0014J\u0018\u0010*\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010#\u001a\u00020$J\u000e\u0010+\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014J\u0006\u0010,\u001a\u00020\u001eJ\u0010\u0010-\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0017j\b\u0012\u0004\u0012\u00020\u0014`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u00061"}, d2 = {"Lcom/mibot/core/cap/phone/AppPacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/phone/AppPacing$Limits;", "careful", "screenCap", "", "<init>", "(Lkotlin/random/Random;Lcom/mibot/core/cap/phone/AppPacing$Limits;Lcom/mibot/core/cap/phone/AppPacing$Limits;I)V", "getLimits", "()Lcom/mibot/core/cap/phone/AppPacing$Limits;", "getCareful", "getScreenCap", "()I", "last", "Lcom/mibot/core/cap/phone/AppPacing$Last;", ToolGroups.SCREENS, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "outward", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "paced", "", "getPaced", "()Z", "noteAction", "", KnowledgeIndex.APP, "nowMs", "", "newScreen", "pace", "Lcom/mibot/core/uistate/PlacePace;", "counts", "waitBefore", "textChars", "idleAllowed", "screensIn", "capReached", "outwardDone", "userAnswered", "limitsFor", "Limits", "Last", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppPacing {
    public static final int CAREFUL_SCREEN_CAP = 24;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AppPacing Off = new AppPacing(null, null, null, 0, 14, null);
    private final Limits careful;
    private Last last;
    private final Limits limits;
    private final HashSet<String> outward;
    private final Random random;
    private final int screenCap;
    private final HashMap<String, Integer> screens;

    public AppPacing(Random random, Limits limits, Limits careful, int screenCap) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        Intrinsics.checkNotNullParameter(careful, "careful");
        this.random = random;
        this.limits = limits;
        this.careful = careful;
        this.screenCap = screenCap;
        this.screens = new HashMap<>();
        this.outward = new HashSet<>();
    }

    public /* synthetic */ AppPacing(Random random, Limits limits, Limits limits2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(random, (i2 & 2) != 0 ? new Limits(null, null, 0L, 0L, 0.0d, null, 0L, false, 255, null) : limits, (i2 & 4) != 0 ? Limits.INSTANCE.getCAREFUL() : limits2, (i2 & 8) != 0 ? 24 : i);
    }

    public final Limits getLimits() {
        return this.limits;
    }

    public final Limits getCareful() {
        return this.careful;
    }

    public final int getScreenCap() {
        return this.screenCap;
    }

    /* JADX INFO: compiled from: AppPacing.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/mibot/core/cap/phone/AppPacing$Limits;", "", "sameScreenMs", "Lkotlin/ranges/LongRange;", "newScreenMs", "readMsPerChar", "", "maxReadMs", "pauseChance", "", "pauseMs", "maxDwellMs", "idleScroll", "", "<init>", "(Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;JJDLkotlin/ranges/LongRange;JZ)V", "getSameScreenMs", "()Lkotlin/ranges/LongRange;", "getNewScreenMs", "getReadMsPerChar", "()J", "getMaxReadMs", "getPauseChance", "()D", "getPauseMs", "getMaxDwellMs", "getIdleScroll", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final boolean idleScroll;
        private final long maxDwellMs;
        private final long maxReadMs;
        private final LongRange newScreenMs;
        private final double pauseChance;
        private final LongRange pauseMs;
        private final long readMsPerChar;
        private final LongRange sameScreenMs;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Limits CAREFUL = new Limits(new LongRange(900, 2200), new LongRange(2500, 5000), 15, 8000, 0.1d, new LongRange(2000, 5000), 15000, true);

        public Limits() {
            this(null, null, 0L, 0L, 0.0d, null, 0L, false, 255, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LongRange getSameScreenMs() {
            return this.sameScreenMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LongRange getNewScreenMs() {
            return this.newScreenMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getReadMsPerChar() {
            return this.readMsPerChar;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getMaxReadMs() {
            return this.maxReadMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getPauseChance() {
            return this.pauseChance;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LongRange getPauseMs() {
            return this.pauseMs;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getMaxDwellMs() {
            return this.maxDwellMs;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIdleScroll() {
            return this.idleScroll;
        }

        public final Limits copy(LongRange sameScreenMs, LongRange newScreenMs, long readMsPerChar, long maxReadMs, double pauseChance, LongRange pauseMs, long maxDwellMs, boolean idleScroll) {
            Intrinsics.checkNotNullParameter(sameScreenMs, "sameScreenMs");
            Intrinsics.checkNotNullParameter(newScreenMs, "newScreenMs");
            Intrinsics.checkNotNullParameter(pauseMs, "pauseMs");
            return new Limits(sameScreenMs, newScreenMs, readMsPerChar, maxReadMs, pauseChance, pauseMs, maxDwellMs, idleScroll);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.sameScreenMs, limits.sameScreenMs) && Intrinsics.areEqual(this.newScreenMs, limits.newScreenMs) && this.readMsPerChar == limits.readMsPerChar && this.maxReadMs == limits.maxReadMs && Double.compare(this.pauseChance, limits.pauseChance) == 0 && Intrinsics.areEqual(this.pauseMs, limits.pauseMs) && this.maxDwellMs == limits.maxDwellMs && this.idleScroll == limits.idleScroll;
        }

        public int hashCode() {
            return (((((((((((((this.sameScreenMs.hashCode() * 31) + this.newScreenMs.hashCode()) * 31) + Long.hashCode(this.readMsPerChar)) * 31) + Long.hashCode(this.maxReadMs)) * 31) + Double.hashCode(this.pauseChance)) * 31) + this.pauseMs.hashCode()) * 31) + Long.hashCode(this.maxDwellMs)) * 31) + Boolean.hashCode(this.idleScroll);
        }

        public String toString() {
            return "Limits(sameScreenMs=" + this.sameScreenMs + ", newScreenMs=" + this.newScreenMs + ", readMsPerChar=" + this.readMsPerChar + ", maxReadMs=" + this.maxReadMs + ", pauseChance=" + this.pauseChance + ", pauseMs=" + this.pauseMs + ", maxDwellMs=" + this.maxDwellMs + ", idleScroll=" + this.idleScroll + ")";
        }

        public Limits(LongRange sameScreenMs, LongRange newScreenMs, long readMsPerChar, long maxReadMs, double pauseChance, LongRange pauseMs, long maxDwellMs, boolean idleScroll) {
            Intrinsics.checkNotNullParameter(sameScreenMs, "sameScreenMs");
            Intrinsics.checkNotNullParameter(newScreenMs, "newScreenMs");
            Intrinsics.checkNotNullParameter(pauseMs, "pauseMs");
            this.sameScreenMs = sameScreenMs;
            this.newScreenMs = newScreenMs;
            this.readMsPerChar = readMsPerChar;
            this.maxReadMs = maxReadMs;
            this.pauseChance = pauseChance;
            this.pauseMs = pauseMs;
            this.maxDwellMs = maxDwellMs;
            this.idleScroll = idleScroll;
        }

        public /* synthetic */ Limits(LongRange longRange, LongRange longRange2, long j, long j2, double d, LongRange longRange3, long j3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LongRange(500L, StillFrameRead.STILL_CAP_MS) : longRange, (i & 2) != 0 ? new LongRange(900L, 2000L) : longRange2, (i & 4) != 0 ? 0L : j, (i & 8) == 0 ? j2 : 0L, (i & 16) != 0 ? 0.05d : d, (i & 32) != 0 ? new LongRange(600L, 1500L) : longRange3, (i & 64) != 0 ? 3500L : j3, (i & 128) != 0 ? false : z);
        }

        public final LongRange getSameScreenMs() {
            return this.sameScreenMs;
        }

        public final LongRange getNewScreenMs() {
            return this.newScreenMs;
        }

        public final long getReadMsPerChar() {
            return this.readMsPerChar;
        }

        public final long getMaxReadMs() {
            return this.maxReadMs;
        }

        public final double getPauseChance() {
            return this.pauseChance;
        }

        public final LongRange getPauseMs() {
            return this.pauseMs;
        }

        public final long getMaxDwellMs() {
            return this.maxDwellMs;
        }

        public final boolean getIdleScroll() {
            return this.idleScroll;
        }

        /* JADX INFO: compiled from: AppPacing.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/phone/AppPacing$Limits$Companion;", "", "<init>", "()V", "CAREFUL", "Lcom/mibot/core/cap/phone/AppPacing$Limits;", "getCAREFUL", "()Lcom/mibot/core/cap/phone/AppPacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: compiled from: AppPacing.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/cap/phone/AppPacing$Last;", "", KnowledgeIndex.APP, "", "atMs", "", "newScreen", "", "baseMs", "limits", "Lcom/mibot/core/cap/phone/AppPacing$Limits;", "<init>", "(Ljava/lang/String;JZJLcom/mibot/core/cap/phone/AppPacing$Limits;)V", "getApp", "()Ljava/lang/String;", "getAtMs", "()J", "getNewScreen", "()Z", "getBaseMs", "getLimits", "()Lcom/mibot/core/cap/phone/AppPacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Last {
        private final String app;
        private final long atMs;
        private final long baseMs;
        private final Limits limits;
        private final boolean newScreen;

        public Last(String app, long atMs, boolean newScreen, long baseMs, Limits limits) {
            Intrinsics.checkNotNullParameter(limits, "limits");
            this.app = app;
            this.atMs = atMs;
            this.newScreen = newScreen;
            this.baseMs = baseMs;
            this.limits = limits;
        }

        public final String getApp() {
            return this.app;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final long getBaseMs() {
            return this.baseMs;
        }

        public final Limits getLimits() {
            return this.limits;
        }

        public final boolean getNewScreen() {
            return this.newScreen;
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public static /* synthetic */ void noteAction$default(AppPacing appPacing, String str, long j, boolean z, PlacePace placePace, boolean z2, int i, Object obj) {
        PlacePace placePace2;
        boolean z3;
        if ((i & 8) == 0) {
            placePace2 = placePace;
        } else {
            placePace2 = PlacePace.NORMAL;
        }
        if ((i & 16) == 0) {
            z3 = z2;
        } else {
            z3 = z;
        }
        appPacing.noteAction(str, j, z, placePace2, z3);
    }

    public final synchronized void noteAction(String app, long nowMs, boolean newScreen, PlacePace pace, boolean counts) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        Random r = this.random;
        if (r == null) {
            return;
        }
        Limits l = limitsFor(pace);
        long base = Pace.INSTANCE.pick(r, newScreen ? l.getNewScreenMs() : l.getSameScreenMs());
        if (r.nextDouble() < l.getPauseChance()) {
            base += Pace.INSTANCE.pick(r, l.getPauseMs());
        }
        this.last = new Last(app, nowMs, newScreen, RangesKt.coerceAtMost(base, l.getMaxDwellMs()), l);
        if (newScreen && counts && pace == PlacePace.CAREFUL && app != null) {
            HashMap<String, Integer> map = this.screens;
            Integer num = this.screens.get(app);
            map.put(app, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
    }

    public static /* synthetic */ long waitBefore$default(AppPacing appPacing, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return appPacing.waitBefore(j, i);
    }

    public final synchronized long waitBefore(long nowMs, int textChars) {
        Last l = this.last;
        long read = 0;
        if (l == null) {
            return 0L;
        }
        if (l.getNewScreen()) {
            read = RangesKt.coerceAtMost(((long) RangesKt.coerceAtLeast(textChars, 0)) * l.getLimits().getReadMsPerChar(), l.getLimits().getMaxReadMs());
        }
        long dwell = RangesKt.coerceAtMost(l.getBaseMs() + read, l.getLimits().getMaxDwellMs());
        return RangesKt.coerceIn(dwell - (nowMs - l.getAtMs()), 0L, l.getLimits().getMaxDwellMs());
    }

    public final synchronized boolean idleAllowed() {
        boolean z;
        Last it = this.last;
        z = false;
        if (it != null) {
            if (it.getNewScreen() && it.getLimits().getIdleScroll()) {
                z = true;
            }
        }
        return z;
    }

    public final synchronized int screensIn(String app) {
        Integer num;
        Intrinsics.checkNotNullParameter(app, "app");
        num = this.screens.get(app);
        return num != null ? num.intValue() : 0;
    }

    public final synchronized boolean capReached(String app, PlacePace pace) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        return (this.random == null || app == null || pace != PlacePace.CAREFUL || this.outward.contains(app) || screensIn(app) < this.screenCap) ? false : true;
    }

    public final synchronized void outwardDone(String app) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (this.random != null) {
            this.outward.add(app);
        }
    }

    public final synchronized void userAnswered() {
        this.screens.clear();
    }

    private final Limits limitsFor(PlacePace pace) {
        return pace == PlacePace.CAREFUL ? this.careful : this.limits;
    }

    /* JADX INFO: compiled from: AppPacing.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/cap/phone/AppPacing$Companion;", "", "<init>", "()V", "CAREFUL_SCREEN_CAP", "", "Off", "Lcom/mibot/core/cap/phone/AppPacing;", "getOff", "()Lcom/mibot/core/cap/phone/AppPacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/phone/AppPacing$Limits;", "careful", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppPacing getOff() {
            return AppPacing.Off;
        }

        public static /* synthetic */ AppPacing human$default(Companion companion, Random random, Limits limits, Limits limits2, int i, Object obj) {
            Limits limits3;
            Random.Companion companion2 = (i & 1) != 0 ? Random.INSTANCE : random;
            if ((i & 2) != 0) {
                limits3 = new Limits(null, null, 0L, 0L, 0.0d, null, 0L, false, 255, null);
            } else {
                limits3 = limits;
            }
            return companion.human(companion2, limits3, (i & 4) != 0 ? Limits.INSTANCE.getCAREFUL() : limits2);
        }

        public final AppPacing human(Random random, Limits limits, Limits careful) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            Intrinsics.checkNotNullParameter(careful, "careful");
            return new AppPacing(random, limits, careful, 0, 8, null);
        }
    }
}

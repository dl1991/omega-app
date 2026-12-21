package com.openminis.app.data;

import com.mibot.core.uistate.AppCopies;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextPolicy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0003\"#$B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006%"}, d2 = {"Lcom/openminis/app/data/ContextPolicy;", "", "offloadThreshold", "", "offloadTarget", "compactThreshold", "exhaustedOnly", "", "manualCompactAllowed", "<init>", "(IIIZZ)V", "getOffloadThreshold", "()I", "getOffloadTarget", "getCompactThreshold", "getExhaustedOnly", "()Z", "getManualCompactAllowed", "check", "Lcom/openminis/app/data/ContextPolicy$CheckResult;", "estimatedTokens", "contextWindow", "shouldOffload", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "CheckResult", "InLoopStep", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContextPolicy {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int compactThreshold;
    private final boolean exhaustedOnly;
    private final boolean manualCompactAllowed;
    private final int offloadTarget;
    private final int offloadThreshold;

    public static /* synthetic */ ContextPolicy copy$default(ContextPolicy contextPolicy, int i, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = contextPolicy.offloadThreshold;
        }
        if ((i4 & 2) != 0) {
            i2 = contextPolicy.offloadTarget;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = contextPolicy.compactThreshold;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            z = contextPolicy.exhaustedOnly;
        }
        boolean z3 = z;
        if ((i4 & 16) != 0) {
            z2 = contextPolicy.manualCompactAllowed;
        }
        return contextPolicy.copy(i, i5, i6, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOffloadThreshold() {
        return this.offloadThreshold;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOffloadTarget() {
        return this.offloadTarget;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCompactThreshold() {
        return this.compactThreshold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getExhaustedOnly() {
        return this.exhaustedOnly;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getManualCompactAllowed() {
        return this.manualCompactAllowed;
    }

    public final ContextPolicy copy(int offloadThreshold, int offloadTarget, int compactThreshold, boolean exhaustedOnly, boolean manualCompactAllowed) {
        return new ContextPolicy(offloadThreshold, offloadTarget, compactThreshold, exhaustedOnly, manualCompactAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextPolicy)) {
            return false;
        }
        ContextPolicy contextPolicy = (ContextPolicy) other;
        return this.offloadThreshold == contextPolicy.offloadThreshold && this.offloadTarget == contextPolicy.offloadTarget && this.compactThreshold == contextPolicy.compactThreshold && this.exhaustedOnly == contextPolicy.exhaustedOnly && this.manualCompactAllowed == contextPolicy.manualCompactAllowed;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.offloadThreshold) * 31) + Integer.hashCode(this.offloadTarget)) * 31) + Integer.hashCode(this.compactThreshold)) * 31) + Boolean.hashCode(this.exhaustedOnly)) * 31) + Boolean.hashCode(this.manualCompactAllowed);
    }

    public String toString() {
        return "ContextPolicy(offloadThreshold=" + this.offloadThreshold + ", offloadTarget=" + this.offloadTarget + ", compactThreshold=" + this.compactThreshold + ", exhaustedOnly=" + this.exhaustedOnly + ", manualCompactAllowed=" + this.manualCompactAllowed + ")";
    }

    public ContextPolicy(int offloadThreshold, int offloadTarget, int compactThreshold, boolean exhaustedOnly, boolean manualCompactAllowed) {
        this.offloadThreshold = offloadThreshold;
        this.offloadTarget = offloadTarget;
        this.compactThreshold = compactThreshold;
        this.exhaustedOnly = exhaustedOnly;
        this.manualCompactAllowed = manualCompactAllowed;
    }

    public final int getOffloadThreshold() {
        return this.offloadThreshold;
    }

    public final int getOffloadTarget() {
        return this.offloadTarget;
    }

    public final int getCompactThreshold() {
        return this.compactThreshold;
    }

    public final boolean getExhaustedOnly() {
        return this.exhaustedOnly;
    }

    public final boolean getManualCompactAllowed() {
        return this.manualCompactAllowed;
    }

    /* JADX INFO: compiled from: ContextPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/ContextPolicy$CheckResult;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "NEEDS_COMPACT", "EXHAUSTED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CheckResult {
        OK,
        NEEDS_COMPACT,
        EXHAUSTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<CheckResult> getEntries() {
            return $ENTRIES;
        }
    }

    public final CheckResult check(int estimatedTokens, int contextWindow) {
        if (this.compactThreshold > 0 && estimatedTokens >= this.compactThreshold) {
            return CheckResult.NEEDS_COMPACT;
        }
        if (contextWindow > 0 && estimatedTokens >= contextWindow) {
            return this.manualCompactAllowed ? CheckResult.NEEDS_COMPACT : CheckResult.EXHAUSTED;
        }
        if (this.exhaustedOnly) {
            int exhaustLine = this.offloadThreshold > 0 ? this.offloadThreshold : (contextWindow * 9) / 10;
            if (estimatedTokens >= exhaustLine) {
                return CheckResult.EXHAUSTED;
            }
        }
        return CheckResult.OK;
    }

    public final boolean shouldOffload(int estimatedTokens) {
        return this.offloadThreshold > 0 && estimatedTokens >= this.offloadThreshold;
    }

    /* JADX INFO: compiled from: ContextPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/data/ContextPolicy$InLoopStep;", "", "<init>", "(Ljava/lang/String;I)V", "PROCEED", "COMPACT", "SEND_WITHIN_WINDOW", "SEND_UNCALIBRATED_ONCE", "STOP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum InLoopStep {
        PROCEED,
        COMPACT,
        SEND_WITHIN_WINDOW,
        SEND_UNCALIBRATED_ONCE,
        STOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<InLoopStep> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ContextPolicy.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/data/ContextPolicy$Companion;", "", "<init>", "()V", "inLoopStep", "Lcom/openminis/app/data/ContextPolicy$InLoopStep;", "verdict", "Lcom/openminis/app/data/ContextPolicy$CheckResult;", "measured", "", "rawTokens", "window", "canCompact", "", "ratio", "", "uncalibratedSendUsed", "forUserCap", "Lcom/openminis/app/data/ContextPolicy;", "contextWindow", "forContextWindow", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ContextPolicy.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CheckResult.values().length];
                try {
                    iArr[CheckResult.OK.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[CheckResult.EXHAUSTED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[CheckResult.NEEDS_COMPACT.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InLoopStep inLoopStep(CheckResult verdict, int measured, int rawTokens, int window, boolean canCompact, double ratio, boolean uncalibratedSendUsed) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            switch (WhenMappings.$EnumSwitchMapping$0[verdict.ordinal()]) {
                case 1:
                    return InLoopStep.PROCEED;
                case 2:
                    return InLoopStep.STOP;
                case 3:
                    if (canCompact) {
                        return InLoopStep.COMPACT;
                    }
                    if (window <= 0 || measured < window) {
                        return InLoopStep.SEND_WITHIN_WINDOW;
                    }
                    return (uncalibratedSendUsed || ratio <= 1.0d || rawTokens >= window) ? InLoopStep.STOP : InLoopStep.SEND_UNCALIBRATED_ONCE;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final ContextPolicy forUserCap(int contextWindow) {
            return new ContextPolicy((int) (((double) contextWindow) * 0.7d), (int) (((double) contextWindow) * 0.55d), (int) (((double) contextWindow) * 0.85d), false, true);
        }

        public final ContextPolicy forContextWindow(int contextWindow) {
            if (contextWindow < 32000) {
                return new ContextPolicy(0, 0, 0, true, false);
            }
            if (contextWindow < 64000) {
                return new ContextPolicy(contextWindow + AppCopies.NO_PROFILE_GROUP, contextWindow - 15000, 0, true, true);
            }
            if (contextWindow < 128000) {
                return new ContextPolicy(contextWindow - 20000, contextWindow - 30000, contextWindow + AppCopies.NO_PROFILE_GROUP, false, true);
            }
            return new ContextPolicy(contextWindow - 40000, contextWindow - 60000, contextWindow - 20000, false, true);
        }
    }
}

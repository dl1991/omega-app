package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelRouter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JV\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006&"}, d2 = {"Lcom/mibot/core/agent/StepContext;", "", "step", "", "lastOk", "", "lastHadGuard", "lastChanged", "lastWasRecovery", "sameAppAsLast", "hasImages", "<init>", "(IZZLjava/lang/Boolean;ZZZ)V", "getStep", "()I", "getLastOk", "()Z", "getLastHadGuard", "getLastChanged", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastWasRecovery", "getSameAppAsLast", "getHasImages", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IZZLjava/lang/Boolean;ZZZ)Lcom/mibot/core/agent/StepContext;", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepContext {
    private final boolean hasImages;
    private final Boolean lastChanged;
    private final boolean lastHadGuard;
    private final boolean lastOk;
    private final boolean lastWasRecovery;
    private final boolean sameAppAsLast;
    private final int step;

    public static /* synthetic */ StepContext copy$default(StepContext stepContext, int i, boolean z, boolean z2, Boolean bool, boolean z3, boolean z4, boolean z5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = stepContext.step;
        }
        if ((i2 & 2) != 0) {
            z = stepContext.lastOk;
        }
        boolean z6 = z;
        if ((i2 & 4) != 0) {
            z2 = stepContext.lastHadGuard;
        }
        boolean z7 = z2;
        if ((i2 & 8) != 0) {
            bool = stepContext.lastChanged;
        }
        Boolean bool2 = bool;
        if ((i2 & 16) != 0) {
            z3 = stepContext.lastWasRecovery;
        }
        boolean z8 = z3;
        if ((i2 & 32) != 0) {
            z4 = stepContext.sameAppAsLast;
        }
        boolean z9 = z4;
        if ((i2 & 64) != 0) {
            z5 = stepContext.hasImages;
        }
        return stepContext.copy(i, z6, z7, bool2, z8, z9, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLastOk() {
        return this.lastOk;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLastHadGuard() {
        return this.lastHadGuard;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getLastChanged() {
        return this.lastChanged;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLastWasRecovery() {
        return this.lastWasRecovery;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSameAppAsLast() {
        return this.sameAppAsLast;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasImages() {
        return this.hasImages;
    }

    public final StepContext copy(int step, boolean lastOk, boolean lastHadGuard, Boolean lastChanged, boolean lastWasRecovery, boolean sameAppAsLast, boolean hasImages) {
        return new StepContext(step, lastOk, lastHadGuard, lastChanged, lastWasRecovery, sameAppAsLast, hasImages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepContext)) {
            return false;
        }
        StepContext stepContext = (StepContext) other;
        return this.step == stepContext.step && this.lastOk == stepContext.lastOk && this.lastHadGuard == stepContext.lastHadGuard && Intrinsics.areEqual(this.lastChanged, stepContext.lastChanged) && this.lastWasRecovery == stepContext.lastWasRecovery && this.sameAppAsLast == stepContext.sameAppAsLast && this.hasImages == stepContext.hasImages;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.step) * 31) + Boolean.hashCode(this.lastOk)) * 31) + Boolean.hashCode(this.lastHadGuard)) * 31) + (this.lastChanged == null ? 0 : this.lastChanged.hashCode())) * 31) + Boolean.hashCode(this.lastWasRecovery)) * 31) + Boolean.hashCode(this.sameAppAsLast)) * 31) + Boolean.hashCode(this.hasImages);
    }

    public String toString() {
        return "StepContext(step=" + this.step + ", lastOk=" + this.lastOk + ", lastHadGuard=" + this.lastHadGuard + ", lastChanged=" + this.lastChanged + ", lastWasRecovery=" + this.lastWasRecovery + ", sameAppAsLast=" + this.sameAppAsLast + ", hasImages=" + this.hasImages + ")";
    }

    public StepContext(int step, boolean lastOk, boolean lastHadGuard, Boolean lastChanged, boolean lastWasRecovery, boolean sameAppAsLast, boolean hasImages) {
        this.step = step;
        this.lastOk = lastOk;
        this.lastHadGuard = lastHadGuard;
        this.lastChanged = lastChanged;
        this.lastWasRecovery = lastWasRecovery;
        this.sameAppAsLast = sameAppAsLast;
        this.hasImages = hasImages;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StepContext(int i, boolean z, boolean z2, Boolean bool, boolean z3, boolean z4, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z6;
        if ((i2 & 64) == 0) {
            z6 = z5;
        } else {
            z6 = false;
        }
        this(i, z, z2, bool, z3, z4, z6);
    }

    public final int getStep() {
        return this.step;
    }

    public final boolean getLastOk() {
        return this.lastOk;
    }

    public final boolean getLastHadGuard() {
        return this.lastHadGuard;
    }

    public final Boolean getLastChanged() {
        return this.lastChanged;
    }

    public final boolean getLastWasRecovery() {
        return this.lastWasRecovery;
    }

    public final boolean getSameAppAsLast() {
        return this.sameAppAsLast;
    }

    public final boolean getHasImages() {
        return this.hasImages;
    }
}

package com.mibot.core.action;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Origin.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010/\u001a\u00020\u000eHÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\u0088\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lcom/mibot/core/action/OriginPolicy;", "", "source", "", "usesGrant", "", "judgeWithoutGate", "refuseUnresolved", "stopOnGuardWarning", "gatedByCaller", "isolatedReads", "actionCapMs", "", "frames", "Lcom/mibot/core/action/Frames;", "routeTargets", "recordsRefusal", "refusals", "Lcom/mibot/core/action/RefusalStyle;", "<init>", "(Ljava/lang/String;ZZZZZZLjava/lang/Long;Lcom/mibot/core/action/Frames;ZZLcom/mibot/core/action/RefusalStyle;)V", "getSource", "()Ljava/lang/String;", "getUsesGrant", "()Z", "getJudgeWithoutGate", "getRefuseUnresolved", "getStopOnGuardWarning", "getGatedByCaller", "getIsolatedReads", "getActionCapMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFrames", "()Lcom/mibot/core/action/Frames;", "getRouteTargets", "getRecordsRefusal", "getRefusals", "()Lcom/mibot/core/action/RefusalStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;ZZZZZZLjava/lang/Long;Lcom/mibot/core/action/Frames;ZZLcom/mibot/core/action/RefusalStyle;)Lcom/mibot/core/action/OriginPolicy;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OriginPolicy {
    private final Long actionCapMs;
    private final Frames frames;
    private final boolean gatedByCaller;
    private final boolean isolatedReads;
    private final boolean judgeWithoutGate;
    private final boolean recordsRefusal;
    private final RefusalStyle refusals;
    private final boolean refuseUnresolved;
    private final boolean routeTargets;
    private final String source;
    private final boolean stopOnGuardWarning;
    private final boolean usesGrant;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getRouteTargets() {
        return this.routeTargets;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getRecordsRefusal() {
        return this.recordsRefusal;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final RefusalStyle getRefusals() {
        return this.refusals;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUsesGrant() {
        return this.usesGrant;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getJudgeWithoutGate() {
        return this.judgeWithoutGate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRefuseUnresolved() {
        return this.refuseUnresolved;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getStopOnGuardWarning() {
        return this.stopOnGuardWarning;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getGatedByCaller() {
        return this.gatedByCaller;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsolatedReads() {
        return this.isolatedReads;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getActionCapMs() {
        return this.actionCapMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Frames getFrames() {
        return this.frames;
    }

    public final OriginPolicy copy(String source, boolean usesGrant, boolean judgeWithoutGate, boolean refuseUnresolved, boolean stopOnGuardWarning, boolean gatedByCaller, boolean isolatedReads, Long actionCapMs, Frames frames, boolean routeTargets, boolean recordsRefusal, RefusalStyle refusals) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(refusals, "refusals");
        return new OriginPolicy(source, usesGrant, judgeWithoutGate, refuseUnresolved, stopOnGuardWarning, gatedByCaller, isolatedReads, actionCapMs, frames, routeTargets, recordsRefusal, refusals);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OriginPolicy)) {
            return false;
        }
        OriginPolicy originPolicy = (OriginPolicy) other;
        return Intrinsics.areEqual(this.source, originPolicy.source) && this.usesGrant == originPolicy.usesGrant && this.judgeWithoutGate == originPolicy.judgeWithoutGate && this.refuseUnresolved == originPolicy.refuseUnresolved && this.stopOnGuardWarning == originPolicy.stopOnGuardWarning && this.gatedByCaller == originPolicy.gatedByCaller && this.isolatedReads == originPolicy.isolatedReads && Intrinsics.areEqual(this.actionCapMs, originPolicy.actionCapMs) && this.frames == originPolicy.frames && this.routeTargets == originPolicy.routeTargets && this.recordsRefusal == originPolicy.recordsRefusal && this.refusals == originPolicy.refusals;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.source.hashCode() * 31) + Boolean.hashCode(this.usesGrant)) * 31) + Boolean.hashCode(this.judgeWithoutGate)) * 31) + Boolean.hashCode(this.refuseUnresolved)) * 31) + Boolean.hashCode(this.stopOnGuardWarning)) * 31) + Boolean.hashCode(this.gatedByCaller)) * 31) + Boolean.hashCode(this.isolatedReads)) * 31) + (this.actionCapMs == null ? 0 : this.actionCapMs.hashCode())) * 31) + this.frames.hashCode()) * 31) + Boolean.hashCode(this.routeTargets)) * 31) + Boolean.hashCode(this.recordsRefusal)) * 31) + this.refusals.hashCode();
    }

    public String toString() {
        return "OriginPolicy(source=" + this.source + ", usesGrant=" + this.usesGrant + ", judgeWithoutGate=" + this.judgeWithoutGate + ", refuseUnresolved=" + this.refuseUnresolved + ", stopOnGuardWarning=" + this.stopOnGuardWarning + ", gatedByCaller=" + this.gatedByCaller + ", isolatedReads=" + this.isolatedReads + ", actionCapMs=" + this.actionCapMs + ", frames=" + this.frames + ", routeTargets=" + this.routeTargets + ", recordsRefusal=" + this.recordsRefusal + ", refusals=" + this.refusals + ")";
    }

    public OriginPolicy(String source, boolean usesGrant, boolean judgeWithoutGate, boolean refuseUnresolved, boolean stopOnGuardWarning, boolean gatedByCaller, boolean isolatedReads, Long actionCapMs, Frames frames, boolean routeTargets, boolean recordsRefusal, RefusalStyle refusals) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(refusals, "refusals");
        this.source = source;
        this.usesGrant = usesGrant;
        this.judgeWithoutGate = judgeWithoutGate;
        this.refuseUnresolved = refuseUnresolved;
        this.stopOnGuardWarning = stopOnGuardWarning;
        this.gatedByCaller = gatedByCaller;
        this.isolatedReads = isolatedReads;
        this.actionCapMs = actionCapMs;
        this.frames = frames;
        this.routeTargets = routeTargets;
        this.recordsRefusal = recordsRefusal;
        this.refusals = refusals;
    }

    public final String getSource() {
        return this.source;
    }

    public final boolean getUsesGrant() {
        return this.usesGrant;
    }

    public final boolean getJudgeWithoutGate() {
        return this.judgeWithoutGate;
    }

    public final boolean getRefuseUnresolved() {
        return this.refuseUnresolved;
    }

    public final boolean getStopOnGuardWarning() {
        return this.stopOnGuardWarning;
    }

    public final boolean getGatedByCaller() {
        return this.gatedByCaller;
    }

    public final boolean getIsolatedReads() {
        return this.isolatedReads;
    }

    public final Long getActionCapMs() {
        return this.actionCapMs;
    }

    public final Frames getFrames() {
        return this.frames;
    }

    public final boolean getRouteTargets() {
        return this.routeTargets;
    }

    public final boolean getRecordsRefusal() {
        return this.recordsRefusal;
    }

    public final RefusalStyle getRefusals() {
        return this.refusals;
    }
}

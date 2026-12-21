package com.mibot.core.agent;

import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StuckAdvice.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/agent/StuckInput;", "", "verdicts", "", "Lcom/mibot/core/guard/GuardVerdict;", "typed", "", "place", "progressed", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Z)V", "getVerdicts", "()Ljava/util/List;", "getTyped", "()Ljava/lang/String;", "getPlace", "getProgressed", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StuckInput {
    private final String place;
    private final boolean progressed;
    private final String typed;
    private final List<GuardVerdict> verdicts;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StuckInput copy$default(StuckInput stuckInput, List list, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = stuckInput.verdicts;
        }
        if ((i & 2) != 0) {
            str = stuckInput.typed;
        }
        if ((i & 4) != 0) {
            str2 = stuckInput.place;
        }
        if ((i & 8) != 0) {
            z = stuckInput.progressed;
        }
        return stuckInput.copy(list, str, str2, z);
    }

    public final List<GuardVerdict> component1() {
        return this.verdicts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTyped() {
        return this.typed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getProgressed() {
        return this.progressed;
    }

    public final StuckInput copy(List<GuardVerdict> verdicts, String typed, String place, boolean progressed) {
        Intrinsics.checkNotNullParameter(verdicts, "verdicts");
        return new StuckInput(verdicts, typed, place, progressed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StuckInput)) {
            return false;
        }
        StuckInput stuckInput = (StuckInput) other;
        return Intrinsics.areEqual(this.verdicts, stuckInput.verdicts) && Intrinsics.areEqual(this.typed, stuckInput.typed) && Intrinsics.areEqual(this.place, stuckInput.place) && this.progressed == stuckInput.progressed;
    }

    public int hashCode() {
        return (((((this.verdicts.hashCode() * 31) + (this.typed == null ? 0 : this.typed.hashCode())) * 31) + (this.place != null ? this.place.hashCode() : 0)) * 31) + Boolean.hashCode(this.progressed);
    }

    public String toString() {
        return "StuckInput(verdicts=" + this.verdicts + ", typed=" + this.typed + ", place=" + this.place + ", progressed=" + this.progressed + ")";
    }

    public StuckInput(List<GuardVerdict> verdicts, String typed, String place, boolean progressed) {
        Intrinsics.checkNotNullParameter(verdicts, "verdicts");
        this.verdicts = verdicts;
        this.typed = typed;
        this.place = place;
        this.progressed = progressed;
    }

    public /* synthetic */ StuckInput(List list, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, (i & 8) != 0 ? false : z);
    }

    public final String getPlace() {
        return this.place;
    }

    public final boolean getProgressed() {
        return this.progressed;
    }

    public final String getTyped() {
        return this.typed;
    }

    public final List<GuardVerdict> getVerdicts() {
        return this.verdicts;
    }
}

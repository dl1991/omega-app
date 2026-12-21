package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskState.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/agent/GateReason;", "", "code", "", "why", "resumable", "", "needsYou", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getCode", "()Ljava/lang/String;", "getWhy", "getResumable", "()Z", "getNeedsYou", "queued", "getQueued", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GateReason {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String QUEUED = "queued";
    private final String code;
    private final boolean needsYou;
    private final boolean resumable;
    private final String why;

    public static /* synthetic */ GateReason copy$default(GateReason gateReason, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gateReason.code;
        }
        if ((i & 2) != 0) {
            str2 = gateReason.why;
        }
        if ((i & 4) != 0) {
            z = gateReason.resumable;
        }
        if ((i & 8) != 0) {
            z2 = gateReason.needsYou;
        }
        return gateReason.copy(str, str2, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWhy() {
        return this.why;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getResumable() {
        return this.resumable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNeedsYou() {
        return this.needsYou;
    }

    public final GateReason copy(String code, String why, boolean resumable, boolean needsYou) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(why, "why");
        return new GateReason(code, why, resumable, needsYou);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GateReason)) {
            return false;
        }
        GateReason gateReason = (GateReason) other;
        return Intrinsics.areEqual(this.code, gateReason.code) && Intrinsics.areEqual(this.why, gateReason.why) && this.resumable == gateReason.resumable && this.needsYou == gateReason.needsYou;
    }

    public int hashCode() {
        return (((((this.code.hashCode() * 31) + this.why.hashCode()) * 31) + Boolean.hashCode(this.resumable)) * 31) + Boolean.hashCode(this.needsYou);
    }

    public String toString() {
        return "GateReason(code=" + this.code + ", why=" + this.why + ", resumable=" + this.resumable + ", needsYou=" + this.needsYou + ")";
    }

    public GateReason(String code, String why, boolean resumable, boolean needsYou) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(why, "why");
        this.code = code;
        this.why = why;
        this.resumable = resumable;
        this.needsYou = needsYou;
    }

    public /* synthetic */ GateReason(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }

    public final String getCode() {
        return this.code;
    }

    public final boolean getNeedsYou() {
        return this.needsYou;
    }

    public final boolean getResumable() {
        return this.resumable;
    }

    public final String getWhy() {
        return this.why;
    }

    public final boolean getQueued() {
        return Intrinsics.areEqual(this.code, "queued");
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mibot/core/agent/GateReason$Companion;", "", "<init>", "()V", "QUEUED", "", "queued", "Lcom/mibot/core/agent/GateReason;", "why", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GateReason queued(String why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new GateReason("queued", why, false, false, 12, null);
        }
    }
}

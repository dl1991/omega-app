package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JF\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/mibot/core/uistate/PortFacts;", "", "changed", "", "switchedTo", "", "verified", "loading", "onUserScreen", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;ZZLjava/lang/String;)V", "getChanged", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSwitchedTo", "()Ljava/lang/String;", "getVerified", "()Z", "getLoading", "getOnUserScreen", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;ZZLjava/lang/String;)Lcom/mibot/core/uistate/PortFacts;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PortFacts {
    private final Boolean changed;
    private final boolean loading;
    private final String onUserScreen;
    private final String switchedTo;
    private final boolean verified;

    public PortFacts() {
        this(null, null, false, false, null, 31, null);
    }

    public static /* synthetic */ PortFacts copy$default(PortFacts portFacts, Boolean bool, String str, boolean z, boolean z2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = portFacts.changed;
        }
        if ((i & 2) != 0) {
            str = portFacts.switchedTo;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            z = portFacts.verified;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = portFacts.loading;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            str2 = portFacts.onUserScreen;
        }
        return portFacts.copy(bool, str3, z3, z4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getChanged() {
        return this.changed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSwitchedTo() {
        return this.switchedTo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getVerified() {
        return this.verified;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOnUserScreen() {
        return this.onUserScreen;
    }

    public final PortFacts copy(Boolean changed, String switchedTo, boolean verified, boolean loading, String onUserScreen) {
        return new PortFacts(changed, switchedTo, verified, loading, onUserScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortFacts)) {
            return false;
        }
        PortFacts portFacts = (PortFacts) other;
        return Intrinsics.areEqual(this.changed, portFacts.changed) && Intrinsics.areEqual(this.switchedTo, portFacts.switchedTo) && this.verified == portFacts.verified && this.loading == portFacts.loading && Intrinsics.areEqual(this.onUserScreen, portFacts.onUserScreen);
    }

    public int hashCode() {
        return ((((((((this.changed == null ? 0 : this.changed.hashCode()) * 31) + (this.switchedTo == null ? 0 : this.switchedTo.hashCode())) * 31) + Boolean.hashCode(this.verified)) * 31) + Boolean.hashCode(this.loading)) * 31) + (this.onUserScreen != null ? this.onUserScreen.hashCode() : 0);
    }

    public String toString() {
        return "PortFacts(changed=" + this.changed + ", switchedTo=" + this.switchedTo + ", verified=" + this.verified + ", loading=" + this.loading + ", onUserScreen=" + this.onUserScreen + ")";
    }

    public PortFacts(Boolean changed, String switchedTo, boolean verified, boolean loading, String onUserScreen) {
        this.changed = changed;
        this.switchedTo = switchedTo;
        this.verified = verified;
        this.loading = loading;
        this.onUserScreen = onUserScreen;
    }

    public /* synthetic */ PortFacts(Boolean bool, String str, boolean z, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : str2);
    }

    public final Boolean getChanged() {
        return this.changed;
    }

    public final String getSwitchedTo() {
        return this.switchedTo;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final String getOnUserScreen() {
        return this.onUserScreen;
    }
}

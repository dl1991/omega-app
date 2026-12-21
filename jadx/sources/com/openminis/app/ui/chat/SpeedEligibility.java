package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/SpeedEligibility;", "", "fast", "", "ultrafast", "<init>", "(ZZ)V", "getFast", "()Z", "getUltrafast", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpeedEligibility {
    public static final int $stable = 0;
    private final boolean fast;
    private final boolean ultrafast;

    public static /* synthetic */ SpeedEligibility copy$default(SpeedEligibility speedEligibility, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = speedEligibility.fast;
        }
        if ((i & 2) != 0) {
            z2 = speedEligibility.ultrafast;
        }
        return speedEligibility.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFast() {
        return this.fast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUltrafast() {
        return this.ultrafast;
    }

    public final SpeedEligibility copy(boolean fast, boolean ultrafast) {
        return new SpeedEligibility(fast, ultrafast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedEligibility)) {
            return false;
        }
        SpeedEligibility speedEligibility = (SpeedEligibility) other;
        return this.fast == speedEligibility.fast && this.ultrafast == speedEligibility.ultrafast;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.fast) * 31) + Boolean.hashCode(this.ultrafast);
    }

    public String toString() {
        return "SpeedEligibility(fast=" + this.fast + ", ultrafast=" + this.ultrafast + ")";
    }

    public SpeedEligibility(boolean fast, boolean ultrafast) {
        this.fast = fast;
        this.ultrafast = ultrafast;
    }

    public final boolean getFast() {
        return this.fast;
    }

    public final boolean getUltrafast() {
        return this.ultrafast;
    }
}

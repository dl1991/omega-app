package com.mibot.core.shell;

import com.mibot.cap.web.BlobChunks;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneSetupFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/shell/SetupSuspect;", "", "step", "Lcom/mibot/core/shell/SetupStep;", BlobChunks.UNREADABLE, "", "<init>", "(Lcom/mibot/core/shell/SetupStep;Z)V", "getStep", "()Lcom/mibot/core/shell/SetupStep;", "getUnreadable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SetupSuspect {
    private final SetupStep step;
    private final boolean unreadable;

    public static /* synthetic */ SetupSuspect copy$default(SetupSuspect setupSuspect, SetupStep setupStep, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            setupStep = setupSuspect.step;
        }
        if ((i & 2) != 0) {
            z = setupSuspect.unreadable;
        }
        return setupSuspect.copy(setupStep, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SetupStep getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUnreadable() {
        return this.unreadable;
    }

    public final SetupSuspect copy(SetupStep step, boolean unreadable) {
        Intrinsics.checkNotNullParameter(step, "step");
        return new SetupSuspect(step, unreadable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetupSuspect)) {
            return false;
        }
        SetupSuspect setupSuspect = (SetupSuspect) other;
        return this.step == setupSuspect.step && this.unreadable == setupSuspect.unreadable;
    }

    public int hashCode() {
        return (this.step.hashCode() * 31) + Boolean.hashCode(this.unreadable);
    }

    public String toString() {
        return "SetupSuspect(step=" + this.step + ", unreadable=" + this.unreadable + ")";
    }

    public SetupSuspect(SetupStep step, boolean unreadable) {
        Intrinsics.checkNotNullParameter(step, "step");
        this.step = step;
        this.unreadable = unreadable;
    }

    public final SetupStep getStep() {
        return this.step;
    }

    public final boolean getUnreadable() {
        return this.unreadable;
    }
}

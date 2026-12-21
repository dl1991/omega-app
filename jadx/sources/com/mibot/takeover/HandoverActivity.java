package com.mibot.takeover;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandoverActivity.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mibot/takeover/HandoverActivity;", "", "inputCount", "", "stoppedAt", "", "<init>", "(ILjava/lang/String;)V", "getInputCount", "()I", "getStoppedAt", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HandoverActivity {
    public static final int $stable = 0;
    private final int inputCount;
    private final String stoppedAt;

    public static /* synthetic */ HandoverActivity copy$default(HandoverActivity handoverActivity, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = handoverActivity.inputCount;
        }
        if ((i2 & 2) != 0) {
            str = handoverActivity.stoppedAt;
        }
        return handoverActivity.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInputCount() {
        return this.inputCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoppedAt() {
        return this.stoppedAt;
    }

    public final HandoverActivity copy(int inputCount, String stoppedAt) {
        return new HandoverActivity(inputCount, stoppedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandoverActivity)) {
            return false;
        }
        HandoverActivity handoverActivity = (HandoverActivity) other;
        return this.inputCount == handoverActivity.inputCount && Intrinsics.areEqual(this.stoppedAt, handoverActivity.stoppedAt);
    }

    public int hashCode() {
        return (Integer.hashCode(this.inputCount) * 31) + (this.stoppedAt == null ? 0 : this.stoppedAt.hashCode());
    }

    public String toString() {
        return "HandoverActivity(inputCount=" + this.inputCount + ", stoppedAt=" + this.stoppedAt + ")";
    }

    public HandoverActivity(int inputCount, String stoppedAt) {
        this.inputCount = inputCount;
        this.stoppedAt = stoppedAt;
    }

    public final int getInputCount() {
        return this.inputCount;
    }

    public final String getStoppedAt() {
        return this.stoppedAt;
    }
}

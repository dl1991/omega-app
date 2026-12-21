package com.mibot.task;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParallelCapability.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mibot/task/ParallelLimit;", "", "max", "", HelperHandoff.KEY_REASON, "", "<init>", "(ILjava/lang/String;)V", "getMax", "()I", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ParallelLimit {
    public static final int $stable = 0;
    private final int max;
    private final String reason;

    public static /* synthetic */ ParallelLimit copy$default(ParallelLimit parallelLimit, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = parallelLimit.max;
        }
        if ((i2 & 2) != 0) {
            str = parallelLimit.reason;
        }
        return parallelLimit.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final ParallelLimit copy(int max, String reason) {
        return new ParallelLimit(max, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParallelLimit)) {
            return false;
        }
        ParallelLimit parallelLimit = (ParallelLimit) other;
        return this.max == parallelLimit.max && Intrinsics.areEqual(this.reason, parallelLimit.reason);
    }

    public int hashCode() {
        return (Integer.hashCode(this.max) * 31) + (this.reason == null ? 0 : this.reason.hashCode());
    }

    public String toString() {
        return "ParallelLimit(max=" + this.max + ", reason=" + this.reason + ")";
    }

    public ParallelLimit(int max, String reason) {
        this.max = max;
        this.reason = reason;
    }

    public final int getMax() {
        return this.max;
    }

    public final String getReason() {
        return this.reason;
    }
}

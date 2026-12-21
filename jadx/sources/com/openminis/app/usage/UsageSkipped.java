package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/usage/UsageSkipped;", "", "copied", "", "invalid", "noUsage", "<init>", "(III)V", "getCopied", "()I", "getInvalid", "getNoUsage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageSkipped {
    public static final int $stable = 0;
    private final int copied;
    private final int invalid;
    private final int noUsage;

    public UsageSkipped() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ UsageSkipped copy$default(UsageSkipped usageSkipped, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = usageSkipped.copied;
        }
        if ((i4 & 2) != 0) {
            i2 = usageSkipped.invalid;
        }
        if ((i4 & 4) != 0) {
            i3 = usageSkipped.noUsage;
        }
        return usageSkipped.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCopied() {
        return this.copied;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getInvalid() {
        return this.invalid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNoUsage() {
        return this.noUsage;
    }

    public final UsageSkipped copy(int copied, int invalid, int noUsage) {
        return new UsageSkipped(copied, invalid, noUsage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageSkipped)) {
            return false;
        }
        UsageSkipped usageSkipped = (UsageSkipped) other;
        return this.copied == usageSkipped.copied && this.invalid == usageSkipped.invalid && this.noUsage == usageSkipped.noUsage;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.copied) * 31) + Integer.hashCode(this.invalid)) * 31) + Integer.hashCode(this.noUsage);
    }

    public String toString() {
        return "UsageSkipped(copied=" + this.copied + ", invalid=" + this.invalid + ", noUsage=" + this.noUsage + ")";
    }

    public UsageSkipped(int copied, int invalid, int noUsage) {
        this.copied = copied;
        this.invalid = invalid;
        this.noUsage = noUsage;
    }

    public /* synthetic */ UsageSkipped(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public final int getCopied() {
        return this.copied;
    }

    public final int getInvalid() {
        return this.invalid;
    }

    public final int getNoUsage() {
        return this.noUsage;
    }
}

package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootfsExtractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006!"}, d2 = {"Lcom/mibot/core/cap/sandbox/ExtractReport;", "", "files", "", "dirs", "symlinks", "hardlinksCopied", "skipped", "", "", "skippedTotal", "<init>", "(IIIILjava/util/List;I)V", "getFiles", "()I", "getDirs", "getSymlinks", "getHardlinksCopied", "getSkipped", "()Ljava/util/List;", "getSkippedTotal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExtractReport {
    private final int dirs;
    private final int files;
    private final int hardlinksCopied;
    private final List<String> skipped;
    private final int skippedTotal;
    private final int symlinks;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtractReport copy$default(ExtractReport extractReport, int i, int i2, int i3, int i4, List list, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = extractReport.files;
        }
        if ((i6 & 2) != 0) {
            i2 = extractReport.dirs;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = extractReport.symlinks;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = extractReport.hardlinksCopied;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            list = extractReport.skipped;
        }
        List list2 = list;
        if ((i6 & 32) != 0) {
            i5 = extractReport.skippedTotal;
        }
        return extractReport.copy(i, i7, i8, i9, list2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFiles() {
        return this.files;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDirs() {
        return this.dirs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSymlinks() {
        return this.symlinks;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHardlinksCopied() {
        return this.hardlinksCopied;
    }

    public final List<String> component5() {
        return this.skipped;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSkippedTotal() {
        return this.skippedTotal;
    }

    public final ExtractReport copy(int files, int dirs, int symlinks, int hardlinksCopied, List<String> skipped, int skippedTotal) {
        Intrinsics.checkNotNullParameter(skipped, "skipped");
        return new ExtractReport(files, dirs, symlinks, hardlinksCopied, skipped, skippedTotal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtractReport)) {
            return false;
        }
        ExtractReport extractReport = (ExtractReport) other;
        return this.files == extractReport.files && this.dirs == extractReport.dirs && this.symlinks == extractReport.symlinks && this.hardlinksCopied == extractReport.hardlinksCopied && Intrinsics.areEqual(this.skipped, extractReport.skipped) && this.skippedTotal == extractReport.skippedTotal;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.files) * 31) + Integer.hashCode(this.dirs)) * 31) + Integer.hashCode(this.symlinks)) * 31) + Integer.hashCode(this.hardlinksCopied)) * 31) + this.skipped.hashCode()) * 31) + Integer.hashCode(this.skippedTotal);
    }

    public String toString() {
        return "ExtractReport(files=" + this.files + ", dirs=" + this.dirs + ", symlinks=" + this.symlinks + ", hardlinksCopied=" + this.hardlinksCopied + ", skipped=" + this.skipped + ", skippedTotal=" + this.skippedTotal + ")";
    }

    public ExtractReport(int files, int dirs, int symlinks, int hardlinksCopied, List<String> skipped, int skippedTotal) {
        Intrinsics.checkNotNullParameter(skipped, "skipped");
        this.files = files;
        this.dirs = dirs;
        this.symlinks = symlinks;
        this.hardlinksCopied = hardlinksCopied;
        this.skipped = skipped;
        this.skippedTotal = skippedTotal;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ExtractReport(int i, int i2, int i3, int i4, List list, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        int size;
        if ((i6 & 32) == 0) {
            size = i5;
        } else {
            size = list.size();
        }
        this(i, i2, i3, i4, list, size);
    }

    public final int getFiles() {
        return this.files;
    }

    public final int getDirs() {
        return this.dirs;
    }

    public final int getSymlinks() {
        return this.symlinks;
    }

    public final int getHardlinksCopied() {
        return this.hardlinksCopied;
    }

    public final List<String> getSkipped() {
        return this.skipped;
    }

    public final int getSkippedTotal() {
        return this.skippedTotal;
    }
}

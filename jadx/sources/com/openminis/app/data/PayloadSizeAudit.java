package com.openminis.app.data;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PayloadSizeAudit.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/data/PayloadSizeAudit;", "", "<init>", "()V", "SUSPICIOUS_BYTES_PER_TOKEN", "", "MIN_BYTES_TO_AUDIT", "DANGEROUS_WINDOW_FRACTION", "", "audit", "Lcom/openminis/app/data/PayloadSizeAudit$Finding;", "bytes", "estimatedTokens", "contextWindowTokens", "Finding", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayloadSizeAudit {
    public static final int $stable = 0;
    public static final double DANGEROUS_WINDOW_FRACTION = 0.5d;
    public static final PayloadSizeAudit INSTANCE = new PayloadSizeAudit();
    public static final int MIN_BYTES_TO_AUDIT = 32768;
    public static final int SUSPICIOUS_BYTES_PER_TOKEN = 64;

    private PayloadSizeAudit() {
    }

    /* JADX INFO: compiled from: PayloadSizeAudit.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/data/PayloadSizeAudit$Finding;", "", "bytes", "", "estimatedTokens", "bytesPerToken", "suspicious", "", "dangerous", "<init>", "(IIIZZ)V", "getBytes", "()I", "getEstimatedTokens", "getBytesPerToken", "getSuspicious", "()Z", "getDangerous", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Finding {
        public static final int $stable = 0;
        private final int bytes;
        private final int bytesPerToken;
        private final boolean dangerous;
        private final int estimatedTokens;
        private final boolean suspicious;

        public static /* synthetic */ Finding copy$default(Finding finding, int i, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = finding.bytes;
            }
            if ((i4 & 2) != 0) {
                i2 = finding.estimatedTokens;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                i3 = finding.bytesPerToken;
            }
            int i6 = i3;
            if ((i4 & 8) != 0) {
                z = finding.suspicious;
            }
            boolean z3 = z;
            if ((i4 & 16) != 0) {
                z2 = finding.dangerous;
            }
            return finding.copy(i, i5, i6, z3, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEstimatedTokens() {
            return this.estimatedTokens;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBytesPerToken() {
            return this.bytesPerToken;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSuspicious() {
            return this.suspicious;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getDangerous() {
            return this.dangerous;
        }

        public final Finding copy(int bytes, int estimatedTokens, int bytesPerToken, boolean suspicious, boolean dangerous) {
            return new Finding(bytes, estimatedTokens, bytesPerToken, suspicious, dangerous);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Finding)) {
                return false;
            }
            Finding finding = (Finding) other;
            return this.bytes == finding.bytes && this.estimatedTokens == finding.estimatedTokens && this.bytesPerToken == finding.bytesPerToken && this.suspicious == finding.suspicious && this.dangerous == finding.dangerous;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.bytes) * 31) + Integer.hashCode(this.estimatedTokens)) * 31) + Integer.hashCode(this.bytesPerToken)) * 31) + Boolean.hashCode(this.suspicious)) * 31) + Boolean.hashCode(this.dangerous);
        }

        public String toString() {
            return "Finding(bytes=" + this.bytes + ", estimatedTokens=" + this.estimatedTokens + ", bytesPerToken=" + this.bytesPerToken + ", suspicious=" + this.suspicious + ", dangerous=" + this.dangerous + ")";
        }

        public Finding(int bytes, int estimatedTokens, int bytesPerToken, boolean suspicious, boolean dangerous) {
            this.bytes = bytes;
            this.estimatedTokens = estimatedTokens;
            this.bytesPerToken = bytesPerToken;
            this.suspicious = suspicious;
            this.dangerous = dangerous;
        }

        public final int getBytes() {
            return this.bytes;
        }

        public final int getEstimatedTokens() {
            return this.estimatedTokens;
        }

        public final int getBytesPerToken() {
            return this.bytesPerToken;
        }

        public final boolean getSuspicious() {
            return this.suspicious;
        }

        public final boolean getDangerous() {
            return this.dangerous;
        }
    }

    public final Finding audit(int bytes, int estimatedTokens, int contextWindowTokens) {
        if (bytes < 32768) {
            return new Finding(bytes, estimatedTokens, 0, false, false);
        }
        int safeTokens = RangesKt.coerceAtLeast(estimatedTokens, 1);
        int ratio = bytes / safeTokens;
        boolean suspicious = ratio >= 64;
        boolean dangerous = contextWindowTokens > 0 && ((long) bytes) >= ((long) (((double) contextWindowTokens) * 0.5d));
        return new Finding(bytes, estimatedTokens, ratio, suspicious, dangerous);
    }
}

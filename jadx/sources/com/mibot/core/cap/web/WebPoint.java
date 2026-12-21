package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/web/WebPoint;", "", "Ref", "Xy", "Lcom/mibot/core/cap/web/WebPoint$Ref;", "Lcom/mibot/core/cap/web/WebPoint$Xy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebPoint {

    /* JADX INFO: compiled from: WebPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/cap/web/WebPoint$Ref;", "Lcom/mibot/core/cap/web/WebPoint;", "ref", "", "snapshotId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRef", "()Ljava/lang/String;", "getSnapshotId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ref implements WebPoint {
        private final String ref;
        private final String snapshotId;

        public static /* synthetic */ Ref copy$default(Ref ref, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ref.ref;
            }
            if ((i & 2) != 0) {
                str2 = ref.snapshotId;
            }
            return ref.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRef() {
            return this.ref;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSnapshotId() {
            return this.snapshotId;
        }

        public final Ref copy(String ref, String snapshotId) {
            Intrinsics.checkNotNullParameter(ref, "ref");
            Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
            return new Ref(ref, snapshotId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ref)) {
                return false;
            }
            Ref ref = (Ref) other;
            return Intrinsics.areEqual(this.ref, ref.ref) && Intrinsics.areEqual(this.snapshotId, ref.snapshotId);
        }

        public int hashCode() {
            return (this.ref.hashCode() * 31) + this.snapshotId.hashCode();
        }

        public String toString() {
            return "Ref(ref=" + this.ref + ", snapshotId=" + this.snapshotId + ")";
        }

        public Ref(String ref, String snapshotId) {
            Intrinsics.checkNotNullParameter(ref, "ref");
            Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
            this.ref = ref;
            this.snapshotId = snapshotId;
        }

        public final String getRef() {
            return this.ref;
        }

        public final String getSnapshotId() {
            return this.snapshotId;
        }
    }

    /* JADX INFO: compiled from: WebPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/cap/web/WebPoint$Xy;", "Lcom/mibot/core/cap/web/WebPoint;", "x", "", "y", "<init>", "(II)V", "getX", "()I", "getY", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Xy implements WebPoint {
        private final int x;
        private final int y;

        public static /* synthetic */ Xy copy$default(Xy xy, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = xy.x;
            }
            if ((i3 & 2) != 0) {
                i2 = xy.y;
            }
            return xy.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public final Xy copy(int x, int y) {
            return new Xy(x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Xy)) {
                return false;
            }
            Xy xy = (Xy) other;
            return this.x == xy.x && this.y == xy.y;
        }

        public int hashCode() {
            return (Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y);
        }

        public String toString() {
            return "Xy(x=" + this.x + ", y=" + this.y + ")";
        }

        public Xy(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }
    }
}

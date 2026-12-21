package com.openminis.app.ui.chat;

import androidx.compose.ui.geometry.Rect;
import com.google.common.net.HttpHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlankTapGeometry.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/BlankTapGeometry;", "", "<init>", "()V", "TEXT_CLEARANCE_DP", "", "LINE_VERTICAL_CLEARANCE_DP", "INTERACTIVE_CLEARANCE_DP", "decide", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Kind;", "tap", "Landroidx/compose/ui/geometry/Offset;", "lines", "", "Landroidx/compose/ui/geometry/Rect;", "interactive", "density", "selectionActive", "", "longPress", "band", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "decide-7362WCg", "(JLjava/util/List;Ljava/util/List;FZZLcom/openminis/app/ui/chat/BlankTapGeometry$Band;)Lcom/openminis/app/ui/chat/BlankTapGeometry$Kind;", "Kind", "Band", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlankTapGeometry {
    public static final int $stable = 0;
    public static final BlankTapGeometry INSTANCE = new BlankTapGeometry();
    public static final float INTERACTIVE_CLEARANCE_DP = 20.0f;
    public static final float LINE_VERTICAL_CLEARANCE_DP = 8.0f;
    public static final float TEXT_CLEARANCE_DP = 24.0f;

    private BlankTapGeometry() {
    }

    /* JADX INFO: compiled from: BlankTapGeometry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/ui/chat/BlankTapGeometry$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "BLANK", "TEXT", "NEAR_INTERACTIVE", "SUPPRESSED", "OUTSIDE_BAND", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        BLANK,
        TEXT,
        NEAR_INTERACTIVE,
        SUPPRESSED,
        OUTSIDE_BAND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BlankTapGeometry.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "", "<init>", "()V", "contains", "", "y", "", "Anywhere", "None", HttpHeaders.RANGE, "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band$Anywhere;", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band$None;", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band$Range;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Band {
        public static final int $stable = 0;

        public /* synthetic */ Band(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Band() {
        }

        /* JADX INFO: compiled from: BlankTapGeometry.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/BlankTapGeometry$Band$Anywhere;", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Anywhere extends Band {
            public static final int $stable = 0;
            public static final Anywhere INSTANCE = new Anywhere();

            private Anywhere() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: BlankTapGeometry.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/BlankTapGeometry$Band$None;", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class None extends Band {
            public static final int $stable = 0;
            public static final None INSTANCE = new None();

            private None() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: BlankTapGeometry.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/BlankTapGeometry$Band$Range;", "Lcom/openminis/app/ui/chat/BlankTapGeometry$Band;", "top", "", "bottom", "<init>", "(FF)V", "getTop", "()F", "getBottom", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Range extends Band {
            public static final int $stable = 0;
            private final float bottom;
            private final float top;

            public static /* synthetic */ Range copy$default(Range range, float f, float f2, int i, Object obj) {
                if ((i & 1) != 0) {
                    f = range.top;
                }
                if ((i & 2) != 0) {
                    f2 = range.bottom;
                }
                return range.copy(f, f2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final float getTop() {
                return this.top;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getBottom() {
                return this.bottom;
            }

            public final Range copy(float top, float bottom) {
                return new Range(top, bottom);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Range)) {
                    return false;
                }
                Range range = (Range) other;
                return Float.compare(this.top, range.top) == 0 && Float.compare(this.bottom, range.bottom) == 0;
            }

            public int hashCode() {
                return (Float.hashCode(this.top) * 31) + Float.hashCode(this.bottom);
            }

            public String toString() {
                return "Range(top=" + this.top + ", bottom=" + this.bottom + ")";
            }

            public Range(float top, float bottom) {
                super(null);
                this.top = top;
                this.bottom = bottom;
            }

            public final float getBottom() {
                return this.bottom;
            }

            public final float getTop() {
                return this.top;
            }
        }

        public final boolean contains(float y) {
            if (Intrinsics.areEqual(this, Anywhere.INSTANCE)) {
                return true;
            }
            if (Intrinsics.areEqual(this, None.INSTANCE)) {
                return false;
            }
            if (this instanceof Range) {
                return y >= ((Range) this).getTop() && y <= ((Range) this).getBottom();
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: decide-7362WCg$default, reason: not valid java name */
    public static /* synthetic */ Kind m10306decide7362WCg$default(BlankTapGeometry blankTapGeometry, long j, List list, List list2, float f, boolean z, boolean z2, Band band, int i, Object obj) {
        Band band2;
        if ((i & 64) == 0) {
            band2 = band;
        } else {
            band2 = Band.Anywhere.INSTANCE;
        }
        return blankTapGeometry.m10307decide7362WCg(j, list, list2, f, z, z2, band2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX INFO: renamed from: decide-7362WCg, reason: not valid java name */
    public final Kind m10307decide7362WCg(long tap, List<Rect> lines, List<Rect> interactive, float density, boolean selectionActive, boolean longPress, Band band) {
        boolean inBand;
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(interactive, "interactive");
        Intrinsics.checkNotNullParameter(band, "band");
        if (selectionActive || longPress) {
            return Kind.SUPPRESSED;
        }
        float keepOut = 20.0f * density;
        for (Rect r : interactive) {
            if (r.m4985containsk4lQ0M(tap)) {
                return Kind.TEXT;
            }
        }
        for (Rect r2 : interactive) {
            if (r2.inflate(keepOut).m4985containsk4lQ0M(tap)) {
                return Kind.NEAR_INTERACTIVE;
            }
        }
        float margin = 24.0f * density;
        float reach = 8.0f * density;
        for (Rect line : lines) {
            if (line.getRight() > line.getLeft()) {
                int bits$iv$iv$iv = (int) (tap & 4294967295L);
                if (Float.intBitsToFloat(bits$iv$iv$iv) >= line.getTop() - reach) {
                    int bits$iv$iv$iv2 = (int) (4294967295L & tap);
                    if (Float.intBitsToFloat(bits$iv$iv$iv2) <= line.getBottom() + reach) {
                        inBand = true;
                    } else {
                        inBand = false;
                    }
                } else {
                    inBand = false;
                }
                if (inBand) {
                    int bits$iv$iv$iv3 = (int) (tap >> 32);
                    if (Float.intBitsToFloat(bits$iv$iv$iv3) > line.getLeft() - margin) {
                        int bits$iv$iv$iv4 = (int) (tap >> 32);
                        if (Float.intBitsToFloat(bits$iv$iv$iv4) < line.getRight() + margin) {
                            return Kind.TEXT;
                        }
                    }
                }
            }
        }
        int bits$iv$iv$iv5 = (int) (4294967295L & tap);
        return band.contains(Float.intBitsToFloat(bits$iv$iv$iv5)) ? Kind.BLANK : Kind.OUTSIDE_BAND;
    }
}

package com.openminis.app.service;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OverlayPosition.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0004'()*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tJ>\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0005J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000eJB\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0005J@\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0005J:\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020&H\u0002¨\u0006+"}, d2 = {"Lcom/openminis/app/service/OverlayPosition;", "", "<init>", "()V", "avoidFor", "Lcom/openminis/app/service/OverlayPosition$Avoid;", "orientation", "Lcom/openminis/app/service/OverlayPosition$Orientation;", "left", "", "right", "bottom", "top", "displayed", "Lcom/openminis/app/service/OverlayPosition$Point;", "store", "Lcom/openminis/app/service/OverlayPosition$Store;", "default", "screenW", "screenH", "capsuleW", "capsuleH", "avoid", "dragEnded", "", "point", "restore", "saved", "clamp", "x", "y", "clampAxis", "pos", "screen", "size", "avoidStart", "avoidEnd", "wholeAtStart", "", "Point", ExifInterface.TAG_ORIENTATION, "Avoid", "Store", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayPosition {
    public static final int $stable = 0;
    public static final OverlayPosition INSTANCE = new OverlayPosition();

    /* JADX INFO: compiled from: OverlayPosition.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/openminis/app/service/OverlayPosition$Store;", "", "get", "Lcom/openminis/app/service/OverlayPosition$Point;", "orientation", "Lcom/openminis/app/service/OverlayPosition$Orientation;", "set", "", "point", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Store {
        Point get(Orientation orientation);

        void set(Orientation orientation, Point point);
    }

    private OverlayPosition() {
    }

    /* JADX INFO: compiled from: OverlayPosition.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/service/OverlayPosition$Point;", "", "x", "", "y", "<init>", "(II)V", "getX", "()I", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Point {
        public static final int $stable = 0;
        private final int x;
        private final int y;

        public static /* synthetic */ Point copy$default(Point point, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = point.x;
            }
            if ((i3 & 2) != 0) {
                i2 = point.y;
            }
            return point.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public final Point copy(int x, int y) {
            return new Point(x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return this.x == point.x && this.y == point.y;
        }

        public int hashCode() {
            return (Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y);
        }

        public String toString() {
            return "Point(x=" + this.x + ", y=" + this.y + ")";
        }

        public Point(int x, int y) {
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

    /* JADX INFO: compiled from: OverlayPosition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/service/OverlayPosition$Orientation;", "", "<init>", "(Ljava/lang/String;I)V", "PORTRAIT", "LANDSCAPE", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Orientation {
        PORTRAIT,
        LANDSCAPE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: OverlayPosition.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/service/OverlayPosition$Orientation$Companion;", "", "<init>", "()V", "of", "Lcom/openminis/app/service/OverlayPosition$Orientation;", "screenW", "", "screenH", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Orientation of(int screenW, int screenH) {
                return screenW > screenH ? Orientation.LANDSCAPE : Orientation.PORTRAIT;
            }
        }

        public static EnumEntries<Orientation> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: OverlayPosition.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/service/OverlayPosition$Avoid;", "", "left", "", "right", "bottom", "top", "<init>", "(IIII)V", "getLeft", "()I", "getRight", "getBottom", "getTop", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Avoid {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Avoid NONE = new Avoid(0, 0, 0, 0, 15, null);
        private final int bottom;
        private final int left;
        private final int right;
        private final int top;

        public Avoid() {
            this(0, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ Avoid copy$default(Avoid avoid, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = avoid.left;
            }
            if ((i5 & 2) != 0) {
                i2 = avoid.right;
            }
            if ((i5 & 4) != 0) {
                i3 = avoid.bottom;
            }
            if ((i5 & 8) != 0) {
                i4 = avoid.top;
            }
            return avoid.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        public final Avoid copy(int left, int right, int bottom, int top) {
            return new Avoid(left, right, bottom, top);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Avoid)) {
                return false;
            }
            Avoid avoid = (Avoid) other;
            return this.left == avoid.left && this.right == avoid.right && this.bottom == avoid.bottom && this.top == avoid.top;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.left) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom)) * 31) + Integer.hashCode(this.top);
        }

        public String toString() {
            return "Avoid(left=" + this.left + ", right=" + this.right + ", bottom=" + this.bottom + ", top=" + this.top + ")";
        }

        /* JADX INFO: compiled from: OverlayPosition.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/service/OverlayPosition$Avoid$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "Lcom/openminis/app/service/OverlayPosition$Avoid;", "getNONE", "()Lcom/openminis/app/service/OverlayPosition$Avoid;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Avoid getNONE() {
                return Avoid.NONE;
            }
        }

        public Avoid(int left, int right, int bottom, int top) {
            this.left = left;
            this.right = right;
            this.bottom = bottom;
            this.top = top;
        }

        public /* synthetic */ Avoid(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }
    }

    public static /* synthetic */ Avoid avoidFor$default(OverlayPosition overlayPosition, Orientation orientation, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 16) != 0) {
            i4 = 0;
        }
        return overlayPosition.avoidFor(orientation, i, i2, i3, i4);
    }

    public final Avoid avoidFor(Orientation orientation, int left, int right, int bottom, int top) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (orientation == Orientation.LANDSCAPE) {
            return new Avoid(RangesKt.coerceAtLeast(left, 0), RangesKt.coerceAtLeast(right, 0), RangesKt.coerceAtLeast(bottom, 0), RangesKt.coerceAtLeast(top, 0));
        }
        return new Avoid(0, 0, 0, RangesKt.coerceAtLeast(top, 0), 7, null);
    }

    public final Point displayed(Store store, Point point, int screenW, int screenH, int capsuleW, int capsuleH, Avoid avoid) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(point, "default");
        Intrinsics.checkNotNullParameter(avoid, "avoid");
        return restore(store.get(Orientation.INSTANCE.of(screenW, screenH)), point, screenW, screenH, capsuleW, capsuleH, avoid);
    }

    public final void dragEnded(Store store, int screenW, int screenH, Point point) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(point, "point");
        store.set(Orientation.INSTANCE.of(screenW, screenH), point);
    }

    public static /* synthetic */ Point restore$default(OverlayPosition overlayPosition, Point point, Point point2, int i, int i2, int i3, int i4, Avoid avoid, int i5, Object obj) {
        Avoid none;
        if ((i5 & 64) == 0) {
            none = avoid;
        } else {
            none = Avoid.INSTANCE.getNONE();
        }
        return overlayPosition.restore(point, point2, i, i2, i3, i4, none);
    }

    public final Point restore(Point saved, Point point, int screenW, int screenH, int capsuleW, int capsuleH, Avoid avoid) {
        Intrinsics.checkNotNullParameter(point, "default");
        Intrinsics.checkNotNullParameter(avoid, "avoid");
        Point at = saved == null ? point : saved;
        return (saved == null && Intrinsics.areEqual(avoid, Avoid.INSTANCE.getNONE())) ? point : clamp(at.getX(), at.getY(), screenW, screenH, capsuleW, capsuleH, avoid);
    }

    public final Point clamp(int x, int y, int screenW, int screenH, int capsuleW, int capsuleH, Avoid avoid) {
        Intrinsics.checkNotNullParameter(avoid, "avoid");
        return new Point(clampAxis$default(this, x, screenW, capsuleW, avoid.getLeft(), avoid.getRight(), false, 32, null), clampAxis(y, screenH, capsuleH, avoid.getTop(), avoid.getBottom(), true));
    }

    static /* synthetic */ int clampAxis$default(OverlayPosition overlayPosition, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Object obj) {
        if ((i6 & 32) != 0) {
            z = false;
        }
        return overlayPosition.clampAxis(i, i2, i3, i4, i5, z);
    }

    private final int clampAxis(int pos, int screen, int size, int avoidStart, int avoidEnd, boolean wholeAtStart) {
        int min = (avoidStart > 0 || wholeAtStart) ? RangesKt.coerceAtLeast(avoidStart, 0) : -(size / 2);
        int max = RangesKt.coerceAtLeast(avoidEnd > 0 ? (screen - avoidEnd) - size : screen - (size - (size / 2)), min);
        return RangesKt.coerceIn(pos, min, max);
    }
}

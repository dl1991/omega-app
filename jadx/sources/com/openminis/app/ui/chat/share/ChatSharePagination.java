package com.openminis.app.ui.chat.share;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b0\bJ:\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePagination;", "", "<init>", "()V", "MIN_FILL", "", "MOVE_WHOLE_BELOW", "withoutCutsThrough", "", "breaks", "solid", "Lkotlin/Pair;", "EDGE_SLOP", "place", "Lcom/openminis/app/ui/chat/share/ChatSharePagination$Slice;", "height", "pageHeight", "gap", "cursor", "Lcom/openminis/app/ui/chat/share/ChatSharePagination$Cursor;", "Cursor", "Slice", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSharePagination {
    public static final int $stable = 0;
    private static final float EDGE_SLOP = 0.5f;
    public static final ChatSharePagination INSTANCE = new ChatSharePagination();
    public static final float MIN_FILL = 0.5f;
    public static final float MOVE_WHOLE_BELOW = 0.3f;

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePagination$Cursor;", "", "page", "", "y", "", "<init>", "(IF)V", "getPage", "()I", "setPage", "(I)V", "getY", "()F", "setY", "(F)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cursor {
        public static final int $stable = 8;
        private int page;
        private float y;

        public Cursor() {
            this(0, 0.0f, 3, null);
        }

        public static /* synthetic */ Cursor copy$default(Cursor cursor, int i, float f, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = cursor.page;
            }
            if ((i2 & 2) != 0) {
                f = cursor.y;
            }
            return cursor.copy(i, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPage() {
            return this.page;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getY() {
            return this.y;
        }

        public final Cursor copy(int page, float y) {
            return new Cursor(page, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cursor)) {
                return false;
            }
            Cursor cursor = (Cursor) other;
            return this.page == cursor.page && Float.compare(this.y, cursor.y) == 0;
        }

        public int hashCode() {
            return (Integer.hashCode(this.page) * 31) + Float.hashCode(this.y);
        }

        public String toString() {
            return "Cursor(page=" + this.page + ", y=" + this.y + ")";
        }

        public Cursor(int page, float y) {
            this.page = page;
            this.y = y;
        }

        public /* synthetic */ Cursor(int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? 0.0f : f);
        }

        public final int getPage() {
            return this.page;
        }

        public final void setPage(int i) {
            this.page = i;
        }

        public final float getY() {
            return this.y;
        }

        public final void setY(float f) {
            this.y = f;
        }
    }

    private ChatSharePagination() {
    }

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePagination$Slice;", "", "page", "", "unitY", "", "height", "pageY", "<init>", "(IFFF)V", "getPage", "()I", "getUnitY", "()F", "getHeight", "getPageY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Slice {
        public static final int $stable = 0;
        private final float height;
        private final int page;
        private final float pageY;
        private final float unitY;

        public static /* synthetic */ Slice copy$default(Slice slice, int i, float f, float f2, float f3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = slice.page;
            }
            if ((i2 & 2) != 0) {
                f = slice.unitY;
            }
            if ((i2 & 4) != 0) {
                f2 = slice.height;
            }
            if ((i2 & 8) != 0) {
                f3 = slice.pageY;
            }
            return slice.copy(i, f, f2, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPage() {
            return this.page;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getUnitY() {
            return this.unitY;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getPageY() {
            return this.pageY;
        }

        public final Slice copy(int page, float unitY, float height, float pageY) {
            return new Slice(page, unitY, height, pageY);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Slice)) {
                return false;
            }
            Slice slice = (Slice) other;
            return this.page == slice.page && Float.compare(this.unitY, slice.unitY) == 0 && Float.compare(this.height, slice.height) == 0 && Float.compare(this.pageY, slice.pageY) == 0;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.page) * 31) + Float.hashCode(this.unitY)) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.pageY);
        }

        public String toString() {
            return "Slice(page=" + this.page + ", unitY=" + this.unitY + ", height=" + this.height + ", pageY=" + this.pageY + ")";
        }

        public Slice(int page, float unitY, float height, float pageY) {
            this.page = page;
            this.unitY = unitY;
            this.height = height;
            this.pageY = pageY;
        }

        public final int getPage() {
            return this.page;
        }

        public final float getUnitY() {
            return this.unitY;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getPageY() {
            return this.pageY;
        }
    }

    public final List<Float> withoutCutsThrough(List<Float> breaks, List<Pair<Float, Float>> solid) {
        Intrinsics.checkNotNullParameter(breaks, "breaks");
        Intrinsics.checkNotNullParameter(solid, "solid");
        if (solid.isEmpty()) {
            return breaks;
        }
        List<Float> $this$filter$iv = breaks;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            float b = ((Number) element$iv$iv).floatValue();
            List<Pair<Float, Float>> $this$none$iv = solid;
            boolean z = true;
            if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                for (Object element$iv : $this$none$iv) {
                    Pair pair = (Pair) element$iv;
                    float top = ((Number) pair.component1()).floatValue();
                    float bottom = ((Number) pair.component2()).floatValue();
                    if (b > top + 0.5f && b < bottom - 0.5f) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final List<Slice> place(float height, List<Float> breaks, float pageHeight, float gap, Cursor cursor) {
        Object element$iv;
        float it;
        Intrinsics.checkNotNullParameter(breaks, "breaks");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (height <= 0.0f || pageHeight <= 0.0f) {
            return CollectionsKt.emptyList();
        }
        if (cursor.getY() > 0.0f) {
            cursor.setY(cursor.getY() + gap);
            if (cursor.getY() >= pageHeight) {
                cursor.setPage(cursor.getPage() + 1);
                cursor.setY(0.0f);
            }
        }
        if (height <= pageHeight - cursor.getY()) {
            Slice slice = new Slice(cursor.getPage(), 0.0f, height, cursor.getY());
            cursor.setY(cursor.getY() + height);
            return CollectionsKt.listOf(slice);
        }
        if (height <= pageHeight && pageHeight - cursor.getY() < 0.3f * pageHeight) {
            cursor.setPage(cursor.getPage() + 1);
            cursor.setY(height);
            return CollectionsKt.listOf(new Slice(cursor.getPage(), 0.0f, height, 0.0f));
        }
        List<Float> $this$filter$iv = breaks;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            float it2 = ((Number) element$iv$iv).floatValue();
            if (it2 > 0.0f && it2 < height) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List sorted = CollectionsKt.sorted((List) destination$iv$iv);
        List slices = new ArrayList();
        float s = 0.0f;
        while (height - s > 0.5f) {
            float avail = pageHeight - cursor.getY();
            if (height - s <= avail) {
                slices.add(new Slice(cursor.getPage(), s, height - s, cursor.getY()));
                cursor.setY(cursor.getY() + (height - s));
                break;
            }
            ListIterator iterator$iv = sorted.listIterator(sorted.size());
            do {
                if (iterator$iv.hasPrevious()) {
                    element$iv = iterator$iv.previous();
                    it = ((Number) element$iv).floatValue();
                } else {
                    element$iv = null;
                    break;
                }
            } while (!(it > s + (avail * 0.5f) && it <= s + avail));
            Float best = (Float) element$iv;
            if (best == null && cursor.getY() > 0.0f) {
                cursor.setPage(cursor.getPage() + 1);
                cursor.setY(0.0f);
            } else {
                float end = best != null ? best.floatValue() : s + avail;
                slices.add(new Slice(cursor.getPage(), s, end - s, cursor.getY()));
                s = end;
                cursor.setPage(cursor.getPage() + 1);
                cursor.setY(0.0f);
            }
        }
        return slices;
    }
}

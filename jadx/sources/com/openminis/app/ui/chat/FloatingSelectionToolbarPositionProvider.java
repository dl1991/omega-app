package com.openminis.app.ui.chat;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/FloatingSelectionToolbarPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "anchor", "Landroidx/compose/ui/unit/IntRect;", "viewport", "Landroidx/compose/ui/geometry/Rect;", "preferredCenterX", "", "atCursor", "", "<init>", "(Landroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/geometry/Rect;Ljava/lang/Float;Z)V", "Ljava/lang/Float;", "calculatePosition", "Landroidx/compose/ui/unit/IntOffset;", "anchorBounds", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FloatingSelectionToolbarPositionProvider implements PopupPositionProvider {
    private final IntRect anchor;
    private final boolean atCursor;
    private final Float preferredCenterX;
    private final Rect viewport;

    public FloatingSelectionToolbarPositionProvider(IntRect anchor, Rect viewport, Float preferredCenterX, boolean atCursor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.anchor = anchor;
        this.viewport = viewport;
        this.preferredCenterX = preferredCenterX;
        this.atCursor = atCursor;
    }

    public /* synthetic */ FloatingSelectionToolbarPositionProvider(IntRect intRect, Rect rect, Float f, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(intRect, rect, f, (i & 8) != 0 ? false : z);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo386calculatePositionllwVHH4(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Rect rect = this.viewport;
        int viewTop = rect != null ? (int) rect.getTop() : 0;
        Rect rect2 = this.viewport;
        int viewBottom = rect2 != null ? (int) rect2.getBottom() : (int) (windowSize & 4294967295L);
        Rect rect3 = this.viewport;
        int viewLeft = rect3 != null ? (int) rect3.getLeft() : 0;
        Rect rect4 = this.viewport;
        int viewRight = rect4 != null ? (int) rect4.getRight() : (int) (windowSize >> 32);
        int maxY = RangesKt.coerceAtLeast(viewBottom - ((int) (popupContentSize & 4294967295L)), viewTop);
        int maxX = RangesKt.coerceAtLeast(viewRight - ((int) (popupContentSize >> 32)), viewLeft);
        if (!this.atCursor && this.anchor.getLeft() == 0 && this.anchor.getTop() == 0 && this.anchor.getRight() == 0 && this.anchor.getBottom() == 0) {
            int centerX = (viewLeft + viewRight) / 2;
            int x = RangesKt.coerceIn(centerX - (((int) (popupContentSize >> 32)) / 2), viewLeft, maxX);
            int y = RangesKt.coerceIn(viewTop + 12, viewTop, maxY);
            return IntOffset.m8068constructorimpl((((long) y) & 4294967295L) | (((long) x) << 32));
        }
        int gap = this.atCursor ? 8 : 48;
        Float f = this.preferredCenterX;
        int centerX2 = f != null ? (int) f.floatValue() : this.anchor.getLeft() + (this.anchor.getWidth() / 2);
        int $i$f$unpackInt1 = (int) (popupContentSize >> 32);
        int x2 = RangesKt.coerceIn(centerX2 - ($i$f$unpackInt1 / 2), viewLeft, maxX);
        int aboveY = (this.anchor.getTop() - ((int) (popupContentSize & 4294967295L))) - gap;
        int belowY = this.anchor.getBottom() + gap;
        int y2 = (!this.atCursor ? aboveY >= viewTop : ((int) (popupContentSize & 4294967295L)) + belowY > viewBottom) ? belowY : aboveY;
        int y$iv = RangesKt.coerceIn(y2, viewTop, maxY);
        return IntOffset.m8068constructorimpl((((long) y$iv) & 4294967295L) | (((long) x2) << 32));
    }
}

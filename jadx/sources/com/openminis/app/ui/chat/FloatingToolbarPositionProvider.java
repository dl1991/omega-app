package com.openminis.app.ui.chat;

import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MinisMarkdownTextToolbar.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/FloatingToolbarPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "anchor", "Landroidx/compose/ui/unit/IntRect;", "<init>", "(Landroidx/compose/ui/unit/IntRect;)V", "calculatePosition", "Landroidx/compose/ui/unit/IntOffset;", "anchorBounds", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FloatingToolbarPositionProvider implements PopupPositionProvider {
    private final IntRect anchor;

    public FloatingToolbarPositionProvider(IntRect anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.anchor = anchor;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo386calculatePositionllwVHH4(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int centerX = this.anchor.getLeft() + (this.anchor.getWidth() / 2);
        int $i$f$unpackInt1 = (int) (popupContentSize >> 32);
        int x = RangesKt.coerceIn(centerX - (((int) (popupContentSize >> 32)) / 2), 0, RangesKt.coerceAtLeast(((int) (windowSize >> 32)) - $i$f$unpackInt1, 0));
        int aboveY = (this.anchor.getTop() - ((int) (popupContentSize & 4294967295L))) - 8;
        int y = aboveY >= 0 ? aboveY : RangesKt.coerceAtMost(this.anchor.getBottom() + 8, RangesKt.coerceAtLeast(((int) (windowSize & 4294967295L)) - ((int) (popupContentSize & 4294967295L)), 0));
        return IntOffset.m8068constructorimpl((((long) x) << 32) | (((long) y) & 4294967295L));
    }
}

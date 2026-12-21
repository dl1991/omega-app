package com.openminis.app.ui.chat;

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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/HandlePositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "anchorWindow", "Landroidx/compose/ui/geometry/Offset;", "isStart", "", "hitSizePx", "", "<init>", "(JZFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "calculatePosition", "Landroidx/compose/ui/unit/IntOffset;", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "popupContentSize", "calculatePosition-llwVHH4", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class HandlePositionProvider implements PopupPositionProvider {
    private final long anchorWindow;
    private final float hitSizePx;
    private final boolean isStart;

    public /* synthetic */ HandlePositionProvider(long j, boolean z, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, z, f);
    }

    private HandlePositionProvider(long anchorWindow, boolean isStart, float hitSizePx) {
        this.anchorWindow = anchorWindow;
        this.isStart = isStart;
        this.hitSizePx = hitSizePx;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo386calculatePositionllwVHH4(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int halfBox = ((int) (popupContentSize >> 32)) / 2;
        long arg0$iv = this.anchorWindow;
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        int x = (int) (Float.intBitsToFloat(bits$iv$iv$iv) - halfBox);
        long arg0$iv2 = this.anchorWindow;
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        int y = (int) Float.intBitsToFloat(bits$iv$iv$iv2);
        int x$iv = RangesKt.coerceIn(x, 0, RangesKt.coerceAtLeast(((int) (windowSize >> 32)) - ((int) (popupContentSize >> 32)), 0));
        int y$iv = RangesKt.coerceIn(y, 0, RangesKt.coerceAtLeast(((int) (windowSize & 4294967295L)) - ((int) (popupContentSize & 4294967295L)), 0));
        return IntOffset.m8068constructorimpl((((long) x$iv) << 32) | (4294967295L & ((long) y$iv)));
    }
}

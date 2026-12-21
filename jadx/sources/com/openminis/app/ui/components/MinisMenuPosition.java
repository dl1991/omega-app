package com.openminis.app.ui.components;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MinisMenu.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\"R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007¨\u0006#"}, d2 = {"Lcom/openminis/app/ui/components/MinisMenuPosition;", "", "<init>", "()V", "HORIZONTAL_MARGIN", "Landroidx/compose/ui/unit/Dp;", "getHORIZONTAL_MARGIN-D9Ej5fM", "()F", "F", "VERTICAL_MARGIN", "getVERTICAL_MARGIN-D9Ej5fM", "MAX_POPUP_SHADOW_ELEVATION", "getMAX_POPUP_SHADOW_ELEVATION-D9Ej5fM", "compute", "Landroidx/compose/ui/unit/IntOffset;", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "windowSize", "Landroidx/compose/ui/unit/IntSize;", "popupSize", "alignEnd", "", "offsetX", "", "offsetY", "marginX", "marginY", "compute-vQeHgkA", "(Landroidx/compose/ui/unit/IntRect;JJZIIII)J", "clampOrCenter", "value", "size", "window", "margin", "clampOrCenter$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisMenuPosition {
    public static final int $stable = 0;
    public static final MinisMenuPosition INSTANCE = new MinisMenuPosition();
    private static final float HORIZONTAL_MARGIN = Dp.m7946constructorimpl(8);
    private static final float VERTICAL_MARGIN = Dp.m7946constructorimpl(8);
    private static final float MAX_POPUP_SHADOW_ELEVATION = Dp.m7946constructorimpl(8);

    private MinisMenuPosition() {
    }

    /* JADX INFO: renamed from: getHORIZONTAL_MARGIN-D9Ej5fM, reason: not valid java name */
    public final float m11120getHORIZONTAL_MARGIND9Ej5fM() {
        return HORIZONTAL_MARGIN;
    }

    /* JADX INFO: renamed from: getVERTICAL_MARGIN-D9Ej5fM, reason: not valid java name */
    public final float m11122getVERTICAL_MARGIND9Ej5fM() {
        return VERTICAL_MARGIN;
    }

    /* JADX INFO: renamed from: getMAX_POPUP_SHADOW_ELEVATION-D9Ej5fM, reason: not valid java name */
    public final float m11121getMAX_POPUP_SHADOW_ELEVATIOND9Ej5fM() {
        return MAX_POPUP_SHADOW_ELEVATION;
    }

    /* JADX INFO: renamed from: compute-vQeHgkA, reason: not valid java name */
    public final long m11119computevQeHgkA(IntRect anchorBounds, long windowSize, long popupSize, boolean alignEnd, int offsetX, int offsetY, int marginX, int marginY) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        int rawX = (alignEnd ? anchorBounds.getRight() - ((int) (popupSize >> 32)) : anchorBounds.getLeft()) + offsetX;
        int x = clampOrCenter$app_githubDebug(rawX, (int) (popupSize >> 32), (int) (windowSize >> 32), marginX);
        int belowY = anchorBounds.getBottom() + offsetY;
        int aboveY = (anchorBounds.getTop() - ((int) (popupSize & 4294967295L))) - offsetY;
        int $i$f$unpackInt2 = (int) (popupSize & 4294967295L);
        boolean fitsBelow = $i$f$unpackInt2 + belowY <= ((int) (windowSize & 4294967295L)) - marginY;
        int y = (fitsBelow || aboveY < marginY) ? belowY : aboveY;
        int y$iv = clampOrCenter$app_githubDebug(y, (int) (popupSize & 4294967295L), (int) (windowSize & 4294967295L), marginY);
        return IntOffset.m8068constructorimpl((((long) x) << 32) | (((long) y$iv) & 4294967295L));
    }

    public final int clampOrCenter$app_githubDebug(int value, int size, int window, int margin) {
        int max = (window - margin) - size;
        return max < margin ? (window - size) / 2 : RangesKt.coerceIn(value, margin, max);
    }
}

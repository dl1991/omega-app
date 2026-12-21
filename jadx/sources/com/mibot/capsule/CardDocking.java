package com.mibot.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleDock.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bJ.\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ6\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\bJ\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/capsule/CardDocking;", "", "<init>", "()V", "SHARE", "", "DEFAULT_FRACTION", "maxHeight", "", "screenHeight", "area", "Lcom/mibot/capsule/DockArea;", "room", "y", "fraction", "base", "full", "h", "dragY", "startY", "dy", "release", "topRange", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardDocking {
    public static final int $stable = 0;
    public static final float DEFAULT_FRACTION = 0.5f;
    public static final CardDocking INSTANCE = new CardDocking();
    public static final float SHARE = 0.58f;

    private CardDocking() {
    }

    public final int maxHeight(int screenHeight, DockArea area, int room) {
        Intrinsics.checkNotNullParameter(area, "area");
        return RangesKt.coerceAtLeast(Math.min(MathKt.roundToInt(screenHeight * 0.58f), (area.getBottom() - area.getTop()) - (room * 2)), 0);
    }

    public final int y(float fraction, DockArea base, DockArea area, int full, int h) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(area, "area");
        return CapsuleDocking.INSTANCE.fitY(base.getTop() + MathKt.roundToInt(RangesKt.coerceIn(fraction, 0.0f, 1.0f) * topRange(base, full)), area, h);
    }

    public final int dragY(int startY, float dy, DockArea base, DockArea area, int full, int h) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(area, "area");
        return CapsuleDocking.INSTANCE.fitY(Math.min(MathKt.roundToInt(dy) + startY, base.getTop() + topRange(base, full)), area, h);
    }

    public final float release(int y, DockArea base, int full) {
        Intrinsics.checkNotNullParameter(base, "base");
        int r = topRange(base, full);
        if (r == 0) {
            return 0.0f;
        }
        return RangesKt.coerceIn((y - base.getTop()) / r, 0.0f, 1.0f);
    }

    private final int topRange(DockArea base, int full) {
        return Math.max(0, (base.getBottom() - base.getTop()) - full);
    }
}

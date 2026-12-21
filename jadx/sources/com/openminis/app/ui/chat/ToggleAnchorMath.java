package com.openminis.app.ui.chat;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ToggleAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J&\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u001e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007J\u001e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/ToggleAnchorMath;", "", "<init>", "()V", "keepTopScroll", "", "oldHeight", "", "newHeight", "revealShift", "cardTop", "cardBottom", "visibleTop", "visibleBottom", "ease", "t", "heightAt", MainScreenWatch.KEY_FROM, "to", "lazyIndex", "flatPos", "flatSize", "leading", "leadingCount", "restoreScrollOffset", "offset", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToggleAnchorMath {
    public static final int $stable = 0;
    public static final ToggleAnchorMath INSTANCE = new ToggleAnchorMath();

    private ToggleAnchorMath() {
    }

    public final float keepTopScroll(int oldHeight, int newHeight) {
        return newHeight - oldHeight;
    }

    public final float revealShift(float cardTop, float cardBottom, float visibleTop, float visibleBottom) {
        float overflow = cardBottom - visibleBottom;
        if (overflow <= 0.0f) {
            return 0.0f;
        }
        return RangesKt.coerceAtLeast(Math.min(overflow, cardTop - visibleTop), 0.0f);
    }

    public final float ease(float t) {
        float x = RangesKt.coerceIn(t, 0.0f, 1.0f);
        if (x < 0.5f) {
            return 4 * x * x * x;
        }
        float f = 2;
        float it = ((-2) * x) + f;
        return 1 - (((it * it) * it) / f);
    }

    public final int heightAt(int from, int to, float t) {
        return Math.round((to - from) * ease(t)) + from;
    }

    public final int lazyIndex(int flatPos, int flatSize, int leading) {
        return ((flatSize - 1) - flatPos) + leading;
    }

    public final int leadingCount(int lazyIndex, int flatPos, int flatSize) {
        return lazyIndex - ((flatSize - 1) - flatPos);
    }

    public final int restoreScrollOffset(int offset) {
        return -offset;
    }
}

package com.mibot.cap.phone.display;

import com.mibot.core.cap.phone.PhoneGroupKt;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameMath.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fJ0\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/cap/phone/display/FrameMath;", "", "<init>", "()V", "GRID_W", "", "GRID_H", "CELL_SAMPLES", "CELL_DELTA", "MIN_CELLS", "PAGE_SHARE", "", "BLACK_SAMPLES", "BLACK_LEVEL", "lumaGrid", "", "width", "height", "pixel", "Lkotlin/Function2;", "differs", "", "a", "b", "pageChanged", "isBlack", "luma", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameMath {
    public static final int $stable = 0;
    private static final int BLACK_LEVEL = 8;
    private static final int BLACK_SAMPLES = 24;
    private static final int CELL_DELTA = 16;
    private static final int CELL_SAMPLES = 4;
    public static final int GRID_H = 24;
    public static final int GRID_W = 12;
    public static final FrameMath INSTANCE = new FrameMath();
    private static final int MIN_CELLS = 3;
    private static final double PAGE_SHARE = 0.25d;

    private FrameMath() {
    }

    public final int[] lumaGrid(int width, int height, Function2<? super Integer, ? super Integer, Integer> pixel) {
        Intrinsics.checkNotNullParameter(pixel, "pixel");
        int[] out = new int[288];
        int cw = width / 12;
        int ch = height / 24;
        if (cw == 0 || ch == 0) {
            return out;
        }
        for (int gy = 0; gy < 24; gy++) {
            for (int gx = 0; gx < 12; gx++) {
                long sum = 0;
                for (int sy = 0; sy < 4; sy++) {
                    for (int sx = 0; sx < 4; sx++) {
                        sum += (long) luma(pixel.invoke(Integer.valueOf((gx * cw) + ((sx * cw) / 4)), Integer.valueOf((gy * ch) + ((sy * ch) / 4))).intValue());
                    }
                }
                int sy2 = gy * 12;
                out[sy2 + gx] = (int) (sum / ((long) 16));
            }
        }
        return out;
    }

    public final boolean differs(int[] a, int[] b) {
        int count$iv;
        if (a == null || b == null || a.length != b.length) {
            return false;
        }
        Iterable $this$count$iv = ArraysKt.getIndices(a);
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            Iterator it = $this$count$iv.iterator();
            while (it.hasNext()) {
                int element$iv = ((IntIterator) it).nextInt();
                int it2 = Math.abs(a[element$iv] - b[element$iv]) > 16 ? 1 : 0;
                if (it2 != 0 && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return count$iv >= 3;
    }

    public final boolean pageChanged(int[] a, int[] b) {
        int count$iv;
        if (a == null || b == null || a.length != b.length) {
            return false;
        }
        Iterable $this$count$iv = ArraysKt.getIndices(a);
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            Iterator it = $this$count$iv.iterator();
            while (it.hasNext()) {
                int element$iv = ((IntIterator) it).nextInt();
                int it2 = Math.abs(a[element$iv] - b[element$iv]) > 16 ? 1 : 0;
                if (it2 != 0 && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return ((double) count$iv) >= ((double) a.length) * 0.25d;
    }

    public final boolean isBlack(int width, int height, Function2<? super Integer, ? super Integer, Integer> pixel) {
        Intrinsics.checkNotNullParameter(pixel, "pixel");
        if (width <= 1 || height <= 1) {
            return false;
        }
        int dark = 0;
        for (int gy = 0; gy < 24; gy++) {
            for (int gx = 0; gx < 24; gx++) {
                int p = pixel.invoke(Integer.valueOf(((width - 1) * gx) / 23), Integer.valueOf(((height - 1) * gy) / 23)).intValue();
                if (((p >> 16) & 255) <= 8 && ((p >> 8) & 255) <= 8 && (p & 255) <= 8) {
                    dark++;
                }
            }
        }
        int gy2 = dark * 1000;
        return gy2 >= 576 * 995;
    }

    private final int luma(int p) {
        return (((((p >> 16) & 255) * 3) + (((p >> 8) & 255) * 6)) + (p & 255)) / 10;
    }
}

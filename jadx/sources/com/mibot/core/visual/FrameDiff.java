package com.mibot.core.visual;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FrameGrid.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¨\u0006\f"}, d2 = {"Lcom/mibot/core/visual/FrameDiff;", "", "<init>", "()V", "compare", "Lcom/mibot/core/visual/FrameChange;", "before", "Lcom/mibot/core/visual/FrameGrid;", "after", "roi", "", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameDiff {
    public static final FrameDiff INSTANCE = new FrameDiff();

    private FrameDiff() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FrameChange compare$default(FrameDiff frameDiff, FrameGrid frameGrid, FrameGrid frameGrid2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        return frameDiff.compare(frameGrid, frameGrid2, list);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b3  */
    public final FrameChange compare(FrameGrid before, FrameGrid after, List<Integer> roi) {
        int[] iArr;
        int cols;
        if (before == null || after == null || before.getCols() != after.getCols() || before.getRows() != after.getRows()) {
            return null;
        }
        int cols2 = before.getCols();
        int rows = before.getRows();
        int changed = 0;
        int inRegion = 0;
        int regionChanged = 0;
        if (roi == null) {
            iArr = null;
        } else {
            List<Integer> list = roi.size() == 4 ? roi : null;
            if (list != null) {
                int l = RangesKt.coerceIn((int) ((((double) (list.get(0).intValue() * cols2)) / 1000.0d) - 0.5d), 0, cols2 - 1);
                int t = RangesKt.coerceIn((int) ((((double) (list.get(1).intValue() * rows)) / 1000.0d) - 0.5d), 0, rows - 1);
                int rr = RangesKt.coerceIn((int) ((((double) (list.get(2).intValue() * cols2)) / 1000.0d) + 0.5d), l, cols2 - 1);
                int b = RangesKt.coerceIn((int) ((((double) (list.get(3).intValue() * rows)) / 1000.0d) + 0.5d), t, rows - 1);
                iArr = new int[]{l, t, rr, b};
            } else {
                iArr = null;
            }
        }
        int[] box = iArr;
        int y = 0;
        while (y < rows) {
            int x = 0;
            while (true) {
                cols = cols2;
                if (x < cols) {
                    int i = (y * cols) + x;
                    boolean d = Math.abs(before.getLuma()[i] - after.getLuma()[i]) > 16;
                    if (d) {
                        changed++;
                    }
                    if (box != null) {
                        if (x <= box[2] && box[0] <= x) {
                            if (y <= box[3] && box[1] <= y) {
                                inRegion++;
                                if (d) {
                                    regionChanged++;
                                }
                            }
                        }
                    }
                    x++;
                    cols2 = cols;
                }
            }
            y++;
            cols2 = cols;
        }
        return new FrameChange(((double) changed) / ((double) (cols2 * rows)), box != null ? Double.valueOf(((double) regionChanged) / ((double) RangesKt.coerceAtLeast(inRegion, 1))) : null);
    }
}

package com.mibot.core.visual;

import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameGrid.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/visual/FrameGrid;", "", "cols", "", "rows", "luma", "", "<init>", "(II[I)V", "getCols", "()I", "getRows", "getLuma", "()[I", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameGrid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int SAMPLES = 2;
    private final int cols;
    private final int[] luma;
    private final int rows;

    public FrameGrid(int cols, int rows, int[] luma) {
        Intrinsics.checkNotNullParameter(luma, "luma");
        this.cols = cols;
        this.rows = rows;
        this.luma = luma;
        if (this.luma.length == this.cols * this.rows) {
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final int getCols() {
        return this.cols;
    }

    public final int[] getLuma() {
        return this.luma;
    }

    public final int getRows() {
        return this.rows;
    }

    /* JADX INFO: compiled from: FrameGrid.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bJ\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/visual/FrameGrid$Companion;", "", "<init>", "()V", "SAMPLES", "", "sample", "Lcom/mibot/core/visual/FrameGrid;", "width", "height", "pixel", "Lkotlin/Function2;", "luma", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FrameGrid sample(int width, int height, Function2<? super Integer, ? super Integer, Integer> pixel) {
            Intrinsics.checkNotNullParameter(pixel, "pixel");
            int cw = width / 24;
            int ch = height / 48;
            if (cw != 0 && ch != 0) {
                int[] out = new int[24 * 48];
                for (int gy = 0; gy < 48; gy++) {
                    for (int gx = 0; gx < 24; gx++) {
                        int sum = 0;
                        for (int sy = 0; sy < 2; sy++) {
                            for (int sx = 0; sx < 2; sx++) {
                                sum += luma(pixel.invoke(Integer.valueOf((gx * cw) + ((((sx * 2) + 1) * cw) / 4)), Integer.valueOf((gy * ch) + ((((sy * 2) + 1) * ch) / 4))).intValue());
                            }
                        }
                        int sy2 = gy * 24;
                        out[sy2 + gx] = sum / 4;
                    }
                }
                return new FrameGrid(24, 48, out);
            }
            return null;
        }

        private final int luma(int p) {
            return (((((p >> 16) & 255) * 3) + (((p >> 8) & 255) * 6)) + (p & 255)) / 10;
        }
    }
}

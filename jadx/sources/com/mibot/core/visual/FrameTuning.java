package com.mibot.core.visual;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: FrameTuning.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/visual/FrameTuning;", "", "<init>", "()V", "GRID_COLS", "", "GRID_ROWS", "CELL_DELTA", "FRAME_VISIBLE", "", "REGION_VISIBLE", "FRAME_LARGE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameTuning {
    public static final int CELL_DELTA = 16;
    public static final double FRAME_LARGE = 0.25d;
    public static final double FRAME_VISIBLE = 0.01d;
    public static final int GRID_COLS = 24;
    public static final int GRID_ROWS = 48;
    public static final FrameTuning INSTANCE = new FrameTuning();
    public static final double REGION_VISIBLE = 0.15d;

    private FrameTuning() {
    }
}

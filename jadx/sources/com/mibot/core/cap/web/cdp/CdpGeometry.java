package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/cap/web/cdp/CdpGeometry;", "", "<init>", "()V", "scale", "", "viewWidth", "", "cssViewportWidth", "toCss", "viewPx", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpGeometry {
    public static final CdpGeometry INSTANCE = new CdpGeometry();

    private CdpGeometry() {
    }

    public final double scale(int viewWidth, double cssViewportWidth) {
        if (viewWidth <= 0 || cssViewportWidth <= 0.0d) {
            return 1.0d;
        }
        return ((double) viewWidth) / cssViewportWidth;
    }

    public final double toCss(int viewPx, double scale) {
        return scale > 0.0d ? ((double) viewPx) / scale : viewPx;
    }
}

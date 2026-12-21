package com.openminis.app.service;

import kotlin.Metadata;

/* JADX INFO: compiled from: ToolOverlayController.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u001e\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u001e\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\r"}, d2 = {"Lcom/openminis/app/service/OverlayRingGeometry;", "", "<init>", "()V", "ringBoxPx", "", "logoPx", "gapPx", "", "strokePx", "arcCentreRadiusPx", "arcInnerRadiusPx", "arcOuterRadiusPx", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayRingGeometry {
    public static final int $stable = 0;
    public static final OverlayRingGeometry INSTANCE = new OverlayRingGeometry();

    private OverlayRingGeometry() {
    }

    public final int ringBoxPx(int logoPx, float gapPx, float strokePx) {
        return (((int) Math.ceil(gapPx + strokePx)) * 2) + logoPx;
    }

    public final float arcCentreRadiusPx(int logoPx, float gapPx, float strokePx) {
        return (logoPx / 2.0f) + gapPx + (strokePx / 2.0f);
    }

    public final float arcInnerRadiusPx(int logoPx, float gapPx, float strokePx) {
        return arcCentreRadiusPx(logoPx, gapPx, strokePx) - (strokePx / 2.0f);
    }

    public final float arcOuterRadiusPx(int logoPx, float gapPx, float strokePx) {
        return arcCentreRadiusPx(logoPx, gapPx, strokePx) + (strokePx / 2.0f);
    }
}

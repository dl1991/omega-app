package com.openminis.app.service;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: ToolOverlayController.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J*\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/service/OverlayMargins;", "", "<init>", "()V", "ringToTopDp", "", "capsuleDp", "logoDp", "strokeDp", "startPaddingDp", "ringToStartPx", "startPaddingPx", "", "strokePx", "ringToTopBottomPx", "Lkotlin/Pair;", "capsulePx", "logoPx", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayMargins {
    public static final int $stable = 0;
    public static final OverlayMargins INSTANCE = new OverlayMargins();

    private OverlayMargins() {
    }

    public final float ringToTopDp(float capsuleDp, float logoDp, float strokeDp) {
        return (capsuleDp - ((2 * strokeDp) + logoDp)) / 2.0f;
    }

    public final float startPaddingDp(float capsuleDp, float logoDp, float strokeDp) {
        return ringToTopDp(capsuleDp, logoDp, strokeDp) + strokeDp;
    }

    public final float ringToStartPx(int startPaddingPx, float strokePx) {
        return startPaddingPx - strokePx;
    }

    public final Pair<Float, Float> ringToTopBottomPx(int capsulePx, int logoPx, float strokePx) {
        int top = (capsulePx - logoPx) / 2;
        return TuplesKt.to(Float.valueOf(top - strokePx), Float.valueOf(((capsulePx - logoPx) - top) - strokePx));
    }
}

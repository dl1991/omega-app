package com.openminis.app.ui.chat;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChatComposerWidgets.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/FloatingToolBarMetrics;", "", "<init>", "()V", "BAR_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "getBAR_HEIGHT-D9Ej5fM", "()F", "F", "THUMBNAIL_HEIGHT", "getTHUMBNAIL_HEIGHT-D9Ej5fM", "WRAPPER_BOTTOM_PADDING", "getWRAPPER_BOTTOM_PADDING-D9Ej5fM", "ROW_GAP", "getROW_GAP-D9Ej5fM", "visibleTop", "previewEnabled", "", "visibleTop-u2uoSUM", "(Z)F", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FloatingToolBarMetrics {
    public static final int $stable = 0;
    public static final FloatingToolBarMetrics INSTANCE = new FloatingToolBarMetrics();
    private static final float BAR_HEIGHT = Dp.m7946constructorimpl(38);
    private static final float THUMBNAIL_HEIGHT = Dp.m7946constructorimpl(65);
    private static final float WRAPPER_BOTTOM_PADDING = Dp.m7946constructorimpl(6);
    private static final float ROW_GAP = Dp.m7946constructorimpl(8);

    private FloatingToolBarMetrics() {
    }

    /* JADX INFO: renamed from: getBAR_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m10659getBAR_HEIGHTD9Ej5fM() {
        return BAR_HEIGHT;
    }

    /* JADX INFO: renamed from: getTHUMBNAIL_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m10661getTHUMBNAIL_HEIGHTD9Ej5fM() {
        return THUMBNAIL_HEIGHT;
    }

    /* JADX INFO: renamed from: getWRAPPER_BOTTOM_PADDING-D9Ej5fM, reason: not valid java name */
    public final float m10662getWRAPPER_BOTTOM_PADDINGD9Ej5fM() {
        return WRAPPER_BOTTOM_PADDING;
    }

    /* JADX INFO: renamed from: getROW_GAP-D9Ej5fM, reason: not valid java name */
    public final float m10660getROW_GAPD9Ej5fM() {
        return ROW_GAP;
    }

    /* JADX INFO: renamed from: visibleTop-u2uoSUM, reason: not valid java name */
    public final float m10663visibleTopu2uoSUM(boolean previewEnabled) {
        float arg0$iv = WRAPPER_BOTTOM_PADDING;
        float other$iv = previewEnabled ? THUMBNAIL_HEIGHT : BAR_HEIGHT;
        return Dp.m7946constructorimpl(arg0$iv + other$iv);
    }
}

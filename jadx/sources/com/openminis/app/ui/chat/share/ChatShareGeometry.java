package com.openminis.app.ui.chat.share;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u001e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u001c\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareGeometry;", "", "<init>", "()V", "ROW_PADDING", "", "maxCanvasWidth", "base", "tableWidth", "natural", "contentWidth", "canvasWidth", "tableRowWidths", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareGeometry {
    public static final int $stable = 0;
    public static final ChatShareGeometry INSTANCE = new ChatShareGeometry();
    public static final float ROW_PADDING = 32.0f;

    private ChatShareGeometry() {
    }

    public final float maxCanvasWidth(float base) {
        return Math.max(1000.0f, MathKt.roundToInt(1.4f * base));
    }

    public final float tableWidth(float natural, float contentWidth, float base) {
        return Math.min(Math.max(contentWidth, (float) Math.ceil(2.0f + natural)), maxCanvasWidth(base) - 32.0f);
    }

    public final float canvasWidth(float base, List<Float> tableRowWidths) {
        Intrinsics.checkNotNullParameter(tableRowWidths, "tableRowWidths");
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) tableRowWidths);
        return Math.min(Math.max(base, fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f), maxCanvasWidth(base));
    }
}

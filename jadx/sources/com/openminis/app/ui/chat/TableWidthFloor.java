package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/TableWidthFloor;", "", "<init>", "()V", "viewportPx", "", "getViewportPx", "()I", "setViewportPx", "(I)V", "widths", "", "getWidths", "()[F", "setWidths", "([F)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class TableWidthFloor {
    private int viewportPx = -1;
    private float[] widths;

    public final int getViewportPx() {
        return this.viewportPx;
    }

    public final void setViewportPx(int i) {
        this.viewportPx = i;
    }

    public final float[] getWidths() {
        return this.widths;
    }

    public final void setWidths(float[] fArr) {
        this.widths = fArr;
    }
}

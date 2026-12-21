package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ReadingAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ&\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/ReadingAnchorMath;", "", "<init>", "()V", "offsetAfterViewportResize", "", "offset", "oldHeight", "newHeight", "shouldKeepOnResize", "", "readerAway", "shouldHoldGrowth", "reported", "natural", "isAnchor", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadingAnchorMath {
    public static final int $stable = 0;
    public static final ReadingAnchorMath INSTANCE = new ReadingAnchorMath();

    private ReadingAnchorMath() {
    }

    public final int offsetAfterViewportResize(int offset, int oldHeight, int newHeight) {
        return (oldHeight - newHeight) + offset;
    }

    public final boolean shouldKeepOnResize(int oldHeight, int newHeight, boolean readerAway) {
        return readerAway && oldHeight > 0 && newHeight > 0 && oldHeight != newHeight;
    }

    public final boolean shouldHoldGrowth(int reported, int natural, boolean isAnchor, boolean readerAway) {
        return readerAway && isAnchor && reported >= 0 && natural != reported;
    }
}

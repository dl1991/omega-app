package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatNestedScrollFollow.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005J\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/ChatNestedScrollFollow;", "", "<init>", "()V", "HOLD_MS", "", "isChildUserScroll", "", "sourceIsUserInput", "deltaY", "", "listIsDragged", "childScrollActive", "gestureOpen", "msSinceLastDelta", "followMaySnap", "userScrolledAway", "listScrollInProgress", "scrolledAwayAfterGesture", "nearBottom", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatNestedScrollFollow {
    public static final int $stable = 0;
    public static final long HOLD_MS = 300;
    public static final ChatNestedScrollFollow INSTANCE = new ChatNestedScrollFollow();

    private ChatNestedScrollFollow() {
    }

    public final boolean isChildUserScroll(boolean sourceIsUserInput, float deltaY, boolean listIsDragged) {
        if (sourceIsUserInput) {
            return (((deltaY > 0.0f ? 1 : (deltaY == 0.0f ? 0 : -1)) == 0) || listIsDragged) ? false : true;
        }
        return false;
    }

    public final boolean childScrollActive(boolean gestureOpen, long msSinceLastDelta) {
        if (gestureOpen) {
            return (0L > msSinceLastDelta ? 1 : (0L == msSinceLastDelta ? 0 : -1)) <= 0 && (msSinceLastDelta > 300L ? 1 : (msSinceLastDelta == 300L ? 0 : -1)) < 0;
        }
        return false;
    }

    public final boolean followMaySnap(boolean userScrolledAway, boolean listScrollInProgress, boolean childScrollActive) {
        return (userScrolledAway || listScrollInProgress || childScrollActive) ? false : true;
    }

    public final boolean scrolledAwayAfterGesture(boolean nearBottom) {
        return !nearBottom;
    }
}

package com.openminis.app.ui.chat;

import com.mibot.core.uistate.UiStates;
import kotlin.Metadata;

/* JADX INFO: compiled from: UserAskCard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskQuestionFold;", "", "<init>", "()V", "FOLDED_LINES", "", "isFoldable", "", UiStates.EXPANDED, "hasVisualOverflow", "lineCount", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskQuestionFold {
    public static final int $stable = 0;
    public static final int FOLDED_LINES = 3;
    public static final UserAskQuestionFold INSTANCE = new UserAskQuestionFold();

    private UserAskQuestionFold() {
    }

    public final boolean isFoldable(boolean expanded, boolean hasVisualOverflow, int lineCount) {
        if (expanded) {
            return lineCount > 3;
        }
        return hasVisualOverflow;
    }
}

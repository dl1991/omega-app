package com.openminis.app.ui.chat;

import com.omegabot.ui.OmegaTokens;
import com.openminis.app.agent.userask.UserAskQuestion;
import com.openminis.app.agent.userask.UserAskQuestionType;
import com.openminis.app.agent.userask.UserAskRisk;
import kotlin.Metadata;

/* JADX INFO: compiled from: UserAskCard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTint;", "", "<init>", "()V", "question", "Landroidx/compose/ui/graphics/Color;", "getQuestion-0d7_KjU", "()J", "J", "medium", "getMedium-0d7_KjU", "high", "getHigh-0d7_KjU", "muted", "getMuted-0d7_KjU", "forQuestion", "q", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "forQuestion-vNxB06k", "(Lcom/openminis/app/agent/userask/UserAskQuestion;)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskTint {
    public static final int $stable = 0;
    public static final UserAskTint INSTANCE = new UserAskTint();
    private static final long question = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
    private static final long medium = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
    private static final long high = OmegaTokens.INSTANCE.m9411getBad0d7_KjU();
    private static final long muted = OmegaTokens.INSTANCE.m9414getInk20d7_KjU();

    private UserAskTint() {
    }

    /* JADX INFO: renamed from: getQuestion-0d7_KjU, reason: not valid java name */
    public final long m10962getQuestion0d7_KjU() {
        return question;
    }

    /* JADX INFO: renamed from: getMedium-0d7_KjU, reason: not valid java name */
    public final long m10960getMedium0d7_KjU() {
        return medium;
    }

    /* JADX INFO: renamed from: getHigh-0d7_KjU, reason: not valid java name */
    public final long m10959getHigh0d7_KjU() {
        return high;
    }

    /* JADX INFO: renamed from: getMuted-0d7_KjU, reason: not valid java name */
    public final long m10961getMuted0d7_KjU() {
        return muted;
    }

    /* JADX INFO: renamed from: forQuestion-vNxB06k, reason: not valid java name */
    public final long m10958forQuestionvNxB06k(UserAskQuestion q) {
        if (q == null || q.getType() != UserAskQuestionType.CONFIRM) {
            return question;
        }
        return q.getRisk() == UserAskRisk.HIGH ? high : medium;
    }
}

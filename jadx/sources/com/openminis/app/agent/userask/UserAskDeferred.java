package com.openminis.app.agent.userask;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskRecovery.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskDeferred;", "", "<init>", "()V", "STATUS", "", "NOTE", "LIFETIME_MS", "", "ANSWER_REMINDER", "COMPACTION_WAIT_MS", "toolResult", "questionCount", "", "answerMessage", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "sendsAnswer", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskDeferred {
    public static final int $stable = 0;
    public static final String ANSWER_REMINDER = "<system-reminder>The user's answers to your earlier question card.</system-reminder>";
    public static final long COMPACTION_WAIT_MS = 300000;
    public static final UserAskDeferred INSTANCE = new UserAskDeferred();
    public static final long LIFETIME_MS = 3600000;
    public static final String NOTE = "The card is shown; the answer will arrive as the user's next message. End your turn now.";
    public static final String STATUS = "deferred";

    private UserAskDeferred() {
    }

    public final String toolResult(int questionCount) {
        return CollectionsKt.joinToString$default(RangesKt.until(0, Math.max(questionCount, 1)), ",", "{\"note\":" + JSONObject.quote("The card is shown; the answer will arrive as the user's next message. End your turn now.") + ",\"results\":[", "]}", 0, null, new Function1() { // from class: com.openminis.app.agent.userask.UserAskDeferred$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskDeferred.toolResult$lambda$0(((Integer) obj).intValue());
            }
        }, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toolResult$lambda$0(int it) {
        return "{\"i\":" + it + ",\"status\":\"deferred\"}";
    }

    public final String answerMessage(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection<? extends String>) UserAskRecovery.INSTANCE.answerLines(ask, false), ANSWER_REMINDER), StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    public final boolean sendsAnswer(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        return ask.getDeferred() && ask.getState() == UserAskState.ANSWERED;
    }
}

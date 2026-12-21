package com.openminis.app.ui.chat;

import com.openminis.app.agent.userask.UserAskQuestion;
import com.openminis.app.agent.userask.UserAskResolver;
import com.openminis.app.agent.userask.UserAskResultStatus;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAskCard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J$\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0014\u0010\u000f\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskResolvedText;", "", "<init>", "()V", "topic", "", "questions", "", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "digest", "results", "Lcom/openminis/app/agent/userask/UserAskResolver$Parsed;", "dismissed", "", "leftToMinis", "answeredCount", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskResolvedText {
    public static final int $stable = 0;
    public static final UserAskResolvedText INSTANCE = new UserAskResolvedText();

    /* JADX INFO: compiled from: UserAskCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAskResultStatus.values().length];
            try {
                iArr[UserAskResultStatus.ANSWERED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskResultStatus.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAskResultStatus.DELEGATED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UserAskResultStatus.DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private UserAskResolvedText() {
    }

    public final String topic(List<UserAskQuestion> questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        return questions.size() == 1 ? questions.get(0).getQuestion() : CollectionsKt.joinToString$default(questions, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.UserAskResolvedText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskResolvedText.topic$lambda$1((UserAskQuestion) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public static final CharSequence topic$lambda$1(UserAskQuestion q) {
        Intrinsics.checkNotNullParameter(q, "q");
        String it = q.getHeader();
        if (it == null) {
            it = q.getQuestion();
        } else {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it == null) {
                it = q.getQuestion();
            }
        }
        return it;
    }

    public final String digest(List<UserAskResolver.Parsed> results, boolean dismissed, String leftToMinis) {
        String it;
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(leftToMinis, "leftToMinis");
        if (dismissed) {
            return "";
        }
        List<UserAskResolver.Parsed> $this$mapNotNull$iv = results;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            UserAskResolver.Parsed r = (UserAskResolver.Parsed) element$iv$iv$iv;
            String str = null;
            switch (WhenMappings.$EnumSwitchMapping$0[r.getStatus().ordinal()]) {
                case 1:
                case 2:
                    String it2 = CollectionsKt.joinToString$default(r.getAnswer(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
                    if (it2.length() > 0) {
                        str = it2;
                    }
                    break;
                case 3:
                    if (results.size() > 1) {
                        str = leftToMinis;
                    }
                    break;
                case 4:
                    String note = r.getNote();
                    if (note != null && (it = StringsKt.trim((CharSequence) note).toString()) != null) {
                        if (it.length() > 0) {
                            str = it;
                        }
                    }
                    break;
            }
            if (str != null) {
                destination$iv$iv.add(str);
            }
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
    }

    public final int answeredCount(List<UserAskResolver.Parsed> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        List<UserAskResolver.Parsed> $this$count$iv = results;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            UserAskResolver.Parsed it = (UserAskResolver.Parsed) element$iv;
            if (((it.getStatus() == UserAskResultStatus.TIMEOUT || it.getStatus() == UserAskResultStatus.DISMISSED) ? false : true) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }
}

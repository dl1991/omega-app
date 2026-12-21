package com.openminis.app.ui.chat;

import com.openminis.app.agent.userask.UserAskAnswer;
import com.openminis.app.agent.userask.UserAskOption;
import com.openminis.app.agent.userask.UserAskQuestion;
import com.openminis.app.agent.userask.UserAskQuestionType;
import com.openminis.app.agent.userask.UserAskResolver;
import com.openminis.app.agent.userask.UserAskResultStatus;
import com.openminis.app.agent.userask.UserAskRisk;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAskTile.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ&\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0019J\"\u0010\u001a\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012J$\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u0005J.\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0012\u0012\u0004\u0012\u00020\u00140\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00122\u0006\u0010\u001d\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileModel;", "", "<init>", "()V", "TILE_HEIGHT", "", "TITLE_SIZE", "LINE_SIZE", "flat", "", "s", "cardTitle", "Lcom/openminis/app/ui/chat/UserAskTileTitle;", "q", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "pendingTile", "Lcom/openminis/app/ui/chat/UserAskTileContent;", "questions", "", "current", "", "answer", "Lcom/openminis/app/agent/userask/UserAskAnswer;", "isMuted", "", "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "resolvedTile", "results", "Lcom/openminis/app/agent/userask/UserAskResolver$Parsed;", "capacity", "tileHeight", "titleSize", "lineSize", "fitTile", "Lkotlin/Pair;", "Lcom/openminis/app/ui/chat/UserAskTileLine;", "lines", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskTileModel {
    public static final int $stable = 0;
    public static final UserAskTileModel INSTANCE = new UserAskTileModel();
    public static final float LINE_SIZE = 5.5f;
    public static final float TILE_HEIGHT = 65.0f;
    public static final float TITLE_SIZE = 7.0f;

    /* JADX INFO: compiled from: UserAskTile.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAskResultStatus.values().length];
            try {
                iArr[UserAskResultStatus.DENIED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskResultStatus.TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAskResultStatus.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UserAskResultStatus.UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private UserAskTileModel() {
    }

    private final String flat(String s) {
        return StringsKt.trim((CharSequence) StringsKt.replace$default(s == null ? "" : s, '\n', ' ', false, 4, (Object) null)).toString();
    }

    public final UserAskTileTitle cardTitle(UserAskQuestion q) {
        Intrinsics.checkNotNullParameter(q, "q");
        if (q.getType() == UserAskQuestionType.OPTIONS) {
            return UserAskTileTitle.NEEDS_ANSWER;
        }
        return q.getRisk() == UserAskRisk.HIGH ? UserAskTileTitle.HIGH_RISK : UserAskTileTitle.NEEDS_APPROVAL;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0184  */
    public final UserAskTileContent pendingTile(List<UserAskQuestion> questions, int current, UserAskAnswer answer) {
        String marker;
        String str;
        String str2;
        String it;
        Intrinsics.checkNotNullParameter(questions, "questions");
        UserAskQuestion q = (UserAskQuestion) CollectionsKt.getOrNull(questions, current);
        String str3 = "";
        if (q == null) {
            return new UserAskTileContent(UserAskTileTitle.QUESTION_FOR_YOU, null, "", CollectionsKt.emptyList());
        }
        List lines = new ArrayList();
        String text = flat(q.getQuestion());
        if (text.length() > 0) {
            UserAskTileLine.Kind kind = q.getType() == UserAskQuestionType.CONFIRM ? UserAskTileLine.Kind.Command.INSTANCE : UserAskTileLine.Kind.Question.INSTANCE;
            lines.add(new UserAskTileLine(kind, text, 2));
        }
        if (q.getType() == UserAskQuestionType.CONFIRM) {
            String it2 = flat(q.getImpact());
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                lines.add(new UserAskTileLine(UserAskTileLine.Kind.Impact.INSTANCE, it2, 2));
                str = "";
            } else {
                str = "";
            }
        } else {
            List<Integer> selected = answer != null ? answer.getSelected() : null;
            if (selected == null) {
                selected = CollectionsKt.emptyList();
            }
            Set picked = CollectionsKt.toSet(selected);
            Iterable options = q.getOptions();
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            Iterable $this$forEachIndexed$iv = options;
            int index$iv = 0;
            Iterator it3 = $this$forEachIndexed$iv.iterator();
            while (true) {
                marker = "☑";
                if (!it3.hasNext()) {
                    break;
                }
                Object item$iv = it3.next();
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UserAskOption o = (UserAskOption) item$iv;
                boolean on = picked.contains(Integer.valueOf(index$iv));
                if (!q.getMultiSelect()) {
                    marker = on ? "●" : "○";
                } else if (!on) {
                    marker = "☐";
                }
                lines.add(new UserAskTileLine(new UserAskTileLine.Kind.Option(marker, on), INSTANCE.flat(o.getLabel()), 1));
                index$iv = index$iv2;
                str3 = str3;
            }
            str = str3;
            String it4 = flat(answer != null ? answer.getOtherText() : null);
            if (!(it4.length() > 0)) {
                it4 = null;
            }
            if (it4 != null) {
                List list = lines;
                marker = q.getMultiSelect() ? "☑" : "●";
                list.add(new UserAskTileLine(new UserAskTileLine.Kind.Option(marker, true), it4, 1));
            }
        }
        UserAskTileTitle userAskTileTitleCardTitle = cardTitle(q);
        String header = q.getHeader();
        if (header == null || (it = StringsKt.trim((CharSequence) header).toString()) == null) {
            str2 = null;
        } else {
            if (it.length() > 0) {
                str2 = it;
            } else {
                str2 = null;
            }
        }
        return new UserAskTileContent(userAskTileTitleCardTitle, str2, questions.size() > 1 ? (current + 1) + "/" + questions.size() : str, lines);
    }

    public final boolean isMuted(UserAskResultStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            default:
                return false;
        }
    }

    public final UserAskTileContent resolvedTile(List<UserAskQuestion> questions, List<UserAskResolver.Parsed> results) {
        UserAskResultStatus status;
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(results, "results");
        List lines = new ArrayList();
        List<UserAskQuestion> $this$forEachIndexed$iv = questions;
        int index$iv = 0;
        Iterator it = $this$forEachIndexed$iv.iterator();
        while (true) {
            String given = "";
            if (it.hasNext()) {
                Object item$iv = it.next();
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UserAskQuestion q = (UserAskQuestion) item$iv;
                String strFlat = INSTANCE.flat(q.getQuestion());
                if (strFlat.length() == 0) {
                    strFlat = INSTANCE.flat(q.getHeader());
                }
                String topic = strFlat;
                if (topic.length() > 0) {
                    lines.add(new UserAskTileLine(UserAskTileLine.Kind.Topic.INSTANCE, topic, questions.size() == 1 ? 2 : 1));
                }
                UserAskResolver.Parsed r = (UserAskResolver.Parsed) CollectionsKt.getOrNull(results, index$iv);
                if (r == null || (status = r.getStatus()) == null) {
                    status = UserAskResultStatus.DISMISSED;
                }
                if (status == UserAskResultStatus.ANSWERED || status == UserAskResultStatus.OTHER) {
                    Iterable answer = r != null ? r.getAnswer() : null;
                    if (answer == null) {
                        answer = CollectionsKt.emptyList();
                    }
                    Iterable $this$filter$iv = answer;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it2 = (String) element$iv$iv;
                        if (it2.length() > 0) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    given = CollectionsKt.joinToString$default((List) destination$iv$iv, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
                }
                lines.add(new UserAskTileLine(new UserAskTileLine.Kind.Answer(status, INSTANCE.isMuted(status)), given, 1));
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
            } else {
                return new UserAskTileContent(UserAskTileTitle.QUESTION_FOR_YOU, null, "", lines);
            }
        }
    }

    public static /* synthetic */ int capacity$default(UserAskTileModel userAskTileModel, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 65.0f;
        }
        if ((i & 2) != 0) {
            f2 = 7.0f;
        }
        if ((i & 4) != 0) {
            f3 = 5.5f;
        }
        return userAskTileModel.capacity(f, f2, f3);
    }

    public final int capacity(float tileHeight, float titleSize, float lineSize) {
        float f = 1;
        float usable = ((tileHeight - 4) - 3) - ((titleSize * 1.25f) + f);
        return Math.max(1, (int) (usable / ((1.25f * lineSize) + f)));
    }

    public final Pair<List<UserAskTileLine>, Integer> fitTile(List<UserAskTileLine> lines, int capacity) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        int maxLines = 0;
        for (UserAskTileLine it : lines) {
            maxLines += it.getMaxLines();
        }
        if (maxLines <= capacity) {
            return TuplesKt.to(lines, 0);
        }
        int budget = Math.max(0, capacity - 1);
        List shown = new ArrayList();
        for (UserAskTileLine l : lines) {
            if (budget <= 0) {
                break;
            }
            int take = Math.min(l.getMaxLines(), budget);
            budget -= take;
            shown.add(UserAskTileLine.copy$default(l, null, null, take, 3, null));
        }
        return TuplesKt.to(shown, Integer.valueOf(lines.size() - shown.size()));
    }
}

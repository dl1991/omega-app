package com.openminis.app.agent.userask;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fJ\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012J\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012J>\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\u0010\u001a\u00020\fJ\u0014\u0010\u0019\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0012J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005¨\u0006!"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskResolver;", "", "<init>", "()V", "clip", "", "s", "answered", "Lcom/openminis/app/agent/userask/UserAskResultEntry;", "q", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "index", "", "a", "Lcom/openminis/app/agent/userask/UserAskAnswer;", "timedOut", "timeoutMinutes", "dismissed", "", "questions", "unavailable", "resolveOnTimeout", "answers", "submitted", "", "encode", "entries", "statuses", "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "resultJson", "parseResults", "Lcom/openminis/app/agent/userask/UserAskResolver$Parsed;", "Parsed", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskResolver {
    public static final int $stable = 0;
    public static final UserAskResolver INSTANCE = new UserAskResolver();

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[UserAskConfirmChoice.values().length];
            try {
                iArr[UserAskConfirmChoice.APPROVE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[UserAskQuestionType.values().length];
            try {
                iArr2[UserAskQuestionType.CONFIRM.ordinal()] = 1;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr2[UserAskQuestionType.OPTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private UserAskResolver() {
    }

    private final String clip(String s) {
        String it;
        if (s == null || (it = StringsKt.trim((CharSequence) s).toString()) == null) {
            return null;
        }
        if (!(it.length() > 0)) {
            it = null;
        }
        if (it != null) {
            return StringsKt.take(it, 1000);
        }
        return null;
    }

    public final UserAskResultEntry answered(UserAskQuestion q, int index, UserAskAnswer a) {
        Intrinsics.checkNotNullParameter(q, "q");
        Intrinsics.checkNotNullParameter(a, "a");
        String note = clip(a.getNote());
        switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
            case 1:
                UserAskConfirmChoice confirmChoice = a.getConfirmChoice();
                return (confirmChoice == null ? -1 : WhenMappings.$EnumSwitchMapping$0[confirmChoice.ordinal()]) == 1 ? new UserAskResultEntry(index, UserAskResultStatus.APPROVED, null, null, null, 28, null) : new UserAskResultEntry(index, UserAskResultStatus.DENIED, null, note, null, 20, null);
            case 2:
                if (a.getDelegated()) {
                    return new UserAskResultEntry(index, UserAskResultStatus.DELEGATED, null, note, null, 20, null);
                }
                String other = clip(a.getOtherText());
                Iterable options = q.getOptions();
                if (options == null) {
                    options = CollectionsKt.emptyList();
                }
                Iterable $this$filterIndexed$iv = options;
                Collection destination$iv$iv = new ArrayList();
                int index$iv$iv$iv = 0;
                for (Object item$iv$iv$iv : $this$filterIndexed$iv) {
                    int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                    if (index$iv$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int i = index$iv$iv$iv;
                    if (a.getSelected().contains(Integer.valueOf(i))) {
                        destination$iv$iv.add(item$iv$iv$iv);
                    }
                    index$iv$iv$iv = index$iv$iv$iv2;
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    UserAskOption it = (UserAskOption) item$iv$iv;
                    destination$iv$iv2.add(it.getLabel());
                }
                List labels = (List) destination$iv$iv2;
                if (!q.getMultiSelect() && other != null) {
                    return new UserAskResultEntry(index, UserAskResultStatus.OTHER, CollectionsKt.listOf(other), note, null, 16, null);
                }
                if (labels.isEmpty() && other != null) {
                    return new UserAskResultEntry(index, UserAskResultStatus.OTHER, CollectionsKt.listOf(other), note, null, 16, null);
                }
                List answer = CollectionsKt.plus((Collection) labels, (Iterable) CollectionsKt.listOfNotNull(other));
                return answer.isEmpty() ? new UserAskResultEntry(index, UserAskResultStatus.DELEGATED, null, note, null, 20, null) : new UserAskResultEntry(index, UserAskResultStatus.ANSWERED, answer, note, null, 16, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final UserAskResultEntry timedOut(UserAskQuestion q, int index, int timeoutMinutes) {
        Intrinsics.checkNotNullParameter(q, "q");
        return new UserAskResultEntry(index, UserAskResultStatus.TIMEOUT, null, "No answer within " + timeoutMinutes + " min. Nothing was applied or approved.", q.getTimeoutSuggestion(), 4, null);
    }

    public final List<UserAskResultEntry> dismissed(List<UserAskQuestion> questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        Iterable $this$map$iv = CollectionsKt.getIndices(questions);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(new UserAskResultEntry(item$iv$iv, UserAskResultStatus.DISMISSED, null, null, null, 28, null));
        }
        return (List) destination$iv$iv;
    }

    public final List<UserAskResultEntry> unavailable(List<UserAskQuestion> questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        Iterable $this$map$iv = CollectionsKt.getIndices(questions);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(new UserAskResultEntry(item$iv$iv, UserAskResultStatus.UNAVAILABLE, null, null, null, 28, null));
        }
        return (List) destination$iv$iv;
    }

    public final List<UserAskResultEntry> resolveOnTimeout(List<UserAskQuestion> questions, List<UserAskAnswer> answers, Set<Integer> submitted, int timeoutMinutes) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(submitted, "submitted");
        List<UserAskQuestion> $this$mapIndexed$iv = questions;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserAskQuestion q = (UserAskQuestion) item$iv$iv;
            boolean z = false;
            if (index$iv$iv >= 0 && index$iv$iv < answers.size()) {
                z = true;
            }
            UserAskAnswer a = z ? answers.get(index$iv$iv) : new UserAskAnswer(null, null, null, false, null, 31, null);
            destination$iv$iv.add((submitted.contains(Integer.valueOf(index$iv$iv)) && a.isComplete(q)) ? INSTANCE.answered(q, index$iv$iv, a) : INSTANCE.timedOut(q, index$iv$iv, timeoutMinutes));
            index$iv$iv = index$iv$iv2;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence encode$lambda$7(UserAskResultEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toJson();
    }

    public final String encode(List<UserAskResultEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return CollectionsKt.joinToString$default(entries, ",", "{\"results\":[", "]}", 0, null, new Function1() { // from class: com.openminis.app.agent.userask.UserAskResolver$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskResolver.encode$lambda$7((UserAskResultEntry) obj);
            }
        }, 24, null);
    }

    public final List<UserAskResultStatus> statuses(String resultJson) {
        Iterable $this$map$iv = parseResults(resultJson);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Parsed it = (Parsed) item$iv$iv;
            destination$iv$iv.add(it.getStatus());
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskResolver$Parsed;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "answer", "", "", AppsAfterTask.KEY_NOTE, "<init>", "(Lcom/openminis/app/agent/userask/UserAskResultStatus;Ljava/util/List;Ljava/lang/String;)V", "getStatus", "()Lcom/openminis/app/agent/userask/UserAskResultStatus;", "getAnswer", "()Ljava/util/List;", "getNote", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parsed {
        public static final int $stable = 8;
        private final List<String> answer;
        private final String note;
        private final UserAskResultStatus status;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Parsed copy$default(Parsed parsed, UserAskResultStatus userAskResultStatus, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                userAskResultStatus = parsed.status;
            }
            if ((i & 2) != 0) {
                list = parsed.answer;
            }
            if ((i & 4) != 0) {
                str = parsed.note;
            }
            return parsed.copy(userAskResultStatus, list, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UserAskResultStatus getStatus() {
            return this.status;
        }

        public final List<String> component2() {
            return this.answer;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final Parsed copy(UserAskResultStatus status, List<String> answer, String note) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(answer, "answer");
            return new Parsed(status, answer, note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return this.status == parsed.status && Intrinsics.areEqual(this.answer, parsed.answer) && Intrinsics.areEqual(this.note, parsed.note);
        }

        public int hashCode() {
            return (((this.status.hashCode() * 31) + this.answer.hashCode()) * 31) + (this.note == null ? 0 : this.note.hashCode());
        }

        public String toString() {
            return "Parsed(status=" + this.status + ", answer=" + this.answer + ", note=" + this.note + ")";
        }

        public Parsed(UserAskResultStatus status, List<String> answer, String note) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(answer, "answer");
            this.status = status;
            this.answer = answer;
            this.note = note;
        }

        public final List<String> getAnswer() {
            return this.answer;
        }

        public final String getNote() {
            return this.note;
        }

        public final UserAskResultStatus getStatus() {
            return this.status;
        }
    }

    public final List<Parsed> parseResults(String resultJson) {
        Object objM13175constructorimpl;
        JSONArray arr;
        int $i$f$mapNotNull;
        Iterable $this$mapNotNullTo$iv$iv;
        List answer;
        Parsed parsed;
        try {
            Result.Companion companion = Result.INSTANCE;
            UserAskResolver userAskResolver = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(resultJson == null ? "" : resultJson).optJSONArray("results"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONArray arr2 = (JSONArray) objM13175constructorimpl;
        if (arr2 == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = RangesKt.until(0, arr2.length());
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv;
        Iterator<Integer> it = $this$mapNotNullTo$iv$iv2.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            JSONObject o = arr2.optJSONObject(element$iv$iv$iv);
            if (o == null) {
                arr = arr2;
                $i$f$mapNotNull = $i$f$mapNotNull2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                parsed = null;
            } else {
                arr = arr2;
                UserAskResultStatus s = UserAskResultStatus.INSTANCE.parse(o.optString(NotificationCompat.CATEGORY_STATUS, ""));
                if (s == null) {
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    parsed = null;
                } else {
                    Object a = o.opt("answer");
                    if (a instanceof JSONArray) {
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        Iterable $this$map$iv = RangesKt.until(0, ((JSONArray) a).length());
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        Iterable $this$mapTo$iv$iv = $this$map$iv;
                        Iterator<Integer> it2 = $this$mapTo$iv$iv.iterator();
                        while (it2.hasNext()) {
                            int item$iv$iv = ((IntIterator) it2).nextInt();
                            destination$iv$iv2.add(((JSONArray) a).optString(item$iv$iv));
                            $this$map$iv = $this$map$iv;
                            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                        }
                        answer = (List) destination$iv$iv2;
                    } else {
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                        answer = a instanceof String ? CollectionsKt.listOf(a) : CollectionsKt.emptyList();
                    }
                    String strOptString = o.optString(AppsAfterTask.KEY_NOTE, "");
                    if (strOptString.length() == 0) {
                        strOptString = null;
                    }
                    parsed = new Parsed(s, answer, strOptString);
                }
            }
            if (parsed != null) {
                destination$iv$iv.add(parsed);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            arr2 = arr;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
        }
        return (List) destination$iv$iv;
    }
}

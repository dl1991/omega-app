package com.openminis.app.agent.userask;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskRecovery.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J.\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000eJ\"\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001a0\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007J0\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00072\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001a0\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskRecovery;", "", "<init>", "()V", "MAX_AGE_MS", "", "INTERRUPTED_RESULT", "", "action", "Lcom/openminis/app/agent/userask/UserAskRecoveryAction;", "r", "Lcom/openminis/app/agent/userask/UserAskRecord;", "nowMs", "toolResultInStore", "", "resumesRun", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "purge", "", "records", "plainTextFallback", "answerLines", "", "withStatus", "toolUseOrder", "Lkotlin/Pair;", "assistantPartsJson", "resultRowPartsJson", "resultJson", "toolOrder", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskRecovery {
    public static final int $stable = 0;
    public static final UserAskRecovery INSTANCE = new UserAskRecovery();
    public static final String INTERRUPTED_RESULT = "<system-reminder>The app was closed before this tool finished; it did not run. Run it again if it is still needed.</system-reminder>";
    public static final long MAX_AGE_MS = 604800000;

    private UserAskRecovery() {
    }

    public final UserAskRecoveryAction action(UserAskRecord r, long nowMs, boolean toolResultInStore) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (r.getAsk().getDeferred() && toolResultInStore) {
            if (r.getAsk().getConsumed()) {
                return UserAskRecoveryAction.ALREADY_DELIVERED;
            }
            if (r.getAsk().getState().isTerminal()) {
                return UserAskRecoveryAction.DELIVER_DEFERRED;
            }
            return r.getAsk().isExpired(nowMs) ? UserAskRecoveryAction.TIME_OUT_THEN_DELIVER : UserAskRecoveryAction.AWAIT_USER;
        }
        if (r.getAsk().getConsumed() || toolResultInStore) {
            return UserAskRecoveryAction.ALREADY_DELIVERED;
        }
        if (r.getAsk().getState().isTerminal()) {
            return UserAskRecoveryAction.DELIVER;
        }
        return r.getAsk().isExpired(nowMs) ? UserAskRecoveryAction.TIME_OUT_THEN_DELIVER : UserAskRecoveryAction.AWAIT_USER;
    }

    public final boolean resumesRun(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        return ask.getState() == UserAskState.ANSWERED || ask.getState() == UserAskState.TIMED_OUT;
    }

    public final Map<String, UserAskRecord> purge(Map<String, UserAskRecord> records, long nowMs) {
        Intrinsics.checkNotNullParameter(records, "records");
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, UserAskRecord> entry : records.entrySet()) {
            UserAskRecord it = entry.getValue();
            if (!it.getAsk().getConsumed() && nowMs - it.getAsk().getCreatedAtMs() < 604800000) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        return $this$filterValues$iv;
    }

    public final String plainTextFallback(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf("(Recovered after the app restarted — answers to your earlier user_ask; the original request could not be restored, so please pick up from here.)"), (Iterable) answerLines(ask, true)), StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01f1  */
    public final List<String> answerLines(PendingAsk ask, boolean withStatus) {
        String status;
        List<UserAskResultStatus> list;
        String str;
        Intrinsics.checkNotNullParameter(ask, "ask");
        List<UserAskResultStatus> resultStatuses = ask.getResultStatuses();
        Iterable $this$mapIndexed$iv = ask.getQuestions();
        int $i$f$mapIndexed = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserAskQuestion q = (UserAskQuestion) item$iv$iv;
            UserAskResultStatus userAskResultStatus = (UserAskResultStatus) CollectionsKt.getOrNull(resultStatuses, index$iv$iv);
            if (userAskResultStatus == null || (status = userAskResultStatus.getWire()) == null) {
                status = "unanswered";
            }
            List<UserAskAnswer> answers = ask.getAnswers();
            UserAskAnswer a = index$iv$iv >= 0 && index$iv$iv < answers.size() ? answers.get(index$iv$iv) : new UserAskAnswer(null, null, null, false, null, 31, null);
            List answer = new ArrayList();
            Iterable options = q.getOptions();
            if (options != null) {
                Iterable $this$forEachIndexed$iv = options;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    UserAskOption o = (UserAskOption) item$iv;
                    List<UserAskResultStatus> list2 = resultStatuses;
                    if (a.getSelected().contains(Integer.valueOf(index$iv))) {
                        answer.add(o.getLabel());
                    }
                    index$iv = index$iv2;
                    resultStatuses = list2;
                }
                list = resultStatuses;
            } else {
                list = resultStatuses;
            }
            String it = a.getOtherText();
            if (it != null) {
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it != null) {
                    answer.add(it);
                }
            }
            UserAskConfirmChoice it2 = a.getConfirmChoice();
            if (it2 != null) {
                answer.add(it2.getWire());
            }
            if (!withStatus && a.getDelegated() && answer.isEmpty()) {
                answer.add("you decide");
            }
            String str2 = (index$iv$iv + 1) + ". " + q.getQuestion() + " →";
            if (withStatus) {
                str2 = ((Object) str2) + StringUtils.SPACE + status + (answer.isEmpty() ? "" : ":");
            }
            if (!answer.isEmpty()) {
                str2 = ((Object) str2) + StringUtils.SPACE + CollectionsKt.joinToString$default(answer, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
            }
            String it3 = a.getNote();
            if (it3 == null) {
                str = str2;
            } else {
                if (!(it3.length() > 0)) {
                    it3 = null;
                }
                if (it3 != null) {
                    str = ((Object) str2) + " (note: " + it3 + ")";
                } else {
                    str = str2;
                }
            }
            destination$iv$iv.add(str);
            index$iv$iv = index$iv$iv2;
            $i$f$mapIndexed = $i$f$mapIndexed;
            $this$mapIndexed$iv = $this$mapIndexed$iv;
            resultStatuses = list;
        }
        return (List) destination$iv$iv;
    }

    public final List<Pair<String, String>> toolUseOrder(String assistantPartsJson) {
        Object objM13175constructorimpl;
        JSONArray arr;
        JSONObject v;
        Pair pair;
        try {
            Result.Companion companion = Result.INSTANCE;
            UserAskRecovery userAskRecovery = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(assistantPartsJson == null ? "" : assistantPartsJson));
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
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            JSONObject o = arr2.optJSONObject(element$iv$iv$iv);
            if (o == null) {
                arr = arr2;
                pair = null;
            } else {
                arr = arr2;
                if (Intrinsics.areEqual(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "toolUse") && (v = o.optJSONObject("value")) != null) {
                    String it2 = v.optString("toolUseId");
                    Intrinsics.checkNotNull(it2);
                    if (!(it2.length() > 0)) {
                        it2 = null;
                    }
                    pair = it2 != null ? TuplesKt.to(it2, v.optString(HintConstants.AUTOFILL_HINT_NAME)) : null;
                } else {
                    pair = null;
                }
            }
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            arr2 = arr;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return (List) destination$iv$iv;
    }

    public final String resultRowPartsJson(PendingAsk ask, String resultJson, List<Pair<String, String>> toolOrder) throws JSONException {
        Intrinsics.checkNotNullParameter(ask, "ask");
        Intrinsics.checkNotNullParameter(resultJson, "resultJson");
        Intrinsics.checkNotNullParameter(toolOrder, "toolOrder");
        List<Pair<String, String>> listListOf = toolOrder;
        if (listListOf.isEmpty()) {
            listListOf = CollectionsKt.listOf(TuplesKt.to(ask.getToolCallId(), UserAskPromptText.TOOL_NAME));
        }
        JSONArray arr = new JSONArray();
        for (Pair<String, String> pair : listListOf) {
            String id = pair.component1();
            String name = pair.component2();
            boolean mine = Intrinsics.areEqual(id, ask.getToolCallId());
            String output = mine ? resultJson : INTERRUPTED_RESULT;
            JSONObject jSONObjectPut = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "toolResult");
            JSONObject jSONObjectPut2 = new JSONObject().put("toolUseId", id);
            String str = name;
            if (str.length() == 0) {
                str = mine ? UserAskPromptText.TOOL_NAME : "";
            }
            arr.put(jSONObjectPut.put("value", jSONObjectPut2.put(HintConstants.AUTOFILL_HINT_NAME, str).put("output", output).put("success", mine).put("snapshot", new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("text", CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(output), 30), StringUtils.LF, null, null, 0, null, null, 62, null)))));
        }
        String string = arr.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

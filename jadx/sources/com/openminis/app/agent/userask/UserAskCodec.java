package com.openminis.app.agent.userask;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.uistate.UiStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskRecovery.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0005H\u0002¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskCodec;", "", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "a", "Lcom/openminis/app/agent/userask/PendingAsk;", "fromJson", "o", "optStringOrNull", "", "k", "questionJson", "q", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "questionFrom", "answerJson", "Lcom/openminis/app/agent/userask/UserAskAnswer;", "answerFrom", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskCodec {
    public static final int $stable = 0;
    public static final UserAskCodec INSTANCE = new UserAskCodec();

    private UserAskCodec() {
    }

    public final JSONObject toJson(PendingAsk a) throws JSONException {
        Object wire;
        Object wire2;
        Intrinsics.checkNotNullParameter(a, "a");
        JSONObject jSONObjectPut = new JSONObject().put("requestId", a.getRequestId()).put("sessionId", a.getSessionId()).put("toolCallId", a.getToolCallId());
        Iterable $this$map$iv = a.getQuestions();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UserAskQuestion p0 = (UserAskQuestion) item$iv$iv;
            destination$iv$iv.add(questionJson(p0));
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("questions", new JSONArray(destination$iv$iv));
        Iterable $this$map$iv2 = a.getAnswers();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            UserAskAnswer p1 = (UserAskAnswer) item$iv$iv2;
            destination$iv$iv2.add(answerJson(p1));
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("answers", new JSONArray(destination$iv$iv2)).put("submitted", new JSONArray((Collection) CollectionsKt.sorted(a.getSubmitted()))).put("currentIndex", a.getCurrentIndex()).put("state", a.getState().getWire());
        UserAskAnswerSource source = a.getSource();
        if (source == null || (wire = source.getWire()) == null) {
            wire = JSONObject.NULL;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("source", wire);
        UserAskDismissReason dismissReason = a.getDismissReason();
        if (dismissReason == null || (wire2 = dismissReason.getWire()) == null) {
            wire2 = JSONObject.NULL;
        }
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("dismissReason", wire2).put("createdAtMs", a.getCreatedAtMs());
        Object expiresAtMs = a.getExpiresAtMs();
        if (expiresAtMs == null) {
            expiresAtMs = JSONObject.NULL;
        }
        JSONObject jSONObjectPut6 = jSONObjectPut5.put("expiresAtMs", expiresAtMs).put("timeoutMinutes", a.getTimeoutMinutes());
        Object resultJson = a.getResultJson();
        if (resultJson == null) {
            resultJson = JSONObject.NULL;
        }
        JSONObject jSONObjectPut7 = jSONObjectPut6.put("resultJson", resultJson).put("consumed", a.getConsumed());
        Object sessionTitle = a.getSessionTitle();
        if (sessionTitle == null) {
            sessionTitle = JSONObject.NULL;
        }
        JSONObject jSONObjectPut8 = jSONObjectPut7.put("sessionTitle", sessionTitle);
        Object notifiedIndex = a.getNotifiedIndex();
        if (notifiedIndex == null) {
            notifiedIndex = JSONObject.NULL;
        }
        JSONObject jSONObjectPut9 = jSONObjectPut8.put("notifiedIndex", notifiedIndex).put(UserAskDeferred.STATUS, a.getDeferred());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, "put(...)");
        return jSONObjectPut9;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0110 A[Catch: all -> 0x01db, TryCatch #0 {all -> 0x01db, blocks: (B:3:0x000d, B:4:0x0037, B:6:0x003d, B:8:0x0060, B:10:0x0068, B:14:0x0079, B:18:0x0090, B:20:0x0096, B:23:0x00b1, B:22:0x009d, B:24:0x00b7, B:26:0x00c3, B:27:0x00e3, B:29:0x00e9, B:30:0x0103, B:33:0x0114, B:35:0x0153, B:36:0x0155, B:38:0x017b, B:41:0x0182, B:43:0x018f, B:45:0x01af, B:48:0x01b6, B:50:0x01c3, B:32:0x0110), top: B:60:0x000d }] */
    public final PendingAsk fromJson(JSONObject o) {
        Object objM13175constructorimpl;
        Set setEmptySet;
        UserAskAnswer userAskAnswer;
        JSONObject p0;
        Intrinsics.checkNotNullParameter(o, "o");
        try {
            Result.Companion companion = Result.INSTANCE;
            UserAskCodec $this$fromJson_u24lambda_u247 = this;
            int i = 0;
            JSONArray arr = o.getJSONArray("questions");
            Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it = $this$mapNotNull$iv.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it).nextInt();
                JSONObject jSONObject = arr.getJSONObject(element$iv$iv$iv);
                int i2 = i;
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                UserAskQuestion userAskQuestionQuestionFrom = $this$fromJson_u24lambda_u247.questionFrom(jSONObject);
                if (userAskQuestionQuestionFrom != null) {
                    destination$iv$iv.add(userAskQuestionQuestionFrom);
                }
                i = i2;
            }
            List questions = (List) destination$iv$iv;
            if (questions.isEmpty()) {
                return null;
            }
            JSONArray answersArr = o.optJSONArray("answers");
            int size = questions.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = i3;
                if (answersArr == null || (p0 = answersArr.optJSONObject(i4)) == null || (userAskAnswer = $this$fromJson_u24lambda_u247.answerFrom(p0)) == null) {
                    userAskAnswer = new UserAskAnswer(null, null, null, false, null, 31, null);
                }
                arrayList.add(userAskAnswer);
            }
            ArrayList answers = arrayList;
            JSONArray arr2 = o.optJSONArray("submitted");
            if (arr2 != null) {
                Iterable $this$map$iv = RangesKt.until(0, arr2.length());
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it2 = $this$map$iv.iterator();
                while (it2.hasNext()) {
                    int item$iv$iv = ((IntIterator) it2).nextInt();
                    int it3 = arr2.getInt(item$iv$iv);
                    destination$iv$iv2.add(Integer.valueOf(it3));
                }
                setEmptySet = CollectionsKt.toSet((List) destination$iv$iv2);
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
            } else {
                setEmptySet = SetsKt.emptySet();
            }
            Set submitted = setEmptySet;
            String string = o.getString("requestId");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = o.getString("sessionId");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = o.getString("toolCallId");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            int iCoerceIn = RangesKt.coerceIn(o.optInt("currentIndex", 0), 0, CollectionsKt.getLastIndex(questions));
            UserAskState userAskState = UserAskState.INSTANCE.parse(o.optString("state"));
            if (userAskState == null) {
                userAskState = UserAskState.PENDING;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(new PendingAsk(string, string2, string3, questions, answers, submitted, iCoerceIn, userAskState, UserAskAnswerSource.INSTANCE.parse($this$fromJson_u24lambda_u247.optStringOrNull(o, "source")), UserAskDismissReason.INSTANCE.parse($this$fromJson_u24lambda_u247.optStringOrNull(o, "dismissReason")), o.getLong("createdAtMs"), (o.isNull("expiresAtMs") || !o.has("expiresAtMs")) ? null : Long.valueOf(o.getLong("expiresAtMs")), o.optInt("timeoutMinutes", 5), $this$fromJson_u24lambda_u247.optStringOrNull(o, "resultJson"), o.optBoolean("consumed", false), $this$fromJson_u24lambda_u247.optStringOrNull(o, "sessionTitle"), (o.isNull("notifiedIndex") || !o.has("notifiedIndex")) ? null : Integer.valueOf(o.getInt("notifiedIndex")), o.optBoolean(UserAskDeferred.STATUS, false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (PendingAsk) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final String optStringOrNull(JSONObject $this$optStringOrNull, String k) {
        if (!$this$optStringOrNull.has(k) || $this$optStringOrNull.isNull(k)) {
            return null;
        }
        return $this$optStringOrNull.optString(k);
    }

    private final JSONObject questionJson(UserAskQuestion q) throws JSONException {
        Object jSONArray;
        JSONObject jSONObjectPut = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, q.getType().getWire()).put("question", q.getQuestion());
        Object header = q.getHeader();
        if (header == null) {
            header = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("header", header);
        Iterable options = q.getOptions();
        if (options != null) {
            Iterable $this$map$iv = options;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UserAskOption it = (UserAskOption) item$iv$iv;
                JSONObject jSONObjectPut3 = new JSONObject().put("label", it.getLabel());
                Object description = it.getDescription();
                if (description == null) {
                    description = JSONObject.NULL;
                }
                destination$iv$iv.add(jSONObjectPut3.put("description", description));
            }
            jSONArray = new JSONArray(destination$iv$iv);
        } else {
            jSONArray = JSONObject.NULL;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut2.put("options", jSONArray).put("multiSelect", q.getMultiSelect());
        Object impact = q.getImpact();
        if (impact == null) {
            impact = JSONObject.NULL;
        }
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("impact", impact).put("risk", q.getRisk().getWire());
        Object defaultIndex = q.getDefaultIndex();
        if (defaultIndex == null) {
            defaultIndex = JSONObject.NULL;
        }
        JSONObject jSONObjectPut6 = jSONObjectPut5.put("defaultIndex", defaultIndex);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
        return jSONObjectPut6;
    }

    private final UserAskQuestion questionFrom(JSONObject o) throws JSONException {
        List options;
        UserAskQuestionType type = UserAskQuestionType.INSTANCE.parse(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY));
        if (type == null) {
            return null;
        }
        JSONArray arr = o.optJSONArray("options");
        if (arr != null) {
            int i = 0;
            Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it = $this$mapNotNull$iv.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it).nextInt();
                JSONObject jSONObjectOptJSONObject = arr.optJSONObject(element$iv$iv$iv);
                if (jSONObjectOptJSONObject != null) {
                    destination$iv$iv.add(jSONObjectOptJSONObject);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JSONObject it2 = (JSONObject) item$iv$iv;
                Iterable $this$map$iv2 = $this$map$iv;
                String string = it2.getString("label");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                destination$iv$iv2.add(new UserAskOption(string, INSTANCE.optStringOrNull(it2, "description")));
                $this$map$iv = $this$map$iv2;
                arr = arr;
                i = i;
            }
            options = (List) destination$iv$iv2;
        } else {
            options = null;
        }
        String string2 = o.getString("question");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strOptStringOrNull = optStringOrNull(o, "header");
        boolean zOptBoolean = o.optBoolean("multiSelect", false);
        String strOptStringOrNull2 = optStringOrNull(o, "impact");
        UserAskRisk userAskRisk = UserAskRisk.INSTANCE.parse(o.optString("risk"));
        if (userAskRisk == null) {
            userAskRisk = UserAskRisk.MEDIUM;
        }
        return new UserAskQuestion(type, string2, strOptStringOrNull, options, zOptBoolean, strOptStringOrNull2, userAskRisk, (type == UserAskQuestionType.OPTIONS && o.has("defaultIndex") && !o.isNull("defaultIndex")) ? Integer.valueOf(o.optInt("defaultIndex")) : null);
    }

    private final JSONObject answerJson(UserAskAnswer a) throws JSONException {
        Object wire;
        JSONObject jSONObjectPut = new JSONObject().put(UiStates.SELECTED, new JSONArray((Collection) a.getSelected()));
        Object otherText = a.getOtherText();
        if (otherText == null) {
            otherText = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("otherText", otherText);
        Object note = a.getNote();
        if (note == null) {
            note = JSONObject.NULL;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put(AppsAfterTask.KEY_NOTE, note).put("delegated", a.getDelegated());
        UserAskConfirmChoice confirmChoice = a.getConfirmChoice();
        if (confirmChoice == null || (wire = confirmChoice.getWire()) == null) {
            wire = JSONObject.NULL;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("confirmChoice", wire);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
        return jSONObjectPut4;
    }

    private final UserAskAnswer answerFrom(JSONObject o) throws JSONException {
        List listEmptyList;
        JSONArray arr = o.optJSONArray(UiStates.SELECTED);
        if (arr != null) {
            Iterable $this$map$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                int it2 = arr.getInt(item$iv$iv);
                destination$iv$iv.add(Integer.valueOf(it2));
            }
            listEmptyList = (List) destination$iv$iv;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new UserAskAnswer(listEmptyList, optStringOrNull(o, "otherText"), optStringOrNull(o, AppsAfterTask.KEY_NOTE), o.optBoolean("delegated", false), UserAskConfirmChoice.INSTANCE.parse(optStringOrNull(o, "confirmChoice")));
    }
}

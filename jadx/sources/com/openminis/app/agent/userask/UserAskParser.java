package com.openminis.app.agent.userask;

import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0016J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0016J/\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082\bJ\u0014\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0002J\u0017\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u0012H\u0000¢\u0006\u0002\b%J%\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u000f2\u0006\u0010$\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskParser;", "", "<init>", "()V", "MAX_QUESTIONS", "", "MIN_OPTIONS", "MAX_OPTIONS", "MAX_INPUT_LENGTH", "RECOMMENDED_MARKERS", "", "", "stripRecommended", "s", "parse", "Lkotlin/Result;", "Lcom/openminis/app/agent/userask/UserAskRequest;", "args", "Lorg/json/JSONObject;", "parse-IoAF18A", "(Lorg/json/JSONObject;)Ljava/lang/Object;", "argsJson", "(Ljava/lang/String;)Ljava/lang/Object;", "fail", NotificationCompat.CATEGORY_MESSAGE, "fail-IoAF18A", "decodeArray", "Lorg/json/JSONArray;", "path", "onError", "Lkotlin/Function1;", "", "str", "v", "inferredType", "Lcom/openminis/app/agent/userask/UserAskQuestionType;", "q", "inferredType$app_githubDebug", "parseQuestion", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "i", "parseQuestion-gIAlu-s", "(Lorg/json/JSONObject;I)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskParser {
    public static final int MAX_INPUT_LENGTH = 1000;
    public static final int MAX_OPTIONS = 4;
    public static final int MAX_QUESTIONS = 4;
    public static final int MIN_OPTIONS = 2;
    public static final UserAskParser INSTANCE = new UserAskParser();
    private static final List<String> RECOMMENDED_MARKERS = CollectionsKt.listOf((Object[]) new String[]{"(Recommended)", "(recommended)", "（推荐）", "(推荐)", "Recommended:", "推荐："});
    public static final int $stable = 8;

    private UserAskParser() {
    }

    public final String stripRecommended(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String out = s;
        for (String m : RECOMMENDED_MARKERS) {
            out = StringsKt.replace$default(out, m, "", false, 4, (Object) null);
        }
        return StringsKt.trim((CharSequence) out).toString();
    }

    /* JADX INFO: renamed from: parse-IoAF18A, reason: not valid java name */
    public final Object m9466parseIoAF18A(JSONObject args) {
        JSONArray jSONArray;
        Object objM13175constructorimpl;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(args, "args");
        Object v = args.opt("questions");
        if (v instanceof JSONArray) {
            jSONArray = (JSONArray) v;
        } else if (!(v instanceof String)) {
            jSONArray = null;
        } else {
            String s$iv = (String) v;
            String t$iv = StringsKt.trim((CharSequence) s$iv).toString();
            if (t$iv.length() == 0) {
                jSONArray = null;
            } else {
                try {
                    jSONArray = new JSONArray(t$iv);
                } catch (Exception e$iv) {
                    String message = e$iv.getMessage();
                    return INSTANCE.m9463failIoAF18A("`questions` was sent as a string that is not a valid JSON array (" + (message != null ? StringsKt.take(message, 120) : null) + "). Send `questions` as a JSON array, not as a string.");
                }
            }
        }
        JSONArray raw = jSONArray;
        if (raw == null || raw.length() == 0) {
            return m9463failIoAF18A("`questions` is required: call user_ask again with 1-4 question objects, each with `type` and `question`.");
        }
        if (raw.length() > 4) {
            return m9463failIoAF18A("At most 4 questions per call; you sent " + raw.length() + ". Ask only what changes your next step.");
        }
        List questions = new ArrayList();
        int length = raw.length();
        for (int i = 0; i < length; i++) {
            Object item = raw.opt(i);
            if (item instanceof JSONObject) {
                jSONObject = (JSONObject) item;
            } else if (item instanceof String) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    UserAskParser userAskParser = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(StringsKt.trim((CharSequence) item).toString()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                jSONObject = (JSONObject) objM13175constructorimpl;
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                JSONObject q = jSONObject;
                List list = questions;
                Object objM9464parseQuestiongIAlus = m9464parseQuestiongIAlus(q, i);
                Throwable it = Result.m13178exceptionOrNullimpl(objM9464parseQuestiongIAlus);
                if (it == null) {
                    list.add(objM9464parseQuestiongIAlus);
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m13175constructorimpl(ResultKt.createFailure(it));
                }
            } else {
                return m9463failIoAF18A("questions[" + i + "] must be an object.");
            }
        }
        Result.Companion companion4 = Result.INSTANCE;
        return Result.m13175constructorimpl(new UserAskRequest(questions));
    }

    /* JADX INFO: renamed from: parse-IoAF18A, reason: not valid java name */
    public final Object m9465parseIoAF18A(String argsJson) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            UserAskParser userAskParser = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(argsJson == null ? "" : argsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject obj = (JSONObject) objM13175constructorimpl;
        if (obj == null) {
            return m9463failIoAF18A("`questions` is required: call user_ask again with 1-4 question objects, each with `type` and `question`.");
        }
        return m9466parseIoAF18A(obj);
    }

    /* JADX INFO: renamed from: fail-IoAF18A, reason: not valid java name */
    private final Object m9463failIoAF18A(String msg) {
        Result.Companion companion = Result.INSTANCE;
        return Result.m13175constructorimpl(ResultKt.createFailure(new UserAskParseError(msg)));
    }

    private final JSONArray decodeArray(String s, String path, Function1 onError) {
        String t = StringsKt.trim((CharSequence) s).toString();
        if (t.length() == 0) {
            return null;
        }
        try {
            return new JSONArray(t);
        } catch (Exception e) {
            String message = e.getMessage();
            onError.invoke("`" + path + "` was sent as a string that is not a valid JSON array (" + (message != null ? StringsKt.take(message, 120) : null) + "). Send `" + path + "` as a JSON array, not as a string.");
            throw new KotlinNothingValueException();
        }
    }

    private final String str(Object v) {
        String it;
        String str = v instanceof String ? (String) v : null;
        if (str == null || (it = StringsKt.trim((CharSequence) str).toString()) == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    public final UserAskQuestionType inferredType$app_githubDebug(JSONObject q) {
        Object objM13175constructorimpl;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(q, "q");
        Object v = q.opt("options");
        boolean confirmOnly = true;
        if (v instanceof JSONArray) {
            zBooleanValue = ((JSONArray) v).length() > 0;
        } else if (v instanceof String) {
            try {
                Result.Companion companion = Result.INSTANCE;
                UserAskParser userAskParser = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(new JSONArray(StringsKt.trim((CharSequence) v).toString()).length() > 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            zBooleanValue = ((Boolean) objM13175constructorimpl).booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean hasOptions = zBooleanValue;
        Object d = q.opt("default");
        boolean optionsOnly = hasOptions || !(d == null || Intrinsics.areEqual(d, JSONObject.NULL)) || (q.opt("multi_select") instanceof Boolean);
        if (str(q.opt("impact")) == null && str(q.opt("risk")) == null) {
            confirmOnly = false;
        }
        if (optionsOnly && !confirmOnly) {
            return UserAskQuestionType.OPTIONS;
        }
        if (!confirmOnly || optionsOnly) {
            return null;
        }
        return UserAskQuestionType.CONFIRM;
    }

    private static final Object parseQuestion_gIAlu_s$bad(String msg) {
        Result.Companion companion = Result.INSTANCE;
        return Result.m13175constructorimpl(ResultKt.createFailure(new UserAskParseError(msg)));
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01e4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: parseQuestion-gIAlu-s, reason: not valid java name */
    private final Object m9464parseQuestiongIAlus(JSONObject q, int i) {
        JSONArray jSONArray;
        ArrayList arrayList;
        Integer num;
        Integer intOrNull;
        String str;
        Object obj;
        List list;
        JSONObject jSONObject;
        Object objOpt;
        String str2;
        Object objM13175constructorimpl;
        JSONObject jSONObject2;
        UserAskQuestionType userAskQuestionTypeInferredType$app_githubDebug = UserAskQuestionType.INSTANCE.parse(str(q.opt(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY)));
        if (userAskQuestionTypeInferredType$app_githubDebug == null && (userAskQuestionTypeInferredType$app_githubDebug = inferredType$app_githubDebug(q)) == null) {
            return parseQuestion_gIAlu_s$bad("questions[" + i + "].type must be \"options\" or \"confirm\": options for a decision (or an open-ended question), confirm for approval of one action.");
        }
        UserAskQuestionType userAskQuestionType = userAskQuestionTypeInferredType$app_githubDebug;
        String str3 = str(q.opt("question"));
        if (str3 == null) {
            return parseQuestion_gIAlu_s$bad("questions[" + i + "].question is required.");
        }
        List list2 = null;
        Object objOpt2 = q.opt("options");
        boolean z = false;
        String str4 = null;
        if (objOpt2 instanceof JSONArray) {
            jSONArray = (JSONArray) objOpt2;
        } else if (objOpt2 instanceof String) {
            String str5 = "questions[" + i + "].options";
            String string = StringsKt.trim((CharSequence) objOpt2).toString();
            if (string.length() == 0) {
                jSONArray = null;
            } else {
                try {
                    jSONArray = new JSONArray(string);
                } catch (Exception e) {
                    String message = e.getMessage();
                    return parseQuestion_gIAlu_s$bad("`" + str5 + "` was sent as a string that is not a valid JSON array (" + (message != null ? StringsKt.take(message, 120) : null) + "). Send `" + str5 + "` as a JSON array, not as a string.");
                }
            }
        } else {
            jSONArray = null;
        }
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2 == null || jSONArray2.length() <= 0) {
            arrayList = null;
        } else {
            if (userAskQuestionType != UserAskQuestionType.OPTIONS) {
                return parseQuestion_gIAlu_s$bad("questions[" + i + "] is a confirm: it takes no `options` (the card shows Cancel / Allow). Put the exact action in `question` and the consequence in `impact`.");
            }
            int i2 = 2;
            if (jSONArray2.length() < 2) {
                return parseQuestion_gIAlu_s$bad("questions[" + i + "].options needs at least 2 genuinely different choices. With only one sensible choice, do not ask: take it and state the assumption. For an open question, omit `options`.");
            }
            if (jSONArray2.length() > 4) {
                return parseQuestion_gIAlu_s$bad("questions[" + i + "].options allows at most 4 choices (the UI adds Other and You decide).");
            }
            ArrayList arrayList2 = new ArrayList();
            int length = jSONArray2.length();
            int i3 = 0;
            while (i3 < length) {
                Object objOpt3 = jSONArray2.opt(i3);
                if (objOpt3 instanceof JSONObject) {
                    jSONObject2 = (JSONObject) objOpt3;
                } else {
                    obj = str4;
                }
                if (obj == null) {
                    String str6 = objOpt3 instanceof String ? (String) objOpt3 : str4;
                    if (str6 != null) {
                        obj = jSONObject2;
                        String string2 = StringsKt.trim((CharSequence) str6).toString();
                        if (string2 != null) {
                            list = list2;
                            if (!StringsKt.startsWith$default(string2, "{", z, i2, (Object) str4)) {
                                str2 = str4;
                            }
                            if (str2 != null) {
                                obj = jSONObject2;
                                obj = jSONObject2;
                                str2 = string2;
                                String str7 = str2;
                                UserAskParser userAskParser = INSTANCE;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(str7));
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = str4;
                                }
                                jSONObject = (JSONObject) objM13175constructorimpl;
                            }
                        } else {
                            obj = jSONObject2;
                            obj = jSONObject2;
                            obj = jSONObject2;
                            list = list2;
                        }
                        obj = jSONObject2;
                        obj = jSONObject2;
                        str2 = string2;
                        jSONObject = str4;
                    } else {
                        obj = jSONObject2;
                        obj = jSONObject2;
                        obj = jSONObject2;
                        list = list2;
                        obj = jSONObject2;
                        obj = jSONObject2;
                        str2 = string2;
                        jSONObject = str4;
                    }
                } else {
                    list = list2;
                }
                if (jSONObject != 0) {
                    obj = jSONObject2;
                    jSONObject = obj;
                    objOpt = jSONObject.opt("label");
                } else {
                    obj = jSONObject2;
                    jSONObject = obj;
                    objOpt = str4;
                }
                String str8 = str(objOpt);
                if (str8 == null && (str8 = str(objOpt3)) == null) {
                    return parseQuestion_gIAlu_s$bad("questions[" + i + "].options[" + i3 + "].label is required.");
                }
                arrayList2.add(new UserAskOption(stripRecommended(str8), str(jSONObject != 0 ? jSONObject.opt("description") : null)));
                i3++;
                list2 = list;
                i2 = 2;
                z = false;
                str4 = null;
            }
            arrayList = arrayList2;
        }
        UserAskRisk userAskRisk = UserAskRisk.MEDIUM;
        if (userAskQuestionType == UserAskQuestionType.CONFIRM && (str = str(q.opt("risk"))) != null) {
            UserAskRisk userAskRisk2 = UserAskRisk.INSTANCE.parse(str);
            if (userAskRisk2 == null) {
                return parseQuestion_gIAlu_s$bad("questions[" + i + "].risk must be \"medium\" or \"high\".");
            }
            userAskRisk = userAskRisk2;
        }
        Object objOpt4 = q.opt("default");
        if (userAskQuestionType != UserAskQuestionType.OPTIONS || objOpt4 == null || Intrinsics.areEqual(objOpt4, JSONObject.NULL)) {
            num = null;
        } else {
            if (objOpt4 instanceof Number) {
                intOrNull = Integer.valueOf(((Number) objOpt4).intValue());
            } else {
                String str9 = str(objOpt4);
                intOrNull = str9 != null ? StringsKt.toIntOrNull(str9) : null;
            }
            ArrayList arrayList3 = arrayList;
            if (intOrNull == null || arrayList3 == null || !CollectionsKt.getIndices(arrayList3).contains(intOrNull.intValue())) {
                return parseQuestion_gIAlu_s$bad("questions[" + i + "].default must be the 0-based index of one of its options (or omit it).");
            }
            num = intOrNull;
        }
        Object objOpt5 = q.opt("multi_select");
        Boolean bool = objOpt5 instanceof Boolean ? (Boolean) objOpt5 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Result.Companion companion3 = Result.INSTANCE;
        return Result.m13175constructorimpl(new UserAskQuestion(userAskQuestionType, str3, str(q.opt("header")), arrayList, userAskQuestionType == UserAskQuestionType.OPTIONS && arrayList != null && zBooleanValue, userAskQuestionType == UserAskQuestionType.CONFIRM ? str(q.opt("impact")) : null, userAskRisk, num));
    }
}

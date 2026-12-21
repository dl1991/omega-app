package com.openminis.app.provider.gemini;

import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.provider.thinking.ThinkingRuleResolver;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeminiThinkingRetry.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0007J\r\u0010\u000e\u001a\u00020\fH\u0000¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/provider/gemini/GeminiThinkingRetry;", "", "<init>", "()V", "preferred", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiThinkingFormat;", "key", "instance", "modelId", "remember", "", "format", "clear", "clear$app_githubDebug", "formatFor", "errorBody", "thinkingConfigOf", ChatSearchUnits.BODY, "Lorg/json/JSONObject;", "describe", "config", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiThinkingRetry {
    public static final GeminiThinkingRetry INSTANCE = new GeminiThinkingRetry();
    private static final ConcurrentHashMap<String, ThinkingRuleResolver.GeminiThinkingFormat> preferred = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    private GeminiThinkingRetry() {
    }

    private final String key(String instance, String modelId) {
        return instance + "\u0000" + modelId;
    }

    public final ThinkingRuleResolver.GeminiThinkingFormat preferred(String instance, String modelId) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return preferred.get(key(instance, modelId));
    }

    public final void remember(String instance, String modelId, ThinkingRuleResolver.GeminiThinkingFormat format) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(format, "format");
        preferred.put(key(instance, modelId), format);
    }

    public final void clear$app_githubDebug() {
        preferred.clear();
    }

    public final ThinkingRuleResolver.GeminiThinkingFormat formatFor(String errorBody) {
        Intrinsics.checkNotNullParameter(errorBody, "errorBody");
        String text = errorBody.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) text, (CharSequence) "thinking_level_minimal", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) text, (CharSequence) "minimal is not supported", false, 2, (Object) null)) {
            return ThinkingRuleResolver.GeminiThinkingFormat.LEVEL_NO_MINIMAL;
        }
        if (StringsKt.contains$default((CharSequence) text, (CharSequence) "thinking budget", false, 2, (Object) null) && (StringsKt.contains$default((CharSequence) text, (CharSequence) "not supported", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) text, (CharSequence) "use thinking level", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) text, (CharSequence) "deprecated", false, 2, (Object) null))) {
            return ThinkingRuleResolver.GeminiThinkingFormat.LEVEL;
        }
        if (StringsKt.contains$default((CharSequence) text, (CharSequence) "thinking level", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) text, (CharSequence) "not supported", false, 2, (Object) null)) {
            return ThinkingRuleResolver.GeminiThinkingFormat.BUDGET;
        }
        return null;
    }

    public final String thinkingConfigOf(JSONObject body) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(body, "body");
        JSONObject jSONObjectOptJSONObject2 = body.optJSONObject("generationConfig");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("thinkingConfig")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.toString();
    }

    public final String describe(String config) {
        Object objM13175constructorimpl;
        if (config == null) {
            return VoiceRole.NONE;
        }
        GeminiThinkingRetry geminiThinkingRetry = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(config));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject c = (JSONObject) objM13175constructorimpl;
        if (c == null) {
            return VoiceRole.NONE;
        }
        if (c.has("thinkingLevel")) {
            return "level=" + c.optString("thinkingLevel");
        }
        if (!c.has("thinkingBudget")) {
            return "empty";
        }
        return "budget=" + c.optInt("thinkingBudget");
    }
}

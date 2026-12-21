package com.openminis.app.provider.thinking;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import com.openminis.app.data.db.ProviderThinkingRuleEntity;
import com.openminis.app.data.model.ThinkingLevel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ThinkingRuleCoding.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRuleCoding;", "", "<init>", "()V", "encodeWireFormat", "", "fmt", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "decodeWireFormat", "json", "encodeEcho", "echo", "Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy;", "decodeEcho", "toEntity", "Lcom/openminis/app/data/db/ProviderThinkingRuleEntity;", "rule", "Lcom/openminis/app/provider/thinking/ThinkingRule;", "id", "instanceId", "sortOrder", "", "toRule", "e", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThinkingRuleCoding {
    public static final int $stable = 0;
    public static final ThinkingRuleCoding INSTANCE = new ThinkingRuleCoding();

    private ThinkingRuleCoding() {
    }

    public final String encodeWireFormat(ThinkingWireFormat fmt) throws JSONException {
        if (fmt == null) {
            return null;
        }
        JSONObject o = new JSONObject();
        if (fmt instanceof ThinkingWireFormat.OmitEverything) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "omit_everything");
        } else if (fmt instanceof ThinkingWireFormat.ReasoningEffort) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "reasoning_effort");
            String it = ((ThinkingWireFormat.ReasoningEffort) fmt).getOffValue();
            if (it != null) {
                o.put("offValue", it);
            }
        } else if (fmt instanceof ThinkingWireFormat.ReasoningEffortNested) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "reasoning_effort_nested");
            String it2 = ((ThinkingWireFormat.ReasoningEffortNested) fmt).getOffValue();
            if (it2 != null) {
                o.put("offValue", it2);
            }
        } else if (fmt instanceof ThinkingWireFormat.DeepSeekSibling) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "deepseek_sibling");
        } else if (fmt instanceof ThinkingWireFormat.QwenDual) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "qwen_dual");
        } else if (fmt instanceof ThinkingWireFormat.AnthropicThinking) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "anthropic_thinking");
            o.put("style", ((ThinkingWireFormat.AnthropicThinking) fmt).getStyle().name());
        } else if (fmt instanceof ThinkingWireFormat.GeminiBudget) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "gemini_budget");
            o.put("floor", ((ThinkingWireFormat.GeminiBudget) fmt).getFloor());
            o.put("canDisable", ((ThinkingWireFormat.GeminiBudget) fmt).getCanDisable());
        } else if (fmt instanceof ThinkingWireFormat.GeminiThinkingLevel) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "gemini_thinking_level");
        } else if (fmt instanceof ThinkingWireFormat.BooleanToggle) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "boolean_toggle");
            o.put("path", ((ThinkingWireFormat.BooleanToggle) fmt).getPath());
        } else if (fmt instanceof ThinkingWireFormat.ExtraBodyToggle) {
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "extra_body_toggle");
            o.put("path", ((ThinkingWireFormat.ExtraBodyToggle) fmt).getPath());
        } else {
            if (!(fmt instanceof ThinkingWireFormat.CustomPath)) {
                throw new NoWhenBranchMatchedException();
            }
            o.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "custom_path");
            o.put("path", ((ThinkingWireFormat.CustomPath) fmt).getPath());
            String it3 = ((ThinkingWireFormat.CustomPath) fmt).getOffValue();
            if (it3 != null) {
                o.put("offValue", it3);
            }
            JSONObject vals = new JSONObject();
            for (Map.Entry<ThinkingLevel, String> entry : ((ThinkingWireFormat.CustomPath) fmt).getValues().entrySet()) {
                ThinkingLevel lvl = entry.getKey();
                String v = entry.getValue();
                vals.put(lvl.name(), v);
            }
            o.put("values", vals);
        }
        return o.toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ThinkingWireFormat decodeWireFormat(String json) {
        Object objM13175constructorimpl;
        String str = json;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            JSONObject o = new JSONObject(json);
            String strOptString = o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            if (strOptString == null) {
                return null;
            }
            switch (strOptString.hashCode()) {
                case -1777659853:
                    if (!strOptString.equals("custom_path")) {
                        return null;
                    }
                    Map values = new LinkedHashMap();
                    JSONObject v = o.optJSONObject("values");
                    if (v != null) {
                        Iterator<String> itKeys = v.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String k = itKeys.next();
                            ThinkingLevel.Companion companion = ThinkingLevel.INSTANCE;
                            Intrinsics.checkNotNull(k);
                            ThinkingLevel lvl = companion.parseOrNull(k);
                            if (lvl != null) {
                                values.put(lvl, v.optString(k));
                            }
                        }
                    }
                    String strOptString2 = o.optString("path", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = o.optString("offValue", "");
                    if (strOptString3.length() == 0) {
                        strOptString3 = null;
                    }
                    return new ThinkingWireFormat.CustomPath(strOptString2, values, strOptString3);
                case -1682202905:
                    if (strOptString.equals("deepseek_sibling")) {
                        return ThinkingWireFormat.DeepSeekSibling.INSTANCE;
                    }
                    return null;
                case -1483681973:
                    if (!strOptString.equals("boolean_toggle")) {
                        return null;
                    }
                    String strOptString4 = o.optString("path", "thinking");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    return new ThinkingWireFormat.BooleanToggle(strOptString4);
                case -895703767:
                    if (strOptString.equals("omit_everything")) {
                        return ThinkingWireFormat.OmitEverything.INSTANCE;
                    }
                    return null;
                case -143814355:
                    if (!strOptString.equals("reasoning_effort")) {
                        return null;
                    }
                    String strOptString5 = o.optString("offValue", "");
                    if (strOptString5.length() == 0) {
                        strOptString5 = null;
                    }
                    return new ThinkingWireFormat.ReasoningEffort(strOptString5);
                case 172235647:
                    if (strOptString.equals("gemini_thinking_level")) {
                        return ThinkingWireFormat.GeminiThinkingLevel.INSTANCE;
                    }
                    return null;
                case 291672355:
                    if (!strOptString.equals("anthropic_thinking")) {
                        return null;
                    }
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        ThinkingRuleCoding thinkingRuleCoding = this;
                        String strOptString6 = o.optString("style");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                        objM13175constructorimpl = Result.m13175constructorimpl(AnthropicThinkingStyle.valueOf(strOptString6));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    AnthropicThinkingStyle anthropicThinkingStyle = AnthropicThinkingStyle.ADAPTIVE;
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = anthropicThinkingStyle;
                    }
                    return new ThinkingWireFormat.AnthropicThinking((AnthropicThinkingStyle) objM13175constructorimpl);
                case 928720015:
                    if (strOptString.equals("gemini_budget")) {
                        return new ThinkingWireFormat.GeminiBudget(o.optInt("floor", 128), o.optBoolean("canDisable", true));
                    }
                    return null;
                case 1540702572:
                    if (strOptString.equals("qwen_dual")) {
                        return ThinkingWireFormat.QwenDual.INSTANCE;
                    }
                    return null;
                case 1935875810:
                    if (!strOptString.equals("extra_body_toggle")) {
                        return null;
                    }
                    String strOptString7 = o.optString("path", "thinking.enabled");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    return new ThinkingWireFormat.ExtraBodyToggle(strOptString7);
                case 1943834697:
                    if (!strOptString.equals("reasoning_effort_nested")) {
                        return null;
                    }
                    String strOptString8 = o.optString("offValue", "");
                    if (strOptString8.length() == 0) {
                        strOptString8 = null;
                    }
                    return new ThinkingWireFormat.ReasoningEffortNested(strOptString8);
                default:
                    return null;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public final String encodeEcho(ReasoningEchoPolicy echo) {
        if (echo == null) {
            return null;
        }
        return new JSONObject().put("fieldName", echo.getFieldName()).put("timing", echo.getTiming().name()).toString();
    }

    public final ReasoningEchoPolicy decodeEcho(String json) {
        Object objM13175constructorimpl;
        String str = json;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            JSONObject o = new JSONObject(json);
            String strOptString = o.optString("fieldName", "reasoning_content");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                ThinkingRuleCoding thinkingRuleCoding = this;
                String strOptString2 = o.optString("timing");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(ReasoningEchoPolicy.Timing.valueOf(strOptString2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            ReasoningEchoPolicy.Timing timing = ReasoningEchoPolicy.Timing.EVERY_TURN;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = timing;
            }
            return new ReasoningEchoPolicy(strOptString, (ReasoningEchoPolicy.Timing) objM13175constructorimpl);
        } catch (Exception e) {
            return null;
        }
    }

    public final ProviderThinkingRuleEntity toEntity(ThinkingRule rule, String id, String instanceId, int sortOrder) {
        Pair pair;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        ThinkingRule.Scope s = rule.getScope();
        if (s instanceof ThinkingRule.Scope.AllModels) {
            pair = TuplesKt.to("allModels", null);
        } else {
            if (!(s instanceof ThinkingRule.Scope.ModelPattern)) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to("modelPattern", ((ThinkingRule.Scope.ModelPattern) s).getPattern());
        }
        String kind = (String) pair.component1();
        String pattern = (String) pair.component2();
        return new ProviderThinkingRuleEntity(id, instanceId, rule.getLabel(), kind, pattern, encodeWireFormat(rule.getWireFormat()), encodeEcho(rule.getReasoningEcho()), sortOrder);
    }

    public final ThinkingRule toRule(ProviderThinkingRuleEntity e) {
        ThinkingRule.Scope scope;
        Intrinsics.checkNotNullParameter(e, "e");
        if (Intrinsics.areEqual(e.getScopeKind(), "modelPattern")) {
            String scopePattern = e.getScopePattern();
            if (scopePattern == null) {
                scopePattern = ProxyConfig.MATCH_ALL_SCHEMES;
            }
            scope = new ThinkingRule.Scope.ModelPattern(scopePattern);
        } else {
            scope = ThinkingRule.Scope.AllModels.INSTANCE;
        }
        return new ThinkingRule(ThinkingRule.Kind.CUSTOM, scope, decodeWireFormat(e.getWireFormatJson()), decodeEcho(e.getReasoningEchoJson()), e.getLabel(), null, 32, null);
    }
}

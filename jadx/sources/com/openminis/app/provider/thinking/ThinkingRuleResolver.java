package com.openminis.app.provider.thinking;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.provider.anthropic.AnthropicProvider;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ThinkingRuleResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002=>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005J\u001c\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0006J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0001H\u0002J0\u0010\u001d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u0006J\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0006J\u000e\u0010'\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0006J$\u0010(\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010+J \u0010,\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*2\u0006\u0010-\u001a\u00020\u001aH\u0002J\u0010\u0010.\u001a\u00020\u00162\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010/\u001a\u00020\u00162\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u00100\u001a\u00020\u00162\u0006\u0010)\u001a\u00020*H\u0002J9\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010%\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\u001a2\u0006\u0010)\u001a\u00020*2\u0006\u00103\u001a\u000204¢\u0006\u0002\u00105J\u000e\u00106\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*J\u0016\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006J\u001e\u0010:\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0007J\u001e\u0010<\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0007R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRuleResolver;", "", "<init>", "()V", "customRulesCache", "", "", "", "Lcom/openminis/app/provider/thinking/ThinkingRule;", "setAllCustomRules", "", "byInstance", "setCustomRules", "instanceId", "rules", "customRulesFor", "builtInRules", "ctx", "Lcom/openminis/app/provider/thinking/ThinkingResolveContext;", "apply", "Lcom/openminis/app/provider/thinking/ThinkingResolveTrace;", ChatSearchUnits.BODY, "Lorg/json/JSONObject;", "RESERVED_ROOT_KEYS", "", "setValueAtPath", "", "path", "value", "emit", "Lkotlin/Pair;", "format", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "geminiVersionPattern", "Lkotlin/text/Regex;", "geminiVersion", "Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiVersion;", "modelId", "isGeminiLevelFamily", "geminiAcceptsMinimalLevel", "geminiThinkingConfig", "level", "Lcom/openminis/app/data/model/ThinkingLevel;", "Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiThinkingFormat;", "geminiLevelConfig", "allowMinimal", "gemini25ProBudget", "gemini25FlashBudget", "geminiFallbackBudget", "anthropicThinkingShape", "supportsReasoning", "maxTokens", "", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/openminis/app/data/model/ThinkingLevel;I)Ljava/util/Map;", "wireEffort", "clampEffortForModel", "effort", "lid", "clampOffEffort", "values", "clampEffort", "GeminiVersion", "GeminiThinkingFormat", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThinkingRuleResolver {
    public static final ThinkingRuleResolver INSTANCE = new ThinkingRuleResolver();
    private static volatile Map<String, ? extends List<ThinkingRule>> customRulesCache = MapsKt.emptyMap();
    private static final Set<String> RESERVED_ROOT_KEYS = SetsKt.setOf((Object[]) new String[]{"messages", "model", "stream", "stream_options", "tools", "tool_choice", "n", "functions", "function_call", "response_format"});
    private static final Regex geminiVersionPattern = new Regex("gemini-(\\d+)(?:[.-](\\d+))?");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ThinkingRuleResolver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ThinkingLevel.values().length];
            try {
                iArr[ThinkingLevel.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ThinkingLevel.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ThinkingLevel.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ThinkingLevel.XHIGH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ThinkingLevel.MAX.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ThinkingLevel.ULTRA.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ThinkingLevel.OFF.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[GeminiThinkingFormat.values().length];
            try {
                iArr2[GeminiThinkingFormat.LEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[GeminiThinkingFormat.LEVEL_NO_MINIMAL.ordinal()] = 2;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[GeminiThinkingFormat.BUDGET.ordinal()] = 3;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ThinkingRuleResolver() {
    }

    public final synchronized void setAllCustomRules(Map<String, ? extends List<ThinkingRule>> byInstance) {
        Intrinsics.checkNotNullParameter(byInstance, "byInstance");
        customRulesCache = byInstance;
    }

    public final synchronized void setCustomRules(String instanceId, List<ThinkingRule> rules) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(rules, "rules");
        Map<String, ? extends List<ThinkingRule>> mutableMap = MapsKt.toMutableMap(customRulesCache);
        if (rules.isEmpty()) {
            mutableMap.remove(instanceId);
        } else {
            mutableMap.put(instanceId, rules);
        }
        customRulesCache = mutableMap;
    }

    public final List<ThinkingRule> customRulesFor(String instanceId) {
        List<ThinkingRule> list;
        return (instanceId == null || (list = customRulesCache.get(instanceId)) == null) ? CollectionsKt.emptyList() : list;
    }

    public final List<ThinkingRule> builtInRules(ThinkingResolveContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List $this$builtInRules_u24lambda_u242 = CollectionsKt.createListBuilder();
        if (ctx.isMistral()) {
            $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, ThinkingRule.Scope.AllModels.INSTANCE, ThinkingWireFormat.OmitEverything.INSTANCE, new ReasoningEchoPolicy("reasoning_content", ReasoningEchoPolicy.Timing.NEVER), "mistral-official", null, 32, null));
        }
        if (ctx.isCerebras()) {
            $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, ThinkingRule.Scope.AllModels.INSTANCE, new ThinkingWireFormat.ReasoningEffort(ctx.getOffEffort()), new ReasoningEchoPolicy("reasoning_content", ReasoningEchoPolicy.Timing.NEVER), "cerebras-official", null, 32, null));
        }
        if (ctx.isOpenRouter()) {
            $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, ThinkingRule.Scope.AllModels.INSTANCE, new ThinkingWireFormat.ReasoningEffortNested(null), null, "openrouter", null, 40, null));
        }
        $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, new ThinkingRule.Scope.ModelPattern("o*"), new ThinkingWireFormat.ReasoningEffort(ctx.getOffEffort()), null, "openai-native", null, 40, null));
        $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, new ThinkingRule.Scope.ModelPattern("gpt-5*"), new ThinkingWireFormat.ReasoningEffort(ctx.getOffEffort()), null, "openai-native", null, 40, null));
        $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, new ThinkingRule.Scope.ModelPattern("gpt-6*"), new ThinkingWireFormat.ReasoningEffort(ctx.getOffEffort()), null, "openai-native", null, 40, null));
        if (ctx.isDashScope()) {
            $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, ThinkingRule.Scope.AllModels.INSTANCE, ThinkingWireFormat.QwenDual.INSTANCE, null, "qwen-dashscope", null, 40, null));
        }
        $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, new ThinkingRule.Scope.ModelPattern("*qwen*"), ThinkingWireFormat.QwenDual.INSTANCE, null, "qwen-dashscope", null, 40, null));
        if (ctx.getUsesUnifiedReasoningEffort()) {
            $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, ThinkingRule.Scope.AllModels.INSTANCE, new ThinkingWireFormat.ReasoningEffort(ctx.getOffEffort()), null, "unified-gateway(ark|azure|venice)", null, 40, null));
        }
        $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, new ThinkingRule.Scope.ModelPattern("*deepseek-v4*"), ThinkingWireFormat.DeepSeekSibling.INSTANCE, new ReasoningEchoPolicy("reasoning_content", ReasoningEchoPolicy.Timing.AFTER_TOOL_USE_ONLY), "deepseek-v4-official", null, 32, null));
        $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.OFFICIAL_VENDOR, new ThinkingRule.Scope.ModelPattern("deepseek-flash*"), ThinkingWireFormat.DeepSeekSibling.INSTANCE, new ReasoningEchoPolicy("reasoning_content", ReasoningEchoPolicy.Timing.AFTER_TOOL_USE_ONLY), "deepseek-flash-official", null, 32, null));
        $this$builtInRules_u24lambda_u242.add(new ThinkingRule(ThinkingRule.Kind.PROVIDER_TYPE_DEFAULT, ThinkingRule.Scope.AllModels.INSTANCE, new ThinkingWireFormat.ReasoningEffort(ctx.getOffEffort()), null, "openai-compatible-default", null, 40, null));
        return CollectionsKt.build($this$builtInRules_u24lambda_u242);
    }

    public final ThinkingResolveTrace apply(JSONObject body, ThinkingResolveContext ctx) throws JSONException {
        Object element$iv;
        ThinkingRule it;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Iterator<String> itKeys = body.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Set before = SequencesKt.toSet(SequencesKt.asSequence(itKeys));
        Iterable rules = CollectionsKt.plus((Collection) customRulesFor(ctx.getInstanceId()), (Iterable) builtInRules(ctx));
        Iterable $this$firstOrNull$iv = rules;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ThinkingRule) element$iv;
        } while (!it.getScope().matches(ctx.getModelId()));
        ThinkingRule winner = (ThinkingRule) element$iv;
        if (winner == null) {
            return new ThinkingResolveTrace(VoiceRole.NONE, ThinkingRule.Kind.PROVIDER_TYPE_DEFAULT, "no-match", CollectionsKt.emptyList(), null, null, 48, null);
        }
        String str = "rule";
        ThinkingWireFormat.ReasoningEffort format = winner.getWireFormat();
        if (format == null) {
            str = "providerTypeDefault";
            format = new ThinkingWireFormat.ReasoningEffort(ctx.getOffEffort());
        }
        Pair<String, String> pairEmit = emit(format, ctx, body);
        Iterator<String> itKeys2 = body.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        Set emitted = SetsKt.minus(SequencesKt.toSet(SequencesKt.asSequence(itKeys2)), (Iterable) before);
        return new ThinkingResolveTrace(winner.getLabel(), winner.getKind(), str, CollectionsKt.toList(emitted), pairEmit.getFirst(), pairEmit.getSecond());
    }

    private final boolean setValueAtPath(JSONObject body, String path, Object value) throws JSONException {
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) path, new String[]{"."}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List parts = (List) destination$iv$iv2;
        if (parts.isEmpty()) {
            return false;
        }
        Set<String> set = RESERVED_ROOT_KEYS;
        String lowerCase = ((String) CollectionsKt.first(parts)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (set.contains(lowerCase)) {
            return false;
        }
        JSONObject jSONObject = body;
        int size = parts.size() - 1;
        for (int i = 0; i < size; i++) {
            String seg = (String) parts.get(i);
            JSONObject it = jSONObject.optJSONObject(seg);
            if (it == null) {
                it = new JSONObject();
                jSONObject.put(seg, it);
            }
            jSONObject = it;
        }
        jSONObject.put((String) CollectionsKt.last(parts), value);
        return true;
    }

    private final Pair<String, String> emit(ThinkingWireFormat format, ThinkingResolveContext ctx, JSONObject body) throws JSONException {
        boolean strictEffortEnum;
        String lid = ctx.getModelId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lid, "toLowerCase(...)");
        int i = 0;
        boolean strictEffortEnum2 = StringsKt.contains$default((CharSequence) lid, (CharSequence) "mimo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "agnes", false, 2, (Object) null);
        String offEffort = strictEffortEnum2 ? null : ctx.getOffEffort();
        if (format instanceof ThinkingWireFormat.OmitEverything) {
            return TuplesKt.to(null, null);
        }
        if (format instanceof ThinkingWireFormat.ReasoningEffortNested) {
            if (!ctx.getLevel().isEnabled()) {
                return TuplesKt.to(null, null);
            }
            String effort = wireEffort(ctx.getLevel());
            body.put("reasoning", new JSONObject().put("effort", effort));
            return TuplesKt.to(effort, effort);
        }
        if (!(format instanceof ThinkingWireFormat.ReasoningEffort)) {
            if (format instanceof ThinkingWireFormat.DeepSeekSibling) {
                if (ctx.getLevel().isEnabled()) {
                    String requested = wireEffort(ctx.getLevel());
                    String clamped = clampEffort(requested, ctx.getDeclaredEffortValues());
                    body.put("thinking", new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "enabled"));
                    body.put("reasoning_effort", clamped);
                    return TuplesKt.to(requested, clamped);
                }
                body.put("thinking", new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, UiStates.DISABLED));
                return TuplesKt.to(null, null);
            }
            if (format instanceof ThinkingWireFormat.QwenDual) {
                if (!ctx.getLevel().isEnabled()) {
                    return TuplesKt.to(null, null);
                }
                switch (WhenMappings.$EnumSwitchMapping$0[ctx.getLevel().ordinal()]) {
                    case 1:
                        i = 4096;
                        break;
                    case 2:
                        i = 16384;
                        break;
                    case 3:
                        i = 32768;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        i = 65536;
                        break;
                    case 7:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                int budget = i;
                if (budget > 0 && ctx.getMaxTokens() > 0) {
                    if (ctx.getMaxTokens() < 2) {
                        budget = 0;
                    } else {
                        int margin = Math.max(2048, ctx.getMaxTokens() / 8);
                        int ceiling = Math.max(1, Math.min(ctx.getMaxTokens() - margin, ctx.getMaxTokens() - 1));
                        if (budget >= ceiling) {
                            budget = ceiling;
                        }
                    }
                }
                body.put("enable_thinking", true);
                if (budget > 0) {
                    body.put("thinking_budget", budget);
                }
                JSONObject $this$emit_u24lambda_u2410 = new JSONObject();
                $this$emit_u24lambda_u2410.put("enable_thinking", true);
                if (budget > 0) {
                    $this$emit_u24lambda_u2410.put("thinking_budget", budget);
                }
                Unit unit = Unit.INSTANCE;
                body.put("extra_body", $this$emit_u24lambda_u2410);
                return TuplesKt.to(null, null);
            }
            if (format instanceof ThinkingWireFormat.CustomPath) {
                if (ctx.getLevel().isEnabled()) {
                    String v = ((ThinkingWireFormat.CustomPath) format).getValues().get(ctx.getLevel());
                    if (v == null && (v = ((ThinkingWireFormat.CustomPath) format).getValues().get(ThinkingLevel.HIGH)) == null) {
                        return TuplesKt.to(null, null);
                    }
                    return !setValueAtPath(body, ((ThinkingWireFormat.CustomPath) format).getPath(), v) ? TuplesKt.to(null, null) : TuplesKt.to(v, v);
                }
                String off = ((ThinkingWireFormat.CustomPath) format).getOffValue();
                if (off != null && setValueAtPath(body, ((ThinkingWireFormat.CustomPath) format).getPath(), off)) {
                    return TuplesKt.to(off, off);
                }
                return TuplesKt.to(null, null);
            }
            if (format instanceof ThinkingWireFormat.BooleanToggle) {
                if (!setValueAtPath(body, ((ThinkingWireFormat.BooleanToggle) format).getPath(), Boolean.valueOf(ctx.getLevel().isEnabled()))) {
                    return TuplesKt.to(null, null);
                }
                String s = String.valueOf(ctx.getLevel().isEnabled());
                return TuplesKt.to(s, s);
            }
            if (format instanceof ThinkingWireFormat.ExtraBodyToggle) {
                if (!setValueAtPath(body, ((ThinkingWireFormat.ExtraBodyToggle) format).getPath(), Boolean.valueOf(ctx.getLevel().isEnabled()))) {
                    return TuplesKt.to(null, null);
                }
                String s2 = String.valueOf(ctx.getLevel().isEnabled());
                return TuplesKt.to(s2, s2);
            }
            throw new IllegalStateException(("ThinkingWireFormat " + format + " is not emitted on the OpenAI path in Phase 1").toString());
        }
        boolean isOpenAINative = StringsKt.startsWith$default(lid, "o", false, 2, (Object) null) || StringsKt.startsWith$default(lid, "gpt-5", false, 2, (Object) null) || StringsKt.startsWith$default(lid, "gpt-6", false, 2, (Object) null);
        List<String> declaredEffortValues = ctx.getDeclaredEffortValues();
        boolean declaresEffort = !(declaredEffortValues == null || declaredEffortValues.isEmpty());
        if (ctx.isXAI() && !ctx.getUsesUnifiedReasoningEffort() && ctx.getDeclaresNoEffortTiers() && !declaresEffort) {
            return TuplesKt.to(null, null);
        }
        if (ctx.getLevel().isEnabled()) {
            if (isOpenAINative) {
                String effort2 = clampEffortForModel(wireEffort(ctx.getLevel()), lid);
                body.put("reasoning_effort", effort2);
                return TuplesKt.to(effort2, effort2);
            }
            if (!ctx.getUsesUnifiedReasoningEffort() && !declaresEffort) {
                Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"deepseek", "glm", "kimi", "minimax"});
                int $i$f$any = 0;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        Iterable $this$any$iv2 = $this$any$iv;
                        int $i$f$any2 = $i$f$any;
                        Iterator it3 = it;
                        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) it2, false, 2, (Object) null)) {
                            i = 1;
                            break;
                        }
                        $this$any$iv = $this$any$iv2;
                        $i$f$any = $i$f$any2;
                        it = it3;
                    }
                }
                if (i != 0) {
                    return TuplesKt.to(null, null);
                }
            }
            if (Intrinsics.areEqual((Object) ctx.getSupportsReasoning(), (Object) false)) {
                return TuplesKt.to(null, null);
            }
            String requested2 = clampEffortForModel(wireEffort(ctx.getLevel()), lid);
            String clamped2 = clampEffort(requested2, ctx.getDeclaredEffortValues());
            body.put("reasoning_effort", clamped2);
            return TuplesKt.to(requested2, clamped2);
        }
        if (offEffort == null) {
            return TuplesKt.to(null, null);
        }
        Iterable $this$any$iv3 = CollectionsKt.listOf((Object[]) new String[]{"deepseek", "glm", "kimi", "minimax"});
        if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
            Iterator it4 = $this$any$iv3.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    strictEffortEnum = false;
                    break;
                }
                Object element$iv2 = it4.next();
                String it5 = (String) element$iv2;
                boolean strictEffortEnum3 = strictEffortEnum2;
                Iterable $this$any$iv4 = $this$any$iv3;
                if (StringsKt.contains$default((CharSequence) lid, (CharSequence) it5, false, 2, (Object) null)) {
                    strictEffortEnum = true;
                    break;
                }
                $this$any$iv3 = $this$any$iv4;
                strictEffortEnum2 = strictEffortEnum3;
            }
        } else {
            strictEffortEnum = false;
        }
        if (isOpenAINative) {
            body.put("reasoning_effort", offEffort);
            return TuplesKt.to(offEffort, offEffort);
        }
        if (strictEffortEnum) {
            if (!ctx.getUsesUnifiedReasoningEffort()) {
                List<String> declaredEffortValues2 = ctx.getDeclaredEffortValues();
                if (declaredEffortValues2 != null && declaredEffortValues2.contains(offEffort)) {
                    i = 1;
                }
                if (i == 0) {
                    return TuplesKt.to(null, null);
                }
            }
            body.put("reasoning_effort", offEffort);
            return TuplesKt.to(offEffort, offEffort);
        }
        if (!Intrinsics.areEqual((Object) ctx.getSupportsReasoning(), (Object) false)) {
            List<String> declaredEffortValues3 = ctx.getDeclaredEffortValues();
            if (declaredEffortValues3 != null && !declaredEffortValues3.contains(offEffort)) {
                i = 1;
            }
            if (i == 0) {
                body.put("reasoning_effort", offEffort);
                return TuplesKt.to(offEffort, offEffort);
            }
            return TuplesKt.to(null, null);
        }
        return TuplesKt.to(null, null);
    }

    /* JADX INFO: compiled from: ThinkingRuleResolver.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiVersion;", "", "major", "", "minor", "<init>", "(ILjava/lang/Integer;)V", "getMajor", "()I", "getMinor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ILjava/lang/Integer;)Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiVersion;", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GeminiVersion {
        public static final int $stable = 0;
        private final int major;
        private final Integer minor;

        public static /* synthetic */ GeminiVersion copy$default(GeminiVersion geminiVersion, int i, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = geminiVersion.major;
            }
            if ((i2 & 2) != 0) {
                num = geminiVersion.minor;
            }
            return geminiVersion.copy(i, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMajor() {
            return this.major;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getMinor() {
            return this.minor;
        }

        public final GeminiVersion copy(int major, Integer minor) {
            return new GeminiVersion(major, minor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeminiVersion)) {
                return false;
            }
            GeminiVersion geminiVersion = (GeminiVersion) other;
            return this.major == geminiVersion.major && Intrinsics.areEqual(this.minor, geminiVersion.minor);
        }

        public int hashCode() {
            return (Integer.hashCode(this.major) * 31) + (this.minor == null ? 0 : this.minor.hashCode());
        }

        public String toString() {
            return "GeminiVersion(major=" + this.major + ", minor=" + this.minor + ")";
        }

        public GeminiVersion(int major, Integer minor) {
            this.major = major;
            this.minor = minor;
        }

        public final int getMajor() {
            return this.major;
        }

        public final Integer getMinor() {
            return this.minor;
        }
    }

    public final GeminiVersion geminiVersion(String modelId) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Regex regex = geminiVersionPattern;
        String lowerCase = modelId.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        MatchResult m = Regex.find$default(regex, lowerCase, 0, 2, null);
        if (m == null || (intOrNull = StringsKt.toIntOrNull(m.getGroupValues().get(1))) == null) {
            return null;
        }
        int major = intOrNull.intValue();
        return new GeminiVersion(major, StringsKt.toIntOrNull(m.getGroupValues().get(2)));
    }

    public final boolean isGeminiLevelFamily(String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        GeminiVersion geminiVersion = geminiVersion(modelId);
        return (geminiVersion != null ? geminiVersion.getMajor() : 0) >= 3;
    }

    public final boolean geminiAcceptsMinimalLevel(String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        GeminiVersion v = geminiVersion(modelId);
        if (v == null || v.getMajor() != 3) {
            return false;
        }
        if (v.getMinor() != null && v.getMinor().intValue() >= 7) {
            return false;
        }
        String lowerCase = modelId.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "flash", false, 2, (Object) null);
    }

    /* JADX INFO: compiled from: ThinkingRuleResolver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiThinkingFormat;", "", "<init>", "(Ljava/lang/String;I)V", "LEVEL", "BUDGET", "LEVEL_NO_MINIMAL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum GeminiThinkingFormat {
        LEVEL,
        BUDGET,
        LEVEL_NO_MINIMAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<GeminiThinkingFormat> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ JSONObject geminiThinkingConfig$default(ThinkingRuleResolver thinkingRuleResolver, String str, ThinkingLevel thinkingLevel, GeminiThinkingFormat geminiThinkingFormat, int i, Object obj) {
        if ((i & 4) != 0) {
            geminiThinkingFormat = null;
        }
        return thinkingRuleResolver.geminiThinkingConfig(str, thinkingLevel, geminiThinkingFormat);
    }

    public final JSONObject geminiThinkingConfig(String modelId, ThinkingLevel level, GeminiThinkingFormat format) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(level, "level");
        String lowerId = modelId.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerId, "toLowerCase(...)");
        boolean z = false;
        Iterable noThinkingSuffixes = CollectionsKt.listOf((Object[]) new String[]{"-tts", "-image", "-embedding", "-vision"});
        Iterable $this$any$iv = noThinkingSuffixes;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.endsWith$default(lowerId, it2, z, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerId, (CharSequence) new StringBuilder().append(it2).append("-").toString(), false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    z = false;
                } else {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return null;
        }
        boolean is25Pro = StringsKt.contains$default((CharSequence) modelId, (CharSequence) "gemini-2.5-pro", false, 2, (Object) null);
        boolean is25Flash = StringsKt.contains$default((CharSequence) modelId, (CharSequence) "gemini-2.5-flash", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) modelId, (CharSequence) "lite", false, 2, (Object) null);
        boolean is25FlashLite = StringsKt.contains$default((CharSequence) modelId, (CharSequence) "gemini-2.5-flash-lite", false, 2, (Object) null);
        if (is25FlashLite) {
            return null;
        }
        switch (format == null ? -1 : WhenMappings.$EnumSwitchMapping$1[format.ordinal()]) {
            case -1:
                if (isGeminiLevelFamily(modelId)) {
                    return geminiLevelConfig(modelId, level, geminiAcceptsMinimalLevel(modelId));
                }
                if (is25Pro) {
                    return gemini25ProBudget(level);
                }
                if (is25Flash) {
                    return gemini25FlashBudget(level);
                }
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return geminiLevelConfig(modelId, level, geminiAcceptsMinimalLevel(modelId));
            case 2:
                return geminiLevelConfig(modelId, level, false);
            case 3:
                if (is25Pro) {
                    return gemini25ProBudget(level);
                }
                return is25Flash ? gemini25FlashBudget(level) : geminiFallbackBudget(level);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final JSONObject geminiLevelConfig(String modelId, ThinkingLevel level, boolean allowMinimal) throws JSONException {
        JSONObject $this$geminiLevelConfig_u24lambda_u2412 = new JSONObject();
        String str = "low";
        if (level == ThinkingLevel.OFF) {
            $this$geminiLevelConfig_u24lambda_u2412.put("thinkingLevel", allowMinimal ? "minimal" : "low");
        } else {
            GeminiVersion v = INSTANCE.geminiVersion(modelId);
            boolean lowHighOnly = false;
            if ((v != null && v.getMajor() == 3) && v.getMinor() == null) {
                String lowerCase = modelId.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "-pro", false, 2, (Object) null)) {
                    lowHighOnly = true;
                }
            }
            switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
                case 1:
                case 7:
                    $this$geminiLevelConfig_u24lambda_u2412.put("thinkingLevel", str);
                    $this$geminiLevelConfig_u24lambda_u2412.put("includeThoughts", true);
                    break;
                case 2:
                    str = lowHighOnly ? "high" : "medium";
                    $this$geminiLevelConfig_u24lambda_u2412.put("thinkingLevel", str);
                    $this$geminiLevelConfig_u24lambda_u2412.put("includeThoughts", true);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    str = "high";
                    $this$geminiLevelConfig_u24lambda_u2412.put("thinkingLevel", str);
                    $this$geminiLevelConfig_u24lambda_u2412.put("includeThoughts", true);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return $this$geminiLevelConfig_u24lambda_u2412;
    }

    private final JSONObject gemini25ProBudget(ThinkingLevel level) throws JSONException {
        int i;
        JSONObject $this$gemini25ProBudget_u24lambda_u2413 = new JSONObject();
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
                i = 2048;
                break;
            case 2:
                i = 8192;
                break;
            case 3:
                i = 16384;
                break;
            case 4:
            case 5:
            case 6:
                i = 32768;
                break;
            case 7:
                i = 128;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        $this$gemini25ProBudget_u24lambda_u2413.put("thinkingBudget", i);
        if (level.isEnabled()) {
            $this$gemini25ProBudget_u24lambda_u2413.put("includeThoughts", true);
        }
        return $this$gemini25ProBudget_u24lambda_u2413;
    }

    private final JSONObject gemini25FlashBudget(ThinkingLevel level) throws JSONException {
        int i;
        JSONObject $this$gemini25FlashBudget_u24lambda_u2414 = new JSONObject();
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
                i = 1024;
                break;
            case 2:
                i = 4096;
                break;
            case 3:
                i = 8192;
                break;
            case 4:
            case 5:
            case 6:
                i = 16384;
                break;
            case 7:
                i = 0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        $this$gemini25FlashBudget_u24lambda_u2414.put("thinkingBudget", i);
        if (level.isEnabled()) {
            $this$gemini25FlashBudget_u24lambda_u2414.put("includeThoughts", true);
        }
        return $this$gemini25FlashBudget_u24lambda_u2414;
    }

    private final JSONObject geminiFallbackBudget(ThinkingLevel level) throws JSONException {
        int i;
        JSONObject $this$geminiFallbackBudget_u24lambda_u2415 = new JSONObject();
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
                i = 1024;
                break;
            case 2:
                i = 4096;
                break;
            case 3:
                i = 8192;
                break;
            case 4:
            case 5:
            case 6:
                i = 16384;
                break;
            case 7:
                i = 128;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        $this$geminiFallbackBudget_u24lambda_u2415.put("thinkingBudget", i);
        if (level.isEnabled()) {
            $this$geminiFallbackBudget_u24lambda_u2415.put("includeThoughts", true);
        }
        return $this$geminiFallbackBudget_u24lambda_u2415;
    }

    public final Map<String, Object> anthropicThinkingShape(String modelId, Boolean supportsReasoning, ThinkingLevel level, int maxTokens) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(level, "level");
        boolean adaptive = AnthropicProvider.INSTANCE.modelUsesAdaptiveThinking(modelId);
        if (level.isEnabled() && !Intrinsics.areEqual((Object) supportsReasoning, (Object) false)) {
            if (adaptive) {
                return MapsKt.mapOf(TuplesKt.to("effort", AnthropicProvider.INSTANCE.thinkingEffort(level)));
            }
            int budget = AnthropicProvider.INSTANCE.thinkingBudget(maxTokens, level);
            return budget > 0 ? MapsKt.mapOf(TuplesKt.to("budget_tokens", Integer.valueOf(budget))) : MapsKt.emptyMap();
        }
        if (AnthropicProvider.INSTANCE.offThinking(modelId) == AnthropicProvider.OffThinking.OMIT) {
            return MapsKt.emptyMap();
        }
        return MapsKt.mapOf(TuplesKt.to(UiStates.DISABLED, true));
    }

    public final String wireEffort(ThinkingLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
            case 7:
                return "low";
            case 2:
                return "medium";
            case 3:
                return "high";
            case 4:
                return "xhigh";
            case 5:
            case 6:
                return "max";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String clampEffortForModel(String effort, String lid) {
        Intrinsics.checkNotNullParameter(effort, "effort");
        Intrinsics.checkNotNullParameter(lid, "lid");
        return (Intrinsics.areEqual(effort, "xhigh") && (StringsKt.contains$default((CharSequence) lid, (CharSequence) "mimo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "agnes", false, 2, (Object) null))) ? "high" : effort;
    }

    public final String clampOffEffort(String effort, List<String> values) {
        Object minElem$iv;
        String str;
        Intrinsics.checkNotNullParameter(effort, "effort");
        List<String> list = values;
        int i = 1;
        if ((list == null || list.isEmpty()) || values.contains(effort)) {
            return effort;
        }
        List ladder = CollectionsKt.listOf((Object[]) new String[]{VoiceRole.NONE, "minimal", "low", "medium", "high", "xhigh", "max"});
        List<String> $this$mapNotNull$iv = values;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            minElem$iv = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            String v = (String) element$iv$iv$iv;
            Integer numValueOf = Integer.valueOf(ladder.indexOf(v));
            int it2 = numValueOf.intValue();
            int it3 = it2 >= 0 ? i : 0;
            Integer num = it3 != 0 ? numValueOf : null;
            minElem$iv = num != null ? TuplesKt.to(num, v) : null;
            if (minElem$iv != null) {
                Object it$iv$iv = minElem$iv;
                destination$iv$iv.add(it$iv$iv);
            }
            i = 1;
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Pair it4 = (Pair) minElem$iv;
                int minValue$iv = ((Number) it4.getFirst()).intValue();
                do {
                    Object e$iv = iterator$iv.next();
                    Pair it5 = (Pair) e$iv;
                    int v$iv = ((Number) it5.getFirst()).intValue();
                    if (minValue$iv > v$iv) {
                        minValue$iv = v$iv;
                        minElem$iv = e$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        }
        Pair pair = (Pair) minElem$iv;
        return (pair == null || (str = (String) pair.getSecond()) == null) ? effort : str;
    }

    public final String clampEffort(String effort, List<String> values) {
        List ladder;
        int want;
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(effort, "effort");
        List<String> list = values;
        if ((list == null || list.isEmpty()) || values.contains(effort) || (want = (ladder = CollectionsKt.listOf((Object[]) new String[]{VoiceRole.NONE, "minimal", "low", "medium", "high", "xhigh", "max"})).indexOf(effort)) < 0) {
            return effort;
        }
        List<String> $this$mapNotNull$iv = values;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            String v = (String) element$iv$iv$iv;
            int i = ladder.indexOf(v);
            obj = i >= 0 ? TuplesKt.to(Integer.valueOf(i), v) : null;
            if (obj != null) {
                Object it$iv$iv = obj;
                destination$iv$iv.add(it$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List declared = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.provider.thinking.ThinkingRuleResolver$clampEffort$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t;
                Integer num = (Integer) it2.getFirst();
                Pair it3 = (Pair) t2;
                return ComparisonsKt.compareValues(num, (Integer) it3.getFirst());
            }
        });
        if (declared.isEmpty()) {
            return effort;
        }
        ListIterator iterator$iv = declared.listIterator(declared.size());
        while (iterator$iv.hasPrevious()) {
            Object element$iv = iterator$iv.previous();
            Pair it2 = (Pair) element$iv;
            if (((Number) it2.getFirst()).intValue() <= want) {
                obj = element$iv;
                break;
            }
        }
        Pair pair = (Pair) obj;
        return (pair == null || (str = (String) pair.getSecond()) == null) ? (String) ((Pair) CollectionsKt.first(declared)).getSecond() : str;
    }
}

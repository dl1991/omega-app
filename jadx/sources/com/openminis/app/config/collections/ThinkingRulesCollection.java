package com.openminis.app.config.collections;

import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigCollection;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.fields.ClosureField;
import com.openminis.app.config.fields.ReadOnlyField;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigReadableRenderer;
import com.openminis.app.config.readable.ConfigRefKind;
import com.openminis.app.config.readable.ConfigRefResolver;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.RedactedConfigValue;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.thinking.ThinkingRule;
import com.openminis.app.provider.thinking.ThinkingRuleCoding;
import com.openminis.app.provider.thinking.ThinkingWireFormat;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.settings.ThinkingRuleEditorKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ThinkingRulesCollection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001dH\u0016J\u001e\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0002J$\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001d2\u0006\u0010&\u001a\u00020\u0007H\u0016J \u0010'\u001a\u00020(2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0002J \u0010+\u001a\u00020(2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0002J \u0010,\u001a\u00020(2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0002J\u0018\u0010-\u001a\u00020.2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0007H\u0016J\u0012\u00107\u001a\u0004\u0018\u00010\u00072\u0006\u00104\u001a\u00020\u0007H\u0016J\u0016\u00108\u001a\b\u0012\u0004\u0012\u0002090\u001d2\u0006\u00100\u001a\u00020:H\u0016J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u001d2\u0006\u00104\u001a\u00020\u0007H\u0016J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u000201H\u0002J\u0010\u0010?\u001a\u00020=2\u0006\u0010>\u001a\u000201H\u0002J\u0012\u0010@\u001a\u0002012\b\u0010A\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010B\u001a\u00020\u00072\u0006\u0010>\u001a\u000201H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u00105\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\t¨\u0006C"}, d2 = {"Lcom/openminis/app/config/collections/ThinkingRulesCollection;", "Lcom/openminis/app/config/ConfigCollection;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "<init>", "(Lcom/openminis/app/data/repository/ProviderRepository;)V", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "addable", "", "getAddable", "()Z", "removable", "getRemovable", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "childIds", "", "split", "Lkotlin/Pair;", "childId", "ruleOf", "Lkotlin/Triple;", "Lcom/openminis/app/provider/thinking/ThinkingRule;", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "labelField", "Lcom/openminis/app/config/fields/ClosureField;", "instanceId", "ruleId", "scopeField", "wireFormatField", "providerField", "Lcom/openminis/app/config/fields/ReadOnlyField;", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "id", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "scopePhrase", "Lcom/openminis/app/config/readable/ReadableArg;", "v", "wireFormatPhrase", "configValueFromJson", "json", "jsonStringFromConfigValue", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ThinkingRulesCollection implements ConfigCollection {
    public static final int $stable = 8;
    private final ProviderRepository repo;

    public ThinkingRulesCollection(ProviderRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
    }

    public String getBasePath() {
        return "thinkingrules";
    }

    public String getDisplayName() {
        return "Thinking rules";
    }

    public String getDescription() {
        return "User-authored rules that decide which thinking parameters an OpenAI-compatible provider sends.";
    }

    public boolean getAddable() {
        return true;
    }

    public boolean getRemovable() {
        return true;
    }

    public ConfigRisk getRisk() {
        return ConfigRisk.SENSITIVE;
    }

    public ConfigSchema getAddPayloadSchema() {
        return ConfigSchema.Json.INSTANCE;
    }

    public List<String> childIds() {
        List $this$childIds_u24lambda_u240 = CollectionsKt.createListBuilder();
        for (ProviderInstance inst : ((ProviderConfig) this.repo.getConfig().getValue()).getInstances()) {
            for (String id : this.repo.thinkingRuleIds(inst.getId())) {
                $this$childIds_u24lambda_u240.add(inst.getId() + ":" + id);
            }
        }
        return CollectionsKt.build($this$childIds_u24lambda_u240);
    }

    private final Pair<String, String> split(String childId) {
        int i = StringsKt.indexOf$default(childId, ':', 0, false, 6, (Object) null);
        if (i <= 0 || i >= childId.length() - 1) {
            return null;
        }
        String strSubstring = childId.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = childId.substring(i + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, strSubstring2);
    }

    private final Triple<String, String, ThinkingRule> ruleOf(String childId) {
        ThinkingRule rule;
        Pair<String, String> pairSplit = split(childId);
        if (pairSplit == null) {
            return null;
        }
        String instanceId = (String) pairSplit.component1();
        String ruleId = (String) pairSplit.component2();
        List ids = this.repo.thinkingRuleIds(instanceId);
        int idx = ids.indexOf(ruleId);
        if (idx >= 0 && (rule = (ThinkingRule) CollectionsKt.getOrNull(this.repo.thinkingRules(instanceId), idx)) != null) {
            return new Triple<>(instanceId, ruleId, rule);
        }
        return null;
    }

    public List<ConfigField> fields(String forId) {
        Intrinsics.checkNotNullParameter(forId, "forId");
        Triple<String, String, ThinkingRule> tripleRuleOf = ruleOf(forId);
        if (tripleRuleOf == null) {
            return CollectionsKt.emptyList();
        }
        String instanceId = (String) tripleRuleOf.component1();
        String ruleId = (String) tripleRuleOf.component2();
        return CollectionsKt.listOf(new ConfigField[]{labelField(forId, instanceId, ruleId), scopeField(forId, instanceId, ruleId), wireFormatField(forId, instanceId, ruleId), providerField(forId, instanceId)});
    }

    private final ClosureField labelField(final String childId, final String instanceId, final String ruleId) {
        return new ClosureField(getBasePath() + "." + childId + ".label", "Label", "Human-readable name shown in the rule list and the resolution trace.", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigAccess) null, (ConfigRisk) null, false, new ConfigReadable(new ConfigValueFormatter.Text(0, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ThinkingRulesCollection$$ExternalSyntheticLambda2
            public final Object invoke() {
                return ThinkingRulesCollection.labelField$lambda$1(this.f$0, childId);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ThinkingRulesCollection$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return ThinkingRulesCollection.labelField$lambda$2(this.f$0, childId, instanceId, ruleId, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3184, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue labelField$lambda$1(ThinkingRulesCollection this$0, String $childId) {
        String label;
        ThinkingRule thinkingRule;
        Triple<String, String, ThinkingRule> tripleRuleOf = this$0.ruleOf($childId);
        if (tripleRuleOf == null || (thinkingRule = (ThinkingRule) tripleRuleOf.getThird()) == null || (label = thinkingRule.getLabel()) == null) {
            label = "";
        }
        return new ConfigValue.Str(label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    public static final Unit labelField$lambda$2(ThinkingRulesCollection this$0, String $childId, String $instanceId, String $ruleId, ConfigValue v) throws ConfigError.InvalidValue {
        String label;
        ThinkingRule rule;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (label = str.getValue()) == null) {
            throw new ConfigError.InvalidValue("expected string");
        }
        Triple<String, String, ThinkingRule> tripleRuleOf = this$0.ruleOf($childId);
        if (tripleRuleOf == null || (rule = (ThinkingRule) tripleRuleOf.getThird()) == null) {
            throw new ConfigError.InvalidValue("rule no longer exists");
        }
        this$0.repo.saveThinkingRule($instanceId, ThinkingRule.copy$default(rule, null, null, null, null, label, null, 47, null), $ruleId);
        return Unit.INSTANCE;
    }

    private final ClosureField scopeField(final String childId, final String instanceId, final String ruleId) {
        return new ClosureField(getBasePath() + "." + childId + ".scope", "Scope", "\"all\" for every model, or a glob pattern like \"deepseek-v4*\".", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Custom(new AnonymousClass1(this)), "Applies to"), new Function0() { // from class: com.openminis.app.config.collections.ThinkingRulesCollection$$ExternalSyntheticLambda0
            public final Object invoke() {
                return ThinkingRulesCollection.scopeField$lambda$3(this.f$0, childId);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ThinkingRulesCollection$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ThinkingRulesCollection.scopeField$lambda$4(this.f$0, childId, instanceId, ruleId, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3152, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.collections.ThinkingRulesCollection$scopeField$1, reason: invalid class name */
    /* JADX INFO: compiled from: ThinkingRulesCollection.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
        AnonymousClass1(Object obj) {
            super(1, obj, ThinkingRulesCollection.class, "scopePhrase", "scopePhrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
        }

        public final ReadableArg invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ThinkingRulesCollection) this.receiver).scopePhrase(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue scopeField$lambda$3(ThinkingRulesCollection this$0, String $childId) {
        ThinkingRule thinkingRule;
        Triple<String, String, ThinkingRule> tripleRuleOf = this$0.ruleOf($childId);
        ThinkingRule.Scope s = (tripleRuleOf == null || (thinkingRule = (ThinkingRule) tripleRuleOf.getThird()) == null) ? null : thinkingRule.getScope();
        return new ConfigValue.Str(s instanceof ThinkingRule.Scope.ModelPattern ? ((ThinkingRule.Scope.ModelPattern) s).getPattern() : "all");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    public static final Unit scopeField$lambda$4(ThinkingRulesCollection this$0, String $childId, String $instanceId, String $ruleId, ConfigValue v) throws ConfigError.InvalidValue {
        String str;
        ThinkingRule rule;
        ThinkingRule.Scope scope;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str2 = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str2 == null || (str = str2.getValue()) == null) {
            throw new ConfigError.InvalidValue("expected string");
        }
        Triple<String, String, ThinkingRule> tripleRuleOf = this$0.ruleOf($childId);
        if (tripleRuleOf == null || (rule = (ThinkingRule) tripleRuleOf.getThird()) == null) {
            throw new ConfigError.InvalidValue("rule no longer exists");
        }
        if (StringsKt.equals(str, "all", true) || StringsKt.isBlank(str)) {
            scope = ThinkingRule.Scope.AllModels.INSTANCE;
        } else {
            scope = new ThinkingRule.Scope.ModelPattern(str);
        }
        this$0.repo.saveThinkingRule($instanceId, ThinkingRule.copy$default(rule, null, scope, null, null, null, null, 61, null), $ruleId);
        return Unit.INSTANCE;
    }

    private final ClosureField wireFormatField(final String childId, final String instanceId, final String ruleId) {
        return new ClosureField(getBasePath() + "." + childId + ".wireFormat", "Wire format", "JSON {\"type\":\"reasoning_effort\",\"offValue\":\"none\"} etc. — how the thinking control appears on the wire.", ConfigSchema.Json.INSTANCE, (ConfigAccess) null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Custom(new C00361(this)), "Request format"), new Function0() { // from class: com.openminis.app.config.collections.ThinkingRulesCollection$$ExternalSyntheticLambda5
            public final Object invoke() {
                return ThinkingRulesCollection.wireFormatField$lambda$5(this.f$0, childId);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ThinkingRulesCollection$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return ThinkingRulesCollection.wireFormatField$lambda$6(this.f$0, childId, instanceId, ruleId, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3152, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.collections.ThinkingRulesCollection$wireFormatField$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ThinkingRulesCollection.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class C00361 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
        C00361(Object obj) {
            super(1, obj, ThinkingRulesCollection.class, "wireFormatPhrase", "wireFormatPhrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
        }

        public final ReadableArg invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ThinkingRulesCollection) this.receiver).wireFormatPhrase(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ConfigValue wireFormatField$lambda$5(ThinkingRulesCollection this$0, String $childId) throws JSONException, NoWhenBranchMatchedException {
        ThinkingRule thinkingRule;
        ThinkingRuleCoding thinkingRuleCoding = ThinkingRuleCoding.INSTANCE;
        Triple<String, String, ThinkingRule> tripleRuleOf = this$0.ruleOf($childId);
        String json = thinkingRuleCoding.encodeWireFormat((tripleRuleOf == null || (thinkingRule = (ThinkingRule) tripleRuleOf.getThird()) == null) ? null : thinkingRule.getWireFormat());
        return this$0.configValueFromJson(json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    public static final Unit wireFormatField$lambda$6(ThinkingRulesCollection this$0, String $childId, String $instanceId, String $ruleId, ConfigValue v) throws JSONException, ConfigError.InvalidValue {
        ThinkingRule rule;
        Intrinsics.checkNotNullParameter(v, "v");
        String json = this$0.jsonStringFromConfigValue(v);
        ThinkingWireFormat fmt = ThinkingRuleCoding.INSTANCE.decodeWireFormat(json);
        if (fmt == null) {
            throw new ConfigError.InvalidValue("unrecognized wire format JSON");
        }
        Triple<String, String, ThinkingRule> tripleRuleOf = this$0.ruleOf($childId);
        if (tripleRuleOf == null || (rule = (ThinkingRule) tripleRuleOf.getThird()) == null) {
            throw new ConfigError.InvalidValue("rule no longer exists");
        }
        this$0.repo.saveThinkingRule($instanceId, ThinkingRule.copy$default(rule, null, null, fmt, null, null, null, 59, null), $ruleId);
        return Unit.INSTANCE;
    }

    private final ReadOnlyField providerField(String childId, final String instanceId) {
        return new ReadOnlyField(getBasePath() + "." + childId + ".provider", "Provider", "The provider instance this rule belongs to.", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ThinkingRulesCollection$$ExternalSyntheticLambda4
            public final Object invoke() {
                return ThinkingRulesCollection.providerField$lambda$8(this.f$0, instanceId);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue providerField$lambda$8(ThinkingRulesCollection this$0, String $instanceId) {
        Object next;
        String label;
        ProviderInstance it;
        Iterator it2 = ((ProviderConfig) this$0.repo.getConfig().getValue()).getInstances().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ProviderInstance) next;
        } while (!Intrinsics.areEqual(it.getId(), $instanceId));
        ProviderInstance providerInstance = (ProviderInstance) next;
        if (providerInstance == null || (label = providerInstance.getLabel()) == null) {
            label = $instanceId;
        }
        return new ConfigValue.Str(label + " (" + $instanceId + ")");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    public String add(ConfigValue payload) throws JSONException, ConfigError.InvalidValue {
        Map obj;
        String instanceId;
        boolean z;
        String label;
        String scopeStr;
        ThinkingRule.Scope scope;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj obj2 = payload instanceof ConfigValue.Obj ? (ConfigValue.Obj) payload : null;
        if (obj2 == null || (obj = obj2.getValue()) == null) {
            throw new ConfigError.InvalidValue("Expected JSON object");
        }
        Object obj3 = obj.get("provider");
        ConfigValue.Str str = obj3 instanceof ConfigValue.Str ? (ConfigValue.Str) obj3 : null;
        if (str == null || (instanceId = str.getValue()) == null) {
            throw new ConfigError.InvalidValue("`provider` (instance id) required");
        }
        Iterable $this$none$iv = ((ProviderConfig) this.repo.getConfig().getValue()).getInstances();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    ProviderInstance it2 = (ProviderInstance) element$iv;
                    if (Intrinsics.areEqual(it2.getId(), instanceId)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            throw new ConfigError.InvalidValue("provider instance not found: " + instanceId);
        }
        Object obj4 = obj.get("label");
        ConfigValue.Str str2 = obj4 instanceof ConfigValue.Str ? (ConfigValue.Str) obj4 : null;
        if (str2 == null || (label = str2.getValue()) == null) {
            throw new ConfigError.InvalidValue("`label` required");
        }
        Object obj5 = obj.get("scope");
        ConfigValue.Str str3 = obj5 instanceof ConfigValue.Str ? (ConfigValue.Str) obj5 : null;
        if (str3 == null || (scopeStr = str3.getValue()) == null) {
            scopeStr = "all";
        }
        if (StringsKt.equals(scopeStr, "all", true) || StringsKt.isBlank(scopeStr)) {
            scope = ThinkingRule.Scope.AllModels.INSTANCE;
        } else {
            scope = new ThinkingRule.Scope.ModelPattern(scopeStr);
        }
        ConfigValue wf = (ConfigValue) obj.get("wire_format");
        if ((wf instanceof ConfigValue.Obj) || (wf instanceof ConfigValue.Str)) {
            String wfJson = jsonStringFromConfigValue(wf);
            ThinkingWireFormat fmt = ThinkingRuleCoding.INSTANCE.decodeWireFormat(wfJson);
            if (fmt == null) {
                throw new ConfigError.InvalidValue("unrecognized wire_format");
            }
            ThinkingRule rule = new ThinkingRule(ThinkingRule.Kind.CUSTOM, scope, fmt, null, label, null, 40, null);
            String ruleId = this.repo.saveThinkingRule(instanceId, rule, (String) null);
            return instanceId + ":" + ruleId;
        }
        throw new ConfigError.InvalidValue("`wire_format` required (JSON object)");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    public void remove(String id) throws ConfigError.InvalidValue, ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(id, "id");
        if (StringsKt.startsWith$default(id, "builtin:", false, 2, (Object) null)) {
            throw new ConfigError.PermissionDenied("Built-in rules are part of the app and cannot be removed. Add a rule above one to override it.");
        }
        Pair<String, String> pairSplit = split(id);
        if (pairSplit == null) {
            throw new ConfigError.InvalidValue("bad rule id: " + id);
        }
        String instanceId = (String) pairSplit.component1();
        String ruleId = (String) pairSplit.component2();
        this.repo.deleteThinkingRule(instanceId, ruleId);
    }

    public String getReadableSubjectFormat() {
        return "Thinking rule “%1$@” – %2$@";
    }

    public String entityLabel(String id) {
        ThinkingRule thinkingRule;
        Intrinsics.checkNotNullParameter(id, "id");
        Triple<String, String, ThinkingRule> tripleRuleOf = ruleOf(id);
        if (tripleRuleOf == null || (thinkingRule = (ThinkingRule) tripleRuleOf.getThird()) == null) {
            return null;
        }
        return thinkingRule.getLabel();
    }

    public List<ReadableLine> readableForAdd(RedactedConfigValue payload) {
        Map d;
        String label;
        ReadableArg text;
        Object obj;
        String it;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj value = payload.getValue();
        ConfigValue.Obj obj2 = value instanceof ConfigValue.Obj ? value : null;
        if (obj2 == null || (d = obj2.getValue()) == null) {
            return CollectionsKt.emptyList();
        }
        Object obj3 = d.get("label");
        ConfigValue.Str str = obj3 instanceof ConfigValue.Str ? (ConfigValue.Str) obj3 : null;
        if (str == null || (label = str.getValue()) == null) {
            label = "?";
        }
        Object obj4 = d.get("provider");
        ConfigValue.Str str2 = obj4 instanceof ConfigValue.Str ? (ConfigValue.Str) obj4 : null;
        if (str2 == null || (it = str2.getValue()) == null || (text = ConfigRefResolver.INSTANCE.name(ConfigRefKind.ProviderInstance.INSTANCE, it)) == null) {
            text = new ReadableArg.Text("?");
        }
        ReadableArg provider = text;
        List<ReadableLine> listMutableListOf = CollectionsKt.mutableListOf(new ReadableLine[]{new ReadableLine("Add thinking rule “%1$@” to “%2$@”", CollectionsKt.listOf(new ReadableArg[]{new ReadableArg.Text(label), provider}))});
        ConfigValue wf = (ConfigValue) d.get("wire_format");
        if (wf != null) {
            try {
                Result.Companion companion = Result.Companion;
                ThinkingRulesCollection $this$readableForAdd_u24lambda_u2412_u24lambda_u2411 = this;
                obj = Result.constructor-impl(ThinkingRuleCoding.INSTANCE.decodeWireFormat($this$readableForAdd_u24lambda_u2412_u24lambda_u2411.jsonStringFromConfigValue(wf)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            ThinkingWireFormat fmt = (ThinkingWireFormat) (Result.isFailure-impl(obj) ? null : obj);
            if (fmt != null) {
                listMutableListOf.add(new ReadableLine("Request format: %@", CollectionsKt.listOf(new ReadableArg.Text(ThinkingRuleEditorKt.wireFormatSummary(fmt)))));
            }
        }
        return listMutableListOf;
    }

    public List<ReadableLine> readableForRemove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Triple<String, String, ThinkingRule> tripleRuleOf = ruleOf(id);
        if (tripleRuleOf == null) {
            return CollectionsKt.emptyList();
        }
        String instanceId = (String) tripleRuleOf.component1();
        ThinkingRule rule = (ThinkingRule) tripleRuleOf.component3();
        return CollectionsKt.listOf(new ReadableLine("Delete thinking rule “%1$@” from “%2$@”", CollectionsKt.listOf(new ReadableArg[]{new ReadableArg.Text(rule.getLabel()), ConfigRefResolver.INSTANCE.name(ConfigRefKind.ProviderInstance.INSTANCE, instanceId)})));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReadableArg scopePhrase(ConfigValue v) {
        String s;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            return ConfigReadableRenderer.INSTANCE.genericPhrase(v);
        }
        return (ReadableArg) ((StringsKt.equals(s, "all", true) || StringsKt.isBlank(s)) ? new ReadableArg.Key("All models") : new ReadableArg.Text(s));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReadableArg wireFormatPhrase(ConfigValue v) {
        Object obj;
        if (Intrinsics.areEqual(v, ConfigValue.Null.INSTANCE) || ((v instanceof ConfigValue.Str) && StringsKt.isBlank(((ConfigValue.Str) v).getValue()))) {
            return new ReadableArg.Key("(none)");
        }
        try {
            Result.Companion companion = Result.Companion;
            ThinkingRulesCollection $this$wireFormatPhrase_u24lambda_u2413 = this;
            obj = Result.constructor-impl(ThinkingRuleCoding.INSTANCE.decodeWireFormat($this$wireFormatPhrase_u24lambda_u2413.jsonStringFromConfigValue(v)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        ThinkingWireFormat fmt = (ThinkingWireFormat) obj;
        if (fmt == null) {
            return ConfigReadableRenderer.INSTANCE.genericPhrase(v);
        }
        return new ReadableArg.Text(ThinkingRuleEditorKt.wireFormatSummary(fmt));
    }

    private final ConfigValue configValueFromJson(String json) {
        String str = json;
        if (str == null || StringsKt.isBlank(str)) {
            return new ConfigValue.Str("");
        }
        try {
            JSONObject o = new JSONObject(json);
            Iterator<String> itKeys = o.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Sequence $this$associateWith$iv = SequencesKt.asSequence(itKeys);
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$associateWith$iv) {
                String k = (String) element$iv$iv;
                result$iv.put(element$iv$iv, new ConfigValue.Str(o.get(k).toString()));
            }
            return new ConfigValue.Obj(result$iv);
        } catch (Exception e) {
            return new ConfigValue.Str(json);
        }
    }

    private final String jsonStringFromConfigValue(ConfigValue v) throws JSONException {
        if (v instanceof ConfigValue.Str) {
            return ((ConfigValue.Str) v).getValue();
        }
        if (v instanceof ConfigValue.Obj) {
            JSONObject $this$jsonStringFromConfigValue_u24lambda_u2415 = new JSONObject();
            for (Map.Entry entry : ((ConfigValue.Obj) v).getValue().entrySet()) {
                String k = (String) entry.getKey();
                ConfigValue.Int r4 = (ConfigValue) entry.getValue();
                if (r4 instanceof ConfigValue.Str) {
                    $this$jsonStringFromConfigValue_u24lambda_u2415.put(k, ((ConfigValue.Str) r4).getValue());
                } else if (r4 instanceof ConfigValue.Int) {
                    $this$jsonStringFromConfigValue_u24lambda_u2415.put(k, r4.getValue());
                } else if (r4 instanceof ConfigValue.Obj) {
                    $this$jsonStringFromConfigValue_u24lambda_u2415.put(k, new JSONObject(jsonStringFromConfigValue(r4)));
                } else {
                    $this$jsonStringFromConfigValue_u24lambda_u2415.put(k, r4.toString());
                }
            }
            String string = $this$jsonStringFromConfigValue_u24lambda_u2415.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return v.toString();
    }
}

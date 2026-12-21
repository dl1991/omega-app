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
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.ReadableThinkingLabels;
import com.openminis.app.config.readable.RedactedConfigValue;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.SubAgentRoster;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubAgentsCollection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001KB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\"H\u0016J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\"2\u0006\u0010%\u001a\u00020\u0007H\u0016J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0012\u0010-\u001a\u0004\u0018\u00010\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\"2\u0006\u0010'\u001a\u000200H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020/0\"2\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020(H\u0002J\u001a\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u00108\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0007H\u0002J\u0010\u00109\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0007H\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010;2\u0006\u00106\u001a\u00020\u0007H\u0002J\u0010\u0010<\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0007H\u0002J$\u0010=\u001a\u00020*2\u0006\u0010 \u001a\u00020\u00072\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0?H\u0002J\u0010\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0007H\u0002J \u0010C\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u000fH\u0002J \u0010F\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u000fH\u0002J \u0010G\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u000fH\u0002J\u0018\u0010H\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u0007H\u0002J\u0018\u0010I\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u0007H\u0002J\u0018\u0010J\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010+\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\t¨\u0006L"}, d2 = {"Lcom/openminis/app/config/collections/SubAgentsCollection;", "Lcom/openminis/app/config/ConfigCollection;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "<init>", "(Lcom/openminis/app/data/repository/ProviderRepository;)V", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "addable", "", "getAddable", "()Z", "removable", "getRemovable", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "realId", "segment", "def", "Lcom/openminis/app/data/model/SubAgentDefinition;", "id", "childIds", "", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "groupPhrase", "Lcom/openminis/app/config/readable/ReadableArg;", "v", "checkedName", "raw", "excluding", "checkedDescription", "checkedInstructions", "parseThinking", "Lcom/openminis/app/data/model/ThinkingLevel;", "resolveGroupId", "mutate", "apply", "Lkotlin/Function1;", "builtInFieldDenied", "Lcom/openminis/app/config/ConfigError$PermissionDenied;", "field", "nameField", "seg", "isBuiltIn", "descriptionField", "instructionsField", "modelGroupField", "thinkingField", "builtInField", "Companion", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class SubAgentsCollection implements ConfigCollection {
    public static final String BUILT_IN_ALIAS = "general";
    private final ProviderRepository repo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Map<ThinkingLevel, String> THINKING_TOKENS = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(ThinkingLevel.LOW, "low"), TuplesKt.to(ThinkingLevel.MEDIUM, "medium"), TuplesKt.to(ThinkingLevel.HIGH, "high"), TuplesKt.to(ThinkingLevel.XHIGH, "xhigh"), TuplesKt.to(ThinkingLevel.MAX, "max"), TuplesKt.to(ThinkingLevel.ULTRA, "ultra")});

    public SubAgentsCollection(ProviderRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
    }

    public String getBasePath() {
        return "subagents";
    }

    public String getDisplayName() {
        return "Sub agents";
    }

    public String getDescription() {
        return "Named sub agents the assistant can delegate to (Settings › Sub Agents). The built-in one cannot be deleted and its name/description are fixed.";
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

    private final String realId(String segment) {
        return Intrinsics.areEqual(segment, BUILT_IN_ALIAS) ? "builtin.general" : segment;
    }

    private final SubAgentDefinition def(String id) {
        return this.repo.subAgent(id);
    }

    public List<String> childIds() {
        Iterable $this$map$iv = this.repo.getSubAgents();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SubAgentDefinition it = (SubAgentDefinition) item$iv$iv;
            destination$iv$iv.add(INSTANCE.pathSegment(it.getId()));
        }
        return (List) destination$iv$iv;
    }

    public List<ConfigField> fields(String forId) {
        Intrinsics.checkNotNullParameter(forId, "forId");
        String id = realId(forId);
        SubAgentDefinition d = def(id);
        if (d == null) {
            return CollectionsKt.emptyList();
        }
        String seg = INSTANCE.pathSegment(id);
        return CollectionsKt.listOf(new ConfigField[]{nameField(id, seg, d.isBuiltIn()), descriptionField(id, seg, d.isBuiltIn()), instructionsField(id, seg, d.isBuiltIn()), modelGroupField(id, seg), thinkingField(id, seg), builtInField(id, seg)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    public String add(ConfigValue payload) throws ConfigError.InvalidValue {
        Map obj;
        String value;
        String value2;
        String groupId;
        String p0;
        String value3;
        String p1;
        String p2;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj obj2 = payload instanceof ConfigValue.Obj ? (ConfigValue.Obj) payload : null;
        if (obj2 == null || (obj = obj2.getValue()) == null) {
            throw new ConfigError.InvalidValue("Expected a JSON object");
        }
        Object obj3 = obj.get("name");
        ConfigValue.Str str = obj3 instanceof ConfigValue.Str ? (ConfigValue.Str) obj3 : null;
        if (str == null || (value = str.getValue()) == null) {
            throw new ConfigError.InvalidValue("`name` is required");
        }
        String name = checkedName(value, null);
        Object obj4 = obj.get("description");
        ConfigValue.Str str2 = obj4 instanceof ConfigValue.Str ? (ConfigValue.Str) obj4 : null;
        if (str2 == null || (value2 = str2.getValue()) == null) {
            throw new ConfigError.InvalidValue("`description` is required — it is what the assistant reads to decide when to use this sub agent");
        }
        String desc = checkedDescription(value2);
        Object obj5 = obj.get("instructions");
        ConfigValue.Str str3 = obj5 instanceof ConfigValue.Str ? (ConfigValue.Str) obj5 : null;
        String p3 = (str3 == null || (p2 = str3.getValue()) == null) ? null : checkedInstructions(p2);
        if (p3 == null) {
            p3 = "";
        }
        String instructions = p3;
        Object obj6 = obj.get("model_group");
        ConfigValue.Str str4 = obj6 instanceof ConfigValue.Str ? (ConfigValue.Str) obj6 : null;
        if (str4 == null || (value3 = str4.getValue()) == null || (p1 = StringsKt.trim(value3).toString()) == null) {
            groupId = null;
        } else {
            if (!(p1.length() > 0)) {
                p1 = null;
            }
            if (p1 != null) {
                groupId = resolveGroupId(p1);
            } else {
                groupId = null;
            }
        }
        Object obj7 = obj.get("thinking");
        ConfigValue.Str str5 = obj7 instanceof ConfigValue.Str ? (ConfigValue.Str) obj7 : null;
        ThinkingLevel thinking = (str5 == null || (p0 = str5.getValue()) == null) ? null : parseThinking(p0);
        if (this.repo.getSubAgents().size() >= 10) {
            throw new ConfigError.InvalidValue("You can define at most 10 sub agents (including the built-in one). Remove one first.");
        }
        SubAgentDefinition created = new SubAgentDefinition((String) null, name, desc, instructions, groupId, thinking, false, Integer.MAX_VALUE, 0L, 257, (DefaultConstructorMarker) null);
        this.repo.upsertSubAgent(created);
        Object obj8 = obj.get("position");
        ConfigValue.Int r6 = obj8 instanceof ConfigValue.Int ? (ConfigValue.Int) obj8 : null;
        Integer pos = r6 != null ? Integer.valueOf(r6.getValue()) : null;
        if (pos != null && pos.intValue() >= 0) {
            List ids = CollectionsKt.toMutableList(INSTANCE.customIds(this.repo));
            if (ids.remove(created.getId())) {
                ids.add(Math.min(pos.intValue(), ids.size()), created.getId());
                this.repo.reorderSubAgents(CollectionsKt.plus(CollectionsKt.listOf("builtin.general"), ids));
            }
        }
        return created.getId();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public void remove(String id) throws ConfigError.UnknownPath, ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(id, "id");
        String real = realId(id);
        SubAgentDefinition d = def(real);
        if (d == null) {
            throw new ConfigError.UnknownPath("subagents." + id);
        }
        if (d.isBuiltIn()) {
            throw new ConfigError.PermissionDenied("The built-in sub agent is the target of every delegation that names no agent, so it cannot be deleted. You can change its model and instructions instead.");
        }
        this.repo.deleteSubAgent(real);
    }

    public String getReadableSubjectFormat() {
        return "Sub agent “%1$@” – %2$@";
    }

    public String entityLabel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SubAgentDefinition subAgentDefinitionDef = def(realId(id));
        if (subAgentDefinitionDef != null) {
            return subAgentDefinitionDef.getName();
        }
        return null;
    }

    public List<ReadableLine> readableForAdd(RedactedConfigValue payload) {
        Map d;
        String name;
        String it;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj value = payload.getValue();
        ConfigValue.Obj obj = value instanceof ConfigValue.Obj ? value : null;
        if (obj == null || (d = obj.getValue()) == null) {
            return CollectionsKt.emptyList();
        }
        Object obj2 = d.get("name");
        ConfigValue.Str str = obj2 instanceof ConfigValue.Str ? (ConfigValue.Str) obj2 : null;
        if (str == null || (name = str.getValue()) == null) {
            name = "?";
        }
        List<ReadableLine> listMutableListOf = CollectionsKt.mutableListOf(new ReadableLine[]{new ReadableLine("Create sub agent “%@”", CollectionsKt.listOf(new ReadableArg.Text(name)))});
        Object obj3 = d.get("model_group");
        ConfigValue.Str str2 = obj3 instanceof ConfigValue.Str ? (ConfigValue.Str) obj3 : null;
        if (str2 != null && (it = str2.getValue()) != null) {
            String it2 = it.length() > 0 ? it : null;
            if (it2 != null) {
                listMutableListOf.add(new ReadableLine("Model group: %@", CollectionsKt.listOf(groupPhrase((ConfigValue) new ConfigValue.Str(it2)))));
            }
        }
        return listMutableListOf;
    }

    public List<ReadableLine> readableForRemove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SubAgentDefinition d = def(realId(id));
        return d == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ReadableLine("Delete sub agent “%@”", CollectionsKt.listOf(new ReadableArg.Text(d.getName()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReadableArg groupPhrase(ConfigValue v) {
        String value;
        String s;
        String name;
        Object obj = null;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (value = str.getValue()) == null || (s = StringsKt.trim(value).toString()) == null) {
            return ConfigReadableRenderer.INSTANCE.genericPhrase(v);
        }
        if (s.length() == 0) {
            return new ReadableArg.Key("Auto");
        }
        Iterable $this$firstOrNull$iv = ((ProviderConfig) this.repo.getConfig().getValue()).getModelGroups();
        for (Object element$iv : $this$firstOrNull$iv) {
            ModelGroup it = (ModelGroup) element$iv;
            if (Intrinsics.areEqual(it.getId(), s)) {
                obj = element$iv;
                break;
            }
        }
        ModelGroup modelGroup = (ModelGroup) obj;
        if (modelGroup == null || (name = modelGroup.getName()) == null) {
            name = s;
        }
        return new ReadableArg.Text(name);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    private final String checkedName(String raw, String excluding) throws ConfigError.InvalidValue {
        String name = StringsKt.trim(raw).toString();
        boolean z = true;
        if (name.length() == 0) {
            throw new ConfigError.InvalidValue("`name` must not be empty");
        }
        if (name.length() > 40) {
            throw new ConfigError.InvalidValue("`name` must be at most 40 characters");
        }
        String key = SubAgentRoster.INSTANCE.nameKey(name);
        Iterable $this$any$iv = this.repo.getSubAgents();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                SubAgentDefinition it = (SubAgentDefinition) element$iv;
                if (!Intrinsics.areEqual(it.getId(), excluding) && Intrinsics.areEqual(SubAgentRoster.INSTANCE.nameKey(it.getName()), key)) {
                }
            }
            z = false;
        }
        if (z) {
            throw new ConfigError.InvalidValue("Another sub agent is already called '" + name + "'. Names are how the model addresses an agent, so they must be unique.");
        }
        return name;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    private final String checkedDescription(String raw) throws ConfigError.InvalidValue {
        String desc = StringsKt.trim(raw).toString();
        if (desc.length() == 0) {
            throw new ConfigError.InvalidValue("`description` must not be empty");
        }
        if (desc.length() > 200) {
            throw new ConfigError.InvalidValue("`description` must be at most 200 characters — it costs main-conversation tokens on every turn");
        }
        return desc;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    private final String checkedInstructions(String raw) throws ConfigError.InvalidValue {
        String text = StringsKt.trim(raw).toString();
        if (text.length() > 4000) {
            throw new ConfigError.InvalidValue("`instructions` must be at most 4000 characters");
        }
        return text;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    private final ThinkingLevel parseThinking(String raw) throws ConfigError.InvalidValue {
        ThinkingLevel thinkingLevel;
        String token = StringsKt.trim(raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(token, "toLowerCase(...)");
        Object obj = null;
        if (token.length() == 0) {
            return null;
        }
        Iterable $this$firstOrNull$iv = THINKING_TOKENS.entrySet();
        for (Object element$iv : $this$firstOrNull$iv) {
            Map.Entry it = (Map.Entry) element$iv;
            if (Intrinsics.areEqual(it.getValue(), token)) {
                obj = element$iv;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (thinkingLevel = (ThinkingLevel) entry.getKey()) == null) {
            throw new ConfigError.InvalidValue("`thinking` must be one of: " + CollectionsKt.joinToString$default(THINKING_TOKENS.values(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " — or \"\" to unset it");
        }
        return thinkingLevel;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    private final String resolveGroupId(String raw) throws ConfigError.InvalidValue {
        boolean z;
        String trimmed = StringsKt.trim(raw).toString();
        Iterable groups = ((ProviderConfig) this.repo.getConfig().getValue()).getModelGroups();
        Iterable $this$any$iv = groups;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    ModelGroup it2 = (ModelGroup) element$iv;
                    if (Intrinsics.areEqual(it2.getId(), trimmed)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return trimmed;
        }
        String key = SubAgentRoster.INSTANCE.nameKey(trimmed);
        Iterable $this$filter$iv = groups;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelGroup it3 = (ModelGroup) element$iv$iv;
            if (Intrinsics.areEqual(SubAgentRoster.INSTANCE.nameKey(it3.getName()), key)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List matches = (List) destination$iv$iv;
        if (matches.size() == 1) {
            return ((ModelGroup) matches.get(0)).getId();
        }
        if (matches.size() > 1) {
            throw new ConfigError.InvalidValue("More than one model group is called '" + trimmed + "' — use its id instead.");
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(groups, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return SubAgentsCollection.resolveGroupId$lambda$11((ModelGroup) obj);
            }
        }, 30, (Object) null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "(none configured)";
        }
        String known = strJoinToString$default;
        throw new ConfigError.InvalidValue("Unknown model group '" + trimmed + "'. Available: " + known);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveGroupId$lambda$11(ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    private final void mutate(String id, Function1<? super SubAgentDefinition, SubAgentDefinition> apply) throws ConfigError.UnknownPath {
        SubAgentDefinition current = def(id);
        if (current == null) {
            throw new ConfigError.UnknownPath("subagents." + INSTANCE.pathSegment(id));
        }
        this.repo.upsertSubAgent((SubAgentDefinition) apply.invoke(current));
    }

    private final ConfigError.PermissionDenied builtInFieldDenied(String field) {
        return new ConfigError.PermissionDenied("The built-in sub agent's " + field + " is fixed: the assistant matches on the name and reads the description to decide what to delegate, and both are restored on every load. Change its model or instructions instead, or add your own sub agent.");
    }

    private final ConfigField nameField(final String id, String seg, final boolean isBuiltIn) {
        String str;
        String str2 = "subagents." + seg + ".name";
        if (isBuiltIn) {
            str = "Fixed for the built-in sub agent — it is the value the assistant passes as `agent`.";
        } else {
            str = "How the assistant addresses this sub agent. Must be unique; at most 40 characters.";
        }
        return new ClosureField(str2, "Name", str, new ConfigSchema.Str(40, (String) null, 2, (DefaultConstructorMarker) null), isBuiltIn ? ConfigAccess.READONLY : ConfigAccess.READWRITE, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Text(0, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda14
            public final Object invoke() {
                return SubAgentsCollection.nameField$lambda$14(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return SubAgentsCollection.nameField$lambda$16(isBuiltIn, this, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3072, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue nameField$lambda$14(SubAgentsCollection this$0, String $id) {
        SubAgentDefinition it = this$0.def($id);
        return it != null ? new ConfigValue.Str(it.getName()) : ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit nameField$lambda$16(boolean $isBuiltIn, SubAgentsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch, ConfigError.PermissionDenied {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        if ($isBuiltIn) {
            throw this$0.builtInFieldDenied("name");
        }
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        final String name = this$0.checkedName(s, $id);
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda13
            public final Object invoke(Object obj) {
                return SubAgentsCollection.nameField$lambda$16$lambda$15(name, (SubAgentDefinition) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubAgentDefinition nameField$lambda$16$lambda$15(String $name, SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SubAgentDefinition.copy$default(it, (String) null, $name, (String) null, (String) null, (String) null, (ThinkingLevel) null, false, 0, 0L, 509, (Object) null);
    }

    private final ConfigField descriptionField(final String id, String seg, final boolean isBuiltIn) {
        String str;
        String str2 = "subagents." + seg + ".description";
        if (isBuiltIn) {
            str = "Fixed for the built-in sub agent — it is what the assistant reads to decide what to delegate.";
        } else {
            str = "When to use this sub agent. The assistant picks by this text, so write it as \"use this when …\"; at most 200 characters. Details belong in instructions.";
        }
        return new ClosureField(str2, "Description", str, new ConfigSchema.Str(200, (String) null, 2, (DefaultConstructorMarker) null), isBuiltIn ? ConfigAccess.READONLY : ConfigAccess.READWRITE, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Text(60, (String) null, 2, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda3
            public final Object invoke() {
                return SubAgentsCollection.descriptionField$lambda$18(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return SubAgentsCollection.descriptionField$lambda$20(isBuiltIn, this, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3072, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue descriptionField$lambda$18(SubAgentsCollection this$0, String $id) {
        SubAgentDefinition it = this$0.def($id);
        return it != null ? new ConfigValue.Str(it.getDescription()) : ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit descriptionField$lambda$20(boolean $isBuiltIn, SubAgentsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch, ConfigError.PermissionDenied {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        if ($isBuiltIn) {
            throw this$0.builtInFieldDenied("description");
        }
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        final String desc = this$0.checkedDescription(s);
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return SubAgentsCollection.descriptionField$lambda$20$lambda$19(desc, (SubAgentDefinition) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubAgentDefinition descriptionField$lambda$20$lambda$19(String $desc, SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SubAgentDefinition.copy$default(it, (String) null, (String) null, $desc, (String) null, (String) null, (ThinkingLevel) null, false, 0, 0L, 507, (Object) null);
    }

    private final ConfigField instructionsField(final String id, String seg, boolean isBuiltIn) {
        String str;
        String str2 = "subagents." + seg + ".instructions";
        if (isBuiltIn) {
            str = "Standing instructions appended to every delegation that does not name a sub agent. Custom sub agents use their own instead — these are NOT prepended to them. At most 4000 characters.";
        } else {
            str = "Standing instructions appended to this sub agent's brief. Only this sub agent uses them. At most 4000 characters. Empty to clear.";
        }
        return new ClosureField(str2, "Instructions", str, new ConfigSchema.Str(4000, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(ConfigValueFormatter.LongText.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda5
            public final Object invoke() {
                return SubAgentsCollection.instructionsField$lambda$22(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return SubAgentsCollection.instructionsField$lambda$24(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue instructionsField$lambda$22(SubAgentsCollection this$0, String $id) {
        SubAgentDefinition it = this$0.def($id);
        return it != null ? new ConfigValue.Str(it.getInstructions()) : ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit instructionsField$lambda$24(SubAgentsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        final String text = this$0.checkedInstructions(s);
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return SubAgentsCollection.instructionsField$lambda$24$lambda$23(text, (SubAgentDefinition) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubAgentDefinition instructionsField$lambda$24$lambda$23(String $text, SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SubAgentDefinition.copy$default(it, (String) null, (String) null, (String) null, $text, (String) null, (ThinkingLevel) null, false, 0, 0L, 503, (Object) null);
    }

    private final ConfigField modelGroupField(final String id, String seg) {
        return new ClosureField("subagents." + seg + ".model_group", "Model group", "Model Group this sub agent runs on, by id or name. Empty string = Auto: the assistant chooses per task between this conversation's model, the default group and the light group.", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Custom(new AnonymousClass1(this)), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda8
            public final Object invoke() {
                return SubAgentsCollection.modelGroupField$lambda$26(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return SubAgentsCollection.modelGroupField$lambda$28(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.collections.SubAgentsCollection$modelGroupField$1, reason: invalid class name */
    /* JADX INFO: compiled from: SubAgentsCollection.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
        AnonymousClass1(Object obj) {
            super(1, obj, SubAgentsCollection.class, "groupPhrase", "groupPhrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
        }

        public final ReadableArg invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((SubAgentsCollection) this.receiver).groupPhrase(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue modelGroupField$lambda$26(SubAgentsCollection this$0, String $id) {
        Object element$iv;
        String name;
        ModelGroup it;
        SubAgentDefinition d = this$0.def($id);
        if (d == null) {
            return ConfigValue.Null.INSTANCE;
        }
        String gid = d.getModelGroupId();
        if (gid == null) {
            return new ConfigValue.Str("");
        }
        Iterable $this$firstOrNull$iv = ((ProviderConfig) this$0.repo.getConfig().getValue()).getModelGroups();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelGroup) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), gid));
        ModelGroup modelGroup = (ModelGroup) element$iv;
        if (modelGroup == null || (name = modelGroup.getName()) == null) {
            name = gid;
        }
        return new ConfigValue.Str(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit modelGroupField$lambda$28(SubAgentsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        String value;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (value = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        String raw = StringsKt.trim(value).toString();
        final String gid = raw.length() == 0 ? null : this$0.resolveGroupId(raw);
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return SubAgentsCollection.modelGroupField$lambda$28$lambda$27(gid, (SubAgentDefinition) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubAgentDefinition modelGroupField$lambda$28$lambda$27(String $gid, SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SubAgentDefinition.copy$default(it, (String) null, (String) null, (String) null, (String) null, $gid, (ThinkingLevel) null, false, 0, 0L, 495, (Object) null);
    }

    private final ConfigField thinkingField(final String id, String seg) {
        return new ClosureField("subagents." + seg + ".thinking", "Reasoning override", "Reasoning level every run of this sub agent uses, overriding its Model Group's default: " + CollectionsKt.joinToString$default(THINKING_TOKENS.values(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ". Empty string = not set: follow the Model Group, or the delegating conversation when the model is Auto. Models that cannot reason this hard are clamped to their own ceiling.", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(ReadableThinkingLabels.INSTANCE.getWithNotSet()), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda16
            public final Object invoke() {
                return SubAgentsCollection.thinkingField$lambda$30(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return SubAgentsCollection.thinkingField$lambda$32(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue thinkingField$lambda$30(SubAgentsCollection this$0, String $id) {
        String str;
        SubAgentDefinition d = this$0.def($id);
        if (d == null) {
            return ConfigValue.Null.INSTANCE;
        }
        ThinkingLevel it = d.getThinkingLevelOverride();
        if (it == null || (str = THINKING_TOKENS.get(it)) == null) {
            str = "";
        }
        return new ConfigValue.Str(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit thinkingField$lambda$32(SubAgentsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        final ThinkingLevel level = this$0.parseThinking(s);
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return SubAgentsCollection.thinkingField$lambda$32$lambda$31(level, (SubAgentDefinition) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubAgentDefinition thinkingField$lambda$32$lambda$31(ThinkingLevel $level, SubAgentDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SubAgentDefinition.copy$default(it, (String) null, (String) null, (String) null, (String) null, (String) null, $level, false, 0, 0L, 479, (Object) null);
    }

    private final ConfigField builtInField(final String id, String seg) {
        return new ReadOnlyField("subagents." + seg + ".built_in", "Built-in", "True for the general sub agent, which cannot be deleted and whose name and description are fixed.", ConfigSchema.Bool.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$$ExternalSyntheticLambda0
            public final Object invoke() {
                return SubAgentsCollection.builtInField$lambda$34(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue builtInField$lambda$34(SubAgentsCollection this$0, String $id) {
        SubAgentDefinition it = this$0.def($id);
        return it != null ? new ConfigValue.Bool(it.isBuiltIn()) : ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: compiled from: SubAgentsCollection.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/config/collections/SubAgentsCollection$Companion;", "", "<init>", "()V", "BUILT_IN_ALIAS", "", "THINKING_TOKENS", "", "Lcom/openminis/app/data/model/ThinkingLevel;", "pathSegment", "id", "customIds", "", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "orderField", "Lcom/openminis/app/config/ConfigField;", "summaryField", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String pathSegment(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return Intrinsics.areEqual(id, "builtin.general") ? SubAgentsCollection.BUILT_IN_ALIAS : id;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> customIds(ProviderRepository repo) {
            Iterable $this$filter$iv = repo.getSubAgents();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                SubAgentDefinition it = (SubAgentDefinition) element$iv$iv;
                if (!it.isBuiltIn()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                SubAgentDefinition it2 = (SubAgentDefinition) item$iv$iv;
                destination$iv$iv2.add(it2.getId());
            }
            return (List) destination$iv$iv2;
        }

        public final ConfigField orderField(final ProviderRepository repo) {
            Intrinsics.checkNotNullParameter(repo, "repo");
            return new ClosureField("subagents.order", "Sub agent order", "Ordered ids of the CUSTOM sub agents. This is the order the assistant sees them in; the built-in one is always first and is not part of this list.", new ConfigSchema.Array(new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null)), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.RefList(ConfigRefKind.SubAgent.INSTANCE, true), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$Companion$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return SubAgentsCollection.Companion.orderField$lambda$3(repo);
                }
            }, new Function1() { // from class: com.openminis.app.config.collections.SubAgentsCollection$Companion$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return SubAgentsCollection.Companion.orderField$lambda$5(repo, (ConfigValue) obj);
                }
            }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ConfigValue orderField$lambda$3(ProviderRepository $repo) {
            Iterable $this$map$iv = SubAgentsCollection.INSTANCE.customIds($repo);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(new ConfigValue.Str(it));
            }
            return new ConfigValue.Arr((List) destination$iv$iv);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
        public static final Unit orderField$lambda$5(ProviderRepository $repo, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
            Iterable arr;
            Intrinsics.checkNotNullParameter(v, "v");
            ConfigValue.Arr arr2 = v instanceof ConfigValue.Arr ? (ConfigValue.Arr) v : null;
            if (arr2 == null || (arr = arr2.getValue()) == null) {
                throw new ConfigError.TypeMismatch("array");
            }
            Iterable $this$mapNotNull$iv = arr;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                ConfigValue.Str str = (ConfigValue) element$iv$iv$iv;
                ConfigValue.Str str2 = str instanceof ConfigValue.Str ? str : null;
                String value = str2 != null ? str2.getValue() : null;
                if (value != null) {
                    destination$iv$iv.add(value);
                }
            }
            List ids = (List) destination$iv$iv;
            List<String> listCustomIds = SubAgentsCollection.INSTANCE.customIds($repo);
            if (ids.size() != listCustomIds.size() || !Intrinsics.areEqual(CollectionsKt.toSet(ids), CollectionsKt.toSet(listCustomIds))) {
                throw new ConfigError.InvalidValue("Must be a permutation of the " + listCustomIds.size() + " custom sub agent id(s). The built-in one is always first and must not appear.");
            }
            $repo.reorderSubAgents(CollectionsKt.plus(CollectionsKt.listOf("builtin.general"), ids));
            return Unit.INSTANCE;
        }

        public final ConfigField summaryField(final ProviderRepository repo) {
            Intrinsics.checkNotNullParameter(repo, "repo");
            return new ReadOnlyField("subagents", "Sub agents (summary)", "Read-only roster view. Each entry's writable paths are subagents.<id>.{name,description,instructions,model_group,thinking}; the built-in one refuses name/description and cannot be removed. Reorder with subagents.order.", ConfigSchema.Json.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.SubAgentsCollection$Companion$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return SubAgentsCollection.Companion.summaryField$lambda$9(repo);
                }
            }, 16, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ConfigValue summaryField$lambda$9(ProviderRepository $repo) {
            List groups;
            Object element$iv;
            String name;
            List groups2 = ((ProviderConfig) $repo.getConfig().getValue()).getModelGroups();
            List roster = $repo.getSubAgents();
            List $this$map$iv = roster;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                SubAgentDefinition d = (SubAgentDefinition) item$iv$iv;
                LinkedHashMap obj = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("id", new ConfigValue.Str(d.getId())), TuplesKt.to("name", new ConfigValue.Str(d.getName())), TuplesKt.to("description", new ConfigValue.Str(d.getDescription())), TuplesKt.to("built_in", new ConfigValue.Bool(d.isBuiltIn())), TuplesKt.to("path", new ConfigValue.Str("subagents." + SubAgentsCollection.INSTANCE.pathSegment(d.getId())))});
                if (d.getInstructions().length() > 0) {
                    obj.put("instructions", new ConfigValue.Str(d.getInstructions()));
                }
                String gid = d.getModelGroupId();
                if (gid != null) {
                    LinkedHashMap linkedHashMap = obj;
                    List $this$firstOrNull$iv = groups2;
                    Iterator it = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            groups = groups2;
                            element$iv = null;
                            break;
                        }
                        element$iv = it.next();
                        groups = groups2;
                        if (Intrinsics.areEqual(((ModelGroup) element$iv).getId(), gid)) {
                            break;
                        }
                        groups2 = groups;
                    }
                    ModelGroup modelGroup = (ModelGroup) element$iv;
                    if (modelGroup == null || (name = modelGroup.getName()) == null) {
                        name = gid;
                    }
                    linkedHashMap.put("model_group", new ConfigValue.Str(name));
                } else {
                    groups = groups2;
                    obj.put("model_group", new ConfigValue.Str(""));
                    obj.put("model", new ConfigValue.Str("auto — chosen per task"));
                }
                ThinkingLevel it2 = d.getThinkingLevelOverride();
                if (it2 != null) {
                    LinkedHashMap linkedHashMap2 = obj;
                    String str = (String) SubAgentsCollection.THINKING_TOKENS.get(it2);
                    linkedHashMap2.put("thinking", new ConfigValue.Str(str != null ? str : ""));
                }
                if (d.isBuiltIn()) {
                    obj.put("note", new ConfigValue.Str("Built-in: name and description are fixed and it cannot be deleted; model and instructions are writable."));
                }
                destination$iv$iv.add(new ConfigValue.Obj(obj));
                roster = roster;
                groups2 = groups;
            }
            List items = (List) destination$iv$iv;
            return new ConfigValue.Obj(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("count", new ConfigValue.Int(items.size())), TuplesKt.to("max", new ConfigValue.Int(10)), TuplesKt.to(Routes.AGENTS, new ConfigValue.Arr(items))}));
        }
    }
}

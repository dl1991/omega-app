package com.openminis.app.config.collections;

import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigCollection;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.fields.ClosureField;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigRefKind;
import com.openminis.app.config.readable.ConfigRefResolver;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.NumberUnit;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.ReadableThinkingLabels;
import com.openminis.app.config.readable.RedactedConfigValue;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.chat.SendReturnMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupsCollection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001dH\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0016J\u0012\u0010)\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020\u0007H\u0016J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001d2\u0006\u0010\"\u001a\u00020,H\u0016J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u001d2\u0006\u0010&\u001a\u00020\u0007H\u0016J\u0012\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010&\u001a\u00020\u0007H\u0002J$\u00100\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00072\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020%02H\u0002J\u0010\u00103\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0010\u00104\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0010\u00105\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0010\u00106\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0010\u00107\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0010\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020=H\u0002J\u0012\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010?\u001a\u00020\u0007H\u0002J\u0010\u0010@\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010'\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\tR\u001a\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000709X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000709X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/openminis/app/config/collections/GroupsCollection;", "Lcom/openminis/app/config/ConfigCollection;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "<init>", "(Lcom/openminis/app/data/repository/ProviderRepository;)V", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "addable", "", "getAddable", "()Z", "removable", "getRemovable", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "childIds", "", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "id", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "group", "Lcom/openminis/app/data/model/ModelGroup;", "mutate", "apply", "Lkotlin/Function1;", "nameField", "strategyField", "fallbackStrategyField", "defaultThinkingLevelField", "contextLimitField", "strategyLabels", "", "fallbackLabels", "thinkingLevelToToken", "level", "Lcom/openminis/app/data/model/ThinkingLevel;", "thinkingLevelFromToken", "token", "entriesField", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class GroupsCollection implements ConfigCollection {
    public static final int $stable = 8;
    private final Map<String, String> fallbackLabels;
    private final ProviderRepository repo;
    private final Map<String, String> strategyLabels;

    /* JADX INFO: compiled from: GroupsCollection.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ThinkingLevel.values().length];
            try {
                iArr[ThinkingLevel.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ThinkingLevel.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ThinkingLevel.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ThinkingLevel.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ThinkingLevel.XHIGH.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ThinkingLevel.MAX.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ThinkingLevel.ULTRA.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GroupsCollection(ProviderRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
        this.strategyLabels = MapsKt.mapOf(new Pair[]{TuplesKt.to("fallback", "Fallback (in order)"), TuplesKt.to("loadBalance", "Load balance")});
        this.fallbackLabels = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", "Only when the provider rejects"), TuplesKt.to("always", "Also on transient errors")});
    }

    public String getBasePath() {
        return "groups";
    }

    public String getDisplayName() {
        return "Model groups";
    }

    public String getDescription() {
        return "Named bundles of models with fallback / load-balance routing.";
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
        Iterable $this$map$iv = ((ProviderConfig) this.repo.getConfig().getValue()).getModelGroups();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelGroup it = (ModelGroup) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        return (List) destination$iv$iv;
    }

    public List<ConfigField> fields(String forId) {
        Intrinsics.checkNotNullParameter(forId, "forId");
        return group(forId) == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ConfigField[]{nameField(forId), strategyField(forId), fallbackStrategyField(forId), defaultThinkingLevelField(forId), contextLimitField(forId), entriesField(forId)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX WARN: Code duplicated, block: B:115:0x017e  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:98:0x0143  */
    public String add(ConfigValue payload) throws ConfigError.InvalidValue {
        Map obj;
        String name;
        Iterable value;
        RoutingStrategy strategy;
        FallbackStrategy fallback;
        ThinkingLevel defaultThinking;
        Integer contextLimit;
        String it;
        String it2;
        Object obj2;
        String it3;
        Object obj3;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj obj4 = payload instanceof ConfigValue.Obj ? (ConfigValue.Obj) payload : null;
        if (obj4 == null || (obj = obj4.getValue()) == null) {
            throw new ConfigError.InvalidValue("Expected JSON object");
        }
        Object obj5 = obj.get("name");
        ConfigValue.Str str = obj5 instanceof ConfigValue.Str ? (ConfigValue.Str) obj5 : null;
        if (str == null || (name = str.getValue()) == null) {
            throw new ConfigError.InvalidValue("`name` required");
        }
        if (name.length() == 0) {
            throw new ConfigError.InvalidValue("`name` required");
        }
        List members = new ArrayList();
        Object obj6 = obj.get("entries");
        ConfigValue.Arr arr = obj6 instanceof ConfigValue.Arr ? (ConfigValue.Arr) obj6 : null;
        if (arr == null || (value = arr.getValue()) == null) {
            Object obj7 = obj.get("members");
            ConfigValue.Arr arr2 = obj7 instanceof ConfigValue.Arr ? (ConfigValue.Arr) obj7 : null;
            value = arr2 != null ? arr2.getValue() : null;
        }
        Iterable entryArr = value;
        if (entryArr != null) {
            Iterable $this$forEach$iv = entryArr;
            for (Object element$iv : $this$forEach$iv) {
                ConfigValue.Str str2 = (ConfigValue) element$iv;
                ConfigValue.Str str3 = str2 instanceof ConfigValue.Str ? str2 : null;
                String s = str3 != null ? str3.getValue() : null;
                String str4 = s;
                if (!(str4 == null || str4.length() == 0)) {
                    members.add(s);
                }
            }
        }
        Object obj8 = obj.get("strategy");
        ConfigValue.Str str5 = obj8 instanceof ConfigValue.Str ? (ConfigValue.Str) obj8 : null;
        if (str5 == null || (it3 = str5.getValue()) == null) {
            strategy = RoutingStrategy.fallback;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                GroupsCollection groupsCollection = this;
                obj3 = Result.constructor-impl(RoutingStrategy.valueOf(it3));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            RoutingStrategy routingStrategy = (RoutingStrategy) obj3;
            if (routingStrategy == null) {
                strategy = RoutingStrategy.fallback;
            } else {
                strategy = routingStrategy;
            }
        }
        Object obj9 = obj.get("fallback_strategy");
        ConfigValue.Str str6 = obj9 instanceof ConfigValue.Str ? (ConfigValue.Str) obj9 : null;
        if (str6 == null || (it2 = str6.getValue()) == null) {
            fallback = FallbackStrategy.default;
        } else {
            try {
                Result.Companion companion3 = Result.Companion;
                GroupsCollection groupsCollection2 = this;
                obj2 = Result.constructor-impl(FallbackStrategy.valueOf(it2));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            FallbackStrategy fallbackStrategy = (FallbackStrategy) obj2;
            if (fallbackStrategy == null) {
                fallback = FallbackStrategy.default;
            } else {
                fallback = fallbackStrategy;
            }
        }
        Object obj10 = obj.get("default_thinking_level");
        ConfigValue.Str str7 = obj10 instanceof ConfigValue.Str ? (ConfigValue.Str) obj10 : null;
        if (str7 == null || (it = str7.getValue()) == null) {
            defaultThinking = null;
        } else {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                defaultThinking = thinkingLevelFromToken(it);
            } else {
                defaultThinking = null;
            }
        }
        Object obj11 = obj.get("context_limit_tokens");
        ConfigValue.Int r0 = obj11 instanceof ConfigValue.Int ? (ConfigValue.Int) obj11 : null;
        if (r0 != null) {
            Integer numValueOf = Integer.valueOf(r0.getValue());
            contextLimit = numValueOf.intValue() > 0 ? numValueOf : null;
        } else {
            contextLimit = null;
        }
        ModelGroup g = new ModelGroup((String) null, name, members, strategy, fallback, defaultThinking, contextLimit, (Integer) null, 129, (DefaultConstructorMarker) null);
        this.repo.addGroup(g);
        return g.getId();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public void remove(String id) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(id, "id");
        if (group(id) == null) {
            throw new ConfigError.UnknownPath("groups." + id);
        }
        this.repo.removeGroup(id);
    }

    public String getReadableSubjectFormat() {
        return "Group “%1$@” – %2$@";
    }

    public String entityLabel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ModelGroup modelGroupGroup = group(id);
        if (modelGroupGroup != null) {
            return modelGroupGroup.getName();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    public List<ReadableLine> readableForAdd(RedactedConfigValue payload) {
        Map d;
        String name;
        List entries;
        Iterable value;
        String p0;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj value2 = payload.getValue();
        ConfigValue.Obj obj = value2 instanceof ConfigValue.Obj ? value2 : null;
        if (obj == null || (d = obj.getValue()) == null) {
            return CollectionsKt.emptyList();
        }
        Object obj2 = d.get("name");
        ConfigValue.Str str = obj2 instanceof ConfigValue.Str ? (ConfigValue.Str) obj2 : null;
        if (str == null || (name = str.getValue()) == null) {
            name = "?";
        }
        ConfigValue configValue = (ConfigValue) d.get("entries");
        if (configValue == null) {
            configValue = (ConfigValue) d.get("members");
        }
        ConfigValue.Arr arr = configValue instanceof ConfigValue.Arr ? (ConfigValue.Arr) configValue : null;
        if (arr == null || (value = arr.getValue()) == null) {
            entries = null;
        } else {
            Iterable $this$mapNotNull$iv = value;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                ConfigValue.Str str2 = (ConfigValue) element$iv$iv$iv;
                ConfigValue.Str str3 = str2 instanceof ConfigValue.Str ? str2 : null;
                if (str3 == null || (p0 = str3.getValue()) == null) {
                    p0 = null;
                } else if (!(p0.length() > 0)) {
                    p0 = null;
                }
                if (p0 != null) {
                    destination$iv$iv.add(p0);
                }
            }
            entries = (List) destination$iv$iv;
        }
        if (entries == null) {
            entries = CollectionsKt.emptyList();
        }
        List<ReadableLine> listMutableListOf = CollectionsKt.mutableListOf(new ReadableLine[]{new ReadableLine("Create group “%1$@” with %2$@ models", CollectionsKt.listOf(new ReadableArg.Text[]{new ReadableArg.Text(name), new ReadableArg.Text(String.valueOf(entries.size()))}))});
        String it = (String) CollectionsKt.firstOrNull(entries);
        if (it != null) {
            listMutableListOf.add(new ReadableLine("Primary model: %@", CollectionsKt.listOf(ConfigRefResolver.INSTANCE.name(ConfigRefKind.ModelEntry.INSTANCE, it))));
        }
        return listMutableListOf;
    }

    public List<ReadableLine> readableForRemove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ModelGroup g = group(id);
        return g == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ReadableLine("Delete group “%1$@” (%2$@ models)", CollectionsKt.listOf(new ReadableArg.Text[]{new ReadableArg.Text(g.getName()), new ReadableArg.Text(String.valueOf(g.getMemberEntryIds().size()))})));
    }

    private final ModelGroup group(String id) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = ((ProviderConfig) this.repo.getConfig().getValue()).getModelGroups();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ModelGroup it2 = (ModelGroup) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ModelGroup) element$iv;
            }
        }
        element$iv = null;
        return (ModelGroup) element$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    private final void mutate(String id, Function1<? super ModelGroup, Unit> apply) throws ConfigError.UnknownPath {
        ModelGroup published = group(id);
        if (published == null) {
            throw new ConfigError.UnknownPath("groups." + id);
        }
        ModelGroup draft = ModelGroup.copy$default(published, (String) null, (String) null, CollectionsKt.toMutableList(published.getMemberEntryIds()), (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 251, (Object) null);
        apply.invoke(draft);
        this.repo.updateGroup(draft);
    }

    private final ConfigField nameField(final String id) {
        return new ClosureField("groups." + id + ".name", "Name", "User-visible label.", new ConfigSchema.Str(200, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Text(0, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda1
            public final Object invoke() {
                return GroupsCollection.nameField$lambda$12(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return GroupsCollection.nameField$lambda$14(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue nameField$lambda$12(GroupsCollection this$0, String $id) {
        ModelGroup g = this$0.group($id);
        return g == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(g.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit nameField$lambda$14(GroupsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        final String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return GroupsCollection.nameField$lambda$14$lambda$13(s, (ModelGroup) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nameField$lambda$14$lambda$13(String $s, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setName($s);
        return Unit.INSTANCE;
    }

    private final ConfigField strategyField(final String id) {
        return new ClosureField("groups." + id + ".strategy", "Routing strategy", "fallback (try in order) / loadBalance (distribute).", new ConfigSchema.StrEnum(CollectionsKt.listOf(new String[]{"fallback", "loadBalance"})), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(this.strategyLabels), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda16
            public final Object invoke() {
                return GroupsCollection.strategyField$lambda$15(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda17
            public final Object invoke(Object obj) {
                return GroupsCollection.strategyField$lambda$18(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue strategyField$lambda$15(GroupsCollection this$0, String $id) {
        ModelGroup g = this$0.group($id);
        return g == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(g.getStrategy().name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit strategyField$lambda$18(GroupsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch {
        String s;
        Object obj;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(RoutingStrategy.valueOf(s));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        final RoutingStrategy parsed = (RoutingStrategy) (Result.isFailure-impl(obj) ? null : obj);
        if (parsed == null) {
            throw new ConfigError.InvalidValue("Unknown strategy");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda13
            public final Object invoke(Object obj2) {
                return GroupsCollection.strategyField$lambda$18$lambda$17(parsed, (ModelGroup) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit strategyField$lambda$18$lambda$17(RoutingStrategy $parsed, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setStrategy($parsed);
        return Unit.INSTANCE;
    }

    private final ConfigField fallbackStrategyField(final String id) {
        return new ClosureField("groups." + id + ".fallbackStrategy", "Fallback policy", "default (only on rate limiting / 5xx) / always (also on transient errors).", new ConfigSchema.StrEnum(CollectionsKt.listOf(new String[]{"default", "always"})), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(this.fallbackLabels), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda7
            public final Object invoke() {
                return GroupsCollection.fallbackStrategyField$lambda$19(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return GroupsCollection.fallbackStrategyField$lambda$22(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue fallbackStrategyField$lambda$19(GroupsCollection this$0, String $id) {
        ModelGroup g = this$0.group($id);
        return g == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(g.getFallbackStrategy().name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit fallbackStrategyField$lambda$22(GroupsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch {
        String s;
        Object obj;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(FallbackStrategy.valueOf(s));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        final FallbackStrategy parsed = (FallbackStrategy) (Result.isFailure-impl(obj) ? null : obj);
        if (parsed == null) {
            throw new ConfigError.InvalidValue("Unknown fallback strategy");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda12
            public final Object invoke(Object obj2) {
                return GroupsCollection.fallbackStrategyField$lambda$22$lambda$21(parsed, (ModelGroup) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fallbackStrategyField$lambda$22$lambda$21(FallbackStrategy $parsed, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setFallbackStrategy($parsed);
        return Unit.INSTANCE;
    }

    private final ConfigField defaultThinkingLevelField(final String id) {
        return new ClosureField("groups." + id + ".defaultThinkingLevel", "Default thinking level", "Applied to new sessions bound to this group. Empty = off.", new ConfigSchema.StrEnum(CollectionsKt.listOf(new String[]{"", "off", "low", "medium", "high", "xhigh"})), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(ReadableThinkingLabels.INSTANCE.getWithNotSet()), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda0
            public final Object invoke() {
                return GroupsCollection.defaultThinkingLevelField$lambda$24(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return GroupsCollection.defaultThinkingLevelField$lambda$26(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue defaultThinkingLevelField$lambda$24(GroupsCollection this$0, String $id) {
        String strThinkingLevelToToken;
        ModelGroup g = this$0.group($id);
        if (g == null) {
            return ConfigValue.Null.INSTANCE;
        }
        ThinkingLevel it = g.getDefaultThinkingLevel();
        if (it == null || (strThinkingLevelToToken = this$0.thinkingLevelToToken(it)) == null) {
            strThinkingLevelToToken = "";
        }
        return new ConfigValue.Str(strThinkingLevelToToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit defaultThinkingLevelField$lambda$26(final GroupsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        final String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return GroupsCollection.defaultThinkingLevelField$lambda$26$lambda$25(s, this$0, (ModelGroup) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit defaultThinkingLevelField$lambda$26$lambda$25(String $s, GroupsCollection this$0, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setDefaultThinkingLevel($s.length() == 0 ? null : this$0.thinkingLevelFromToken($s));
        return Unit.INSTANCE;
    }

    private final ConfigField contextLimitField(final String id) {
        return new ClosureField("groups." + id + ".contextLimitTokens", "Context limit (tokens)", "0 = no limit (use model's native context window).", new ConfigSchema.Int(0, 4000000), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Number(NumberUnit.TOKENS, "No limit"), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda5
            public final Object invoke() {
                return GroupsCollection.contextLimitField$lambda$27(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return GroupsCollection.contextLimitField$lambda$29(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue contextLimitField$lambda$27(GroupsCollection this$0, String $id) {
        ModelGroup g = this$0.group($id);
        if (g == null) {
            return ConfigValue.Null.INSTANCE;
        }
        Integer contextLimitTokens = g.getContextLimitTokens();
        return new ConfigValue.Int(contextLimitTokens != null ? contextLimitTokens.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit contextLimitField$lambda$29(GroupsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Int r0 = v instanceof ConfigValue.Int ? (ConfigValue.Int) v : null;
        if (r0 == null) {
            throw new ConfigError.TypeMismatch("int");
        }
        final int i = r0.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return GroupsCollection.contextLimitField$lambda$29$lambda$28(i, (ModelGroup) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contextLimitField$lambda$29$lambda$28(int $i, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setContextLimitTokens($i == 0 ? null : Integer.valueOf($i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String thinkingLevelToToken(ThinkingLevel level) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                return "off";
            case 2:
                return "low";
            case 3:
                return "medium";
            case 4:
                return "high";
            case 5:
                return "xhigh";
            case 6:
                return "max";
            case 7:
                return "ultra";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ThinkingLevel thinkingLevelFromToken(String token) {
        switch (token.hashCode()) {
            case -1078030475:
                if (token.equals("medium")) {
                    return ThinkingLevel.MEDIUM;
                }
                return null;
            case 107348:
                if (token.equals("low")) {
                    return ThinkingLevel.LOW;
                }
                return null;
            case 107876:
                if (token.equals("max")) {
                    return ThinkingLevel.MAX;
                }
                return null;
            case 109935:
                if (token.equals("off")) {
                    return ThinkingLevel.OFF;
                }
                return null;
            case 3202466:
                if (token.equals("high")) {
                    return ThinkingLevel.HIGH;
                }
                return null;
            case 111384492:
                if (token.equals("ultra")) {
                    return ThinkingLevel.ULTRA;
                }
                return null;
            case 114024986:
                if (token.equals("xhigh")) {
                    return ThinkingLevel.XHIGH;
                }
                return null;
            default:
                return null;
        }
    }

    private final ConfigField entriesField(final String id) {
        return new ClosureField("groups." + id + ".entries", "Entries", "Ordered list of model entry UUIDs.", new ConfigSchema.Array(new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null)), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.RefList(ConfigRefKind.ModelEntry.INSTANCE, true), "Models"), new Function0() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda10
            public final Object invoke() {
                return GroupsCollection.entriesField$lambda$31(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return GroupsCollection.entriesField$lambda$35(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue entriesField$lambda$31(GroupsCollection this$0, String $id) {
        ModelGroup g = this$0.group($id);
        if (g == null) {
            return ConfigValue.Null.INSTANCE;
        }
        Iterable $this$map$iv = g.getMemberEntryIds();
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
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit entriesField$lambda$35(GroupsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch {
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
        final List<String> ids = (List) destination$iv$iv;
        Iterable $this$map$iv = ((ProviderConfig) this$0.repo.getConfig().getValue()).getModelEntries();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry it = (ModelEntry) item$iv$iv;
            destination$iv$iv2.add(it.getId());
        }
        Set valid = CollectionsKt.toSet((List) destination$iv$iv2);
        for (String eid : ids) {
            if (!valid.contains(eid)) {
                throw new ConfigError.InvalidValue("Unknown model entry uuid: " + eid);
            }
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.GroupsCollection$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return GroupsCollection.entriesField$lambda$35$lambda$34(ids, (ModelGroup) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit entriesField$lambda$35$lambda$34(List $ids, ModelGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.getMemberEntryIds().clear();
        it.getMemberEntryIds().addAll($ids);
        return Unit.INSTANCE;
    }
}

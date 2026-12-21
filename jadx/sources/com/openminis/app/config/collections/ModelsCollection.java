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
import com.openminis.app.config.readable.ConfigRefKind;
import com.openminis.app.config.readable.ConfigRefResolver;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.NumberUnit;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.RedactedConfigValue;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.SendReturnMode;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ModelsCollection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0001]B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070 H\u0016J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0 2\u0006\u0010#\u001a\u00020\u0007H\u0016J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0007H\u0016J\u0012\u0010,\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u0002000 2\u0006\u0010%\u001a\u000201H\u0016J\u0016\u00102\u001a\b\u0012\u0004\u0012\u0002000 2\u0006\u0010)\u001a\u00020\u0007H\u0016J\u0012\u00103\u001a\u0004\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020\u0007H\u0002J$\u00104\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00072\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d06H\u0002J\u0010\u00107\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u00108\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u00109\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010:\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010;\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010<\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00070 2\u0006\u0010A\u001a\u00020\u001dH\u0002J&\u0010B\u001a\u00020(2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070D2\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0007H\u0002J.\u0010G\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070 H\u0002J\u0010\u0010J\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010K\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002Jb\u0010L\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020P2\u0014\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0006\u0012\u0004\u0018\u00010P062\u001a\u0010S\u001a\u0016\u0012\u0004\u0012\u00020R\u0012\u0006\u0012\u0004\u0018\u00010P\u0012\u0004\u0012\u00020R0TH\u0002J\u0010\u0010U\u001a\u00020\u00072\u0006\u0010V\u001a\u00020PH\u0002J\u0010\u0010W\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010X\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010Y\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010Z\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010[\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010\\\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010*\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\tR\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070?X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/openminis/app/config/collections/ModelsCollection;", "Lcom/openminis/app/config/ConfigCollection;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "<init>", "(Lcom/openminis/app/data/repository/ProviderRepository;)V", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "addable", "", "getAddable", "()Z", "removable", "getRemovable", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "lookup", "Lcom/openminis/app/data/model/ModelEntry;", "idOrSegment", "childIds", "", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "id", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "modalityLabels", "", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "entry", "mutate", "apply", "Lkotlin/Function1;", "providerInstanceId", "modelId", "isCustom", "displayNameField", "maxOutputTokensField", "isHiddenField", "modalityNamesInOrder", "allowedModalities", "", "effectiveModalities", "e", "appendDirectional", "out", "", "raw", "direction", "decodeModalitiesOverride", "Lkotlin/Pair;", "names", "modalitiesField", "modalitiesOverrideField", "samplingField", "leaf", "what", "max", "", "get", "Lcom/openminis/app/data/model/ModelOverrides;", "set", "Lkotlin/Function2;", "trimNumber", "d", "temperatureField", "topPField", "contextWindowField", "contextWindowOverrideField", "supportsToolsField", "supportsVisionField", "Companion", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ModelsCollection implements ConfigCollection {
    private final Set<String> allowedModalities;
    private final Map<String, String> modalityLabels;
    private final List<String> modalityNamesInOrder;
    private final ProviderRepository repo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ModelsCollection(ProviderRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
        this.modalityLabels = MapsKt.mapOf(new Pair[]{TuplesKt.to("text_input", "Text input"), TuplesKt.to("text_output", "Text output"), TuplesKt.to("image_input", "Image input"), TuplesKt.to("pdf_input", "PDF input"), TuplesKt.to("audio_input", "Audio input"), TuplesKt.to("video_input", "Video input"), TuplesKt.to("image_output", "Image output"), TuplesKt.to("audio_output", "Audio output"), TuplesKt.to("video_output", "Video output")});
        this.modalityNamesInOrder = CollectionsKt.listOf(new String[]{"text_input", "text_output", "image_input", "pdf_input", "audio_input", "video_input", "image_output", "audio_output", "video_output"});
        this.allowedModalities = CollectionsKt.toSet(this.modalityNamesInOrder);
    }

    public String getBasePath() {
        return "models";
    }

    public String getDisplayName() {
        return "LLM models";
    }

    public String getDescription() {
        return "Per-model overrides (display name, max output tokens, hidden flag, modalities, context window) and custom-model add/remove.";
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

    /* JADX INFO: renamed from: com.openminis.app.config.collections.ModelsCollection$lookup$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsCollection.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, ModelEntry> {
        AnonymousClass1(Object obj) {
            super(1, obj, ModelsCollection.class, "entry", "entry(Ljava/lang/String;)Lcom/openminis/app/data/model/ModelEntry;", 0);
        }

        public final ModelEntry invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ModelsCollection) this.receiver).entry(p0);
        }
    }

    private final ModelEntry lookup(String idOrSegment) {
        return (ModelEntry) INSTANCE.lookupIn$app_githubDebug(idOrSegment, new AnonymousClass1(this));
    }

    public List<String> childIds() {
        Iterable $this$map$iv = ((ProviderConfig) this.repo.getConfig().getValue()).getModelEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry it = (ModelEntry) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        return (List) destination$iv$iv;
    }

    public List<ConfigField> fields(String forId) {
        String id;
        Intrinsics.checkNotNullParameter(forId, "forId");
        ModelEntry modelEntryLookup = lookup(forId);
        return (modelEntryLookup == null || (id = modelEntryLookup.getId()) == null) ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ConfigField[]{providerInstanceId(id), modelId(id), isCustom(id), displayNameField(id), maxOutputTokensField(id), isHiddenField(id), modalitiesField(id), modalitiesOverrideField(id), contextWindowField(id), contextWindowOverrideField(id), supportsToolsField(id), supportsVisionField(id), temperatureField(id), topPField(id)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$AlreadyExists */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x0129  */
    /* JADX WARN: Code duplicated, block: B:98:0x0152  */
    public String add(ConfigValue payload) throws ConfigError.InvalidValue, ConfigError.AlreadyExists {
        Map obj;
        String instanceId;
        String modelIdStr;
        Object element$iv;
        String displayName;
        Integer contextWindow;
        Integer maxOut;
        String it;
        ModelEntry it2;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj obj2 = payload instanceof ConfigValue.Obj ? (ConfigValue.Obj) payload : null;
        if (obj2 == null || (obj = obj2.getValue()) == null) {
            throw new ConfigError.InvalidValue("Expected JSON object");
        }
        Object obj3 = obj.get("instance_id");
        ConfigValue.Str str = obj3 instanceof ConfigValue.Str ? (ConfigValue.Str) obj3 : null;
        if (str == null || (instanceId = str.getValue()) == null) {
            Object obj4 = obj.get("provider_id");
            ConfigValue.Str str2 = obj4 instanceof ConfigValue.Str ? (ConfigValue.Str) obj4 : null;
            if (str2 == null) {
                throw new ConfigError.InvalidValue("`instance_id` (or `provider_id`) required");
            }
            instanceId = str2.getValue();
        }
        if (instanceId.length() == 0) {
            throw new ConfigError.InvalidValue("`instance_id` (or `provider_id`) required");
        }
        Object obj5 = obj.get("model_id");
        ConfigValue.Str str3 = obj5 instanceof ConfigValue.Str ? (ConfigValue.Str) obj5 : null;
        if (str3 == null || (modelIdStr = str3.getValue()) == null) {
            throw new ConfigError.InvalidValue("`model_id` required");
        }
        if (modelIdStr.length() == 0) {
            throw new ConfigError.InvalidValue("`model_id` required");
        }
        if (this.repo.instance(instanceId) == null) {
            throw new ConfigError.InvalidValue("No provider instance with id " + instanceId);
        }
        Iterable $this$firstOrNull$iv = ((ProviderConfig) this.repo.getConfig().getValue()).getModelEntries();
        Iterator it3 = $this$firstOrNull$iv.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
            it2 = (ModelEntry) element$iv;
        } while (!(Intrinsics.areEqual(it2.getProviderInstanceId(), instanceId) && Intrinsics.areEqual(it2.getBaseModel().getId(), modelIdStr)));
        ModelEntry duplicate = (ModelEntry) element$iv;
        if (duplicate != null) {
            throw new ConfigError.AlreadyExists("Model '" + modelIdStr + "' already exists on provider '" + instanceId + "' (entry id " + duplicate.getId() + ").");
        }
        Object obj6 = obj.get("display_name");
        ConfigValue.Str str4 = obj6 instanceof ConfigValue.Str ? (ConfigValue.Str) obj6 : null;
        if (str4 == null || (it = str4.getValue()) == null) {
            displayName = modelIdStr;
        } else {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it == null) {
                displayName = modelIdStr;
            } else {
                displayName = it;
            }
        }
        Object obj7 = obj.get("context_window");
        ConfigValue.Int r6 = obj7 instanceof ConfigValue.Int ? (ConfigValue.Int) obj7 : null;
        if (r6 != null) {
            Integer numValueOf = Integer.valueOf(r6.getValue());
            int it4 = numValueOf.intValue();
            int it5 = it4 > 0 ? 1 : 0;
            if (it5 != 0) {
                contextWindow = numValueOf;
            } else {
                contextWindow = null;
            }
        } else {
            contextWindow = null;
        }
        Object obj8 = obj.get("max_output_tokens");
        ConfigValue.Int r7 = obj8 instanceof ConfigValue.Int ? (ConfigValue.Int) obj8 : null;
        if (r7 != null) {
            Integer numValueOf2 = Integer.valueOf(r7.getValue());
            int it6 = numValueOf2.intValue();
            if (it6 > 0) {
                maxOut = numValueOf2;
            } else {
                maxOut = null;
            }
        } else {
            maxOut = null;
        }
        Object obj9 = obj.get("supports_reasoning");
        ConfigValue.Bool bool = obj9 instanceof ConfigValue.Bool ? (ConfigValue.Bool) obj9 : null;
        Boolean supportsReasoning = bool != null ? Boolean.valueOf(bool.getValue()) : null;
        LLMModel model = new LLMModel(modelIdStr, displayName, instanceId, contextWindow, maxOut, (Boolean) null, supportsReasoning, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        ModelEntry entry = new ModelEntry(instanceId, model, (ModelOverrides) null, true, false, (String) null, Long.valueOf(System.currentTimeMillis()), (Long) null, 164, (DefaultConstructorMarker) null);
        this.repo.addEntry(entry);
        return entry.getId();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public void remove(String id) throws ConfigError.UnknownPath, ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(id, "id");
        ModelEntry entry = lookup(id);
        if (entry == null) {
            throw new ConfigError.UnknownPath("models." + id);
        }
        if (!entry.isCustom()) {
            throw new ConfigError.PermissionDenied("Only custom-added models can be removed; use `set models." + entry.getId() + ".isHidden true` for API-reported models");
        }
        this.repo.removeEntry(entry.getId());
    }

    public String getReadableSubjectFormat() {
        return "Model %1$@ – %2$@";
    }

    public String entityLabel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ModelEntry it = lookup(id);
        if (it != null) {
            return ConfigRefResolver.INSTANCE.getNames().modelEntryLabel(it.getId());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    public List<ReadableLine> readableForAdd(RedactedConfigValue payload) {
        Map d;
        String modelId;
        String name;
        ReadableArg text;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj value = payload.getValue();
        ConfigValue.Obj obj = value instanceof ConfigValue.Obj ? value : null;
        if (obj == null || (d = obj.getValue()) == null) {
            return CollectionsKt.emptyList();
        }
        Object obj2 = d.get("model_id");
        ConfigValue.Str str = obj2 instanceof ConfigValue.Str ? (ConfigValue.Str) obj2 : null;
        if (str == null || (modelId = str.getValue()) == null) {
            modelId = "?";
        }
        Object obj3 = d.get("display_name");
        ConfigValue.Str str2 = obj3 instanceof ConfigValue.Str ? (ConfigValue.Str) obj3 : null;
        if (str2 == null || (name = str2.getValue()) == null) {
            name = modelId;
        } else {
            if (!(name.length() > 0)) {
                name = null;
            }
            if (name == null) {
                name = modelId;
            }
        }
        ConfigValue configValue = (ConfigValue) d.get("instance_id");
        if (configValue == null) {
            configValue = (ConfigValue) d.get("provider_id");
        }
        ConfigValue.Str str3 = configValue instanceof ConfigValue.Str ? (ConfigValue.Str) configValue : null;
        String instance = str3 != null ? str3.getValue() : null;
        if (instance != null) {
            String it = instance;
            text = ConfigRefResolver.INSTANCE.name(ConfigRefKind.ProviderInstance.INSTANCE, it);
            if (text == null) {
                text = new ReadableArg.Text("?");
            }
        } else {
            text = new ReadableArg.Text("?");
        }
        ReadableArg provider = text;
        return CollectionsKt.listOf(new ReadableLine("Add custom model %1$@ to “%2$@”", CollectionsKt.listOf(new ReadableArg[]{new ReadableArg.Text(name), provider})));
    }

    public List<ReadableLine> readableForRemove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ModelEntry e = lookup(id);
        if (e == null) {
            return CollectionsKt.emptyList();
        }
        String label = ConfigRefResolver.INSTANCE.getNames().modelEntryLabel(e.getId());
        if (label == null) {
            String displayName = e.getModel().getDisplayName();
            if (displayName.length() == 0) {
                displayName = e.getBaseModel().getId();
            }
            label = displayName;
        }
        List<ReadableLine> listMutableListOf = CollectionsKt.mutableListOf(new ReadableLine[]{new ReadableLine("Delete custom model %@", CollectionsKt.listOf(new ReadableArg.Text(label)))});
        Iterable groups = ConfigRefResolver.INSTANCE.getNames().groupsContaining(e.getId());
        if (!((Collection) groups).isEmpty()) {
            Iterable $this$map$iv = groups;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(new ReadableArg.Text(it));
            }
            listMutableListOf.add(new ReadableLine("It is also in: %@", CollectionsKt.listOf(new ReadableArg.Items((List) destination$iv$iv))));
        }
        return listMutableListOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModelEntry entry(String id) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = ((ProviderConfig) this.repo.getConfig().getValue()).getModelEntries();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ModelEntry it2 = (ModelEntry) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ModelEntry) element$iv;
            }
        }
        element$iv = null;
        return (ModelEntry) element$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    private final void mutate(String id, Function1<? super ModelEntry, ModelEntry> apply) throws ConfigError.UnknownPath {
        ModelEntry e = lookup(id);
        if (e == null) {
            throw new ConfigError.UnknownPath("models." + id);
        }
        this.repo.updateEntry((ModelEntry) apply.invoke(e));
    }

    private final ConfigField providerInstanceId(final String id) {
        return new ReadOnlyField("models." + id + ".providerInstanceId", "Provider instance", "Owning provider instance (read-only).", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda31
            public final Object invoke() {
                return ModelsCollection.providerInstanceId$lambda$11(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue providerInstanceId$lambda$11(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(e.getProviderInstanceId());
    }

    private final ConfigField modelId(final String id) {
        return new ReadOnlyField("models." + id + ".modelId", "Model id", "API model identifier (read-only).", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda29
            public final Object invoke() {
                return ModelsCollection.modelId$lambda$12(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue modelId$lambda$12(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(e.getBaseModel().getId());
    }

    private final ConfigField isCustom(final String id) {
        return new ReadOnlyField("models." + id + ".isCustom", "Is custom", "True for entries created via `models add`; false for API-reported.", ConfigSchema.Bool.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda18
            public final Object invoke() {
                return ModelsCollection.isCustom$lambda$13(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue isCustom$lambda$13(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(e.isCustom());
    }

    private final ConfigField displayNameField(final String id) {
        return new ClosureField("models." + id + ".displayName", "Display name", "User-visible label override. Empty restores the API default.", new ConfigSchema.Str(200, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Text(0, "Default", 1, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda15
            public final Object invoke() {
                return ModelsCollection.displayNameField$lambda$14(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda16
            public final Object invoke(Object obj) {
                return ModelsCollection.displayNameField$lambda$16(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue displayNameField$lambda$14(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        if (e == null) {
            return ConfigValue.Null.INSTANCE;
        }
        String displayName = e.getOverrides().getDisplayName();
        if (displayName == null) {
            displayName = e.getBaseModel().getDisplayName();
        }
        return new ConfigValue.Str(displayName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit displayNameField$lambda$16(ModelsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        final String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return ModelsCollection.displayNameField$lambda$16$lambda$15(s, (ModelEntry) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry displayNameField$lambda$16$lambda$15(String $s, ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String newOverride = (($s.length() == 0) || Intrinsics.areEqual($s, e.getBaseModel().getDisplayName())) ? null : $s;
        return ModelEntry.copy$default(e, (String) null, (LLMModel) null, ModelOverrides.copy$default(e.getOverrides(), newOverride, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2046, (Object) null), false, false, (String) null, (Long) null, (Long) null, 251, (Object) null);
    }

    private final ConfigField maxOutputTokensField(final String id) {
        return new ClosureField("models." + id + ".maxOutputTokens", "Max output tokens", "Override the API-reported max. 0 restores the default.", new ConfigSchema.Int(0, 1000000), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Number(NumberUnit.TOKENS, "Default"), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda19
            public final Object invoke() {
                return ModelsCollection.maxOutputTokensField$lambda$17(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda20
            public final Object invoke(Object obj) {
                return ModelsCollection.maxOutputTokensField$lambda$19(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue maxOutputTokensField$lambda$17(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        if (e == null) {
            return ConfigValue.Null.INSTANCE;
        }
        Integer maxOutputTokens = e.getOverrides().getMaxOutputTokens();
        return new ConfigValue.Int((maxOutputTokens == null && (maxOutputTokens = e.getBaseModel().getMaxOutputTokens()) == null) ? 0 : maxOutputTokens.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit maxOutputTokensField$lambda$19(ModelsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Int r0 = v instanceof ConfigValue.Int ? (ConfigValue.Int) v : null;
        if (r0 == null) {
            throw new ConfigError.TypeMismatch("int");
        }
        final int i = r0.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda27
            public final Object invoke(Object obj) {
                return ModelsCollection.maxOutputTokensField$lambda$19$lambda$18(i, (ModelEntry) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry maxOutputTokensField$lambda$19$lambda$18(int $i, ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return ModelEntry.copy$default(e, (String) null, (LLMModel) null, ModelOverrides.copy$default(e.getOverrides(), (String) null, $i == 0 ? null : Integer.valueOf($i), (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2045, (Object) null), false, false, (String) null, (Long) null, (Long) null, 251, (Object) null);
    }

    private final ConfigField isHiddenField(final String id) {
        return new ClosureField("models." + id + ".isHidden", "Hidden", "When true, the model is excluded from pickers and agent loop.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Bool("Hidden", "Shown"), "Visibility"), new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda9
            public final Object invoke() {
                return ModelsCollection.isHiddenField$lambda$20(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return ModelsCollection.isHiddenField$lambda$22(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue isHiddenField$lambda$20(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(e.isHidden());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit isHiddenField$lambda$22(ModelsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        final boolean b = bool.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return ModelsCollection.isHiddenField$lambda$22$lambda$21(b, (ModelEntry) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry isHiddenField$lambda$22$lambda$21(boolean $b, ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ModelEntry.copy$default(it, (String) null, (LLMModel) null, (ModelOverrides) null, false, $b, (String) null, (Long) null, (Long) null, 239, (Object) null);
    }

    private final List<String> effectiveModalities(ModelEntry e) {
        List ovInputs = e.getOverrides().getInputModalities();
        List ovOutputs = e.getOverrides().getOutputModalities();
        List baseInputs = e.getBaseModel().getInputModalities();
        if (baseInputs == null) {
            baseInputs = CollectionsKt.emptyList();
        }
        List baseOutputs = e.getBaseModel().getOutputModalities();
        if (baseOutputs == null) {
            baseOutputs = CollectionsKt.emptyList();
        }
        List<String> inputs = ovInputs == null ? baseInputs : ovInputs;
        List<String> outputs = ovOutputs == null ? baseOutputs : ovOutputs;
        LinkedHashSet out = new LinkedHashSet();
        for (String m : inputs) {
            appendDirectional(out, m, "input");
        }
        for (String m2 : outputs) {
            appendDirectional(out, m2, "output");
        }
        Iterable $this$filter$iv = this.modalityNamesInOrder;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (out.contains(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    private final void appendDirectional(Set<String> out, String raw, String direction) {
        String lowerCase = raw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "text")) {
            out.add("text_" + direction);
            return;
        }
        if (Intrinsics.areEqual(lowerCase, "image")) {
            out.add("image_" + direction);
            return;
        }
        if (Intrinsics.areEqual(lowerCase, "pdf")) {
            out.add("pdf_" + direction);
            return;
        }
        if (Intrinsics.areEqual(lowerCase, "audio")) {
            out.add("audio_" + direction);
        } else if (Intrinsics.areEqual(lowerCase, "video")) {
            out.add("video_" + direction);
        } else if (this.allowedModalities.contains(lowerCase)) {
            out.add(lowerCase);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    private final Pair<List<String>, List<String>> decodeModalitiesOverride(List<String> names) throws ConfigError.InvalidValue {
        ArrayList inputs = new ArrayList();
        ArrayList outputs = new ArrayList();
        for (String n : names) {
            String low = n.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(low, "toLowerCase(...)");
            if (!this.allowedModalities.contains(low)) {
                throw new ConfigError.InvalidValue("Unknown modality '" + n + "'. Allowed: " + CollectionsKt.joinToString$default(this.modalityNamesInOrder, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            }
            if (StringsKt.endsWith$default(low, "_input", false, 2, (Object) null)) {
                inputs.add(StringsKt.removeSuffix(low, "_input"));
            } else if (StringsKt.endsWith$default(low, "_output", false, 2, (Object) null)) {
                outputs.add(StringsKt.removeSuffix(low, "_output"));
            }
        }
        return TuplesKt.to(inputs, outputs);
    }

    private final ConfigField modalitiesField(final String id) {
        return new ReadOnlyField("models." + id + ".modalities", "Modalities", "Effective modality list (override applied if set, otherwise inferred from provider / models.dev).", new ConfigSchema.Array(new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null)), (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda24
            public final Object invoke() {
                return ModelsCollection.modalitiesField$lambda$25(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue modalitiesField$lambda$25(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        if (e == null) {
            return ConfigValue.Null.INSTANCE;
        }
        Iterable $this$map$iv = this$0.effectiveModalities(e);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(new ConfigValue.Str(it));
        }
        return new ConfigValue.Arr((List) destination$iv$iv);
    }

    private final ConfigField modalitiesOverrideField(final String id) {
        return new ClosureField("models." + id + ".modalitiesOverride", "Modalities override", "User override list. Pass [] or null to clear and fall back to inferred. Allowed: text_input, text_output, image_input, pdf_input, audio_input, video_input, image_output, audio_output, video_output.", new ConfigSchema.Array(new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null)), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.StringList(false, this.modalityLabels, (Function1) null, 4, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda7
            public final Object invoke() {
                return ModelsCollection.modalitiesOverrideField$lambda$28(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return ModelsCollection.modalitiesOverrideField$lambda$34(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue modalitiesOverrideField$lambda$28(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        if (e == null) {
            return ConfigValue.Null.INSTANCE;
        }
        ModelOverrides ov = e.getOverrides();
        if (ov.getInputModalities() == null && ov.getOutputModalities() == null) {
            return new ConfigValue.Arr(CollectionsKt.emptyList());
        }
        LinkedHashSet out = new LinkedHashSet();
        List<String> inputModalities = ov.getInputModalities();
        if (inputModalities == null) {
            inputModalities = CollectionsKt.emptyList();
        }
        for (String m : inputModalities) {
            this$0.appendDirectional(out, m, "input");
        }
        List<String> outputModalities = ov.getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        for (String m2 : outputModalities) {
            this$0.appendDirectional(out, m2, "output");
        }
        Iterable $this$filter$iv = this$0.modalityNamesInOrder;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (out.contains(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            destination$iv$iv2.add(new ConfigValue.Str(it2));
        }
        return new ConfigValue.Arr((List) destination$iv$iv2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit modalitiesOverrideField$lambda$34(ModelsCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch {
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
        List names = (List) destination$iv$iv;
        if (names.isEmpty()) {
            this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda13
                public final Object invoke(Object obj) {
                    return ModelsCollection.modalitiesOverrideField$lambda$34$lambda$30((ModelEntry) obj);
                }
            });
            return Unit.INSTANCE;
        }
        Pair<List<String>, List<String>> pairDecodeModalitiesOverride = this$0.decodeModalitiesOverride(names);
        final List inputs = (List) pairDecodeModalitiesOverride.component1();
        final List outputs = (List) pairDecodeModalitiesOverride.component2();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return ModelsCollection.modalitiesOverrideField$lambda$34$lambda$33(inputs, outputs, (ModelEntry) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry modalitiesOverrideField$lambda$34$lambda$30(ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return ModelEntry.copy$default(e, (String) null, (LLMModel) null, ModelOverrides.copy$default(e.getOverrides(), (String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 1999, (Object) null), false, false, (String) null, (Long) null, (Long) null, 251, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry modalitiesOverrideField$lambda$34$lambda$33(List $inputs, List $outputs, ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ModelOverrides overrides = e.getOverrides();
        List list = $inputs;
        List list2 = null;
        if (list.isEmpty()) {
            list = null;
        }
        List list3 = list;
        List list4 = $outputs;
        if (!list4.isEmpty()) {
            list2 = list4;
        }
        return ModelEntry.copy$default(e, (String) null, (LLMModel) null, ModelOverrides.copy$default(overrides, (String) null, (Integer) null, (Integer) null, (Boolean) null, list3, list2, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 1999, (Object) null), false, false, (String) null, (Long) null, (Long) null, 251, (Object) null);
    }

    private final ConfigField samplingField(final String id, String leaf, String displayName, String what, double max, final Function1<? super ModelOverrides, Double> get, final Function2<? super ModelOverrides, ? super Double, ModelOverrides> set) {
        return new ClosureField("models." + id + "." + leaf, displayName, what + " 0.0.." + max + ", or null to clear the override (the provider's default applies and the parameter is not sent). Some models reject or ignore it (reasoning models often require the default).", new ConfigSchema.Optional(new ConfigSchema.Double(Double.valueOf(0.0d), Double.valueOf(max))), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Custom(new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return ModelsCollection.samplingField$lambda$35(this.f$0, (ConfigValue) obj);
            }
        }), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda22
            public final Object invoke() {
                return ModelsCollection.samplingField$lambda$37(this.f$0, id, get);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda25
            public final Object invoke(Object obj) {
                return ModelsCollection.samplingField$lambda$39(this.f$0, id, set, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReadableArg samplingField$lambda$35(ModelsCollection this$0, ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v instanceof ConfigValue.Double) {
            return new ReadableArg.Text(this$0.trimNumber(((ConfigValue.Double) v).getValue()));
        }
        return v instanceof ConfigValue.Int ? new ReadableArg.Text(String.valueOf(((ConfigValue.Int) v).getValue())) : new ReadableArg.Key("Not set");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue samplingField$lambda$37(ModelsCollection this$0, String $id, Function1 $get) {
        Double d;
        ModelEntry e = this$0.entry($id);
        if (e != null && (d = (Double) $get.invoke(e.getOverrides())) != null) {
            double it = d.doubleValue();
            return new ConfigValue.Double(it);
        }
        return ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit samplingField$lambda$39(ModelsCollection this$0, String $id, final Function2 $set, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        final Double d;
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, ConfigValue.Null.INSTANCE)) {
            d = null;
        } else if (v instanceof ConfigValue.Double) {
            d = Double.valueOf(((ConfigValue.Double) v).getValue());
        } else {
            if (!(v instanceof ConfigValue.Int)) {
                throw new ConfigError.TypeMismatch("double or null");
            }
            d = Double.valueOf(((ConfigValue.Int) v).getValue());
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda30
            public final Object invoke(Object obj) {
                return ModelsCollection.samplingField$lambda$39$lambda$38($set, d, (ModelEntry) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry samplingField$lambda$39$lambda$38(Function2 $set, Double $d, ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return ModelEntry.copy$default(e, (String) null, (LLMModel) null, (ModelOverrides) $set.invoke(e.getOverrides(), $d), false, false, (String) null, (Long) null, (Long) null, 251, (Object) null);
    }

    private final String trimNumber(double d) {
        String plainString = ModelsCollection$$ExternalSyntheticBackportWithForwarding0.m(new BigDecimal(d).setScale(3, RoundingMode.HALF_UP)).toPlainString();
        Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
        return plainString;
    }

    private final ConfigField temperatureField(String id) {
        return samplingField(id, "temperatureOverride", "Temperature", "Sampling temperature sent with every request to this model.", 2.0d, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ModelsCollection.temperatureField$lambda$40((ModelOverrides) obj);
            }
        }, new Function2() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2) {
                return ModelsCollection.temperatureField$lambda$41((ModelOverrides) obj, (Double) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Double temperatureField$lambda$40(ModelOverrides it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTemperature();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelOverrides temperatureField$lambda$41(ModelOverrides o, Double d) {
        Intrinsics.checkNotNullParameter(o, "o");
        return ModelOverrides.copy$default(o, (String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, d, (Double) null, (Map) null, (JsonObject) null, 1919, (Object) null);
    }

    private final ConfigField topPField(String id) {
        return samplingField(id, "topPOverride", "Top P", "Nucleus-sampling top_p sent with every request to this model.", 1.0d, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return ModelsCollection.topPField$lambda$42((ModelOverrides) obj);
            }
        }, new Function2() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda6
            public final Object invoke(Object obj, Object obj2) {
                return ModelsCollection.topPField$lambda$43((ModelOverrides) obj, (Double) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Double topPField$lambda$42(ModelOverrides it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelOverrides topPField$lambda$43(ModelOverrides o, Double d) {
        Intrinsics.checkNotNullParameter(o, "o");
        return ModelOverrides.copy$default(o, (String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, d, (Map) null, (JsonObject) null, 1791, (Object) null);
    }

    private final ConfigField contextWindowField(final String id) {
        return new ReadOnlyField("models." + id + ".contextWindow", "Context window (tokens)", "Effective context window in tokens (override applied if set, otherwise from models.dev / provider API).", new ConfigSchema.Int((Integer) null, (Integer) null, 3, (DefaultConstructorMarker) null), (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda17
            public final Object invoke() {
                return ModelsCollection.contextWindowField$lambda$44(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue contextWindowField$lambda$44(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        if (e == null) {
            return ConfigValue.Null.INSTANCE;
        }
        Integer contextWindow = e.getOverrides().getContextWindow();
        int effective = (contextWindow == null && (contextWindow = e.getBaseModel().getContextWindow()) == null) ? 0 : contextWindow.intValue();
        return new ConfigValue.Int(effective);
    }

    private final ConfigField contextWindowOverrideField(final String id) {
        return new ClosureField("models." + id + ".contextWindowOverride", "Context window override (tokens)", "User override in tokens. 0 clears the override and restores the API value.", new ConfigSchema.Int(0, 10000000), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Number(NumberUnit.TOKENS, "Default"), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda21
            public final Object invoke() {
                return ModelsCollection.contextWindowOverrideField$lambda$45(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda23
            public final Object invoke(Object obj) {
                return ModelsCollection.contextWindowOverrideField$lambda$47(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue contextWindowOverrideField$lambda$45(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        if (e == null) {
            return ConfigValue.Null.INSTANCE;
        }
        Integer contextWindow = e.getOverrides().getContextWindow();
        return new ConfigValue.Int(contextWindow != null ? contextWindow.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit contextWindowOverrideField$lambda$47(ModelsCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Int r0 = v instanceof ConfigValue.Int ? (ConfigValue.Int) v : null;
        if (r0 == null) {
            throw new ConfigError.TypeMismatch("int");
        }
        final int i = r0.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return ModelsCollection.contextWindowOverrideField$lambda$47$lambda$46(i, (ModelEntry) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry contextWindowOverrideField$lambda$47$lambda$46(int $i, ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return ModelEntry.copy$default(e, (String) null, (LLMModel) null, ModelOverrides.copy$default(e.getOverrides(), (String) null, (Integer) null, $i == 0 ? null : Integer.valueOf($i), (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2043, (Object) null), false, false, (String) null, (Long) null, (Long) null, 251, (Object) null);
    }

    private final ConfigField supportsToolsField(final String id) {
        return new ReadOnlyField("models." + id + ".supportsTools", "Supports tools", "Derived. True when the model can produce text output.", ConfigSchema.Bool.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda26
            public final Object invoke() {
                return ModelsCollection.supportsToolsField$lambda$48(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue supportsToolsField$lambda$48(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(this$0.effectiveModalities(e).contains("text_output"));
    }

    private final ConfigField supportsVisionField(final String id) {
        return new ReadOnlyField("models." + id + ".supportsVision", "Supports vision", "Derived. True when the model accepts image input.", ConfigSchema.Bool.INSTANCE, (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ModelsCollection$$ExternalSyntheticLambda28
            public final Object invoke() {
                return ModelsCollection.supportsVisionField$lambda$49(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue supportsVisionField$lambda$49(ModelsCollection this$0, String $id) {
        ModelEntry e = this$0.entry($id);
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(this$0.effectiveModalities(e).contains("image_input"));
    }

    /* JADX INFO: compiled from: ModelsCollection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0007J9\u0010\b\u001a\u0004\u0018\u0001H\t\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\n\u001a\u00020\u00052\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H\t0\fH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/config/collections/ModelsCollection$Companion;", "", "<init>", "()V", "decodeLegacySegment", "", "segment", "decodeLegacySegment$app_githubDebug", "lookupIn", "T", "idOrSegment", "find", "Lkotlin/Function1;", "lookupIn$app_githubDebug", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String decodeLegacySegment$app_githubDebug(String segment) {
            Intrinsics.checkNotNullParameter(segment, "segment");
            StringBuilder out = new StringBuilder(segment.length());
            int i = 0;
            while (i < segment.length()) {
                char c = segment.charAt(i);
                if (c == '~' && i + 1 < segment.length()) {
                    switch (segment.charAt(i + 1)) {
                        case ChatViewModel.VISIBLE_MESSAGE_CAP_STEP /* 100 */:
                            out.append('.');
                            i += 2;
                            continue;
                        case '~':
                            out.append('~');
                            i += 2;
                            continue;
                    }
                }
                out.append(c);
                i++;
            }
            String string = out.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final <T> T lookupIn$app_githubDebug(String idOrSegment, Function1<? super String, ? extends T> find) {
            Intrinsics.checkNotNullParameter(idOrSegment, "idOrSegment");
            Intrinsics.checkNotNullParameter(find, "find");
            T t = (T) find.invoke(idOrSegment);
            if (t != null) {
                return t;
            }
            String strDecodeLegacySegment$app_githubDebug = decodeLegacySegment$app_githubDebug(idOrSegment);
            if (Intrinsics.areEqual(strDecodeLegacySegment$app_githubDebug, idOrSegment)) {
                return null;
            }
            return (T) find.invoke(strDecodeLegacySegment$app_githubDebug);
        }
    }
}

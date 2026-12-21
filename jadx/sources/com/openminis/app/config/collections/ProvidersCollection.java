package com.openminis.app.config.collections;

import android.content.Context;
import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigCollection;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.fields.ClosureField;
import com.openminis.app.config.fields.HiddenField;
import com.openminis.app.config.fields.NetworkConfigRoute;
import com.openminis.app.config.fields.ReadOnlyField;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigRefResolver;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.NumberUnit;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.RedactedConfigValue;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkRoute;
import com.openminis.app.network.NetworkSettings;
import com.openminis.app.provider.ResponseIdleTimeoutSetting;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProvidersCollection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0!H\u0016J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0!2\u0006\u0010$\u001a\u00020\u000bH\u0016J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0012\u0010-\u001a\u0004\u0018\u00010\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020/0!2\u0006\u0010&\u001a\u000200H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020/0!2\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0018\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000bH\u0002J$\u00105\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000b2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020807H\u0002J\u0010\u00109\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010:\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010;\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010<\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010=\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010>\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010?\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010@\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010A\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0018\u0010B\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010C\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010D\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010+\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\r¨\u0006E"}, d2 = {"Lcom/openminis/app/config/collections/ProvidersCollection;", "Lcom/openminis/app/config/ConfigCollection;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "envVars", "Lcom/openminis/app/data/repository/EnvVarRepository;", "context", "Landroid/content/Context;", "<init>", "(Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/repository/EnvVarRepository;Landroid/content/Context;)V", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "addable", "", "getAddable", "()Z", "removable", "getRemovable", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "childIds", "", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "id", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "resolveCredential", "raw", "fieldName", "mutate", "apply", "Lkotlin/Function1;", "Lcom/openminis/app/data/model/ProviderInstance;", "providerType", "credentialType", "label", "enabled", "customBaseURL", "appendV1Suffix", "useResponsesAPI", "azureMode", "customUserAgent", "responseIdleTimeout", "networkRoute", "apiKeyField", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ProvidersCollection implements ConfigCollection {
    public static final int $stable = 8;
    private final Context context;
    private final EnvVarRepository envVars;
    private final ProviderRepository repo;

    public ProvidersCollection(ProviderRepository repo, EnvVarRepository envVars, Context context) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(envVars, "envVars");
        this.repo = repo;
        this.envVars = envVars;
        this.context = context;
    }

    public /* synthetic */ ProvidersCollection(ProviderRepository providerRepository, EnvVarRepository envVarRepository, Context context, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(providerRepository, envVarRepository, (i & 4) != 0 ? null : context);
    }

    public String getBasePath() {
        return Routes.PROVIDER_LIST;
    }

    public String getDisplayName() {
        return "LLM provider instances";
    }

    public String getDescription() {
        return "Configured provider accounts (Anthropic, OpenAI, …). API keys may be written (literal or $$ENV_VAR), but never read back.";
    }

    public boolean getAddable() {
        return true;
    }

    public boolean getRemovable() {
        return false;
    }

    public ConfigRisk getRisk() {
        return ConfigRisk.SENSITIVE;
    }

    public ConfigSchema getAddPayloadSchema() {
        return ConfigSchema.Json.INSTANCE;
    }

    public List<String> childIds() {
        Iterable $this$map$iv = this.repo.getInstances();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it = (ProviderInstance) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        return (List) destination$iv$iv;
    }

    public List<ConfigField> fields(String forId) {
        Intrinsics.checkNotNullParameter(forId, "forId");
        if (this.repo.instance(forId) == null) {
            return CollectionsKt.emptyList();
        }
        List listListOf = CollectionsKt.listOf(new ConfigField[]{providerType(forId), credentialType(forId), label(forId), enabled(forId), customBaseURL(forId), appendV1Suffix(forId), useResponsesAPI(forId), azureMode(forId), customUserAgent(forId), apiKeyField(forId), networkRoute(forId)});
        Context it = this.context;
        return CollectionsKt.plus(CollectionsKt.plus(listListOf, CollectionsKt.listOfNotNull(it != null ? responseIdleTimeout(forId, it) : null)), CollectionsKt.listOf(new HiddenField("providers." + forId + ".oauthToken", "OAuth Token", "Hidden — completed via the in-app OAuth flow.", "OAuth tokens cannot be set via omega-config — use Settings UI")));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX WARN: Code duplicated, block: B:77:0x012a  */
    public String add(ConfigValue payload) throws ConfigError.InvalidValue {
        Map obj;
        String providerTypeRaw;
        Object obj2;
        boolean z;
        ProviderCredential credentialType;
        String it;
        String it2;
        String raw;
        Object obj3;
        String value;
        Intrinsics.checkNotNullParameter(payload, "payload");
        String it3 = null;
        ConfigValue.Obj obj4 = payload instanceof ConfigValue.Obj ? (ConfigValue.Obj) payload : null;
        if (obj4 == null || (obj = obj4.getValue()) == null) {
            throw new ConfigError.InvalidValue("Expected JSON object");
        }
        Object obj5 = obj.get("providerType");
        ConfigValue.Str str = obj5 instanceof ConfigValue.Str ? (ConfigValue.Str) obj5 : null;
        if (str == null || (providerTypeRaw = str.getValue()) == null) {
            throw new ConfigError.InvalidValue("`providerType` required (one of: " + ArraysKt.joinToString$default(ProviderType.values(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda25
                public final Object invoke(Object obj6) {
                    return ProvidersCollection.add$lambda$2((ProviderType) obj6);
                }
            }, 31, (Object) null) + ")");
        }
        try {
            Result.Companion companion = Result.Companion;
            ProvidersCollection providersCollection = this;
            obj2 = Result.constructor-impl(ProviderType.valueOf(providerTypeRaw));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        ProviderType providerType = (ProviderType) obj2;
        if (providerType == null) {
            throw new ConfigError.InvalidValue("Unknown providerType '" + providerTypeRaw + "'");
        }
        Object obj6 = obj.get("label");
        ConfigValue.Str str2 = obj6 instanceof ConfigValue.Str ? (ConfigValue.Str) obj6 : null;
        String string = (str2 == null || (value = str2.getValue()) == null) ? null : StringsKt.trim(value).toString();
        if (string == null) {
            string = "";
        }
        String label = string;
        if (label.length() == 0) {
            throw new ConfigError.InvalidValue("`label` required (non-empty)");
        }
        Iterable $this$any$iv = this.repo.getInstances();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it4 = $this$any$iv.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it4.next();
                if (StringsKt.equals(((ProviderInstance) element$iv).getLabel(), label, true)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            throw new ConfigError.InvalidValue("A provider with label '" + label + "' already exists");
        }
        Object obj7 = obj.get("credentialType");
        ConfigValue.Str str3 = obj7 instanceof ConfigValue.Str ? (ConfigValue.Str) obj7 : null;
        if (str3 == null || (raw = str3.getValue()) == null) {
            credentialType = ProviderCredential.apiKey;
        } else {
            try {
                Result.Companion companion3 = Result.Companion;
                ProvidersCollection providersCollection2 = this;
                obj3 = Result.constructor-impl(ProviderCredential.valueOf(raw));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            ProviderCredential providerCredential = (ProviderCredential) obj3;
            if (providerCredential == null) {
                throw new ConfigError.InvalidValue("Unknown credentialType '" + raw + "' (allowed: apiKey, oauth)");
            }
            if (providerCredential == null) {
                credentialType = ProviderCredential.apiKey;
            } else {
                credentialType = providerCredential;
            }
        }
        Object obj8 = obj.get("customBaseURL");
        ConfigValue.Str str4 = obj8 instanceof ConfigValue.Str ? (ConfigValue.Str) obj8 : null;
        String customBaseURL = (str4 == null || (it2 = str4.getValue()) == null || StringsKt.isBlank(it2)) ? null : it2;
        Object obj9 = obj.get("appendV1Suffix");
        ConfigValue.Bool bool = obj9 instanceof ConfigValue.Bool ? (ConfigValue.Bool) obj9 : null;
        boolean appendV1Suffix = bool != null ? bool.getValue() : true;
        Object obj10 = obj.get("useResponsesAPI");
        ConfigValue.Bool bool2 = obj10 instanceof ConfigValue.Bool ? (ConfigValue.Bool) obj10 : null;
        boolean useResponsesAPI = bool2 != null ? bool2.getValue() : false;
        Object obj11 = obj.get("azureMode");
        ConfigValue.Bool bool3 = obj11 instanceof ConfigValue.Bool ? (ConfigValue.Bool) obj11 : null;
        boolean azureMode = bool3 != null ? bool3.getValue() : false;
        Object obj12 = obj.get("apiKey");
        ConfigValue.Str str5 = obj12 instanceof ConfigValue.Str ? (ConfigValue.Str) obj12 : null;
        if (str5 != null && (it = str5.getValue()) != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                it3 = resolveCredential(it, "apiKey");
            }
        }
        String apiKeyValue = it3;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        ProviderInstance instance = new ProviderInstance(string2, label, providerType, credentialType, false, 0L, customBaseURL, appendV1Suffix, (String) null, useResponsesAPI, (ImageEndpointMode) null, (ImageEndpointMode) null, azureMode, 3376, (DefaultConstructorMarker) null);
        this.repo.addInstance(instance);
        if (apiKeyValue != null) {
            this.repo.saveApiKey(instance.getId(), apiKeyValue);
        }
        return instance.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence add$lambda$2(ProviderType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.name();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    public void remove(String id) throws ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(id, "id");
        throw new ConfigError.PermissionDenied("Removing a provider may break later tool calls — disable it instead (`providers." + id + ".isEnabled = false`) or use the Settings UI");
    }

    public String getReadableSubjectFormat() {
        return "Provider “%1$@” – %2$@";
    }

    public String entityLabel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return ConfigRefResolver.INSTANCE.getNames().instanceLabel(id);
    }

    public List<ReadableLine> readableForAdd(RedactedConfigValue payload) {
        Map d;
        String label;
        ReadableLine readableLine;
        String it;
        Object obj;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj value = payload.getValue();
        ConfigValue.Obj obj2 = value instanceof ConfigValue.Obj ? value : null;
        if (obj2 == null || (d = obj2.getValue()) == null) {
            return CollectionsKt.emptyList();
        }
        Object obj3 = d.get("label");
        ConfigValue.Str str = obj3 instanceof ConfigValue.Str ? (ConfigValue.Str) obj3 : null;
        String type = "?";
        if (str == null || (label = str.getValue()) == null) {
            label = "?";
        }
        Object obj4 = d.get("providerType");
        ConfigValue.Str str2 = obj4 instanceof ConfigValue.Str ? (ConfigValue.Str) obj4 : null;
        String typeRaw = str2 != null ? str2.getValue() : null;
        if (typeRaw != null) {
            String raw = typeRaw;
            try {
                Result.Companion companion = Result.Companion;
                ProvidersCollection providersCollection = this;
                obj = Result.constructor-impl(ProviderType.valueOf(raw).getDisplayName());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = raw;
            }
            String str3 = (String) obj;
            if (str3 != null) {
                type = str3;
            }
        }
        List<ReadableLine> listMutableListOf = CollectionsKt.mutableListOf(new ReadableLine[]{new ReadableLine("Add provider “%1$@” (%2$@)", CollectionsKt.listOf(new ReadableArg.Text[]{new ReadableArg.Text(label), new ReadableArg.Text(type)}))});
        Object obj5 = d.get("apiKey");
        ConfigValue.Str str4 = obj5 instanceof ConfigValue.Str ? (ConfigValue.Str) obj5 : null;
        String key = str4 != null ? str4.getValue() : null;
        String str5 = key;
        if (str5 == null || str5.length() == 0) {
            readableLine = new ReadableLine("No API key yet", (List) null, 2, (DefaultConstructorMarker) null);
        } else if (StringsKt.startsWith$default(key, "$$", false, 2, (Object) null) && key.length() > 2) {
            readableLine = new ReadableLine("API key from the environment variable $%@", CollectionsKt.listOf(new ReadableArg.Text(StringsKt.drop(key, 2))));
        } else {
            readableLine = new ReadableLine("API key provided (value hidden)", (List) null, 2, (DefaultConstructorMarker) null);
        }
        listMutableListOf.add(readableLine);
        Object obj6 = d.get("customBaseURL");
        ConfigValue.Str str6 = obj6 instanceof ConfigValue.Str ? (ConfigValue.Str) obj6 : null;
        if (str6 != null && (it = str6.getValue()) != null) {
            String it2 = it.length() > 0 ? it : null;
            if (it2 != null) {
                listMutableListOf.add(new ReadableLine("Base URL: %@", CollectionsKt.listOf(new ReadableArg.Text(ReadableCore.INSTANCE.safeURL(it2)))));
            }
        }
        return listMutableListOf;
    }

    public List<ReadableLine> readableForRemove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String label = ConfigRefResolver.INSTANCE.getNames().instanceLabel(id);
        if (label == null) {
            return CollectionsKt.emptyList();
        }
        int models = ConfigRefResolver.INSTANCE.getNames().modelCountOf(id);
        return CollectionsKt.listOf(new ReadableLine("Delete provider “%1$@” and its %2$@ models", CollectionsKt.listOf(new ReadableArg.Text[]{new ReadableArg.Text(label), new ReadableArg.Text(String.valueOf(models))})));
    }

    private final String resolveCredential(String raw, String fieldName) {
        return ProvidersCollectionKt.resolveEnvReference(this.envVars, raw, fieldName);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    private final void mutate(String id, Function1<? super ProviderInstance, ProviderInstance> apply) throws ConfigError.UnknownPath {
        ProviderInstance inst = this.repo.instance(id);
        if (inst == null) {
            throw new ConfigError.UnknownPath("providers." + id);
        }
        this.repo.updateInstance((ProviderInstance) apply.invoke(inst));
    }

    private final ConfigField providerType(final String id) {
        return new ReadOnlyField("providers." + id + ".providerType", "Provider type", "Anthropic / OpenAI / Gemini / OpenRouter.", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda29
            public final Object invoke() {
                return ProvidersCollection.providerType$lambda$14(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue providerType$lambda$14(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        return inst == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(inst.getProviderType().name());
    }

    private final ConfigField credentialType(final String id) {
        return new ReadOnlyField("providers." + id + ".credentialType", "Credential type", "API key vs OAuth.", new ConfigSchema.Str((Integer) null, (String) null, 3, (DefaultConstructorMarker) null), (ConfigRisk) null, new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda16
            public final Object invoke() {
                return ProvidersCollection.credentialType$lambda$15(this.f$0, id);
            }
        }, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue credentialType$lambda$15(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        return inst == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(inst.getCredentialType().name());
    }

    private final ConfigField label(final String id) {
        return new ClosureField("providers." + id + ".label", "Label", "User-facing nickname for this instance.", new ConfigSchema.Str(200, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Text(0, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda9
            public final Object invoke() {
                return ProvidersCollection.label$lambda$16(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return ProvidersCollection.label$lambda$18(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue label$lambda$16(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        return inst == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(inst.getLabel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit label$lambda$18(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        final String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return ProvidersCollection.label$lambda$18$lambda$17(s, (ProviderInstance) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance label$lambda$18$lambda$17(String $s, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProviderInstance.copy$default(it, (String) null, $s, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8189, (Object) null);
    }

    private final ConfigField enabled(final String id) {
        return new ClosureField("providers." + id + ".isEnabled", "Enabled", "When false, the instance is excluded from agent calls.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Bool("Enabled", "Disabled"), "Status"), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda26
            public final Object invoke() {
                return ProvidersCollection.enabled$lambda$19(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda27
            public final Object invoke(Object obj) {
                return ProvidersCollection.enabled$lambda$21(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue enabled$lambda$19(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        return inst == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(inst.isEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit enabled$lambda$21(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        final boolean b = bool.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ProvidersCollection.enabled$lambda$21$lambda$20(b, (ProviderInstance) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance enabled$lambda$21$lambda$20(boolean $b, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProviderInstance.copy$default(it, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, $b, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8175, (Object) null);
    }

    private final ConfigField customBaseURL(final String id) {
        return new ClosureField("providers." + id + ".customBaseURL", "Custom base URL", "Override the default API endpoint. Empty string = use default.", new ConfigSchema.Str(1000, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Url((String) null, 1, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda12
            public final Object invoke() {
                return ProvidersCollection.customBaseURL$lambda$22(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda13
            public final Object invoke(Object obj) {
                return ProvidersCollection.customBaseURL$lambda$25(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue customBaseURL$lambda$22(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        if (inst == null) {
            return ConfigValue.Null.INSTANCE;
        }
        String customBaseURL = inst.getCustomBaseURL();
        if (customBaseURL == null) {
            customBaseURL = "";
        }
        return new ConfigValue.Str(customBaseURL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit customBaseURL$lambda$25(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        final String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda18
            public final Object invoke(Object obj) {
                return ProvidersCollection.customBaseURL$lambda$25$lambda$24(s, (ProviderInstance) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance customBaseURL$lambda$25$lambda$24(String $s, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = $s;
        if (str.length() == 0) {
            str = null;
        }
        return ProviderInstance.copy$default(it, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, str, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8127, (Object) null);
    }

    private final ConfigField appendV1Suffix(final String id) {
        return new ClosureField("providers." + id + ".appendV1Suffix", "Append /v1 suffix", "When false, the custom base URL is treated as already-versioned.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda1
            public final Object invoke() {
                return ProvidersCollection.appendV1Suffix$lambda$26(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return ProvidersCollection.appendV1Suffix$lambda$28(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue appendV1Suffix$lambda$26(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        return inst == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(inst.getAppendV1Suffix());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit appendV1Suffix$lambda$28(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        final boolean b = bool.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda17
            public final Object invoke(Object obj) {
                return ProvidersCollection.appendV1Suffix$lambda$28$lambda$27(b, (ProviderInstance) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance appendV1Suffix$lambda$28$lambda$27(boolean $b, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProviderInstance.copy$default(it, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, $b, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8063, (Object) null);
    }

    private final ConfigField useResponsesAPI(final String id) {
        return new ClosureField("providers." + id + ".useResponsesAPI", "Use OpenAI Responses API", "OpenAI-only: when true, traffic goes through /v1/responses instead of /v1/chat/completions.", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda23
            public final Object invoke() {
                return ProvidersCollection.useResponsesAPI$lambda$29(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda24
            public final Object invoke(Object obj) {
                return ProvidersCollection.useResponsesAPI$lambda$31(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue useResponsesAPI$lambda$29(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        return inst == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(inst.getUseResponsesAPI());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit useResponsesAPI$lambda$31(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        final boolean b = bool.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda28
            public final Object invoke(Object obj) {
                return ProvidersCollection.useResponsesAPI$lambda$31$lambda$30(b, (ProviderInstance) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance useResponsesAPI$lambda$31$lambda$30(boolean $b, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProviderInstance.copy$default(it, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, false, (String) null, $b, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7679, (Object) null);
    }

    private final ConfigField azureMode(final String id) {
        return new ClosureField("providers." + id + ".azureMode", "Azure OpenAI mode", "OpenAI API-key only: when true, auth uses the api-key header and the custom base URL is treated as an Azure endpoint ({endpoint}/openai/deployments/{model}/…?api-version=…).", ConfigSchema.Bool.INSTANCE, (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda20
            public final Object invoke() {
                return ProvidersCollection.azureMode$lambda$32(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda21
            public final Object invoke(Object obj) {
                return ProvidersCollection.azureMode$lambda$34(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue azureMode$lambda$32(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        return inst == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(inst.getAzureMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit azureMode$lambda$34(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        final boolean b = bool.getValue();
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return ProvidersCollection.azureMode$lambda$34$lambda$33(b, (ProviderInstance) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance azureMode$lambda$34$lambda$33(boolean $b, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProviderInstance.copy$default(it, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, $b, 4095, (Object) null);
    }

    private final ConfigField customUserAgent(final String id) {
        return new ClosureField("providers." + id + ".customUserAgent", "Custom User-Agent", "Override the outbound User-Agent header. Empty string = use default.", new ConfigSchema.Str(256, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Text(60, "Default"), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda30
            public final Object invoke() {
                return ProvidersCollection.customUserAgent$lambda$35(this.f$0, id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda31
            public final Object invoke(Object obj) {
                return ProvidersCollection.customUserAgent$lambda$38(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue customUserAgent$lambda$35(ProvidersCollection this$0, String $id) {
        ProviderInstance inst = this$0.repo.instance($id);
        if (inst == null) {
            return ConfigValue.Null.INSTANCE;
        }
        String customUserAgent = inst.getCustomUserAgent();
        if (customUserAgent == null) {
            customUserAgent = "";
        }
        return new ConfigValue.Str(customUserAgent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit customUserAgent$lambda$38(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.UnknownPath, ConfigError.TypeMismatch {
        final String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        ProviderInstance inst = this$0.repo.instance($id);
        if (inst == null) {
            throw new ConfigError.InvalidValue("Provider not found");
        }
        if (inst.getCredentialType() != ProviderCredential.apiKey) {
            throw new ConfigError.InvalidValue("Custom User-Agent is only supported for third-party API-key providers. OAuth providers (Anthropic/Codex) use their own authentication UA and cannot be overridden.");
        }
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda19
            public final Object invoke(Object obj) {
                return ProvidersCollection.customUserAgent$lambda$38$lambda$37(s, (ProviderInstance) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance customUserAgent$lambda$38$lambda$37(String $s, ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = $s;
        if (str.length() == 0) {
            str = null;
        }
        return ProviderInstance.copy$default(it, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, false, str, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7935, (Object) null);
    }

    private final ConfigField responseIdleTimeout(final String id, final Context context) {
        final ResponseIdleTimeoutSetting setting = ResponseIdleTimeoutSetting.INSTANCE;
        return new ClosureField("providers." + id + ".responseIdleTimeout", "Response idle timeout", "Seconds to wait for a streamed reply to START (and the floor for the wait between its pieces) before the request counts as dead and is retried. Not a limit on how long a reply may take. Default 120; raise it for local models that prefill a long context for minutes (Settings offers " + CollectionsKt.joinToString$default(setting.getPRESETS(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "). OpenAI-compatible API-key providers only; stored on this device.", new ConfigSchema.Int(30, Integer.valueOf(ChatViewModel.SHELL_TIMEOUT_MAX_SEC)), (ConfigAccess) null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Number(NumberUnit.SECONDS, (String) null, 2, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda11
            public final Object invoke() {
                return ProvidersCollection.responseIdleTimeout$lambda$39(this.f$0, id, setting, context);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return ProvidersCollection.responseIdleTimeout$lambda$40(this.f$0, id, setting, context, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue responseIdleTimeout$lambda$39(ProvidersCollection this$0, String $id, ResponseIdleTimeoutSetting $setting, Context $context) {
        return this$0.repo.instance($id) == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Int($setting.seconds($context, $id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    public static final Unit responseIdleTimeout$lambda$40(ProvidersCollection this$0, String $id, ResponseIdleTimeoutSetting $setting, Context $context, ConfigValue v) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Int r0 = v instanceof ConfigValue.Int ? (ConfigValue.Int) v : null;
        if (r0 == null) {
            throw new ConfigError.TypeMismatch("int");
        }
        int i = r0.getValue();
        ProviderInstance inst = this$0.repo.instance($id);
        if (inst == null) {
            throw new ConfigError.InvalidValue("Provider not found");
        }
        if (inst.getProviderType() != ProviderType.openAI || inst.getCredentialType() == ProviderCredential.oauth) {
            throw new ConfigError.InvalidValue("The response idle timeout only applies to OpenAI-compatible API-key providers; this provider keeps its own time budgets.");
        }
        $setting.set($context, $id, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    private final ConfigField networkRoute(final String id) {
        return new ClosureField("providers." + id + ".networkRoute", "Network", "How this provider's requests connect: default (follow network.defaultRoute), direct, tailscale, or proxy:<id or name> (see `omega-config get proxies`). Kept on this device only.", new ConfigSchema.Str(128, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Custom(new AnonymousClass1(NetworkConfigRoute.INSTANCE)), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda5
            public final Object invoke() {
                return ProvidersCollection.networkRoute$lambda$41(id);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return ProvidersCollection.networkRoute$lambda$42(this.f$0, id, (ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return ProvidersCollection.networkRoute$lambda$43((ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return ProvidersCollection.networkRoute$lambda$44((ConfigValue) obj);
            }
        }, 80, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.collections.ProvidersCollection$networkRoute$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProvidersCollection.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
        AnonymousClass1(Object obj) {
            super(1, obj, NetworkConfigRoute.class, "phrase", "phrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
        }

        public final ReadableArg invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((NetworkConfigRoute) this.receiver).phrase(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue networkRoute$lambda$41(String $id) {
        return new ConfigValue.Str(NetworkHub.INSTANCE.providerRoute($id).getRaw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit networkRoute$lambda$42(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this$0.repo.instance($id) == null) {
            throw new ConfigError.UnknownPath("providers." + $id);
        }
        NetworkHub.INSTANCE.setProviderRoute(NetworkRoute.Companion.parse(((ConfigValue.Str) v).getValue()), $id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue networkRoute$lambda$43(ConfigValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkConfigRoute.INSTANCE.normalize(it, ((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getProxies());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit networkRoute$lambda$44(ConfigValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NetworkConfigRoute.INSTANCE.validate(it, true, ((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getProxies());
        return Unit.INSTANCE;
    }

    private final ConfigField apiKeyField(final String id) {
        return new ClosureField("providers." + id + ".apiKey", "API Key", "Write-only. Pass a literal value (sk-…) or `$$ENV_NAME` to copy from an env var. Reads are blocked.", new ConfigSchema.Str(10000, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.DESTRUCTIVE, false, new ConfigReadable(ConfigValueFormatter.Secret.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda14
            public final Object invoke() {
                return ProvidersCollection.apiKeyField$lambda$45();
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProvidersCollection$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return ProvidersCollection.apiKeyField$lambda$46(this.f$0, id, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    public static final ConfigValue apiKeyField$lambda$45() throws ConfigError.PermissionDenied {
        throw new ConfigError.PermissionDenied("API keys are never read back via omega-config. To change one, write a new value.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit apiKeyField$lambda$46(ProvidersCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath, ConfigError.TypeMismatch {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        if (this$0.repo.instance($id) == null) {
            throw new ConfigError.UnknownPath("providers." + $id);
        }
        if (s.length() == 0) {
            this$0.repo.deleteApiKey($id);
        } else {
            this$0.repo.saveApiKey($id, this$0.resolveCredential(s, "apiKey"));
        }
        return Unit.INSTANCE;
    }
}

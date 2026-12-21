package com.openminis.app.config.collections;

import com.openminis.app.config.ConfigCollection;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.fields.ClosureField;
import com.openminis.app.config.fields.HiddenField;
import com.openminis.app.config.fields.ReadOnlyField;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.RedactedConfigValue;
import com.openminis.app.data.repository.EnvVarRepository;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: EnvVarsCollection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001fH\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001f2\u0006\u0010\"\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0012\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001f2\u0006\u0010$\u001a\u00020.H\u0016J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u001f2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020\u0007H\u0002J\u0010\u00102\u001a\u00020!2\u0006\u00101\u001a\u00020\u0007H\u0002J\u0010\u00103\u001a\u00020!2\u0006\u00101\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\t¨\u00064"}, d2 = {"Lcom/openminis/app/config/collections/EnvVarsCollection;", "Lcom/openminis/app/config/ConfigCollection;", "repo", "Lcom/openminis/app/data/repository/EnvVarRepository;", "<init>", "(Lcom/openminis/app/data/repository/EnvVarRepository;)V", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "addable", "", "getAddable", "()Z", "removable", "getRemovable", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "isoFormatter", "Ljava/text/SimpleDateFormat;", "childIds", "", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "id", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "createdAtField", "key", "enabledField", "noteField", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnvVarsCollection implements ConfigCollection {
    public static final int $stable = 8;
    private final SimpleDateFormat isoFormatter;
    private final EnvVarRepository repo;

    public EnvVarsCollection(EnvVarRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
        SimpleDateFormat $this$isoFormatter_u24lambda_u240 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        $this$isoFormatter_u24lambda_u240.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.isoFormatter = $this$isoFormatter_u24lambda_u240;
    }

    @Override // com.openminis.app.config.ConfigCollection
    public String getBasePath() {
        return "envvars";
    }

    @Override // com.openminis.app.config.ConfigCollection
    public String getDisplayName() {
        return "Environment variables";
    }

    @Override // com.openminis.app.config.ConfigCollection
    public String getDescription() {
        return "Metadata only — values are stored in encrypted prefs and never exposed.";
    }

    @Override // com.openminis.app.config.ConfigCollection
    public boolean getAddable() {
        return false;
    }

    @Override // com.openminis.app.config.ConfigCollection
    public boolean getRemovable() {
        return true;
    }

    @Override // com.openminis.app.config.ConfigCollection
    public ConfigRisk getRisk() {
        return ConfigRisk.SENSITIVE;
    }

    @Override // com.openminis.app.config.ConfigCollection
    public ConfigSchema getAddPayloadSchema() {
        return ConfigSchema.Json.INSTANCE;
    }

    @Override // com.openminis.app.config.ConfigCollection
    public List<String> childIds() {
        Iterable $this$map$iv = this.repo.getEntries().getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            EnvVarRepository.EnvVarEntry it = (EnvVarRepository.EnvVarEntry) item$iv$iv;
            destination$iv$iv.add(it.getKey());
        }
        return (List) destination$iv$iv;
    }

    @Override // com.openminis.app.config.ConfigCollection
    public List<ConfigField> fields(String forId) {
        Object element$iv;
        EnvVarRepository.EnvVarEntry it;
        Intrinsics.checkNotNullParameter(forId, "forId");
        Iterable $this$firstOrNull$iv = this.repo.getEntries().getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (EnvVarRepository.EnvVarEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getKey(), forId));
        return ((EnvVarRepository.EnvVarEntry) element$iv) == null ? CollectionsKt.emptyList() : CollectionsKt.listOf((Object[]) new ConfigField[]{createdAtField(forId), noteField(forId), enabledField(forId), new HiddenField("envvars." + forId + ".value", "Value", "Hidden — manage via Settings → Environment Variables.", "Env var values are stored in encrypted prefs and never exposed to omega-config")});
    }

    @Override // com.openminis.app.config.ConfigCollection
    public String add(ConfigValue payload) throws ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(payload, "payload");
        throw new ConfigError.PermissionDenied("Use the deep link `minis://settings/environments?create_key=…` so the user enters the value directly");
    }

    @Override // com.openminis.app.config.ConfigCollection
    public void remove(String id) throws JSONException, ConfigError.UnknownPath {
        Object element$iv;
        EnvVarRepository.EnvVarEntry it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = this.repo.getEntries().getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (EnvVarRepository.EnvVarEntry) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getKey(), id));
        EnvVarRepository.EnvVarEntry entry = (EnvVarRepository.EnvVarEntry) element$iv;
        if (entry == null) {
            throw new ConfigError.UnknownPath("envvars." + id);
        }
        this.repo.delete(entry.getId());
    }

    @Override // com.openminis.app.config.ConfigCollection
    public String getReadableSubjectFormat() {
        return "Environment variable $%1$@ – %2$@";
    }

    @Override // com.openminis.app.config.ConfigCollection
    public String entityLabel(String id) {
        Object element$iv;
        EnvVarRepository.EnvVarEntry it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = this.repo.getEntries().getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (EnvVarRepository.EnvVarEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getKey(), id));
        EnvVarRepository.EnvVarEntry envVarEntry = (EnvVarRepository.EnvVarEntry) element$iv;
        if (envVarEntry != null) {
            return envVarEntry.getKey();
        }
        return null;
    }

    @Override // com.openminis.app.config.ConfigCollection
    public List<ReadableLine> readableForAdd(RedactedConfigValue payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return CollectionsKt.emptyList();
    }

    @Override // com.openminis.app.config.ConfigCollection
    public List<ReadableLine> readableForRemove(String id) {
        Object element$iv;
        EnvVarRepository.EnvVarEntry it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = this.repo.getEntries().getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (EnvVarRepository.EnvVarEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getKey(), id));
        EnvVarRepository.EnvVarEntry e = (EnvVarRepository.EnvVarEntry) element$iv;
        return e == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ReadableLine("Delete environment variable $%@ (its value is removed from Keychain)", CollectionsKt.listOf(new ReadableArg.Text(e.getKey()))));
    }

    private final ConfigField createdAtField(final String key) {
        return new ReadOnlyField("envvars." + key + ".createdAt", "Created at", "ISO-8601 timestamp.", new ConfigSchema.Str(null, null, 3, null), null, new Function0() { // from class: com.openminis.app.config.collections.EnvVarsCollection$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnvVarsCollection.createdAtField$lambda$7(this.f$0, key);
            }
        }, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue createdAtField$lambda$7(EnvVarsCollection this$0, String $key) {
        Object element$iv;
        EnvVarRepository.EnvVarEntry it;
        Iterable $this$firstOrNull$iv = this$0.repo.getEntries().getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (EnvVarRepository.EnvVarEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getKey(), $key));
        EnvVarRepository.EnvVarEntry e = (EnvVarRepository.EnvVarEntry) element$iv;
        if (e == null) {
            return ConfigValue.Null.INSTANCE;
        }
        String str = this$0.isoFormatter.format(new Date(e.getCreatedAt()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new ConfigValue.Str(str);
    }

    private final ConfigField enabledField(final String key) {
        return new ClosureField("envvars." + key + ".enabled", "Enabled", "Whether the variable is injected into shells, terminals and MCP servers. A disabled variable keeps its value and note.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.SENSITIVE, true, new ConfigReadable(new ConfigValueFormatter.Bool("Enabled", "Disabled"), "Status"), new Function0() { // from class: com.openminis.app.config.collections.EnvVarsCollection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnvVarsCollection.enabledField$lambda$9(this.f$0, key);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.EnvVarsCollection$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnvVarsCollection.enabledField$lambda$11(this.f$0, key, (ConfigValue) obj);
            }
        }, null, null, 3088, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue enabledField$lambda$9(EnvVarsCollection this$0, String $key) {
        Object element$iv;
        EnvVarRepository.EnvVarEntry it;
        Iterable $this$firstOrNull$iv = this$0.repo.getEntries().getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (EnvVarRepository.EnvVarEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getKey(), $key));
        EnvVarRepository.EnvVarEntry e = (EnvVarRepository.EnvVarEntry) element$iv;
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Bool(e.getEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enabledField$lambda$11(EnvVarsCollection this$0, String $key, ConfigValue v) throws JSONException, ConfigError.UnknownPath, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(v, "v");
        Object obj = null;
        ConfigValue.Bool bool = v instanceof ConfigValue.Bool ? (ConfigValue.Bool) v : null;
        if (bool == null) {
            throw new ConfigError.TypeMismatch("bool");
        }
        boolean b = bool.getValue();
        Iterable $this$firstOrNull$iv = this$0.repo.getEntries().getValue();
        for (Object element$iv : $this$firstOrNull$iv) {
            EnvVarRepository.EnvVarEntry it = (EnvVarRepository.EnvVarEntry) element$iv;
            if (Intrinsics.areEqual(it.getKey(), $key)) {
                obj = element$iv;
                break;
            }
        }
        EnvVarRepository.EnvVarEntry e = (EnvVarRepository.EnvVarEntry) obj;
        if (e == null) {
            throw new ConfigError.UnknownPath("envvars." + $key);
        }
        this$0.repo.setEnabled(e.getId(), b);
        return Unit.INSTANCE;
    }

    private final ConfigField noteField(final String key) {
        return new ClosureField("envvars." + key + ".note", "Note", "Free-form description (not secret). Empty string clears it.", new ConfigSchema.Str(500, null, 2, null), null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.Text(60, null, 2, null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.EnvVarsCollection$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnvVarsCollection.noteField$lambda$13(this.f$0, key);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.EnvVarsCollection$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnvVarsCollection.noteField$lambda$15(this.f$0, key, (ConfigValue) obj);
            }
        }, null, null, 3088, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue noteField$lambda$13(EnvVarsCollection this$0, String $key) {
        Object element$iv;
        EnvVarRepository.EnvVarEntry it;
        Iterable $this$firstOrNull$iv = this$0.repo.getEntries().getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (EnvVarRepository.EnvVarEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getKey(), $key));
        EnvVarRepository.EnvVarEntry e = (EnvVarRepository.EnvVarEntry) element$iv;
        return e == null ? ConfigValue.Null.INSTANCE : new ConfigValue.Str(e.getNote());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit noteField$lambda$15(EnvVarsCollection this$0, String $key, ConfigValue v) throws JSONException, ConfigError.UnknownPath, ConfigError.TypeMismatch {
        String s;
        Intrinsics.checkNotNullParameter(v, "v");
        Object obj = null;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (s = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        Iterable $this$firstOrNull$iv = this$0.repo.getEntries().getValue();
        for (Object element$iv : $this$firstOrNull$iv) {
            EnvVarRepository.EnvVarEntry it = (EnvVarRepository.EnvVarEntry) element$iv;
            if (Intrinsics.areEqual(it.getKey(), $key)) {
                obj = element$iv;
                break;
            }
        }
        EnvVarRepository.EnvVarEntry e = (EnvVarRepository.EnvVarEntry) obj;
        if (e == null) {
            throw new ConfigError.UnknownPath("envvars." + $key);
        }
        String currentValue = this$0.repo.getValue(e.getKey());
        if (currentValue == null) {
            currentValue = "";
        }
        this$0.repo.update(e.getId(), e.getKey(), currentValue, s);
        return Unit.INSTANCE;
    }
}

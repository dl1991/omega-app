package com.openminis.app.config.fields;

import android.content.SharedPreferences;
import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigValueFormatter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrefsFields.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020)H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/openminis/app/config/fields/PrefsEnumField;", "Lcom/openminis/app/config/ConfigField;", "path", "", "displayName", "description", "prefs", "Landroid/content/SharedPreferences;", "key", "cases", "", "valueLabels", "", "defaultValue", "risk", "Lcom/openminis/app/config/ConfigRisk;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/openminis/app/config/ConfigRisk;)V", "getPath", "()Ljava/lang/String;", "getDisplayName", "getDescription", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "getReadable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "valueSchema", "Lcom/openminis/app/config/ConfigSchema;", "getValueSchema", "()Lcom/openminis/app/config/ConfigSchema;", "access", "Lcom/openminis/app/config/ConfigAccess;", "getAccess", "()Lcom/openminis/app/config/ConfigAccess;", "revertable", "", "getRevertable", "()Z", "read", "Lcom/openminis/app/config/ConfigValue;", "write", "", "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrefsEnumField implements ConfigField {
    public static final int $stable = 8;
    private final List<String> cases;
    private final String defaultValue;
    private final String description;
    private final String displayName;
    private final String key;
    private final String path;
    private final SharedPreferences prefs;
    private final ConfigRisk risk;
    private final Map<String, String> valueLabels;

    public PrefsEnumField(String path, String displayName, String description, SharedPreferences prefs, String key, List<String> cases, Map<String, String> valueLabels, String defaultValue, ConfigRisk risk) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cases, "cases");
        Intrinsics.checkNotNullParameter(valueLabels, "valueLabels");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(risk, "risk");
        this.path = path;
        this.displayName = displayName;
        this.description = description;
        this.prefs = prefs;
        this.key = key;
        this.cases = cases;
        this.valueLabels = valueLabels;
        this.defaultValue = defaultValue;
        this.risk = risk;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PrefsEnumField(String str, String str2, String str3, SharedPreferences sharedPreferences, String str4, List list, Map map, String str5, ConfigRisk configRisk, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ConfigRisk configRisk2;
        if ((i & 256) == 0) {
            configRisk2 = configRisk;
        } else {
            configRisk2 = ConfigRisk.NORMAL;
        }
        this(str, str2, str3, sharedPreferences, str4, list, map, str5, configRisk2);
    }

    @Override // com.openminis.app.config.ConfigField
    public String getScope() {
        return ConfigField.DefaultImpls.getScope(this);
    }

    @Override // com.openminis.app.config.ConfigField
    public String getUnavailableReason() {
        return ConfigField.DefaultImpls.getUnavailableReason(this);
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigValue normalize(ConfigValue value) {
        return ConfigField.DefaultImpls.normalize(this, value);
    }

    @Override // com.openminis.app.config.ConfigField
    public void validate(ConfigValue value) {
        ConfigField.DefaultImpls.validate(this, value);
    }

    @Override // com.openminis.app.config.ConfigField
    public String getPath() {
        return this.path;
    }

    @Override // com.openminis.app.config.ConfigField
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.openminis.app.config.ConfigField
    public String getDescription() {
        return this.description;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigRisk getRisk() {
        return this.risk;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigReadable getReadable() {
        return new ConfigReadable(new ConfigValueFormatter.EnumLabels(this.valueLabels), (String) null, 2, (DefaultConstructorMarker) null);
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigSchema getValueSchema() {
        return new ConfigSchema.StrEnum(this.cases);
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigAccess getAccess() {
        return ConfigAccess.READWRITE;
    }

    @Override // com.openminis.app.config.ConfigField
    public boolean getRevertable() {
        return true;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigValue read() {
        String raw = this.prefs.getString(this.key, null);
        if (raw == null) {
            raw = this.defaultValue;
        }
        return new ConfigValue.Str(this.cases.contains(raw) ? raw : this.defaultValue);
    }

    @Override // com.openminis.app.config.ConfigField
    public void write(ConfigValue value) throws ConfigError.InvalidValue, ConfigError.RegexMismatch, ConfigError.OutOfRange, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(value, "value");
        getValueSchema().validate(value);
        this.prefs.edit().putString(this.key, ((ConfigValue.Str) value).getValue()).apply();
    }
}

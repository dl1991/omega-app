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
import com.openminis.app.config.readable.NumberUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrefsFields.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020,H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0012\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/openminis/app/config/fields/PrefsLongField;", "Lcom/openminis/app/config/ConfigField;", "path", "", "displayName", "description", "prefs", "Landroid/content/SharedPreferences;", "key", "defaultValue", "", "minValue", "maxValue", "risk", "Lcom/openminis/app/config/ConfigRisk;", "unit", "Lcom/openminis/app/config/readable/NumberUnit;", "zeroLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Lcom/openminis/app/config/ConfigRisk;Lcom/openminis/app/config/readable/NumberUnit;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getDisplayName", "getDescription", "Ljava/lang/Long;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "getReadable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "valueSchema", "Lcom/openminis/app/config/ConfigSchema;", "getValueSchema", "()Lcom/openminis/app/config/ConfigSchema;", "access", "Lcom/openminis/app/config/ConfigAccess;", "getAccess", "()Lcom/openminis/app/config/ConfigAccess;", "revertable", "", "getRevertable", "()Z", "read", "Lcom/openminis/app/config/ConfigValue;", "write", "", "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrefsLongField implements ConfigField {
    public static final int $stable = 8;
    private final long defaultValue;
    private final String description;
    private final String displayName;
    private final String key;
    private final Long maxValue;
    private final Long minValue;
    private final String path;
    private final SharedPreferences prefs;
    private final ConfigRisk risk;
    private final NumberUnit unit;
    private final String zeroLabel;

    public PrefsLongField(String path, String displayName, String description, SharedPreferences prefs, String key, long defaultValue, Long minValue, Long maxValue, ConfigRisk risk, NumberUnit unit, String zeroLabel) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.path = path;
        this.displayName = displayName;
        this.description = description;
        this.prefs = prefs;
        this.key = key;
        this.defaultValue = defaultValue;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.risk = risk;
        this.unit = unit;
        this.zeroLabel = zeroLabel;
    }

    public /* synthetic */ PrefsLongField(String str, String str2, String str3, SharedPreferences sharedPreferences, String str4, long j, Long l, Long l2, ConfigRisk configRisk, NumberUnit numberUnit, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, sharedPreferences, str4, j, (i & 64) != 0 ? null : l, (i & 128) != 0 ? null : l2, (i & 256) != 0 ? ConfigRisk.NORMAL : configRisk, (i & 512) != 0 ? NumberUnit.PLAIN : numberUnit, (i & 1024) != 0 ? null : str5);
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
        return new ConfigReadable(new ConfigValueFormatter.Number(this.unit, this.zeroLabel), (String) null, 2, (DefaultConstructorMarker) null);
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigSchema getValueSchema() {
        Long l = this.minValue;
        Integer numValueOf = l != null ? Integer.valueOf((int) l.longValue()) : null;
        Long l2 = this.maxValue;
        return new ConfigSchema.Int(numValueOf, l2 != null ? Integer.valueOf((int) l2.longValue()) : null);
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
        long v = this.prefs.contains(this.key) ? this.prefs.getLong(this.key, this.defaultValue) : this.defaultValue;
        return new ConfigValue.Int((int) v);
    }

    @Override // com.openminis.app.config.ConfigField
    public void write(ConfigValue value) throws ConfigError.InvalidValue, ConfigError.RegexMismatch, ConfigError.OutOfRange, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(value, "value");
        getValueSchema().validate(value);
        int i = ((ConfigValue.Int) value).getValue();
        this.prefs.edit().putLong(this.key, i).apply();
    }
}

package com.openminis.app.config.fields;

import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ConfigReadable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClosureField.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/openminis/app/config/fields/ReadOnlyField;", "Lcom/openminis/app/config/ConfigField;", "path", "", "displayName", "description", "valueSchema", "Lcom/openminis/app/config/ConfigSchema;", "risk", "Lcom/openminis/app/config/ConfigRisk;", "reader", "Lkotlin/Function0;", "Lcom/openminis/app/config/ConfigValue;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/config/ConfigSchema;Lcom/openminis/app/config/ConfigRisk;Lkotlin/jvm/functions/Function0;)V", "getPath", "()Ljava/lang/String;", "getDisplayName", "getDescription", "getValueSchema", "()Lcom/openminis/app/config/ConfigSchema;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "access", "Lcom/openminis/app/config/ConfigAccess;", "getAccess", "()Lcom/openminis/app/config/ConfigAccess;", "revertable", "", "getRevertable", "()Z", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "getReadable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "read", "write", "", "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadOnlyField implements ConfigField {
    public static final int $stable = 0;
    private final String description;
    private final String displayName;
    private final String path;
    private final Function0<ConfigValue> reader;
    private final ConfigRisk risk;
    private final ConfigSchema valueSchema;

    /* JADX WARN: Multi-variable type inference failed */
    public ReadOnlyField(String path, String displayName, String description, ConfigSchema valueSchema, ConfigRisk risk, Function0<? extends ConfigValue> reader) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(valueSchema, "valueSchema");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.path = path;
        this.displayName = displayName;
        this.description = description;
        this.valueSchema = valueSchema;
        this.risk = risk;
        this.reader = reader;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ReadOnlyField(String str, String str2, String str3, ConfigSchema configSchema, ConfigRisk configRisk, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ConfigRisk configRisk2;
        if ((i & 16) == 0) {
            configRisk2 = configRisk;
        } else {
            configRisk2 = ConfigRisk.NORMAL;
        }
        this(str, str2, str3, configSchema, configRisk2, function0);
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
    public ConfigSchema getValueSchema() {
        return this.valueSchema;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigRisk getRisk() {
        return this.risk;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigAccess getAccess() {
        return ConfigAccess.READONLY;
    }

    @Override // com.openminis.app.config.ConfigField
    public boolean getRevertable() {
        return false;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigReadable getReadable() {
        return ConfigReadable.INSTANCE.getNotWritable();
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigValue read() {
        return this.reader.invoke();
    }

    @Override // com.openminis.app.config.ConfigField
    public void write(ConfigValue value) throws ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new ConfigError.PermissionDenied("Read-only");
    }
}

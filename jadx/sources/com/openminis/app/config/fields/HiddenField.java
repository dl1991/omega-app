package com.openminis.app.config.fields;

import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ConfigReadable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClosureField.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\"H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/openminis/app/config/fields/HiddenField;", "Lcom/openminis/app/config/ConfigField;", "path", "", "displayName", "description", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getDisplayName", "getDescription", "valueSchema", "Lcom/openminis/app/config/ConfigSchema;", "getValueSchema", "()Lcom/openminis/app/config/ConfigSchema;", "access", "Lcom/openminis/app/config/ConfigAccess;", "getAccess", "()Lcom/openminis/app/config/ConfigAccess;", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "revertable", "", "getRevertable", "()Z", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "getReadable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "read", "Lcom/openminis/app/config/ConfigValue;", "write", "", "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HiddenField implements ConfigField {
    public static final int $stable = 0;
    private final String description;
    private final String displayName;
    private final String path;
    private final String reason;

    public HiddenField(String path, String displayName, String description, String reason) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.path = path;
        this.displayName = displayName;
        this.description = description;
        this.reason = reason;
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
        return ConfigSchema.Json.INSTANCE;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigAccess getAccess() {
        return ConfigAccess.HIDDEN;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigRisk getRisk() {
        return ConfigRisk.DESTRUCTIVE;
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
    public ConfigValue read() throws ConfigError.PermissionDenied {
        throw new ConfigError.PermissionDenied(this.reason);
    }

    @Override // com.openminis.app.config.ConfigField
    public void write(ConfigValue value) throws ConfigError.PermissionDenied {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new ConfigError.PermissionDenied(this.reason);
    }
}

package com.openminis.app.config;

import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.readable.ConfigReadable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigField.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001J\t\u0010\r\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0012\u0010\u0011\u001a\u00020\u0012X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0004X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\tR\u0012\u0010\u0017\u001a\u00020\u0004X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u0012\u0010\u0019\u001a\u00020\u0004X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\tR\u0012\u0010\u001b\u001a\u00020\u001cX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0012\u0010\u001f\u001a\u00020 X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010#\u001a\u00020$X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00048VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010\tR\u0012\u0010)\u001a\u00020*X\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/openminis/app/config/UnavailableField;", "Lcom/openminis/app/config/ConfigField;", "delegate", HelperHandoff.KEY_REASON, "", "<init>", "(Lcom/openminis/app/config/ConfigField;Ljava/lang/String;)V", "unavailableReason", "getUnavailableReason", "()Ljava/lang/String;", "normalize", "Lcom/openminis/app/config/ConfigValue;", "value", "read", "validate", "", "write", "access", "Lcom/openminis/app/config/ConfigAccess;", "getAccess", "()Lcom/openminis/app/config/ConfigAccess;", "description", "getDescription", "displayName", "getDisplayName", "path", "getPath", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "getReadable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "revertable", "", "getRevertable", "()Z", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "scope", "getScope", "valueSchema", "Lcom/openminis/app/config/ConfigSchema;", "getValueSchema", "()Lcom/openminis/app/config/ConfigSchema;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnavailableField implements ConfigField {
    public static final int $stable = 8;
    private final ConfigField delegate;
    private final String reason;
    private final String unavailableReason;

    @Override // com.openminis.app.config.ConfigField
    public ConfigAccess getAccess() {
        return this.delegate.getAccess();
    }

    @Override // com.openminis.app.config.ConfigField
    public String getDescription() {
        return this.delegate.getDescription();
    }

    @Override // com.openminis.app.config.ConfigField
    public String getDisplayName() {
        return this.delegate.getDisplayName();
    }

    @Override // com.openminis.app.config.ConfigField
    public String getPath() {
        return this.delegate.getPath();
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigReadable getReadable() {
        return this.delegate.getReadable();
    }

    @Override // com.openminis.app.config.ConfigField
    public boolean getRevertable() {
        return this.delegate.getRevertable();
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigRisk getRisk() {
        return this.delegate.getRisk();
    }

    @Override // com.openminis.app.config.ConfigField
    public String getScope() {
        return this.delegate.getScope();
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigSchema getValueSchema() {
        return this.delegate.getValueSchema();
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigValue normalize(ConfigValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this.delegate.normalize(value);
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigValue read() {
        return this.delegate.read();
    }

    @Override // com.openminis.app.config.ConfigField
    public void validate(ConfigValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.delegate.validate(value);
    }

    @Override // com.openminis.app.config.ConfigField
    public void write(ConfigValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.delegate.write(value);
    }

    public UnavailableField(ConfigField delegate, String reason) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.delegate = delegate;
        this.reason = reason;
        this.unavailableReason = this.reason;
    }

    @Override // com.openminis.app.config.ConfigField
    public String getUnavailableReason() {
        return this.unavailableReason;
    }
}

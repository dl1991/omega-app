package com.openminis.app.config.fields;

import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ConfigReadable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClosureField.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012H\u0016J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0012H\u0016J\b\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/openminis/app/config/fields/ClosureField;", "Lcom/openminis/app/config/ConfigField;", "path", "", "displayName", "description", "valueSchema", "Lcom/openminis/app/config/ConfigSchema;", "access", "Lcom/openminis/app/config/ConfigAccess;", "risk", "Lcom/openminis/app/config/ConfigRisk;", "revertable", "", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "reader", "Lkotlin/Function0;", "Lcom/openminis/app/config/ConfigValue;", "writer", "Lkotlin/Function1;", "", "normalizer", "validator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/config/ConfigSchema;Lcom/openminis/app/config/ConfigAccess;Lcom/openminis/app/config/ConfigRisk;ZLcom/openminis/app/config/readable/ConfigReadable;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getPath", "()Ljava/lang/String;", "getDisplayName", "getDescription", "getValueSchema", "()Lcom/openminis/app/config/ConfigSchema;", "getAccess", "()Lcom/openminis/app/config/ConfigAccess;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "getRevertable", "()Z", "getReadable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "normalize", "value", "validate", "read", "write", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClosureField implements ConfigField {
    public static final int $stable = 0;
    private final ConfigAccess access;
    private final String description;
    private final String displayName;
    private final Function1<ConfigValue, ConfigValue> normalizer;
    private final String path;
    private final ConfigReadable readable;
    private final Function0<ConfigValue> reader;
    private final boolean revertable;
    private final ConfigRisk risk;
    private final Function1<ConfigValue, Unit> validator;
    private final ConfigSchema valueSchema;
    private final Function1<ConfigValue, Unit> writer;

    /* JADX WARN: Multi-variable type inference failed */
    public ClosureField(String path, String displayName, String description, ConfigSchema valueSchema, ConfigAccess access, ConfigRisk risk, boolean revertable, ConfigReadable readable, Function0<? extends ConfigValue> reader, Function1<? super ConfigValue, Unit> writer, Function1<? super ConfigValue, ? extends ConfigValue> function1, Function1<? super ConfigValue, Unit> function2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(valueSchema, "valueSchema");
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(readable, "readable");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.path = path;
        this.displayName = displayName;
        this.description = description;
        this.valueSchema = valueSchema;
        this.access = access;
        this.risk = risk;
        this.revertable = revertable;
        this.readable = readable;
        this.reader = reader;
        this.writer = writer;
        this.normalizer = function1;
        this.validator = function2;
    }

    public /* synthetic */ ClosureField(String str, String str2, String str3, ConfigSchema configSchema, ConfigAccess configAccess, ConfigRisk configRisk, boolean z, ConfigReadable configReadable, Function0 function0, Function1 function1, Function1 function2, Function1 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, configSchema, (i & 16) != 0 ? ConfigAccess.READWRITE : configAccess, (i & 32) != 0 ? ConfigRisk.NORMAL : configRisk, (i & 64) != 0 ? true : z, configReadable, function0, function1, (i & 1024) != 0 ? null : function2, (i & 2048) != 0 ? null : function3);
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
    public ConfigAccess getAccess() {
        return this.access;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigRisk getRisk() {
        return this.risk;
    }

    @Override // com.openminis.app.config.ConfigField
    public boolean getRevertable() {
        return this.revertable;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigReadable getReadable() {
        return this.readable;
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigValue normalize(ConfigValue value) {
        ConfigValue configValueInvoke;
        Intrinsics.checkNotNullParameter(value, "value");
        Function1<ConfigValue, ConfigValue> function1 = this.normalizer;
        return (function1 == null || (configValueInvoke = function1.invoke(value)) == null) ? value : configValueInvoke;
    }

    @Override // com.openminis.app.config.ConfigField
    public void validate(ConfigValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Function1<ConfigValue, Unit> function1 = this.validator;
        if (function1 != null) {
            function1.invoke(value);
        }
    }

    @Override // com.openminis.app.config.ConfigField
    public ConfigValue read() {
        return this.reader.invoke();
    }

    @Override // com.openminis.app.config.ConfigField
    public void write(ConfigValue value) throws ConfigError.InvalidValue, ConfigError.RegexMismatch, ConfigError.OutOfRange, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(value, "value");
        getValueSchema().validate(value);
        this.writer.invoke(value);
    }
}

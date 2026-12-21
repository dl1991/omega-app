package com.openminis.app.config;

import com.openminis.app.config.readable.ConfigReadable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigField.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010\"\u001a\u00020!H\u0016J\b\u0010%\u001a\u00020!H&J\u0010\u0010&\u001a\u00020$2\u0006\u0010\"\u001a\u00020!H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R\u0014\u0010'\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0005¨\u0006)"}, d2 = {"Lcom/openminis/app/config/ConfigField;", "", "path", "", "getPath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "valueSchema", "Lcom/openminis/app/config/ConfigSchema;", "getValueSchema", "()Lcom/openminis/app/config/ConfigSchema;", "access", "Lcom/openminis/app/config/ConfigAccess;", "getAccess", "()Lcom/openminis/app/config/ConfigAccess;", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "revertable", "", "getRevertable", "()Z", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "getReadable", "()Lcom/openminis/app/config/readable/ConfigReadable;", "unavailableReason", "getUnavailableReason", "normalize", "Lcom/openminis/app/config/ConfigValue;", "value", "validate", "", "read", "write", "scope", "getScope", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ConfigField {
    ConfigAccess getAccess();

    String getDescription();

    String getDisplayName();

    String getPath();

    ConfigReadable getReadable();

    boolean getRevertable();

    ConfigRisk getRisk();

    String getScope();

    String getUnavailableReason();

    ConfigSchema getValueSchema();

    ConfigValue normalize(ConfigValue value);

    ConfigValue read();

    void validate(ConfigValue value);

    void write(ConfigValue value);

    /* JADX INFO: compiled from: ConfigField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getUnavailableReason(ConfigField $this) {
            return null;
        }

        public static ConfigValue normalize(ConfigField $this, ConfigValue value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        public static void validate(ConfigField $this, ConfigValue value) {
            Intrinsics.checkNotNullParameter(value, "value");
        }

        public static String getScope(ConfigField $this) {
            return StringsKt.substringBefore($this.getPath(), '.', "unknown");
        }
    }
}

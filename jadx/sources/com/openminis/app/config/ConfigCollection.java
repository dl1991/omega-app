package com.openminis.app.config;

import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.RedactedConfigValue;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConfigCollection.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015H&J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0003H&J\u0012\u0010%\u001a\u0004\u0018\u00010\u00032\u0006\u0010\"\u001a\u00020\u0003H&J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00152\u0006\u0010\u001e\u001a\u00020(H&J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u00152\u0006\u0010\"\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0012\u0010#\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005¨\u0006*"}, d2 = {"Lcom/openminis/app/config/ConfigCollection;", "", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "addable", "", "getAddable", "()Z", "removable", "getRemovable", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "childIds", "", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "id", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ConfigCollection {
    String add(ConfigValue payload);

    List<String> childIds();

    String entityLabel(String id);

    List<ConfigField> fields(String forId);

    ConfigSchema getAddPayloadSchema();

    boolean getAddable();

    String getBasePath();

    String getDescription();

    String getDisplayName();

    String getReadableSubjectFormat();

    boolean getRemovable();

    ConfigRisk getRisk();

    List<ReadableLine> readableForAdd(RedactedConfigValue payload);

    List<ReadableLine> readableForRemove(String id);

    void remove(String id);

    /* JADX INFO: compiled from: ConfigCollection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getAddable(ConfigCollection $this) {
            return true;
        }

        public static boolean getRemovable(ConfigCollection $this) {
            return true;
        }

        public static ConfigRisk getRisk(ConfigCollection $this) {
            return ConfigRisk.SENSITIVE;
        }

        public static ConfigSchema getAddPayloadSchema(ConfigCollection $this) {
            return ConfigSchema.Json.INSTANCE;
        }
    }
}

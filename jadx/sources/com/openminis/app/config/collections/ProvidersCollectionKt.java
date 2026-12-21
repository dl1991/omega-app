package com.openminis.app.config.collections;

import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigWriteWarnings;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: ProvidersCollection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"envRefRegex", "Lkotlin/text/Regex;", "resolveEnvReference", "", "envVars", "Lcom/openminis/app/data/repository/EnvVarRepository;", "raw", "fieldName", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProvidersCollectionKt {
    private static final Regex envRefRegex = new Regex("^\\$\\$([A-Za-z_][A-Za-z0-9_]*)$");

    public static final String resolveEnvReference(EnvVarRepository envVars, String raw, String fieldName) throws ConfigError.InvalidValue {
        Intrinsics.checkNotNullParameter(envVars, "envVars");
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        MatchResult m = envRefRegex.matchEntire(raw);
        if (m == null) {
            return raw;
        }
        String key = m.getGroupValues().get(1);
        String resolved = envVars.getValue(key);
        if (resolved == null) {
            throw new ConfigError.InvalidValue(fieldName + " references env var $$" + key + ", but no such env var exists. Create it first via [Set " + key + "](minis://settings/environments?create_key=" + key + "&create_value=).");
        }
        if (envVars.isDisabled(key)) {
            String message = fieldName + " references env var $$" + key + ", which is disabled; it resolved to an empty string. Enable it in [Environment Variables](minis://settings/environments?create_key=" + key + ") and set " + fieldName + " again.";
            AppLogger.INSTANCE.warning("ProvidersCollection", "[EnvVar] " + message);
            ConfigWriteWarnings.INSTANCE.add(message);
            return "";
        }
        if (resolved.length() == 0) {
            throw new ConfigError.InvalidValue(fieldName + " references env var $$" + key + " but its value is empty.");
        }
        return resolved;
    }
}

package com.openminis.app.backup;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/backup/BackupFormat;", "", "<init>", "()V", "CURRENT", "", "FILE_EXTENSION", "MIME_TYPE", "MAX_SHARD_BYTES", "", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "secretsJson", "encodeSecrets", "secrets", "Lcom/openminis/app/backup/BackupSecrets;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupFormat {
    public static final String CURRENT = "minisbak/1";
    public static final String FILE_EXTENSION = "minisbak";
    public static final int MAX_SHARD_BYTES = 67108864;
    public static final String MIME_TYPE = "application/x-minisbak";
    public static final BackupFormat INSTANCE = new BackupFormat();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.backup.BackupFormat$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BackupFormat.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Json secretsJson = JsonKt.Json(json, new Function1() { // from class: com.openminis.app.backup.BackupFormat$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BackupFormat.secretsJson$lambda$1((JsonBuilder) obj);
        }
    });
    public static final int $stable = 8;

    private BackupFormat() {
    }

    public final Json getJson() {
        return json;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setExplicitNulls(false);
        Json.setCoerceInputValues(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit secretsJson$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final String encodeSecrets(BackupSecrets secrets) {
        Intrinsics.checkNotNullParameter(secrets, "secrets");
        return secretsJson.encodeToString(BackupSecrets.INSTANCE.serializer(), secrets);
    }
}

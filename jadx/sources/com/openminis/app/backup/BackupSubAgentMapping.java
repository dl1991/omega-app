package com.openminis.app.backup;

import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.ThinkingLevel;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BackupSubAgents.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/backup/BackupSubAgentMapping;", "", "<init>", "()V", "FILE_BASE", "", "RECORD_TYPE", "exportable", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "roster", "toRecord", "Lcom/openminis/app/backup/BackupSubAgentRecord;", "def", "fromRecord", "r", "parseMillis", "", "iso", "parseMillis$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupSubAgentMapping {
    public static final int $stable = 0;
    public static final String FILE_BASE = "sub_agents";
    public static final BackupSubAgentMapping INSTANCE = new BackupSubAgentMapping();
    public static final String RECORD_TYPE = "SubAgentV1";

    private BackupSubAgentMapping() {
    }

    public final List<SubAgentDefinition> exportable(List<SubAgentDefinition> roster) {
        Intrinsics.checkNotNullParameter(roster, "roster");
        List<SubAgentDefinition> $this$filter$iv = roster;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SubAgentDefinition it = (SubAgentDefinition) element$iv$iv;
            if ((it.isBuiltIn() || Intrinsics.areEqual(it.getId(), SubAgentDefinition.BUILT_IN_ID)) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final BackupSubAgentRecord toRecord(SubAgentDefinition def) {
        String lowerCase;
        String strName;
        Intrinsics.checkNotNullParameter(def, "def");
        String id = def.getId();
        String name = def.getName();
        String description = def.getDescription();
        String instructions = def.getInstructions();
        String modelGroupId = def.getModelGroupId();
        int sortOrder = def.getSortOrder();
        String string = Instant.ofEpochMilli(def.getUpdatedAt()).truncatedTo(ChronoUnit.SECONDS).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ThinkingLevel thinkingLevelOverride = def.getThinkingLevelOverride();
        if (thinkingLevelOverride == null || (strName = thinkingLevelOverride.name()) == null) {
            lowerCase = null;
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return new BackupSubAgentRecord(id, name, description, instructions, modelGroupId, sortOrder, string, lowerCase);
    }

    public final SubAgentDefinition fromRecord(BackupSubAgentRecord r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (StringsKt.isBlank(r.getId()) || Intrinsics.areEqual(r.getId(), SubAgentDefinition.BUILT_IN_ID) || StringsKt.isBlank(r.getName())) {
            return null;
        }
        String id = r.getId();
        String name = r.getName();
        String subAgentDescription = r.getSubAgentDescription();
        String instructions = r.getInstructions();
        String it = r.getModelGroupId();
        String str = (it == null || StringsKt.isBlank(it)) ? null : it;
        String it2 = r.getThinkingLevelOverride();
        return new SubAgentDefinition(id, name, subAgentDescription, instructions, str, it2 != null ? ThinkingLevel.INSTANCE.parseOrNull(it2) : null, false, r.getSortOrder(), parseMillis$app_githubDebug(r.getUpdatedAt()));
    }

    public final long parseMillis$app_githubDebug(String iso) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(iso, "iso");
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupSubAgentMapping backupSubAgentMapping = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Long.valueOf(Instant.parse(iso).toEpochMilli()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Long.valueOf(OffsetDateTime.parse(iso).toInstant().toEpochMilli()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = 0L;
        }
        return ((Number) objM13175constructorimpl).longValue();
    }
}

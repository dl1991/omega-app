package com.openminis.app.backup;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: BackupSubAgents.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rBi\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\tHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u00064"}, d2 = {"Lcom/openminis/app/backup/BackupSubAgentRecord;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "subAgentDescription", "instructions", "modelGroupId", "sortOrder", "", "updatedAt", "thinkingLevelOverride", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getSubAgentDescription", "getInstructions", "getModelGroupId", "getSortOrder", "()I", "getUpdatedAt", "getThinkingLevelOverride", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupSubAgentRecord {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final String instructions;
    private final String modelGroupId;
    private final String name;
    private final int sortOrder;
    private final String subAgentDescription;
    private final String thinkingLevelOverride;
    private final String updatedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubAgentDescription() {
        return this.subAgentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModelGroupId() {
        return this.modelGroupId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getThinkingLevelOverride() {
        return this.thinkingLevelOverride;
    }

    public final BackupSubAgentRecord copy(String id, String name, String subAgentDescription, String instructions, String modelGroupId, int sortOrder, String updatedAt, String thinkingLevelOverride) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subAgentDescription, "subAgentDescription");
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new BackupSubAgentRecord(id, name, subAgentDescription, instructions, modelGroupId, sortOrder, updatedAt, thinkingLevelOverride);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupSubAgentRecord)) {
            return false;
        }
        BackupSubAgentRecord backupSubAgentRecord = (BackupSubAgentRecord) other;
        return Intrinsics.areEqual(this.id, backupSubAgentRecord.id) && Intrinsics.areEqual(this.name, backupSubAgentRecord.name) && Intrinsics.areEqual(this.subAgentDescription, backupSubAgentRecord.subAgentDescription) && Intrinsics.areEqual(this.instructions, backupSubAgentRecord.instructions) && Intrinsics.areEqual(this.modelGroupId, backupSubAgentRecord.modelGroupId) && this.sortOrder == backupSubAgentRecord.sortOrder && Intrinsics.areEqual(this.updatedAt, backupSubAgentRecord.updatedAt) && Intrinsics.areEqual(this.thinkingLevelOverride, backupSubAgentRecord.thinkingLevelOverride);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.subAgentDescription.hashCode()) * 31) + this.instructions.hashCode()) * 31) + (this.modelGroupId == null ? 0 : this.modelGroupId.hashCode())) * 31) + Integer.hashCode(this.sortOrder)) * 31) + this.updatedAt.hashCode()) * 31) + (this.thinkingLevelOverride != null ? this.thinkingLevelOverride.hashCode() : 0);
    }

    public String toString() {
        return "BackupSubAgentRecord(id=" + this.id + ", name=" + this.name + ", subAgentDescription=" + this.subAgentDescription + ", instructions=" + this.instructions + ", modelGroupId=" + this.modelGroupId + ", sortOrder=" + this.sortOrder + ", updatedAt=" + this.updatedAt + ", thinkingLevelOverride=" + this.thinkingLevelOverride + ")";
    }

    /* JADX INFO: compiled from: BackupSubAgents.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupSubAgentRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupSubAgentRecord;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BackupSubAgentRecord> serializer() {
            return BackupSubAgentRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BackupSubAgentRecord(int seen0, String id, String name, String subAgentDescription, String instructions, String modelGroupId, int sortOrder, String updatedAt, String thinkingLevelOverride, SerializationConstructorMarker serializationConstructorMarker) {
        if (111 != (seen0 & 111)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 111, BackupSubAgentRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.name = name;
        this.subAgentDescription = subAgentDescription;
        this.instructions = instructions;
        if ((seen0 & 16) == 0) {
            this.modelGroupId = null;
        } else {
            this.modelGroupId = modelGroupId;
        }
        this.sortOrder = sortOrder;
        this.updatedAt = updatedAt;
        if ((seen0 & 128) == 0) {
            this.thinkingLevelOverride = null;
        } else {
            this.thinkingLevelOverride = thinkingLevelOverride;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(BackupSubAgentRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.subAgentDescription);
        output.encodeStringElement(serialDesc, 3, self.instructions);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.modelGroupId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.modelGroupId);
        }
        output.encodeIntElement(serialDesc, 5, self.sortOrder);
        output.encodeStringElement(serialDesc, 6, self.updatedAt);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.thinkingLevelOverride != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.thinkingLevelOverride);
        }
    }

    public BackupSubAgentRecord(String id, String name, String subAgentDescription, String instructions, String modelGroupId, int sortOrder, String updatedAt, String thinkingLevelOverride) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subAgentDescription, "subAgentDescription");
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.name = name;
        this.subAgentDescription = subAgentDescription;
        this.instructions = instructions;
        this.modelGroupId = modelGroupId;
        this.sortOrder = sortOrder;
        this.updatedAt = updatedAt;
        this.thinkingLevelOverride = thinkingLevelOverride;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BackupSubAgentRecord(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        if ((i2 & 16) == 0) {
            str8 = str5;
        } else {
            str8 = null;
        }
        if ((i2 & 128) == 0) {
            str9 = str7;
        } else {
            str9 = null;
        }
        this(str, str2, str3, str4, str8, i, str6, str9);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSubAgentDescription() {
        return this.subAgentDescription;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final String getModelGroupId() {
        return this.modelGroupId;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getThinkingLevelOverride() {
        return this.thinkingLevelOverride;
    }
}

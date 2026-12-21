package com.openminis.app.backup;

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

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002;<B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0006HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u0006="}, d2 = {"Lcom/openminis/app/backup/BackupThinkingRuleRecord;", "", "id", "", "instanceId", "sortOrder", "", "scopeKind", "scopePattern", "wireFormatJson", "echoField", "echoTiming", "label", "createdAt", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getInstanceId", "getSortOrder", "()I", "getScopeKind", "getScopePattern", "getWireFormatJson", "getEchoField", "getEchoTiming", "getLabel", "getCreatedAt", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupThinkingRuleRecord {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String createdAt;
    private final String echoField;
    private final String echoTiming;
    private final String id;
    private final String instanceId;
    private final String label;
    private final String scopeKind;
    private final String scopePattern;
    private final int sortOrder;
    private final String updatedAt;
    private final String wireFormatJson;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScopeKind() {
        return this.scopeKind;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScopePattern() {
        return this.scopePattern;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWireFormatJson() {
        return this.wireFormatJson;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEchoField() {
        return this.echoField;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEchoTiming() {
        return this.echoTiming;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final BackupThinkingRuleRecord copy(String id, String instanceId, int sortOrder, String scopeKind, String scopePattern, String wireFormatJson, String echoField, String echoTiming, String label, String createdAt, String updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(scopeKind, "scopeKind");
        Intrinsics.checkNotNullParameter(wireFormatJson, "wireFormatJson");
        Intrinsics.checkNotNullParameter(label, "label");
        return new BackupThinkingRuleRecord(id, instanceId, sortOrder, scopeKind, scopePattern, wireFormatJson, echoField, echoTiming, label, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupThinkingRuleRecord)) {
            return false;
        }
        BackupThinkingRuleRecord backupThinkingRuleRecord = (BackupThinkingRuleRecord) other;
        return Intrinsics.areEqual(this.id, backupThinkingRuleRecord.id) && Intrinsics.areEqual(this.instanceId, backupThinkingRuleRecord.instanceId) && this.sortOrder == backupThinkingRuleRecord.sortOrder && Intrinsics.areEqual(this.scopeKind, backupThinkingRuleRecord.scopeKind) && Intrinsics.areEqual(this.scopePattern, backupThinkingRuleRecord.scopePattern) && Intrinsics.areEqual(this.wireFormatJson, backupThinkingRuleRecord.wireFormatJson) && Intrinsics.areEqual(this.echoField, backupThinkingRuleRecord.echoField) && Intrinsics.areEqual(this.echoTiming, backupThinkingRuleRecord.echoTiming) && Intrinsics.areEqual(this.label, backupThinkingRuleRecord.label) && Intrinsics.areEqual(this.createdAt, backupThinkingRuleRecord.createdAt) && Intrinsics.areEqual(this.updatedAt, backupThinkingRuleRecord.updatedAt);
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.instanceId.hashCode()) * 31) + Integer.hashCode(this.sortOrder)) * 31) + this.scopeKind.hashCode()) * 31) + (this.scopePattern == null ? 0 : this.scopePattern.hashCode())) * 31) + this.wireFormatJson.hashCode()) * 31) + (this.echoField == null ? 0 : this.echoField.hashCode())) * 31) + (this.echoTiming == null ? 0 : this.echoTiming.hashCode())) * 31) + this.label.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.updatedAt != null ? this.updatedAt.hashCode() : 0);
    }

    public String toString() {
        return "BackupThinkingRuleRecord(id=" + this.id + ", instanceId=" + this.instanceId + ", sortOrder=" + this.sortOrder + ", scopeKind=" + this.scopeKind + ", scopePattern=" + this.scopePattern + ", wireFormatJson=" + this.wireFormatJson + ", echoField=" + this.echoField + ", echoTiming=" + this.echoTiming + ", label=" + this.label + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupThinkingRuleRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupThinkingRuleRecord;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BackupThinkingRuleRecord> serializer() {
            return BackupThinkingRuleRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BackupThinkingRuleRecord(int seen0, String id, String instanceId, int sortOrder, String scopeKind, String scopePattern, String wireFormatJson, String echoField, String echoTiming, String label, String createdAt, String updatedAt, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupThinkingRuleRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.instanceId = instanceId;
        if ((seen0 & 4) == 0) {
            this.sortOrder = 0;
        } else {
            this.sortOrder = sortOrder;
        }
        if ((seen0 & 8) == 0) {
            this.scopeKind = "allModels";
        } else {
            this.scopeKind = scopeKind;
        }
        if ((seen0 & 16) == 0) {
            this.scopePattern = null;
        } else {
            this.scopePattern = scopePattern;
        }
        if ((seen0 & 32) == 0) {
            this.wireFormatJson = "{}";
        } else {
            this.wireFormatJson = wireFormatJson;
        }
        if ((seen0 & 64) == 0) {
            this.echoField = null;
        } else {
            this.echoField = echoField;
        }
        if ((seen0 & 128) == 0) {
            this.echoTiming = null;
        } else {
            this.echoTiming = echoTiming;
        }
        if ((seen0 & 256) == 0) {
            this.label = "";
        } else {
            this.label = label;
        }
        if ((seen0 & 512) == 0) {
            this.createdAt = null;
        } else {
            this.createdAt = createdAt;
        }
        if ((seen0 & 1024) == 0) {
            this.updatedAt = null;
        } else {
            this.updatedAt = updatedAt;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(BackupThinkingRuleRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.instanceId);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.sortOrder != 0) {
            output.encodeIntElement(serialDesc, 2, self.sortOrder);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.scopeKind, "allModels")) {
            output.encodeStringElement(serialDesc, 3, self.scopeKind);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.scopePattern != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.scopePattern);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.wireFormatJson, "{}")) {
            output.encodeStringElement(serialDesc, 5, self.wireFormatJson);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.echoField != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.echoField);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.echoTiming != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.echoTiming);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.label, "")) {
            output.encodeStringElement(serialDesc, 8, self.label);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.createdAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.createdAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.updatedAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.updatedAt);
        }
    }

    public BackupThinkingRuleRecord(String id, String instanceId, int sortOrder, String scopeKind, String scopePattern, String wireFormatJson, String echoField, String echoTiming, String label, String createdAt, String updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(scopeKind, "scopeKind");
        Intrinsics.checkNotNullParameter(wireFormatJson, "wireFormatJson");
        Intrinsics.checkNotNullParameter(label, "label");
        this.id = id;
        this.instanceId = instanceId;
        this.sortOrder = sortOrder;
        this.scopeKind = scopeKind;
        this.scopePattern = scopePattern;
        this.wireFormatJson = wireFormatJson;
        this.echoField = echoField;
        this.echoTiming = echoTiming;
        this.label = label;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ BackupThinkingRuleRecord(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? "allModels" : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? "{}" : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? "" : str8, (i2 & 512) != 0 ? null : str9, (i2 & 1024) != 0 ? null : str10);
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final String getScopeKind() {
        return this.scopeKind;
    }

    public final String getScopePattern() {
        return this.scopePattern;
    }

    public final String getWireFormatJson() {
        return this.wireFormatJson;
    }

    public final String getEchoField() {
        return this.echoField;
    }

    public final String getEchoTiming() {
        return this.echoTiming;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }
}

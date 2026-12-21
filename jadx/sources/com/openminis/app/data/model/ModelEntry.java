package com.openminis.app.data.model;

import com.openminis.app.backup.Iso8601MillisNullableSerializer;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ProviderConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002BCBW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010Bg\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\"Jb\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0012HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001J%\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0001¢\u0006\u0002\bAR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010#\u0012\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\"R \u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010#\u0012\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\"R\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u0017R\u0011\u0010(\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001eR\u0011\u0010)\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b*\u0010\u001bR\u0011\u0010+\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b+\u0010\u001e¨\u0006D"}, d2 = {"Lcom/openminis/app/data/model/ModelEntry;", "", "providerInstanceId", "", "baseModel", "Lcom/openminis/app/data/model/LLMModel;", "overrides", "Lcom/openminis/app/data/model/ModelOverrides;", "isCustom", "", "isHidden", "uuid", "userModifiedAt", "", "absentSince", "<init>", "(Ljava/lang/String;Lcom/openminis/app/data/model/LLMModel;Lcom/openminis/app/data/model/ModelOverrides;ZZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/openminis/app/data/model/LLMModel;Lcom/openminis/app/data/model/ModelOverrides;ZZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProviderInstanceId", "()Ljava/lang/String;", "getBaseModel$annotations", "()V", "getBaseModel", "()Lcom/openminis/app/data/model/LLMModel;", "getOverrides", "()Lcom/openminis/app/data/model/ModelOverrides;", "()Z", "getUuid", "getUserModifiedAt$annotations", "getUserModifiedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAbsentSince$annotations", "getAbsentSince", "id", "getId", "isUnavailableFromProvider", "model", "getModel", "isUserModified", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/openminis/app/data/model/LLMModel;Lcom/openminis/app/data/model/ModelOverrides;ZZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/openminis/app/data/model/ModelEntry;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ModelEntry {
    private final Long absentSince;
    private final LLMModel baseModel;
    private final boolean isCustom;
    private final boolean isHidden;
    private final ModelOverrides overrides;
    private final String providerInstanceId;
    private final Long userModifiedAt;
    private final String uuid;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Serializable(with = Iso8601MillisNullableSerializer.class)
    public static /* synthetic */ void getAbsentSince$annotations() {
    }

    @SerialName("model")
    public static /* synthetic */ void getBaseModel$annotations() {
    }

    @Serializable(with = Iso8601MillisNullableSerializer.class)
    public static /* synthetic */ void getUserModifiedAt$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LLMModel getBaseModel() {
        return this.baseModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ModelOverrides getOverrides() {
        return this.overrides;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCustom() {
        return this.isCustom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsHidden() {
        return this.isHidden;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getUserModifiedAt() {
        return this.userModifiedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getAbsentSince() {
        return this.absentSince;
    }

    public final ModelEntry copy(String providerInstanceId, LLMModel baseModel, ModelOverrides overrides, boolean isCustom, boolean isHidden, String uuid, Long userModifiedAt, Long absentSince) {
        Intrinsics.checkNotNullParameter(providerInstanceId, "providerInstanceId");
        Intrinsics.checkNotNullParameter(baseModel, "baseModel");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new ModelEntry(providerInstanceId, baseModel, overrides, isCustom, isHidden, uuid, userModifiedAt, absentSince);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelEntry)) {
            return false;
        }
        ModelEntry modelEntry = (ModelEntry) other;
        return Intrinsics.areEqual(this.providerInstanceId, modelEntry.providerInstanceId) && Intrinsics.areEqual(this.baseModel, modelEntry.baseModel) && Intrinsics.areEqual(this.overrides, modelEntry.overrides) && this.isCustom == modelEntry.isCustom && this.isHidden == modelEntry.isHidden && Intrinsics.areEqual(this.uuid, modelEntry.uuid) && Intrinsics.areEqual(this.userModifiedAt, modelEntry.userModifiedAt) && Intrinsics.areEqual(this.absentSince, modelEntry.absentSince);
    }

    public int hashCode() {
        return (((((((((((((this.providerInstanceId.hashCode() * 31) + this.baseModel.hashCode()) * 31) + this.overrides.hashCode()) * 31) + Boolean.hashCode(this.isCustom)) * 31) + Boolean.hashCode(this.isHidden)) * 31) + this.uuid.hashCode()) * 31) + (this.userModifiedAt == null ? 0 : this.userModifiedAt.hashCode())) * 31) + (this.absentSince != null ? this.absentSince.hashCode() : 0);
    }

    public String toString() {
        return "ModelEntry(providerInstanceId=" + this.providerInstanceId + ", baseModel=" + this.baseModel + ", overrides=" + this.overrides + ", isCustom=" + this.isCustom + ", isHidden=" + this.isHidden + ", uuid=" + this.uuid + ", userModifiedAt=" + this.userModifiedAt + ", absentSince=" + this.absentSince + ")";
    }

    /* JADX INFO: compiled from: ProviderConfig.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/model/ModelEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/model/ModelEntry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ModelEntry> serializer() {
            return ModelEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ModelEntry(int seen0, String providerInstanceId, LLMModel baseModel, ModelOverrides overrides, boolean isCustom, boolean isHidden, String uuid, Long userModifiedAt, Long absentSince, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, ModelEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.providerInstanceId = providerInstanceId;
        this.baseModel = baseModel;
        if ((seen0 & 4) == 0) {
            this.overrides = new ModelOverrides((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null);
        } else {
            this.overrides = overrides;
        }
        if ((seen0 & 8) == 0) {
            this.isCustom = false;
        } else {
            this.isCustom = isCustom;
        }
        if ((seen0 & 16) == 0) {
            this.isHidden = false;
        } else {
            this.isHidden = isHidden;
        }
        if ((seen0 & 32) == 0) {
            this.uuid = UUID.randomUUID().toString();
        } else {
            this.uuid = uuid;
        }
        if ((seen0 & 64) == 0) {
            this.userModifiedAt = null;
        } else {
            this.userModifiedAt = userModifiedAt;
        }
        if ((seen0 & 128) == 0) {
            this.absentSince = null;
        } else {
            this.absentSince = absentSince;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001d  */
    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(ModelEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        boolean z;
        output.encodeStringElement(serialDesc, 0, self.providerInstanceId);
        output.encodeSerializableElement(serialDesc, 1, LLMModel$$serializer.INSTANCE, self.baseModel);
        if (output.shouldEncodeElementDefault(serialDesc, 2)) {
            z = true;
        } else {
            if (Intrinsics.areEqual(self.overrides, new ModelOverrides((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null))) {
                z = false;
            } else {
                z = true;
            }
        }
        if (z) {
            output.encodeSerializableElement(serialDesc, 2, ModelOverrides$$serializer.INSTANCE, self.overrides);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isCustom) {
            output.encodeBooleanElement(serialDesc, 3, self.isCustom);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isHidden) {
            output.encodeBooleanElement(serialDesc, 4, self.isHidden);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.uuid, UUID.randomUUID().toString())) {
            output.encodeStringElement(serialDesc, 5, self.uuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.userModifiedAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, Iso8601MillisNullableSerializer.INSTANCE, self.userModifiedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.absentSince != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, Iso8601MillisNullableSerializer.INSTANCE, self.absentSince);
        }
    }

    public ModelEntry(String providerInstanceId, LLMModel baseModel, ModelOverrides overrides, boolean isCustom, boolean isHidden, String uuid, Long userModifiedAt, Long absentSince) {
        Intrinsics.checkNotNullParameter(providerInstanceId, "providerInstanceId");
        Intrinsics.checkNotNullParameter(baseModel, "baseModel");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.providerInstanceId = providerInstanceId;
        this.baseModel = baseModel;
        this.overrides = overrides;
        this.isCustom = isCustom;
        this.isHidden = isHidden;
        this.uuid = uuid;
        this.userModifiedAt = userModifiedAt;
        this.absentSince = absentSince;
    }

    public /* synthetic */ ModelEntry(String str, LLMModel lLMModel, ModelOverrides modelOverrides, boolean z, boolean z2, String str2, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, lLMModel, (i & 4) != 0 ? new ModelOverrides((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null) : modelOverrides, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? UUID.randomUUID().toString() : str2, (i & 64) != 0 ? null : l, (i & 128) != 0 ? null : l2);
    }

    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    public final LLMModel getBaseModel() {
        return this.baseModel;
    }

    public final ModelOverrides getOverrides() {
        return this.overrides;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final boolean isHidden() {
        return this.isHidden;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final Long getUserModifiedAt() {
        return this.userModifiedAt;
    }

    public final Long getAbsentSince() {
        return this.absentSince;
    }

    public final String getId() {
        return this.uuid;
    }

    public final boolean isUnavailableFromProvider() {
        return this.absentSince != null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    public final LLMModel getModel() {
        List<String> list;
        List<String> list2;
        List<String> effectiveInputModalities = LLMModelKt.getEffectiveInputModalities(this.baseModel);
        List<String> effectiveOutputModalities = LLMModelKt.getEffectiveOutputModalities(this.baseModel);
        boolean fallbackPending = (this.baseModel.getInputModalities() == null && effectiveInputModalities != null) || (this.baseModel.getOutputModalities() == null && effectiveOutputModalities != null);
        if (this.overrides.isEmpty() && !fallbackPending) {
            return this.baseModel;
        }
        LLMModel lLMModel = this.baseModel;
        String displayName = this.overrides.getDisplayName();
        if (displayName == null) {
            displayName = this.baseModel.getDisplayName();
        }
        String str = displayName;
        Integer maxOutputTokens = this.overrides.getMaxOutputTokens();
        if (maxOutputTokens == null) {
            maxOutputTokens = this.baseModel.getMaxOutputTokens();
        }
        Integer num = maxOutputTokens;
        Integer contextWindow = this.overrides.getContextWindow();
        if (contextWindow == null) {
            contextWindow = this.baseModel.getContextWindow();
        }
        Integer num2 = contextWindow;
        Boolean supportsReasoning = this.overrides.getSupportsReasoning();
        if (supportsReasoning == null) {
            supportsReasoning = this.baseModel.getSupportsReasoning();
        }
        Boolean bool = supportsReasoning;
        List<String> inputModalities = this.overrides.getInputModalities();
        if (inputModalities == null) {
            list = effectiveInputModalities;
        } else {
            List<String> listNormalizeModalities = LLMModelKt.normalizeModalities(inputModalities);
            if (listNormalizeModalities == null) {
                listNormalizeModalities = CollectionsKt.emptyList();
            }
            if (listNormalizeModalities != null) {
                list = listNormalizeModalities;
            } else {
                list = effectiveInputModalities;
            }
        }
        List<String> outputModalities = this.overrides.getOutputModalities();
        if (outputModalities == null) {
            list2 = effectiveOutputModalities;
        } else {
            List<String> listNormalizeModalities2 = LLMModelKt.normalizeModalities(outputModalities);
            if (listNormalizeModalities2 == null) {
                listNormalizeModalities2 = CollectionsKt.emptyList();
            }
            if (listNormalizeModalities2 != null) {
                list2 = listNormalizeModalities2;
            } else {
                list2 = effectiveOutputModalities;
            }
        }
        return lLMModel.copy((13221 & 1) != 0 ? lLMModel.id : null, (13221 & 2) != 0 ? lLMModel.displayName : str, (13221 & 4) != 0 ? lLMModel.provider : null, (13221 & 8) != 0 ? lLMModel.contextWindow : num2, (13221 & 16) != 0 ? lLMModel.maxOutputTokens : num, (13221 & 32) != 0 ? lLMModel.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? lLMModel.supportsReasoning : bool, (13221 & 128) != 0 ? lLMModel.interleavedReasoningField : null, (13221 & 256) != 0 ? lLMModel.reasoningEffortValues : null, (13221 & 512) != 0 ? lLMModel.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? lLMModel.inputModalities : list, (13221 & 2048) != 0 ? lLMModel.outputModalities : list2, (13221 & 4096) != 0 ? lLMModel.voiceRole : null, (13221 & 8192) != 0 ? lLMModel.serviceTiers : null);
    }

    public final boolean isUserModified() {
        return this.isCustom || this.isHidden || !this.overrides.isEmpty();
    }
}

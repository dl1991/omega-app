package com.openminis.app.data.model;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: compiled from: ProviderConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 M2\u00020\u0001:\u0002LMB£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016B¡\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0015\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\"J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010*J\u0017\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0014HÆ\u0003Jª\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\b2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0005HÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010+\u001a\u0004\b,\u0010*R\u001f\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u00101\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006N"}, d2 = {"Lcom/openminis/app/data/model/ModelOverrides;", "", "displayName", "", "maxOutputTokens", "", "contextWindow", "supportsReasoning", "", "inputModalities", "", "outputModalities", "maxThinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "temperature", "", "topP", "customHeaders", "", "extraBodyParams", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/Map;Lkotlinx/serialization/json/JsonObject;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/Map;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDisplayName", "()Ljava/lang/String;", "getMaxOutputTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContextWindow", "getSupportsReasoning", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInputModalities", "()Ljava/util/List;", "getOutputModalities", "getMaxThinkingLevel", "()Lcom/openminis/app/data/model/ThinkingLevel;", "getTemperature", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTopP", "getCustomHeaders", "()Ljava/util/Map;", "getExtraBodyParams", "()Lkotlinx/serialization/json/JsonObject;", "isEmpty", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/Map;Lkotlinx/serialization/json/JsonObject;)Lcom/openminis/app/data/model/ModelOverrides;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ModelOverrides {
    private final Integer contextWindow;
    private final Map<String, String> customHeaders;
    private final String displayName;
    private final JsonObject extraBodyParams;
    private final List<String> inputModalities;
    private final Integer maxOutputTokens;
    private final ThinkingLevel maxThinkingLevel;
    private final List<String> outputModalities;
    private final Boolean supportsReasoning;
    private final Double temperature;
    private final Double topP;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), null};

    public ModelOverrides() {
        this((String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2047, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final Map<String, String> component10() {
        return this.customHeaders;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final JsonObject getExtraBodyParams() {
        return this.extraBodyParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getContextWindow() {
        return this.contextWindow;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSupportsReasoning() {
        return this.supportsReasoning;
    }

    public final List<String> component5() {
        return this.inputModalities;
    }

    public final List<String> component6() {
        return this.outputModalities;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ThinkingLevel getMaxThinkingLevel() {
        return this.maxThinkingLevel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getTopP() {
        return this.topP;
    }

    public final ModelOverrides copy(String displayName, Integer maxOutputTokens, Integer contextWindow, Boolean supportsReasoning, List<String> inputModalities, List<String> outputModalities, ThinkingLevel maxThinkingLevel, Double temperature, Double topP, Map<String, String> customHeaders, JsonObject extraBodyParams) {
        return new ModelOverrides(displayName, maxOutputTokens, contextWindow, supportsReasoning, inputModalities, outputModalities, maxThinkingLevel, temperature, topP, customHeaders, extraBodyParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelOverrides)) {
            return false;
        }
        ModelOverrides modelOverrides = (ModelOverrides) other;
        return Intrinsics.areEqual(this.displayName, modelOverrides.displayName) && Intrinsics.areEqual(this.maxOutputTokens, modelOverrides.maxOutputTokens) && Intrinsics.areEqual(this.contextWindow, modelOverrides.contextWindow) && Intrinsics.areEqual(this.supportsReasoning, modelOverrides.supportsReasoning) && Intrinsics.areEqual(this.inputModalities, modelOverrides.inputModalities) && Intrinsics.areEqual(this.outputModalities, modelOverrides.outputModalities) && this.maxThinkingLevel == modelOverrides.maxThinkingLevel && Intrinsics.areEqual((Object) this.temperature, (Object) modelOverrides.temperature) && Intrinsics.areEqual((Object) this.topP, (Object) modelOverrides.topP) && Intrinsics.areEqual(this.customHeaders, modelOverrides.customHeaders) && Intrinsics.areEqual(this.extraBodyParams, modelOverrides.extraBodyParams);
    }

    public int hashCode() {
        return ((((((((((((((((((((this.displayName == null ? 0 : this.displayName.hashCode()) * 31) + (this.maxOutputTokens == null ? 0 : this.maxOutputTokens.hashCode())) * 31) + (this.contextWindow == null ? 0 : this.contextWindow.hashCode())) * 31) + (this.supportsReasoning == null ? 0 : this.supportsReasoning.hashCode())) * 31) + (this.inputModalities == null ? 0 : this.inputModalities.hashCode())) * 31) + (this.outputModalities == null ? 0 : this.outputModalities.hashCode())) * 31) + (this.maxThinkingLevel == null ? 0 : this.maxThinkingLevel.hashCode())) * 31) + (this.temperature == null ? 0 : this.temperature.hashCode())) * 31) + (this.topP == null ? 0 : this.topP.hashCode())) * 31) + (this.customHeaders == null ? 0 : this.customHeaders.hashCode())) * 31) + (this.extraBodyParams != null ? this.extraBodyParams.hashCode() : 0);
    }

    public String toString() {
        return "ModelOverrides(displayName=" + this.displayName + ", maxOutputTokens=" + this.maxOutputTokens + ", contextWindow=" + this.contextWindow + ", supportsReasoning=" + this.supportsReasoning + ", inputModalities=" + this.inputModalities + ", outputModalities=" + this.outputModalities + ", maxThinkingLevel=" + this.maxThinkingLevel + ", temperature=" + this.temperature + ", topP=" + this.topP + ", customHeaders=" + this.customHeaders + ", extraBodyParams=" + this.extraBodyParams + ")";
    }

    /* JADX INFO: compiled from: ProviderConfig.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/model/ModelOverrides$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/model/ModelOverrides;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ModelOverrides> serializer() {
            return ModelOverrides$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ModelOverrides(int seen0, String displayName, Integer maxOutputTokens, Integer contextWindow, Boolean supportsReasoning, List inputModalities, List outputModalities, ThinkingLevel maxThinkingLevel, Double temperature, Double topP, Map customHeaders, JsonObject extraBodyParams, SerializationConstructorMarker serializationConstructorMarker) {
        if ((seen0 & 1) == 0) {
            this.displayName = null;
        } else {
            this.displayName = displayName;
        }
        if ((seen0 & 2) == 0) {
            this.maxOutputTokens = null;
        } else {
            this.maxOutputTokens = maxOutputTokens;
        }
        if ((seen0 & 4) == 0) {
            this.contextWindow = null;
        } else {
            this.contextWindow = contextWindow;
        }
        if ((seen0 & 8) == 0) {
            this.supportsReasoning = null;
        } else {
            this.supportsReasoning = supportsReasoning;
        }
        if ((seen0 & 16) == 0) {
            this.inputModalities = null;
        } else {
            this.inputModalities = inputModalities;
        }
        if ((seen0 & 32) == 0) {
            this.outputModalities = null;
        } else {
            this.outputModalities = outputModalities;
        }
        if ((seen0 & 64) == 0) {
            this.maxThinkingLevel = null;
        } else {
            this.maxThinkingLevel = maxThinkingLevel;
        }
        if ((seen0 & 128) == 0) {
            this.temperature = null;
        } else {
            this.temperature = temperature;
        }
        if ((seen0 & 256) == 0) {
            this.topP = null;
        } else {
            this.topP = topP;
        }
        if ((seen0 & 512) == 0) {
            this.customHeaders = null;
        } else {
            this.customHeaders = customHeaders;
        }
        if ((seen0 & 1024) == 0) {
            this.extraBodyParams = null;
        } else {
            this.extraBodyParams = extraBodyParams;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(ModelOverrides self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.displayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.displayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.maxOutputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.maxOutputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.contextWindow != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.contextWindow);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.supportsReasoning != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, BooleanSerializer.INSTANCE, self.supportsReasoning);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.inputModalities != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, kSerializerArr[4], self.inputModalities);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.outputModalities != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, kSerializerArr[5], self.outputModalities);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.maxThinkingLevel != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, ThinkingLevelSerializer.INSTANCE, self.maxThinkingLevel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.temperature != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, DoubleSerializer.INSTANCE, self.temperature);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.topP != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, DoubleSerializer.INSTANCE, self.topP);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.customHeaders != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, kSerializerArr[9], self.customHeaders);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.extraBodyParams != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, JsonObjectSerializer.INSTANCE, self.extraBodyParams);
        }
    }

    public ModelOverrides(String displayName, Integer maxOutputTokens, Integer contextWindow, Boolean supportsReasoning, List<String> list, List<String> list2, ThinkingLevel maxThinkingLevel, Double temperature, Double topP, Map<String, String> map, JsonObject extraBodyParams) {
        this.displayName = displayName;
        this.maxOutputTokens = maxOutputTokens;
        this.contextWindow = contextWindow;
        this.supportsReasoning = supportsReasoning;
        this.inputModalities = list;
        this.outputModalities = list2;
        this.maxThinkingLevel = maxThinkingLevel;
        this.temperature = temperature;
        this.topP = topP;
        this.customHeaders = map;
        this.extraBodyParams = extraBodyParams;
    }

    public /* synthetic */ ModelOverrides(String str, Integer num, Integer num2, Boolean bool, List list, List list2, ThinkingLevel thinkingLevel, Double d, Double d2, Map map, JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : thinkingLevel, (i & 128) != 0 ? null : d, (i & 256) != 0 ? null : d2, (i & 512) != 0 ? null : map, (i & 1024) == 0 ? jsonObject : null);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    public final Integer getContextWindow() {
        return this.contextWindow;
    }

    public final Boolean getSupportsReasoning() {
        return this.supportsReasoning;
    }

    public final List<String> getInputModalities() {
        return this.inputModalities;
    }

    public final List<String> getOutputModalities() {
        return this.outputModalities;
    }

    public final ThinkingLevel getMaxThinkingLevel() {
        return this.maxThinkingLevel;
    }

    public final Double getTemperature() {
        return this.temperature;
    }

    public final Double getTopP() {
        return this.topP;
    }

    public final Map<String, String> getCustomHeaders() {
        return this.customHeaders;
    }

    public final JsonObject getExtraBodyParams() {
        return this.extraBodyParams;
    }

    public final boolean isEmpty() {
        return this.displayName == null && this.maxOutputTokens == null && this.contextWindow == null && this.supportsReasoning == null && this.inputModalities == null && this.outputModalities == null && this.maxThinkingLevel == null && this.temperature == null && this.topP == null && this.customHeaders == null && this.extraBodyParams == null;
    }
}

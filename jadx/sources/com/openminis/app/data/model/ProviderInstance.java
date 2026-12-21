package com.openminis.app.data.model;

import com.openminis.app.backup.Iso8601MillisSerializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ProviderConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 a2\u00020\u0001:\u0002`aB\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016B\u0093\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\n\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0015\u0010\u001bJ\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0006HÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\nHÆ\u0003J\t\u0010K\u001a\u00020\fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010M\u001a\u00020\nHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010O\u001a\u00020\nHÆ\u0003J\t\u0010P\u001a\u00020\u0012HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010R\u001a\u00020\nHÆ\u0003J\u0091\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\nHÆ\u0001J\u0013\u0010T\u001a\u00020\n2\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020\u0018HÖ\u0001J\t\u0010W\u001a\u00020\u0003HÖ\u0001J%\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00002\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^H\u0001¢\u0006\u0002\b_R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001d\"\u0004\b\u001f\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010 R\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010%\"\u0004\b/\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010 R\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00105\"\u0004\b9\u00107R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010%\"\u0004\b;\u0010'R\u0013\u0010<\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b=\u0010\u001dR\u0011\u0010>\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b?\u0010%R\u0011\u0010@\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bA\u0010%R\u0011\u0010B\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bC\u0010%R\u0011\u0010D\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bE\u0010%¨\u0006b"}, d2 = {"Lcom/openminis/app/data/model/ProviderInstance;", "", "id", "", "label", "providerType", "Lcom/openminis/app/data/model/ProviderType;", "credentialType", "Lcom/openminis/app/data/model/ProviderCredential;", "isEnabled", "", "createdAt", "", "customBaseURL", "appendV1Suffix", "customUserAgent", "useResponsesAPI", "imageEndpointMode", "Lcom/openminis/app/data/model/ImageEndpointMode;", "imageEndpointResolved", "azureMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ProviderType;Lcom/openminis/app/data/model/ProviderCredential;ZJLjava/lang/String;ZLjava/lang/String;ZLcom/openminis/app/data/model/ImageEndpointMode;Lcom/openminis/app/data/model/ImageEndpointMode;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ProviderType;Lcom/openminis/app/data/model/ProviderCredential;ZJLjava/lang/String;ZLjava/lang/String;ZLcom/openminis/app/data/model/ImageEndpointMode;Lcom/openminis/app/data/model/ImageEndpointMode;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "setLabel", "(Ljava/lang/String;)V", "getProviderType", "()Lcom/openminis/app/data/model/ProviderType;", "getCredentialType", "()Lcom/openminis/app/data/model/ProviderCredential;", "()Z", "setEnabled", "(Z)V", "getCreatedAt$annotations", "()V", "getCreatedAt", "()J", "getCustomBaseURL", "setCustomBaseURL", "getAppendV1Suffix", "setAppendV1Suffix", "getCustomUserAgent", "setCustomUserAgent", "getUseResponsesAPI", "setUseResponsesAPI", "getImageEndpointMode", "()Lcom/openminis/app/data/model/ImageEndpointMode;", "setImageEndpointMode", "(Lcom/openminis/app/data/model/ImageEndpointMode;)V", "getImageEndpointResolved", "setImageEndpointResolved", "getAzureMode", "setAzureMode", "effectiveBaseURL", "getEffectiveBaseURL", "allowsEmptyAPIKey", "getAllowsEmptyAPIKey", "supportsImageEndpointSetting", "getSupportsImageEndpointSetting", "supportsAzureMode", "getSupportsAzureMode", "supportsCustomThinkingRules", "getSupportsCustomThinkingRules", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ProviderInstance {
    private boolean appendV1Suffix;
    private boolean azureMode;
    private final long createdAt;
    private final ProviderCredential credentialType;
    private String customBaseURL;
    private String customUserAgent;
    private final String id;
    private ImageEndpointMode imageEndpointMode;
    private ImageEndpointMode imageEndpointResolved;
    private boolean isEnabled;
    private String label;
    private final ProviderType providerType;
    private boolean useResponsesAPI;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, ProviderType.INSTANCE.serializer(), ProviderCredential.INSTANCE.serializer(), null, null, null, null, null, null, ImageEndpointMode.INSTANCE.serializer(), ImageEndpointMode.INSTANCE.serializer(), null};

    /* JADX INFO: compiled from: ProviderConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.anthropic.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Serializable(with = Iso8601MillisSerializer.class)
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getUseResponsesAPI() {
        return this.useResponsesAPI;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ImageEndpointMode getImageEndpointMode() {
        return this.imageEndpointMode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ImageEndpointMode getImageEndpointResolved() {
        return this.imageEndpointResolved;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getAzureMode() {
        return this.azureMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProviderType getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProviderCredential getCredentialType() {
        return this.credentialType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCustomBaseURL() {
        return this.customBaseURL;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAppendV1Suffix() {
        return this.appendV1Suffix;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCustomUserAgent() {
        return this.customUserAgent;
    }

    public final ProviderInstance copy(String id, String label, ProviderType providerType, ProviderCredential credentialType, boolean isEnabled, long createdAt, String customBaseURL, boolean appendV1Suffix, String customUserAgent, boolean useResponsesAPI, ImageEndpointMode imageEndpointMode, ImageEndpointMode imageEndpointResolved, boolean azureMode) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(credentialType, "credentialType");
        Intrinsics.checkNotNullParameter(imageEndpointMode, "imageEndpointMode");
        return new ProviderInstance(id, label, providerType, credentialType, isEnabled, createdAt, customBaseURL, appendV1Suffix, customUserAgent, useResponsesAPI, imageEndpointMode, imageEndpointResolved, azureMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderInstance)) {
            return false;
        }
        ProviderInstance providerInstance = (ProviderInstance) other;
        return Intrinsics.areEqual(this.id, providerInstance.id) && Intrinsics.areEqual(this.label, providerInstance.label) && this.providerType == providerInstance.providerType && this.credentialType == providerInstance.credentialType && this.isEnabled == providerInstance.isEnabled && this.createdAt == providerInstance.createdAt && Intrinsics.areEqual(this.customBaseURL, providerInstance.customBaseURL) && this.appendV1Suffix == providerInstance.appendV1Suffix && Intrinsics.areEqual(this.customUserAgent, providerInstance.customUserAgent) && this.useResponsesAPI == providerInstance.useResponsesAPI && this.imageEndpointMode == providerInstance.imageEndpointMode && this.imageEndpointResolved == providerInstance.imageEndpointResolved && this.azureMode == providerInstance.azureMode;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.providerType.hashCode()) * 31) + this.credentialType.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.customBaseURL == null ? 0 : this.customBaseURL.hashCode())) * 31) + Boolean.hashCode(this.appendV1Suffix)) * 31) + (this.customUserAgent == null ? 0 : this.customUserAgent.hashCode())) * 31) + Boolean.hashCode(this.useResponsesAPI)) * 31) + this.imageEndpointMode.hashCode()) * 31) + (this.imageEndpointResolved != null ? this.imageEndpointResolved.hashCode() : 0)) * 31) + Boolean.hashCode(this.azureMode);
    }

    public String toString() {
        return "ProviderInstance(id=" + this.id + ", label=" + this.label + ", providerType=" + this.providerType + ", credentialType=" + this.credentialType + ", isEnabled=" + this.isEnabled + ", createdAt=" + this.createdAt + ", customBaseURL=" + this.customBaseURL + ", appendV1Suffix=" + this.appendV1Suffix + ", customUserAgent=" + this.customUserAgent + ", useResponsesAPI=" + this.useResponsesAPI + ", imageEndpointMode=" + this.imageEndpointMode + ", imageEndpointResolved=" + this.imageEndpointResolved + ", azureMode=" + this.azureMode + ")";
    }

    /* JADX INFO: compiled from: ProviderConfig.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/model/ProviderInstance$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/model/ProviderInstance;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ProviderInstance> serializer() {
            return ProviderInstance$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ProviderInstance(int seen0, String id, String label, ProviderType providerType, ProviderCredential credentialType, boolean isEnabled, long createdAt, String customBaseURL, boolean appendV1Suffix, String customUserAgent, boolean useResponsesAPI, ImageEndpointMode imageEndpointMode, ImageEndpointMode imageEndpointResolved, boolean azureMode, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (seen0 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 15, ProviderInstance$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.label = label;
        this.providerType = providerType;
        this.credentialType = credentialType;
        if ((seen0 & 16) == 0) {
            this.isEnabled = true;
        } else {
            this.isEnabled = isEnabled;
        }
        if ((seen0 & 32) == 0) {
            this.createdAt = System.currentTimeMillis();
        } else {
            this.createdAt = createdAt;
        }
        if ((seen0 & 64) == 0) {
            this.customBaseURL = null;
        } else {
            this.customBaseURL = customBaseURL;
        }
        if ((seen0 & 128) == 0) {
            this.appendV1Suffix = true;
        } else {
            this.appendV1Suffix = appendV1Suffix;
        }
        if ((seen0 & 256) == 0) {
            this.customUserAgent = null;
        } else {
            this.customUserAgent = customUserAgent;
        }
        if ((seen0 & 512) == 0) {
            this.useResponsesAPI = false;
        } else {
            this.useResponsesAPI = useResponsesAPI;
        }
        if ((seen0 & 1024) == 0) {
            this.imageEndpointMode = ImageEndpointMode.auto;
        } else {
            this.imageEndpointMode = imageEndpointMode;
        }
        if ((seen0 & 2048) == 0) {
            this.imageEndpointResolved = null;
        } else {
            this.imageEndpointResolved = imageEndpointResolved;
        }
        if ((seen0 & 4096) == 0) {
            this.azureMode = false;
        } else {
            this.azureMode = azureMode;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(ProviderInstance self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.label);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.providerType);
        output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.credentialType);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !self.isEnabled) {
            output.encodeBooleanElement(serialDesc, 4, self.isEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.createdAt != System.currentTimeMillis()) {
            output.encodeSerializableElement(serialDesc, 5, Iso8601MillisSerializer.INSTANCE, Long.valueOf(self.createdAt));
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.customBaseURL != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.customBaseURL);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !self.appendV1Suffix) {
            output.encodeBooleanElement(serialDesc, 7, self.appendV1Suffix);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.customUserAgent != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.customUserAgent);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.useResponsesAPI) {
            output.encodeBooleanElement(serialDesc, 9, self.useResponsesAPI);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.imageEndpointMode != ImageEndpointMode.auto) {
            output.encodeSerializableElement(serialDesc, 10, kSerializerArr[10], self.imageEndpointMode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.imageEndpointResolved != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, kSerializerArr[11], self.imageEndpointResolved);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.azureMode) {
            output.encodeBooleanElement(serialDesc, 12, self.azureMode);
        }
    }

    public ProviderInstance(String id, String label, ProviderType providerType, ProviderCredential credentialType, boolean isEnabled, long createdAt, String customBaseURL, boolean appendV1Suffix, String customUserAgent, boolean useResponsesAPI, ImageEndpointMode imageEndpointMode, ImageEndpointMode imageEndpointResolved, boolean azureMode) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(credentialType, "credentialType");
        Intrinsics.checkNotNullParameter(imageEndpointMode, "imageEndpointMode");
        this.id = id;
        this.label = label;
        this.providerType = providerType;
        this.credentialType = credentialType;
        this.isEnabled = isEnabled;
        this.createdAt = createdAt;
        this.customBaseURL = customBaseURL;
        this.appendV1Suffix = appendV1Suffix;
        this.customUserAgent = customUserAgent;
        this.useResponsesAPI = useResponsesAPI;
        this.imageEndpointMode = imageEndpointMode;
        this.imageEndpointResolved = imageEndpointResolved;
        this.azureMode = azureMode;
    }

    public /* synthetic */ ProviderInstance(String str, String str2, ProviderType providerType, ProviderCredential providerCredential, boolean z, long j, String str3, boolean z2, String str4, boolean z3, ImageEndpointMode imageEndpointMode, ImageEndpointMode imageEndpointMode2, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, providerType, providerCredential, (i & 16) != 0 ? true : z, (i & 32) != 0 ? System.currentTimeMillis() : j, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? true : z2, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? false : z3, (i & 1024) != 0 ? ImageEndpointMode.auto : imageEndpointMode, (i & 2048) != 0 ? null : imageEndpointMode2, (i & 4096) != 0 ? false : z4);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.label = str;
    }

    public final ProviderType getProviderType() {
        return this.providerType;
    }

    public final ProviderCredential getCredentialType() {
        return this.credentialType;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getCustomBaseURL() {
        return this.customBaseURL;
    }

    public final void setCustomBaseURL(String str) {
        this.customBaseURL = str;
    }

    public final boolean getAppendV1Suffix() {
        return this.appendV1Suffix;
    }

    public final void setAppendV1Suffix(boolean z) {
        this.appendV1Suffix = z;
    }

    public final String getCustomUserAgent() {
        return this.customUserAgent;
    }

    public final void setCustomUserAgent(String str) {
        this.customUserAgent = str;
    }

    public final boolean getUseResponsesAPI() {
        return this.useResponsesAPI;
    }

    public final void setUseResponsesAPI(boolean z) {
        this.useResponsesAPI = z;
    }

    public final ImageEndpointMode getImageEndpointMode() {
        return this.imageEndpointMode;
    }

    public final void setImageEndpointMode(ImageEndpointMode imageEndpointMode) {
        Intrinsics.checkNotNullParameter(imageEndpointMode, "<set-?>");
        this.imageEndpointMode = imageEndpointMode;
    }

    public final ImageEndpointMode getImageEndpointResolved() {
        return this.imageEndpointResolved;
    }

    public final void setImageEndpointResolved(ImageEndpointMode imageEndpointMode) {
        this.imageEndpointResolved = imageEndpointMode;
    }

    public final boolean getAzureMode() {
        return this.azureMode;
    }

    public final void setAzureMode(boolean z) {
        this.azureMode = z;
    }

    public final String getEffectiveBaseURL() {
        String base;
        String str = this.customBaseURL;
        if (str == null || (base = StringsKt.trimEnd(str, IOUtils.DIR_SEPARATOR_UNIX)) == null) {
            return null;
        }
        return (!this.appendV1Suffix || StringsKt.endsWith$default(base, "/v1", false, 2, (Object) null)) ? base : base + "/v1";
    }

    public final boolean getAllowsEmptyAPIKey() {
        if (this.credentialType != ProviderCredential.apiKey) {
            return false;
        }
        String str = this.customBaseURL;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return this.providerType == ProviderType.openAI || this.providerType == ProviderType.anthropic;
    }

    public final boolean getSupportsImageEndpointSetting() {
        return this.providerType == ProviderType.openAI || this.providerType == ProviderType.openRouter || this.providerType == ProviderType.xAI;
    }

    public final boolean getSupportsAzureMode() {
        return this.providerType == ProviderType.openAI && this.credentialType == ProviderCredential.apiKey;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    public final boolean getSupportsCustomThinkingRules() {
        boolean codexOAuth;
        switch (WhenMappings.$EnumSwitchMapping$0[this.providerType.ordinal()]) {
            case 1:
            case 2:
                return false;
            default:
                if (this.credentialType != ProviderCredential.oauth) {
                    codexOAuth = false;
                } else {
                    String str = this.customBaseURL;
                    if (str == null || StringsKt.isBlank(str)) {
                        codexOAuth = true;
                    } else {
                        codexOAuth = false;
                    }
                }
                return (this.useResponsesAPI || codexOAuth) ? false : true;
        }
    }
}

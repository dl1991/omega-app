package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/model/ModelEndpoint;", "", "protocol", "Lcom/mibot/core/model/ModelProtocol;", "baseUrl", "", "reasoningField", "<init>", "(Lcom/mibot/core/model/ModelProtocol;Ljava/lang/String;Ljava/lang/String;)V", "getProtocol", "()Lcom/mibot/core/model/ModelProtocol;", "getBaseUrl", "()Ljava/lang/String;", "getReasoningField", "adapterBaseUrl", "getAdapterBaseUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelEndpoint {
    private final String baseUrl;
    private final ModelProtocol protocol;
    private final String reasoningField;

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModelProtocol.values().length];
            try {
                iArr[ModelProtocol.ChatCompletions.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ModelProtocol.Responses.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ModelProtocol.Messages.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ModelProtocol.GenerateContent.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ ModelEndpoint copy$default(ModelEndpoint modelEndpoint, ModelProtocol modelProtocol, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            modelProtocol = modelEndpoint.protocol;
        }
        if ((i & 2) != 0) {
            str = modelEndpoint.baseUrl;
        }
        if ((i & 4) != 0) {
            str2 = modelEndpoint.reasoningField;
        }
        return modelEndpoint.copy(modelProtocol, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModelProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReasoningField() {
        return this.reasoningField;
    }

    public final ModelEndpoint copy(ModelProtocol protocol, String baseUrl, String reasoningField) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return new ModelEndpoint(protocol, baseUrl, reasoningField);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelEndpoint)) {
            return false;
        }
        ModelEndpoint modelEndpoint = (ModelEndpoint) other;
        return this.protocol == modelEndpoint.protocol && Intrinsics.areEqual(this.baseUrl, modelEndpoint.baseUrl) && Intrinsics.areEqual(this.reasoningField, modelEndpoint.reasoningField);
    }

    public int hashCode() {
        return (((this.protocol.hashCode() * 31) + this.baseUrl.hashCode()) * 31) + (this.reasoningField == null ? 0 : this.reasoningField.hashCode());
    }

    public String toString() {
        return "ModelEndpoint(protocol=" + this.protocol + ", baseUrl=" + this.baseUrl + ", reasoningField=" + this.reasoningField + ")";
    }

    public ModelEndpoint(ModelProtocol protocol, String baseUrl, String reasoningField) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.protocol = protocol;
        this.baseUrl = baseUrl;
        this.reasoningField = reasoningField;
    }

    public /* synthetic */ ModelEndpoint(ModelProtocol modelProtocol, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(modelProtocol, str, (i & 4) != 0 ? null : str2);
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final ModelProtocol getProtocol() {
        return this.protocol;
    }

    public final String getReasoningField() {
        return this.reasoningField;
    }

    public final String getAdapterBaseUrl() {
        String url = StringsKt.trimEnd(StringsKt.trim((CharSequence) this.baseUrl).toString(), IOUtils.DIR_SEPARATOR_UNIX);
        switch (WhenMappings.$EnumSwitchMapping$0[this.protocol.ordinal()]) {
            case 1:
            case 2:
                return url;
            case 3:
                return StringsKt.removeSuffix(url, (CharSequence) "/v1");
            case 4:
                return StringsKt.removeSuffix(url, (CharSequence) "/v1beta");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

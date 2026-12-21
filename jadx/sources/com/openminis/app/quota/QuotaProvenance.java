package com.openminis.app.quota;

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

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J?\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\rHÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006."}, d2 = {"Lcom/openminis/app/quota/QuotaProvenance;", "", "source", "Lcom/openminis/app/quota/QuotaSource;", "confidence", "Lcom/openminis/app/quota/QuotaConfidence;", "adapterId", "", "endpoint", "relayHost", "<init>", "(Lcom/openminis/app/quota/QuotaSource;Lcom/openminis/app/quota/QuotaConfidence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaSource;Lcom/openminis/app/quota/QuotaConfidence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSource", "()Lcom/openminis/app/quota/QuotaSource;", "getConfidence", "()Lcom/openminis/app/quota/QuotaConfidence;", "getAdapterId", "()Ljava/lang/String;", "getEndpoint", "getRelayHost", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaProvenance {
    public static final int $stable = 0;
    private final String adapterId;
    private final QuotaConfidence confidence;
    private final String endpoint;
    private final String relayHost;
    private final QuotaSource source;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {QuotaSource.INSTANCE.serializer(), QuotaConfidence.INSTANCE.serializer(), null, null, null};

    public static /* synthetic */ QuotaProvenance copy$default(QuotaProvenance quotaProvenance, QuotaSource quotaSource, QuotaConfidence quotaConfidence, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            quotaSource = quotaProvenance.source;
        }
        if ((i & 2) != 0) {
            quotaConfidence = quotaProvenance.confidence;
        }
        QuotaConfidence quotaConfidence2 = quotaConfidence;
        if ((i & 4) != 0) {
            str = quotaProvenance.adapterId;
        }
        String str4 = str;
        if ((i & 8) != 0) {
            str2 = quotaProvenance.endpoint;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = quotaProvenance.relayHost;
        }
        return quotaProvenance.copy(quotaSource, quotaConfidence2, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuotaConfidence getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdapterId() {
        return this.adapterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRelayHost() {
        return this.relayHost;
    }

    public final QuotaProvenance copy(QuotaSource source, QuotaConfidence confidence, String adapterId, String endpoint, String relayHost) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(confidence, "confidence");
        Intrinsics.checkNotNullParameter(adapterId, "adapterId");
        return new QuotaProvenance(source, confidence, adapterId, endpoint, relayHost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaProvenance)) {
            return false;
        }
        QuotaProvenance quotaProvenance = (QuotaProvenance) other;
        return this.source == quotaProvenance.source && this.confidence == quotaProvenance.confidence && Intrinsics.areEqual(this.adapterId, quotaProvenance.adapterId) && Intrinsics.areEqual(this.endpoint, quotaProvenance.endpoint) && Intrinsics.areEqual(this.relayHost, quotaProvenance.relayHost);
    }

    public int hashCode() {
        return (((((((this.source.hashCode() * 31) + this.confidence.hashCode()) * 31) + this.adapterId.hashCode()) * 31) + (this.endpoint == null ? 0 : this.endpoint.hashCode())) * 31) + (this.relayHost != null ? this.relayHost.hashCode() : 0);
    }

    public String toString() {
        return "QuotaProvenance(source=" + this.source + ", confidence=" + this.confidence + ", adapterId=" + this.adapterId + ", endpoint=" + this.endpoint + ", relayHost=" + this.relayHost + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaProvenance$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaProvenance;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaProvenance> serializer() {
            return QuotaProvenance$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaProvenance(int seen0, QuotaSource source, QuotaConfidence confidence, String adapterId, String endpoint, String relayHost, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, QuotaProvenance$$serializer.INSTANCE.getDescriptor());
        }
        this.source = source;
        this.confidence = confidence;
        this.adapterId = adapterId;
        if ((seen0 & 8) == 0) {
            this.endpoint = null;
        } else {
            this.endpoint = endpoint;
        }
        if ((seen0 & 16) == 0) {
            this.relayHost = null;
        } else {
            this.relayHost = relayHost;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaProvenance self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, kSerializerArr[0], self.source);
        output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.confidence);
        output.encodeStringElement(serialDesc, 2, self.adapterId);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.endpoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.endpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.relayHost != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.relayHost);
        }
    }

    public QuotaProvenance(QuotaSource source, QuotaConfidence confidence, String adapterId, String endpoint, String relayHost) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(confidence, "confidence");
        Intrinsics.checkNotNullParameter(adapterId, "adapterId");
        this.source = source;
        this.confidence = confidence;
        this.adapterId = adapterId;
        this.endpoint = endpoint;
        this.relayHost = relayHost;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuotaProvenance(QuotaSource quotaSource, QuotaConfidence quotaConfidence, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        if ((i & 8) == 0) {
            str4 = str2;
        } else {
            str4 = null;
        }
        if ((i & 16) == 0) {
            str5 = str3;
        } else {
            str5 = null;
        }
        this(quotaSource, quotaConfidence, str, str4, str5);
    }

    public final QuotaSource getSource() {
        return this.source;
    }

    public final QuotaConfidence getConfidence() {
        return this.confidence;
    }

    public final String getAdapterId() {
        return this.adapterId;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getRelayHost() {
        return this.relayHost;
    }
}

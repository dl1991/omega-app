package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u000389:BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010B_\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003JU\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0012HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001J%\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0001¢\u0006\u0002\b7R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019¨\u0006;"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityRecord;", "", "key", "Lcom/openminis/app/quota/QuotaCapabilityKey;", "adapterId", "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/QuotaCapabilityRecord$Status;", "source", "Lcom/openminis/app/quota/QuotaSource;", "confidence", "Lcom/openminis/app/quota/QuotaConfidence;", "probedAt", "", "detail", "<init>", "(Lcom/openminis/app/quota/QuotaCapabilityKey;Ljava/lang/String;Lcom/openminis/app/quota/QuotaCapabilityRecord$Status;Lcom/openminis/app/quota/QuotaSource;Lcom/openminis/app/quota/QuotaConfidence;JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaCapabilityKey;Ljava/lang/String;Lcom/openminis/app/quota/QuotaCapabilityRecord$Status;Lcom/openminis/app/quota/QuotaSource;Lcom/openminis/app/quota/QuotaConfidence;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKey", "()Lcom/openminis/app/quota/QuotaCapabilityKey;", "getAdapterId", "()Ljava/lang/String;", "getStatus", "()Lcom/openminis/app/quota/QuotaCapabilityRecord$Status;", "getSource", "()Lcom/openminis/app/quota/QuotaSource;", "getConfidence", "()Lcom/openminis/app/quota/QuotaConfidence;", "getProbedAt", "()J", "getDetail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Status", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaCapabilityRecord {
    public static final int $stable = 0;
    private final String adapterId;
    private final QuotaConfidence confidence;
    private final String detail;
    private final QuotaCapabilityKey key;
    private final long probedAt;
    private final QuotaSource source;
    private final Status status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, Status.INSTANCE.serializer(), QuotaSource.INSTANCE.serializer(), QuotaConfidence.INSTANCE.serializer(), null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaCapabilityKey getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdapterId() {
        return this.adapterId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final QuotaSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuotaConfidence getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getProbedAt() {
        return this.probedAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final QuotaCapabilityRecord copy(QuotaCapabilityKey key, String adapterId, Status status, QuotaSource source, QuotaConfidence confidence, long probedAt, String detail) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(adapterId, "adapterId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new QuotaCapabilityRecord(key, adapterId, status, source, confidence, probedAt, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaCapabilityRecord)) {
            return false;
        }
        QuotaCapabilityRecord quotaCapabilityRecord = (QuotaCapabilityRecord) other;
        return Intrinsics.areEqual(this.key, quotaCapabilityRecord.key) && Intrinsics.areEqual(this.adapterId, quotaCapabilityRecord.adapterId) && this.status == quotaCapabilityRecord.status && this.source == quotaCapabilityRecord.source && this.confidence == quotaCapabilityRecord.confidence && this.probedAt == quotaCapabilityRecord.probedAt && Intrinsics.areEqual(this.detail, quotaCapabilityRecord.detail);
    }

    public int hashCode() {
        return (((((((((((this.key.hashCode() * 31) + this.adapterId.hashCode()) * 31) + this.status.hashCode()) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + (this.confidence == null ? 0 : this.confidence.hashCode())) * 31) + Long.hashCode(this.probedAt)) * 31) + (this.detail != null ? this.detail.hashCode() : 0);
    }

    public String toString() {
        return "QuotaCapabilityRecord(key=" + this.key + ", adapterId=" + this.adapterId + ", status=" + this.status + ", source=" + this.source + ", confidence=" + this.confidence + ", probedAt=" + this.probedAt + ", detail=" + this.detail + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaCapabilityRecord;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaCapabilityRecord> serializer() {
            return QuotaCapabilityRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaCapabilityRecord(int seen0, QuotaCapabilityKey key, String adapterId, Status status, QuotaSource source, QuotaConfidence confidence, long probedAt, String detail, SerializationConstructorMarker serializationConstructorMarker) {
        if (39 != (seen0 & 39)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 39, QuotaCapabilityRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.key = key;
        this.adapterId = adapterId;
        this.status = status;
        if ((seen0 & 8) == 0) {
            this.source = null;
        } else {
            this.source = source;
        }
        if ((seen0 & 16) == 0) {
            this.confidence = null;
        } else {
            this.confidence = confidence;
        }
        this.probedAt = probedAt;
        if ((seen0 & 64) == 0) {
            this.detail = null;
        } else {
            this.detail = detail;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaCapabilityRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, QuotaCapabilityKey$$serializer.INSTANCE, self.key);
        output.encodeStringElement(serialDesc, 1, self.adapterId);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.status);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.source != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, kSerializerArr[3], self.source);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.confidence != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, kSerializerArr[4], self.confidence);
        }
        output.encodeLongElement(serialDesc, 5, self.probedAt);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.detail != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.detail);
        }
    }

    public QuotaCapabilityRecord(QuotaCapabilityKey key, String adapterId, Status status, QuotaSource source, QuotaConfidence confidence, long probedAt, String detail) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(adapterId, "adapterId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.key = key;
        this.adapterId = adapterId;
        this.status = status;
        this.source = source;
        this.confidence = confidence;
        this.probedAt = probedAt;
        this.detail = detail;
    }

    public /* synthetic */ QuotaCapabilityRecord(QuotaCapabilityKey quotaCapabilityKey, String str, Status status, QuotaSource quotaSource, QuotaConfidence quotaConfidence, long j, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(quotaCapabilityKey, str, status, (i & 8) != 0 ? null : quotaSource, (i & 16) != 0 ? null : quotaConfidence, j, (i & 64) != 0 ? null : str2);
    }

    public final QuotaCapabilityKey getKey() {
        return this.key;
    }

    public final String getAdapterId() {
        return this.adapterId;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final QuotaSource getSource() {
        return this.source;
    }

    public final QuotaConfidence getConfidence() {
        return this.confidence;
    }

    public final long getProbedAt() {
        return this.probedAt;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityRecord$Status;", "", "<init>", "(Ljava/lang/String;I)V", "supported", "unsupported", "failed", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Status {
        supported,
        unsupported,
        failed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaCapabilityRecord$Status$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaCapabilityRecord.Status._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityRecord$Status$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaCapabilityRecord$Status;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Status.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Status> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaCapabilityRecord.Status", values());
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public final String getDetail() {
        return this.detail;
    }
}

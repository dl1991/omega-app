package com.openminis.app.quota;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eBQ\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JA\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0010HÖ\u0001J\t\u0010(\u001a\u00020\u0007HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lcom/openminis/app/quota/QuotaSnapshotSummary;", "", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "source", "Lcom/openminis/app/quota/QuotaSource;", "adapterId", "", "capturedAt", "", "poolKeys", "", "Lcom/openminis/app/quota/QuotaPoolKey;", "<init>", "(Lcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaSource;Ljava/lang/String;JLjava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaSource;Ljava/lang/String;JLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSubjectId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "getSource", "()Lcom/openminis/app/quota/QuotaSource;", "getAdapterId", "()Ljava/lang/String;", "getCapturedAt", "()J", "getPoolKeys", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaSnapshotSummary {
    private final String adapterId;
    private final long capturedAt;
    private final List<QuotaPoolKey> poolKeys;
    private final QuotaSource source;
    private final QuotaSubjectID subjectId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, QuotaSource.INSTANCE.serializer(), null, null, new ArrayListSerializer(QuotaPoolKeySerializer.INSTANCE)};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuotaSnapshotSummary copy$default(QuotaSnapshotSummary quotaSnapshotSummary, QuotaSubjectID quotaSubjectID, QuotaSource quotaSource, String str, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            quotaSubjectID = quotaSnapshotSummary.subjectId;
        }
        if ((i & 2) != 0) {
            quotaSource = quotaSnapshotSummary.source;
        }
        QuotaSource quotaSource2 = quotaSource;
        if ((i & 4) != 0) {
            str = quotaSnapshotSummary.adapterId;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            j = quotaSnapshotSummary.capturedAt;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            list = quotaSnapshotSummary.poolKeys;
        }
        return quotaSnapshotSummary.copy(quotaSubjectID, quotaSource2, str2, j2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuotaSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdapterId() {
        return this.adapterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCapturedAt() {
        return this.capturedAt;
    }

    public final List<QuotaPoolKey> component5() {
        return this.poolKeys;
    }

    public final QuotaSnapshotSummary copy(QuotaSubjectID subjectId, QuotaSource source, String adapterId, long capturedAt, List<QuotaPoolKey> poolKeys) {
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(adapterId, "adapterId");
        Intrinsics.checkNotNullParameter(poolKeys, "poolKeys");
        return new QuotaSnapshotSummary(subjectId, source, adapterId, capturedAt, poolKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaSnapshotSummary)) {
            return false;
        }
        QuotaSnapshotSummary quotaSnapshotSummary = (QuotaSnapshotSummary) other;
        return Intrinsics.areEqual(this.subjectId, quotaSnapshotSummary.subjectId) && this.source == quotaSnapshotSummary.source && Intrinsics.areEqual(this.adapterId, quotaSnapshotSummary.adapterId) && this.capturedAt == quotaSnapshotSummary.capturedAt && Intrinsics.areEqual(this.poolKeys, quotaSnapshotSummary.poolKeys);
    }

    public int hashCode() {
        return (((((((this.subjectId.hashCode() * 31) + this.source.hashCode()) * 31) + this.adapterId.hashCode()) * 31) + Long.hashCode(this.capturedAt)) * 31) + this.poolKeys.hashCode();
    }

    public String toString() {
        return "QuotaSnapshotSummary(subjectId=" + this.subjectId + ", source=" + this.source + ", adapterId=" + this.adapterId + ", capturedAt=" + this.capturedAt + ", poolKeys=" + this.poolKeys + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSnapshotSummary$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSnapshotSummary;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaSnapshotSummary> serializer() {
            return QuotaSnapshotSummary$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaSnapshotSummary(int seen0, QuotaSubjectID subjectId, QuotaSource source, String adapterId, long capturedAt, List poolKeys, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (seen0 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 31, QuotaSnapshotSummary$$serializer.INSTANCE.getDescriptor());
        }
        this.subjectId = subjectId;
        this.source = source;
        this.adapterId = adapterId;
        this.capturedAt = capturedAt;
        this.poolKeys = poolKeys;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaSnapshotSummary self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, QuotaSubjectID$$serializer.INSTANCE, self.subjectId);
        output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.source);
        output.encodeStringElement(serialDesc, 2, self.adapterId);
        output.encodeLongElement(serialDesc, 3, self.capturedAt);
        output.encodeSerializableElement(serialDesc, 4, kSerializerArr[4], self.poolKeys);
    }

    public QuotaSnapshotSummary(QuotaSubjectID subjectId, QuotaSource source, String adapterId, long capturedAt, List<QuotaPoolKey> poolKeys) {
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(adapterId, "adapterId");
        Intrinsics.checkNotNullParameter(poolKeys, "poolKeys");
        this.subjectId = subjectId;
        this.source = source;
        this.adapterId = adapterId;
        this.capturedAt = capturedAt;
        this.poolKeys = poolKeys;
    }

    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    public final QuotaSource getSource() {
        return this.source;
    }

    public final String getAdapterId() {
        return this.adapterId;
    }

    public final long getCapturedAt() {
        return this.capturedAt;
    }

    public final List<QuotaPoolKey> getPoolKeys() {
        return this.poolKeys;
    }
}

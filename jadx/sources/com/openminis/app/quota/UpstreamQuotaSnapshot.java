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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002ABB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013Bu\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010(Jp\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0015HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001J%\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0001¢\u0006\u0002\b@R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(¨\u0006C"}, d2 = {"Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "provenance", "Lcom/openminis/app/quota/QuotaProvenance;", "capturedAt", "", "serverClockOffset", "plan", "Lcom/openminis/app/quota/QuotaPlan;", "pools", "", "Lcom/openminis/app/quota/QuotaPool;", "bindings", "Lcom/openminis/app/quota/QuotaPoolBinding;", "accountAvailable", "", "<init>", "(Lcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaProvenance;JLjava/lang/Long;Lcom/openminis/app/quota/QuotaPlan;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaProvenance;JLjava/lang/Long;Lcom/openminis/app/quota/QuotaPlan;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSubjectId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "getProvenance", "()Lcom/openminis/app/quota/QuotaProvenance;", "getCapturedAt", "()J", "getServerClockOffset", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPlan", "()Lcom/openminis/app/quota/QuotaPlan;", "getPools", "()Ljava/util/List;", "getBindings", "getAccountAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaProvenance;JLjava/lang/Long;Lcom/openminis/app/quota/QuotaPlan;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class UpstreamQuotaSnapshot {
    private final Boolean accountAvailable;
    private final List<QuotaPoolBinding> bindings;
    private final long capturedAt;
    private final QuotaPlan plan;
    private final List<QuotaPool> pools;
    private final QuotaProvenance provenance;
    private final Long serverClockOffset;
    private final QuotaSubjectID subjectId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, new ArrayListSerializer(QuotaPool$$serializer.INSTANCE), new ArrayListSerializer(QuotaPoolBinding$$serializer.INSTANCE), null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuotaProvenance getProvenance() {
        return this.provenance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCapturedAt() {
        return this.capturedAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getServerClockOffset() {
        return this.serverClockOffset;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuotaPlan getPlan() {
        return this.plan;
    }

    public final List<QuotaPool> component6() {
        return this.pools;
    }

    public final List<QuotaPoolBinding> component7() {
        return this.bindings;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getAccountAvailable() {
        return this.accountAvailable;
    }

    public final UpstreamQuotaSnapshot copy(QuotaSubjectID subjectId, QuotaProvenance provenance, long capturedAt, Long serverClockOffset, QuotaPlan plan, List<QuotaPool> pools, List<QuotaPoolBinding> bindings, Boolean accountAvailable) {
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        return new UpstreamQuotaSnapshot(subjectId, provenance, capturedAt, serverClockOffset, plan, pools, bindings, accountAvailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpstreamQuotaSnapshot)) {
            return false;
        }
        UpstreamQuotaSnapshot upstreamQuotaSnapshot = (UpstreamQuotaSnapshot) other;
        return Intrinsics.areEqual(this.subjectId, upstreamQuotaSnapshot.subjectId) && Intrinsics.areEqual(this.provenance, upstreamQuotaSnapshot.provenance) && this.capturedAt == upstreamQuotaSnapshot.capturedAt && Intrinsics.areEqual(this.serverClockOffset, upstreamQuotaSnapshot.serverClockOffset) && Intrinsics.areEqual(this.plan, upstreamQuotaSnapshot.plan) && Intrinsics.areEqual(this.pools, upstreamQuotaSnapshot.pools) && Intrinsics.areEqual(this.bindings, upstreamQuotaSnapshot.bindings) && Intrinsics.areEqual(this.accountAvailable, upstreamQuotaSnapshot.accountAvailable);
    }

    public int hashCode() {
        return (((((((((((((this.subjectId.hashCode() * 31) + this.provenance.hashCode()) * 31) + Long.hashCode(this.capturedAt)) * 31) + (this.serverClockOffset == null ? 0 : this.serverClockOffset.hashCode())) * 31) + (this.plan == null ? 0 : this.plan.hashCode())) * 31) + this.pools.hashCode()) * 31) + this.bindings.hashCode()) * 31) + (this.accountAvailable != null ? this.accountAvailable.hashCode() : 0);
    }

    public String toString() {
        return "UpstreamQuotaSnapshot(subjectId=" + this.subjectId + ", provenance=" + this.provenance + ", capturedAt=" + this.capturedAt + ", serverClockOffset=" + this.serverClockOffset + ", plan=" + this.plan + ", pools=" + this.pools + ", bindings=" + this.bindings + ", accountAvailable=" + this.accountAvailable + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/UpstreamQuotaSnapshot$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UpstreamQuotaSnapshot> serializer() {
            return UpstreamQuotaSnapshot$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UpstreamQuotaSnapshot(int seen0, QuotaSubjectID subjectId, QuotaProvenance provenance, long capturedAt, Long serverClockOffset, QuotaPlan plan, List pools, List bindings, Boolean accountAvailable, SerializationConstructorMarker serializationConstructorMarker) {
        if (103 != (seen0 & 103)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 103, UpstreamQuotaSnapshot$$serializer.INSTANCE.getDescriptor());
        }
        this.subjectId = subjectId;
        this.provenance = provenance;
        this.capturedAt = capturedAt;
        if ((seen0 & 8) == 0) {
            this.serverClockOffset = null;
        } else {
            this.serverClockOffset = serverClockOffset;
        }
        if ((seen0 & 16) == 0) {
            this.plan = null;
        } else {
            this.plan = plan;
        }
        this.pools = pools;
        this.bindings = bindings;
        if ((seen0 & 128) == 0) {
            this.accountAvailable = null;
        } else {
            this.accountAvailable = accountAvailable;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(UpstreamQuotaSnapshot self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, QuotaSubjectID$$serializer.INSTANCE, self.subjectId);
        output.encodeSerializableElement(serialDesc, 1, QuotaProvenance$$serializer.INSTANCE, self.provenance);
        output.encodeLongElement(serialDesc, 2, self.capturedAt);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.serverClockOffset != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.serverClockOffset);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.plan != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, QuotaPlan$$serializer.INSTANCE, self.plan);
        }
        output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.pools);
        output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.bindings);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.accountAvailable != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, BooleanSerializer.INSTANCE, self.accountAvailable);
        }
    }

    public UpstreamQuotaSnapshot(QuotaSubjectID subjectId, QuotaProvenance provenance, long capturedAt, Long serverClockOffset, QuotaPlan plan, List<QuotaPool> pools, List<QuotaPoolBinding> bindings, Boolean accountAvailable) {
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        this.subjectId = subjectId;
        this.provenance = provenance;
        this.capturedAt = capturedAt;
        this.serverClockOffset = serverClockOffset;
        this.plan = plan;
        this.pools = pools;
        this.bindings = bindings;
        this.accountAvailable = accountAvailable;
    }

    public /* synthetic */ UpstreamQuotaSnapshot(QuotaSubjectID quotaSubjectID, QuotaProvenance quotaProvenance, long j, Long l, QuotaPlan quotaPlan, List list, List list2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(quotaSubjectID, quotaProvenance, j, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : quotaPlan, list, list2, (i & 128) != 0 ? null : bool);
    }

    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    public final QuotaProvenance getProvenance() {
        return this.provenance;
    }

    public final long getCapturedAt() {
        return this.capturedAt;
    }

    public final Long getServerClockOffset() {
        return this.serverClockOffset;
    }

    public final QuotaPlan getPlan() {
        return this.plan;
    }

    public final List<QuotaPool> getPools() {
        return this.pools;
    }

    public final List<QuotaPoolBinding> getBindings() {
        return this.bindings;
    }

    public final Boolean getAccountAvailable() {
        return this.accountAvailable;
    }
}

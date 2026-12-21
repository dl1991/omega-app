package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010#\u001a\u00020\nHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J^\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0019\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0015¨\u00067"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshRecord;", "", "attemptedAt", "", "succeededAt", "error", "Lcom/openminis/app/quota/QuotaError;", "nextAllowedAt", "serverCooldownUntil", "consecutiveFailures", "", "lastForcedAt", "<init>", "(JLjava/lang/Long;Lcom/openminis/app/quota/QuotaError;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/Long;Lcom/openminis/app/quota/QuotaError;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAttemptedAt", "()J", "getSucceededAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getError", "()Lcom/openminis/app/quota/QuotaError;", "getNextAllowedAt", "getServerCooldownUntil", "getConsecutiveFailures", "()I", "getLastForcedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/Long;Lcom/openminis/app/quota/QuotaError;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;)Lcom/openminis/app/quota/QuotaRefreshRecord;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaRefreshRecord {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long attemptedAt;
    private final int consecutiveFailures;
    private final QuotaError error;
    private final Long lastForcedAt;
    private final Long nextAllowedAt;
    private final Long serverCooldownUntil;
    private final Long succeededAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAttemptedAt() {
        return this.attemptedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getSucceededAt() {
        return this.succeededAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuotaError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getNextAllowedAt() {
        return this.nextAllowedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getServerCooldownUntil() {
        return this.serverCooldownUntil;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getConsecutiveFailures() {
        return this.consecutiveFailures;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getLastForcedAt() {
        return this.lastForcedAt;
    }

    public final QuotaRefreshRecord copy(long attemptedAt, Long succeededAt, QuotaError error, Long nextAllowedAt, Long serverCooldownUntil, int consecutiveFailures, Long lastForcedAt) {
        return new QuotaRefreshRecord(attemptedAt, succeededAt, error, nextAllowedAt, serverCooldownUntil, consecutiveFailures, lastForcedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaRefreshRecord)) {
            return false;
        }
        QuotaRefreshRecord quotaRefreshRecord = (QuotaRefreshRecord) other;
        return this.attemptedAt == quotaRefreshRecord.attemptedAt && Intrinsics.areEqual(this.succeededAt, quotaRefreshRecord.succeededAt) && Intrinsics.areEqual(this.error, quotaRefreshRecord.error) && Intrinsics.areEqual(this.nextAllowedAt, quotaRefreshRecord.nextAllowedAt) && Intrinsics.areEqual(this.serverCooldownUntil, quotaRefreshRecord.serverCooldownUntil) && this.consecutiveFailures == quotaRefreshRecord.consecutiveFailures && Intrinsics.areEqual(this.lastForcedAt, quotaRefreshRecord.lastForcedAt);
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.attemptedAt) * 31) + (this.succeededAt == null ? 0 : this.succeededAt.hashCode())) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.nextAllowedAt == null ? 0 : this.nextAllowedAt.hashCode())) * 31) + (this.serverCooldownUntil == null ? 0 : this.serverCooldownUntil.hashCode())) * 31) + Integer.hashCode(this.consecutiveFailures)) * 31) + (this.lastForcedAt != null ? this.lastForcedAt.hashCode() : 0);
    }

    public String toString() {
        return "QuotaRefreshRecord(attemptedAt=" + this.attemptedAt + ", succeededAt=" + this.succeededAt + ", error=" + this.error + ", nextAllowedAt=" + this.nextAllowedAt + ", serverCooldownUntil=" + this.serverCooldownUntil + ", consecutiveFailures=" + this.consecutiveFailures + ", lastForcedAt=" + this.lastForcedAt + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaRefreshRecord;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaRefreshRecord> serializer() {
            return QuotaRefreshRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaRefreshRecord(int seen0, long attemptedAt, Long succeededAt, QuotaError error, Long nextAllowedAt, Long serverCooldownUntil, int consecutiveFailures, Long lastForcedAt, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (seen0 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaRefreshRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.attemptedAt = attemptedAt;
        if ((seen0 & 2) == 0) {
            this.succeededAt = null;
        } else {
            this.succeededAt = succeededAt;
        }
        if ((seen0 & 4) == 0) {
            this.error = null;
        } else {
            this.error = error;
        }
        if ((seen0 & 8) == 0) {
            this.nextAllowedAt = null;
        } else {
            this.nextAllowedAt = nextAllowedAt;
        }
        if ((seen0 & 16) == 0) {
            this.serverCooldownUntil = null;
        } else {
            this.serverCooldownUntil = serverCooldownUntil;
        }
        if ((seen0 & 32) == 0) {
            this.consecutiveFailures = 0;
        } else {
            this.consecutiveFailures = consecutiveFailures;
        }
        if ((seen0 & 64) == 0) {
            this.lastForcedAt = null;
        } else {
            this.lastForcedAt = lastForcedAt;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaRefreshRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.attemptedAt);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.succeededAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.succeededAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.error != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, QuotaError$$serializer.INSTANCE, self.error);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.nextAllowedAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.nextAllowedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.serverCooldownUntil != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.serverCooldownUntil);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.consecutiveFailures != 0) {
            output.encodeIntElement(serialDesc, 5, self.consecutiveFailures);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.lastForcedAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, LongSerializer.INSTANCE, self.lastForcedAt);
        }
    }

    public QuotaRefreshRecord(long attemptedAt, Long succeededAt, QuotaError error, Long nextAllowedAt, Long serverCooldownUntil, int consecutiveFailures, Long lastForcedAt) {
        this.attemptedAt = attemptedAt;
        this.succeededAt = succeededAt;
        this.error = error;
        this.nextAllowedAt = nextAllowedAt;
        this.serverCooldownUntil = serverCooldownUntil;
        this.consecutiveFailures = consecutiveFailures;
        this.lastForcedAt = lastForcedAt;
    }

    public /* synthetic */ QuotaRefreshRecord(long j, Long l, QuotaError quotaError, Long l2, Long l3, int i, Long l4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? null : l, (i2 & 4) != 0 ? null : quotaError, (i2 & 8) != 0 ? null : l2, (i2 & 16) != 0 ? null : l3, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : l4);
    }

    public final long getAttemptedAt() {
        return this.attemptedAt;
    }

    public final Long getSucceededAt() {
        return this.succeededAt;
    }

    public final QuotaError getError() {
        return this.error;
    }

    public final Long getNextAllowedAt() {
        return this.nextAllowedAt;
    }

    public final Long getServerCooldownUntil() {
        return this.serverCooldownUntil;
    }

    public final int getConsecutiveFailures() {
        return this.consecutiveFailures;
    }

    public final Long getLastForcedAt() {
        return this.lastForcedAt;
    }
}

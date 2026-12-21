package com.openminis.app.quota;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0004NOPQBu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aB\u008b\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0019\u0010\u001fJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010>\u001a\u00020\u0014HÆ\u0003J\t\u0010?\u001a\u00020\u0016HÆ\u0003J\t\u0010@\u001a\u00020\u0018HÆ\u0003J\u0083\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010B\u001a\u00020\u00142\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u001cHÖ\u0001J\t\u0010E\u001a\u00020\u000bHÖ\u0001J%\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0001¢\u0006\u0002\bMR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006R"}, d2 = {"Lcom/openminis/app/quota/QuotaPool;", "", "id", "Lcom/openminis/app/quota/QuotaPoolKey;", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "kind", "Lcom/openminis/app/quota/QuotaPool$Kind;", "unit", "Lcom/openminis/app/quota/QuotaUnit;", "vendorLabel", "", "amounts", "Lcom/openminis/app/quota/QuotaAmounts;", "windows", "", "Lcom/openminis/app/quota/QuotaWindow;", "verdict", "Lcom/openminis/app/quota/QuotaPool$Verdict;", "unlimited", "", "provenance", "Lcom/openminis/app/quota/QuotaProvenance;", "observedAt", "", "<init>", "(Lcom/openminis/app/quota/QuotaPoolKey;Lcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaPool$Kind;Lcom/openminis/app/quota/QuotaUnit;Ljava/lang/String;Lcom/openminis/app/quota/QuotaAmounts;Ljava/util/List;Lcom/openminis/app/quota/QuotaPool$Verdict;ZLcom/openminis/app/quota/QuotaProvenance;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaPoolKey;Lcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/quota/QuotaPool$Kind;Lcom/openminis/app/quota/QuotaUnit;Ljava/lang/String;Lcom/openminis/app/quota/QuotaAmounts;Ljava/util/List;Lcom/openminis/app/quota/QuotaPool$Verdict;ZLcom/openminis/app/quota/QuotaProvenance;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Lcom/openminis/app/quota/QuotaPoolKey;", "getSubjectId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "getKind", "()Lcom/openminis/app/quota/QuotaPool$Kind;", "getUnit", "()Lcom/openminis/app/quota/QuotaUnit;", "getVendorLabel", "()Ljava/lang/String;", "getAmounts", "()Lcom/openminis/app/quota/QuotaAmounts;", "getWindows", "()Ljava/util/List;", "getVerdict", "()Lcom/openminis/app/quota/QuotaPool$Verdict;", "getUnlimited", "()Z", "getProvenance", "()Lcom/openminis/app/quota/QuotaProvenance;", "getObservedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Kind", "Verdict", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaPool {
    private final QuotaAmounts amounts;
    private final QuotaPoolKey id;
    private final Kind kind;
    private final long observedAt;
    private final QuotaProvenance provenance;
    private final QuotaSubjectID subjectId;
    private final QuotaUnit unit;
    private final boolean unlimited;
    private final String vendorLabel;
    private final Verdict verdict;
    private final List<QuotaWindow> windows;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, Kind.INSTANCE.serializer(), QuotaUnit.INSTANCE.serializer(), null, null, new ArrayListSerializer(QuotaWindow$$serializer.INSTANCE), Verdict.INSTANCE.serializer(), null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaPoolKey getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final QuotaProvenance getProvenance() {
        return this.provenance;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getObservedAt() {
        return this.observedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final QuotaUnit getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVendorLabel() {
        return this.vendorLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final QuotaAmounts getAmounts() {
        return this.amounts;
    }

    public final List<QuotaWindow> component7() {
        return this.windows;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Verdict getVerdict() {
        return this.verdict;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getUnlimited() {
        return this.unlimited;
    }

    public final QuotaPool copy(QuotaPoolKey id, QuotaSubjectID subjectId, Kind kind, QuotaUnit unit, String vendorLabel, QuotaAmounts amounts, List<QuotaWindow> windows, Verdict verdict, boolean unlimited, QuotaProvenance provenance, long observedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(windows, "windows");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        return new QuotaPool(id, subjectId, kind, unit, vendorLabel, amounts, windows, verdict, unlimited, provenance, observedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaPool)) {
            return false;
        }
        QuotaPool quotaPool = (QuotaPool) other;
        return Intrinsics.areEqual(this.id, quotaPool.id) && Intrinsics.areEqual(this.subjectId, quotaPool.subjectId) && this.kind == quotaPool.kind && Intrinsics.areEqual(this.unit, quotaPool.unit) && Intrinsics.areEqual(this.vendorLabel, quotaPool.vendorLabel) && Intrinsics.areEqual(this.amounts, quotaPool.amounts) && Intrinsics.areEqual(this.windows, quotaPool.windows) && this.verdict == quotaPool.verdict && this.unlimited == quotaPool.unlimited && Intrinsics.areEqual(this.provenance, quotaPool.provenance) && this.observedAt == quotaPool.observedAt;
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.subjectId.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.unit.hashCode()) * 31) + (this.vendorLabel == null ? 0 : this.vendorLabel.hashCode())) * 31) + (this.amounts == null ? 0 : this.amounts.hashCode())) * 31) + this.windows.hashCode()) * 31) + (this.verdict != null ? this.verdict.hashCode() : 0)) * 31) + Boolean.hashCode(this.unlimited)) * 31) + this.provenance.hashCode()) * 31) + Long.hashCode(this.observedAt);
    }

    public String toString() {
        return "QuotaPool(id=" + this.id + ", subjectId=" + this.subjectId + ", kind=" + this.kind + ", unit=" + this.unit + ", vendorLabel=" + this.vendorLabel + ", amounts=" + this.amounts + ", windows=" + this.windows + ", verdict=" + this.verdict + ", unlimited=" + this.unlimited + ", provenance=" + this.provenance + ", observedAt=" + this.observedAt + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPool$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPool;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaPool> serializer() {
            return QuotaPool$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaPool(int seen0, QuotaPoolKey id, QuotaSubjectID subjectId, Kind kind, QuotaUnit unit, String vendorLabel, QuotaAmounts amounts, List windows, Verdict verdict, boolean unlimited, QuotaProvenance provenance, long observedAt, SerializationConstructorMarker serializationConstructorMarker) {
        if (1551 != (seen0 & 1551)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1551, QuotaPool$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.subjectId = subjectId;
        this.kind = kind;
        this.unit = unit;
        if ((seen0 & 16) == 0) {
            this.vendorLabel = null;
        } else {
            this.vendorLabel = vendorLabel;
        }
        if ((seen0 & 32) == 0) {
            this.amounts = null;
        } else {
            this.amounts = amounts;
        }
        if ((seen0 & 64) == 0) {
            this.windows = CollectionsKt.emptyList();
        } else {
            this.windows = windows;
        }
        if ((seen0 & 128) == 0) {
            this.verdict = null;
        } else {
            this.verdict = verdict;
        }
        if ((seen0 & 256) == 0) {
            this.unlimited = false;
        } else {
            this.unlimited = unlimited;
        }
        this.provenance = provenance;
        this.observedAt = observedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaPool self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, QuotaPoolKeySerializer.INSTANCE, self.id);
        output.encodeSerializableElement(serialDesc, 1, QuotaSubjectID$$serializer.INSTANCE, self.subjectId);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.kind);
        output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.unit);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.vendorLabel != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.vendorLabel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.amounts != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, QuotaAmounts$$serializer.INSTANCE, self.amounts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.windows, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.windows);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.verdict != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, kSerializerArr[7], self.verdict);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.unlimited) {
            output.encodeBooleanElement(serialDesc, 8, self.unlimited);
        }
        output.encodeSerializableElement(serialDesc, 9, QuotaProvenance$$serializer.INSTANCE, self.provenance);
        output.encodeLongElement(serialDesc, 10, self.observedAt);
    }

    public QuotaPool(QuotaPoolKey id, QuotaSubjectID subjectId, Kind kind, QuotaUnit unit, String vendorLabel, QuotaAmounts amounts, List<QuotaWindow> windows, Verdict verdict, boolean unlimited, QuotaProvenance provenance, long observedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(windows, "windows");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        this.id = id;
        this.subjectId = subjectId;
        this.kind = kind;
        this.unit = unit;
        this.vendorLabel = vendorLabel;
        this.amounts = amounts;
        this.windows = windows;
        this.verdict = verdict;
        this.unlimited = unlimited;
        this.provenance = provenance;
        this.observedAt = observedAt;
    }

    public /* synthetic */ QuotaPool(QuotaPoolKey quotaPoolKey, QuotaSubjectID quotaSubjectID, Kind kind, QuotaUnit quotaUnit, String str, QuotaAmounts quotaAmounts, List list, Verdict verdict, boolean z, QuotaProvenance quotaProvenance, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(quotaPoolKey, quotaSubjectID, kind, quotaUnit, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : quotaAmounts, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? null : verdict, (i & 256) != 0 ? false : z, quotaProvenance, j);
    }

    public final QuotaPoolKey getId() {
        return this.id;
    }

    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final QuotaUnit getUnit() {
        return this.unit;
    }

    public final String getVendorLabel() {
        return this.vendorLabel;
    }

    public final QuotaAmounts getAmounts() {
        return this.amounts;
    }

    public final List<QuotaWindow> getWindows() {
        return this.windows;
    }

    public final Verdict getVerdict() {
        return this.verdict;
    }

    public final boolean getUnlimited() {
        return this.unlimited;
    }

    public final QuotaProvenance getProvenance() {
        return this.provenance;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/openminis/app/quota/QuotaPool$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "prepaidBalance", "spendCap", "allowance", "usageWindow", "rateLimit", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Kind {
        prepaidBalance,
        spendCap,
        allowance,
        usageWindow,
        rateLimit;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaPool$Kind$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaPool.Kind._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPool$Kind$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPool$Kind;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Kind.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Kind> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaPool.Kind", values());
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public final long getObservedAt() {
        return this.observedAt;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/openminis/app/quota/QuotaPool$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "allowed", "warning", "rejected", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Verdict {
        allowed,
        warning,
        rejected;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaPool$Verdict$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaPool.Verdict._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaPool$Verdict$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaPool$Verdict;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Verdict.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Verdict> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaPool.Verdict", values());
        }

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }
}

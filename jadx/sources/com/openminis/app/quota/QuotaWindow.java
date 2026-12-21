package com.openminis.app.quota;

import java.math.BigDecimal;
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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0003GHIBo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014B{\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u0019J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0012HÆ\u0003J~\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0016HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J%\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\bFR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006J"}, d2 = {"Lcom/openminis/app/quota/QuotaWindow;", "", "id", "", "durationSeconds", "", "calendarPeriod", "Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;", "isRolling", "", "amounts", "Lcom/openminis/app/quota/QuotaAmounts;", "reportedUsedFraction", "Ljava/math/BigDecimal;", "reportedRemainingFraction", "resetsAt", "observedAt", "provenance", "Lcom/openminis/app/quota/QuotaProvenance;", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;ZLcom/openminis/app/quota/QuotaAmounts;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Long;JLcom/openminis/app/quota/QuotaProvenance;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Long;Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;ZLcom/openminis/app/quota/QuotaAmounts;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Long;JLcom/openminis/app/quota/QuotaProvenance;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getDurationSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCalendarPeriod", "()Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;", "()Z", "getAmounts", "()Lcom/openminis/app/quota/QuotaAmounts;", "getReportedUsedFraction$annotations", "()V", "getReportedUsedFraction", "()Ljava/math/BigDecimal;", "getReportedRemainingFraction$annotations", "getReportedRemainingFraction", "getResetsAt", "getObservedAt", "()J", "getProvenance", "()Lcom/openminis/app/quota/QuotaProvenance;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/Long;Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;ZLcom/openminis/app/quota/QuotaAmounts;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Long;JLcom/openminis/app/quota/QuotaProvenance;)Lcom/openminis/app/quota/QuotaWindow;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "CalendarPeriod", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaWindow {
    private final QuotaAmounts amounts;
    private final CalendarPeriod calendarPeriod;
    private final Long durationSeconds;
    private final String id;
    private final boolean isRolling;
    private final long observedAt;
    private final QuotaProvenance provenance;
    private final BigDecimal reportedRemainingFraction;
    private final BigDecimal reportedUsedFraction;
    private final Long resetsAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, CalendarPeriod.INSTANCE.serializer(), null, null, null, null, null, null, null};

    @Serializable(with = QuotaDecimalSerializer.class)
    public static /* synthetic */ void getReportedRemainingFraction$annotations() {
    }

    @Serializable(with = QuotaDecimalSerializer.class)
    public static /* synthetic */ void getReportedUsedFraction$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final QuotaProvenance getProvenance() {
        return this.provenance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CalendarPeriod getCalendarPeriod() {
        return this.calendarPeriod;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsRolling() {
        return this.isRolling;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuotaAmounts getAmounts() {
        return this.amounts;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BigDecimal getReportedUsedFraction() {
        return this.reportedUsedFraction;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BigDecimal getReportedRemainingFraction() {
        return this.reportedRemainingFraction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getResetsAt() {
        return this.resetsAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getObservedAt() {
        return this.observedAt;
    }

    public final QuotaWindow copy(String id, Long durationSeconds, CalendarPeriod calendarPeriod, boolean isRolling, QuotaAmounts amounts, BigDecimal reportedUsedFraction, BigDecimal reportedRemainingFraction, Long resetsAt, long observedAt, QuotaProvenance provenance) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        return new QuotaWindow(id, durationSeconds, calendarPeriod, isRolling, amounts, reportedUsedFraction, reportedRemainingFraction, resetsAt, observedAt, provenance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaWindow)) {
            return false;
        }
        QuotaWindow quotaWindow = (QuotaWindow) other;
        return Intrinsics.areEqual(this.id, quotaWindow.id) && Intrinsics.areEqual(this.durationSeconds, quotaWindow.durationSeconds) && this.calendarPeriod == quotaWindow.calendarPeriod && this.isRolling == quotaWindow.isRolling && Intrinsics.areEqual(this.amounts, quotaWindow.amounts) && Intrinsics.areEqual(this.reportedUsedFraction, quotaWindow.reportedUsedFraction) && Intrinsics.areEqual(this.reportedRemainingFraction, quotaWindow.reportedRemainingFraction) && Intrinsics.areEqual(this.resetsAt, quotaWindow.resetsAt) && this.observedAt == quotaWindow.observedAt && Intrinsics.areEqual(this.provenance, quotaWindow.provenance);
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + (this.durationSeconds == null ? 0 : this.durationSeconds.hashCode())) * 31) + (this.calendarPeriod == null ? 0 : this.calendarPeriod.hashCode())) * 31) + Boolean.hashCode(this.isRolling)) * 31) + (this.amounts == null ? 0 : this.amounts.hashCode())) * 31) + (this.reportedUsedFraction == null ? 0 : this.reportedUsedFraction.hashCode())) * 31) + (this.reportedRemainingFraction == null ? 0 : this.reportedRemainingFraction.hashCode())) * 31) + (this.resetsAt != null ? this.resetsAt.hashCode() : 0)) * 31) + Long.hashCode(this.observedAt)) * 31) + this.provenance.hashCode();
    }

    public String toString() {
        return "QuotaWindow(id=" + this.id + ", durationSeconds=" + this.durationSeconds + ", calendarPeriod=" + this.calendarPeriod + ", isRolling=" + this.isRolling + ", amounts=" + this.amounts + ", reportedUsedFraction=" + this.reportedUsedFraction + ", reportedRemainingFraction=" + this.reportedRemainingFraction + ", resetsAt=" + this.resetsAt + ", observedAt=" + this.observedAt + ", provenance=" + this.provenance + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaWindow$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaWindow;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaWindow> serializer() {
            return QuotaWindow$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaWindow(int seen0, String id, Long durationSeconds, CalendarPeriod calendarPeriod, boolean isRolling, QuotaAmounts amounts, BigDecimal reportedUsedFraction, BigDecimal reportedRemainingFraction, Long resetsAt, long observedAt, QuotaProvenance provenance, SerializationConstructorMarker serializationConstructorMarker) {
        if (777 != (seen0 & 777)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 777, QuotaWindow$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        if ((seen0 & 2) == 0) {
            this.durationSeconds = null;
        } else {
            this.durationSeconds = durationSeconds;
        }
        if ((seen0 & 4) == 0) {
            this.calendarPeriod = null;
        } else {
            this.calendarPeriod = calendarPeriod;
        }
        this.isRolling = isRolling;
        if ((seen0 & 16) == 0) {
            this.amounts = null;
        } else {
            this.amounts = amounts;
        }
        if ((seen0 & 32) == 0) {
            this.reportedUsedFraction = null;
        } else {
            this.reportedUsedFraction = reportedUsedFraction;
        }
        if ((seen0 & 64) == 0) {
            this.reportedRemainingFraction = null;
        } else {
            this.reportedRemainingFraction = reportedRemainingFraction;
        }
        if ((seen0 & 128) == 0) {
            this.resetsAt = null;
        } else {
            this.resetsAt = resetsAt;
        }
        this.observedAt = observedAt;
        this.provenance = provenance;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaWindow self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.durationSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.durationSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.calendarPeriod != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, kSerializerArr[2], self.calendarPeriod);
        }
        output.encodeBooleanElement(serialDesc, 3, self.isRolling);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.amounts != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, QuotaAmounts$$serializer.INSTANCE, self.amounts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.reportedUsedFraction != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, QuotaDecimalSerializer.INSTANCE, self.reportedUsedFraction);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.reportedRemainingFraction != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, QuotaDecimalSerializer.INSTANCE, self.reportedRemainingFraction);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.resetsAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, LongSerializer.INSTANCE, self.resetsAt);
        }
        output.encodeLongElement(serialDesc, 8, self.observedAt);
        output.encodeSerializableElement(serialDesc, 9, QuotaProvenance$$serializer.INSTANCE, self.provenance);
    }

    public QuotaWindow(String id, Long durationSeconds, CalendarPeriod calendarPeriod, boolean isRolling, QuotaAmounts amounts, BigDecimal reportedUsedFraction, BigDecimal reportedRemainingFraction, Long resetsAt, long observedAt, QuotaProvenance provenance) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        this.id = id;
        this.durationSeconds = durationSeconds;
        this.calendarPeriod = calendarPeriod;
        this.isRolling = isRolling;
        this.amounts = amounts;
        this.reportedUsedFraction = reportedUsedFraction;
        this.reportedRemainingFraction = reportedRemainingFraction;
        this.resetsAt = resetsAt;
        this.observedAt = observedAt;
        this.provenance = provenance;
    }

    public /* synthetic */ QuotaWindow(String str, Long l, CalendarPeriod calendarPeriod, boolean z, QuotaAmounts quotaAmounts, BigDecimal bigDecimal, BigDecimal bigDecimal2, Long l2, long j, QuotaProvenance quotaProvenance, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : calendarPeriod, z, (i & 16) != 0 ? null : quotaAmounts, (i & 32) != 0 ? null : bigDecimal, (i & 64) != 0 ? null : bigDecimal2, (i & 128) != 0 ? null : l2, j, quotaProvenance);
    }

    public final String getId() {
        return this.id;
    }

    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }

    public final CalendarPeriod getCalendarPeriod() {
        return this.calendarPeriod;
    }

    public final boolean isRolling() {
        return this.isRolling;
    }

    public final QuotaAmounts getAmounts() {
        return this.amounts;
    }

    public final BigDecimal getReportedUsedFraction() {
        return this.reportedUsedFraction;
    }

    public final BigDecimal getReportedRemainingFraction() {
        return this.reportedRemainingFraction;
    }

    public final Long getResetsAt() {
        return this.resetsAt;
    }

    public final long getObservedAt() {
        return this.observedAt;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;", "", "<init>", "(Ljava/lang/String;I)V", "day", "week", "month", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum CalendarPeriod {
        day,
        week,
        month;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaWindow$CalendarPeriod$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaWindow.CalendarPeriod._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) CalendarPeriod.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<CalendarPeriod> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaWindow.CalendarPeriod", values());
        }

        public static EnumEntries<CalendarPeriod> getEntries() {
            return $ENTRIES;
        }
    }

    public final QuotaProvenance getProvenance() {
        return this.provenance;
    }
}

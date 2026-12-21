package com.openminis.app.quota;

import androidx.autofill.HintConstants;
import com.mibot.core.uistate.InterfacesKt;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0004-./0B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\fHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u00061"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts;", "", "total", "Ljava/math/BigDecimal;", "used", "remaining", "breakdown", "", "Lcom/openminis/app/quota/QuotaAmounts$Part;", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTotal$annotations", "()V", "getTotal", "()Ljava/math/BigDecimal;", "getUsed$annotations", "getUsed", "getRemaining$annotations", "getRemaining", "getBreakdown", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Part", "Role", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaAmounts {
    private final List<Part> breakdown;
    private final BigDecimal remaining;
    private final BigDecimal total;
    private final BigDecimal used;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, new ArrayListSerializer(QuotaAmounts$Part$$serializer.INSTANCE)};

    public QuotaAmounts() {
        this((BigDecimal) null, (BigDecimal) null, (BigDecimal) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuotaAmounts copy$default(QuotaAmounts quotaAmounts, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = quotaAmounts.total;
        }
        if ((i & 2) != 0) {
            bigDecimal2 = quotaAmounts.used;
        }
        if ((i & 4) != 0) {
            bigDecimal3 = quotaAmounts.remaining;
        }
        if ((i & 8) != 0) {
            list = quotaAmounts.breakdown;
        }
        return quotaAmounts.copy(bigDecimal, bigDecimal2, bigDecimal3, list);
    }

    @Serializable(with = QuotaDecimalSerializer.class)
    public static /* synthetic */ void getRemaining$annotations() {
    }

    @Serializable(with = QuotaDecimalSerializer.class)
    public static /* synthetic */ void getTotal$annotations() {
    }

    @Serializable(with = QuotaDecimalSerializer.class)
    public static /* synthetic */ void getUsed$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BigDecimal getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BigDecimal getUsed() {
        return this.used;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BigDecimal getRemaining() {
        return this.remaining;
    }

    public final List<Part> component4() {
        return this.breakdown;
    }

    public final QuotaAmounts copy(BigDecimal total, BigDecimal used, BigDecimal remaining, List<Part> breakdown) {
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        return new QuotaAmounts(total, used, remaining, breakdown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaAmounts)) {
            return false;
        }
        QuotaAmounts quotaAmounts = (QuotaAmounts) other;
        return Intrinsics.areEqual(this.total, quotaAmounts.total) && Intrinsics.areEqual(this.used, quotaAmounts.used) && Intrinsics.areEqual(this.remaining, quotaAmounts.remaining) && Intrinsics.areEqual(this.breakdown, quotaAmounts.breakdown);
    }

    public int hashCode() {
        return ((((((this.total == null ? 0 : this.total.hashCode()) * 31) + (this.used == null ? 0 : this.used.hashCode())) * 31) + (this.remaining != null ? this.remaining.hashCode() : 0)) * 31) + this.breakdown.hashCode();
    }

    public String toString() {
        return "QuotaAmounts(total=" + this.total + ", used=" + this.used + ", remaining=" + this.remaining + ", breakdown=" + this.breakdown + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaAmounts;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaAmounts> serializer() {
            return QuotaAmounts$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaAmounts(int seen0, BigDecimal total, BigDecimal used, BigDecimal remaining, List breakdown, SerializationConstructorMarker serializationConstructorMarker) {
        if ((seen0 & 1) == 0) {
            this.total = null;
        } else {
            this.total = total;
        }
        if ((seen0 & 2) == 0) {
            this.used = null;
        } else {
            this.used = used;
        }
        if ((seen0 & 4) == 0) {
            this.remaining = null;
        } else {
            this.remaining = remaining;
        }
        if ((seen0 & 8) == 0) {
            this.breakdown = CollectionsKt.emptyList();
        } else {
            this.breakdown = breakdown;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaAmounts self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.total != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, QuotaDecimalSerializer.INSTANCE, self.total);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.used != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, QuotaDecimalSerializer.INSTANCE, self.used);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.remaining != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, QuotaDecimalSerializer.INSTANCE, self.remaining);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.breakdown, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.breakdown);
        }
    }

    public QuotaAmounts(BigDecimal total, BigDecimal used, BigDecimal remaining, List<Part> breakdown) {
        Intrinsics.checkNotNullParameter(breakdown, "breakdown");
        this.total = total;
        this.used = used;
        this.remaining = remaining;
        this.breakdown = breakdown;
    }

    public /* synthetic */ QuotaAmounts(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bigDecimal, (i & 2) != 0 ? null : bigDecimal2, (i & 4) != 0 ? null : bigDecimal3, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final BigDecimal getTotal() {
        return this.total;
    }

    public final BigDecimal getUsed() {
        return this.used;
    }

    public final BigDecimal getRemaining() {
        return this.remaining;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J.\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006-"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Part;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/quota/QuotaAmounts$Role;", "amount", "Ljava/math/BigDecimal;", "expiresAt", "", "<init>", "(Lcom/openminis/app/quota/QuotaAmounts$Role;Ljava/math/BigDecimal;Ljava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaAmounts$Role;Ljava/math/BigDecimal;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRole", "()Lcom/openminis/app/quota/QuotaAmounts$Role;", "getAmount$annotations", "()V", "getAmount", "()Ljava/math/BigDecimal;", "getExpiresAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Lcom/openminis/app/quota/QuotaAmounts$Role;Ljava/math/BigDecimal;Ljava/lang/Long;)Lcom/openminis/app/quota/QuotaAmounts$Part;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Part {
        private final BigDecimal amount;
        private final Long expiresAt;
        private final Role role;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final KSerializer<Object>[] $childSerializers = {Role.INSTANCE.serializer(), null, null};

        public static /* synthetic */ Part copy$default(Part part, Role role, BigDecimal bigDecimal, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                role = part.role;
            }
            if ((i & 2) != 0) {
                bigDecimal = part.amount;
            }
            if ((i & 4) != 0) {
                l = part.expiresAt;
            }
            return part.copy(role, bigDecimal, l);
        }

        @Serializable(with = QuotaDecimalSerializer.class)
        public static /* synthetic */ void getAmount$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Role getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getExpiresAt() {
            return this.expiresAt;
        }

        public final Part copy(Role role, BigDecimal amount, Long expiresAt) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new Part(role, amount, expiresAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Part)) {
                return false;
            }
            Part part = (Part) other;
            return Intrinsics.areEqual(this.role, part.role) && Intrinsics.areEqual(this.amount, part.amount) && Intrinsics.areEqual(this.expiresAt, part.expiresAt);
        }

        public int hashCode() {
            return (((this.role.hashCode() * 31) + this.amount.hashCode()) * 31) + (this.expiresAt == null ? 0 : this.expiresAt.hashCode());
        }

        public String toString() {
            return "Part(role=" + this.role + ", amount=" + this.amount + ", expiresAt=" + this.expiresAt + ")";
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Part$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaAmounts$Part;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Part> serializer() {
                return QuotaAmounts$Part$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Part(int seen0, Role role, BigDecimal amount, Long expiresAt, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, QuotaAmounts$Part$$serializer.INSTANCE.getDescriptor());
            }
            this.role = role;
            this.amount = amount;
            if ((seen0 & 4) == 0) {
                this.expiresAt = null;
            } else {
                this.expiresAt = expiresAt;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(Part self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.role);
            output.encodeSerializableElement(serialDesc, 1, QuotaDecimalSerializer.INSTANCE, self.amount);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.expiresAt != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.expiresAt);
            }
        }

        public Part(Role role, BigDecimal amount, Long expiresAt) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.role = role;
            this.amount = amount;
            this.expiresAt = expiresAt;
        }

        public /* synthetic */ Part(Role role, BigDecimal bigDecimal, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(role, bigDecimal, (i & 4) != 0 ? null : l);
        }

        public final Role getRole() {
            return this.role;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final Long getExpiresAt() {
            return this.expiresAt;
        }
    }

    public final List<Part> getBreakdown() {
        return this.breakdown;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role;", "", "<init>", "()V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Granted", "ToppedUp", "Voucher", "Cash", "Other", "Companion", "Lcom/openminis/app/quota/QuotaAmounts$Role$Cash;", "Lcom/openminis/app/quota/QuotaAmounts$Role$Granted;", "Lcom/openminis/app/quota/QuotaAmounts$Role$Other;", "Lcom/openminis/app/quota/QuotaAmounts$Role$ToppedUp;", "Lcom/openminis/app/quota/QuotaAmounts$Role$Voucher;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static abstract class Role {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaAmounts$Role$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaAmounts.Role._init_$_anonymous_();
            }
        });

        public /* synthetic */ Role(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self(Role self, CompositeEncoder output, SerialDescriptor serialDesc) {
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaAmounts$Role;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Role.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Role> serializer() {
                return get$cachedSerializer();
            }
        }

        private Role() {
        }

        public /* synthetic */ Role(int seen0, SerializationConstructorMarker serializationConstructorMarker) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new SealedClassSerializer("com.openminis.app.quota.QuotaAmounts.Role", Reflection.getOrCreateKotlinClass(Role.class), new KClass[]{Reflection.getOrCreateKotlinClass(Cash.class), Reflection.getOrCreateKotlinClass(Granted.class), Reflection.getOrCreateKotlinClass(Other.class), Reflection.getOrCreateKotlinClass(ToppedUp.class), Reflection.getOrCreateKotlinClass(Voucher.class)}, new KSerializer[]{new ObjectSerializer("cash", Cash.INSTANCE, new Annotation[0]), new ObjectSerializer("granted", Granted.INSTANCE, new Annotation[0]), QuotaAmounts$Role$Other$$serializer.INSTANCE, new ObjectSerializer("toppedUp", ToppedUp.INSTANCE, new Annotation[0]), new ObjectSerializer("voucher", Voucher.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role$Granted;", "Lcom/openminis/app/quota/QuotaAmounts$Role;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("granted")
        public static final /* data */ class Granted extends Role {
            public static final int $stable = 0;
            public static final Granted INSTANCE = new Granted();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaAmounts$Role$Granted$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaAmounts.Role.Granted._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Granted)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1364199102;
            }

            public String toString() {
                return "Granted";
            }

            private Granted() {
                super(null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("granted", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Granted> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role$ToppedUp;", "Lcom/openminis/app/quota/QuotaAmounts$Role;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("toppedUp")
        public static final /* data */ class ToppedUp extends Role {
            public static final int $stable = 0;
            public static final ToppedUp INSTANCE = new ToppedUp();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaAmounts$Role$ToppedUp$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaAmounts.Role.ToppedUp._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ToppedUp)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -390476242;
            }

            public String toString() {
                return "ToppedUp";
            }

            private ToppedUp() {
                super(null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("toppedUp", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<ToppedUp> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role$Voucher;", "Lcom/openminis/app/quota/QuotaAmounts$Role;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("voucher")
        public static final /* data */ class Voucher extends Role {
            public static final int $stable = 0;
            public static final Voucher INSTANCE = new Voucher();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaAmounts$Role$Voucher$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaAmounts.Role.Voucher._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Voucher)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1004302027;
            }

            public String toString() {
                return "Voucher";
            }

            private Voucher() {
                super(null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("voucher", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Voucher> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role$Cash;", "Lcom/openminis/app/quota/QuotaAmounts$Role;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("cash")
        public static final /* data */ class Cash extends Role {
            public static final int $stable = 0;
            public static final Cash INSTANCE = new Cash();
            private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaAmounts$Role$Cash$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuotaAmounts.Role.Cash._init_$_anonymous_();
                }
            });

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Cash)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 178445836;
            }

            public String toString() {
                return "Cash";
            }

            private Cash() {
                super(null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return new ObjectSerializer("cash", INSTANCE, new Annotation[0]);
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return $cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Cash> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role$Other;", "Lcom/openminis/app/quota/QuotaAmounts$Role;", HintConstants.AUTOFILL_HINT_NAME, "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Serializable
        @SerialName("other")
        public static final /* data */ class Other extends Role {
            public static final int $stable = 0;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String name;

            public static /* synthetic */ Other copy$default(Other other, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = other.name;
                }
                return other.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final Other copy(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return new Other(name);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Other) && Intrinsics.areEqual(this.name, ((Other) other).name);
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public String toString() {
                return "Other(name=" + this.name + ")";
            }

            /* JADX INFO: compiled from: QuotaModels.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaAmounts$Role$Other$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaAmounts$Role$Other;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Other> serializer() {
                    return QuotaAmounts$Role$Other$$serializer.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Other(int seen0, String name, SerializationConstructorMarker serializationConstructorMarker) {
                super(seen0, serializationConstructorMarker);
                if (1 != (seen0 & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, QuotaAmounts$Role$Other$$serializer.INSTANCE.getDescriptor());
                }
                this.name = name;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Other(String name) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(Other self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Role.write$Self(self, output, serialDesc);
                output.encodeStringElement(serialDesc, 0, self.name);
            }

            public final String getName() {
                return this.name;
            }
        }
    }
}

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

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\b\u0010\u0011\u001a\u00020\u0005H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/openminis/app/quota/QuotaSubjectID;", "", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "accountKey", "", "<init>", "(Lcom/openminis/app/quota/QuotaVendor;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaVendor;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "getAccountKey", "()Ljava/lang/String;", "toString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaSubjectID {
    public static final int $stable = 0;
    private final String accountKey;
    private final QuotaVendor vendor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {QuotaVendor.INSTANCE.serializer(), null};

    public static /* synthetic */ QuotaSubjectID copy$default(QuotaSubjectID quotaSubjectID, QuotaVendor quotaVendor, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            quotaVendor = quotaSubjectID.vendor;
        }
        if ((i & 2) != 0) {
            str = quotaSubjectID.accountKey;
        }
        return quotaSubjectID.copy(quotaVendor, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaVendor getVendor() {
        return this.vendor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountKey() {
        return this.accountKey;
    }

    public final QuotaSubjectID copy(QuotaVendor vendor, String accountKey) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(accountKey, "accountKey");
        return new QuotaSubjectID(vendor, accountKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaSubjectID)) {
            return false;
        }
        QuotaSubjectID quotaSubjectID = (QuotaSubjectID) other;
        return this.vendor == quotaSubjectID.vendor && Intrinsics.areEqual(this.accountKey, quotaSubjectID.accountKey);
    }

    public int hashCode() {
        return (this.vendor.hashCode() * 31) + this.accountKey.hashCode();
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaSubjectID$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaSubjectID;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaSubjectID> serializer() {
            return QuotaSubjectID$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaSubjectID(int seen0, QuotaVendor vendor, String accountKey, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, QuotaSubjectID$$serializer.INSTANCE.getDescriptor());
        }
        this.vendor = vendor;
        this.accountKey = accountKey;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaSubjectID self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.vendor);
        output.encodeStringElement(serialDesc, 1, self.accountKey);
    }

    public QuotaSubjectID(QuotaVendor vendor, String accountKey) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(accountKey, "accountKey");
        this.vendor = vendor;
        this.accountKey = accountKey;
    }

    public final String getAccountKey() {
        return this.accountKey;
    }

    public final QuotaVendor getVendor() {
        return this.vendor;
    }

    public String toString() {
        return this.vendor.name() + ":" + this.accountKey;
    }
}

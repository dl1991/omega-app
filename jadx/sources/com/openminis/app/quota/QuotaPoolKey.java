package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolKey;", "", "rawValue", "", "<init>", "(Ljava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "toString", "compareTo", "", "other", "component1", "copy", "equals", "", "", "hashCode", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable(with = QuotaPoolKeySerializer.class)
public final /* data */ class QuotaPoolKey implements Comparable<QuotaPoolKey> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String rawValue;

    public static /* synthetic */ QuotaPoolKey copy$default(QuotaPoolKey quotaPoolKey, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quotaPoolKey.rawValue;
        }
        return quotaPoolKey.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }

    public final QuotaPoolKey copy(String rawValue) {
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        return new QuotaPoolKey(rawValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QuotaPoolKey) && Intrinsics.areEqual(this.rawValue, ((QuotaPoolKey) other).rawValue);
    }

    public int hashCode() {
        return this.rawValue.hashCode();
    }

    public QuotaPoolKey(String rawValue) {
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        this.rawValue = rawValue;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public String toString() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(QuotaPoolKey other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.rawValue.compareTo(other.rawValue);
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/quota/QuotaPoolKey$Companion;", "", "<init>", "()V", "of", "Lcom/openminis/app/quota/QuotaPoolKey;", "subject", "Lcom/openminis/app/quota/QuotaSubjectID;", "family", "", "qualifier", "serializer", "Lkotlinx/serialization/KSerializer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<QuotaPoolKey> serializer() {
            return QuotaPoolKeySerializer.INSTANCE;
        }

        public static /* synthetic */ QuotaPoolKey of$default(Companion companion, QuotaSubjectID quotaSubjectID, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.of(quotaSubjectID, str, str2);
        }

        public final QuotaPoolKey of(QuotaSubjectID subject, String family, String qualifier) {
            Intrinsics.checkNotNullParameter(subject, "subject");
            Intrinsics.checkNotNullParameter(family, "family");
            String s = subject.getVendor().name() + ":" + subject.getAccountKey() + ":" + family;
            String str = qualifier;
            if (!(str == null || str.length() == 0)) {
                s = s + ":" + qualifier;
            }
            return new QuotaPoolKey(s);
        }
    }
}

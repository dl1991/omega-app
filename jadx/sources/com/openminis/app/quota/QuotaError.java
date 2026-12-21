package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.ui.navigation.Routes;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 32\u00020\u0001:\u0003123B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBK\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010 \u001a\u00020\tHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJD\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u00064"}, d2 = {"Lcom/openminis/app/quota/QuotaError;", "", "kind", "Lcom/openminis/app/quota/QuotaError$Kind;", "detail", "", "httpStatus", "", MainScreenWatch.KEY_AT, "", "retryAfter", "<init>", "(Lcom/openminis/app/quota/QuotaError$Kind;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/Long;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/openminis/app/quota/QuotaError$Kind;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKind", "()Lcom/openminis/app/quota/QuotaError$Kind;", "getDetail", "()Ljava/lang/String;", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAt", "()J", "getRetryAfter", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/openminis/app/quota/QuotaError$Kind;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/Long;)Lcom/openminis/app/quota/QuotaError;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Kind", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaError {
    public static final int $stable = 0;
    private final long at;
    private final String detail;
    private final Integer httpStatus;
    private final Kind kind;
    private final Long retryAfter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {Kind.INSTANCE.serializer(), null, null, null, null};

    public static /* synthetic */ QuotaError copy$default(QuotaError quotaError, Kind kind, String str, Integer num, long j, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            kind = quotaError.kind;
        }
        if ((i & 2) != 0) {
            str = quotaError.detail;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            num = quotaError.httpStatus;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            j = quotaError.at;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            l = quotaError.retryAfter;
        }
        return quotaError.copy(kind, str2, num2, j2, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getRetryAfter() {
        return this.retryAfter;
    }

    public final QuotaError copy(Kind kind, String detail, Integer httpStatus, long at, Long retryAfter) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new QuotaError(kind, detail, httpStatus, at, retryAfter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaError)) {
            return false;
        }
        QuotaError quotaError = (QuotaError) other;
        return this.kind == quotaError.kind && Intrinsics.areEqual(this.detail, quotaError.detail) && Intrinsics.areEqual(this.httpStatus, quotaError.httpStatus) && this.at == quotaError.at && Intrinsics.areEqual(this.retryAfter, quotaError.retryAfter);
    }

    public int hashCode() {
        return (((((((this.kind.hashCode() * 31) + this.detail.hashCode()) * 31) + (this.httpStatus == null ? 0 : this.httpStatus.hashCode())) * 31) + Long.hashCode(this.at)) * 31) + (this.retryAfter != null ? this.retryAfter.hashCode() : 0);
    }

    public String toString() {
        return "QuotaError(kind=" + this.kind + ", detail=" + this.detail + ", httpStatus=" + this.httpStatus + ", at=" + this.at + ", retryAfter=" + this.retryAfter + ")";
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaError$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaError;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<QuotaError> serializer() {
            return QuotaError$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ QuotaError(int seen0, Kind kind, String detail, Integer httpStatus, long at, Long retryAfter, SerializationConstructorMarker serializationConstructorMarker) {
        if (11 != (seen0 & 11)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 11, QuotaError$$serializer.INSTANCE.getDescriptor());
        }
        this.kind = kind;
        this.detail = detail;
        if ((seen0 & 4) == 0) {
            this.httpStatus = null;
        } else {
            this.httpStatus = httpStatus;
        }
        this.at = at;
        if ((seen0 & 16) == 0) {
            this.retryAfter = null;
        } else {
            this.retryAfter = retryAfter;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaError self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.kind);
        output.encodeStringElement(serialDesc, 1, self.detail);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.httpStatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.httpStatus);
        }
        output.encodeLongElement(serialDesc, 3, self.at);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.retryAfter != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.retryAfter);
        }
    }

    public QuotaError(Kind kind, String detail, Integer httpStatus, long at, Long retryAfter) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.kind = kind;
        this.detail = detail;
        this.httpStatus = httpStatus;
        this.at = at;
        this.retryAfter = retryAfter;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuotaError(Kind kind, String str, Integer num, long j, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        Long l2;
        if ((i & 4) == 0) {
            num2 = num;
        } else {
            num2 = null;
        }
        if ((i & 16) == 0) {
            l2 = l;
        } else {
            l2 = null;
        }
        this(kind, str, num2, j, l2);
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaError$Kind;", "", "<init>", "(Ljava/lang/String;I)V", Routes.NETWORK, "unauthorized", "forbidden", "notFound", "rateLimited", "server", "badResponse", "unsupportedResponse", "missingCredential", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Kind {
        network,
        unauthorized,
        forbidden,
        notFound,
        rateLimited,
        server,
        badResponse,
        unsupportedResponse,
        missingCredential;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.quota.QuotaError$Kind$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuotaError.Kind._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: QuotaModels.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaError$Kind$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaError$Kind;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.quota.QuotaError.Kind", values());
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public final Long getRetryAfter() {
        return this.retryAfter;
    }
}

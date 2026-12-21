package com.openminis.app.quota;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\b\u0010\u000f\u001a\u00020\u0003H\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\bHÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityKey;", "", "providerType", "", "baseURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProviderType", "()Ljava/lang/String;", "getBaseURL", "toString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaCapabilityKey {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String baseURL;
    private final String providerType;

    public static /* synthetic */ QuotaCapabilityKey copy$default(QuotaCapabilityKey quotaCapabilityKey, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quotaCapabilityKey.providerType;
        }
        if ((i & 2) != 0) {
            str2 = quotaCapabilityKey.baseURL;
        }
        return quotaCapabilityKey.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBaseURL() {
        return this.baseURL;
    }

    public final QuotaCapabilityKey copy(String providerType, String baseURL) {
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        return new QuotaCapabilityKey(providerType, baseURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaCapabilityKey)) {
            return false;
        }
        QuotaCapabilityKey quotaCapabilityKey = (QuotaCapabilityKey) other;
        return Intrinsics.areEqual(this.providerType, quotaCapabilityKey.providerType) && Intrinsics.areEqual(this.baseURL, quotaCapabilityKey.baseURL);
    }

    public int hashCode() {
        return (this.providerType.hashCode() * 31) + this.baseURL.hashCode();
    }

    public /* synthetic */ QuotaCapabilityKey(int seen0, String providerType, String baseURL, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, QuotaCapabilityKey$$serializer.INSTANCE.getDescriptor());
        }
        this.providerType = providerType;
        this.baseURL = baseURL;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaCapabilityKey self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.providerType);
        output.encodeStringElement(serialDesc, 1, self.baseURL);
    }

    public QuotaCapabilityKey(String providerType, String baseURL) {
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        this.providerType = providerType;
        this.baseURL = baseURL;
    }

    public final String getProviderType() {
        return this.providerType;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public String toString() {
        return this.providerType + "@" + this.baseURL;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityKey$Companion;", "", "<init>", "()V", "normalize", "", "raw", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/quota/QuotaCapabilityKey;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<QuotaCapabilityKey> serializer() {
            return QuotaCapabilityKey$$serializer.INSTANCE;
        }

        public final String normalize(String raw) {
            String s = raw != null ? StringsKt.trim((CharSequence) raw).toString() : null;
            if (s == null) {
                s = "";
            }
            if (s.length() == 0) {
                return "default";
            }
            String s2 = s.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s2, "toLowerCase(...)");
            String s3 = StringsKt.trimEnd(s2, IOUtils.DIR_SEPARATOR_UNIX);
            if (StringsKt.endsWith$default(s3, "/v1", false, 2, (Object) null)) {
                s3 = StringsKt.dropLast(s3, 3);
            }
            return StringsKt.trimEnd(s3, IOUtils.DIR_SEPARATOR_UNIX);
        }
    }
}

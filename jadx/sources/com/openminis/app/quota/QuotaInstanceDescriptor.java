package com.openminis.app.quota;

import java.net.URI;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0013R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "", "instanceId", "", "label", "providerKind", "Lcom/openminis/app/quota/QuotaInstanceDescriptor$ProviderKind;", "isOAuth", "", "isEnabled", "customBaseURL", "isOpenCodeChannel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/quota/QuotaInstanceDescriptor$ProviderKind;ZZLjava/lang/String;Z)V", "getInstanceId", "()Ljava/lang/String;", "getLabel", "getProviderKind", "()Lcom/openminis/app/quota/QuotaInstanceDescriptor$ProviderKind;", "()Z", "getCustomBaseURL", "customHost", "getCustomHost", "capabilityKey", "Lcom/openminis/app/quota/QuotaCapabilityKey;", "getCapabilityKey", "()Lcom/openminis/app/quota/QuotaCapabilityKey;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "ProviderKind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaInstanceDescriptor {
    public static final int $stable = 0;
    private final String customBaseURL;
    private final String instanceId;
    private final boolean isEnabled;
    private final boolean isOAuth;
    private final boolean isOpenCodeChannel;
    private final String label;
    private final ProviderKind providerKind;

    public static /* synthetic */ QuotaInstanceDescriptor copy$default(QuotaInstanceDescriptor quotaInstanceDescriptor, String str, String str2, ProviderKind providerKind, boolean z, boolean z2, String str3, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quotaInstanceDescriptor.instanceId;
        }
        if ((i & 2) != 0) {
            str2 = quotaInstanceDescriptor.label;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            providerKind = quotaInstanceDescriptor.providerKind;
        }
        ProviderKind providerKind2 = providerKind;
        if ((i & 8) != 0) {
            z = quotaInstanceDescriptor.isOAuth;
        }
        boolean z4 = z;
        if ((i & 16) != 0) {
            z2 = quotaInstanceDescriptor.isEnabled;
        }
        boolean z5 = z2;
        if ((i & 32) != 0) {
            str3 = quotaInstanceDescriptor.customBaseURL;
        }
        String str5 = str3;
        if ((i & 64) != 0) {
            z3 = quotaInstanceDescriptor.isOpenCodeChannel;
        }
        return quotaInstanceDescriptor.copy(str, str4, providerKind2, z4, z5, str5, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProviderKind getProviderKind() {
        return this.providerKind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsOAuth() {
        return this.isOAuth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomBaseURL() {
        return this.customBaseURL;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsOpenCodeChannel() {
        return this.isOpenCodeChannel;
    }

    public final QuotaInstanceDescriptor copy(String instanceId, String label, ProviderKind providerKind, boolean isOAuth, boolean isEnabled, String customBaseURL, boolean isOpenCodeChannel) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(providerKind, "providerKind");
        return new QuotaInstanceDescriptor(instanceId, label, providerKind, isOAuth, isEnabled, customBaseURL, isOpenCodeChannel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaInstanceDescriptor)) {
            return false;
        }
        QuotaInstanceDescriptor quotaInstanceDescriptor = (QuotaInstanceDescriptor) other;
        return Intrinsics.areEqual(this.instanceId, quotaInstanceDescriptor.instanceId) && Intrinsics.areEqual(this.label, quotaInstanceDescriptor.label) && this.providerKind == quotaInstanceDescriptor.providerKind && this.isOAuth == quotaInstanceDescriptor.isOAuth && this.isEnabled == quotaInstanceDescriptor.isEnabled && Intrinsics.areEqual(this.customBaseURL, quotaInstanceDescriptor.customBaseURL) && this.isOpenCodeChannel == quotaInstanceDescriptor.isOpenCodeChannel;
    }

    public int hashCode() {
        return (((((((((((this.instanceId.hashCode() * 31) + this.label.hashCode()) * 31) + this.providerKind.hashCode()) * 31) + Boolean.hashCode(this.isOAuth)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + (this.customBaseURL == null ? 0 : this.customBaseURL.hashCode())) * 31) + Boolean.hashCode(this.isOpenCodeChannel);
    }

    public String toString() {
        return "QuotaInstanceDescriptor(instanceId=" + this.instanceId + ", label=" + this.label + ", providerKind=" + this.providerKind + ", isOAuth=" + this.isOAuth + ", isEnabled=" + this.isEnabled + ", customBaseURL=" + this.customBaseURL + ", isOpenCodeChannel=" + this.isOpenCodeChannel + ")";
    }

    public QuotaInstanceDescriptor(String instanceId, String label, ProviderKind providerKind, boolean isOAuth, boolean isEnabled, String customBaseURL, boolean isOpenCodeChannel) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(providerKind, "providerKind");
        this.instanceId = instanceId;
        this.label = label;
        this.providerKind = providerKind;
        this.isOAuth = isOAuth;
        this.isEnabled = isEnabled;
        this.customBaseURL = customBaseURL;
        this.isOpenCodeChannel = isOpenCodeChannel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuotaInstanceDescriptor(String str, String str2, ProviderKind providerKind, boolean z, boolean z2, String str3, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        if ((i & 64) == 0) {
            z4 = z3;
        } else {
            z4 = false;
        }
        this(str, str2, providerKind, z, z2, str3, z4);
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ProviderKind getProviderKind() {
        return this.providerKind;
    }

    public final boolean isOAuth() {
        return this.isOAuth;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final String getCustomBaseURL() {
        return this.customBaseURL;
    }

    public final boolean isOpenCodeChannel() {
        return this.isOpenCodeChannel;
    }

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/quota/QuotaInstanceDescriptor$ProviderKind;", "", "<init>", "(Ljava/lang/String;I)V", "openAI", "anthropic", "gemini", "antigravity", "openRouter", "openAIResponses", "xAI", "kimiCode", "githubCopilot", "unsupported", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ProviderKind {
        openAI,
        anthropic,
        gemini,
        antigravity,
        openRouter,
        openAIResponses,
        xAI,
        kimiCode,
        githubCopilot,
        unsupported;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ProviderKind> getEntries() {
            return $ENTRIES;
        }
    }

    public final String getCustomHost() {
        Object objM13175constructorimpl;
        String host;
        String str = this.customBaseURL;
        String raw = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        String str2 = raw;
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            QuotaInstanceDescriptor quotaInstanceDescriptor = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(raw).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str3 = (String) objM13175constructorimpl;
        if (str3 != null) {
            host = str3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(host, "toLowerCase(...)");
        } else {
            host = null;
        }
        if (host == null) {
            return null;
        }
        String it = host;
        if (it.length() > 0) {
            return host;
        }
        return null;
    }

    public final QuotaCapabilityKey getCapabilityKey() {
        return new QuotaCapabilityKey(this.providerKind.name(), QuotaCapabilityKey.INSTANCE.normalize(this.customBaseURL));
    }
}

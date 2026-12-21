package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u0006\""}, d2 = {"Lcom/openminis/app/quota/QuotaFetchContext;", "", "descriptor", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "credential", "", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/openminis/app/quota/QuotaHttpTransport;", MainScreenWatch.KEY_NOW, "", "extraHeaders", "", "relayKindHint", "Lcom/openminis/app/quota/RelayKind;", "endpointOverride", "<init>", "(Lcom/openminis/app/quota/QuotaInstanceDescriptor;Lcom/openminis/app/quota/QuotaSubjectID;Ljava/lang/String;Lcom/openminis/app/quota/QuotaHttpTransport;JLjava/util/Map;Lcom/openminis/app/quota/RelayKind;Ljava/lang/String;)V", "getDescriptor", "()Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "getSubjectId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "getCredential", "()Ljava/lang/String;", "getTransport", "()Lcom/openminis/app/quota/QuotaHttpTransport;", "getNow", "()J", "getExtraHeaders", "()Ljava/util/Map;", "getRelayKindHint", "()Lcom/openminis/app/quota/RelayKind;", "getEndpointOverride", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaFetchContext {
    public static final int $stable = 8;
    private final String credential;
    private final QuotaInstanceDescriptor descriptor;
    private final String endpointOverride;
    private final Map<String, String> extraHeaders;
    private final long now;
    private final RelayKind relayKindHint;
    private final QuotaSubjectID subjectId;
    private final QuotaHttpTransport transport;

    public QuotaFetchContext(QuotaInstanceDescriptor descriptor, QuotaSubjectID subjectId, String credential, QuotaHttpTransport transport, long now, Map<String, String> extraHeaders, RelayKind relayKindHint, String endpointOverride) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(credential, "credential");
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(extraHeaders, "extraHeaders");
        this.descriptor = descriptor;
        this.subjectId = subjectId;
        this.credential = credential;
        this.transport = transport;
        this.now = now;
        this.extraHeaders = extraHeaders;
        this.relayKindHint = relayKindHint;
        this.endpointOverride = endpointOverride;
    }

    public /* synthetic */ QuotaFetchContext(QuotaInstanceDescriptor quotaInstanceDescriptor, QuotaSubjectID quotaSubjectID, String str, QuotaHttpTransport quotaHttpTransport, long j, Map map, RelayKind relayKind, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(quotaInstanceDescriptor, quotaSubjectID, str, quotaHttpTransport, j, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? null : relayKind, (i & 128) != 0 ? null : str2);
    }

    public final QuotaInstanceDescriptor getDescriptor() {
        return this.descriptor;
    }

    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    public final String getCredential() {
        return this.credential;
    }

    public final QuotaHttpTransport getTransport() {
        return this.transport;
    }

    public final long getNow() {
        return this.now;
    }

    public final Map<String, String> getExtraHeaders() {
        return this.extraHeaders;
    }

    public final RelayKind getRelayKindHint() {
        return this.relayKindHint;
    }

    public final String getEndpointOverride() {
        return this.endpointOverride;
    }
}

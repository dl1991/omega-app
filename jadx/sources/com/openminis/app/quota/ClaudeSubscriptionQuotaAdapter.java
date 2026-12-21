package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u00016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eJ(\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&J6\u0010'\u001a\u0004\u0018\u00010 2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050)2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&JD\u0010*\u001a\u00020 2\u0018\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020.0-0,2\u0006\u0010#\u001a\u00020$2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\u0006\u0010%\u001a\u00020&H\u0002J\u0015\u00103\u001a\u0004\u0018\u00010&2\u0006\u00104\u001a\u00020\u0005¢\u0006\u0002\u00105R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/openminis/app/quota/ClaudeSubscriptionQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "<init>", "()V", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "ENDPOINT", "HEADER_PREFIX", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "Lcom/openminis/app/quota/ClaudeSubscriptionQuotaAdapter$WindowSpec;", "rawName", "fraction", "Ljava/math/BigDecimal;", "value", "isPercent", "", "parseUsage", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "data", "", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", MainScreenWatch.KEY_NOW, "", "parseHeaders", "headers", "", "snapshot", "windows", "", "Lkotlin/Pair;", "Lcom/openminis/app/quota/QuotaWindow;", "provenance", "Lcom/openminis/app/quota/QuotaProvenance;", "verdict", "Lcom/openminis/app/quota/QuotaPool$Verdict;", "parseIsoDate", "s", "(Ljava/lang/String;)Ljava/lang/Long;", "WindowSpec", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClaudeSubscriptionQuotaAdapter implements ProviderQuotaAdapter {
    public static final int $stable = 0;
    public static final String ENDPOINT = "api.anthropic.com/api/oauth/usage";
    public static final String HEADER_PREFIX = "anthropic-ratelimit-unified-";
    public static final ClaudeSubscriptionQuotaAdapter INSTANCE = new ClaudeSubscriptionQuotaAdapter();
    private static final String adapterId = "claude.oauth-usage";
    private static final QuotaVendor vendor = QuotaVendor.claudeSubscription;

    /* JADX INFO: renamed from: com.openminis.app.quota.ClaudeSubscriptionQuotaAdapter$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.ClaudeSubscriptionQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0}, l = {767}, m = "fetch", n = {"this", "ctx"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClaudeSubscriptionQuotaAdapter.this.fetch(null, this);
        }
    }

    private ClaudeSubscriptionQuotaAdapter() {
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public String getAdapterId() {
        return adapterId;
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public QuotaVendor getVendor() {
        return vendor;
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public QuotaCapability capability(QuotaInstanceDescriptor d) {
        Intrinsics.checkNotNullParameter(d, "d");
        return d.isOAuth() ? QuotaCapability.INSTANCE.activeQuery(QuotaSource.providerDashboardAPI, QuotaConfidence.observedClient) : QuotaCapability.INSTANCE.unsupported(QuotaSubject.UnsupportedReason.providerTypeUnsupported);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public Object fetch(QuotaFetchContext ctx, Continuation<? super QuotaFetchOutcome> continuation) throws QuotaFetchError {
        AnonymousClass1 anonymousClass1;
        Object obj;
        ClaudeSubscriptionQuotaAdapter claudeSubscriptionQuotaAdapter;
        QuotaFetchContext ctx2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Map<String, String> mapPlus = MapsKt.plus(ctx.getExtraHeaders(), TuplesKt.to("anthropic-beta", "oauth-2025-04-20"));
                QuotaHttpTransport transport = ctx.getTransport();
                String credential = ctx.getCredential();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.label = 1;
                obj = transport.get("https://api.anthropic.com/api/oauth/usage", credential, mapPlus, anonymousClass1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                claudeSubscriptionQuotaAdapter = this;
                ctx2 = ctx;
                break;
                break;
            case 1:
                ctx2 = (QuotaFetchContext) anonymousClass1.L$1;
                ClaudeSubscriptionQuotaAdapter claudeSubscriptionQuotaAdapter2 = (ClaudeSubscriptionQuotaAdapter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                claudeSubscriptionQuotaAdapter = claudeSubscriptionQuotaAdapter2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QuotaHttpResponse r = (QuotaHttpResponse) obj;
        QuotaFetchError it = QuotaHttp.INSTANCE.error(r, ENDPOINT, ctx2.getNow());
        if (it != null) {
            throw it;
        }
        return new QuotaFetchOutcome(claudeSubscriptionQuotaAdapter.parseUsage(r.getBody(), ctx2.getSubjectId(), claudeSubscriptionQuotaAdapter.getAdapterId(), ctx2.getNow()), true, null, null, null, 28, null);
    }

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JB\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/openminis/app/quota/ClaudeSubscriptionQuotaAdapter$WindowSpec;", "", "poolFamily", "", "windowId", "durationSeconds", "", "target", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "evidence", "Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/openminis/app/quota/QuotaPoolBinding$Target;Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;)V", "getPoolFamily", "()Ljava/lang/String;", "getWindowId", "getDurationSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTarget", "()Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "getEvidence", "()Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/openminis/app/quota/QuotaPoolBinding$Target;Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;)Lcom/openminis/app/quota/ClaudeSubscriptionQuotaAdapter$WindowSpec;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WindowSpec {
        public static final int $stable = 0;
        private final Long durationSeconds;
        private final QuotaPoolBinding.Evidence evidence;
        private final String poolFamily;
        private final QuotaPoolBinding.Target target;
        private final String windowId;

        public static /* synthetic */ WindowSpec copy$default(WindowSpec windowSpec, String str, String str2, Long l, QuotaPoolBinding.Target target, QuotaPoolBinding.Evidence evidence, int i, Object obj) {
            if ((i & 1) != 0) {
                str = windowSpec.poolFamily;
            }
            if ((i & 2) != 0) {
                str2 = windowSpec.windowId;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                l = windowSpec.durationSeconds;
            }
            Long l2 = l;
            if ((i & 8) != 0) {
                target = windowSpec.target;
            }
            QuotaPoolBinding.Target target2 = target;
            if ((i & 16) != 0) {
                evidence = windowSpec.evidence;
            }
            return windowSpec.copy(str, str3, l2, target2, evidence);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPoolFamily() {
            return this.poolFamily;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWindowId() {
            return this.windowId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getDurationSeconds() {
            return this.durationSeconds;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final QuotaPoolBinding.Target getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final QuotaPoolBinding.Evidence getEvidence() {
            return this.evidence;
        }

        public final WindowSpec copy(String poolFamily, String windowId, Long durationSeconds, QuotaPoolBinding.Target target, QuotaPoolBinding.Evidence evidence) {
            Intrinsics.checkNotNullParameter(poolFamily, "poolFamily");
            Intrinsics.checkNotNullParameter(windowId, "windowId");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(evidence, "evidence");
            return new WindowSpec(poolFamily, windowId, durationSeconds, target, evidence);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WindowSpec)) {
                return false;
            }
            WindowSpec windowSpec = (WindowSpec) other;
            return Intrinsics.areEqual(this.poolFamily, windowSpec.poolFamily) && Intrinsics.areEqual(this.windowId, windowSpec.windowId) && Intrinsics.areEqual(this.durationSeconds, windowSpec.durationSeconds) && Intrinsics.areEqual(this.target, windowSpec.target) && this.evidence == windowSpec.evidence;
        }

        public int hashCode() {
            return (((((((this.poolFamily.hashCode() * 31) + this.windowId.hashCode()) * 31) + (this.durationSeconds == null ? 0 : this.durationSeconds.hashCode())) * 31) + this.target.hashCode()) * 31) + this.evidence.hashCode();
        }

        public String toString() {
            return "WindowSpec(poolFamily=" + this.poolFamily + ", windowId=" + this.windowId + ", durationSeconds=" + this.durationSeconds + ", target=" + this.target + ", evidence=" + this.evidence + ")";
        }

        public WindowSpec(String poolFamily, String windowId, Long durationSeconds, QuotaPoolBinding.Target target, QuotaPoolBinding.Evidence evidence) {
            Intrinsics.checkNotNullParameter(poolFamily, "poolFamily");
            Intrinsics.checkNotNullParameter(windowId, "windowId");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(evidence, "evidence");
            this.poolFamily = poolFamily;
            this.windowId = windowId;
            this.durationSeconds = durationSeconds;
            this.target = target;
            this.evidence = evidence;
        }

        public final String getPoolFamily() {
            return this.poolFamily;
        }

        public final String getWindowId() {
            return this.windowId;
        }

        public final Long getDurationSeconds() {
            return this.durationSeconds;
        }

        public final QuotaPoolBinding.Target getTarget() {
            return this.target;
        }

        public final QuotaPoolBinding.Evidence getEvidence() {
            return this.evidence;
        }
    }

    public final WindowSpec spec(String rawName) {
        Object element$iv;
        String base;
        Long duration;
        String it;
        Intrinsics.checkNotNullParameter(rawName, "rawName");
        String lowerCase = rawName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String n = StringsKt.replace$default(lowerCase, "-", "_", false, 4, (Object) null);
        Iterable $this$firstOrNull$iv = CollectionsKt.listOf((Object[]) new String[]{"opus", "sonnet", "haiku"});
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (String) element$iv;
        } while (!StringsKt.endsWith$default(n, "_" + it, false, 2, (Object) null));
        String family = (String) element$iv;
        if (StringsKt.startsWith$default(n, "five_hour", false, 2, (Object) null) || StringsKt.startsWith$default(n, "5h", false, 2, (Object) null)) {
            base = "5h";
        } else if (StringsKt.startsWith$default(n, "seven_day", false, 2, (Object) null) || StringsKt.startsWith$default(n, "7d", false, 2, (Object) null)) {
            base = "7d";
        } else {
            base = n;
        }
        if (Intrinsics.areEqual(base, "5h")) {
            duration = 18000L;
        } else {
            duration = Intrinsics.areEqual(base, "7d") ? 604800L : null;
        }
        if (family != null) {
            return new WindowSpec("model:" + family, base, duration, new QuotaPoolBinding.Target.ModelFamily("claude-" + family + ProxyConfig.MATCH_ALL_SCHEMES), QuotaPoolBinding.Evidence.explicitUpstream);
        }
        if (StringsKt.contains$default((CharSequence) n, (CharSequence) "oauth_apps", false, 2, (Object) null)) {
            return new WindowSpec("product:oauth_apps", base, duration, new QuotaPoolBinding.Target.Product("oauth_apps"), QuotaPoolBinding.Evidence.explicitUpstream);
        }
        return new WindowSpec("subscription", base, duration, QuotaPoolBinding.Target.Subject.INSTANCE, QuotaPoolBinding.Evidence.assumedSubjectWide);
    }

    public final BigDecimal fraction(BigDecimal value, boolean isPercent) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!isPercent && value.compareTo(new BigDecimal(2)) <= 0) {
            return value;
        }
        BigDecimal bigDecimalDivide = value.divide(new BigDecimal(100));
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
        return QuotaModelsKt.canonical(bigDecimalDivide);
    }

    public static /* synthetic */ UpstreamQuotaSnapshot parseUsage$default(ClaudeSubscriptionQuotaAdapter claudeSubscriptionQuotaAdapter, byte[] bArr, QuotaSubjectID quotaSubjectID, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "claude.oauth-usage";
        }
        return claudeSubscriptionQuotaAdapter.parseUsage(bArr, quotaSubjectID, str, j);
    }

    public final UpstreamQuotaSnapshot parseUsage(byte[] data, QuotaSubjectID subjectId, String adapterId2, long now) throws QuotaFetchError {
        BigDecimal u;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        JsonObject obj = QuotaHttp.INSTANCE.jsonObject(data, ENDPOINT);
        QuotaProvenance prov = new QuotaProvenance(QuotaSource.providerDashboardAPI, QuotaConfidence.observedClient, adapterId2, ENDPOINT, (String) null, 16, (DefaultConstructorMarker) null);
        List windows = new ArrayList();
        for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (StringsKt.startsWith$default(key, "five_hour", false, 2, (Object) null) || StringsKt.startsWith$default(key, "seven_day", false, 2, (Object) null)) {
                JsonObject w = value instanceof JsonObject ? (JsonObject) value : null;
                if (w != null && (u = QuotaAdaptersKt.dec(w, "utilization")) != null) {
                    WindowSpec spec = spec(key);
                    String p0 = QuotaAdaptersKt.str(w, "resets_at");
                    Long resets = p0 != null ? parseIsoDate(p0) : null;
                    windows.add(TuplesKt.to(spec, new QuotaWindow(spec.getWindowId(), spec.getDurationSeconds(), (QuotaWindow.CalendarPeriod) null, true, (QuotaAmounts) null, fraction(u, true), (BigDecimal) null, resets, now, prov, 84, (DefaultConstructorMarker) null)));
                }
            }
        }
        if (windows.isEmpty()) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no usage windows in api.anthropic.com/api/oauth/usage", null, null, 12, null);
        }
        return snapshot(windows, subjectId, prov, null, now);
    }

    public static /* synthetic */ UpstreamQuotaSnapshot parseHeaders$default(ClaudeSubscriptionQuotaAdapter claudeSubscriptionQuotaAdapter, Map map, QuotaSubjectID quotaSubjectID, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "claude.oauth-usage";
        }
        return claudeSubscriptionQuotaAdapter.parseHeaders(map, quotaSubjectID, str, j);
    }

    public final UpstreamQuotaSnapshot parseHeaders(Map<String, String> headers, QuotaSubjectID subjectId, String adapterId2, long now) {
        QuotaPool.Verdict verdict;
        Long resets;
        String string;
        Double doubleOrNull;
        Object answer$iv;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        Map byWindow = new LinkedHashMap();
        String overallStatus = null;
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String rawKey = entry.getKey();
            String value = entry.getValue();
            String key = rawKey.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(key, "toLowerCase(...)");
            int i = 2;
            if (StringsKt.startsWith$default(key, HEADER_PREFIX, false, 2, (Object) null)) {
                String rest = StringsKt.removePrefix(key, (CharSequence) HEADER_PREFIX);
                if (Intrinsics.areEqual(rest, NotificationCompat.CATEGORY_STATUS)) {
                    String lowerCase = value.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    overallStatus = lowerCase;
                } else {
                    for (String field : CollectionsKt.listOf((Object[]) new String[]{"utilization", "reset", NotificationCompat.CATEGORY_STATUS})) {
                        if (StringsKt.endsWith$default(rest, "-" + field, false, i, (Object) null)) {
                            String window = StringsKt.dropLast(rest, field.length() + 1);
                            Map $this$getOrPut$iv = byWindow;
                            Object value$iv = $this$getOrPut$iv.get(window);
                            if (value$iv == null) {
                                answer$iv = new LinkedHashMap();
                                $this$getOrPut$iv.put(window, answer$iv);
                            } else {
                                answer$iv = value$iv;
                            }
                            ((Map) answer$iv).put(field, value);
                            i = 2;
                        } else {
                            i = 2;
                        }
                    }
                }
            }
        }
        QuotaProvenance prov = new QuotaProvenance(QuotaSource.officialHeaders, QuotaConfidence.observedClient, adapterId2, "response headers", (String) null, 16, (DefaultConstructorMarker) null);
        List windows = new ArrayList();
        for (Map.Entry entry2 : byWindow.entrySet()) {
            String name = (String) entry2.getKey();
            Map fields = (Map) entry2.getValue();
            BigDecimal u = QuotaDecimalParser.INSTANCE.parseString((String) fields.get("utilization"));
            if (u != null) {
                WindowSpec spec = spec(name);
                String str = (String) fields.get("reset");
                if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) {
                    resets = null;
                } else {
                    double it = doubleOrNull.doubleValue();
                    resets = Long.valueOf((long) (((double) 1000) * it));
                }
                windows.add(TuplesKt.to(spec, new QuotaWindow(spec.getWindowId(), spec.getDurationSeconds(), (QuotaWindow.CalendarPeriod) null, true, (QuotaAmounts) null, fraction(u, false), (BigDecimal) null, resets, now, prov, 84, (DefaultConstructorMarker) null)));
            }
        }
        if (windows.isEmpty()) {
            return null;
        }
        if (overallStatus != null) {
            switch (overallStatus) {
                case "allowed_warning":
                    verdict = QuotaPool.Verdict.warning;
                    break;
                case "allowed":
                    verdict = QuotaPool.Verdict.allowed;
                    break;
                case "rejected":
                    verdict = QuotaPool.Verdict.rejected;
                    break;
                default:
                    verdict = null;
                    break;
            }
        } else {
            verdict = null;
        }
        return snapshot(windows, subjectId, prov, verdict, now);
    }

    private final UpstreamQuotaSnapshot snapshot(List<Pair<WindowSpec, QuotaWindow>> windows, QuotaSubjectID subjectId, QuotaProvenance provenance, QuotaPool.Verdict verdict, long now) {
        LinkedHashMap pools = new LinkedHashMap();
        List bindings = new ArrayList();
        List<Pair<WindowSpec, QuotaWindow>> $this$sortedBy$iv = windows;
        for (Pair pair : CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.quota.ClaudeSubscriptionQuotaAdapter$snapshot$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it = (Pair) t;
                Pair it2 = (Pair) t2;
                return ComparisonsKt.compareValues(((QuotaWindow) it.getSecond()).getId(), ((QuotaWindow) it2.getSecond()).getId());
            }
        })) {
            WindowSpec spec = (WindowSpec) pair.component1();
            QuotaWindow window = (QuotaWindow) pair.component2();
            QuotaPoolKey key = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, spec.getPoolFamily(), null, 4, null);
            QuotaPool existing = (QuotaPool) pools.get(key);
            if (existing == null) {
                pools.put(key, new QuotaPool(key, subjectId, QuotaPool.Kind.usageWindow, (QuotaUnit) QuotaUnit.PercentOnly.INSTANCE, Intrinsics.areEqual(spec.getPoolFamily(), "subscription") ? "Claude subscription" : spec.getPoolFamily(), (QuotaAmounts) null, CollectionsKt.listOf(window), Intrinsics.areEqual(spec.getPoolFamily(), "subscription") ? verdict : null, false, provenance, now, 288, (DefaultConstructorMarker) null));
                bindings.add(new QuotaPoolBinding(key, spec.getTarget(), spec.getEvidence()));
            } else {
                pools.put(key, existing.copy((2011 & 1) != 0 ? existing.id : null, (2011 & 2) != 0 ? existing.subjectId : null, (2011 & 4) != 0 ? existing.kind : null, (2011 & 8) != 0 ? existing.unit : null, (2011 & 16) != 0 ? existing.vendorLabel : null, (2011 & 32) != 0 ? existing.amounts : null, (2011 & 64) != 0 ? existing.windows : CollectionsKt.plus((Collection<? extends QuotaWindow>) existing.getWindows(), window), (2011 & 128) != 0 ? existing.verdict : null, (2011 & 256) != 0 ? existing.unlimited : false, (2011 & 512) != 0 ? existing.provenance : null, (2011 & 1024) != 0 ? existing.observedAt : 0L));
            }
        }
        Iterable iterableValues = pools.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$sortedBy$iv2 = iterableValues;
        return new UpstreamQuotaSnapshot(subjectId, provenance, now, (Long) null, (QuotaPlan) null, CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.openminis.app.quota.ClaudeSubscriptionQuotaAdapter$snapshot$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                QuotaPool it = (QuotaPool) t;
                QuotaPool it2 = (QuotaPool) t2;
                return ComparisonsKt.compareValues(it.getId().getRawValue(), it2.getId().getRawValue());
            }
        }), bindings, (Boolean) null, 152, (DefaultConstructorMarker) null);
    }

    public final Long parseIsoDate(String s) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            Result.Companion companion = Result.INSTANCE;
            ClaudeSubscriptionQuotaAdapter claudeSubscriptionQuotaAdapter = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Long.valueOf(OffsetDateTime.parse(s).toInstant().toEpochMilli()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Long l = (Long) objM13175constructorimpl;
        if (l != null) {
            return l;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ClaudeSubscriptionQuotaAdapter claudeSubscriptionQuotaAdapter2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(Long.valueOf(Instant.parse(s).toEpochMilli()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        return (Long) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
    }
}

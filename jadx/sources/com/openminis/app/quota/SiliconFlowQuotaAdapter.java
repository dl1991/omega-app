package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005JA\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u0010$R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006%"}, d2 = {"Lcom/openminis/app/quota/SiliconFlowQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "<init>", "()V", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "hosts", "", "getHosts", "()Ljava/util/List;", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currencyForHost", "host", "parse", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "data", "", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", MainScreenWatch.KEY_NOW, "", "clockOffset", "([BLjava/lang/String;Lcom/openminis/app/quota/QuotaSubjectID;Ljava/lang/String;JLjava/lang/Long;)Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiliconFlowQuotaAdapter implements ProviderQuotaAdapter {
    public static final SiliconFlowQuotaAdapter INSTANCE = new SiliconFlowQuotaAdapter();
    private static final String adapterId = "siliconflow.userinfo";
    private static final QuotaVendor vendor = QuotaVendor.siliconFlow;
    private static final List<String> hosts = CollectionsKt.listOf(new String[]{"api.siliconflow.cn", "api.siliconflow.com"});
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.quota.SiliconFlowQuotaAdapter$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.SiliconFlowQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0, 0, 0}, l = {506}, m = "fetch", n = {"this", "ctx", "host", "endpoint"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SiliconFlowQuotaAdapter.this.fetch(null, (Continuation) this);
        }
    }

    private SiliconFlowQuotaAdapter() {
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public String getAdapterId() {
        return adapterId;
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public QuotaVendor getVendor() {
        return vendor;
    }

    public final List<String> getHosts() {
        return hosts;
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public QuotaCapability capability(QuotaInstanceDescriptor d) {
        Intrinsics.checkNotNullParameter(d, "d");
        return QuotaCapability.Companion.activeQuery$default(QuotaCapability.INSTANCE, null, null, 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public Object fetch(QuotaFetchContext ctx, Continuation<? super QuotaFetchOutcome> continuation) throws QuotaFetchError {
        AnonymousClass1 anonymousClass1;
        String endpoint;
        Object obj;
        SiliconFlowQuotaAdapter siliconFlowQuotaAdapter;
        QuotaFetchContext ctx2;
        String host;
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
                String host2 = QuotaAdaptersKt.vendorHost(ctx.getDescriptor(), hosts);
                endpoint = host2 + "/v1/user/info";
                String credential = ctx.getCredential();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = host2;
                anonymousClass1.L$3 = endpoint;
                anonymousClass1.label = 1;
                obj = QuotaHttpTransport.DefaultImpls.get$default(ctx.getTransport(), "https://" + endpoint, credential, null, anonymousClass1, 4, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                siliconFlowQuotaAdapter = this;
                ctx2 = ctx;
                host = host2;
                break;
                break;
            case 1:
                String endpoint2 = (String) anonymousClass1.L$3;
                host = (String) anonymousClass1.L$2;
                ctx2 = (QuotaFetchContext) anonymousClass1.L$1;
                siliconFlowQuotaAdapter = (SiliconFlowQuotaAdapter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                endpoint = endpoint2;
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QuotaHttpResponse r = (QuotaHttpResponse) obj;
        QuotaFetchError it = QuotaHttp.INSTANCE.error(r, endpoint, ctx2.getNow());
        if (it != null) {
            throw it;
        }
        UpstreamQuotaSnapshot snap = siliconFlowQuotaAdapter.parse(r.getBody(), host, ctx2.getSubjectId(), siliconFlowQuotaAdapter.getAdapterId(), ctx2.getNow(), QuotaHttp.INSTANCE.clockOffset(r, ctx2.getNow()));
        return new QuotaFetchOutcome(snap, true, null, null, null, 28, null);
    }

    public final String currencyForHost(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return StringsKt.endsWith$default(host, ".com", false, 2, (Object) null) ? "USD" : "CNY";
    }

    public static /* synthetic */ UpstreamQuotaSnapshot parse$default(SiliconFlowQuotaAdapter siliconFlowQuotaAdapter, byte[] bArr, String str, QuotaSubjectID quotaSubjectID, String str2, long j, Long l, int i, Object obj) {
        String str3;
        Long l2;
        if ((i & 8) == 0) {
            str3 = str2;
        } else {
            str3 = "siliconflow.userinfo";
        }
        if ((i & 32) == 0) {
            l2 = l;
        } else {
            l2 = null;
        }
        return siliconFlowQuotaAdapter.parse(bArr, str, quotaSubjectID, str3, j, l2);
    }

    public final UpstreamQuotaSnapshot parse(byte[] data, String host, QuotaSubjectID subjectId, String adapterId2, long now, Long clockOffset) throws QuotaFetchError {
        BigDecimal total;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        String endpoint = host + "/v1/user/info";
        JsonObject obj = QuotaHttp.INSTANCE.jsonObject(data, endpoint);
        JsonObject d = QuotaAdaptersKt.obj(obj, "data");
        if (d == null || (total = QuotaAdaptersKt.dec(d, "totalBalance")) == null) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "missing data.totalBalance", null, null, 12, null);
        }
        List parts = new ArrayList();
        BigDecimal it = QuotaAdaptersKt.dec(d, "chargeBalance");
        if (it != null) {
            parts.add(new QuotaAmounts.Part(QuotaAmounts.Role.ToppedUp.INSTANCE, it, (Long) null, 4, (DefaultConstructorMarker) null));
        }
        BigDecimal it2 = QuotaAdaptersKt.dec(d, "balance");
        if (it2 != null) {
            parts.add(new QuotaAmounts.Part(QuotaAmounts.Role.Granted.INSTANCE, it2, (Long) null, 4, (DefaultConstructorMarker) null));
        }
        String cur = currencyForHost(host);
        QuotaPoolKey key = QuotaPoolKey.INSTANCE.of(subjectId, "balance", cur);
        QuotaProvenance prov = QuotaAdaptersKt.officialProvenance(adapterId2, endpoint);
        QuotaPool pool = new QuotaPool(key, subjectId, QuotaPool.Kind.prepaidBalance, (QuotaUnit) new QuotaUnit.Currency(cur), cur + " balance", new QuotaAmounts((BigDecimal) null, (BigDecimal) null, total, parts, 3, (DefaultConstructorMarker) null), (List) null, (QuotaPool.Verdict) null, false, prov, now, 448, (DefaultConstructorMarker) null);
        return new UpstreamQuotaSnapshot(subjectId, prov, now, clockOffset, (QuotaPlan) null, CollectionsKt.listOf(pool), CollectionsKt.listOf(QuotaAdaptersKt.accountWideBinding(key)), (Boolean) null, 144, (DefaultConstructorMarker) null);
    }
}

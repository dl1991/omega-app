package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J9\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/openminis/app/quota/DeepSeekQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "<init>", "()V", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "ENDPOINT", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "data", "", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", MainScreenWatch.KEY_NOW, "", "clockOffset", "([BLcom/openminis/app/quota/QuotaSubjectID;Ljava/lang/String;JLjava/lang/Long;)Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepSeekQuotaAdapter implements ProviderQuotaAdapter {
    public static final int $stable = 0;
    public static final String ENDPOINT = "api.deepseek.com/user/balance";
    public static final DeepSeekQuotaAdapter INSTANCE = new DeepSeekQuotaAdapter();
    private static final String adapterId = "deepseek.balance";
    private static final QuotaVendor vendor = QuotaVendor.deepSeek;

    /* JADX INFO: renamed from: com.openminis.app.quota.DeepSeekQuotaAdapter$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.DeepSeekQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0}, l = {387}, m = "fetch", n = {"this", "ctx"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeepSeekQuotaAdapter.this.fetch(null, (Continuation) this);
        }
    }

    private DeepSeekQuotaAdapter() {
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
        return QuotaCapability.Companion.activeQuery$default(QuotaCapability.INSTANCE, null, null, 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public Object fetch(QuotaFetchContext quotaFetchContext, Continuation<? super QuotaFetchOutcome> continuation) throws QuotaFetchError {
        AnonymousClass1 anonymousClass1;
        QuotaFetchContext ctx;
        Object obj;
        DeepSeekQuotaAdapter deepSeekQuotaAdapter;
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
                ctx = quotaFetchContext;
                QuotaHttpTransport transport = ctx.getTransport();
                String credential = ctx.getCredential();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.label = 1;
                obj = QuotaHttpTransport.DefaultImpls.get$default(transport, "https://api.deepseek.com/user/balance", credential, null, anonymousClass1, 4, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deepSeekQuotaAdapter = this;
                break;
                break;
            case 1:
                QuotaFetchContext ctx2 = (QuotaFetchContext) anonymousClass1.L$1;
                deepSeekQuotaAdapter = (DeepSeekQuotaAdapter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ctx = ctx2;
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QuotaHttpResponse r = (QuotaHttpResponse) obj;
        QuotaFetchError it = QuotaHttp.INSTANCE.error(r, ENDPOINT, ctx.getNow());
        if (it != null) {
            throw it;
        }
        UpstreamQuotaSnapshot snap = deepSeekQuotaAdapter.parse(r.getBody(), ctx.getSubjectId(), deepSeekQuotaAdapter.getAdapterId(), ctx.getNow(), QuotaHttp.INSTANCE.clockOffset(r, ctx.getNow()));
        return new QuotaFetchOutcome(snap, true, null, null, null, 28, null);
    }

    public static /* synthetic */ UpstreamQuotaSnapshot parse$default(DeepSeekQuotaAdapter deepSeekQuotaAdapter, byte[] bArr, QuotaSubjectID quotaSubjectID, String str, long j, Long l, int i, Object obj) {
        String str2;
        Long l2;
        if ((i & 4) == 0) {
            str2 = str;
        } else {
            str2 = "deepseek.balance";
        }
        if ((i & 16) == 0) {
            l2 = l;
        } else {
            l2 = null;
        }
        return deepSeekQuotaAdapter.parse(bArr, quotaSubjectID, str2, j, l2);
    }

    public final UpstreamQuotaSnapshot parse(byte[] data, QuotaSubjectID subjectId, String adapterId2, long now, Long clockOffset) throws QuotaFetchError {
        QuotaSubjectID quotaSubjectID = subjectId;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(quotaSubjectID, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        JsonObject obj = QuotaHttp.INSTANCE.jsonObject(data, ENDPOINT);
        Collection<JsonElement> collectionArr = QuotaAdaptersKt.arr(obj, "balance_infos");
        if (collectionArr == null) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "missing balance_infos", null, null, 12, null);
        }
        Boolean available = QuotaAdaptersKt.bool(obj, "is_available");
        QuotaProvenance prov = QuotaAdaptersKt.officialProvenance(adapterId2, ENDPOINT);
        List pools = new ArrayList();
        for (JsonElement element : collectionArr) {
            JsonObject info = QuotaAdaptersKt.asObject(element);
            if (info != null) {
                String str = QuotaAdaptersKt.str(info, "currency");
                if (str != null) {
                    String it = str.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(it, "toUpperCase(...)");
                    if (it != null) {
                        if (!(it.length() > 0)) {
                            it = null;
                        }
                        if (it != null) {
                            String currency = it;
                            BigDecimal total = QuotaAdaptersKt.dec(info, "total_balance");
                            List parts = new ArrayList();
                            BigDecimal it2 = QuotaAdaptersKt.dec(info, "granted_balance");
                            if (it2 != null) {
                                parts.add(new QuotaAmounts.Part(QuotaAmounts.Role.Granted.INSTANCE, it2, (Long) null, 4, (DefaultConstructorMarker) null));
                            }
                            BigDecimal it3 = QuotaAdaptersKt.dec(info, "topped_up_balance");
                            if (it3 != null) {
                                parts.add(new QuotaAmounts.Part(QuotaAmounts.Role.ToppedUp.INSTANCE, it3, (Long) null, 4, (DefaultConstructorMarker) null));
                            }
                            if (total != null || !parts.isEmpty()) {
                                QuotaPoolKey key = QuotaPoolKey.INSTANCE.of(quotaSubjectID, "balance", currency);
                                List list = pools;
                                QuotaPool.Kind kind = QuotaPool.Kind.prepaidBalance;
                                QuotaUnit.Currency currency2 = new QuotaUnit.Currency(currency);
                                list.add(new QuotaPool(key, subjectId, kind, (QuotaUnit) currency2, currency + " balance", new QuotaAmounts((BigDecimal) null, (BigDecimal) null, total, parts, 3, (DefaultConstructorMarker) null), (List) null, available != null ? available.booleanValue() ? QuotaPool.Verdict.allowed : QuotaPool.Verdict.rejected : null, false, prov, now, 320, (DefaultConstructorMarker) null));
                                quotaSubjectID = subjectId;
                                obj = obj;
                            }
                        }
                    }
                }
                quotaSubjectID = subjectId;
                obj = obj;
            }
        }
        if (pools.isEmpty() && !collectionArr.isEmpty()) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no readable balance_infos", null, null, 12, null);
        }
        List $this$map$iv = pools;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(QuotaAdaptersKt.accountWideBinding(((QuotaPool) item$iv$iv).getId()));
        }
        return new UpstreamQuotaSnapshot(subjectId, prov, now, clockOffset, (QuotaPlan) null, pools, (List) destination$iv$iv, available, 16, (DefaultConstructorMarker) null);
    }
}

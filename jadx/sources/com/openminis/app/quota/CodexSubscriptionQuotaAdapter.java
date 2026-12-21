package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#J6\u0010$\u001a\u0004\u0018\u00010\u001d2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/quota/CodexSubscriptionQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "<init>", "()V", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "ENDPOINT", "HEADER_PREFIX", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "windowId", "minutes", "", "HUNDRED", "Ljava/math/BigDecimal;", "parseUsage", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "data", "", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", MainScreenWatch.KEY_NOW, "", "parseHeaders", "headers", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CodexSubscriptionQuotaAdapter implements ProviderQuotaAdapter {
    public static final String ENDPOINT = "chatgpt.com/backend-api/wham/usage";
    public static final String HEADER_PREFIX = "x-codex-";
    public static final CodexSubscriptionQuotaAdapter INSTANCE = new CodexSubscriptionQuotaAdapter();
    private static final String adapterId = "codex.wham-usage";
    private static final QuotaVendor vendor = QuotaVendor.codexSubscription;
    private static final BigDecimal HUNDRED = new BigDecimal(100);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.quota.CodexSubscriptionQuotaAdapter$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.CodexSubscriptionQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0}, l = {952}, m = "fetch", n = {"this", "ctx"}, s = {"L$0", "L$1"})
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
            return CodexSubscriptionQuotaAdapter.this.fetch(null, (Continuation) this);
        }
    }

    private CodexSubscriptionQuotaAdapter() {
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
        CodexSubscriptionQuotaAdapter codexSubscriptionQuotaAdapter;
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
                QuotaHttpTransport transport = ctx.getTransport();
                String credential = ctx.getCredential();
                Map<String, String> extraHeaders = ctx.getExtraHeaders();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.label = 1;
                obj = transport.get("https://chatgpt.com/backend-api/wham/usage", credential, extraHeaders, anonymousClass1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                codexSubscriptionQuotaAdapter = this;
                ctx2 = ctx;
                break;
                break;
            case 1:
                ctx2 = (QuotaFetchContext) anonymousClass1.L$1;
                CodexSubscriptionQuotaAdapter codexSubscriptionQuotaAdapter2 = (CodexSubscriptionQuotaAdapter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                codexSubscriptionQuotaAdapter = codexSubscriptionQuotaAdapter2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QuotaHttpResponse r = (QuotaHttpResponse) obj;
        QuotaFetchError it = QuotaHttp.INSTANCE.error(r, ENDPOINT, ctx2.getNow());
        if (it != null) {
            throw it;
        }
        return new QuotaFetchOutcome(codexSubscriptionQuotaAdapter.parseUsage(r.getBody(), ctx2.getSubjectId(), codexSubscriptionQuotaAdapter.getAdapterId(), ctx2.getNow()), true, null, null, null, 28, null);
    }

    public final String windowId(int minutes) {
        if (minutes == 300) {
            return "5h";
        }
        if (minutes == 10080) {
            return "7d";
        }
        if (minutes % 1440 == 0) {
            return (minutes / 1440) + "d";
        }
        if (minutes % 60 != 0) {
            return minutes + "m";
        }
        return (minutes / 60) + "h";
    }

    public static /* synthetic */ UpstreamQuotaSnapshot parseUsage$default(CodexSubscriptionQuotaAdapter codexSubscriptionQuotaAdapter, byte[] bArr, QuotaSubjectID quotaSubjectID, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "codex.wham-usage";
        }
        return codexSubscriptionQuotaAdapter.parseUsage(bArr, quotaSubjectID, str, j);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x02a7  */
    public final UpstreamQuotaSnapshot parseUsage(byte[] data, QuotaSubjectID subjectId, String adapterId2, long now) throws QuotaFetchError {
        boolean z;
        QuotaPlan quotaPlan;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        JsonObject jsonObject = QuotaHttp.INSTANCE.jsonObject(data, ENDPOINT);
        QuotaProvenance quotaProvenance = new QuotaProvenance(QuotaSource.providerDashboardAPI, QuotaConfidence.observedClient, adapterId2, ENDPOINT, (String) null, 16, (DefaultConstructorMarker) null);
        ArrayList<Group> arrayList = new ArrayList();
        String str = "rate_limit";
        JsonObject jsonObjectObj = QuotaAdaptersKt.obj(jsonObject, "rate_limit");
        if (jsonObjectObj != null) {
            List<QuotaWindow> usage$windows = parseUsage$windows(now, quotaProvenance, jsonObjectObj);
            if (!usage$windows.isEmpty()) {
                arrayList.add(new Group("codex", QuotaPoolBinding.Target.Subject.INSTANCE, QuotaPoolBinding.Evidence.assumedSubjectWide, usage$windows, parseUsage$verdict(jsonObjectObj)));
            }
        }
        List listArr = QuotaAdaptersKt.arr(jsonObject, "additional_rate_limits");
        if (listArr == null) {
            listArr = CollectionsKt.emptyList();
        }
        Iterator it = listArr.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            JsonObject jsonObjectAsObject = QuotaAdaptersKt.asObject((JsonElement) it.next());
            if (jsonObjectAsObject != null) {
                String str2 = QuotaAdaptersKt.str(jsonObjectAsObject, "limit_name");
                if (str2 != null) {
                    String str3 = str2.length() > 0 ? str2 : null;
                    if (str3 != null) {
                        String str4 = str3;
                        JsonObject jsonObjectObj2 = QuotaAdaptersKt.obj(jsonObjectAsObject, str);
                        if (jsonObjectObj2 != null) {
                            List<QuotaWindow> usage$windows2 = parseUsage$windows(now, quotaProvenance, jsonObjectObj2);
                            if (!usage$windows2.isEmpty()) {
                                String strNormalize = QuotaModelKey.INSTANCE.normalize(str4);
                                arrayList.add(new Group("model:" + strNormalize, new QuotaPoolBinding.Target.Model(strNormalize), QuotaPoolBinding.Evidence.explicitUpstream, usage$windows2, parseUsage$verdict(jsonObjectObj2)));
                                it = it;
                                str = str;
                            }
                        }
                    }
                }
                it = it;
                str = str;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Group group : arrayList) {
            QuotaPoolKey quotaPoolKeyOf$default = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, group.getFamily(), null, 4, null);
            QuotaProvenance quotaProvenance2 = quotaProvenance;
            arrayList2.add(new QuotaPool(quotaPoolKeyOf$default, subjectId, QuotaPool.Kind.usageWindow, (QuotaUnit) QuotaUnit.PercentOnly.INSTANCE, Intrinsics.areEqual(group.getFamily(), "codex") ? "ChatGPT subscription" : group.getFamily(), (QuotaAmounts) null, (List) group.getWindows(), group.getVerdict(), false, quotaProvenance2, now, 288, (DefaultConstructorMarker) null));
            arrayList3.add(new QuotaPoolBinding(quotaPoolKeyOf$default, group.getTarget(), group.getEvidence()));
            z = z;
            quotaProvenance = quotaProvenance2;
            jsonObject = jsonObject;
        }
        boolean z2 = z;
        QuotaProvenance quotaProvenance3 = quotaProvenance;
        JsonObject jsonObject2 = jsonObject;
        JsonObject jsonObjectObj3 = QuotaAdaptersKt.obj(jsonObject2, "credits");
        if (jsonObjectObj3 != null) {
            if (!Intrinsics.areEqual(QuotaAdaptersKt.bool(jsonObjectObj3, "has_credits"), Boolean.valueOf(z2))) {
                jsonObjectObj3 = null;
            }
            if (jsonObjectObj3 != null) {
                JsonObject jsonObject3 = jsonObjectObj3;
                boolean zAreEqual = Intrinsics.areEqual(QuotaAdaptersKt.bool(jsonObject3, "unlimited"), Boolean.valueOf(z2));
                BigDecimal bigDecimalDec = QuotaAdaptersKt.dec(jsonObject3, "balance");
                if (bigDecimalDec != null || zAreEqual) {
                    QuotaPoolKey quotaPoolKeyOf$default2 = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "credits", null, 4, null);
                    arrayList2.add(new QuotaPool(quotaPoolKeyOf$default2, subjectId, QuotaPool.Kind.prepaidBalance, new QuotaUnit.Credits((String) null, z2 ? 1 : 0, (DefaultConstructorMarker) null), "Credits", bigDecimalDec != null ? new QuotaAmounts((BigDecimal) null, (BigDecimal) null, bigDecimalDec, (List) null, 11, (DefaultConstructorMarker) null) : null, (List) null, (QuotaPool.Verdict) null, zAreEqual, quotaProvenance3, now, 192, (DefaultConstructorMarker) null));
                    arrayList3.add(new QuotaPoolBinding(quotaPoolKeyOf$default2, QuotaPoolBinding.Target.Subject.INSTANCE, QuotaPoolBinding.Evidence.assumedSubjectWide));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no rate_limit windows in chatgpt.com/backend-api/wham/usage", null, null, 12, null);
        }
        String str5 = QuotaAdaptersKt.str(jsonObject2, "plan_type");
        if (str5 != null) {
            String str6 = null;
            quotaPlan = new QuotaPlan(str5, str6, 2, (DefaultConstructorMarker) str6);
        } else {
            quotaPlan = null;
        }
        return new UpstreamQuotaSnapshot(subjectId, quotaProvenance3, now, (Long) null, quotaPlan, arrayList2, arrayList3, (Boolean) null, 136, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Multi-variable type inference failed */
    private static final List<QuotaWindow> parseUsage$windows(long $now, QuotaProvenance prov, JsonObject rateLimit) {
        Iterable $this$mapNotNull$iv;
        Iterable $this$mapNotNullTo$iv$iv;
        int $i$f$mapNotNullTo;
        Iterable $this$forEach$iv$iv$iv;
        String strWindowId;
        BigDecimal it;
        Long lValueOf;
        Iterable $this$mapNotNull$iv2 = CollectionsKt.listOf(new String[]{"primary_window", "secondary_window"});
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv2;
        int $i$f$mapNotNullTo2 = 0;
        Iterable $this$forEach$iv$iv$iv2 = $this$mapNotNullTo$iv$iv2;
        for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv2) {
            String key = (String) element$iv$iv$iv;
            JsonObject w = QuotaAdaptersKt.obj(rateLimit, key);
            Object quotaWindow = null;
            if (w == null) {
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
            } else {
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                BigDecimal used = QuotaAdaptersKt.dec(w, "used_percent");
                if (used == null) {
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                    $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
                } else {
                    BigDecimal bigDecimalDec = QuotaAdaptersKt.dec(w, "limit_window_seconds");
                    Long seconds = bigDecimalDec != null ? Long.valueOf(bigDecimalDec.longValue()) : null;
                    if (seconds != null) {
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                        $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                        $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
                        strWindowId = INSTANCE.windowId((int) (seconds.longValue() / ((long) 60)));
                        if (strWindowId == null) {
                        }
                        String id = strWindowId;
                        it = QuotaAdaptersKt.dec(w, "reset_at");
                        if (it != null) {
                            lValueOf = Long.valueOf((long) (((double) 1000) * it.doubleValue()));
                        } else {
                            BigDecimal it2 = QuotaAdaptersKt.dec(w, "reset_after_seconds");
                            lValueOf = it2 != null ? Long.valueOf($now + ((long) (((double) 1000) * it2.doubleValue()))) : null;
                        }
                        BigDecimal bigDecimalDivide = used.divide(HUNDRED);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
                        quotaWindow = new QuotaWindow(id, seconds, (QuotaWindow.CalendarPeriod) null, true, (QuotaAmounts) null, QuotaModelsKt.canonical(bigDecimalDivide), (BigDecimal) null, lValueOf, $now, prov, 84, (DefaultConstructorMarker) null);
                    } else {
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                        $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                        $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
                    }
                    strWindowId = Intrinsics.areEqual(key, "primary_window") ? "primary" : "secondary";
                    String id2 = strWindowId;
                    it = QuotaAdaptersKt.dec(w, "reset_at");
                    if (it != null) {
                        lValueOf = Long.valueOf((long) (((double) 1000) * it.doubleValue()));
                    } else {
                        BigDecimal it3 = QuotaAdaptersKt.dec(w, "reset_after_seconds");
                        lValueOf = it3 != null ? Long.valueOf($now + ((long) (((double) 1000) * it3.doubleValue()))) : null;
                    }
                    BigDecimal bigDecimalDivide2 = used.divide(HUNDRED);
                    Intrinsics.checkNotNullExpressionValue(bigDecimalDivide2, "divide(...)");
                    quotaWindow = new QuotaWindow(id2, seconds, (QuotaWindow.CalendarPeriod) null, true, (QuotaAmounts) null, QuotaModelsKt.canonical(bigDecimalDivide2), (BigDecimal) null, lValueOf, $now, prov, 84, (DefaultConstructorMarker) null);
                }
            }
            if (quotaWindow != null) {
                Object it$iv$iv = quotaWindow;
                destination$iv$iv.add(it$iv$iv);
            }
            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv;
        }
        return (List) destination$iv$iv;
    }

    private static final QuotaPool.Verdict parseUsage$verdict(JsonObject rateLimit) {
        if (Intrinsics.areEqual(QuotaAdaptersKt.bool(rateLimit, "limit_reached"), true) || Intrinsics.areEqual(QuotaAdaptersKt.bool(rateLimit, "allowed"), false)) {
            return QuotaPool.Verdict.rejected;
        }
        if (Intrinsics.areEqual(QuotaAdaptersKt.bool(rateLimit, "allowed"), true)) {
            return QuotaPool.Verdict.allowed;
        }
        return null;
    }

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JH\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"com/openminis/app/quota/CodexSubscriptionQuotaAdapter$parseUsage$Group", "", "family", "", "target", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "evidence", "Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "windows", "", "Lcom/openminis/app/quota/QuotaWindow;", "verdict", "Lcom/openminis/app/quota/QuotaPool$Verdict;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/quota/QuotaPoolBinding$Target;Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;Ljava/util/List;Lcom/openminis/app/quota/QuotaPool$Verdict;)V", "getFamily", "()Ljava/lang/String;", "getTarget", "()Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "getEvidence", "()Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;", "getWindows", "()Ljava/util/List;", "getVerdict", "()Lcom/openminis/app/quota/QuotaPool$Verdict;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/openminis/app/quota/QuotaPoolBinding$Target;Lcom/openminis/app/quota/QuotaPoolBinding$Evidence;Ljava/util/List;Lcom/openminis/app/quota/QuotaPool$Verdict;)Lcom/openminis/app/quota/CodexSubscriptionQuotaAdapter$parseUsage$Group;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Group {
        private final QuotaPoolBinding.Evidence evidence;
        private final String family;
        private final QuotaPoolBinding.Target target;
        private final QuotaPool.Verdict verdict;
        private final List<QuotaWindow> windows;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Group copy$default(Group group, String str, QuotaPoolBinding.Target target, QuotaPoolBinding.Evidence evidence, List list, QuotaPool.Verdict verdict, int i, Object obj) {
            if ((i & 1) != 0) {
                str = group.family;
            }
            if ((i & 2) != 0) {
                target = group.target;
            }
            QuotaPoolBinding.Target target2 = target;
            if ((i & 4) != 0) {
                evidence = group.evidence;
            }
            QuotaPoolBinding.Evidence evidence2 = evidence;
            if ((i & 8) != 0) {
                list = group.windows;
            }
            List list2 = list;
            if ((i & 16) != 0) {
                verdict = group.verdict;
            }
            return group.copy(str, target2, evidence2, list2, verdict);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFamily() {
            return this.family;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final QuotaPoolBinding.Target getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final QuotaPoolBinding.Evidence getEvidence() {
            return this.evidence;
        }

        public final List<QuotaWindow> component4() {
            return this.windows;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final QuotaPool.Verdict getVerdict() {
            return this.verdict;
        }

        public final Group copy(String family, QuotaPoolBinding.Target target, QuotaPoolBinding.Evidence evidence, List<QuotaWindow> windows, QuotaPool.Verdict verdict) {
            Intrinsics.checkNotNullParameter(family, "family");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(evidence, "evidence");
            Intrinsics.checkNotNullParameter(windows, "windows");
            return new Group(family, target, evidence, windows, verdict);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Group)) {
                return false;
            }
            Group group = (Group) other;
            return Intrinsics.areEqual(this.family, group.family) && Intrinsics.areEqual(this.target, group.target) && this.evidence == group.evidence && Intrinsics.areEqual(this.windows, group.windows) && this.verdict == group.verdict;
        }

        public int hashCode() {
            return (((((((this.family.hashCode() * 31) + this.target.hashCode()) * 31) + this.evidence.hashCode()) * 31) + this.windows.hashCode()) * 31) + (this.verdict == null ? 0 : this.verdict.hashCode());
        }

        public String toString() {
            return "Group(family=" + this.family + ", target=" + this.target + ", evidence=" + this.evidence + ", windows=" + this.windows + ", verdict=" + this.verdict + ")";
        }

        public Group(String family, QuotaPoolBinding.Target target, QuotaPoolBinding.Evidence evidence, List<QuotaWindow> list, QuotaPool.Verdict verdict) {
            Intrinsics.checkNotNullParameter(family, "family");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(evidence, "evidence");
            Intrinsics.checkNotNullParameter(list, "windows");
            this.family = family;
            this.target = target;
            this.evidence = evidence;
            this.windows = list;
            this.verdict = verdict;
        }

        public final String getFamily() {
            return this.family;
        }

        public final QuotaPoolBinding.Target getTarget() {
            return this.target;
        }

        public final QuotaPoolBinding.Evidence getEvidence() {
            return this.evidence;
        }

        public final List<QuotaWindow> getWindows() {
            return this.windows;
        }

        public final QuotaPool.Verdict getVerdict() {
            return this.verdict;
        }
    }

    public static /* synthetic */ UpstreamQuotaSnapshot parseHeaders$default(CodexSubscriptionQuotaAdapter codexSubscriptionQuotaAdapter, Map map, QuotaSubjectID quotaSubjectID, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "codex.wham-usage";
        }
        return codexSubscriptionQuotaAdapter.parseHeaders(map, quotaSubjectID, str, j);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01a5  */
    public final UpstreamQuotaSnapshot parseHeaders(Map<String, String> headers, QuotaSubjectID subjectId, String adapterId2, long now) {
        Long reset;
        String string;
        Double doubleOrNull;
        String str;
        String string2;
        Double doubleOrNull2;
        String string3;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
        Iterable $this$associateByTo$iv$iv$iv = headers.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it = (Map.Entry) element$iv$iv$iv;
            String lowerCase = ((String) it.getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            destination$iv$iv.put(lowerCase, it$iv$iv.getValue());
        }
        QuotaProvenance prov = new QuotaProvenance(QuotaSource.officialHeaders, QuotaConfidence.observedClient, adapterId2, "response headers", (String) null, 16, (DefaultConstructorMarker) null);
        List windows = new ArrayList();
        Iterator it2 = CollectionsKt.listOf(new String[]{"primary", "secondary"}).iterator();
        while (true) {
            Long lValueOf = null;
            if (!it2.hasNext()) {
                break;
            }
            String slot = (String) it2.next();
            BigDecimal used = QuotaDecimalParser.INSTANCE.parseString((String) destination$iv$iv.get(HEADER_PREFIX + slot + "-used-percent"));
            if (used != null) {
                String str2 = (String) destination$iv$iv.get(HEADER_PREFIX + slot + "-window-minutes");
                Integer minutes = (str2 == null || (string3 = StringsKt.trim(str2).toString()) == null) ? null : StringsKt.toIntOrNull(string3);
                String str3 = (String) destination$iv$iv.get(HEADER_PREFIX + slot + "-reset-at");
                if (str3 == null || (string2 = StringsKt.trim(str3).toString()) == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(string2)) == null) {
                    String str4 = (String) destination$iv$iv.get(HEADER_PREFIX + slot + "-reset-after-seconds");
                    if (str4 == null || (string = StringsKt.trim(str4).toString()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(string)) == null) {
                        reset = null;
                    } else {
                        double it3 = doubleOrNull.doubleValue();
                        reset = Long.valueOf(now + ((long) (((double) 1000) * it3)));
                    }
                } else {
                    double it4 = doubleOrNull2.doubleValue();
                    reset = Long.valueOf((long) (((double) 1000) * it4));
                }
                List list = windows;
                if (minutes != null) {
                    int p0 = minutes.intValue();
                    String strWindowId = windowId(p0);
                    if (strWindowId != null) {
                        str = strWindowId;
                    }
                    if (minutes != null) {
                        int it5 = minutes.intValue();
                        lValueOf = Long.valueOf(((long) it5) * 60);
                    }
                    Long l = lValueOf;
                    BigDecimal bigDecimalDivide = used.divide(HUNDRED);
                    Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
                    list.add(new QuotaWindow(str, l, (QuotaWindow.CalendarPeriod) null, true, (QuotaAmounts) null, QuotaModelsKt.canonical(bigDecimalDivide), (BigDecimal) null, reset, now, prov, 84, (DefaultConstructorMarker) null));
                }
                str = slot;
                if (minutes != null) {
                    int it6 = minutes.intValue();
                    lValueOf = Long.valueOf(((long) it6) * 60);
                }
                Long l2 = lValueOf;
                BigDecimal bigDecimalDivide2 = used.divide(HUNDRED);
                Intrinsics.checkNotNullExpressionValue(bigDecimalDivide2, "divide(...)");
                list.add(new QuotaWindow(str, l2, (QuotaWindow.CalendarPeriod) null, true, (QuotaAmounts) null, QuotaModelsKt.canonical(bigDecimalDivide2), (BigDecimal) null, reset, now, prov, 84, (DefaultConstructorMarker) null));
            }
        }
        if (windows.isEmpty()) {
            return null;
        }
        QuotaPoolKey key = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "codex", null, 4, null);
        QuotaPool pool = new QuotaPool(key, subjectId, QuotaPool.Kind.usageWindow, (QuotaUnit) QuotaUnit.PercentOnly.INSTANCE, "ChatGPT subscription", (QuotaAmounts) null, windows, (QuotaPool.Verdict) null, false, prov, now, 416, (DefaultConstructorMarker) null);
        return new UpstreamQuotaSnapshot(subjectId, prov, now, (Long) null, (QuotaPlan) null, CollectionsKt.listOf(pool), CollectionsKt.listOf(new QuotaPoolBinding(key, QuotaPoolBinding.Target.Subject.INSTANCE, QuotaPoolBinding.Evidence.assumedSubjectWide)), (Boolean) null, 152, (DefaultConstructorMarker) null);
    }
}

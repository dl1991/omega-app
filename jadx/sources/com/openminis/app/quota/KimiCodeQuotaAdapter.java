package com.openminis.app.quota;

import androidx.autofill.HintConstants;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.provider.MinisUserAgent;
import com.openminis.app.ui.chat.ToolDurationWire;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J2\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u0016\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(J\u0010\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u001a\u001a\u00020+J\u0010\u0010,\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020+J%\u0010-\u001a\u0004\u0018\u00010(2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020+¢\u0006\u0002\u00101J\u001d\u00102\u001a\u0004\u0018\u00010(2\u0006\u0010\u001a\u001a\u00020+2\u0006\u0010'\u001a\u00020(¢\u0006\u0002\u00103J\u0017\u00104\u001a\u0004\u0018\u00010(2\u0006\u00105\u001a\u000206H\u0002¢\u0006\u0002\u00107J\u0015\u00108\u001a\u0004\u0018\u00010(2\u0006\u00109\u001a\u00020\u0005¢\u0006\u0002\u0010:R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006;"}, d2 = {"Lcom/openminis/app/quota/KimiCodeQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "<init>", "()V", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "hosts", "", "getHosts", "()Ljava/util/List;", "userAgent", "Lkotlin/Function0;", "getUserAgent$app_githubDebug", "()Lkotlin/jvm/functions/Function0;", "setUserAgent$app_githubDebug", "(Lkotlin/jvm/functions/Function0;)V", "endpoint", "host", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "data", "", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", MainScreenWatch.KEY_NOW, "", "amounts", "Lcom/openminis/app/quota/QuotaAmounts;", "Lkotlinx/serialization/json/JsonObject;", "label", "durationSeconds", "window", "item", "detail", "(Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;)Ljava/lang/Long;", "resetsAt", "(Lkotlinx/serialization/json/JsonObject;J)Ljava/lang/Long;", "epoch", "n", "", "(D)Ljava/lang/Long;", "parseISO", "raw", "(Ljava/lang/String;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KimiCodeQuotaAdapter implements ProviderQuotaAdapter {
    public static final KimiCodeQuotaAdapter INSTANCE = new KimiCodeQuotaAdapter();
    private static final String adapterId = "kimicode.usages";
    private static final QuotaVendor vendor = QuotaVendor.kimiCode;
    private static final List<String> hosts = CollectionsKt.listOf((Object[]) new String[]{"api.kimi.com", "api.kimi.ai"});
    private static Function0<String> userAgent = new Function0() { // from class: com.openminis.app.quota.KimiCodeQuotaAdapter$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KimiCodeQuotaAdapter.userAgent$lambda$0();
        }
    };
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.quota.KimiCodeQuotaAdapter$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.KimiCodeQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0, 0}, l = {1131}, m = "fetch", n = {"this", "ctx", "endpoint"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KimiCodeQuotaAdapter.this.fetch(null, this);
        }
    }

    private KimiCodeQuotaAdapter() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final String userAgent$lambda$0() {
        return MinisUserAgent.INSTANCE.getDEFAULT();
    }

    public final Function0<String> getUserAgent$app_githubDebug() {
        return userAgent;
    }

    public final void setUserAgent$app_githubDebug(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        userAgent = function0;
    }

    public final String endpoint(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return host + "/coding/v1/usages";
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public QuotaCapability capability(QuotaInstanceDescriptor d) {
        Intrinsics.checkNotNullParameter(d, "d");
        return QuotaCapability.INSTANCE.activeQuery(QuotaSource.providerDashboardAPI, QuotaConfidence.observedClient);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public Object fetch(QuotaFetchContext quotaFetchContext, Continuation<? super QuotaFetchOutcome> continuation) throws QuotaFetchError {
        AnonymousClass1 anonymousClass1;
        KimiCodeQuotaAdapter kimiCodeQuotaAdapter;
        QuotaFetchContext ctx;
        String endpoint;
        Object obj;
        Object objM13175constructorimpl;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                kimiCodeQuotaAdapter = this;
                ctx = quotaFetchContext;
                String host = QuotaAdaptersKt.vendorHost(ctx.getDescriptor(), hosts);
                endpoint = kimiCodeQuotaAdapter.endpoint(host);
                String url = ctx.getEndpointOverride();
                if (url == null) {
                    url = "https://" + endpoint;
                }
                QuotaHttpTransport transport = ctx.getTransport();
                String credential = ctx.getCredential();
                Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to(HttpHeaders.USER_AGENT, userAgent.invoke()));
                anonymousClass2.L$0 = kimiCodeQuotaAdapter;
                anonymousClass2.L$1 = ctx;
                anonymousClass2.L$2 = endpoint;
                anonymousClass2.label = 1;
                obj = transport.get(url, credential, mapMapOf, anonymousClass2);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                String endpoint2 = (String) anonymousClass2.L$2;
                ctx = (QuotaFetchContext) anonymousClass2.L$1;
                kimiCodeQuotaAdapter = (KimiCodeQuotaAdapter) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                endpoint = endpoint2;
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QuotaHttpResponse r = (QuotaHttpResponse) obj;
        QuotaFetchError it = QuotaHttp.INSTANCE.error(r, endpoint, ctx.getNow());
        if (it != null) {
            throw it;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(QuotaHttp.INSTANCE.getJson().parseToJsonElement(StringsKt.decodeToString(r.getBody())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JsonElement it2 = (JsonElement) objM13175constructorimpl;
        String shape = it2 != null ? QuotaResponseShape.INSTANCE.describe(it2) : null;
        UpstreamQuotaSnapshot snap = kimiCodeQuotaAdapter.parse(r.getBody(), endpoint, ctx.getSubjectId(), kimiCodeQuotaAdapter.getAdapterId(), ctx.getNow());
        return new QuotaFetchOutcome(snap, true, null, null, shape, 12, null);
    }

    public static /* synthetic */ UpstreamQuotaSnapshot parse$default(KimiCodeQuotaAdapter kimiCodeQuotaAdapter, byte[] bArr, String str, QuotaSubjectID quotaSubjectID, String str2, long j, int i, Object obj) {
        String str3;
        String str4;
        if ((i & 2) == 0) {
            str3 = str;
        } else {
            str3 = "api.kimi.com/coding/v1/usages";
        }
        if ((i & 8) == 0) {
            str4 = str2;
        } else {
            str4 = "kimicode.usages";
        }
        return kimiCodeQuotaAdapter.parse(bArr, str3, quotaSubjectID, str4, j);
    }

    public final UpstreamQuotaSnapshot parse(byte[] data, String endpoint, QuotaSubjectID subjectId, String adapterId2, long now) throws QuotaFetchError {
        Iterable $this$forEachIndexed$iv;
        QuotaAmounts amounts;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        JsonObject obj = QuotaHttp.INSTANCE.jsonObject(data, endpoint);
        QuotaProvenance prov = new QuotaProvenance(QuotaSource.providerDashboardAPI, QuotaConfidence.observedClient, adapterId2, endpoint, (String) null, 16, (DefaultConstructorMarker) null);
        List windows = new ArrayList();
        HashMap usedIds = new HashMap();
        JsonObject usage = QuotaAdaptersKt.obj(obj, "usage");
        if (usage != null && (amounts = INSTANCE.amounts(usage)) != null) {
            String name = INSTANCE.label(usage);
            windows.add(new QuotaWindow(parse$uniqueId(usedIds, name == null ? "weekly" : name), (Long) null, name == null ? QuotaWindow.CalendarPeriod.week : null, false, amounts, (BigDecimal) null, (BigDecimal) null, INSTANCE.resetsAt(usage, now), now, prov, 96, (DefaultConstructorMarker) null));
        }
        JsonArray jsonArrayArr = QuotaAdaptersKt.arr(obj, "limits");
        if (jsonArrayArr == null) {
            jsonArrayArr = CollectionsKt.emptyList();
        }
        Iterable $this$forEachIndexed$iv2 = jsonArrayArr;
        int $i$f$forEachIndexed = 0;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv2) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement element = (JsonElement) item$iv;
            JsonObject item = QuotaAdaptersKt.asObject(element);
            if (item == null) {
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed;
                obj = obj;
                index$iv2 = index$iv2;
            } else {
                JsonObject detail = QuotaAdaptersKt.obj(item, "detail");
                if (detail == null) {
                    detail = item;
                }
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                QuotaAmounts amounts2 = INSTANCE.amounts(detail);
                if (amounts2 == null) {
                    $i$f$forEachIndexed = $i$f$forEachIndexed;
                    obj = obj;
                    index$iv2 = index$iv2;
                } else {
                    JsonObject window = QuotaAdaptersKt.obj(item, "window");
                    if (window == null) {
                        window = new JsonObject(MapsKt.emptyMap());
                    }
                    Long seconds = INSTANCE.durationSeconds(window, item, detail);
                    String id = INSTANCE.label(item);
                    if (id == null && (id = INSTANCE.label(detail)) == null) {
                        if (seconds != null) {
                            long it = seconds.longValue();
                            id = CodexSubscriptionQuotaAdapter.INSTANCE.windowId((int) (it / ((long) 60)));
                        } else {
                            id = null;
                        }
                        if (id == null) {
                            id = "limit " + (index$iv + 1);
                        }
                    } else {
                        obj = obj;
                        index$iv2 = index$iv2;
                    }
                    windows.add(new QuotaWindow(parse$uniqueId(usedIds, id), seconds, (QuotaWindow.CalendarPeriod) null, seconds != null, amounts2, (BigDecimal) null, (BigDecimal) null, INSTANCE.resetsAt(detail, now), now, prov, 100, (DefaultConstructorMarker) null));
                }
            }
            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            $i$f$forEachIndexed = $i$f$forEachIndexed;
            obj = obj;
            index$iv = index$iv2;
        }
        JsonObject obj2 = obj;
        if (windows.isEmpty()) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no usable usage/limits in " + endpoint + "; shape=" + QuotaResponseShape.INSTANCE.describe(obj2), null, null, 12, null);
        }
        QuotaPoolKey key = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "subscription", null, 4, null);
        QuotaPool pool = new QuotaPool(key, subjectId, QuotaPool.Kind.usageWindow, (QuotaUnit) new QuotaUnit.Custom("Kimi Code usage"), "Kimi Code", (QuotaAmounts) null, windows, (QuotaPool.Verdict) null, false, prov, now, 416, (DefaultConstructorMarker) null);
        return new UpstreamQuotaSnapshot(subjectId, prov, now, (Long) null, (QuotaPlan) null, CollectionsKt.listOf(pool), CollectionsKt.listOf(new QuotaPoolBinding(key, QuotaPoolBinding.Target.Subject.INSTANCE, QuotaPoolBinding.Evidence.assumedSubjectWide)), (Boolean) null, 152, (DefaultConstructorMarker) null);
    }

    private static final String parse$uniqueId(HashMap<String, Integer> map, String id) {
        Integer num = map.get(id);
        int n = (num != null ? num.intValue() : 0) + 1;
        map.put(id, Integer.valueOf(n));
        return n == 1 ? id : id + " #" + n;
    }

    public final QuotaAmounts amounts(JsonObject d) {
        Intrinsics.checkNotNullParameter(d, "d");
        BigDecimal it = QuotaAdaptersKt.dec(d, "limit");
        if (it != null) {
            BigDecimal limit = it.signum() > 0 ? it : null;
            if (limit != null) {
                BigDecimal used = QuotaAdaptersKt.dec(d, "used");
                BigDecimal remaining = QuotaAdaptersKt.dec(d, "remaining");
                if (used == null && remaining == null) {
                    return null;
                }
                if (used != null && used.signum() < 0) {
                    return null;
                }
                if (remaining == null || remaining.signum() >= 0) {
                    return new QuotaAmounts(limit, used, remaining, (List) null, 8, (DefaultConstructorMarker) null);
                }
                return null;
            }
        }
        return null;
    }

    public final String label(JsonObject d) {
        String t;
        String str;
        Intrinsics.checkNotNullParameter(d, "d");
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{HintConstants.AUTOFILL_HINT_NAME, ChatSearchUnits.TITLE, "scope"}).iterator();
        do {
            if (!it.hasNext()) {
                return null;
            }
            String key = (String) it.next();
            String str2 = QuotaAdaptersKt.str(d, key);
            t = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
            str = t;
        } while (str == null || str.length() == 0);
        return StringsKt.take(t, 40);
    }

    public final Long durationSeconds(JsonObject window, JsonObject item, JsonObject detail) {
        double seconds;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(detail, "detail");
        BigDecimal bigDecimalDec = QuotaAdaptersKt.dec(window, ToolDurationWire.KEY);
        if (bigDecimalDec == null && (bigDecimalDec = QuotaAdaptersKt.dec(item, ToolDurationWire.KEY)) == null && (bigDecimalDec = QuotaAdaptersKt.dec(detail, ToolDurationWire.KEY)) == null) {
            return null;
        }
        BigDecimal raw = bigDecimalDec;
        if (raw.signum() <= 0) {
            return null;
        }
        double value = raw.doubleValue();
        String str = QuotaAdaptersKt.str(window, "timeUnit");
        if (str == null && (str = QuotaAdaptersKt.str(item, "timeUnit")) == null) {
            str = QuotaAdaptersKt.str(detail, "timeUnit");
        }
        if (str == null) {
            str = "";
        }
        String unit = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(unit, "toUpperCase(...)");
        if (StringsKt.contains$default((CharSequence) unit, (CharSequence) "MINUTE", false, 2, (Object) null)) {
            seconds = ((double) 60) * value;
        } else if (StringsKt.contains$default((CharSequence) unit, (CharSequence) "HOUR", false, 2, (Object) null)) {
            seconds = ((double) 3600) * value;
        } else {
            seconds = StringsKt.contains$default((CharSequence) unit, (CharSequence) "DAY", false, 2, (Object) null) ? ((double) 86400) * value : value;
        }
        return Long.valueOf(Math.round(seconds));
    }

    public final Long resetsAt(JsonObject d, long now) {
        Intrinsics.checkNotNullParameter(d, "d");
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{"reset_at", "resetAt", "reset_time", "resetTime"}).iterator();
        while (true) {
            if (!it.hasNext()) {
                for (String key : CollectionsKt.listOf((Object[]) new String[]{"reset_in", "resetIn", "ttl", "window"})) {
                    BigDecimal n = QuotaAdaptersKt.dec(d, key);
                    if (n != null) {
                        double seconds = n.doubleValue();
                        if (seconds > 0.0d) {
                            return Long.valueOf(Math.round(((double) 1000) * seconds) + now);
                        }
                    }
                }
                return null;
            }
            String key2 = (String) it.next();
            Object obj = d.get((Object) key2);
            JsonPrimitive v = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (v != null) {
                if (v.getIsString()) {
                    String s = v.getContent();
                    Long iso = parseISO(s);
                    if (iso != null) {
                        return Long.valueOf(iso.longValue());
                    }
                    Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) s).toString());
                    if (doubleOrNull != null) {
                        return INSTANCE.epoch(doubleOrNull.doubleValue());
                    }
                } else {
                    BigDecimal it2 = QuotaDecimalParser.INSTANCE.parse(v);
                    if (it2 != null) {
                        return INSTANCE.epoch(it2.doubleValue());
                    }
                }
            }
        }
    }

    private final Long epoch(double n) {
        if (n <= 0.0d) {
            return null;
        }
        return Long.valueOf(n > 1.0E12d ? Math.round(n) : Math.round(((double) 1000) * n));
    }

    public final Long parseISO(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String s = StringsKt.trim((CharSequence) raw).toString();
        int dot = StringsKt.indexOf$default((CharSequence) s, '.', 0, false, 6, (Object) null);
        if (dot >= 0) {
            int end = dot + 1;
            while (end < s.length() && Character.isDigit(s.charAt(end))) {
                end++;
            }
            String fraction = s.substring(dot + 1, end);
            Intrinsics.checkNotNullExpressionValue(fraction, "substring(...)");
            if (fraction.length() > 3) {
                String strSubstring = s.substring(0, dot + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strTake = StringsKt.take(fraction, 3);
                String strSubstring2 = s.substring(end);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                s = strSubstring + strTake + strSubstring2;
            }
        }
        return ClaudeSubscriptionQuotaAdapter.INSTANCE.parseIsoDate(s);
    }
}

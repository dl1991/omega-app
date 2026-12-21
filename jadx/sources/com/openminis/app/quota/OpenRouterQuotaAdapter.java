package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010\u001d\u001a\u00020\u00132\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#¢\u0006\u0002\u0010$J\f\u0010%\u001a\u00020&*\u00020'H\u0002J*\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#J(\u0010,\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/openminis/app/quota/OpenRouterQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "<init>", "()V", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "KEY_ENDPOINT", "CREDITS_ENDPOINT", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lkotlin/Result;", "Lcom/openminis/app/quota/QuotaHttpResponse;", "endpoint", "run-0E7RQCE", "(Lcom/openminis/app/quota/QuotaFetchContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "combine", "key", "credits", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", MainScreenWatch.KEY_NOW, "", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/openminis/app/quota/QuotaSubjectID;Ljava/lang/String;J)Lcom/openminis/app/quota/QuotaFetchOutcome;", "asFetchError", "Lcom/openminis/app/quota/QuotaFetchError;", "", "parseKey", "Lcom/openminis/app/quota/QuotaPool;", "data", "", "parseCredits", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenRouterQuotaAdapter implements ProviderQuotaAdapter {
    public static final int $stable = 0;
    public static final String CREDITS_ENDPOINT = "openrouter.ai/api/v1/credits";
    public static final String KEY_ENDPOINT = "openrouter.ai/api/v1/key";
    public static final OpenRouterQuotaAdapter INSTANCE = new OpenRouterQuotaAdapter();
    private static final String adapterId = "openrouter.key+credits";
    private static final QuotaVendor vendor = QuotaVendor.openRouter;

    private OpenRouterQuotaAdapter() {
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

    /* JADX INFO: renamed from: com.openminis.app.quota.OpenRouterQuotaAdapter$fetch$2, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.OpenRouterQuotaAdapter$fetch$2", f = "QuotaAdapters.kt", i = {0}, l = {565, 565}, m = "invokeSuspend", n = {"c"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QuotaFetchOutcome>, Object> {
        final /* synthetic */ QuotaFetchContext $ctx;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(QuotaFetchContext quotaFetchContext, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = quotaFetchContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ctx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QuotaFetchOutcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0088  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Deferred c;
            OpenRouterQuotaAdapter openRouterQuotaAdapter;
            Object value;
            Object objAwait;
            Object obj;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                    Deferred k = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new OpenRouterQuotaAdapter$fetch$2$k$1(this.$ctx, null), 3, null);
                    Deferred c2 = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new OpenRouterQuotaAdapter$fetch$2$c$1(this.$ctx, null), 3, null);
                    OpenRouterQuotaAdapter openRouterQuotaAdapter2 = OpenRouterQuotaAdapter.INSTANCE;
                    this.L$0 = c2;
                    this.L$1 = openRouterQuotaAdapter2;
                    this.label = 1;
                    Object objAwait2 = k.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAwait2;
                    c = c2;
                    openRouterQuotaAdapter = openRouterQuotaAdapter2;
                    value = ((Result) $result).getValue();
                    this.L$0 = openRouterQuotaAdapter;
                    this.L$1 = value;
                    this.label = 2;
                    objAwait = c.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = value;
                    $result = objAwait;
                    return openRouterQuotaAdapter.combine(obj, ((Result) $result).getValue(), this.$ctx.getSubjectId(), OpenRouterQuotaAdapter.INSTANCE.getAdapterId(), this.$ctx.getNow());
                case 1:
                    OpenRouterQuotaAdapter openRouterQuotaAdapter3 = (OpenRouterQuotaAdapter) this.L$1;
                    Deferred c3 = (Deferred) this.L$0;
                    ResultKt.throwOnFailure($result);
                    c = c3;
                    openRouterQuotaAdapter = openRouterQuotaAdapter3;
                    value = ((Result) $result).getValue();
                    this.L$0 = openRouterQuotaAdapter;
                    this.L$1 = value;
                    this.label = 2;
                    objAwait = c.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = value;
                    $result = objAwait;
                    return openRouterQuotaAdapter.combine(obj, ((Result) $result).getValue(), this.$ctx.getSubjectId(), OpenRouterQuotaAdapter.INSTANCE.getAdapterId(), this.$ctx.getNow());
                case 2:
                    Object obj2 = this.L$1;
                    OpenRouterQuotaAdapter openRouterQuotaAdapter4 = (OpenRouterQuotaAdapter) this.L$0;
                    ResultKt.throwOnFailure($result);
                    obj = obj2;
                    openRouterQuotaAdapter = openRouterQuotaAdapter4;
                    return openRouterQuotaAdapter.combine(obj, ((Result) $result).getValue(), this.$ctx.getSubjectId(), OpenRouterQuotaAdapter.INSTANCE.getAdapterId(), this.$ctx.getNow());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public Object fetch(QuotaFetchContext ctx, Continuation<? super QuotaFetchOutcome> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(ctx, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0087 A[Catch: Exception -> 0x009e, CancellationException -> 0x00db, QuotaFetchError -> 0x00dd, TryCatch #0 {Exception -> 0x009e, blocks: (B:22:0x0079, B:24:0x0087, B:25:0x0097, B:18:0x004b), top: B:35:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0097 A[Catch: Exception -> 0x009e, CancellationException -> 0x00db, QuotaFetchError -> 0x00dd, TRY_LEAVE, TryCatch #0 {Exception -> 0x009e, blocks: (B:22:0x0079, B:24:0x0087, B:25:0x0097, B:18:0x004b), top: B:35:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: run-0E7RQCE, reason: not valid java name */
    public final Object m10141run0E7RQCE(QuotaFetchContext ctx, String str, Continuation<? super Result<QuotaHttpResponse>> continuation) {
        OpenRouterQuotaAdapter$run$1 openRouterQuotaAdapter$run$1;
        String endpoint;
        String endpoint2;
        Object obj;
        QuotaFetchContext ctx2;
        QuotaHttpResponse r;
        QuotaFetchError it;
        if (continuation instanceof OpenRouterQuotaAdapter$run$1) {
            openRouterQuotaAdapter$run$1 = (OpenRouterQuotaAdapter$run$1) continuation;
            if ((openRouterQuotaAdapter$run$1.label & Integer.MIN_VALUE) != 0) {
                openRouterQuotaAdapter$run$1.label -= Integer.MIN_VALUE;
            } else {
                openRouterQuotaAdapter$run$1 = new OpenRouterQuotaAdapter$run$1(this, continuation);
            }
        } else {
            openRouterQuotaAdapter$run$1 = new OpenRouterQuotaAdapter$run$1(this, continuation);
        }
        OpenRouterQuotaAdapter$run$1 openRouterQuotaAdapter$run$2 = openRouterQuotaAdapter$run$1;
        Object $result = openRouterQuotaAdapter$run$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (openRouterQuotaAdapter$run$2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    endpoint = str;
                    try {
                        String credential = ctx.getCredential();
                        openRouterQuotaAdapter$run$2.L$0 = ctx;
                        openRouterQuotaAdapter$run$2.L$1 = endpoint;
                        openRouterQuotaAdapter$run$2.label = 1;
                        obj = QuotaHttpTransport.DefaultImpls.get$default(ctx.getTransport(), "https://" + endpoint, credential, null, openRouterQuotaAdapter$run$2, 4, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ctx2 = ctx;
                        r = (QuotaHttpResponse) obj;
                        it = QuotaHttp.INSTANCE.error(r, endpoint, ctx2.getNow());
                        if (it != null) {
                            Result.Companion companion = Result.INSTANCE;
                            return Result.m13175constructorimpl(ResultKt.createFailure(it));
                        }
                        Result.Companion companion2 = Result.INSTANCE;
                        return Result.m13175constructorimpl(r);
                    } catch (Exception e) {
                        e = e;
                        endpoint2 = endpoint;
                        Result.Companion companion3 = Result.INSTANCE;
                        return Result.m13175constructorimpl(ResultKt.createFailure(new QuotaFetchError(QuotaError.Kind.network, endpoint2 + ": " + e.getClass().getSimpleName(), null, null, 12, null)));
                    }
                case 1:
                    endpoint2 = (String) openRouterQuotaAdapter$run$2.L$1;
                    ctx2 = (QuotaFetchContext) openRouterQuotaAdapter$run$2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        endpoint = endpoint2;
                        obj = $result;
                        r = (QuotaHttpResponse) obj;
                        it = QuotaHttp.INSTANCE.error(r, endpoint, ctx2.getNow());
                        if (it != null) {
                            Result.Companion companion4 = Result.INSTANCE;
                            return Result.m13175constructorimpl(ResultKt.createFailure(it));
                        }
                        Result.Companion companion5 = Result.INSTANCE;
                        return Result.m13175constructorimpl(r);
                    } catch (Exception e2) {
                        e = e2;
                        Result.Companion companion6 = Result.INSTANCE;
                        return Result.m13175constructorimpl(ResultKt.createFailure(new QuotaFetchError(QuotaError.Kind.network, endpoint2 + ": " + e.getClass().getSimpleName(), null, null, 12, null)));
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (QuotaFetchError e3) {
            Result.Companion companion7 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(e3));
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public static /* synthetic */ QuotaFetchOutcome combine$default(OpenRouterQuotaAdapter openRouterQuotaAdapter, Object obj, Object obj2, QuotaSubjectID quotaSubjectID, String str, long j, int i, Object obj3) {
        String str2;
        if ((i & 8) == 0) {
            str2 = str;
        } else {
            str2 = "openrouter.key+credits";
        }
        return openRouterQuotaAdapter.combine(obj, obj2, quotaSubjectID, str2, j);
    }

    public final QuotaFetchOutcome combine(Object key, Object credits, QuotaSubjectID subjectId, String adapterId2, long now) throws Throwable {
        boolean keyAnswered;
        boolean creditsAnswered;
        Object obj;
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        List pools = new ArrayList();
        List errors = new ArrayList();
        Long l = null;
        boolean keyAnswered2 = false;
        boolean creditsAnswered2 = false;
        Throwable it = Result.m13178exceptionOrNullimpl(key);
        if (it == null) {
            QuotaHttpResponse r = (QuotaHttpResponse) key;
            Long lClockOffset = QuotaHttp.INSTANCE.clockOffset(r, now);
            try {
                QuotaPool it2 = INSTANCE.parseKey(r.getBody(), subjectId, adapterId2, now);
                if (it2 != null) {
                    pools.add(it2);
                }
                keyAnswered2 = true;
            } catch (QuotaFetchError e) {
                errors.add(e);
            }
            keyAnswered = keyAnswered2;
            l = lClockOffset;
        } else {
            errors.add(INSTANCE.asFetchError(it));
            keyAnswered = false;
        }
        Throwable it3 = Result.m13178exceptionOrNullimpl(credits);
        if (it3 == null) {
            QuotaHttpResponse r2 = (QuotaHttpResponse) credits;
            Long lClockOffset2 = l == null ? QuotaHttp.INSTANCE.clockOffset(r2, now) : l;
            try {
                pools.add(INSTANCE.parseCredits(r2.getBody(), subjectId, adapterId2, now));
                creditsAnswered2 = true;
            } catch (QuotaFetchError e2) {
                errors.add(e2);
            }
            creditsAnswered = creditsAnswered2;
            l = lClockOffset2;
        } else {
            errors.add(INSTANCE.asFetchError(it3));
            creditsAnswered = false;
        }
        if (keyAnswered || creditsAnswered) {
            QuotaProvenance prov = QuotaAdaptersKt.officialProvenance(adapterId2, "openrouter.ai/api/v1/{key,credits}");
            List $this$map$iv = pools;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(QuotaAdaptersKt.accountWideBinding(((QuotaPool) item$iv$iv).getId()));
            }
            UpstreamQuotaSnapshot snap = new UpstreamQuotaSnapshot(subjectId, prov, now, l, (QuotaPlan) null, pools, (List) destination$iv$iv, (Boolean) null, 144, (DefaultConstructorMarker) null);
            return new QuotaFetchOutcome(snap, keyAnswered && creditsAnswered, errors, null, null, 24, null);
        }
        List order = CollectionsKt.listOf((Object[]) new QuotaError.Kind[]{QuotaError.Kind.unauthorized, QuotaError.Kind.forbidden, QuotaError.Kind.rateLimited, QuotaError.Kind.server, QuotaError.Kind.notFound});
        Iterator it4 = order.iterator();
        do {
            obj = null;
            if (!it4.hasNext()) {
                break;
            }
            QuotaError.Kind k = (QuotaError.Kind) it4.next();
            List $this$firstOrNull$iv = errors;
            for (Object element$iv : $this$firstOrNull$iv) {
                if (((QuotaFetchError) element$iv).getKind() == k) {
                    obj = element$iv;
                    break;
                }
            }
            obj = (QuotaFetchError) obj;
        } while (obj == null);
        if (obj != null) {
            throw ((Throwable) obj);
        }
        throw ((Throwable) errors.get(0));
    }

    private final QuotaFetchError asFetchError(Throwable $this$asFetchError) {
        QuotaFetchError quotaFetchError = $this$asFetchError instanceof QuotaFetchError ? (QuotaFetchError) $this$asFetchError : null;
        if (quotaFetchError != null) {
            return quotaFetchError;
        }
        QuotaError.Kind kind = QuotaError.Kind.network;
        String simpleName = $this$asFetchError.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new QuotaFetchError(kind, simpleName, null, null, 12, null);
    }

    public static /* synthetic */ QuotaPool parseKey$default(OpenRouterQuotaAdapter openRouterQuotaAdapter, byte[] bArr, QuotaSubjectID quotaSubjectID, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "openrouter.key+credits";
        }
        return openRouterQuotaAdapter.parseKey(bArr, quotaSubjectID, str, j);
    }

    public final QuotaPool parseKey(byte[] data, QuotaSubjectID subjectId, String adapterId2, long now) throws QuotaFetchError {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        JsonObject obj = QuotaHttp.INSTANCE.jsonObject(data, KEY_ENDPOINT);
        JsonObject d = QuotaAdaptersKt.obj(obj, "data");
        if (d == null) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "missing data openrouter.ai/api/v1/key", null, null, 12, null);
        }
        BigDecimal limit = QuotaAdaptersKt.dec(d, "limit");
        BigDecimal bigDecimalDec = null;
        if (limit == null) {
            return null;
        }
        BigDecimal remaining = QuotaAdaptersKt.dec(d, "limit_remaining");
        String str = QuotaAdaptersKt.str(d, "limit_reset");
        boolean z = false;
        if (str != null && str.length() > 0) {
            z = true;
        }
        boolean periodic = z;
        if (!periodic && remaining == null) {
            bigDecimalDec = QuotaAdaptersKt.dec(d, "usage");
        }
        BigDecimal used = bigDecimalDec;
        return new QuotaPool(QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "key-limit", null, 4, null), subjectId, QuotaPool.Kind.spendCap, (QuotaUnit) new QuotaUnit.Currency("USD"), "Key limit", new QuotaAmounts(limit, used, remaining, (List) null, 8, (DefaultConstructorMarker) null), (List) null, (QuotaPool.Verdict) null, false, QuotaAdaptersKt.officialProvenance(adapterId2, KEY_ENDPOINT), now, 448, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ QuotaPool parseCredits$default(OpenRouterQuotaAdapter openRouterQuotaAdapter, byte[] bArr, QuotaSubjectID quotaSubjectID, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "openrouter.key+credits";
        }
        return openRouterQuotaAdapter.parseCredits(bArr, quotaSubjectID, str, j);
    }

    public final QuotaPool parseCredits(byte[] data, QuotaSubjectID subjectId, String adapterId2, long now) throws QuotaFetchError {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(adapterId2, "adapterId");
        JsonObject obj = QuotaHttp.INSTANCE.jsonObject(data, CREDITS_ENDPOINT);
        JsonObject d = QuotaAdaptersKt.obj(obj, "data");
        BigDecimal total = d != null ? QuotaAdaptersKt.dec(d, "total_credits") : null;
        BigDecimal usage = d != null ? QuotaAdaptersKt.dec(d, "total_usage") : null;
        if (total == null || usage == null) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "missing data.total_credits", null, null, 12, null);
        }
        return new QuotaPool(QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "account-credits", null, 4, null), subjectId, QuotaPool.Kind.prepaidBalance, (QuotaUnit) new QuotaUnit.Currency("USD"), "Credits", new QuotaAmounts((BigDecimal) null, (BigDecimal) null, total.subtract(usage), (List) null, 11, (DefaultConstructorMarker) null), (List) null, (QuotaPool.Verdict) null, false, QuotaAdaptersKt.officialProvenance(adapterId2, CREDITS_ENDPOINT), now, 448, (DefaultConstructorMarker) null);
    }
}

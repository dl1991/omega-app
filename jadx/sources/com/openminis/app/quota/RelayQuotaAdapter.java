package com.openminis.app.quota;

import androidx.autofill.HintConstants;
import androidx.webkit.ProxyConfig;
import androidx.window.core.layout.WindowSizeClass;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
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
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J0\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&H\u0002J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J&\u0010+\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*2\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&J&\u0010-\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*2\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&J0\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/openminis/app/quota/RelayQuotaAdapter;", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "<init>", "()V", "adapterId", "", "getAdapterId", "()Ljava/lang/String;", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "getVendor", "()Lcom/openminis/app/quota/QuotaVendor;", "UNLIMITED_SENTINEL_USD", "Ljava/math/BigDecimal;", "capability", "Lcom/openminis/app/quota/QuotaCapability;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "root", "fetch", "Lcom/openminis/app/quota/QuotaFetchOutcome;", "ctx", "Lcom/openminis/app/quota/QuotaFetchContext;", "(Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SearchIntents.EXTRA_QUERY, "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "kind", "Lcom/openminis/app/quota/RelayKind;", "(Lcom/openminis/app/quota/RelayKind;Ljava/lang/String;Lcom/openminis/app/quota/QuotaFetchContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "provenance", "Lcom/openminis/app/quota/QuotaProvenance;", "host", "snapshot", "pool", "Lcom/openminis/app/quota/QuotaPool;", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", MainScreenWatch.KEY_NOW, "", "obj", "Lkotlinx/serialization/json/JsonObject;", "data", "", "parseSub2API", "relayHost", "parseNewAPI", "parseOpenAIBilling", "subscription", "usage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelayQuotaAdapter implements ProviderQuotaAdapter {
    public static final RelayQuotaAdapter INSTANCE = new RelayQuotaAdapter();
    private static final String adapterId = "relay.probe";
    private static final QuotaVendor vendor = QuotaVendor.customRelay;
    private static final BigDecimal UNLIMITED_SENTINEL_USD = new BigDecimal(100000000);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RelayKind.values().length];
            try {
                iArr[RelayKind.sub2api.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RelayKind.newAPI.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RelayKind.openAIBilling.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.RelayQuotaAdapter$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.RelayQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0, 0, 0, 0, 0}, l = {1415}, m = "fetch", n = {"this", "ctx", "root", "order", "errors", "kind"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RelayQuotaAdapter.this.fetch(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.RelayQuotaAdapter$query$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.RelayQuotaAdapter", f = "QuotaAdapters.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {1442, 1443, 1445, 1447}, m = SearchIntents.EXTRA_QUERY, n = {"ctx", "host", "ctx", "host", "this", "root", "ctx", "host", "this", "ctx", "host", "sub"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C16841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C16841(Continuation<? super C16841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RelayQuotaAdapter.this.query(null, null, null, this);
        }
    }

    private RelayQuotaAdapter() {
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
        if (d.getCustomHost() == null || root(d) == null) {
            return QuotaCapability.INSTANCE.unsupported(QuotaSubject.UnsupportedReason.unknownVendor);
        }
        return QuotaCapability.INSTANCE.activeQuery(QuotaSource.relayAccountLedger, QuotaConfidence.thirdParty);
    }

    public final String root(QuotaInstanceDescriptor d) {
        Object objM13175constructorimpl;
        String scheme;
        Intrinsics.checkNotNullParameter(d, "d");
        String customBaseURL = d.getCustomBaseURL();
        String raw = customBaseURL != null ? StringsKt.trim((CharSequence) customBaseURL).toString() : null;
        String str = raw;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RelayQuotaAdapter relayQuotaAdapter = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(raw));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        URI uri = (URI) objM13175constructorimpl;
        if (uri == null) {
            return null;
        }
        String scheme2 = uri.getScheme();
        if (scheme2 != null) {
            scheme = scheme2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(scheme, "toLowerCase(...)");
        } else {
            scheme = null;
        }
        if (Intrinsics.areEqual(scheme, ProxyConfig.MATCH_HTTPS) || Intrinsics.areEqual(scheme, ProxyConfig.MATCH_HTTP)) {
            String host = uri.getHost();
            if (!(host == null || host.length() == 0)) {
                String rawPath = uri.getRawPath();
                if (rawPath == null) {
                    rawPath = "";
                }
                String path = StringsKt.trimEnd(rawPath, IOUtils.DIR_SEPARATOR_UNIX);
                String lowerCase = path.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.endsWith$default(lowerCase, "/v1", false, 2, (Object) null)) {
                    path = StringsKt.dropLast(path, 3);
                }
                return scheme + "://" + uri.getRawAuthority() + StringsKt.trimEnd(path, IOUtils.DIR_SEPARATOR_UNIX);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:97:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00fd -> B:86:0x010f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:53:0x0131
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // com.openminis.app.quota.ProviderQuotaAdapter
    public java.lang.Object fetch(com.openminis.app.quota.QuotaFetchContext r27, kotlin.coroutines.Continuation<? super com.openminis.app.quota.QuotaFetchOutcome> r28) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.quota.RelayQuotaAdapter.fetch(com.openminis.app.quota.QuotaFetchContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fetch$lambda$5(RelayKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object query(RelayKind kind, String root, QuotaFetchContext quotaFetchContext, Continuation<? super UpstreamQuotaSnapshot> continuation) throws QuotaFetchError {
        C16841 c16841;
        QuotaFetchContext ctx;
        Object objM13175constructorimpl;
        Object objQuery$get;
        String host;
        RelayQuotaAdapter relayQuotaAdapter;
        Object objQuery$get2;
        String host2;
        RelayQuotaAdapter relayQuotaAdapter2;
        Object objQuery$get3;
        String host3;
        String host4;
        QuotaFetchContext ctx2;
        RelayQuotaAdapter relayQuotaAdapter3;
        byte[] sub;
        byte[] sub2;
        RelayQuotaAdapter relayQuotaAdapter4;
        Object objQuery$get4;
        byte[] usage;
        if (continuation instanceof C16841) {
            c16841 = (C16841) continuation;
            if ((c16841.label & Integer.MIN_VALUE) != 0) {
                c16841.label -= Integer.MIN_VALUE;
            } else {
                c16841 = new C16841(continuation);
            }
        } else {
            c16841 = new C16841(continuation);
        }
        C16841 c16842 = c16841;
        Object $result = c16842.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c16842.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ctx = quotaFetchContext;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        RelayQuotaAdapter relayQuotaAdapter5 = this;
                        objM13175constructorimpl = Result.m13175constructorimpl(new URI(root).getHost());
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    String host5 = (String) objM13175constructorimpl;
                    if (host5 == null) {
                        host5 = "";
                    }
                    switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                        case 1:
                            String path = kind.getPath();
                            c16842.L$0 = ctx;
                            c16842.L$1 = host5;
                            c16842.L$2 = this;
                            c16842.label = 1;
                            objQuery$get = query$get(ctx, root, path, c16842);
                            if (objQuery$get == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            host = host5;
                            relayQuotaAdapter = this;
                            return relayQuotaAdapter.parseSub2API(((QuotaHttpResponse) objQuery$get).getBody(), ctx.getSubjectId(), host, ctx.getNow());
                        case 2:
                            String path2 = kind.getPath();
                            c16842.L$0 = ctx;
                            c16842.L$1 = host5;
                            c16842.L$2 = this;
                            c16842.label = 2;
                            objQuery$get2 = query$get(ctx, root, path2, c16842);
                            if (objQuery$get2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            host2 = host5;
                            relayQuotaAdapter2 = this;
                            return relayQuotaAdapter2.parseNewAPI(((QuotaHttpResponse) objQuery$get2).getBody(), ctx.getSubjectId(), host2, ctx.getNow());
                        case 3:
                            String path3 = kind.getPath();
                            c16842.L$0 = this;
                            c16842.L$1 = root;
                            c16842.L$2 = ctx;
                            c16842.L$3 = host5;
                            c16842.label = 3;
                            objQuery$get3 = query$get(ctx, root, path3, c16842);
                            if (objQuery$get3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            host3 = host5;
                            host4 = root;
                            ctx2 = ctx;
                            relayQuotaAdapter3 = this;
                            sub = ((QuotaHttpResponse) objQuery$get3).getBody();
                            try {
                                c16842.L$0 = relayQuotaAdapter3;
                                c16842.L$1 = ctx2;
                                c16842.L$2 = host3;
                                c16842.L$3 = sub;
                                c16842.label = 4;
                                objQuery$get4 = query$get(ctx2, host4, "/v1/dashboard/billing/usage", c16842);
                                if (objQuery$get4 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                sub2 = sub;
                                relayQuotaAdapter4 = relayQuotaAdapter3;
                                usage = ((QuotaHttpResponse) objQuery$get4).getBody();
                                return relayQuotaAdapter4.parseOpenAIBilling(sub2, usage, ctx2.getSubjectId(), host3, ctx2.getNow());
                            } catch (Exception e) {
                                sub2 = sub;
                                relayQuotaAdapter4 = relayQuotaAdapter3;
                                usage = null;
                            }
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    break;
                case 1:
                    RelayQuotaAdapter relayQuotaAdapter6 = (RelayQuotaAdapter) c16842.L$2;
                    host = (String) c16842.L$1;
                    QuotaFetchContext ctx3 = (QuotaFetchContext) c16842.L$0;
                    ResultKt.throwOnFailure($result);
                    relayQuotaAdapter = relayQuotaAdapter6;
                    ctx = ctx3;
                    objQuery$get = $result;
                    return relayQuotaAdapter.parseSub2API(((QuotaHttpResponse) objQuery$get).getBody(), ctx.getSubjectId(), host, ctx.getNow());
                case 2:
                    RelayQuotaAdapter relayQuotaAdapter7 = (RelayQuotaAdapter) c16842.L$2;
                    host2 = (String) c16842.L$1;
                    QuotaFetchContext ctx4 = (QuotaFetchContext) c16842.L$0;
                    ResultKt.throwOnFailure($result);
                    relayQuotaAdapter2 = relayQuotaAdapter7;
                    ctx = ctx4;
                    objQuery$get2 = $result;
                    return relayQuotaAdapter2.parseNewAPI(((QuotaHttpResponse) objQuery$get2).getBody(), ctx.getSubjectId(), host2, ctx.getNow());
                case 3:
                    String host6 = (String) c16842.L$3;
                    QuotaFetchContext ctx5 = (QuotaFetchContext) c16842.L$2;
                    String root2 = (String) c16842.L$1;
                    RelayQuotaAdapter relayQuotaAdapter8 = (RelayQuotaAdapter) c16842.L$0;
                    ResultKt.throwOnFailure($result);
                    relayQuotaAdapter3 = relayQuotaAdapter8;
                    objQuery$get3 = $result;
                    host3 = host6;
                    host4 = root2;
                    ctx2 = ctx5;
                    sub = ((QuotaHttpResponse) objQuery$get3).getBody();
                    c16842.L$0 = relayQuotaAdapter3;
                    c16842.L$1 = ctx2;
                    c16842.L$2 = host3;
                    c16842.L$3 = sub;
                    c16842.label = 4;
                    objQuery$get4 = query$get(ctx2, host4, "/v1/dashboard/billing/usage", c16842);
                    if (objQuery$get4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sub2 = sub;
                    relayQuotaAdapter4 = relayQuotaAdapter3;
                    usage = ((QuotaHttpResponse) objQuery$get4).getBody();
                    return relayQuotaAdapter4.parseOpenAIBilling(sub2, usage, ctx2.getSubjectId(), host3, ctx2.getNow());
                case 4:
                    sub2 = (byte[]) c16842.L$3;
                    host3 = (String) c16842.L$2;
                    ctx2 = (QuotaFetchContext) c16842.L$1;
                    relayQuotaAdapter4 = (RelayQuotaAdapter) c16842.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objQuery$get4 = $result;
                        usage = ((QuotaHttpResponse) objQuery$get4).getBody();
                    } catch (Exception e2) {
                        usage = null;
                    }
                    return relayQuotaAdapter4.parseOpenAIBilling(sub2, usage, ctx2.getSubjectId(), host3, ctx2.getNow());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object query$get(QuotaFetchContext $ctx, String $root, String path, Continuation<? super QuotaHttpResponse> continuation) throws QuotaFetchError {
        RelayQuotaAdapter$query$get$1 relayQuotaAdapter$query$get$1;
        Object obj;
        QuotaFetchContext $ctx2;
        String path2;
        if (continuation instanceof RelayQuotaAdapter$query$get$1) {
            relayQuotaAdapter$query$get$1 = (RelayQuotaAdapter$query$get$1) continuation;
            if ((relayQuotaAdapter$query$get$1.label & Integer.MIN_VALUE) != 0) {
                relayQuotaAdapter$query$get$1.label -= Integer.MIN_VALUE;
            } else {
                relayQuotaAdapter$query$get$1 = new RelayQuotaAdapter$query$get$1(continuation);
            }
        } else {
            relayQuotaAdapter$query$get$1 = new RelayQuotaAdapter$query$get$1(continuation);
        }
        Object $result = relayQuotaAdapter$query$get$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (relayQuotaAdapter$query$get$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String credential = $ctx.getCredential();
                Map<String, String> extraHeaders = $ctx.getExtraHeaders();
                relayQuotaAdapter$query$get$1.L$0 = $ctx;
                relayQuotaAdapter$query$get$1.L$1 = path;
                relayQuotaAdapter$query$get$1.label = 1;
                obj = $ctx.getTransport().get($root + path, credential, extraHeaders, relayQuotaAdapter$query$get$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $ctx2 = $ctx;
                path2 = path;
                break;
                break;
            case 1:
                path2 = (String) relayQuotaAdapter$query$get$1.L$1;
                QuotaFetchContext $ctx3 = (QuotaFetchContext) relayQuotaAdapter$query$get$1.L$0;
                ResultKt.throwOnFailure($result);
                $ctx2 = $ctx3;
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QuotaHttpResponse r = (QuotaHttpResponse) obj;
        QuotaFetchError it = QuotaHttp.INSTANCE.error(r, path2, $ctx2.getNow());
        if (it != null) {
            throw it;
        }
        return r;
    }

    private final QuotaProvenance provenance(RelayKind kind, String host) {
        return new QuotaProvenance(QuotaSource.relayAccountLedger, QuotaConfidence.thirdParty, kind.getAdapterId(), kind.getPath(), host);
    }

    private final UpstreamQuotaSnapshot snapshot(QuotaPool pool, RelayKind kind, QuotaSubjectID subjectId, String host, long now) {
        return new UpstreamQuotaSnapshot(subjectId, provenance(kind, host), now, (Long) null, (QuotaPlan) null, CollectionsKt.listOf(pool), CollectionsKt.listOf(new QuotaPoolBinding(pool.getId(), QuotaPoolBinding.Target.Subject.INSTANCE, QuotaPoolBinding.Evidence.assumedSubjectWide)), (Boolean) null, 152, (DefaultConstructorMarker) null);
    }

    private final JsonObject obj(byte[] data, RelayKind kind) throws QuotaFetchError {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RelayQuotaAdapter relayQuotaAdapter = this;
            JsonElement toJsonElement = QuotaHttp.INSTANCE.getJson().parseToJsonElement(StringsKt.decodeToString(data));
            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        JsonObject jsonObject = (JsonObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        if (jsonObject != null) {
            return jsonObject;
        }
        throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "not JSON at " + kind.getPath(), null, null, 12, null);
    }

    public final UpstreamQuotaSnapshot parseSub2API(byte[] data, QuotaSubjectID subjectId, String relayHost, long now) throws QuotaFetchError {
        QuotaPool quotaPoolCopy;
        QuotaPool pool;
        BigDecimal used;
        BigDecimal bigDecimalDec;
        JsonObject jsonObjectObj;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(relayHost, "relayHost");
        JsonObject o = obj(data, RelayKind.sub2api);
        Boolean bool = QuotaAdaptersKt.bool(o, "isValid");
        if (bool == null) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no isValid: not Sub2API", null, null, 12, null);
        }
        boolean isValid = bool.booleanValue();
        QuotaProvenance prov = provenance(RelayKind.sub2api, relayHost);
        JsonObject jsonObjectObj2 = QuotaAdaptersKt.obj(o, "usage");
        BigDecimal keyUsed = (jsonObjectObj2 == null || (jsonObjectObj = QuotaAdaptersKt.obj(jsonObjectObj2, "total")) == null) ? null : QuotaAdaptersKt.dec(jsonObjectObj, "actual_cost");
        QuotaPoolKey key = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "relay", null, 4, null);
        QuotaPool pool2 = new QuotaPool(key, subjectId, QuotaPool.Kind.prepaidBalance, (QuotaUnit) new QuotaUnit.Currency("USD"), "Sub2API", (QuotaAmounts) null, (List) null, !isValid ? QuotaPool.Verdict.rejected : null, false, prov, now, 352, (DefaultConstructorMarker) null);
        if (Intrinsics.areEqual(QuotaAdaptersKt.str(o, "mode"), "quota_limited")) {
            JsonObject q = QuotaAdaptersKt.obj(o, "quota");
            BigDecimal limit = q != null ? QuotaAdaptersKt.dec(q, "limit") : null;
            BigDecimal remaining = (q == null || (bigDecimalDec = QuotaAdaptersKt.dec(q, "remaining")) == null) ? null : bigDecimalDec.max(BigDecimal.ZERO);
            if (o.get("quota") != null) {
                used = q != null ? QuotaAdaptersKt.dec(q, "used") : null;
            } else {
                used = keyUsed;
            }
            pool = pool2.copy((2011 & 1) != 0 ? pool2.id : null, (2011 & 2) != 0 ? pool2.subjectId : null, (2011 & 4) != 0 ? pool2.kind : limit != null ? QuotaPool.Kind.spendCap : QuotaPool.Kind.prepaidBalance, (2011 & 8) != 0 ? pool2.unit : null, (2011 & 16) != 0 ? pool2.vendorLabel : "Sub2API key quota", (2011 & 32) != 0 ? pool2.amounts : new QuotaAmounts(limit, used, remaining, (List) null, 8, (DefaultConstructorMarker) null), (2011 & 64) != 0 ? pool2.windows : null, (2011 & 128) != 0 ? pool2.verdict : null, (2011 & 256) != 0 ? pool2.unlimited : false, (2011 & 512) != 0 ? pool2.provenance : null, (2011 & 1024) != 0 ? pool2.observedAt : 0L);
        } else if (o.containsKey("balance")) {
            pool = pool2.copy((2011 & 1) != 0 ? pool2.id : null, (2011 & 2) != 0 ? pool2.subjectId : null, (2011 & 4) != 0 ? pool2.kind : null, (2011 & 8) != 0 ? pool2.unit : null, (2011 & 16) != 0 ? pool2.vendorLabel : "Sub2API wallet", (2011 & 32) != 0 ? pool2.amounts : new QuotaAmounts((BigDecimal) null, (BigDecimal) null, QuotaAdaptersKt.dec(o, "balance"), (List) null, 11, (DefaultConstructorMarker) null), (2011 & 64) != 0 ? pool2.windows : null, (2011 & 128) != 0 ? pool2.verdict : null, (2011 & 256) != 0 ? pool2.unlimited : false, (2011 & 512) != 0 ? pool2.provenance : null, (2011 & 1024) != 0 ? pool2.observedAt : 0L);
        } else {
            BigDecimal remaining2 = QuotaAdaptersKt.dec(o, "remaining");
            if (remaining2 == null || remaining2.signum() >= 0) {
                quotaPoolCopy = pool2.copy((2011 & 1) != 0 ? pool2.id : null, (2011 & 2) != 0 ? pool2.subjectId : null, (2011 & 4) != 0 ? pool2.kind : null, (2011 & 8) != 0 ? pool2.unit : null, (2011 & 16) != 0 ? pool2.vendorLabel : "Sub2API subscription", (2011 & 32) != 0 ? pool2.amounts : new QuotaAmounts((BigDecimal) null, keyUsed, remaining2, (List) null, 9, (DefaultConstructorMarker) null), (2011 & 64) != 0 ? pool2.windows : null, (2011 & 128) != 0 ? pool2.verdict : null, (2011 & 256) != 0 ? pool2.unlimited : false, (2011 & 512) != 0 ? pool2.provenance : null, (2011 & 1024) != 0 ? pool2.observedAt : 0L);
            } else {
                quotaPoolCopy = pool2.copy((2011 & 1) != 0 ? pool2.id : null, (2011 & 2) != 0 ? pool2.subjectId : null, (2011 & 4) != 0 ? pool2.kind : null, (2011 & 8) != 0 ? pool2.unit : null, (2011 & 16) != 0 ? pool2.vendorLabel : "Sub2API subscription", (2011 & 32) != 0 ? pool2.amounts : keyUsed != null ? new QuotaAmounts((BigDecimal) null, keyUsed, (BigDecimal) null, (List) null, 13, (DefaultConstructorMarker) null) : null, (2011 & 64) != 0 ? pool2.windows : null, (2011 & 128) != 0 ? pool2.verdict : null, (2011 & 256) != 0 ? pool2.unlimited : true, (2011 & 512) != 0 ? pool2.provenance : null, (2011 & 1024) != 0 ? pool2.observedAt : 0L);
            }
            pool = quotaPoolCopy;
        }
        QuotaAmounts amounts = pool.getAmounts();
        if ((amounts != null ? amounts.getRemaining() : null) == null) {
            QuotaAmounts amounts2 = pool.getAmounts();
            if ((amounts2 != null ? amounts2.getTotal() : null) == null && !pool.getUnlimited()) {
                throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "Sub2API usage without amounts", null, null, 12, null);
            }
        }
        return snapshot(pool, RelayKind.sub2api, subjectId, relayHost, now);
    }

    public final UpstreamQuotaSnapshot parseNewAPI(byte[] data, QuotaSubjectID subjectId, String relayHost, long now) throws QuotaFetchError {
        String it;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(relayHost, "relayHost");
        JsonObject o = obj(data, RelayKind.newAPI);
        JsonObject d = QuotaAdaptersKt.obj(o, "data");
        if (d == null || (d.get((Object) "total_granted") == null && d.get((Object) "total_available") == null)) {
            throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no data.total_granted: not New API", null, null, 12, null);
        }
        BigDecimal granted = QuotaAdaptersKt.dec(d, "total_granted");
        BigDecimal used = QuotaAdaptersKt.dec(d, "total_used");
        BigDecimal available = QuotaAdaptersKt.dec(d, "total_available");
        boolean z = true;
        if (!Intrinsics.areEqual((Object) QuotaAdaptersKt.bool(d, "unlimited_quota"), (Object) true)) {
            boolean z2 = granted != null && granted.signum() < 0;
            if (!z2) {
                z = false;
            }
        }
        boolean unlimited = z;
        QuotaPoolKey key = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "relay", null, 4, null);
        QuotaPool.Kind kind = QuotaPool.Kind.allowance;
        QuotaUnit.Custom custom = new QuotaUnit.Custom("quota");
        String it2 = QuotaAdaptersKt.str(d, HintConstants.AUTOFILL_HINT_NAME);
        if (it2 == null || (it = "New API · " + it2) == null) {
            it = "New API token quota";
        }
        QuotaPool pool = new QuotaPool(key, subjectId, kind, custom, it, unlimited ? new QuotaAmounts((BigDecimal) null, used, (BigDecimal) null, (List) null, 13, (DefaultConstructorMarker) null) : new QuotaAmounts(granted, used, available, (List) null, 8, (DefaultConstructorMarker) null), (List) null, (QuotaPool.Verdict) null, unlimited, provenance(RelayKind.newAPI, relayHost), now, 192, (DefaultConstructorMarker) null);
        return snapshot(pool, RelayKind.newAPI, subjectId, relayHost, now);
    }

    private static final JsonObject parseOpenAIBilling$unwrap(JsonObject o) {
        JsonObject jsonObjectObj = QuotaAdaptersKt.obj(o, "data");
        return jsonObjectObj == null ? o : jsonObjectObj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    public final UpstreamQuotaSnapshot parseOpenAIBilling(byte[] subscription, byte[] usage, QuotaSubjectID subjectId, String relayHost, long now) throws QuotaFetchError {
        JsonObject p0;
        BigDecimal bigDecimalDec;
        BigDecimal bigDecimalCanonical;
        QuotaPool pool;
        BigDecimal bigDecimalDivide;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(relayHost, "relayHost");
        JsonObject sub = parseOpenAIBilling$unwrap(obj(subscription, RelayKind.openAIBilling));
        if (usage != null) {
            RelayQuotaAdapter relayQuotaAdapter = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                JsonElement toJsonElement = QuotaHttp.INSTANCE.getJson().parseToJsonElement(StringsKt.decodeToString(usage));
                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JsonObject p1 = (JsonObject) objM13175constructorimpl;
            if (p1 == null || (p0 = parseOpenAIBilling$unwrap(p1)) == null) {
                p0 = new JsonObject(MapsKt.emptyMap());
            }
        } else {
            p0 = new JsonObject(MapsKt.emptyMap());
        }
        QuotaPoolKey key = QuotaPoolKey.Companion.of$default(QuotaPoolKey.INSTANCE, subjectId, "relay", null, 4, null);
        QuotaPool pool2 = new QuotaPool(key, subjectId, QuotaPool.Kind.spendCap, (QuotaUnit) new QuotaUnit.Currency("USD"), "Relay billing", (QuotaAmounts) null, (List) null, (QuotaPool.Verdict) null, false, provenance(RelayKind.openAIBilling, relayHost), now, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, (DefaultConstructorMarker) null);
        BigDecimal bigDecimalDec2 = QuotaAdaptersKt.dec(p0, "total_usage");
        if (bigDecimalDec2 == null || (bigDecimalDivide = bigDecimalDec2.divide(new BigDecimal(100))) == null || (bigDecimalDec = QuotaModelsKt.canonical(bigDecimalDivide)) == null) {
            bigDecimalDec = QuotaAdaptersKt.dec(p0, "used_usd");
        }
        BigDecimal usedUSD = bigDecimalDec;
        BigDecimal balance = QuotaAdaptersKt.dec(sub, "balance");
        BigDecimal hard = QuotaAdaptersKt.dec(sub, "hard_limit_usd");
        if (balance != null) {
            pool = pool2.copy((2011 & 1) != 0 ? pool2.id : null, (2011 & 2) != 0 ? pool2.subjectId : null, (2011 & 4) != 0 ? pool2.kind : QuotaPool.Kind.prepaidBalance, (2011 & 8) != 0 ? pool2.unit : null, (2011 & 16) != 0 ? pool2.vendorLabel : null, (2011 & 32) != 0 ? pool2.amounts : new QuotaAmounts((BigDecimal) null, usedUSD, balance, (List) null, 9, (DefaultConstructorMarker) null), (2011 & 64) != 0 ? pool2.windows : null, (2011 & 128) != 0 ? pool2.verdict : null, (2011 & 256) != 0 ? pool2.unlimited : false, (2011 & 512) != 0 ? pool2.provenance : null, (2011 & 1024) != 0 ? pool2.observedAt : 0L);
        } else {
            if (hard == null) {
                throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "no hard_limit_usd / balance: not a billing API", null, null, 12, null);
            }
            if (hard.compareTo(UNLIMITED_SENTINEL_USD) >= 0) {
                pool = pool2.copy((2011 & 1) != 0 ? pool2.id : null, (2011 & 2) != 0 ? pool2.subjectId : null, (2011 & 4) != 0 ? pool2.kind : null, (2011 & 8) != 0 ? pool2.unit : null, (2011 & 16) != 0 ? pool2.vendorLabel : null, (2011 & 32) != 0 ? pool2.amounts : usedUSD != null ? new QuotaAmounts((BigDecimal) null, usedUSD, (BigDecimal) null, (List) null, 13, (DefaultConstructorMarker) null) : null, (2011 & 64) != 0 ? pool2.windows : null, (2011 & 128) != 0 ? pool2.verdict : null, (2011 & 256) != 0 ? pool2.unlimited : true, (2011 & 512) != 0 ? pool2.provenance : null, (2011 & 1024) != 0 ? pool2.observedAt : 0L);
            } else {
                if (usedUSD != null) {
                    BigDecimal bigDecimalMax = hard.subtract(usedUSD).max(BigDecimal.ZERO);
                    Intrinsics.checkNotNullExpressionValue(bigDecimalMax, "max(...)");
                    bigDecimalCanonical = QuotaModelsKt.canonical(bigDecimalMax);
                } else {
                    bigDecimalCanonical = null;
                }
                pool = pool2.copy((2011 & 1) != 0 ? pool2.id : null, (2011 & 2) != 0 ? pool2.subjectId : null, (2011 & 4) != 0 ? pool2.kind : null, (2011 & 8) != 0 ? pool2.unit : null, (2011 & 16) != 0 ? pool2.vendorLabel : null, (2011 & 32) != 0 ? pool2.amounts : new QuotaAmounts(hard, usedUSD, bigDecimalCanonical, (List) null, 8, (DefaultConstructorMarker) null), (2011 & 64) != 0 ? pool2.windows : null, (2011 & 128) != 0 ? pool2.verdict : null, (2011 & 256) != 0 ? pool2.unlimited : false, (2011 & 512) != 0 ? pool2.provenance : null, (2011 & 1024) != 0 ? pool2.observedAt : 0L);
            }
        }
        return snapshot(pool, RelayKind.openAIBilling, subjectId, relayHost, now);
    }
}

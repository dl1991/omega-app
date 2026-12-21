package com.openminis.app.quota;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.openminis.app.network.NetworkHttp;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaOkHttpTransport;", "Lcom/openminis/app/quota/QuotaHttpTransport;", "netTag", "", "<init>", "(Ljava/lang/String;)V", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "get", "Lcom/openminis/app/quota/QuotaHttpResponse;", ImagesContract.URL, "bearer", "headers", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaOkHttpTransport implements QuotaHttpTransport {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);
    private static final Lazy<OkHttpClient> baseClient$delegate = LazyKt.lazy(new Function0() { // from class: com.openminis.app.quota.QuotaOkHttpTransport$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QuotaOkHttpTransport.baseClient_delegate$lambda$0();
        }
    });
    private final String netTag;

    /* JADX WARN: Multi-variable type inference failed */
    public QuotaOkHttpTransport() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public QuotaOkHttpTransport(String netTag) {
        this.netTag = netTag;
    }

    public /* synthetic */ QuotaOkHttpTransport(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return NetworkHttp.INSTANCE.client(this.netTag, Companion.getBaseClient());
    }

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/openminis/app/quota/QuotaOkHttpTransport$Companion;", "", "<init>", "()V", "baseClient", "Lokhttp3/OkHttpClient;", "getBaseClient", "()Lokhttp3/OkHttpClient;", "baseClient$delegate", "Lkotlin/Lazy;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OkHttpClient getBaseClient() {
            return (OkHttpClient) QuotaOkHttpTransport.baseClient$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient baseClient_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(10L, TimeUnit.SECONDS).callTimeout(20L, TimeUnit.SECONDS).cache(null).build();
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaOkHttpTransport$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/quota/QuotaHttpResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaOkHttpTransport$get$2", f = "QuotaAdapters.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QuotaHttpResponse>, Object> {
        final /* synthetic */ String $bearer;
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ QuotaOkHttpTransport this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Map<String, String> map, String str2, QuotaOkHttpTransport quotaOkHttpTransport, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$headers = map;
            this.$bearer = str2;
            this.this$0 = quotaOkHttpTransport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$url, this.$headers, this.$bearer, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QuotaHttpResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            byte[] bArrBytes;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Request.Builder builder = new Request.Builder().url(this.$url).get();
                    for (Map.Entry<String, String> entry : this.$headers.entrySet()) {
                        String k = entry.getKey();
                        String v = entry.getValue();
                        builder.header(k, v);
                    }
                    builder.header(HttpHeaders.AUTHORIZATION, "Bearer " + this.$bearer);
                    builder.header(HttpHeaders.ACCEPT, "application/json");
                    Response responseExecute = this.this$0.getClient().newCall(builder.build()).execute();
                    try {
                        Response resp = responseExecute;
                        HashMap kept = new HashMap();
                        String it = Response.header$default(resp, "retry-after", null, 2, null);
                        if (it != null) {
                            kept.put("retry-after", it);
                        }
                        String it2 = Response.header$default(resp, "date", null, 2, null);
                        if (it2 != null) {
                            kept.put("date", it2);
                        }
                        int iCode = resp.code();
                        ResponseBody responseBodyBody = resp.body();
                        if (responseBodyBody == null || (bArrBytes = responseBodyBody.bytes()) == null) {
                            bArrBytes = new byte[0];
                        }
                        QuotaHttpResponse quotaHttpResponse = new QuotaHttpResponse(iCode, bArrBytes, kept);
                        CloseableKt.closeFinally(responseExecute, null);
                        return quotaHttpResponse;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(responseExecute, th);
                            throw th2;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.quota.QuotaHttpTransport
    public Object get(String url, String bearer, Map<String, String> map, Continuation<? super QuotaHttpResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(url, map, bearer, this, null), continuation);
    }
}

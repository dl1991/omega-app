package com.mibot.core.cap.mcp;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.serialization.json.JsonObject;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "method", "", "params"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.mcp.LegacySseMcpEndpoint$Companion$connect$2$handshake$1", f = "LegacySseMcpClient.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {})
final class LegacySseMcpEndpoint$Companion$connect$2$handshake$1 extends SuspendLambda implements Function3<String, JsonObject, Continuation<? super JsonObject>, Object> {
    final /* synthetic */ OkHttpClient $client;
    final /* synthetic */ Map<String, String> $headers;
    final /* synthetic */ AtomicLong $ids;
    final /* synthetic */ ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> $pending;
    final /* synthetic */ HttpUrl $postUrl;
    final /* synthetic */ int $timeoutSec;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacySseMcpEndpoint$Companion$connect$2$handshake$1(AtomicLong atomicLong, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, int i, HttpUrl httpUrl, Map<String, String> map, OkHttpClient okHttpClient, Continuation<? super LegacySseMcpEndpoint$Companion$connect$2$handshake$1> continuation) {
        super(3, continuation);
        this.$ids = atomicLong;
        this.$pending = concurrentHashMap;
        this.$timeoutSec = i;
        this.$postUrl = httpUrl;
        this.$headers = map;
        this.$client = okHttpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        LegacySseMcpEndpoint$Companion$connect$2$handshake$1 legacySseMcpEndpoint$Companion$connect$2$handshake$1 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$1(this.$ids, this.$pending, this.$timeoutSec, this.$postUrl, this.$headers, this.$client, continuation);
        legacySseMcpEndpoint$Companion$connect$2$handshake$1.L$0 = str;
        legacySseMcpEndpoint$Companion$connect$2$handshake$1.L$1 = jsonObject;
        return legacySseMcpEndpoint$Companion$connect$2$handshake$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String method = (String) this.L$0;
                JsonObject params = (JsonObject) this.L$1;
                this.L$0 = null;
                this.label = 1;
                Object objConnect_tZkwj4A$lambda$11$request = LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$request(this.$ids, this.$pending, this.$timeoutSec, this.$postUrl, this.$headers, this.$client, method, params, this);
                return objConnect_tZkwj4A$lambda$11$request == coroutine_suspended ? coroutine_suspended : objConnect_tZkwj4A$lambda$11$request;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

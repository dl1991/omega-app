package com.mibot.core.cap.mcp;

import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class LegacySseMcpEndpoint$Companion$connect$2$2 extends FunctionReferenceImpl implements Function2<String, Continuation<? super Response>, Object>, SuspendFunction {
    final /* synthetic */ OkHttpClient $client;
    final /* synthetic */ Map<String, String> $headers;
    final /* synthetic */ HttpUrl $postUrl;
    final /* synthetic */ int $timeoutSec;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacySseMcpEndpoint$Companion$connect$2$2(HttpUrl httpUrl, Map<String, String> map, OkHttpClient okHttpClient, int i) {
        super(2, Intrinsics.Kotlin.class, "postRaw", "connect_tZkwj4A$lambda$11$postRaw(Lokhttp3/HttpUrl;Ljava/util/Map;Lokhttp3/OkHttpClient;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.$postUrl = httpUrl;
        this.$headers = map;
        this.$client = okHttpClient;
        this.$timeoutSec = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String p0, Continuation<? super Response> continuation) {
        return LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$postRaw(this.$postUrl, this.$headers, this.$client, this.$timeoutSec, p0, continuation);
    }
}

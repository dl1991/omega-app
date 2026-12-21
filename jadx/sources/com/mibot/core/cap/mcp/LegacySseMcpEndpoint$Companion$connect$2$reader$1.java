package com.mibot.core.cap.mcp;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;
import okhttp3.HttpUrl;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.mcp.LegacySseMcpEndpoint$Companion$connect$2$reader$1", f = "LegacySseMcpClient.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
final class LegacySseMcpEndpoint$Companion$connect$2$reader$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ResponseBody $body;
    final /* synthetic */ CompletableDeferred<HttpUrl> $endpointUrl;
    final /* synthetic */ HttpUrl $parsed;
    final /* synthetic */ ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> $pending;
    final /* synthetic */ LegacySseMcpEndpoint.Companion $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacySseMcpEndpoint$Companion$connect$2$reader$1(LegacySseMcpEndpoint.Companion companion, HttpUrl httpUrl, ResponseBody responseBody, CompletableDeferred<HttpUrl> completableDeferred, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, Continuation<? super LegacySseMcpEndpoint$Companion$connect$2$reader$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = companion;
        this.$parsed = httpUrl;
        this.$body = responseBody;
        this.$endpointUrl = completableDeferred;
        this.$pending = concurrentHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LegacySseMcpEndpoint$Companion$connect$2$reader$1(this.$this_runCatching, this.$parsed, this.$body, this.$endpointUrl, this.$pending, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LegacySseMcpEndpoint$Companion$connect$2$reader$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$this_runCatching.readEvents(this.$parsed, this.$body, this.$endpointUrl, this.$pending, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}

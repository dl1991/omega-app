package com.mibot.core.remote;

import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.InterruptibleKt;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: RelayClient.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.remote.RelayClient$Session$onMessage$3$job$1", f = "RelayClient.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
final class RelayClient$Session$onMessage$3$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ byte[] $body;
    final /* synthetic */ RelayFrame $f;
    final /* synthetic */ WebSocket $webSocket;
    int label;
    final /* synthetic */ RelayClient.Session this$0;
    final /* synthetic */ RelayClient this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RelayClient$Session$onMessage$3$job$1(RelayFrame relayFrame, byte[] bArr, RelayClient.Session session, WebSocket webSocket, RelayClient relayClient, Continuation<? super RelayClient$Session$onMessage$3$job$1> continuation) {
        super(2, continuation);
        this.$f = relayFrame;
        this.$body = bArr;
        this.this$0 = session;
        this.$webSocket = webSocket;
        this.this$1 = relayClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RelayClient$Session$onMessage$3$job$1(this.$f, this.$body, this.this$0, this.$webSocket, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RelayClient$Session$onMessage$3$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12, types: [com.mibot.core.remote.HttpResponse] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r15;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        String method = this.$f.getMethod();
                        String path = this.$f.getPath();
                        Map<String, String> headers = this.$f.getHeaders();
                        byte[] bArr = this.$body;
                        InetAddress byAddress = InetAddress.getByAddress(new byte[]{0, 0, 0, 0});
                        Intrinsics.checkNotNullExpressionValue(byAddress, "getByAddress(...)");
                        final HttpRequest httpRequest = new HttpRequest(method, path, headers, bArr, byAddress, this.$f.getQuery(), "relay|" + this.$f.getClient(), null, 128, null);
                        final RelayClient relayClient = this.this$1;
                        this.label = 1;
                        Object objRunInterruptible$default = InterruptibleKt.runInterruptible$default(null, new Function0() { // from class: com.mibot.core.remote.RelayClient$Session$onMessage$3$job$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RelayClient$Session$onMessage$3$job$1.invokeSuspend$lambda$0(relayClient, httpRequest);
                            }
                        }, this, 1, null);
                        if (objRunInterruptible$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r15 = objRunInterruptible$default;
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        r15 = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    obj = (HttpResponse) r15;
                    this.this$0.reply(this.$webSocket, this.$f.getId(), obj);
                    LinkedHashMap linkedHashMap = this.this$0.jobs;
                    RelayClient.Session session = this.this$0;
                    RelayFrame relayFrame = this.$f;
                    synchronized (linkedHashMap) {
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    obj = obj;
                    this.this$0.reply(this.$webSocket, this.$f.getId(), HttpResponse.Companion.json$default(HttpResponse.INSTANCE, 500, "{\"error\":\"request_failed\"}", null, 4, null));
                    LinkedHashMap linkedHashMap2 = this.this$0.jobs;
                    RelayClient.Session session2 = this.this$0;
                    RelayFrame relayFrame2 = this.$f;
                    synchronized (linkedHashMap2) {
                    }
                } catch (Throwable th) {
                    th = th;
                    LinkedHashMap linkedHashMap3 = this.this$0.jobs;
                    RelayClient.Session session3 = this.this$0;
                    RelayFrame relayFrame3 = this.$f;
                    synchronized (linkedHashMap3) {
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpResponse invokeSuspend$lambda$0(RelayClient this$0, HttpRequest $req) {
        return (HttpResponse) this$0.handle.invoke($req);
    }
}

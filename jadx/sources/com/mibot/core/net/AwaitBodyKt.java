package com.mibot.core.net;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: AwaitBody.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00010\u0006H\u0080@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"awaitBody", ExifInterface.GPS_DIRECTION_TRUE, "Lokhttp3/Call;", "timeoutSec", "", "read", "Lkotlin/Function1;", "Lokhttp3/Response;", "(Lokhttp3/Call;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AwaitBodyKt {
    public static /* synthetic */ Object awaitBody$default(Call call, Integer num, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return awaitBody(call, num, function1, continuation);
    }

    public static final <T> Object awaitBody(final Call $this$awaitBody, Integer timeoutSec, final Function1<? super Response, ? extends T> function1, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl continuation2 = cancellable$iv;
        if (timeoutSec != null) {
            $this$awaitBody.timeout().timeout(timeoutSec.intValue(), TimeUnit.SECONDS);
        }
        continuation2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mibot.core.net.AwaitBodyKt$awaitBody$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                $this$awaitBody.cancel();
            }
        });
        $this$awaitBody.enqueue(new Callback() { // from class: com.mibot.core.net.AwaitBodyKt$awaitBody$2$2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (continuation2.isActive()) {
                    Continuation continuation3 = continuation2;
                    Result.Companion companion = Result.INSTANCE;
                    continuation3.resumeWith(Result.m13175constructorimpl(ResultKt.createFailure(e)));
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!continuation2.isActive()) {
                    response.close();
                    return;
                }
                try {
                    Response response2 = response;
                    try {
                        Object result = function1.invoke(response2);
                        CloseableKt.closeFinally(response2, null);
                        if (continuation2.isActive()) {
                            Continuation continuation3 = continuation2;
                            Result.Companion companion = Result.INSTANCE;
                            continuation3.resumeWith(Result.m13175constructorimpl(result));
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(response2, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    if (continuation2.isActive()) {
                        Continuation continuation4 = continuation2;
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation4.resumeWith(Result.m13175constructorimpl(ResultKt.createFailure(e)));
                    }
                }
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}

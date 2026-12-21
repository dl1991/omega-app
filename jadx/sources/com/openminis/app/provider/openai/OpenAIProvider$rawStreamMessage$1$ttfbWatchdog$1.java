package com.openminis.app.provider.openai;

import com.openminis.app.logging.AppLogger;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.Call;
import okhttp3.Connection;

/* JADX INFO: compiled from: OpenAIProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIProvider$rawStreamMessage$1$ttfbWatchdog$1", f = "OpenAIProvider.kt", i = {0}, l = {1074}, m = "invokeSuspend", n = {"pollMs"}, s = {"J$0"})
final class OpenAIProvider$rawStreamMessage$1$ttfbWatchdog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Call $call;
    final /* synthetic */ long $callStartNanos;
    final /* synthetic */ AtomicBoolean $headersArrived;
    final /* synthetic */ long $ttfbBudgetMs;
    final /* synthetic */ AtomicBoolean $ttfbTimedOut;
    final /* synthetic */ CallWatchState $watchState;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenAIProvider$rawStreamMessage$1$ttfbWatchdog$1(AtomicBoolean atomicBoolean, CallWatchState callWatchState, long j, long j2, AtomicBoolean atomicBoolean2, Call call, Continuation<? super OpenAIProvider$rawStreamMessage$1$ttfbWatchdog$1> continuation) {
        super(2, continuation);
        this.$headersArrived = atomicBoolean;
        this.$watchState = callWatchState;
        this.$callStartNanos = j;
        this.$ttfbBudgetMs = j2;
        this.$ttfbTimedOut = atomicBoolean2;
        this.$call = call;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenAIProvider$rawStreamMessage$1$ttfbWatchdog$1(this.$headersArrived, this.$watchState, this.$callStartNanos, this.$ttfbBudgetMs, this.$ttfbTimedOut, this.$call, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OpenAIProvider$rawStreamMessage$1$ttfbWatchdog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf A[Catch: all -> 0x00db, TryCatch #0 {all -> 0x00db, blocks: (B:30:0x00c1, B:32:0x00cf, B:34:0x00d5), top: B:40:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:8:0x0026->B:47:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        long pollMs;
        String timedOutPhase;
        long budgetS;
        Connection connection;
        Socket socket;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                pollMs = 250;
                timedOutPhase = null;
                break;
            case 1:
                pollMs = this.J$0;
                timedOutPhase = null;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (!this.$headersArrived.get()) {
            long uploadDoneAt = this.$watchState.getUploadDoneAtNanos().get();
            long nowNanos = System.nanoTime();
            if (uploadDoneAt == 0) {
                long elapsedMs = (nowNanos - this.$callStartNanos) / 1000000;
                if (elapsedMs >= 120000) {
                    timedOutPhase = "upload";
                    if (timedOutPhase != null && !this.$headersArrived.get()) {
                        this.$ttfbTimedOut.set(true);
                        if (Intrinsics.areEqual(timedOutPhase, "ttfb")) {
                            budgetS = this.$ttfbBudgetMs / ((long) 1000);
                        } else {
                            budgetS = 120;
                        }
                        AppLogger.INSTANCE.warning("OpenAIProvider", "[T-android-ttfb-upload-split] no response headers (" + timedOutPhase + " phase, " + budgetS + "s) — cancelling call + evicting connection (stale pooled connection?)");
                        this.$call.cancel();
                        try {
                            connection = this.$watchState.getConnection().get();
                            if (connection != null && (socket = connection.socket()) != null) {
                                socket.close();
                                Unit unit = Unit.INSTANCE;
                            }
                        } catch (Throwable th) {
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                }
                this.J$0 = pollMs;
                this.label = 1;
                if (DelayKt.delay(pollMs, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                long sinceUploadMs = (nowNanos - uploadDoneAt) / 1000000;
                if (sinceUploadMs >= this.$ttfbBudgetMs) {
                    timedOutPhase = "ttfb";
                    if (timedOutPhase != null) {
                        this.$ttfbTimedOut.set(true);
                        if (Intrinsics.areEqual(timedOutPhase, "ttfb")) {
                            budgetS = this.$ttfbBudgetMs / ((long) 1000);
                        } else {
                            budgetS = 120;
                        }
                        AppLogger.INSTANCE.warning("OpenAIProvider", "[T-android-ttfb-upload-split] no response headers (" + timedOutPhase + " phase, " + budgetS + "s) — cancelling call + evicting connection (stale pooled connection?)");
                        this.$call.cancel();
                        connection = this.$watchState.getConnection().get();
                        if (connection != null) {
                            socket.close();
                            Unit unit3 = Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                }
                this.J$0 = pollMs;
                this.label = 1;
                if (DelayKt.delay(pollMs, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        if (timedOutPhase != null) {
            this.$ttfbTimedOut.set(true);
            if (Intrinsics.areEqual(timedOutPhase, "ttfb")) {
                budgetS = this.$ttfbBudgetMs / ((long) 1000);
            } else {
                budgetS = 120;
            }
            AppLogger.INSTANCE.warning("OpenAIProvider", "[T-android-ttfb-upload-split] no response headers (" + timedOutPhase + " phase, " + budgetS + "s) — cancelling call + evicting connection (stale pooled connection?)");
            this.$call.cancel();
            connection = this.$watchState.getConnection().get();
            if (connection != null) {
                socket.close();
                Unit unit4 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}

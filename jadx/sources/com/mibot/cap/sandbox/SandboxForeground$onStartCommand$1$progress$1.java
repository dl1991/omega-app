package com.mibot.cap.sandbox;

import android.app.NotificationManager;
import com.mibot.core.cap.sandbox.SandboxStatus;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SandboxForeground.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.SandboxForeground$onStartCommand$1$progress$1", f = "SandboxForeground.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
final class SandboxForeground$onStartCommand$1$progress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NotificationManager $nm;
    int label;
    final /* synthetic */ SandboxForeground this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxForeground$onStartCommand$1$progress$1(SandboxForeground sandboxForeground, NotificationManager notificationManager, Continuation<? super SandboxForeground$onStartCommand$1$progress$1> continuation) {
        super(2, continuation);
        this.this$0 = sandboxForeground;
        this.$nm = notificationManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SandboxForeground$onStartCommand$1$progress$1(this.this$0, this.$nm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SandboxForeground$onStartCommand$1$progress$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                StateFlow<SandboxStatus> status = SandboxState.INSTANCE.get(this.this$0).getStatus();
                final NotificationManager notificationManager = this.$nm;
                final SandboxForeground sandboxForeground = this.this$0;
                this.label = 1;
                if (status.collect(new FlowCollector() { // from class: com.mibot.cap.sandbox.SandboxForeground$onStartCommand$1$progress$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((SandboxStatus) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(SandboxStatus s, Continuation<? super Unit> continuation) {
                        if (s instanceof SandboxStatus.Installing) {
                            notificationManager.notify(20, sandboxForeground.notification(Boxing.boxInt(((SandboxStatus.Installing) s).getPercent())));
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }
}

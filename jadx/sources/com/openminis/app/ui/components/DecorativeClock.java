package com.openminis.app.ui.components;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import com.mibot.cap.phone.setup.RootControl;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: DecorativeAnimation.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0016H\u0007J\b\u0010\u0018\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/components/DecorativeClock;", "", "<init>", "()V", "INTERVAL_NS", "", "_nanos", "Landroidx/compose/runtime/MutableLongState;", "nanos", "Landroidx/compose/runtime/State;", "getNanos", "()Landroidx/compose/runtime/State;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "job", "Lkotlinx/coroutines/Job;", "readers", "", "isRunning", "", "()Z", "acquire", "", "release", RootControl.KEY_START, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DecorativeClock {
    public static final long INTERVAL_NS = 33333333;
    private static Job job;
    private static int readers;
    public static final DecorativeClock INSTANCE = new DecorativeClock();
    private static final MutableLongState _nanos = SnapshotLongStateKt.mutableLongStateOf(0);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(AndroidUiDispatcher.INSTANCE.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    public static final int $stable = 8;

    private DecorativeClock() {
    }

    public final State<Long> getNanos() {
        return _nanos;
    }

    public final boolean isRunning() {
        return job != null;
    }

    public final void acquire() {
        int i = readers;
        readers = i + 1;
        if (i == 0) {
            start();
        }
    }

    public final void release() {
        readers = RangesKt.coerceAtLeast(readers - 1, 0);
        if (readers == 0) {
            Job job2 = job;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            job = null;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.DecorativeClock$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: DecorativeAnimation.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.DecorativeClock$start$1", f = "DecorativeAnimation.kt", i = {0}, l = {111}, m = "invokeSuspend", n = {"last"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            final Ref.LongRef last;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    last = new Ref.LongRef();
                    break;
                case 1:
                    last = (Ref.LongRef) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            do {
                this.L$0 = last;
                this.label = 1;
            } while (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.components.DecorativeClock$start$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DecorativeClock.AnonymousClass1.invokeSuspend$lambda$0(last, ((Long) obj).longValue());
                }
            }, this) != coroutine_suspended);
            return coroutine_suspended;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Ref.LongRef $last, long now) {
            if (now - $last.element >= DecorativeClock.INTERVAL_NS) {
                $last.element = now;
                DecorativeClock._nanos.setLongValue(now);
            }
            return Unit.INSTANCE;
        }
    }

    private final void start() {
        job = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }
}

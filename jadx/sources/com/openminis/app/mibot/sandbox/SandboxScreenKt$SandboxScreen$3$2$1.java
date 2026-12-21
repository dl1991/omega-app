package com.openminis.app.mibot.sandbox;

import android.content.Context;
import androidx.compose.runtime.State;
import com.omegabot.core.SandboxDoctor;
import com.openminis.app.sandbox.RootfsManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SandboxScreen.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$3$2$1", f = "SandboxScreen.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
final class SandboxScreenKt$SandboxScreen$3$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ RootfsManager $mgr;
    final /* synthetic */ State<SandboxDoctor.Report> $report$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxScreenKt$SandboxScreen$3$2$1(RootfsManager rootfsManager, State<SandboxDoctor.Report> state, Context context, Continuation<? super SandboxScreenKt$SandboxScreen$3$2$1> continuation) {
        super(2, continuation);
        this.$mgr = rootfsManager;
        this.$report$delegate = state;
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SandboxScreenKt$SandboxScreen$3$2$1 sandboxScreenKt$SandboxScreen$3$2$1 = new SandboxScreenKt$SandboxScreen$3$2$1(this.$mgr, this.$report$delegate, this.$ctx, continuation);
        sandboxScreenKt$SandboxScreen$3$2$1.L$0 = obj;
        return sandboxScreenKt$SandboxScreen$3$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SandboxScreenKt$SandboxScreen$3$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (SandboxScreenKt.AnonymousClass3.invoke$lambda$0(this.$report$delegate) == null && this.$mgr.isInstalled()) {
                        Context context = this.$ctx;
                        Result.Companion companion = Result.INSTANCE;
                        SandboxDoctor sandboxDoctor = SandboxDoctor.INSTANCE;
                        this.label = 1;
                        Object objCheck = sandboxDoctor.check(context, this);
                        if (objCheck == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objCheck;
                        try {
                            Result.m13175constructorimpl((SandboxDoctor.Report) $result);
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    Result.m13175constructorimpl((SandboxDoctor.Report) $result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

package com.openminis.app.ui.sandbox;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/sandbox/MirrorTestResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSpeedTestViewModel$runAllTests$1$deferred$1$1", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MirrorSpeedTestViewModel$runAllTests$1$deferred$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MirrorTestResult>, Object> {
    final /* synthetic */ MirrorEntry $mirror;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MirrorSpeedTestViewModel$runAllTests$1$deferred$1$1(MirrorEntry mirrorEntry, Continuation<? super MirrorSpeedTestViewModel$runAllTests$1$deferred$1$1> continuation) {
        super(2, continuation);
        this.$mirror = mirrorEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MirrorSpeedTestViewModel$runAllTests$1$deferred$1$1(this.$mirror, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MirrorTestResult> continuation) {
        return ((MirrorSpeedTestViewModel$runAllTests$1$deferred$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return MirrorSpeedTestViewModel.INSTANCE.testMirror(this.$mirror);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.openminis.app.sandbox;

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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GlobalShellThrottle.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.GlobalShellThrottle$run$liveAtAdmission$1", f = "GlobalShellThrottle.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
final class GlobalShellThrottle$run$liveAtAdmission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ Ref.IntRef $lastLive;
    final /* synthetic */ Ref.BooleanRef $queued;
    final /* synthetic */ String $tag;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlobalShellThrottle$run$liveAtAdmission$1(String str, Ref.BooleanRef booleanRef, Ref.IntRef intRef, Continuation<? super GlobalShellThrottle$run$liveAtAdmission$1> continuation) {
        super(2, continuation);
        this.$tag = str;
        this.$queued = booleanRef;
        this.$lastLive = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GlobalShellThrottle$run$liveAtAdmission$1(this.$tag, this.$queued, this.$lastLive, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((GlobalShellThrottle$run$liveAtAdmission$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                GlobalShellThrottle globalShellThrottle = GlobalShellThrottle.INSTANCE;
                String str = this.$tag;
                final Ref.BooleanRef booleanRef = this.$queued;
                final Ref.IntRef intRef = this.$lastLive;
                this.label = 1;
                Object objAdmit = globalShellThrottle.admit(str, new Function1() { // from class: com.openminis.app.sandbox.GlobalShellThrottle$run$liveAtAdmission$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GlobalShellThrottle$run$liveAtAdmission$1.invokeSuspend$lambda$0(booleanRef, intRef, ((Integer) obj).intValue());
                    }
                }, this);
                if (objAdmit == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAdmit;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Ref.BooleanRef $queued, Ref.IntRef $lastLive, int live) {
        $queued.element = true;
        $lastLive.element = live;
        return Unit.INSTANCE;
    }
}

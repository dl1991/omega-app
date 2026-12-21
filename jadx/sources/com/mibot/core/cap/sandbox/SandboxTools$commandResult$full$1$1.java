package com.mibot.core.cap.sandbox;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools$commandResult$full$1$1", f = "SandboxTools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SandboxTools$commandResult$full$1$1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ CommandResult $r;
    final /* synthetic */ SandboxTools $this_runCatching;
    final /* synthetic */ String $ws;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTools$commandResult$full$1$1(SandboxTools sandboxTools, String str, CommandResult commandResult, Continuation<? super SandboxTools$commandResult$full$1$1> continuation) {
        super(1, continuation);
        this.$this_runCatching = sandboxTools;
        this.$ws = str;
        this.$r = commandResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SandboxTools$commandResult$full$1$1(this.$this_runCatching, this.$ws, this.$r, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((SandboxTools$commandResult$full$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return this.$this_runCatching.sandbox.saveOutput(this.$ws, this.$r.getOutput());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.mibot.cap.sandbox;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/lang/Process;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$openProcess$process$1$p$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$openProcess$process$1$p$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Process>, Object> {
    final /* synthetic */ List<String> $cmd;
    final /* synthetic */ Map<String, String> $env;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$openProcess$process$1$p$1(List<String> list, Map<String, String> map, Continuation<? super AndroidSandbox$openProcess$process$1$p$1> continuation) {
        super(2, continuation);
        this.$cmd = list;
        this.$env = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSandbox$openProcess$process$1$p$1(this.$cmd, this.$env, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Process> continuation) {
        return ((AndroidSandbox$openProcess$process$1$p$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ProcessBuilder $this$invokeSuspend_u24lambda_u240 = new ProcessBuilder(this.$cmd).redirectErrorStream(false);
                Map<String, String> map = this.$env;
                $this$invokeSuspend_u24lambda_u240.environment().clear();
                $this$invokeSuspend_u24lambda_u240.environment().putAll(map);
                return $this$invokeSuspend_u24lambda_u240.start();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

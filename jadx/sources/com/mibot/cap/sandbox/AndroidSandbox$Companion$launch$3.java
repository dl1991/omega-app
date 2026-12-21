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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$Companion$launch$3", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$Companion$launch$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $cmd;
    final /* synthetic */ Map<String, String> $env;
    final /* synthetic */ Function1<ProcessBuilder, Process> $start;
    final /* synthetic */ Ref.ObjectRef<Process> $started;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidSandbox$Companion$launch$3(Ref.ObjectRef<Process> objectRef, Function1<? super ProcessBuilder, ? extends Process> function1, List<String> list, Map<String, String> map, Continuation<? super AndroidSandbox$Companion$launch$3> continuation) {
        super(2, continuation);
        this.$started = objectRef;
        this.$start = function1;
        this.$cmd = list;
        this.$env = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSandbox$Companion$launch$3(this.$started, this.$start, this.$cmd, this.$env, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AndroidSandbox$Companion$launch$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<Process> objectRef = this.$started;
                Function1<ProcessBuilder, Process> function1 = this.$start;
                ProcessBuilder $this$invokeSuspend_u24lambda_u240 = new ProcessBuilder(this.$cmd).redirectErrorStream(true);
                Map<String, String> map = this.$env;
                $this$invokeSuspend_u24lambda_u240.environment().clear();
                $this$invokeSuspend_u24lambda_u240.environment().putAll(map);
                Unit unit = Unit.INSTANCE;
                Intrinsics.checkNotNullExpressionValue($this$invokeSuspend_u24lambda_u240, "apply(...)");
                objectRef.element = function1.invoke($this$invokeSuspend_u24lambda_u240);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.openminis.app.sandbox;

import java.io.BufferedWriter;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PersistentShell.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.PersistentShell$executeCommand$2$result$1", f = "PersistentShell.kt", i = {}, l = {818}, m = "invokeSuspend", n = {}, s = {})
final class PersistentShell$executeCommand$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>>, Object> {
    final /* synthetic */ Function1<String, Unit> $lineCallback;
    final /* synthetic */ String $marker;
    final /* synthetic */ String $wrappedCommand;
    final /* synthetic */ BufferedWriter $writer;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ PersistentShell this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PersistentShell$executeCommand$2$result$1(String str, Function1<? super String, Unit> function1, PersistentShell persistentShell, BufferedWriter bufferedWriter, String str2, Continuation<? super PersistentShell$executeCommand$2$result$1> continuation) {
        super(2, continuation);
        this.$marker = str;
        this.$lineCallback = function1;
        this.this$0 = persistentShell;
        this.$writer = bufferedWriter;
        this.$wrappedCommand = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersistentShell$executeCommand$2$result$1(this.$marker, this.$lineCallback, this.this$0, this.$writer, this.$wrappedCommand, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, Integer>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Integer>> continuation) {
        return ((PersistentShell$executeCommand$2$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = this.$marker;
                Function1<String, Unit> function1 = this.$lineCallback;
                final PersistentShell persistentShell = this.this$0;
                BufferedWriter bufferedWriter = this.$writer;
                String str2 = this.$wrappedCommand;
                this.L$0 = str;
                this.L$1 = function1;
                this.L$2 = persistentShell;
                this.L$3 = bufferedWriter;
                this.L$4 = str2;
                this.label = 1;
                PersistentShell$executeCommand$2$result$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl cont = cancellable$iv;
                PersistentShell.CommandCallback cb = new PersistentShell.CommandCallback(str, null, function1, null, null, 26, null);
                cb.setOnComplete(new Function2<String, Integer, Unit>() { // from class: com.openminis.app.sandbox.PersistentShell$executeCommand$2$result$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str3, Integer num) {
                        invoke(str3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String output, int exitCode) {
                        Intrinsics.checkNotNullParameter(output, "output");
                        if (cont.isActive()) {
                            CancellableContinuation<Pair<String, Integer>> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(new Pair(output, Integer.valueOf(exitCode))));
                        }
                    }
                });
                persistentShell.pendingCallback = cb;
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.sandbox.PersistentShell$executeCommand$2$result$1$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        persistentShell.pendingCallback = null;
                    }
                });
                try {
                    bufferedWriter.write(str2);
                    bufferedWriter.flush();
                    break;
                } catch (Exception e) {
                    persistentShell.pendingCallback = null;
                    if (cont.isActive()) {
                        Result.Companion companion = Result.INSTANCE;
                        cont.resumeWith(Result.m13175constructorimpl(new Pair("[Write error: " + e.getMessage() + "]", Boxing.boxInt(-1))));
                    }
                }
                Object $result2 = cancellable$iv.getResult();
                if ($result2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return $result2;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

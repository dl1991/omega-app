package com.openminis.app.ui.terminal;

import com.openminis.app.sandbox.TerminalSession;
import com.openminis.app.ui.terminal.emulator.TerminalEmulator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.terminal.TerminalScreenKt$TerminalScreen$1$1", f = "TerminalScreen.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
final class TerminalScreenKt$TerminalScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TerminalEmulator $emulator;
    final /* synthetic */ TerminalSession $terminalSession;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TerminalScreenKt$TerminalScreen$1$1(TerminalSession terminalSession, TerminalEmulator terminalEmulator, Continuation<? super TerminalScreenKt$TerminalScreen$1$1> continuation) {
        super(2, continuation);
        this.$terminalSession = terminalSession;
        this.$emulator = terminalEmulator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TerminalScreenKt$TerminalScreen$1$1(this.$terminalSession, this.$emulator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TerminalScreenKt$TerminalScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SharedFlow<byte[]> outputBytes = this.$terminalSession.getOutputBytes();
                final TerminalEmulator terminalEmulator = this.$emulator;
                this.label = 1;
                if (outputBytes.collect(new FlowCollector() { // from class: com.openminis.app.ui.terminal.TerminalScreenKt$TerminalScreen$1$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((byte[]) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(byte[] bytes, Continuation<? super Unit> continuation) {
                        TerminalEmulator.feed$default(terminalEmulator, bytes, 0, 2, null);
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

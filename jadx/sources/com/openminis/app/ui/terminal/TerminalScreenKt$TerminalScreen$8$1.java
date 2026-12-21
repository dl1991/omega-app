package com.openminis.app.ui.terminal;

import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.openminis.app.terminal.MinisOpenUrlBroker;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.terminal.TerminalScreenKt$TerminalScreen$8$1", f = "TerminalScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TerminalScreenKt$TerminalScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Uri> $pendingUrl$delegate;
    final /* synthetic */ MutableState<String> $previewUrl$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TerminalScreenKt$TerminalScreen$8$1(State<? extends Uri> state, MutableState<String> mutableState, Continuation<? super TerminalScreenKt$TerminalScreen$8$1> continuation) {
        super(2, continuation);
        this.$pendingUrl$delegate = state;
        this.$previewUrl$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TerminalScreenKt$TerminalScreen$8$1(this.$pendingUrl$delegate, this.$previewUrl$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TerminalScreenKt$TerminalScreen$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Uri uri = TerminalScreenKt.TerminalScreen$lambda$22(this.$pendingUrl$delegate);
                if (uri == null) {
                    return Unit.INSTANCE;
                }
                if (MinisOpenUrlBroker.INSTANCE.isWebScheme(uri.getScheme())) {
                    this.$previewUrl$delegate.setValue(uri.toString());
                }
                MinisOpenUrlBroker.INSTANCE.consume();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

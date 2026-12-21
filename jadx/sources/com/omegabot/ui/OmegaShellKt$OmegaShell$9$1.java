package com.omegabot.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaShellKt$OmegaShell$9$1", f = "OmegaShell.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaShellKt$OmegaShell$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $dbgEngine$delegate;
    final /* synthetic */ MutableState<Boolean> $engineSheet$delegate;
    final /* synthetic */ MutableIntState $tab$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaShellKt$OmegaShell$9$1(State<Boolean> state, MutableIntState mutableIntState, MutableState<Boolean> mutableState, Continuation<? super OmegaShellKt$OmegaShell$9$1> continuation) {
        super(2, continuation);
        this.$dbgEngine$delegate = state;
        this.$tab$delegate = mutableIntState;
        this.$engineSheet$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaShellKt$OmegaShell$9$1(this.$dbgEngine$delegate, this.$tab$delegate, this.$engineSheet$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaShellKt$OmegaShell$9$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (OmegaShellKt.OmegaShell$lambda$29(this.$dbgEngine$delegate)) {
                    OmegaShellKt.OmegaShell$lambda$4(this.$tab$delegate, 0);
                    OmegaShellKt.OmegaShell$lambda$12(this.$engineSheet$delegate, true);
                    OmegaShellDebug.INSTANCE.getOpenEngine().setValue(Boxing.boxBoolean(false));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

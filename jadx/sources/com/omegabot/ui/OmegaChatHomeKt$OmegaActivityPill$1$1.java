package com.omegabot.ui;

import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.State;
import com.omegabot.core.OmegaEngine;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaChatHomeKt$OmegaActivityPill$1$1", f = "OmegaChatHome.kt", i = {}, l = {327}, m = "invokeSuspend", n = {}, s = {})
final class OmegaChatHomeKt$OmegaActivityPill$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<OmegaEngine.Snapshot> $engine$delegate;
    final /* synthetic */ MutableLongState $now$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaChatHomeKt$OmegaActivityPill$1$1(State<OmegaEngine.Snapshot> state, MutableLongState mutableLongState, Continuation<? super OmegaChatHomeKt$OmegaActivityPill$1$1> continuation) {
        super(2, continuation);
        this.$engine$delegate = state;
        this.$now$delegate = mutableLongState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaChatHomeKt$OmegaActivityPill$1$1(this.$engine$delegate, this.$now$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (OmegaChatHomeKt.OmegaActivityPill$lambda$82(this.$engine$delegate).getRunning()) {
            this.$now$delegate.setLongValue(System.currentTimeMillis());
            this.label = 1;
            if (DelayKt.delay(1000L, (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

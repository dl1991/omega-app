package com.openminis.app.ui.sessions;

import androidx.compose.runtime.MutableState;
import com.openminis.app.sandbox.ContainerDns;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$3$1$1$result$1$1", f = "SessionListScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionListScreenKt$SessionListScreen$13$1$3$1$1$result$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $done;
    final /* synthetic */ MutableState<Pair<Integer, Integer>> $multiExportProgress$delegate;
    final /* synthetic */ int $total;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionListScreenKt$SessionListScreen$13$1$3$1$1$result$1$1(int i, int i2, MutableState<Pair<Integer, Integer>> mutableState, Continuation<? super SessionListScreenKt$SessionListScreen$13$1$3$1$1$result$1$1> continuation) {
        super(2, continuation);
        this.$done = i;
        this.$total = i2;
        this.$multiExportProgress$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListScreenKt$SessionListScreen$13$1$3$1$1$result$1$1(this.$done, this.$total, this.$multiExportProgress$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                SessionListScreenKt.SessionListScreen$lambda$82(this.$multiExportProgress$delegate, TuplesKt.to(Boxing.boxInt(this.$done), Boxing.boxInt(this.$total)));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

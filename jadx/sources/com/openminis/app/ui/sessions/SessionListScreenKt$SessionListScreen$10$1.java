package com.openminis.app.ui.sessions;

import androidx.compose.foundation.lazy.LazyListState;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$10$1", f = "SessionListScreen.kt", i = {}, l = {897}, m = "invokeSuspend", n = {}, s = {})
final class SessionListScreenKt$SessionListScreen$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ SessionListViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionListScreenKt$SessionListScreen$10$1(SessionListViewModel sessionListViewModel, LazyListState lazyListState, Continuation<? super SessionListScreenKt$SessionListScreen$10$1> continuation) {
        super(2, continuation);
        this.$viewModel = sessionListViewModel;
        this.$listState = lazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListScreenKt$SessionListScreen$10$1(this.$viewModel, this.$listState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SessionListScreenKt$SessionListScreen$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MutableSharedFlow<Unit> newTopSessionEvent = this.$viewModel.getNewTopSessionEvent();
                final SessionListViewModel sessionListViewModel = this.$viewModel;
                final LazyListState lazyListState = this.$listState;
                this.label = 1;
                if (newTopSessionEvent.collect(new FlowCollector() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$10$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((Unit) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(Unit it, Continuation<? super Unit> continuation) {
                        if (sessionListViewModel.isSearchActive().getValue().booleanValue() || sessionListViewModel.isSelecting().getValue().booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        Object objAnimateScrollToItem$default = LazyListState.animateScrollToItem$default(lazyListState, 0, 0, continuation, 2, null);
                        return objAnimateScrollToItem$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateScrollToItem$default : Unit.INSTANCE;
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

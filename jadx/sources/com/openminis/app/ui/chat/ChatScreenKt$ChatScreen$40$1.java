package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import com.openminis.app.R;
import com.openminis.app.provider.ImageBudget;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$40$1", f = "ChatScreen.kt", i = {}, l = {2663}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$40$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$40$1(ChatViewModel chatViewModel, SnackbarHostState snackbarHostState, Context context, Continuation<? super ChatScreenKt$ChatScreen$40$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$snackbarHostState = snackbarHostState;
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$40$1(this.$viewModel, this.$snackbarHostState, this.$context, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SharedFlow<ImageBudget.BudgetResult> imageBudgetEvent = this.$viewModel.getImageBudgetEvent();
                final SnackbarHostState snackbarHostState = this.$snackbarHostState;
                final Context context = this.$context;
                this.label = 1;
                if (imageBudgetEvent.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$40$1.1
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((ImageBudget.BudgetResult) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(ImageBudget.BudgetResult ev, Continuation<? super Unit> continuation) {
                        if (ev.getDroppedCount() <= 0) {
                            return Unit.INSTANCE;
                        }
                        SnackbarHostState snackbarHostState2 = snackbarHostState;
                        String string = context.getString(R.string.image_budget_total_exceeded);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        Object objShowSnackbar$default = SnackbarHostState.showSnackbar$default(snackbarHostState2, string, (String) null, false, (SnackbarDuration) null, continuation, 14, (Object) null);
                        return objShowSnackbar$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShowSnackbar$default : Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }
}

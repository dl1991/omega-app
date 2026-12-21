package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TokenUsageSheet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.TokenUsageSheetKt$TokenUsageSheet$1$1", f = "TokenUsageSheet.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
final class TokenUsageSheetKt$TokenUsageSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ChatViewModel.SessionTokenStats> $stats$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TokenUsageSheetKt$TokenUsageSheet$1$1(ChatViewModel chatViewModel, MutableState<ChatViewModel.SessionTokenStats> mutableState, Continuation<? super TokenUsageSheetKt$TokenUsageSheet$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$stats$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TokenUsageSheetKt$TokenUsageSheet$1$1(this.$viewModel, this.$stats$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        MutableState<ChatViewModel.SessionTokenStats> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState = this.$stats$delegate;
                this.L$0 = mutableState;
                this.label = 1;
                Object objLoadSessionTokenStats = this.$viewModel.loadSessionTokenStats((Continuation) this);
                if (objLoadSessionTokenStats == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objLoadSessionTokenStats;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                MutableState<ChatViewModel.SessionTokenStats> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue((ChatViewModel.SessionTokenStats) $result);
        return Unit.INSTANCE;
    }
}

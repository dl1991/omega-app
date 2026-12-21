package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatToolDetailUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatToolDetailUIKt$LazyRevealToolText$1$1", f = "ChatToolDetailUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatToolDetailUIKt$LazyRevealToolText$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $nearBottom$delegate;
    final /* synthetic */ MutableState<Integer> $revealed$delegate;
    final /* synthetic */ int $total;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatToolDetailUIKt$LazyRevealToolText$1$1(int i, State<Boolean> state, MutableState<Integer> mutableState, Continuation<? super ChatToolDetailUIKt$LazyRevealToolText$1$1> continuation) {
        super(2, continuation);
        this.$total = i;
        this.$nearBottom$delegate = state;
        this.$revealed$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatToolDetailUIKt$LazyRevealToolText$1$1(this.$total, this.$nearBottom$delegate, this.$revealed$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatToolDetailUIKt$LazyRevealToolText$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$17(this.$nearBottom$delegate) && ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$11(this.$revealed$delegate) < this.$total) {
                    ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$12(this.$revealed$delegate, RangesKt.coerceAtMost(ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$11(this.$revealed$delegate) + 5, this.$total));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

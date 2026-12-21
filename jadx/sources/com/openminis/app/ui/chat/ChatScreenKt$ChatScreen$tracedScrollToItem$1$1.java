package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import com.openminis.app.diagnostics.StreamJitterProbe;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "source", "", "idx", "", "off"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$tracedScrollToItem$1$1", f = "ChatScreen.kt", i = {}, l = {1285}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$tracedScrollToItem$1$1 extends SuspendLambda implements Function4<String, Integer, Integer, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $listState;
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$tracedScrollToItem$1$1(LazyListState lazyListState, Continuation<? super ChatScreenKt$ChatScreen$tracedScrollToItem$1$1> continuation) {
        super(4, continuation);
        this.$listState = lazyListState;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(String str, Integer num, Integer num2, Continuation<? super Unit> continuation) {
        return invoke(str, num.intValue(), num2.intValue(), continuation);
    }

    public final Object invoke(String str, int i, int i2, Continuation<? super Unit> continuation) {
        ChatScreenKt$ChatScreen$tracedScrollToItem$1$1 chatScreenKt$ChatScreen$tracedScrollToItem$1$1 = new ChatScreenKt$ChatScreen$tracedScrollToItem$1$1(this.$listState, continuation);
        chatScreenKt$ChatScreen$tracedScrollToItem$1$1.L$0 = str;
        chatScreenKt$ChatScreen$tracedScrollToItem$1$1.I$0 = i;
        chatScreenKt$ChatScreen$tracedScrollToItem$1$1.I$1 = i2;
        return chatScreenKt$ChatScreen$tracedScrollToItem$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String source = (String) this.L$0;
                    int idx = this.I$0;
                    int off = this.I$1;
                    AppLogger this_$iv = AppLogger.INSTANCE;
                    LazyListState lazyListState = this.$listState;
                    if (!this_$iv.isDebugMuted("ScrollSrc")) {
                        this_$iv.debug("ScrollSrc", "scrollToItem src=" + source + " idx=" + idx + " off=" + off + " canBwd=" + lazyListState.getCanScrollBackward() + " firstIdx=" + lazyListState.getFirstVisibleItemIndex() + " firstOff=" + lazyListState.getFirstVisibleItemScrollOffset() + " inProgress=" + lazyListState.isScrollInProgress());
                    }
                    StreamJitterProbe.scroll(source, idx);
                    LazyListState lazyListState2 = this.$listState;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    if (lazyListState2.scrollToItem(idx, off, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}

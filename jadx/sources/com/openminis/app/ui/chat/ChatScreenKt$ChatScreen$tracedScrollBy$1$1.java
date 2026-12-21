package com.openminis.app.ui.chat;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListState;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "source", "", "delta", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$tracedScrollBy$1$1", f = "ChatScreen.kt", i = {}, l = {1293}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$tracedScrollBy$1$1 extends SuspendLambda implements Function3<String, Float, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $listState;
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$tracedScrollBy$1$1(LazyListState lazyListState, Continuation<? super ChatScreenKt$ChatScreen$tracedScrollBy$1$1> continuation) {
        super(3, continuation);
        this.$listState = lazyListState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(String str, Float f, Continuation<? super Unit> continuation) {
        return invoke(str, f.floatValue(), continuation);
    }

    public final Object invoke(String str, float f, Continuation<? super Unit> continuation) {
        ChatScreenKt$ChatScreen$tracedScrollBy$1$1 chatScreenKt$ChatScreen$tracedScrollBy$1$1 = new ChatScreenKt$ChatScreen$tracedScrollBy$1$1(this.$listState, continuation);
        chatScreenKt$ChatScreen$tracedScrollBy$1$1.L$0 = str;
        chatScreenKt$ChatScreen$tracedScrollBy$1$1.F$0 = f;
        return chatScreenKt$ChatScreen$tracedScrollBy$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String source = (String) this.L$0;
                    float delta = this.F$0;
                    AppLogger.INSTANCE.debug("ScrollSrc", "scrollBy src=" + source + " delta=" + delta + " canBwd=" + this.$listState.getCanScrollBackward() + " firstIdx=" + this.$listState.getFirstVisibleItemIndex() + " firstOff=" + this.$listState.getFirstVisibleItemScrollOffset());
                    LazyListState lazyListState = this.$listState;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    Object objScrollBy = ScrollExtensionsKt.scrollBy(lazyListState, delta, this);
                    if (objScrollBy == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objScrollBy;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Boxing.boxFloat(((Number) $result).floatValue());
                Result.m13175constructorimpl($result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return Unit.INSTANCE;
    }
}

package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.State;
import com.openminis.app.data.FileMentionIndex;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$6$2$2$1", f = "ChatScreen.kt", i = {}, l = {6207}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$5$6$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<FileMentionIndex.Entry>> $mentionEntries$delegate;
    final /* synthetic */ LazyListState $mentionListState;
    final /* synthetic */ State<Integer> $mentionSelectedIndex$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$5$6$2$2$1(LazyListState lazyListState, State<Integer> state, State<? extends List<FileMentionIndex.Entry>> state2, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$5$6$2$2$1> continuation) {
        super(2, continuation);
        this.$mentionListState = lazyListState;
        this.$mentionSelectedIndex$delegate = state;
        this.$mentionEntries$delegate = state2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$5$6$2$2$1(this.$mentionListState, this.$mentionSelectedIndex$delegate, this.$mentionEntries$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int idx = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$129(this.$mentionSelectedIndex$delegate);
                boolean z = false;
                if (idx >= 0 && idx < ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$127(this.$mentionEntries$delegate).size()) {
                    z = true;
                }
                if (z) {
                    this.label = 1;
                    if (LazyListState.animateScrollToItem$default(this.$mentionListState, idx, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}

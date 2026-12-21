package com.openminis.app.ui.chat;

import com.openminis.app.data.model.LLMMessage;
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

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$compactAllImpl$1$1$2", f = "ChatViewModel.kt", i = {}, l = {4309}, m = "invokeSuspend", n = {}, s = {})
public final class ChatViewModel$compactAllImpl$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $existing;
    final /* synthetic */ List<LLMMessage> $toCompact;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatViewModel$compactAllImpl$1$1$2(ChatViewModel chatViewModel, List<LLMMessage> list, String str, Continuation<? super ChatViewModel$compactAllImpl$1$1$2> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
        this.$toCompact = list;
        this.$existing = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$compactAllImpl$1$1$2(this.this$0, this.$toCompact, this.$existing, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objGenerateCompactSummaryWithSplitting = this.this$0.generateCompactSummaryWithSplitting(this.$toCompact, this.$existing, 0, (Continuation) this);
                if (objGenerateCompactSummaryWithSplitting == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objGenerateCompactSummaryWithSplitting;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

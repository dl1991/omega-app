package com.openminis.app.ui.chat;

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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$executeShellCommand$result$1$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$executeShellCommand$result$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $assistantId;
    final /* synthetic */ String $cleanedLine;
    final /* synthetic */ String $currentText;
    final /* synthetic */ List<AssistantBlock> $toolBlocks;
    final /* synthetic */ String $toolId;
    final /* synthetic */ Long $turnGen;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$executeShellCommand$result$1$1(Long l, ChatViewModel chatViewModel, String str, String str2, String str3, String str4, List<AssistantBlock> list, Continuation<? super ChatViewModel$executeShellCommand$result$1$1> continuation) {
        super(2, continuation);
        this.$turnGen = l;
        this.this$0 = chatViewModel;
        this.$toolId = str;
        this.$cleanedLine = str2;
        this.$assistantId = str3;
        this.$currentText = str4;
        this.$toolBlocks = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$executeShellCommand$result$1$1(this.$turnGen, this.this$0, this.$toolId, this.$cleanedLine, this.$assistantId, this.$currentText, this.$toolBlocks, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (this.$turnGen != null && !this.this$0.liveTurn.isLive(this.$turnGen.longValue())) {
                    this.this$0.noteStopLateLine(this.$toolId, this.$cleanedLine, "main");
                    return Unit.INSTANCE;
                }
                ChatViewModel.updateAssistantMessage$default(this.this$0, this.$assistantId, this.$currentText, true, this.$toolBlocks, false, 16, null);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

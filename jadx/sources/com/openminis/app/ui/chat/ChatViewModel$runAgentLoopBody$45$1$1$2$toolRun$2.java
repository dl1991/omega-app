package com.openminis.app.ui.chat;

import com.openminis.app.tools.ToolExecutionResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/tools/ToolExecutionResult;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$45$1$1$2$toolRun$2", f = "ChatViewModel.kt", i = {}, l = {13719}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$runAgentLoopBody$45$1$1$2$toolRun$2 extends SuspendLambda implements Function1<Continuation<? super ToolExecutionResult>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $accumulatedText;
    final /* synthetic */ List<AssistantBlock> $allToolBlocks;
    final /* synthetic */ String $argsStr;
    final /* synthetic */ Ref.ObjectRef<String> $assistantId;
    final /* synthetic */ String $id;
    final /* synthetic */ String $name;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$runAgentLoopBody$45$1$1$2$toolRun$2(ChatViewModel chatViewModel, String str, String str2, String str3, List<AssistantBlock> list, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Continuation<? super ChatViewModel$runAgentLoopBody$45$1$1$2$toolRun$2> continuation) {
        super(1, continuation);
        this.this$0 = chatViewModel;
        this.$name = str;
        this.$argsStr = str2;
        this.$id = str3;
        this.$allToolBlocks = list;
        this.$assistantId = objectRef;
        this.$accumulatedText = objectRef2;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChatViewModel$runAgentLoopBody$45$1$1$2$toolRun$2(this.this$0, this.$name, this.$argsStr, this.$id, this.$allToolBlocks, this.$assistantId, this.$accumulatedText, continuation);
    }

    public final Object invoke(Continuation<? super ToolExecutionResult> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ChatViewModel chatViewModel = this.this$0;
                String str = this.$name;
                String str2 = this.$argsStr;
                String str3 = this.$id;
                List<AssistantBlock> list = this.$allToolBlocks;
                Intrinsics.checkNotNull(list);
                this.label = 1;
                Object objExecuteTool = chatViewModel.executeTool(str, str2, str3, list, (String) this.$assistantId.element, (String) this.$accumulatedText.element, (Continuation) this);
                return objExecuteTool == coroutine_suspended ? coroutine_suspended : objExecuteTool;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

package com.openminis.app.ui.chat;

import androidx.compose.runtime.State;
import com.openminis.app.logging.AppLogger;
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
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$18$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$18$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<String> $inputText$delegate;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$18$1(String str, ChatViewModel chatViewModel, State<String> state, Continuation<? super ChatScreenKt$ChatScreen$18$1> continuation) {
        super(2, continuation);
        this.$sessionId = str;
        this.$viewModel = chatViewModel;
        this.$inputText$delegate = state;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$18$1(this.$sessionId, this.$viewModel, this.$inputText$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ChatViewModelStore.PendingTransfer transfer = ChatViewModelStore.INSTANCE.consumePendingTransfer(this.$sessionId);
                if (transfer == null) {
                    return Unit.INSTANCE;
                }
                AppLogger.INSTANCE.info("ChatScreen", "[MoveTo] draining transfer into session=" + this.$sessionId + " text=" + transfer.getInputText().length() + "ch attachments=" + transfer.getAttachments().size());
                ChatViewModelUiStateExtKt.clearAttachments(this.$viewModel);
                if (transfer.getInputText().length() > 0) {
                    String sep = ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate).length() > 0 ? "\n" : "";
                    this.$viewModel.setInputText(ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate) + sep + transfer.getInputText());
                }
                for (InputAttachment a : transfer.getAttachments()) {
                    ChatViewModelUiStateExtKt.addAttachment(this.$viewModel, a);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

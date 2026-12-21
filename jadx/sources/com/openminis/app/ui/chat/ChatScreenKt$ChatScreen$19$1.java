package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$19$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$19$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<TextFieldValue> $inputFieldValue$delegate;
    final /* synthetic */ State<String> $inputText$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$19$1(ChatViewModel chatViewModel, MutableState<TextFieldValue> mutableState, State<String> state, Continuation<? super ChatScreenKt$ChatScreen$19$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$inputFieldValue$delegate = mutableState;
        this.$inputText$delegate = state;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$19$1(this.$viewModel, this.$inputFieldValue$delegate, this.$inputText$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(ChatScreenKt.ChatScreen$lambda$68(this.$inputFieldValue$delegate).getText(), ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate))) {
                    Integer numConsumePendingCaret = this.$viewModel.consumePendingCaret();
                    int caret = numConsumePendingCaret != null ? RangesKt.coerceIn(numConsumePendingCaret.intValue(), 0, ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate).length()) : ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate).length();
                    this.$inputFieldValue$delegate.setValue(new TextFieldValue(ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate), TextRangeKt.TextRange(caret), (TextRange) null, (DefaultConstructorMarker) null));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

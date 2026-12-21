package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$17$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$17$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<AssistantBlock>> $lastToolBlocks$delegate;
    final /* synthetic */ State<String> $selectedToolDetailId$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$50$3$2$1$2$17$1(ChatViewModel chatViewModel, State<String> state, MutableState<List<AssistantBlock>> mutableState, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$17$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$selectedToolDetailId$delegate = state;
        this.$lastToolBlocks$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$2$17$1(this.$viewModel, this.$selectedToolDetailId$delegate, this.$lastToolBlocks$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String id = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$83(this.$selectedToolDetailId$delegate);
                if (id == null) {
                    return Unit.INSTANCE;
                }
                Iterable $this$none$iv = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$70(this.$lastToolBlocks$delegate);
                boolean z = true;
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    for (Object element$iv : $this$none$iv) {
                        AssistantBlock it = (AssistantBlock) element$iv;
                        if (Intrinsics.areEqual(it.getId(), id)) {
                            z = false;
                        }
                    }
                }
                if (z) {
                    ChatViewModelUiStateExtKt.closeToolDetail(this.$viewModel);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

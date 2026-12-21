package com.openminis.app.ui.chat;

import com.openminis.app.data.FileMentionIndex;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/FileMentionIndex$Entry;", "<unused var>", "filter", ""}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$mentionEntries$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$mentionEntries$1 extends SuspendLambda implements Function3<List<? extends FileMentionIndex.Entry>, String, Continuation<? super List<? extends FileMentionIndex.Entry>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$mentionEntries$1(ChatViewModel chatViewModel, Continuation<? super ChatViewModel$mentionEntries$1> continuation) {
        super(3, continuation);
        this.this$0 = chatViewModel;
    }

    public final Object invoke(List<FileMentionIndex.Entry> list, String str, Continuation<? super List<FileMentionIndex.Entry>> continuation) {
        ChatViewModel$mentionEntries$1 chatViewModel$mentionEntries$1 = new ChatViewModel$mentionEntries$1(this.this$0, continuation);
        chatViewModel$mentionEntries$1.L$0 = str;
        return chatViewModel$mentionEntries$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String filter = (String) this.L$0;
                return this.this$0.getFileMentionIndex().matches(filter, 50);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

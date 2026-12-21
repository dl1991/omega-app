package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {492}, m = "invokeSuspend$emit", n = {"encoding", "writer", "$this$coroutineScope", "encoder", "rows", "pixels", "count"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
final class ChatExportRenderer$drawImage$2$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    ChatExportRenderer$drawImage$2$emit$1(Continuation<? super ChatExportRenderer$drawImage$2$emit$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ChatExportRenderer$drawImage$2.invokeSuspend$emit(null, null, null, null, null, null, 0, this);
    }
}

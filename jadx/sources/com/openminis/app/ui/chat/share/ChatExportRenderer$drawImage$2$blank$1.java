package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer$drawImage$2", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {TarConstants.SPARSELEN_GNU_SPARSE}, m = "invokeSuspend$blank", n = {"encoding", "writer", "$this$coroutineScope", "encoder", "rows", "outWidth", "page", "remaining", "n"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"})
final class ChatExportRenderer$drawImage$2$blank$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    ChatExportRenderer$drawImage$2$blank$1(Continuation<? super ChatExportRenderer$drawImage$2$blank$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ChatExportRenderer$drawImage$2.invokeSuspend$blank(null, null, 0.0f, 0, 0, null, null, null, null, null, 0.0f, this);
    }
}

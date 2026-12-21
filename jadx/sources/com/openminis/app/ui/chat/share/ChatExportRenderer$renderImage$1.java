package com.openminis.app.ui.chat.share;

import androidx.core.app.NotificationCompat;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0, 0}, l = {446, 455}, m = "renderImage-Bx497Mc", n = {"this", "parts", ChatSearchUnits.TITLE, NotificationCompat.CATEGORY_PROGRESS, "canvasDp", "pageColor"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "J$0"})
final class ChatExportRenderer$renderImage$1 extends ContinuationImpl {
    float F$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatExportRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatExportRenderer$renderImage$1(ChatExportRenderer chatExportRenderer, Continuation<? super ChatExportRenderer$renderImage$1> continuation) {
        super(continuation);
        this.this$0 = chatExportRenderer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m10980renderImageBx497Mc(null, 0.0f, null, 0L, null, this);
    }
}

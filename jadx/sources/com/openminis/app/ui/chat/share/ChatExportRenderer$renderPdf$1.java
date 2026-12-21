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
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatExportRenderer", f = "ChatExportRenderer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {686, 712, 715}, m = "renderPdf-ZkgLGzA", n = {"this", "parts", ChatSearchUnits.TITLE, NotificationCompat.CATEGORY_PROGRESS, "file", "doc", "footerPaint", "openPage", "openIndex", "cursor", "part", "canvasDp", "pageColor", "density", "viewWidthPx", "m", "pageWidth", "pageHeight", "contentHeight", "index$iv", "index", "this", "parts", ChatSearchUnits.TITLE, NotificationCompat.CATEGORY_PROGRESS, "file", "doc", "footerPaint", "openPage", "openIndex", "cursor", "canvasDp", "pageColor", "density", "viewWidthPx", "m", "pageWidth", "pageHeight", "contentHeight", "index$iv", "this", "parts", "file", "doc", "openPage", "openIndex", "pageWidth", "pageHeight"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "F$0", "J$0", "F$1", "I$0", "F$2", "I$1", "I$2", "F$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "F$0", "J$0", "F$1", "I$0", "F$2", "I$1", "I$2", "F$3", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
final class ChatExportRenderer$renderPdf$1 extends ContinuationImpl {
    float F$0;
    float F$1;
    float F$2;
    float F$3;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatExportRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatExportRenderer$renderPdf$1(ChatExportRenderer chatExportRenderer, Continuation<? super ChatExportRenderer$renderPdf$1> continuation) {
        super(continuation);
        this.this$0 = chatExportRenderer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m10981renderPdfZkgLGzA(null, 0.0f, null, 0L, 0L, null, this);
    }
}

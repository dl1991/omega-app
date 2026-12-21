package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", "Lcom/openminis/app/ui/chat/KatexRenderResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1", f = "StreamingMarkdownText.kt", i = {0, 1, 1, 2, 2, 2}, l = {3157, 3167, 3170}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState", "full", "$this$produceState", "full", "destination$iv$iv"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$3"})
final class StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1 extends SuspendLambda implements Function2<ProduceStateScope<List<? extends KatexRenderResult>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $fontSizeCssPx;
    final /* synthetic */ boolean $isDark;
    final /* synthetic */ String $latex;
    final /* synthetic */ int $maxWidthPx;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1(String str, int i, Context context, boolean z, int i2, Continuation<? super StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1> continuation) {
        super(2, continuation);
        this.$latex = str;
        this.$maxWidthPx = i;
        this.$context = context;
        this.$isDark = z;
        this.$fontSizeCssPx = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1 streamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1 = new StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1(this.$latex, this.$maxWidthPx, this.$context, this.$isDark, this.$fontSizeCssPx, continuation);
        streamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1.L$0 = obj;
        return streamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<List<KatexRenderResult>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<List<? extends KatexRenderResult>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<List<KatexRenderResult>>) produceStateScope, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0110  */
    /* JADX WARN: Code duplicated, block: B:33:0x0131 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0132  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0132 -> B:35:0x0141). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$render(Context context, boolean isDark, int fontSizeCssPx, String tex, Continuation<? super KatexRenderResult> continuation) {
        return KatexWebViewPool.INSTANCE.render(context, tex, true, isDark, fontSizeCssPx, continuation);
    }
}

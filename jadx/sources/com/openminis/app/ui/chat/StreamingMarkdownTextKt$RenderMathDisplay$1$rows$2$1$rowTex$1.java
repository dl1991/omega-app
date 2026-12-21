package com.openminis.app.ui.chat;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "candidate", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1", f = "StreamingMarkdownText.kt", i = {}, l = {3168}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1 extends SuspendLambda implements Function2<String, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $fontSizeCssPx;
    final /* synthetic */ boolean $isDark;
    final /* synthetic */ int $maxWidthPx;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1(int i, Context context, boolean z, int i2, Continuation<? super StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1> continuation) {
        super(2, continuation);
        this.$maxWidthPx = i;
        this.$context = context;
        this.$isDark = z;
        this.$fontSizeCssPx = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1 streamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1 = new StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1(this.$maxWidthPx, this.$context, this.$isDark, this.$fontSizeCssPx, continuation);
        streamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1.L$0 = obj;
        return streamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Boolean> continuation) {
        return ((StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1$rowTex$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String candidate = (String) this.L$0;
                this.label = 1;
                Object objInvokeSuspend$render = StreamingMarkdownTextKt$RenderMathDisplay$1$rows$2$1.invokeSuspend$render(this.$context, this.$isDark, this.$fontSizeCssPx, candidate, this);
                if (objInvokeSuspend$render == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objInvokeSuspend$render;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        KatexRenderResult katexRenderResult = (KatexRenderResult) $result;
        return Boxing.boxBoolean(((katexRenderResult == null || (bitmap = katexRenderResult.getBitmap()) == null) ? Integer.MAX_VALUE : bitmap.getWidth()) <= this.$maxWidthPx);
    }
}

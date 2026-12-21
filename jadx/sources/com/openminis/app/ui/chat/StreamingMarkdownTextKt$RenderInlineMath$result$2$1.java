package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/openminis/app/ui/chat/KatexRenderResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderInlineMath$result$2$1", f = "StreamingMarkdownText.kt", i = {}, l = {2998}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$RenderInlineMath$result$2$1 extends SuspendLambda implements Function2<ProduceStateScope<KatexRenderResult>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $fontSizeCssPx;
    final /* synthetic */ boolean $isDark;
    final /* synthetic */ String $latex;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$RenderInlineMath$result$2$1(Context context, String str, boolean z, int i, Continuation<? super StreamingMarkdownTextKt$RenderInlineMath$result$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$latex = str;
        this.$isDark = z;
        this.$fontSizeCssPx = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StreamingMarkdownTextKt$RenderInlineMath$result$2$1 streamingMarkdownTextKt$RenderInlineMath$result$2$1 = new StreamingMarkdownTextKt$RenderInlineMath$result$2$1(this.$context, this.$latex, this.$isDark, this.$fontSizeCssPx, continuation);
        streamingMarkdownTextKt$RenderInlineMath$result$2$1.L$0 = obj;
        return streamingMarkdownTextKt$RenderInlineMath$result$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<KatexRenderResult> produceStateScope, Continuation<? super Unit> continuation) {
        return ((StreamingMarkdownTextKt$RenderInlineMath$result$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                produceStateScope = (ProduceStateScope) this.L$0;
                this.L$0 = produceStateScope;
                this.label = 1;
                Object objRender = KatexWebViewPool.INSTANCE.render(this.$context, this.$latex, false, this.$isDark, this.$fontSizeCssPx, this);
                if (objRender == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRender;
                break;
            case 1:
                ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                produceStateScope = produceStateScope2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        produceStateScope.setValue($result);
        return Unit.INSTANCE;
    }
}

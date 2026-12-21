package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/MdBlock;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$3$1$computed$1", f = "StreamingMarkdownText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$MarkdownBlockBody$3$1$computed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MdBlock>>, Object> {
    final /* synthetic */ MdColors $mdColors;
    final /* synthetic */ String $rawText;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$MarkdownBlockBody$3$1$computed$1(String str, MdColors mdColors, Continuation<? super StreamingMarkdownTextKt$MarkdownBlockBody$3$1$computed$1> continuation) {
        super(2, continuation);
        this.$rawText = str;
        this.$mdColors = mdColors;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamingMarkdownTextKt$MarkdownBlockBody$3$1$computed$1(this.$rawText, this.$mdColors, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MdBlock>> continuation) {
        return ((StreamingMarkdownTextKt$MarkdownBlockBody$3$1$computed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                List<MdBlock> listBlocks = MarkdownParseCaches.INSTANCE.blocks(this.$rawText);
                MarkdownParseCaches.INSTANCE.prewarm(listBlocks, this.$mdColors);
                return listBlocks;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

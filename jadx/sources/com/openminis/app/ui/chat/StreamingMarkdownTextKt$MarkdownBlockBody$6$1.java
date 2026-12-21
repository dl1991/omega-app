package com.openminis.app.ui.chat;

import com.openminis.app.logging.AppLogger;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$6$1", f = "StreamingMarkdownText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$MarkdownBlockBody$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $rawText;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$MarkdownBlockBody$6$1(String str, Continuation<? super StreamingMarkdownTextKt$MarkdownBlockBody$6$1> continuation) {
        super(2, continuation);
        this.$rawText = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamingMarkdownTextKt$MarkdownBlockBody$6$1(this.$rawText, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StreamingMarkdownTextKt$MarkdownBlockBody$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                AppLogger.INSTANCE.info("StreamDegrade", "live fragment over 8000 chars (" + this.$rawText.length() + ") rendered as a plain tail");
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

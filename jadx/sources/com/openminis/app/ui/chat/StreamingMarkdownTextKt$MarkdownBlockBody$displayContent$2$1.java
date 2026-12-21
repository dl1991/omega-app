package com.openminis.app.ui.chat;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.SnapshotStateKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1", f = "StreamingMarkdownText.kt", i = {}, l = {1321}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1 extends SuspendLambda implements Function2<ProduceStateScope<String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $rawText;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1(String str, Continuation<? super StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1> continuation) {
        super(2, continuation);
        this.$rawText = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1 streamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1 = new StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1(this.$rawText, continuation);
        streamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1.L$0 = obj;
        return streamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<String> produceStateScope, Continuation<? super Unit> continuation) {
        return ((StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final ProduceStateScope $this$produceState = (ProduceStateScope) this.L$0;
                final String str = this.$rawText;
                this.label = 1;
                if (FlowKt.conflate(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1.invokeSuspend$lambda$0(str);
                    }
                })).collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$displayContent$2$1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((String) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(String it, Continuation<? super Unit> continuation) {
                        $this$produceState.setValue(it);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$0(String $rawText) {
        return $rawText;
    }
}

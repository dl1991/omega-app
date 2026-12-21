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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1", f = "StreamingMarkdownText.kt", i = {}, l = {863}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1 extends SuspendLambda implements Function2<ProduceStateScope<String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $content;
    final /* synthetic */ boolean $isStreaming;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1(boolean z, String str, Continuation<? super StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1> continuation) {
        super(2, continuation);
        this.$isStreaming = z;
        this.$content = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> streamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1 = new StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1(this.$isStreaming, this.$content, continuation);
        streamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1.L$0 = obj;
        return streamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1;
    }

    public final Object invoke(ProduceStateScope<String> produceStateScope, Continuation<? super Unit> continuation) {
        return create(produceStateScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final ProduceStateScope $this$produceState = (ProduceStateScope) this.L$0;
                if (!this.$isStreaming) {
                    $this$produceState.setValue(this.$content);
                    return Unit.INSTANCE;
                }
                final String str = this.$content;
                this.label = 1;
                if (FlowKt.conflate(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1.invokeSuspend$lambda$0(str);
                    }
                })).collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$StreamingMarkdownTextBody$displayContent$2$1.2
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((String) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(String latest, Continuation<? super Unit> continuation) {
                        $this$produceState.setValue(latest);
                        Object objDelay = DelayKt.delay(StreamingMarkdownTextKt.streamingThrottleFor(latest), continuation);
                        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$0(String $content) {
        return $content;
    }
}

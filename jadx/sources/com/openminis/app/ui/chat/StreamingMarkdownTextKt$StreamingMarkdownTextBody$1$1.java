package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$StreamingMarkdownTextBody$1$1", f = "StreamingMarkdownText.kt", i = {0}, l = {875}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
final class StreamingMarkdownTextKt$StreamingMarkdownTextBody$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<MdBlock>> $blocks$delegate;
    final /* synthetic */ State<String> $displayContent$delegate;
    final /* synthetic */ MdColors $mdColors;
    final /* synthetic */ IncrementalParseState $parseState;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$StreamingMarkdownTextBody$1$1(IncrementalParseState incrementalParseState, State<String> state, MdColors mdColors, MutableState<List<MdBlock>> mutableState, Continuation<? super StreamingMarkdownTextKt$StreamingMarkdownTextBody$1$1> continuation) {
        super(2, continuation);
        this.$parseState = incrementalParseState;
        this.$displayContent$delegate = state;
        this.$mdColors = mdColors;
        this.$blocks$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> streamingMarkdownTextKt$StreamingMarkdownTextBody$1$1 = new StreamingMarkdownTextKt$StreamingMarkdownTextBody$1$1(this.$parseState, this.$displayContent$delegate, this.$mdColors, this.$blocks$delegate, continuation);
        streamingMarkdownTextKt$StreamingMarkdownTextBody$1$1.L$0 = obj;
        return streamingMarkdownTextKt$StreamingMarkdownTextBody$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$LaunchedEffect;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$LaunchedEffect = (CoroutineScope) this.L$0;
                this.L$0 = $this$LaunchedEffect;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new StreamingMarkdownTextKt$StreamingMarkdownTextBody$1$1$computed$1(this.$parseState, this.$displayContent$delegate, this.$mdColors, null), (Continuation) this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                CoroutineScope $this$LaunchedEffect2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                $this$LaunchedEffect = $this$LaunchedEffect2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List computed = (List) $result;
        JobKt.ensureActive($this$LaunchedEffect.getCoroutineContext());
        this.$blocks$delegate.setValue(computed);
        return Unit.INSTANCE;
    }
}

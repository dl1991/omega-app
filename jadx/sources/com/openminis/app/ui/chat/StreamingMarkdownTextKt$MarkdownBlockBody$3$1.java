package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import com.openminis.app.logging.AppLogger;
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
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$3$1", f = "StreamingMarkdownText.kt", i = {0, 0}, l = {1231}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "tStartNs"}, s = {"L$0", "J$0"})
final class StreamingMarkdownTextKt$MarkdownBlockBody$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MdColors $mdColors;
    final /* synthetic */ MutableState<List<MdBlock>> $parsed$delegate;
    final /* synthetic */ String $rawText;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$MarkdownBlockBody$3$1(String str, MdColors mdColors, MutableState<List<MdBlock>> mutableState, Continuation<? super StreamingMarkdownTextKt$MarkdownBlockBody$3$1> continuation) {
        super(2, continuation);
        this.$rawText = str;
        this.$mdColors = mdColors;
        this.$parsed$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> streamingMarkdownTextKt$MarkdownBlockBody$3$1 = new StreamingMarkdownTextKt$MarkdownBlockBody$3$1(this.$rawText, this.$mdColors, this.$parsed$delegate, continuation);
        streamingMarkdownTextKt$MarkdownBlockBody$3$1.L$0 = obj;
        return streamingMarkdownTextKt$MarkdownBlockBody$3$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$LaunchedEffect;
        long tStartNs;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$LaunchedEffect = (CoroutineScope) this.L$0;
                tStartNs = System.nanoTime();
                this.L$0 = $this$LaunchedEffect;
                this.J$0 = tStartNs;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new StreamingMarkdownTextKt$MarkdownBlockBody$3$1$computed$1(this.$rawText, this.$mdColors, null), (Continuation) this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                long tStartNs2 = this.J$0;
                $this$LaunchedEffect = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                tStartNs = tStartNs2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List computed = (List) $result;
        JobKt.ensureActive($this$LaunchedEffect.getCoroutineContext());
        this.$parsed$delegate.setValue(computed);
        AppLogger.INSTANCE.info("Perf", "[Perf][ColdParse] step=coldParse.offmain chars=" + this.$rawText.length() + " blocks=" + computed.size() + " parseMs=" + ((System.nanoTime() - tStartNs) / ((long) 1000000)));
        return Unit.INSTANCE;
    }
}

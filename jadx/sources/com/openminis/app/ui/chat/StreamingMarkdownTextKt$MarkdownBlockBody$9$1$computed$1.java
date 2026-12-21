package com.openminis.app.ui.chat;

import androidx.compose.runtime.State;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/MdBlock;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownBlockBody$9$1$computed$1", f = "StreamingMarkdownText.kt", i = {}, l = {1342}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$MarkdownBlockBody$9$1$computed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MdBlock>>, Object> {
    final /* synthetic */ State<String> $displayContent$delegate;
    final /* synthetic */ String[] $liveDepositKey;
    final /* synthetic */ MdColors $mdColors;
    final /* synthetic */ IncrementalParseState $parseState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$MarkdownBlockBody$9$1$computed$1(IncrementalParseState incrementalParseState, State<String> state, MdColors mdColors, String[] strArr, Continuation<? super StreamingMarkdownTextKt$MarkdownBlockBody$9$1$computed$1> continuation) {
        super(2, continuation);
        this.$parseState = incrementalParseState;
        this.$displayContent$delegate = state;
        this.$mdColors = mdColors;
        this.$liveDepositKey = strArr;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamingMarkdownTextKt$MarkdownBlockBody$9$1$computed$1(this.$parseState, this.$displayContent$delegate, this.$mdColors, this.$liveDepositKey, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MdBlock>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object markdownIncremental = StreamingMarkdownTextKt.parseMarkdownIncremental(StreamingMarkdownTextKt.MarkdownBlockBody$lambda$93(this.$displayContent$delegate), this.$parseState, (Continuation) this);
                if (markdownIncremental == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = markdownIncremental;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MdColors mdColors = this.$mdColors;
        String[] strArr = this.$liveDepositKey;
        State<String> state = this.$displayContent$delegate;
        List<? extends MdBlock> list = (List) $result;
        if (list.size() > 1) {
            MarkdownParseCaches.INSTANCE.prewarm(CollectionsKt.dropLast(list, 1), mdColors);
        }
        if (CollectionsKt.lastOrNull(list) instanceof MdBlock.Paragraph) {
            MarkdownParseCaches.INSTANCE.prewarmLiveTail(list, mdColors);
        } else {
            MdBlock last = (MdBlock) CollectionsKt.lastOrNull(list);
            if (last != null) {
                MarkdownParseCaches.INSTANCE.prewarm(CollectionsKt.listOf(last), mdColors);
            }
        }
        String prev = strArr[0];
        if (prev != null && !Intrinsics.areEqual(prev, StreamingMarkdownTextKt.MarkdownBlockBody$lambda$93(state))) {
            MarkdownParseCaches.INSTANCE.removeBlocks(prev);
        }
        MarkdownParseCaches.INSTANCE.putBlocks(StreamingMarkdownTextKt.MarkdownBlockBody$lambda$93(state), list);
        strArr[0] = StreamingMarkdownTextKt.MarkdownBlockBody$lambda$93(state);
        return $result;
    }
}

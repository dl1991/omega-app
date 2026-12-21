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
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/MdBlock;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$MarkdownDocument$1$1$computed$1", f = "StreamingMarkdownText.kt", i = {0, SendReturnMode.PREF_SEND}, l = {5035, 959}, m = "invokeSuspend", n = {"$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$0"})
final class StreamingMarkdownTextKt$MarkdownDocument$1$1$computed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MdBlock>>, Object> {
    final /* synthetic */ String $content;
    final /* synthetic */ MdColors $mdColors;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$MarkdownDocument$1$1$computed$1(String str, MdColors mdColors, Continuation<? super StreamingMarkdownTextKt$MarkdownDocument$1$1$computed$1> continuation) {
        super(2, continuation);
        this.$content = str;
        this.$mdColors = mdColors;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamingMarkdownTextKt$MarkdownDocument$1$1$computed$1(this.$content, this.$mdColors, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MdBlock>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    public final Object invokeSuspend(Object $result) throws Throwable {
        String str;
        Semaphore $this$withPermit$iv;
        Semaphore $this$withPermit$iv2;
        Semaphore $this$withPermit$iv3;
        Throwable th;
        Object markdownBlocks;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Semaphore $this$withPermit$iv4 = StreamingMarkdownTextKt.markdownParseGate;
                str = this.$content;
                this.L$0 = $this$withPermit$iv4;
                this.L$1 = str;
                this.label = 1;
                if ($this$withPermit$iv4.acquire((Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withPermit$iv = $this$withPermit$iv4;
                $this$withPermit$iv2 = null;
                try {
                    this.L$0 = $this$withPermit$iv;
                    this.L$1 = null;
                    this.label = 2;
                    markdownBlocks = StreamingMarkdownTextKt.parseMarkdownBlocks(str, this);
                    if (markdownBlocks == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = markdownBlocks;
                    $this$withPermit$iv3 = $this$withPermit$iv;
                    try {
                        List<? extends MdBlock> list = (List) $result;
                        $this$withPermit$iv3.release();
                        MarkdownParseCaches.INSTANCE.prewarm(list, this.$mdColors);
                        return list;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withPermit$iv3.release();
                        throw th;
                    }
                } catch (Throwable th3) {
                    $this$withPermit$iv3 = $this$withPermit$iv;
                    th = th3;
                    $this$withPermit$iv3.release();
                    throw th;
                }
            case SendReturnMode.PREF_SEND /* 1 */:
                $this$withPermit$iv2 = null;
                str = (String) this.L$1;
                $this$withPermit$iv = (Semaphore) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = $this$withPermit$iv;
                this.L$1 = null;
                this.label = 2;
                markdownBlocks = StreamingMarkdownTextKt.parseMarkdownBlocks(str, this);
                if (markdownBlocks == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = markdownBlocks;
                $this$withPermit$iv3 = $this$withPermit$iv;
                List<? extends MdBlock> list2 = (List) $result;
                $this$withPermit$iv3.release();
                MarkdownParseCaches.INSTANCE.prewarm(list2, this.$mdColors);
                return list2;
            case 2:
                $this$withPermit$iv3 = (Semaphore) this.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $this$withPermit$iv2 = null;
                    List<? extends MdBlock> list3 = (List) $result;
                    $this$withPermit$iv3.release();
                    MarkdownParseCaches.INSTANCE.prewarm(list3, this.$mdColors);
                    return list3;
                } catch (Throwable th4) {
                    th = th4;
                    $this$withPermit$iv3.release();
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

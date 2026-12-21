package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "raws", "", ""}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1", f = "StreamingMarkdownText.kt", i = {0, 0}, l = {5035}, m = "invokeSuspend", n = {"raw", "$this$withPermit$iv"}, s = {"L$1", "L$2"})
final class StreamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MdColors $mdColors;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1(MdColors mdColors, Continuation<? super StreamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1> continuation) {
        super(2, continuation);
        this.$mdColors = mdColors;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> streamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1 = new StreamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1(this.$mdColors, continuation);
        streamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1.L$0 = obj;
        return streamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1;
    }

    public final Object invoke(List<String> list, Continuation<? super Unit> continuation) {
        return create(list, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    /* JADX WARN: Code duplicated, block: B:12:0x005d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005b -> B:13:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            switch(r1) {
                case 0: goto L28;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L11:
            r1 = 0
            java.lang.Object r2 = r10.L$3
            com.openminis.app.ui.chat.MdColors r2 = (com.openminis.app.ui.chat.MdColors) r2
            java.lang.Object r3 = r10.L$2
            kotlinx.coroutines.sync.Semaphore r3 = (kotlinx.coroutines.sync.Semaphore) r3
            java.lang.Object r4 = r10.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r10.L$0
            java.util.Iterator r5 = (java.util.Iterator) r5
            kotlin.ResultKt.throwOnFailure(r11)
            r6 = r1
            r1 = r10
            goto L5e
        L28:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r1 = r10.L$0
            java.util.List r1 = (java.util.List) r1
            java.util.Iterator r2 = r1.iterator()
            r1 = r10
            r5 = r2
        L35:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L81
            java.lang.Object r2 = r5.next()
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            kotlinx.coroutines.sync.Semaphore r3 = com.openminis.app.ui.chat.StreamingMarkdownTextKt.access$getMarkdownParseGate$p()
            com.openminis.app.ui.chat.MdColors r2 = r1.$mdColors
            r6 = 0
            r7 = r1
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r1.L$0 = r5
            r1.L$1 = r4
            r1.L$2 = r3
            r1.L$3 = r2
            r8 = 1
            r1.label = r8
            java.lang.Object r7 = r3.acquire(r7)
            if (r7 != r0) goto L5e
            return r0
        L5e:
            r7 = 0
            com.openminis.app.ui.chat.MarkdownParseCaches r8 = com.openminis.app.ui.chat.MarkdownParseCaches.INSTANCE     // Catch: java.lang.Throwable -> L7c
            com.openminis.app.ui.chat.MarkdownParseCaches r9 = com.openminis.app.ui.chat.MarkdownParseCaches.INSTANCE     // Catch: java.lang.Throwable -> L7c
            java.util.List r9 = r9.blocks(r4)     // Catch: java.lang.Throwable -> L7c
            r8.prewarm(r9, r2)     // Catch: java.lang.Throwable -> L7c
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7c
            r3.release()
            r2 = r3
            kotlin.coroutines.CoroutineContext r2 = r1.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r2)
            goto L35
        L7c:
            r0 = move-exception
            r3.release()
            throw r0
        L81:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.StreamingMarkdownTextKt$rememberMarkdownPrewarmer$1$fn$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

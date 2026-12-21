package com.openminis.app.ui.chat;

import com.openminis.app.provider.LLMProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$firstChunkWatchdog$1", f = "ChatViewModel.kt", i = {0}, l = {11849}, m = "invokeSuspend", n = {"waited"}, s = {"J$0"})
final class ChatViewModel$runAgentLoopBody$firstChunkWatchdog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<LLMProvider> $currentProvider;
    final /* synthetic */ String $diagSid;
    final /* synthetic */ AtomicBoolean $firstChunkSeen;
    final /* synthetic */ int $turn;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$runAgentLoopBody$firstChunkWatchdog$1(AtomicBoolean atomicBoolean, String str, int i, Ref.ObjectRef<LLMProvider> objectRef, Continuation<? super ChatViewModel$runAgentLoopBody$firstChunkWatchdog$1> continuation) {
        super(2, continuation);
        this.$firstChunkSeen = atomicBoolean;
        this.$diagSid = str;
        this.$turn = i;
        this.$currentProvider = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$runAgentLoopBody$firstChunkWatchdog$1(this.$firstChunkSeen, this.$diagSid, this.$turn, this.$currentProvider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatViewModel$runAgentLoopBody$firstChunkWatchdog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:12:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0034 -> B:13:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 10000(0x2710, double:4.9407E-320)
            switch(r1) {
                case 0: goto L1a;
                case 1: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L13:
            long r4 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            r1 = r11
            goto L37
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            r4 = 0
            r1 = r11
        L20:
            java.util.concurrent.atomic.AtomicBoolean r6 = r1.$firstChunkSeen
            boolean r6 = r6.get()
            if (r6 != 0) goto L8d
            r6 = r1
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r1.J$0 = r4
            r7 = 1
            r1.label = r7
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r2, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            java.util.concurrent.atomic.AtomicBoolean r6 = r1.$firstChunkSeen
            boolean r6 = r6.get()
            if (r6 != 0) goto L8d
            long r4 = r4 + r2
            java.lang.String r6 = r1.$diagSid
            int r7 = r1.$turn
            kotlin.jvm.internal.Ref$ObjectRef<com.openminis.app.provider.LLMProvider> r8 = r1.$currentProvider
            T r8 = r8.element
            java.lang.Class r8 = r8.getClass()
            java.lang.String r8 = r8.getSimpleName()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "[T-STALL-DIAG] stream NO-FIRST-CHUNK sid="
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r6 = r9.append(r6)
            java.lang.String r9 = " turn="
            java.lang.StringBuilder r6 = r6.append(r9)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " waitedMs="
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.String r7 = " provider="
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r7 = " — request sent, provider has returned NOTHING (not even message_start)"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.io.PrintStream r7 = java.lang.System.out
            r7.println(r6)
            goto L20
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$firstChunkWatchdog$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

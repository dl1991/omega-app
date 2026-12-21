package com.openminis.app.service;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionConcurrencyManager.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.service.SessionConcurrencyManager$acquireSlot$watchdog$1", f = "SessionConcurrencyManager.kt", i = {0}, l = {110}, m = "invokeSuspend", n = {"waited"}, s = {"J$0"})
final class SessionConcurrencyManager$acquireSlot$watchdog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $sessionId;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionConcurrencyManager$acquireSlot$watchdog$1(String str, Continuation<? super SessionConcurrencyManager$acquireSlot$watchdog$1> continuation) {
        super(2, continuation);
        this.$sessionId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionConcurrencyManager$acquireSlot$watchdog$1(this.$sessionId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SessionConcurrencyManager$acquireSlot$watchdog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0033 -> B:11:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0035
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 10000(0x2710, double:4.9407E-320)
            switch(r2) {
                case 0: goto L1e;
                case 1: goto L15;
                default: goto Ld;
            }
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L15:
            r2 = r20
            long r5 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r2)
            r7 = r0
            goto L36
        L1e:
            kotlin.ResultKt.throwOnFailure(r20)
            r2 = r20
            r5 = 0
            r7 = r0
        L26:
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.J$0 = r5
            r9 = 1
            r7.label = r9
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r3, r8)
            if (r8 != r1) goto L36
            return r1
        L36:
            long r5 = r5 + r3
            java.lang.String r8 = r7.$sessionId
            kotlinx.coroutines.flow.MutableStateFlow r9 = com.openminis.app.service.SessionConcurrencyManager.access$get_runningSessions$p()
            java.lang.Object r9 = r9.getValue()
            r10 = r9
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.lang.String r9 = ","
            r11 = r9
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            r17 = 62
            r18 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            java.lang.String r9 = kotlin.collections.CollectionsKt.joinToString$default(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            kotlinx.coroutines.flow.MutableStateFlow r10 = com.openminis.app.service.SessionConcurrencyManager.access$get_suspendedSessions$p()
            java.lang.Object r10 = r10.getValue()
            java.util.List r10 = (java.util.List) r10
            int r10 = r10.size()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "[T-STALL-DIAG] slot STILL-WAITING sid="
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r8 = r11.append(r8)
            java.lang.String r11 = " waitedMs="
            java.lang.StringBuilder r8 = r8.append(r11)
            java.lang.StringBuilder r8 = r8.append(r5)
            java.lang.String r11 = " holders="
            java.lang.StringBuilder r8 = r8.append(r11)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r9 = " queueDepth="
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r10)
            java.lang.String r9 = " — if these holders are not live turns, slots have LEAKED"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.io.PrintStream r9 = java.lang.System.out
            r9.println(r8)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.service.SessionConcurrencyManager$acquireSlot$watchdog$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

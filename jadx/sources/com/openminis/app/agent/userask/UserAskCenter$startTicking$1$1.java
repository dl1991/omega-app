package com.openminis.app.agent.userask;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserAskCenter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.agent.userask.UserAskCenter$startTicking$1$1", f = "UserAskCenter.kt", i = {0}, l = {289}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class UserAskCenter$startTicking$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    UserAskCenter$startTicking$1$1(Continuation<? super UserAskCenter$startTicking$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UserAskCenter$startTicking$1$1 userAskCenter$startTicking$1$1 = new UserAskCenter$startTicking$1$1(continuation);
        userAskCenter$startTicking$1$1.L$0 = obj;
        return userAskCenter$startTicking$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserAskCenter$startTicking$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0023 A[PHI: r1 r3
      0x0023: PHI (r1v3 '$this$launch' kotlinx.coroutines.CoroutineScope) = (r1v2 '$this$launch' kotlinx.coroutines.CoroutineScope), (r1v4 '$this$launch' kotlinx.coroutines.CoroutineScope) binds: [B:7:0x001b, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r3v1 com.openminis.app.agent.userask.UserAskCenter$startTicking$1$1) = 
      (r3v0 com.openminis.app.agent.userask.UserAskCenter$startTicking$1$1)
      (r3v2 com.openminis.app.agent.userask.UserAskCenter$startTicking$1$1)
     binds: [B:7:0x001b, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0036 -> B:13:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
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
            r2 = 1
            switch(r1) {
                case 0: goto L1b;
                case 1: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L12:
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r12)
            r3 = r11
            goto L39
        L1b:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            r3 = r11
        L23:
            boolean r4 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
            if (r4 == 0) goto L84
            r4 = r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r3.L$0 = r1
            r3.label = r2
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r5, r4)
            if (r4 != r0) goto L39
            return r0
        L39:
            com.openminis.app.agent.userask.UserAskCenter r4 = com.openminis.app.agent.userask.UserAskCenter.INSTANCE
            r5 = 0
            r7 = 0
            com.openminis.app.agent.userask.UserAskCenter.tick$app_githubDebug$default(r4, r5, r2, r7)
            kotlinx.coroutines.flow.MutableStateFlow r4 = com.openminis.app.agent.userask.UserAskCenter.access$get_asks$p()
            java.lang.Object r4 = r4.getValue()
            java.util.Map r4 = (java.util.Map) r4
            java.util.Collection r4 = r4.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r5 = 0
            boolean r6 = r4 instanceof java.util.Collection
            if (r6 == 0) goto L61
            r6 = r4
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L61
            r10 = r2
            goto L82
        L61:
            java.util.Iterator r6 = r4.iterator()
        L65:
            boolean r4 = r6.hasNext()
            if (r4 == 0) goto L81
            java.lang.Object r4 = r6.next()
            com.openminis.app.agent.userask.PendingAsk r4 = (com.openminis.app.agent.userask.PendingAsk) r4
            r7 = 0
            com.openminis.app.agent.userask.UserAskState r8 = r4.getState()
            com.openminis.app.agent.userask.UserAskState r9 = com.openminis.app.agent.userask.UserAskState.PENDING
            r10 = 0
            if (r8 != r9) goto L7d
            r4 = r2
            goto L7e
        L7d:
            r4 = r10
        L7e:
            if (r4 == 0) goto L65
            goto L82
        L81:
            r10 = r2
        L82:
            if (r10 == 0) goto L23
        L84:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.agent.userask.UserAskCenter$startTicking$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

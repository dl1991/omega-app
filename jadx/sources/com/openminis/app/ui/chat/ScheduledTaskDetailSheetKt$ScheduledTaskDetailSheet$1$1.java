package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableLongState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1", f = "ScheduledTaskDetailSheet.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
final class ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableLongState $now$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1(MutableLongState mutableLongState, Continuation<? super ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1> continuation) {
        super(2, continuation);
        this.$now$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1(this.$now$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0027 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            switch(r1) {
                case 0: goto L16;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L11:
            kotlin.ResultKt.throwOnFailure(r6)
            r1 = r5
            goto L2a
        L16:
            kotlin.ResultKt.throwOnFailure(r6)
            r1 = r5
        L1a:
            r2 = r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r1.label = r3
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r0) goto L2a
            return r0
        L2a:
            androidx.compose.runtime.MutableLongState r2 = r1.$now$delegate
            long r3 = java.lang.System.currentTimeMillis()
            com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt.access$ScheduledTaskDetailSheet$lambda$9(r2, r3)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

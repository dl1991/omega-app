package com.openminis.app.ui.chat;

import androidx.compose.runtime.ProduceStateScope;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ScheduledTaskCard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$now$2$1", f = "ScheduledTaskCard.kt", i = {0, 0}, l = {97}, m = "invokeSuspend", n = {"$this$produceState", HelperHandoff.KEY_NEXT}, s = {"L$0", "J$0"})
final class ScheduledTaskCardKt$ScheduledTaskCard$now$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Long>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScheduledTaskMarker $marker;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledTaskCardKt$ScheduledTaskCard$now$2$1(ScheduledTaskMarker scheduledTaskMarker, Continuation<? super ScheduledTaskCardKt$ScheduledTaskCard$now$2$1> continuation) {
        super(2, continuation);
        this.$marker = scheduledTaskMarker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScheduledTaskCardKt$ScheduledTaskCard$now$2$1 scheduledTaskCardKt$ScheduledTaskCard$now$2$1 = new ScheduledTaskCardKt$ScheduledTaskCard$now$2$1(this.$marker, continuation);
        scheduledTaskCardKt$ScheduledTaskCard$now$2$1.L$0 = obj;
        return scheduledTaskCardKt$ScheduledTaskCard$now$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Long> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ScheduledTaskCardKt$ScheduledTaskCard$now$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:14:0x0056 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0054 -> B:15:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            switch(r1) {
                case 0: goto L1c;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L11:
            long r1 = r13.J$0
            java.lang.Object r3 = r13.L$0
            androidx.compose.runtime.ProduceStateScope r3 = (androidx.compose.runtime.ProduceStateScope) r3
            kotlin.ResultKt.throwOnFailure(r14)
            r4 = r13
            goto L57
        L1c:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r1 = r13.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            com.openminis.app.scheduled.ScheduledTaskMarker r2 = r13.$marker
            java.lang.Long r2 = r2.getNextFireAtMs()
            if (r2 == 0) goto L66
            long r2 = r2.longValue()
            r4 = r13
            r11 = r2
            r3 = r1
            r1 = r11
        L33:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r1 - r5
            r7 = 0
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 <= 0) goto L63
            com.openminis.app.scheduled.ScheduledTaskDetailModel r7 = com.openminis.app.scheduled.ScheduledTaskDetailModel.INSTANCE
            long r7 = r7.nextTickMs(r5)
            r9 = r4
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r4.L$0 = r3
            r4.J$0 = r1
            r10 = 1
            r4.label = r10
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r7, r9)
            if (r5 != r0) goto L57
            return r0
        L57:
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            r3.setValue(r5)
            goto L33
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$now$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

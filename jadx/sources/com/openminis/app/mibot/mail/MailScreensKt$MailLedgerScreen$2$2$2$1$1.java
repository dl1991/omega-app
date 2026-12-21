package com.openminis.app.mibot.mail;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MailScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$2$2$1$1", f = "MailScreens.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
final class MailScreensKt$MailLedgerScreen$2$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $busy$delegate;
    final /* synthetic */ Context $ctx;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MailScreensKt$MailLedgerScreen$2$2$2$1$1(Context context, MutableState<String> mutableState, Continuation<? super MailScreensKt$MailLedgerScreen$2$2$2$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$busy$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MailScreensKt$MailLedgerScreen$2$2$2$1$1(this.$ctx, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MailScreensKt$MailLedgerScreen$2$2$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005b -> B:14:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            switch(r1) {
                case 0: goto L22;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L11:
            r1 = 0
            r2 = 0
            java.lang.Object r3 = r9.L$1
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r9.L$0
            android.content.Context r4 = (android.content.Context) r4
            kotlin.ResultKt.throwOnFailure(r10)
            r5 = r4
            r4 = r3
            r3 = r9
            goto L5f
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            com.openminis.app.mibot.mail.MailCore r1 = com.openminis.app.mibot.mail.MailCore.INSTANCE
            android.content.Context r2 = r9.$ctx
            kotlinx.coroutines.flow.StateFlow r1 = r1.boxes(r2)
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            android.content.Context r2 = r9.$ctx
            r3 = 0
            java.util.Iterator r4 = r1.iterator()
            r1 = r3
            r3 = r4
            r4 = r2
            r2 = r9
        L3e:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L63
            java.lang.Object r5 = r3.next()
            com.openminis.app.mibot.mail.Mailbox r5 = (com.openminis.app.mibot.mail.Mailbox) r5
            r6 = 0
            com.openminis.app.mibot.mail.MailCore r7 = com.openminis.app.mibot.mail.MailCore.INSTANCE
            r2.L$0 = r4
            r2.L$1 = r3
            r8 = 1
            r2.label = r8
            java.lang.Object r5 = r7.probe(r4, r5, r2)
            if (r5 != r0) goto L5b
            return r0
        L5b:
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r6
        L5f:
            r2 = r3
            r3 = r4
            r4 = r5
            goto L3e
        L63:
            androidx.compose.runtime.MutableState<java.lang.String> r0 = r2.$busy$delegate
            r1 = 0
            com.openminis.app.mibot.mail.MailScreensKt.access$MailLedgerScreen$lambda$9(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$2$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

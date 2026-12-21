package com.openminis.app.ui.terminal.canvas;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TerminalCanvasView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$2$1", f = "TerminalCanvasView.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
final class TerminalCanvasViewKt$TerminalCanvasView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $cursorVisible$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TerminalCanvasViewKt$TerminalCanvasView$2$1(MutableState<Boolean> mutableState, Continuation<? super TerminalCanvasViewKt$TerminalCanvasView$2$1> continuation) {
        super(2, continuation);
        this.$cursorVisible$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TerminalCanvasViewKt$TerminalCanvasView$2$1(this.$cursorVisible$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TerminalCanvasViewKt$TerminalCanvasView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            switch(r1) {
                case 0: goto L17;
                case 1: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L12:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r6
            goto L2a
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r6
        L1b:
            r3 = r1
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r1.label = r2
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
            if (r3 != r0) goto L2a
            return r0
        L2a:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r3 = r1.$cursorVisible$delegate
            androidx.compose.runtime.MutableState<java.lang.Boolean> r4 = r1.$cursorVisible$delegate
            boolean r4 = com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt.access$TerminalCanvasView$lambda$16(r4)
            r4 = r4 ^ r2
            com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt.access$TerminalCanvasView$lambda$17(r3, r4)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

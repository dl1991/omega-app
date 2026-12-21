package com.openminis.app.ui.chat;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$3$1$1", f = "ChatScreen.kt", i = {0, 0}, l = {2345}, m = "invokeSuspend", n = {"$this$scroll", "guard"}, s = {"L$0", "I$0"})
final class ChatScreenKt$ChatScreen$33$1$3$1$1 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $avg;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ float $stepCeil;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$33$1$3$1$1(LazyListState lazyListState, float f, float f2, Continuation<? super ChatScreenKt$ChatScreen$33$1$3$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$avg = f;
        this.$stepCeil = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatScreenKt$ChatScreen$33$1$3$1$1 chatScreenKt$ChatScreen$33$1$3$1$1 = new ChatScreenKt$ChatScreen$33$1$3$1$1(this.$listState, this.$avg, this.$stepCeil, continuation);
        chatScreenKt$ChatScreen$33$1$3$1$1.L$0 = obj;
        return chatScreenKt$ChatScreen$33$1$3$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$33$1$3$1$1) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    /* JADX WARN: Code duplicated, block: B:20:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:18:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            switch(r1) {
                case 0: goto L21;
                case 1: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L12:
            int r1 = r10.I$0
            java.lang.Object r3 = r10.L$0
            androidx.compose.foundation.gestures.ScrollScope r3 = (androidx.compose.foundation.gestures.ScrollScope) r3
            kotlin.ResultKt.throwOnFailure(r11)
            r5 = r10
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r11
            goto L7d
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r1 = r10.L$0
            androidx.compose.foundation.gestures.ScrollScope r1 = (androidx.compose.foundation.gestures.ScrollScope) r1
            r3 = 0
            r4 = r10
            r9 = r3
            r3 = r1
            r1 = r9
        L2d:
            androidx.compose.foundation.lazy.LazyListState r5 = r4.$listState
            int r5 = r5.getFirstVisibleItemIndex()
            if (r5 != 0) goto L3d
            androidx.compose.foundation.lazy.LazyListState r5 = r4.$listState
            int r5 = r5.getFirstVisibleItemScrollOffset()
            if (r5 == 0) goto L96
        L3d:
            r5 = 120(0x78, float:1.68E-43)
            if (r1 >= r5) goto L96
            int r1 = r1 + 1
            androidx.compose.foundation.lazy.LazyListState r5 = r4.$listState
            int r5 = r5.getFirstVisibleItemIndex()
            float r5 = (float) r5
            float r6 = r4.$avg
            float r5 = r5 * r6
            androidx.compose.foundation.lazy.LazyListState r6 = r4.$listState
            int r6 = r6.getFirstVisibleItemScrollOffset()
            float r6 = (float) r6
            float r5 = r5 + r6
            r6 = 1046562734(0x3e6147ae, float:0.22)
            float r6 = r6 * r5
            r7 = 1084227584(0x40a00000, float:5.0)
            float r8 = r4.$stepCeil
            float r5 = kotlin.ranges.RangesKt.coerceIn(r6, r7, r8)
            com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$3$1$1$$ExternalSyntheticLambda0 r6 = new com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$3$1$1$$ExternalSyntheticLambda0
            r6.<init>()
            r7 = r4
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r4.L$0 = r3
            r4.I$0 = r1
            r4.label = r2
            java.lang.Object r5 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r6, r7)
            if (r5 != r0) goto L76
            return r0
        L76:
            r9 = r0
            r0 = r11
            r11 = r5
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r9
        L7d:
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            r6 = 0
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 != 0) goto L8a
            r11 = r2
            goto L8b
        L8a:
            r11 = 0
        L8b:
            if (r11 == 0) goto L90
            r11 = r0
            r4 = r5
            goto L96
        L90:
            r11 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            r4 = r5
            goto L2d
        L96:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$3$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invokeSuspend$lambda$0(ScrollScope $$this$scroll, float $step, long it) {
        return $$this$scroll.scrollBy(-$step);
    }
}

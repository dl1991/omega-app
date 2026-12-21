package com.openminis.app.ui.chat;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.browser.BrowserTabPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatMiscViews.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1", f = "ChatMiscViews.kt", i = {0, 1, 2}, l = {992, 995, 996}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState", "$this$produceState"}, s = {"L$0", "L$0", "L$0"})
final class ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $intervalMs;
    final /* synthetic */ BrowserTabPool $tabPool;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1(BrowserTabPool browserTabPool, long j, Continuation<? super ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1> continuation) {
        super(2, continuation);
        this.$tabPool = browserTabPool;
        this.$intervalMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1 chatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1 = new ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1(this.$tabPool, this.$intervalMs, continuation);
        chatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1.L$0 = obj;
        return chatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007b -> B:20:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008c -> B:29:0x0092). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x008b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            switch(r1) {
                case 0: goto L33;
                case 1: goto L29;
                case 2: goto L1e;
                case 3: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L11:
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r2 = r9
            r3 = r1
            r1 = r0
            r0 = r8
            goto L92
        L1e:
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r2 = r1
            r1 = r9
            r9 = r8
            goto L75
        L29:
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r2 = r1
            r1 = r9
            goto L55
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            com.openminis.app.browser.BrowserTabPool r2 = r8.$tabPool
            com.openminis.app.browser.BrowserUseManager r2 = r2.getActiveManager()
            if (r2 == 0) goto L58
            r3 = r8
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r8.L$0 = r1
            r4 = 1
            r8.label = r4
            java.lang.Object r2 = r2.captureLiveSnapshot(r3)
            if (r2 != r0) goto L51
            return r0
        L51:
            r7 = r1
            r1 = r9
            r9 = r2
            r2 = r7
        L55:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            goto L5d
        L58:
            r2 = 0
            r7 = r1
            r1 = r9
            r9 = r2
            r2 = r7
        L5d:
            if (r9 == 0) goto L62
            r2.setValue(r9)
        L62:
            r9 = r8
        L63:
            long r3 = r9.$intervalMs
            r5 = r9
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r9.L$0 = r2
            r6 = 2
            r9.label = r6
            java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r3 != r0) goto L75
            return r0
        L75:
            com.openminis.app.browser.BrowserTabPool r3 = r9.$tabPool
            com.openminis.app.browser.BrowserUseManager r3 = r3.getActiveManager()
            if (r3 == 0) goto L63
            r4 = r9
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r9.L$0 = r2
            r5 = 3
            r9.label = r5
            java.lang.Object r3 = r3.captureLiveSnapshot(r4)
            if (r3 != r0) goto L8c
            return r0
        L8c:
            r7 = r0
            r0 = r9
            r9 = r3
            r3 = r2
            r2 = r1
            r1 = r7
        L92:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 != 0) goto L9b
            r9 = r0
            r0 = r1
            r1 = r2
            r2 = r3
            goto L63
        L9b:
            r3.setValue(r9)
            r9 = r0
            r0 = r1
            r1 = r2
            r2 = r3
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

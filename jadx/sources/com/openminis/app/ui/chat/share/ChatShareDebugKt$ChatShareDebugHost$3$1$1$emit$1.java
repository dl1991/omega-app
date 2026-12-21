package com.openminis.app.ui.chat.share;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatShareDebug.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareDebugKt$ChatShareDebugHost$3$1$1", f = "ChatShareDebug.kt", i = {0, 0}, l = {67}, m = "emit", n = {NotificationCompat.CATEGORY_EVENT, "stage"}, s = {"L$0", "L$1"})
final class ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatShareDebugKt$ChatShareDebugHost$3$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1(ChatShareDebugKt$ChatShareDebugHost$3$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((ChatShareDebugBridge.Event) null, (Continuation<? super Unit>) this);
    }
}

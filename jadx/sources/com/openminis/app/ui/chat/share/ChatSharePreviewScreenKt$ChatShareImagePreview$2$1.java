package com.openminis.app.ui.chat.share;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ChatSharePreviewScreen.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatSharePreviewScreenKt$ChatShareImagePreview$2$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, Continuation<? super Bitmap>, Object>, SuspendFunction {
    ChatSharePreviewScreenKt$ChatShareImagePreview$2$1(Object obj) {
        super(3, obj, ChatShareImageStrips.class, "render", "render(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final Object invoke(int p0, int p1, Continuation<? super Bitmap> continuation) {
        return ((ChatShareImageStrips) this.receiver).render(p0, p1, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Integer num2, Continuation<? super Bitmap> continuation) {
        return invoke(num.intValue(), num2.intValue(), continuation);
    }
}

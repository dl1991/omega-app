package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatViewModel$noteStopLateOverlay$n$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
    public static final ChatViewModel$noteStopLateOverlay$n$1 INSTANCE = new ChatViewModel$noteStopLateOverlay$n$1();

    ChatViewModel$noteStopLateOverlay$n$1() {
        super(2, Integer.TYPE, "plus", "plus(I)I", 0);
    }

    public final Integer invoke(int p0, int p1) {
        return Integer.valueOf(p0 + p1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }
}

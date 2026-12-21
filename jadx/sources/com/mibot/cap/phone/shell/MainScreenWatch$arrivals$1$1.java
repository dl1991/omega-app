package com.mibot.cap.phone.shell;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MainScreenWatch.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MainScreenWatch$arrivals$1$1 extends FunctionReferenceImpl implements Function1<Integer, Integer> {
    MainScreenWatch$arrivals$1$1(Object obj) {
        super(1, obj, MainScreenLog.class, "displayOf", "displayOf(I)I", 0);
    }

    public final Integer invoke(int p0) {
        return Integer.valueOf(((MainScreenLog) this.receiver).displayOf(p0));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }
}

package com.mibot.cap.phone.shell;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ShellService.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellService$awake$2$1 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    ShellService$awake$2$1(Object obj) {
        super(1, obj, ShellService.class, "pokeDisplay", "pokeDisplay(I)Z", 0);
    }

    public final Boolean invoke(int p0) {
        return Boolean.valueOf(((ShellService) this.receiver).pokeDisplay(p0));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}

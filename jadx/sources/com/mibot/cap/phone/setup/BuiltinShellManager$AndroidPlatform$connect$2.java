package com.mibot.cap.phone.setup;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BuiltinShellManager$AndroidPlatform$connect$2 extends FunctionReferenceImpl implements Function0<Integer> {
    BuiltinShellManager$AndroidPlatform$connect$2(Object obj) {
        super(0, obj, BuiltinShellManager.AndroidPlatform.class, "tlsPort", "tlsPort()Ljava/lang/Integer;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return ((BuiltinShellManager.AndroidPlatform) this.receiver).tlsPort();
    }
}

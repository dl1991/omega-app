package com.mibot.cap.phone.setup;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BuiltinShellManager$wirelessAutoOn$2$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    BuiltinShellManager$wirelessAutoOn$2$3(Object obj) {
        super(0, obj, BuiltinShellManager.AndroidPlatform.class, "wirelessDebugging", "wirelessDebugging()Ljava/lang/Boolean;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return ((BuiltinShellManager.AndroidPlatform) this.receiver).wirelessDebugging();
    }
}

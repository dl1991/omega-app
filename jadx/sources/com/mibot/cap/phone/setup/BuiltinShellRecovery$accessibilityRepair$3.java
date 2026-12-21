package com.mibot.cap.phone.setup;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BuiltinShellRecovery$accessibilityRepair$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    BuiltinShellRecovery$accessibilityRepair$3(Object obj) {
        super(0, obj, BuiltinShellRecovery.class, "canWriteSecure", "canWriteSecure()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((BuiltinShellRecovery) this.receiver).canWriteSecure());
    }
}

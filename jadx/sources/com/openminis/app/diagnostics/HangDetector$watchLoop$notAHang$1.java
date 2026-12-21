package com.openminis.app.diagnostics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: HangDetector.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class HangDetector$watchLoop$notAHang$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    HangDetector$watchLoop$notAHang$1(Object obj) {
        super(0, obj, HangDetector.class, "visibleNow", "visibleNow()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((HangDetector) this.receiver).visibleNow());
    }
}

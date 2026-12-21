package com.mibot.cap.web;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: WebStack.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WebStack$screen$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final WebStack$screen$1 INSTANCE = new WebStack$screen$1();

    WebStack$screen$1() {
        super(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.uptimeMillis());
    }
}

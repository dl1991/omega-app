package com.mibot.cap.sandbox;

import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidSandbox$Companion$launch$2 extends FunctionReferenceImpl implements Function1<ProcessBuilder, Process> {
    public static final AndroidSandbox$Companion$launch$2 INSTANCE = new AndroidSandbox$Companion$launch$2();

    AndroidSandbox$Companion$launch$2() {
        super(1, ProcessBuilder.class, RootControl.KEY_START, "start()Ljava/lang/Process;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Process invoke(ProcessBuilder p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.start();
    }
}

package com.mibot.cap.sandbox;

import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ProcRunner.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProcRunner$timezone$1 extends FunctionReferenceImpl implements Function0<ZoneId> {
    public static final ProcRunner$timezone$1 INSTANCE = new ProcRunner$timezone$1();

    ProcRunner$timezone$1() {
        super(0, ZoneId.class, "systemDefault", "systemDefault()Ljava/time/ZoneId;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ZoneId invoke() {
        return ZoneId.systemDefault();
    }
}

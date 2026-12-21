package com.openminis.app.sandbox.offload;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class SessionsOffloadHandler$performUpdate$fail$1 extends FunctionReferenceImpl implements Function2<String, String, SessionsUpdateRules.Outcome.Failed> {
    public static final SessionsOffloadHandler$performUpdate$fail$1 INSTANCE = new SessionsOffloadHandler$performUpdate$fail$1();

    SessionsOffloadHandler$performUpdate$fail$1() {
        super(2, SessionsUpdateRules.Outcome.Failed.class, "<init>", "<init>(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final SessionsUpdateRules.Outcome.Failed invoke(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return new SessionsUpdateRules.Outcome.Failed(p0, p1);
    }
}

package com.openminis.app.scheduled;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledRunNow.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ScheduledRunNow$start$claimed$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    ScheduledRunNow$start$claimed$1(Object obj) {
        super(1, obj, ScheduledRunNow.class, "isRunning", "isRunning(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((ScheduledRunNow) this.receiver).isRunning(p0));
    }
}

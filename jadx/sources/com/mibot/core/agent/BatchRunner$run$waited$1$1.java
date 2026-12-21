package com.mibot.core.agent;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.action.ActionRecorder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BatchRunner.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BatchRunner$run$waited$1$1 extends FunctionReferenceImpl implements Function0<Long> {
    BatchRunner$run$waited$1$1(Object obj) {
        super(0, obj, ActionRecorder.class, MainScreenWatch.KEY_NOW, "now()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(((ActionRecorder) this.receiver).now());
    }
}

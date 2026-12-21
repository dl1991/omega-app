package com.mibot.core.agent;

import com.mibot.core.record.RunEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$replay$1$3 extends FunctionReferenceImpl implements Function1<RunEvent, Unit> {
    AgentLoop$replay$1$3(Object obj) {
        super(1, obj, AgentLoop.class, "emit", "emit(Lcom/mibot/core/record/RunEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RunEvent runEvent) {
        invoke2(runEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RunEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AgentLoop) this.receiver).emit(p0);
    }
}

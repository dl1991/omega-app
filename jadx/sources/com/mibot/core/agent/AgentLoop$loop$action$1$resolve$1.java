package com.mibot.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.AgentLoop$loop$action$1", f = "AgentLoop.kt", i = {0, 0, 1, 1, 1, 2}, l = {654, 660, 664}, m = "resolve", n = {"this", "e", "this", "e", "o", "e"}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$0"})
final class AgentLoop$loop$action$1$resolve$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AgentLoop$loop$action$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$loop$action$1$resolve$1(AgentLoop$loop$action$1 agentLoop$loop$action$1, Continuation<? super AgentLoop$loop$action$1$resolve$1> continuation) {
        super(continuation);
        this.this$0 = agentLoop$loop$action$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.resolve(null, this);
    }
}

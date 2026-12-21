package com.mibot.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.AgentLoop", f = "AgentLoop.kt", i = {0}, l = {475}, m = "loop$assessIntent", n = {"this$0"}, s = {"L$0"})
final class AgentLoop$loop$assessIntent$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    AgentLoop$loop$assessIntent$1(Continuation<? super AgentLoop$loop$assessIntent$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AgentLoop.loop$assessIntent(null, null, null, null, null, this);
    }
}

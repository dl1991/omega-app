package com.openminis.app.sandbox;

import com.openminis.app.network.ShellTransparentNet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ExecutionCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0, 0}, l = {114}, m = "executeFresh$attempt", n = {"$sessionId", ShellTransparentNet.SHELL_TAG}, s = {"L$0", "L$1"})
final class ExecutionCoordinator$executeFresh$attempt$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    ExecutionCoordinator$executeFresh$attempt$1(Continuation<? super ExecutionCoordinator$executeFresh$attempt$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ExecutionCoordinator.executeFresh$attempt(null, null, 0L, null, null, 0L, null, null, false, this);
    }
}

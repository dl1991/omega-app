package com.openminis.app.data.session;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SessionTree.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.session.SessionTree", f = "SessionTree.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {29, 31}, m = "descendantsDeepestFirst$walk", n = {"$childrenOf", "seen", "order", "$childrenOf", "seen", "order", "child"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4"})
final class SessionTree$descendantsDeepestFirst$walk$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    SessionTree$descendantsDeepestFirst$walk$1(Continuation<? super SessionTree$descendantsDeepestFirst$walk$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SessionTree.descendantsDeepestFirst$walk(null, null, null, null, this);
    }
}

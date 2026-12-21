package com.mibot.core.tool;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ToolDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {}, l = {397}, m = "beforeWrite$core", n = {}, s = {})
final class ToolDispatcher$beforeWrite$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ToolDispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ToolDispatcher$beforeWrite$1(ToolDispatcher toolDispatcher, Continuation<? super ToolDispatcher$beforeWrite$1> continuation) {
        super(continuation);
        this.this$0 = toolDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.beforeWrite$core(null, false, this);
    }
}

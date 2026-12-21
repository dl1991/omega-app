package com.mibot.core.tool;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ToolDispatcher$registry$1 extends FunctionReferenceImpl implements Function1<AgentTool, String> {
    ToolDispatcher$registry$1(Object obj) {
        super(1, obj, ToolDispatcher.class, "groupOf", "groupOf(Lcom/mibot/core/tool/AgentTool;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(AgentTool p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ToolDispatcher) this.receiver).groupOf(p0);
    }
}

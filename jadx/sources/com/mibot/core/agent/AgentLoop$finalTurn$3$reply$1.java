package com.mibot.core.agent;

import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.Verb;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$finalTurn$3$reply$1 extends FunctionReferenceImpl implements Function1<String, Verb> {
    AgentLoop$finalTurn$3$reply$1(Object obj) {
        super(1, obj, ToolDispatcher.class, "verb", "verb(Ljava/lang/String;)Lcom/mibot/core/tool/Verb;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Verb invoke(String p0) {
        return ((ToolDispatcher) this.receiver).verb(p0);
    }
}

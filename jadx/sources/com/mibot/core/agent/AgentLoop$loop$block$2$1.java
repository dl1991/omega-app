package com.mibot.core.agent;

import com.mibot.core.tool.LegacyNames;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$loop$block$2$1 extends FunctionReferenceImpl implements Function1<String, String> {
    AgentLoop$loop$block$2$1(Object obj) {
        super(1, obj, LegacyNames.class, "rewrite", "rewrite(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((LegacyNames) this.receiver).rewrite(p0);
    }
}

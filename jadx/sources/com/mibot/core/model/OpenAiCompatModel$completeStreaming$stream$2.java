package com.mibot.core.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class OpenAiCompatModel$completeStreaming$stream$2 extends FunctionReferenceImpl implements Function2<String, ReasoningVia, Part.Thinking> {
    OpenAiCompatModel$completeStreaming$stream$2(Object obj) {
        super(2, obj, OpenAiCompatModel.class, "thinking", "thinking(Ljava/lang/String;Lcom/mibot/core/model/ReasoningVia;)Lcom/mibot/core/model/Part$Thinking;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Part.Thinking invoke(String p0, ReasoningVia p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return ((OpenAiCompatModel) this.receiver).thinking(p0, p1);
    }
}

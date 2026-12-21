package com.mibot.core.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeminiModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class GeminiModel$completeStreaming$stream$1 extends FunctionReferenceImpl implements Function1<String, ModelReply> {
    GeminiModel$completeStreaming$stream$1(Object obj) {
        super(1, obj, GeminiModel.class, "parse", "parse(Ljava/lang/String;)Lcom/mibot/core/model/ModelReply;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ModelReply invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((GeminiModel) this.receiver).parse(p0);
    }
}

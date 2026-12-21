package com.mibot.core.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class OpenAiCompatModel$completeStreaming$response$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    OpenAiCompatModel$completeStreaming$response$1(Object obj) {
        super(1, obj, OpenAiStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((OpenAiStream) this.receiver).accept(p0));
    }
}

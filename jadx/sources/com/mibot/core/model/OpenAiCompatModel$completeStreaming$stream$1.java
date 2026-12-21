package com.mibot.core.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class OpenAiCompatModel$completeStreaming$stream$1 extends FunctionReferenceImpl implements Function1<JsonElement, Usage> {
    OpenAiCompatModel$completeStreaming$stream$1(Object obj) {
        super(1, obj, OpenAiCompatModel.class, "parseUsage", "parseUsage(Lkotlinx/serialization/json/JsonElement;)Lcom/mibot/core/model/Usage;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Usage invoke(JsonElement p0) {
        return ((OpenAiCompatModel) this.receiver).parseUsage(p0);
    }
}

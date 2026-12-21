package com.mibot.core.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: GeminiModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class GeminiModel$completeStreaming$stream$2 extends FunctionReferenceImpl implements Function1<JsonElement, Usage> {
    GeminiModel$completeStreaming$stream$2(Object obj) {
        super(1, obj, GeminiModel.class, "parseUsage", "parseUsage(Lkotlinx/serialization/json/JsonElement;)Lcom/mibot/core/model/Usage;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Usage invoke(JsonElement p0) {
        return ((GeminiModel) this.receiver).parseUsage(p0);
    }
}

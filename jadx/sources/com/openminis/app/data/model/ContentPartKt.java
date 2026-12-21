package com.openminis.app.data.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: ContentPart.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"contentPartJson", "Lkotlinx/serialization/json/Json;", "getContentPartJson", "()Lkotlinx/serialization/json/Json;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContentPartKt {
    private static final Json contentPartJson = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.data.model.ContentPartKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ContentPartKt.contentPartJson$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    public static final Json getContentPartJson() {
        return contentPartJson;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contentPartJson$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}

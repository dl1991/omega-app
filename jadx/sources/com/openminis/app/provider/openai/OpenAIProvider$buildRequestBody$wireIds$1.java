package com.openminis.app.provider.openai;

import com.openminis.app.data.model.AgentTypesKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenAIProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class OpenAIProvider$buildRequestBody$wireIds$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final OpenAIProvider$buildRequestBody$wireIds$1 INSTANCE = new OpenAIProvider$buildRequestBody$wireIds$1();

    OpenAIProvider$buildRequestBody$wireIds$1() {
        super(1, AgentTypesKt.class, "isKimiNativeToolId", "isKimiNativeToolId(Ljava/lang/String;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(AgentTypesKt.isKimiNativeToolId(p0));
    }
}

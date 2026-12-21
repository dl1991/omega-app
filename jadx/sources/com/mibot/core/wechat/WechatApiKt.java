package com.mibot.core.wechat;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.MediaType;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"DEFAULT_BASE_URL", "", "json", "Lkotlinx/serialization/json/Json;", "jsonBody", "Lokhttp3/MediaType;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatApiKt {
    private static final String DEFAULT_BASE_URL = "https://ilinkai.weixin.qq.com";
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.wechat.WechatApiKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return WechatApiKt.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final MediaType jsonBody = MediaType.INSTANCE.get("application/json; charset=utf-8");

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setExplicitNulls(false);
        return Unit.INSTANCE;
    }
}

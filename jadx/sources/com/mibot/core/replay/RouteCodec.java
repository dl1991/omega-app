package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/replay/RouteCodec;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "encode", "", "r", "Lcom/mibot/core/replay/Route;", "decode", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteCodec {
    public static final RouteCodec INSTANCE = new RouteCodec();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.replay.RouteCodec$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RouteCodec.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    private RouteCodec() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final String encode(Route r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return json.encodeToString(Route.INSTANCE.serializer(), r);
    }

    public final Route decode(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return (Route) json.decodeFromString(Route.INSTANCE.serializer(), s);
    }
}

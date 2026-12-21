package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.ToolInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RouteShare.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/replay/RouteShareLint;", "", "<init>", "()V", "check", "", "", "share", "Lcom/mibot/core/replay/RouteShare;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "touchedPackages", "", "json", "Lkotlinx/serialization/json/Json;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteShareLint {
    public static final RouteShareLint INSTANCE = new RouteShareLint();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.replay.RouteShareLint$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RouteShareLint.json$lambda$2((JsonBuilder) obj);
        }
    }, 1, null);

    private RouteShareLint() {
    }

    public final List<String> check(RouteShare share, ToolIndex tools) {
        ToolIndex tools2 = tools;
        Intrinsics.checkNotNullParameter(share, "share");
        Intrinsics.checkNotNullParameter(tools2, "tools");
        List problems = new ArrayList();
        Route r = share.getRoute();
        if (StringsKt.isBlank(share.getTitle())) {
            problems.add("title is blank");
        }
        if (StringsKt.isBlank(r.getTemplate())) {
            problems.add("template is blank");
        }
        if (r.getSlots() < 0) {
            problems.add("negative slot count");
        }
        if (r.getDisabled()) {
            problems.add("route is disabled");
        }
        if (r.getSteps().size() > 60) {
            problems.add("too many steps: " + r.getSteps().size() + " > 60");
        }
        byte[] bytes = share.encode().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 65536) {
            problems.add("share exceeds 65536 bytes");
        }
        if (!Intrinsics.areEqual(RouteFingerprint.INSTANCE.of(r), share.getFingerprint())) {
            problems.add("fingerprint does not match content");
        }
        Iterable $this$forEachIndexed$iv = r.getSteps();
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RouteStep s = (RouteStep) item$iv;
            ToolInfo info = tools2.get(s.getTool());
            if (info == null) {
                problems.add("step " + (index$iv + 1) + ": unknown tool " + s.getTool());
            } else if (!info.getRoutable()) {
                problems.add("step " + (index$iv + 1) + ": " + s.getTool() + " is not a replayable action");
            }
            if (INSTANCE.jsonObject(s.getArgsJson()) == null) {
                problems.add("step " + (index$iv + 1) + ": args are not a JSON object");
            }
            tools2 = tools;
            index$iv = index$iv2;
        }
        return problems;
    }

    public final Set<String> touchedPackages(RouteShare share) {
        Intrinsics.checkNotNullParameter(share, "share");
        Iterable $this$mapNotNull$iv = share.getRoute().getSteps();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            RouteStep it = (RouteStep) element$iv$iv$iv;
            String packageName = it.getBefore().getPackageName();
            if (packageName == null) {
                packageName = it.getAfter().getPackageName();
            }
            if (packageName != null) {
                destination$iv$iv.add(packageName);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$2(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    private final JsonObject jsonObject(String s) {
        try {
            Json.Companion companion = Json.INSTANCE;
            String str = s;
            if (StringsKt.isBlank(str)) {
                str = "{}";
            }
            JsonElement toJsonElement = companion.parseToJsonElement(str);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (SerializationException e) {
            return null;
        }
    }
}

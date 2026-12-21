package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.LegacyNames;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.ToolInfo;
import com.mibot.core.tool.Verb;
import com.openminis.app.ui.chat.share.ChatShareContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"MAX_ROUTE_STEPS", "", "MAX_ROUTE_BYTES", "withCurrentToolNames", "Lcom/mibot/core/replay/Route;", ChatShareContent.LEGACY_BLOCK_ID, "Lcom/mibot/core/tool/LegacyNames;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "effectiveWrite", "", "verb", "Lcom/mibot/core/tool/Verb;", "result", "Lkotlinx/serialization/json/JsonObject;", "OPENS", "", "getOPENS", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RouteKt {
    public static final int MAX_ROUTE_BYTES = 65536;
    public static final int MAX_ROUTE_STEPS = 60;
    private static final Set<Verb> OPENS = SetsKt.setOf((Object[]) new Verb[]{Verb.LaunchApp, Verb.OpenLink});

    public static final Route withCurrentToolNames(Route $this$withCurrentToolNames, LegacyNames legacy, final ToolIndex tools) {
        String it;
        RouteStep routeStepCopy$default;
        Intrinsics.checkNotNullParameter($this$withCurrentToolNames, "<this>");
        Intrinsics.checkNotNullParameter(legacy, "legacy");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Iterable $this$all$iv = $this$withCurrentToolNames.getSteps();
        boolean z = true;
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            for (Object element$iv : $this$all$iv) {
                if (!(tools.get(((RouteStep) element$iv).getTool()) != null)) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return $this$withCurrentToolNames;
        }
        Iterable $this$map$iv = $this$withCurrentToolNames.getSteps();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            RouteStep st = (RouteStep) item$iv$iv;
            if (tools.get(st.getTool()) == null && (it = legacy.resolve(st.getTool(), new Function1() { // from class: com.mibot.core.replay.RouteKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RouteKt.withCurrentToolNames$lambda$3$lambda$1(tools, (String) obj));
                }
            })) != null && (routeStepCopy$default = RouteStep.copy$default(st, it, null, null, null, null, 30, null)) != null) {
                st = routeStepCopy$default;
            }
            destination$iv$iv.add(st);
        }
        return $this$withCurrentToolNames.copy((1983 & 1) != 0 ? $this$withCurrentToolNames.id : null, (1983 & 2) != 0 ? $this$withCurrentToolNames.template : null, (1983 & 4) != 0 ? $this$withCurrentToolNames.slots : 0, (1983 & 8) != 0 ? $this$withCurrentToolNames.packages : null, (1983 & 16) != 0 ? $this$withCurrentToolNames.appVersions : null, (1983 & 32) != 0 ? $this$withCurrentToolNames.steps : (List) destination$iv$iv, (1983 & 64) != 0 ? $this$withCurrentToolNames.successes : 0, (1983 & 128) != 0 ? $this$withCurrentToolNames.consecutiveMisses : 0, (1983 & 256) != 0 ? $this$withCurrentToolNames.missStep : null, (1983 & 512) != 0 ? $this$withCurrentToolNames.disabled : false, (1983 & 1024) != 0 ? $this$withCurrentToolNames.lastUsedMs : 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean withCurrentToolNames$lambda$3$lambda$1(ToolIndex $tools, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ToolInfo toolInfo = $tools.get(it);
        return toolInfo != null && toolInfo.getRoutable();
    }

    public static final boolean effectiveWrite(Verb verb, JsonObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!Intrinsics.areEqual(result.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return false;
        }
        if (Intrinsics.areEqual(result.get("changed"), JsonElementKt.JsonPrimitive((Boolean) true)) || Intrinsics.areEqual(result.get("verification"), JsonElementKt.JsonPrimitive("match"))) {
            return true;
        }
        return CollectionsKt.contains(OPENS, verb) && !Intrinsics.areEqual(result.get("changed"), JsonElementKt.JsonPrimitive((Boolean) false));
    }

    public static final Set<Verb> getOPENS() {
        return OPENS;
    }
}

package com.mibot.core.action;

import com.mibot.core.observation.Observation;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ActivityRecord.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/action/ActivityRecord;", "", "<init>", "()V", "controls", "", "Lcom/mibot/core/tool/Verb;", "targetKeys", "", "", "of", "Lcom/mibot/core/record/RunEvent$Activity;", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "tool", "args", "Lkotlinx/serialization/json/JsonObject;", "exec", "Lcom/mibot/core/tool/ToolExecution;", "step", "", "source", "callId", "atMs", "", "outward", "", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActivityRecord {
    public static final ActivityRecord INSTANCE = new ActivityRecord();
    private static final Set<Verb> controls = SetsKt.setOf(new Verb[]{Verb.Wait, Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser, Verb.HandleObstacle, Verb.EndNotDone});
    private static final List<String> targetKeys = CollectionsKt.listOf(new String[]{"package", "url", "path", "query"});

    private ActivityRecord() {
    }

    public static /* synthetic */ RunEvent.Activity of$default(ActivityRecord activityRecord, ToolDispatcher toolDispatcher, String str, JsonObject jsonObject, ToolExecution toolExecution, int i, String str2, String str3, long j, boolean z, int i2, Object obj) {
        boolean z2;
        if ((i2 & 256) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        return activityRecord.of(toolDispatcher, str, jsonObject, toolExecution, i, str2, str3, j, z2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final RunEvent.Activity of(ToolDispatcher tools, String tool, JsonObject args, ToolExecution exec, int step, String source, String callId, long atMs, boolean outward) throws NoWhenBranchMatchedException {
        String str;
        String effect;
        String contentOrNull;
        Object element$iv;
        String it;
        String title;
        String contentOrNull2;
        String p0;
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(exec, "exec");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Verb verb = tools.verb(tool);
        if (CollectionsKt.contains(controls, verb)) {
            return null;
        }
        String strPlaceLabel = RunEvent.Companion.placeLabel(exec.getPlace());
        if (strPlaceLabel == null) {
            Iterator<T> it2 = targetKeys.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    strPlaceLabel = null;
                    break;
                }
                Object obj = args.get((String) it2.next());
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (p0 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || StringsKt.isBlank(p0)) {
                    p0 = null;
                }
                if (p0 != null) {
                    strPlaceLabel = p0;
                    break;
                }
            }
        }
        String target = strPlaceLabel;
        JsonObject content = exec.getContent();
        boolean failed = Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive(false));
        if (failed) {
            Object obj2 = content.get("error");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive2 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                contentOrNull2 = "failed";
            }
            effect = contentOrNull2;
        } else {
            Object obj3 = content.get("effect");
            JsonObject jsonObject = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
            JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("kind") : null;
            JsonPrimitive jsonPrimitive3 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive3 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                Boolean changed = exec.getChanged();
                if (Intrinsics.areEqual(changed, true)) {
                    str = "changed";
                } else if (Intrinsics.areEqual(changed, false)) {
                    str = "unchanged";
                } else {
                    if (changed != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "completed";
                }
                effect = str;
            } else {
                effect = contentOrNull;
            }
        }
        String str2 = tools.declaredRisk(tool) == com.mibot.core.tool.Risk.Read ? "observe" : "act";
        String strClip = target != null ? RunEvent.Companion.clip(Redactor.INSTANCE.text(target)) : null;
        Iterable $this$map$iv = exec.getObservations();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(Integer.valueOf(((Observation) item$iv$iv).getId()));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            int it3 = ((Number) element$iv$iv).intValue() > 0 ? 1 : 0;
            if (it3 != 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List listDistinct = CollectionsKt.distinct((List) destination$iv$iv2);
        List $this$lastOrNull$iv = exec.getObservations();
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        do {
            if (!iterator$iv.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = iterator$iv.previous();
            title = ((Observation) element$iv).getTitle();
        } while (title == null || StringsKt.isBlank(title));
        Observation observation = (Observation) element$iv;
        return new RunEvent.Activity(atMs, step, str2, tool, strClip, effect, listDistinct, source, callId, (observation == null || (it = observation.getTitle()) == null) ? null : RunEvent.Companion.clip(Redactor.INSTANCE.text(it)), failed, outward);
    }
}

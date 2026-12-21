package com.mibot.core.cap.phone;

import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.remote.RemoteTaskService;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
import com.mibot.core.userscreen.UserScreenText;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\u001a \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a1\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017H\u0002\u001a*\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0002\u001a\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"WEEKDAYS", "", "", "LOCAL_TIME", "Ljava/time/format/DateTimeFormatter;", "calendarEvent", "Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "a", "Lcom/mibot/core/tool/Args;", "zone", "Ljava/time/ZoneId;", "utcAllDay", "", "systemResult", "Lcom/mibot/core/tool/ToolExecution;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "res", "Lcom/mibot/core/uistate/SystemActionResult;", "more", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "hint", "b", "normal", "silent", "local", "ms", "", "core"}, k = 2, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class SystemActionToolsKt {
    private static final DateTimeFormatter LOCAL_TIME;
    private static final List<String> WEEKDAYS = CollectionsKt.listOf(new String[]{"SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"});

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        LOCAL_TIME = dateTimeFormatterOfPattern;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    public static final SystemAction.AddCalendarEvent calendarEvent(Args a, ZoneId zone, boolean utcAllDay) throws ArgError {
        Long end;
        String title = Args.str$default(a, "title", 0, UserScreenText.MAX_CHARS, 2, (Object) null);
        Intrinsics.checkNotNull(title);
        boolean allDay = a.bool("allDay", false);
        CalendarTime calendarTime = CalendarTime.INSTANCE;
        String strStr$default = Args.str$default(a, "start", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(strStr$default);
        Long l = calendarTime.parse(strStr$default, allDay, zone, utcAllDay);
        if (l == null) {
            throw new ArgError("start", "must look like 2026-11-02T14:30 (or 2026-11-02 with allDay=true)");
        }
        long begin = l.longValue();
        String it = Args.str$default(a, "end", 0, 0, 6, (Object) null);
        if (it != null) {
            Long l2 = CalendarTime.INSTANCE.parse(it, allDay, zone, utcAllDay);
            if (l2 == null) {
                throw new ArgError("end", "must use the same format as start");
            }
            end = Long.valueOf(l2.longValue());
        } else {
            end = null;
        }
        if (end == null || end.longValue() >= begin) {
            return new SystemAction.AddCalendarEvent(title, begin, Long.valueOf(end != null ? end.longValue() : CalendarTime.INSTANCE.defaultEnd(begin, allDay)), allDay, Args.str$default(a, "location", 0, UserScreenText.MAX_CHARS, 2, (Object) null), Args.str$default(a, "description", 0, RemoteTaskService.MAX_ANSWER, 2, (Object) null));
        }
        throw new ArgError("end", "must not be before start");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution systemResult(ToolContext ctx, SystemActionResult res, Function1<? super JsonObjectBuilder, Unit> function1) {
        ToolExecution r = ScreenContextKt.action(ctx, res.getResult());
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return r;
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        String it = res.getHandledBy();
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "handledBy", it);
        }
        if (res.getShowing()) {
            JsonElementBuildersKt.put(builder$iv, "screenOpened", true);
        }
        function1.invoke(builder$iv);
        Map mapBuild = builder$iv.build();
        String[] strArr = new String[2];
        Object obj = r.getContent().get("hint");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        strArr[0] = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        Object obj2 = mapBuild.get("hint");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        strArr[1] = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
        List hints = CollectionsKt.listOfNotNull(strArr);
        Map merged = MapsKt.plus(MapsKt.plus(r.getContent(), mapBuild), hints.isEmpty() ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(hints, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)))));
        return new ToolExecution(new JsonObject(merged), (byte[]) null, r.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hint(JsonObjectBuilder b, String normal, SystemActionResult res, boolean silent) {
        String it = (silent && res.getShowing()) ? Feedback.INSTANCE.get("system_action.screen_opened") : normal;
        if (it != null) {
            JsonElementBuildersKt.put(b, "hint", it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String local(long ms) {
        String str = Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault()).format(LOCAL_TIME);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}

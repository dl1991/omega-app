package com.openminis.app.sandbox.offload;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.core.content.ContextCompat;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.ShellTimeoutPolicy;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CalendarOffloadHandler.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u0000 E2\u00020\u0001:\u0003CDEB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J>\u0010\r\u001a\u0004\u0018\u00010\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001e\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010%2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0010H\u0002J.\u0010)\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u000fH\u0002J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u000fH\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u00100\u001a\u0004\u0018\u00010,2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u00101\u001a\u0004\u0018\u00010,2\u0006\u00102\u001a\u00020\u001fH\u0002J\u0016\u00103\u001a\u000204*\u0002042\b\u00105\u001a\u0004\u0018\u00010,H\u0002J\u0010\u00106\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001fH\u0002J\b\u00109\u001a\u00020:H\u0002J\u000f\u0010;\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0002\u0010<J \u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u00102\u0006\u0010?\u001a\u00020@2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001a\u0010A\u001a\u00020\u00102\b\u0010?\u001a\u0004\u0018\u00010B2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "hasRead", "", "hasWrite", "ensurePermission", "permissions", "", "", "satisfied", "Lkotlin/Function0;", "humanLabel", "settingsId", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "doList", "doCreate", "doUpdate", "doDelete", "doFreebusy", "insertReminder", "", "eventId", "", "minutesBefore", "", "replaceReminder", "doListCalendars", "resolveDateRange", "Lkotlin/Pair;", "resolveTarget", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target;", "verb", "targetError", "message", "candidates", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "writableCalendarRefs", "readTiming", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$EventTiming;", "calendarOfEvent", "calendarById", "id", "putCalendar", "Lorg/json/JSONObject;", "cal", "missingCalendarError", "formatIso", "ms", "listWritableCalendars", "Lorg/json/JSONArray;", "pickWritableCalendar", "()Ljava/lang/Long;", "providerBlockedJson", "perm", "e", "Ljava/lang/SecurityException;", "providerErrorJson", "", "Target", "EventTiming", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalendarOffloadHandler implements NativeOffloadHandler {
    private static final long DAY_MS = 86400000;
    private static final int DEFAULT_LIMIT = 50;
    private static final String HELP = "android-calendar — list, create, update, delete events; query free/busy\n                                    (mirrors apple-calendar)\n\nUsage:\n  android-calendar                  Same as `list` (default subcommand)\n  android-calendar list [--today | --days N | --start S --end E]\n                        [--limit N] [--calendar NAME]\n  android-calendar create --title T --start S [--end E]\n                         [--notes N] [--location L] [--all-day]\n                         [--alarm <minutes>] [--calendar NAME | --calendar-id ID]\n  android-calendar update --id <event_id> [--title ...] [--start ...] [--end ...]\n                         [--all-day] [--notes ...] [--location ...] [--alarm <minutes>]\n                         [--calendar NAME | --calendar-id ID]\n      --all-day, or bare dates (YYYY-MM-DD), make it an all-day event; pass\n      --start/--end with a time to make an all-day event timed again.\n  android-calendar delete --id <event_id>\n  android-calendar freebusy --start <ISO> --end <ISO>\n  android-calendar calendars             List writable calendars (debugging)\n\nOn create/update, --calendar is an EXACT name (case-insensitive) and\n--calendar-id must be a writable calendar's id; anything else fails with\nthe candidates listed and writes nothing. On list, --calendar filters by\nsubstring. Writes echo calendar_id, calendar and calendar_source.\n\nDates accept ISO 8601 (YYYY-MM-DDThh:mm[:ss][Z|±HH:MM]) or relative\nshorthand (-7d, -2h, +30m). YYYY-MM-DD is treated as midnight local.\n\nAliases for backwards compatibility:\n  --max ↔ --limit\n  --description ↔ --notes\n\nErrors return JSON: {\"error\":\"...\",\"message\":\"...\"}.\n";
    private static final long HOUR_MS = 3600000;
    private static final String TAG = "CalendarOffload";
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OffloadPermissionManager.AndroidPermissionResult.values().length];
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CalendarOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.openminis.app.sandbox.NativeOffloadResult] */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        int nativeOffloadResult = 1;
        OffloadArgs offloadArgs = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), SetsKt.setOf(new String[]{"today", "all-day"}));
        if (offloadArgs.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        NativeOffloadResult nativeOffloadResultEnforce = OffloadGate.INSTANCE.enforce("calendar", "android-calendar", offloadArgs, request);
        if (nativeOffloadResultEnforce != null) {
            return nativeOffloadResultEnforce;
        }
        try {
            String str = (String) CollectionsKt.firstOrNull(offloadArgs.getPositional());
            if (str == null) {
                str = "list";
            }
            switch (str.hashCode()) {
                case -1537912219:
                    nativeOffloadResult = !str.equals("freebusy") ? new NativeOffloadResult(2, "android-calendar: unknown subcommand '" + str + "'\nandroid-calendar — list, create, update, delete events; query free/busy\n                                    (mirrors apple-calendar)\n\nUsage:\n  android-calendar                  Same as `list` (default subcommand)\n  android-calendar list [--today | --days N | --start S --end E]\n                        [--limit N] [--calendar NAME]\n  android-calendar create --title T --start S [--end E]\n                         [--notes N] [--location L] [--all-day]\n                         [--alarm <minutes>] [--calendar NAME | --calendar-id ID]\n  android-calendar update --id <event_id> [--title ...] [--start ...] [--end ...]\n                         [--all-day] [--notes ...] [--location ...] [--alarm <minutes>]\n                         [--calendar NAME | --calendar-id ID]\n      --all-day, or bare dates (YYYY-MM-DD), make it an all-day event; pass\n      --start/--end with a time to make an all-day event timed again.\n  android-calendar delete --id <event_id>\n  android-calendar freebusy --start <ISO> --end <ISO>\n  android-calendar calendars             List writable calendars (debugging)\n\nOn create/update, --calendar is an EXACT name (case-insensitive) and\n--calendar-id must be a writable calendar's id; anything else fails with\nthe candidates listed and writes nothing. On list, --calendar filters by\nsubstring. Writes echo calendar_id, calendar and calendar_source.\n\nDates accept ISO 8601 (YYYY-MM-DDThh:mm[:ss][Z|±HH:MM]) or relative\nshorthand (-7d, -2h, +30m). YYYY-MM-DD is treated as midnight local.\n\nAliases for backwards compatibility:\n  --max ↔ --limit\n  --description ↔ --notes\n\nErrors return JSON: {\"error\":\"...\",\"message\":\"...\"}.\n") : doFreebusy(offloadArgs);
                    break;
                case -1352294148:
                    if (str.equals("create")) {
                        nativeOffloadResult = doCreate(offloadArgs);
                    }
                    break;
                case -1335458389:
                    if (str.equals("delete")) {
                        nativeOffloadResult = doDelete(offloadArgs);
                    }
                    break;
                case -1233097483:
                    if (str.equals("calendars")) {
                        nativeOffloadResult = doListCalendars(offloadArgs);
                    }
                    break;
                case -838846263:
                    if (str.equals("update")) {
                        nativeOffloadResult = doUpdate(offloadArgs);
                    }
                    break;
                case 3322014:
                    if (str.equals("list")) {
                        nativeOffloadResult = doList(offloadArgs);
                    }
                    break;
                default:
                    break;
            }
            return nativeOffloadResult;
        } catch (Throwable th) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + th.getMessage());
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            JSONObject jSONObjectPut = new JSONObject().put("error", "internal");
            String message = th.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String string = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(nativeOffloadResult, offloadOutput.formatBody(string, offloadArgs) + "\n");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasRead() {
        return ContextCompat.checkSelfPermission(this.context, "android.permission.READ_CALENDAR") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasWrite() {
        return ContextCompat.checkSelfPermission(this.context, "android.permission.WRITE_CALENDAR") == 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult ensurePermission(List<String> permissions, Function0<Boolean> satisfied, String humanLabel, String settingsId, OffloadArgs args) throws NoWhenBranchMatchedException {
        if (((Boolean) satisfied.invoke()).booleanValue()) {
            return null;
        }
        AppLogger.INSTANCE.warning(TAG, humanLabel + " not granted — routing through permission flow");
        OffloadPermissionManager.AndroidPermissionResult result = (OffloadPermissionManager.AndroidPermissionResult) BuildersKt.runBlocking$default((CoroutineContext) null, new CalendarOffloadHandler$ensurePermission$result$1(permissions, satisfied, humanLabel, settingsId, null), 1, (Object) null);
        switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
            case 1:
                return null;
            case 2:
                OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                String string = new JSONObject().put("error", "permission_denied").put("message", "The user declined the " + humanLabel + " permission.").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput.formatBody(string, args) + "\n");
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                String string2 = new JSONObject().put("error", "timeout").put("message", "Timed out waiting for the user to grant the " + humanLabel + " permission.").toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return new NativeOffloadResult(77, offloadOutput2.formatBody(string2, args) + "\n");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult doList(OffloadArgs args) throws JSONException, NoWhenBranchMatchedException {
        Cursor cursor;
        Throwable th;
        String calFilter;
        Cursor cursor2;
        String calName;
        int limit;
        args = args;
        NativeOffloadResult it = ensurePermission(CollectionsKt.listOf("android.permission.READ_CALENDAR"), new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$$ExternalSyntheticLambda3
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.hasRead());
            }
        }, "read", "android.permission.READ_CALENDAR", args);
        if (it != null) {
            return it;
        }
        Pair<Long, Long> pairResolveDateRange = resolveDateRange(args);
        if (pairResolveDateRange == null) {
            return new NativeOffloadResult(2, "android-calendar list: invalid or missing date range. Use --today, --days N, or --start/--end (ISO 8601 or YYYY-MM-DD).\n");
        }
        long startMs = ((Number) pairResolveDateRange.component1()).longValue();
        long endMs = ((Number) pairResolveDateRange.component2()).longValue();
        Integer num = args.getInt("limit");
        int limit2 = (num == null && (num = args.getInt("max")) == null) ? DEFAULT_LIMIT : num.intValue();
        String str = "calendar";
        String calFilter2 = args.get("calendar");
        String[] projection = {"_id", "title", "dtstart", "dtend", "eventLocation", "description", "allDay", "calendar_id", "calendar_displayName"};
        String[] selArgs = {String.valueOf(startMs - DAY_MS), String.valueOf(endMs + DAY_MS)};
        try {
            Cursor cursor3 = this.context.getContentResolver().query(CalendarContract.Events.CONTENT_URI, projection, "dtstart >= ? AND dtstart <= ?", selArgs, "dtstart ASC");
            if (cursor3 == null) {
                return new NativeOffloadResult(1, providerErrorJson(null, args));
            }
            Iterable rows = new ArrayList();
            Cursor cursor4 = cursor3;
            try {
                Cursor it2 = cursor4;
                while (true) {
                    cursor3 = cursor3;
                    if (!it2.moveToNext()) {
                        break;
                    }
                    projection = projection;
                    it2 = it2;
                    try {
                        String string = it2.getString(8);
                        if (string == null) {
                            string = "";
                        }
                        String calName2 = string;
                        try {
                            if (calFilter2 != null) {
                                calName = calName2;
                                limit = limit2;
                                try {
                                    cursor2 = cursor4;
                                    try {
                                        calFilter = calFilter2;
                                        try {
                                            if (!StringsKt.contains(calName, calFilter2, true)) {
                                                limit2 = limit;
                                                cursor4 = cursor2;
                                                calFilter2 = calFilter;
                                            }
                                        } catch (Throwable th2) {
                                            cursor = cursor2;
                                            th = th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor = cursor2;
                                        th = th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    cursor2 = cursor4;
                                }
                            } else {
                                calFilter = calFilter2;
                                cursor2 = cursor4;
                                calName = calName2;
                                limit = limit2;
                            }
                            boolean allDay = it2.getInt(6) == 1;
                            Long rawEnd = it2.isNull(3) ? null : Long.valueOf(it2.getLong(3));
                            Pair pairAllDayLocalRange$app_githubDebug$default = allDay ? Companion.allDayLocalRange$app_githubDebug$default(INSTANCE, it2.getLong(2), rawEnd, null, 4, null) : TuplesKt.to(Long.valueOf(it2.getLong(2)), Long.valueOf(rawEnd != null ? rawEnd.longValue() : 0L));
                            long s0 = ((Number) pairAllDayLocalRange$app_githubDebug$default.component1()).longValue();
                            long e0 = ((Number) pairAllDayLocalRange$app_githubDebug$default.component2()).longValue();
                            String calName3 = calName;
                            if (s0 < startMs) {
                                limit2 = limit;
                                cursor4 = cursor2;
                                calFilter2 = calFilter;
                                endMs = endMs;
                                startMs = startMs;
                            } else if (s0 > endMs) {
                                limit2 = limit;
                                cursor4 = cursor2;
                                calFilter2 = calFilter;
                            } else {
                                ArrayList arrayList = (Collection) rows;
                                long endMs2 = endMs;
                                try {
                                    Long lValueOf = Long.valueOf(s0);
                                    long startMs2 = startMs;
                                    try {
                                        String str2 = str;
                                        JSONObject jSONObjectPut = new JSONObject().put("id", it2.getLong(0));
                                        String string2 = it2.getString(1);
                                        if (string2 == null) {
                                            string2 = "";
                                        }
                                        JSONObject jSONObjectPut2 = jSONObjectPut.put("title", string2).put("start", formatIso(s0)).put("start_ms", s0).put("end", formatIso(e0)).put("end_ms", e0);
                                        String string3 = it2.getString(4);
                                        if (string3 == null) {
                                            string3 = "";
                                        }
                                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("location", string3);
                                        String string4 = it2.getString(5);
                                        if (string4 == null) {
                                            string4 = "";
                                        }
                                        JSONObject jSONObjectPut4 = jSONObjectPut3.put("notes", string4);
                                        String string5 = it2.getString(5);
                                        if (string5 == null) {
                                            string5 = "";
                                        }
                                        arrayList.add(TuplesKt.to(lValueOf, jSONObjectPut4.put("description", string5).put("is_all_day", it2.getInt(6) == 1).put("all_day", it2.getInt(6) == 1).put("calendar_id", it2.getLong(7)).put(str2, calName3)));
                                        str = str2;
                                        limit2 = limit;
                                        cursor4 = cursor2;
                                        calFilter2 = calFilter;
                                        endMs = endMs2;
                                        startMs = startMs2;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        cursor = cursor2;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    cursor = cursor2;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            cursor = cursor2;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        cursor = cursor4;
                    }
                    try {
                        throw th;
                    } catch (Throwable th9) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th9;
                    }
                }
                long startMs3 = startMs;
                long endMs3 = endMs;
                int limit3 = limit2;
                Cursor cursor5 = cursor4;
                try {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor5, (Throwable) null);
                    JSONArray matches = new JSONArray();
                    Iterable $this$sortedBy$iv = rows;
                    Iterable $this$forEach$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$doList$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            Pair it3 = (Pair) t;
                            Long l = (Long) it3.getFirst();
                            Pair it4 = (Pair) t2;
                            return ComparisonsKt.compareValues(l, (Long) it4.getFirst());
                        }
                    });
                    for (Object element$iv : $this$forEach$iv) {
                        matches.put(((Pair) element$iv).getSecond());
                    }
                    int total = matches.length();
                    boolean truncated = total > limit3;
                    JSONArray events = new JSONArray();
                    int iMin = Math.min(total, limit3);
                    for (int i = 0; i < iMin; i++) {
                        events.put(matches.getJSONObject(i));
                    }
                    int i2 = events.length();
                    if (i2 == 0) {
                        JSONArray accounts = listWritableCalendars();
                        if (accounts.length() == 0) {
                            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                            String string6 = new JSONObject().put("events", new JSONArray()).put("warning", "calendar_no_account").put("message", "No calendar account is configured on this device. Ask the user to add a Google or Exchange account in system Settings → Accounts.").toString();
                            Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                            return new NativeOffloadResult(0, offloadOutput.formatBody(string6, args) + "\n");
                        }
                    }
                    JSONObject data = new JSONObject().put("events", events).put("range", new JSONObject().put("start", formatIso(startMs3)).put("end", formatIso(endMs3))).put("count", events.length());
                    if (truncated) {
                        data.put("_warning", "Results truncated by --limit. Returned " + limit3 + " of " + total + " total records. Use a larger --limit to retrieve more data.");
                        data.put("total_available", total);
                    }
                    OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                    String string7 = data.toString(2);
                    Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                    return new NativeOffloadResult(0, offloadOutput2.formatBody(string7, args) + "\n");
                } catch (Throwable th10) {
                    cursor = cursor5;
                    th = th10;
                }
            } catch (Throwable th11) {
                cursor = cursor4;
                th = th11;
            }
        } catch (SecurityException e) {
            return new NativeOffloadResult(77, providerBlockedJson("READ_CALENDAR", e, args));
        } catch (Throwable e2) {
            return new NativeOffloadResult(1, providerErrorJson(e2, args));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:108:0x02d5 A[Catch: all -> 0x0272, SecurityException -> 0x027a, TRY_ENTER, TRY_LEAVE, TryCatch #16 {SecurityException -> 0x027a, all -> 0x0272, blocks: (B:95:0x0264, B:108:0x02d5), top: B:190:0x0264 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02da  */
    /* JADX WARN: Code duplicated, block: B:122:0x0316  */
    /* JADX WARN: Code duplicated, block: B:133:0x033e A[Catch: all -> 0x037f, SecurityException -> 0x0382, TryCatch #24 {SecurityException -> 0x0382, all -> 0x037f, blocks: (B:131:0x0331, B:133:0x033e, B:135:0x0343, B:137:0x0349, B:138:0x0352), top: B:175:0x0331 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0302 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final NativeOffloadResult doCreate(OffloadArgs args) throws JSONException, NoWhenBranchMatchedException {
        long startMsFinal;
        long startMsFinal2;
        int i;
        char c;
        long jLongValue;
        long jLongValue2;
        Target.Found found;
        JSONObject data;
        Companion.CalRef cal;
        Companion.CalRef cal2;
        NativeOffloadResult it = ensurePermission(CollectionsKt.listOf(new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"}), new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.hasWrite());
            }
        }, "write", "android.permission.WRITE_CALENDAR", args);
        if (it != null) {
            return it;
        }
        String title = args.get("title");
        if (title == null) {
            return new NativeOffloadResult(2, "android-calendar create: --title is required\n");
        }
        String startStr = args.get("start");
        if (startStr == null) {
            return new NativeOffloadResult(2, "android-calendar create: --start is required\n");
        }
        Long date$app_githubDebug = INSTANCE.parseDate$app_githubDebug(startStr);
        if (date$app_githubDebug == null) {
            return new NativeOffloadResult(2, "android-calendar: invalid --start '" + startStr + "'\n");
        }
        long startMs = date$app_githubDebug.longValue();
        String endArg = args.get("end");
        Long endParsed = endArg != null ? INSTANCE.parseDate$app_githubDebug(endArg) : null;
        if (endArg != null && endParsed == null) {
            return new NativeOffloadResult(2, "android-calendar: invalid --end '" + endArg + "'\n");
        }
        boolean allDay = args.hasFlag("all-day") || (INSTANCE.isDateOnly$app_githubDebug(startStr) && INSTANCE.isDateOnly$app_githubDebug(endArg));
        if (allDay) {
            Pair<Long, Long> pairAllDayBounds$app_githubDebug = INSTANCE.allDayBounds$app_githubDebug(startMs, endParsed);
            long s0 = ((Number) pairAllDayBounds$app_githubDebug.component1()).longValue();
            long e0 = ((Number) pairAllDayBounds$app_githubDebug.component2()).longValue();
            startMsFinal = s0;
            startMsFinal2 = e0;
        } else {
            long endMs = endParsed != null ? endParsed.longValue() : startMs + 3600000;
            startMsFinal = startMs;
            startMsFinal2 = endMs;
        }
        String str = args.get("notes");
        if (str == null) {
            i = 1;
            c = 0;
            str = args.get("description");
        } else {
            i = 1;
            c = 0;
        }
        String notes = str;
        String[] strArr = new String[i];
        strArr[c] = "alarm";
        Integer alarmMinutes = args.getInt(strArr);
        Target target = resolveTarget(args, "create");
        if (target instanceof Target.Failed) {
            return ((Target.Failed) target).getResult();
        }
        Target.Found found2 = target instanceof Target.Found ? (Target.Found) target : null;
        if (found2 == null || (cal2 = found2.getCal()) == null) {
            Long lPickWritableCalendar = pickWritableCalendar();
            if (lPickWritableCalendar == null) {
                return missingCalendarError(args);
            }
            jLongValue = lPickWritableCalendar.longValue();
        } else {
            jLongValue = cal2.getId();
        }
        long calendarId = jLongValue;
        ContentValues $this$doCreate_u24lambda_u2411 = new ContentValues();
        $this$doCreate_u24lambda_u2411.put("calendar_id", Long.valueOf(calendarId));
        $this$doCreate_u24lambda_u2411.put("title", title);
        $this$doCreate_u24lambda_u2411.put("dtstart", Long.valueOf(startMsFinal));
        $this$doCreate_u24lambda_u2411.put("dtend", Long.valueOf(startMsFinal2));
        $this$doCreate_u24lambda_u2411.put("eventTimezone", TimeZone.getDefault().getID());
        if (notes != null) {
            $this$doCreate_u24lambda_u2411.put("description", notes);
        }
        String it2 = args.get("location");
        if (it2 != null) {
            $this$doCreate_u24lambda_u2411.put("eventLocation", it2);
        }
        if (allDay) {
            INSTANCE.putAllDay$app_githubDebug($this$doCreate_u24lambda_u2411, startMsFinal, startMsFinal2);
        }
        try {
            Uri uri = this.context.getContentResolver().insert(CalendarContract.Events.CONTENT_URI, $this$doCreate_u24lambda_u2411);
            try {
                if (uri == null) {
                    try {
                        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                        String string = new JSONObject().put("error", "insert_failed").put("message", "ContentResolver.insert returned null").toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        return new NativeOffloadResult(1, offloadOutput.formatBody(string, args) + "\n");
                    } catch (SecurityException e) {
                        e = e;
                        return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                    } catch (Throwable th) {
                        e = th;
                        return new NativeOffloadResult(1, providerErrorJson(e, args));
                    }
                }
                try {
                    String lastPathSegment = uri.getLastPathSegment();
                    Long eventId = lastPathSegment != null ? StringsKt.toLongOrNull(lastPathSegment) : null;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        if (eventId != null && alarmMinutes != null) {
                                            try {
                                                if (alarmMinutes.intValue() >= 0) {
                                                    try {
                                                        insertReminder(eventId.longValue(), alarmMinutes.intValue());
                                                    } catch (SecurityException e2) {
                                                        e = e2;
                                                        return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                                                    } catch (Throwable th2) {
                                                        e = th2;
                                                        return new NativeOffloadResult(1, providerErrorJson(e, args));
                                                    }
                                                }
                                                AppLogger.INSTANCE.info(TAG, "create: id=" + eventId + " title='" + title + "' alarm=" + alarmMinutes);
                                                JSONObject jSONObject = new JSONObject();
                                                if (eventId != null) {
                                                    jLongValue2 = eventId.longValue();
                                                } else {
                                                    jLongValue2 = -1;
                                                }
                                                JSONObject jSONObjectPut = jSONObject.put("id", jLongValue2).put("title", title).put("start", formatIso(startMsFinal));
                                                long endMs2 = startMsFinal2;
                                                JSONObject jSONObjectPut2 = jSONObjectPut.put("end", formatIso(endMs2));
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                                                if (target instanceof Target.Found) {
                                                    try {
                                                        found = (Target.Found) target;
                                                    } catch (SecurityException e3) {
                                                        e = e3;
                                                        return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                                                    } catch (Throwable th3) {
                                                        e = th3;
                                                        return new NativeOffloadResult(1, providerErrorJson(e, args));
                                                    }
                                                } else {
                                                    found = null;
                                                }
                                                data = putCalendar(jSONObjectPut2, (found != null || (cal = found.getCal()) == null) ? calendarById(calendarId) : cal).put("is_all_day", allDay);
                                                if (notes != null) {
                                                    data.put("notes", notes);
                                                }
                                                if (alarmMinutes != null && alarmMinutes.intValue() >= 0) {
                                                    data.put("alarm_minutes_before", alarmMinutes.intValue());
                                                }
                                                OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                                                String string2 = data.toString(2);
                                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                return new NativeOffloadResult(0, offloadOutput2.formatBody(string2, args) + "\n");
                                            } catch (SecurityException e4) {
                                                e = e4;
                                                return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                                            } catch (Throwable th4) {
                                                e = th4;
                                                return new NativeOffloadResult(1, providerErrorJson(e, args));
                                            }
                                        }
                                        data = putCalendar(jSONObjectPut2, (found != null || (cal = found.getCal()) == null) ? calendarById(calendarId) : cal).put("is_all_day", allDay);
                                        if (notes != null) {
                                            data.put("notes", notes);
                                        }
                                        if (alarmMinutes != null) {
                                            data.put("alarm_minutes_before", alarmMinutes.intValue());
                                        }
                                        OffloadOutput offloadOutput3 = OffloadOutput.INSTANCE;
                                        String string3 = data.toString(2);
                                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                        return new NativeOffloadResult(0, offloadOutput3.formatBody(string3, args) + "\n");
                                    } catch (SecurityException e5) {
                                        e = e5;
                                        return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                                    } catch (Throwable th5) {
                                        e = th5;
                                        return new NativeOffloadResult(1, providerErrorJson(e, args));
                                    }
                                } catch (SecurityException e6) {
                                    e = e6;
                                    return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                                } catch (Throwable th6) {
                                    e = th6;
                                    return new NativeOffloadResult(1, providerErrorJson(e, args));
                                }
                                JSONObject jSONObjectPut3 = jSONObjectPut.put("end", formatIso(endMs2));
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                                if (target instanceof Target.Found) {
                                    found = (Target.Found) target;
                                } else {
                                    found = null;
                                }
                            } catch (SecurityException e7) {
                                e = e7;
                            } catch (Throwable th7) {
                                e = th7;
                            }
                            JSONObject jSONObjectPut4 = jSONObject.put("id", jLongValue2).put("title", title).put("start", formatIso(startMsFinal));
                            long endMs3 = startMsFinal2;
                        } catch (SecurityException e8) {
                            e = e8;
                        } catch (Throwable th8) {
                            e = th8;
                        }
                        AppLogger.INSTANCE.info(TAG, "create: id=" + eventId + " title='" + title + "' alarm=" + alarmMinutes);
                        JSONObject jSONObject2 = new JSONObject();
                        if (eventId != null) {
                            jLongValue2 = eventId.longValue();
                        } else {
                            jLongValue2 = -1;
                        }
                    } catch (SecurityException e9) {
                        e = e9;
                    } catch (Throwable th9) {
                        e = th9;
                    }
                } catch (SecurityException e10) {
                    e = e10;
                } catch (Throwable th10) {
                    e = th10;
                }
            } catch (SecurityException e11) {
                e = e11;
            } catch (Throwable th11) {
                e = th11;
            }
        } catch (SecurityException e12) {
            e = e12;
        } catch (Throwable th12) {
            e = th12;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult doUpdate(OffloadArgs args) throws JSONException, NoWhenBranchMatchedException {
        Long lValueOf;
        Long newEnd;
        Pair pairAllDayLocalRange$app_githubDebug$default;
        String str;
        String str2;
        int iUpdate;
        Pair pairAllDayLocalRange$app_githubDebug$default2;
        NativeOffloadResult it = ensurePermission(CollectionsKt.listOf(new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"}), new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$$ExternalSyntheticLambda4
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.hasWrite());
            }
        }, "write", "android.permission.WRITE_CALENDAR", args);
        if (it != null) {
            return it;
        }
        Long l = args.getLong("id");
        if (l == null) {
            return new NativeOffloadResult(2, "android-calendar update: --id <event_id> is required\n");
        }
        long id = l.longValue();
        ContentValues values = new ContentValues();
        String it2 = args.get("title");
        if (it2 != null) {
            values.put("title", it2);
        }
        String startStr = args.get("start");
        String endStr = args.get("end");
        if (startStr != null) {
            Long date$app_githubDebug = INSTANCE.parseDate$app_githubDebug(startStr);
            if (date$app_githubDebug == null) {
                return new NativeOffloadResult(2, "android-calendar update: invalid --start '" + startStr + "'\n");
            }
            lValueOf = Long.valueOf(date$app_githubDebug.longValue());
        } else {
            lValueOf = null;
        }
        Long newStart = lValueOf;
        if (endStr != null) {
            Long date$app_githubDebug2 = INSTANCE.parseDate$app_githubDebug(endStr);
            if (date$app_githubDebug2 == null) {
                return new NativeOffloadResult(2, "android-calendar update: invalid --end '" + endStr + "'\n");
            }
            newEnd = Long.valueOf(date$app_githubDebug2.longValue());
        } else {
            newEnd = null;
        }
        boolean sawDate = (startStr == null && endStr == null) ? false : true;
        boolean allBare = sawDate && (startStr == null || INSTANCE.isDateOnly$app_githubDebug(startStr)) && (endStr == null || INSTANCE.isDateOnly$app_githubDebug(endStr));
        boolean makeAllDay = args.hasFlag("all-day") || allBare;
        boolean carriesTime = ((startStr == null || INSTANCE.isDateOnly$app_githubDebug(startStr)) && (endStr == null || INSTANCE.isDateOnly$app_githubDebug(endStr))) ? false : true;
        if (makeAllDay || sawDate) {
            EventTiming cur = readTiming(id);
            if (cur == null) {
                return new NativeOffloadResult(1, "android-calendar update: no event with --id " + id + "\n");
            }
            boolean switching = makeAllDay != cur.getAllDay();
            if (switching && cur.getRrule() != null) {
                return new NativeOffloadResult(2, "android-calendar update: event " + id + " repeats; switching a recurring event between all-day and timed is not supported\n");
            }
            if (cur.getAllDay()) {
                pairAllDayLocalRange$app_githubDebug$default = Companion.allDayLocalRange$app_githubDebug$default(INSTANCE, cur.getDtStart(), cur.getDtEnd(), null, 4, null);
            } else {
                Long lValueOf2 = Long.valueOf(cur.getDtStart());
                Long dtEnd = cur.getDtEnd();
                pairAllDayLocalRange$app_githubDebug$default = TuplesKt.to(lValueOf2, Long.valueOf(dtEnd != null ? dtEnd.longValue() : cur.getDtStart() + 3600000));
            }
            long curStart = ((Number) pairAllDayLocalRange$app_githubDebug$default.component1()).longValue();
            long curEnd = ((Number) pairAllDayLocalRange$app_githubDebug$default.component2()).longValue();
            if (makeAllDay) {
                Pair<Long, Long> pairAllDayBounds$app_githubDebug = INSTANCE.allDayBounds$app_githubDebug(newStart != null ? newStart.longValue() : curStart, Long.valueOf(newEnd != null ? newEnd.longValue() : curEnd));
                long s0 = ((Number) pairAllDayBounds$app_githubDebug.component1()).longValue();
                long e0 = ((Number) pairAllDayBounds$app_githubDebug.component2()).longValue();
                str = "\n";
                str2 = "end";
                INSTANCE.putAllDay$app_githubDebug(values, s0, e0);
            } else {
                str = "\n";
                str2 = "end";
                if (cur.getAllDay() && carriesTime) {
                    long s1 = newStart != null ? newStart.longValue() : curStart;
                    long e1 = newEnd != null ? newEnd.longValue() : curEnd;
                    if (e1 <= s1) {
                        e1 = s1 + 3600000;
                    }
                    values.put("allDay", (Integer) 0);
                    values.put("eventTimezone", TimeZone.getDefault().getID());
                    values.put("dtstart", Long.valueOf(s1));
                    values.put("dtend", Long.valueOf(e1));
                } else {
                    if (newStart != null) {
                        values.put("dtstart", Long.valueOf(newStart.longValue()));
                    }
                    if (newEnd != null) {
                        values.put("dtend", Long.valueOf(newEnd.longValue()));
                    }
                }
            }
        } else {
            str = "\n";
            str2 = "end";
        }
        String it3 = args.get("location");
        if (it3 != null) {
            values.put("eventLocation", it3);
        }
        String it4 = args.get("notes");
        if (it4 == null) {
            it4 = args.get("description");
        }
        if (it4 != null) {
            values.put("description", it4);
        }
        Target target = resolveTarget(args, "update");
        if (target instanceof Target.Failed) {
            return ((Target.Failed) target).getResult();
        }
        if (target instanceof Target.Found) {
            values.put("calendar_id", Long.valueOf(((Target.Found) target).getCal().getId()));
        } else if (!Intrinsics.areEqual(target, Target.NotRequested.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        Integer alarmMinutes = args.getInt("alarm");
        if (values.size() == 0 && alarmMinutes == null) {
            return new NativeOffloadResult(2, "android-calendar update: nothing to update — supply at least one field flag\n");
        }
        try {
            if (values.size() > 0) {
                try {
                    Uri uri = CalendarContract.Events.CONTENT_URI.buildUpon().appendPath(String.valueOf(id)).build();
                    iUpdate = this.context.getContentResolver().update(uri, values, null, null);
                } catch (SecurityException e) {
                    e = e;
                    return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                } catch (Throwable th) {
                    e = th;
                    return new NativeOffloadResult(1, providerErrorJson(e, args));
                }
            } else {
                iUpdate = 0;
            }
            int updated = iUpdate;
            if (alarmMinutes != null && alarmMinutes.intValue() >= 0) {
                replaceReminder(id, alarmMinutes.intValue());
            }
            AppLogger.INSTANCE.info(TAG, "update: id=" + id + " rows=" + updated + " alarm=" + alarmMinutes);
            JSONObject jSONObjectPut = new JSONObject().put("id", id).put("updated", updated > 0 || alarmMinutes != null).put("rows", updated);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            JSONObject data = putCalendar(jSONObjectPut, calendarOfEvent(id));
            EventTiming t = readTiming(id);
            if (t != null) {
                if (t.getAllDay()) {
                    pairAllDayLocalRange$app_githubDebug$default2 = Companion.allDayLocalRange$app_githubDebug$default(INSTANCE, t.getDtStart(), t.getDtEnd(), null, 4, null);
                } else {
                    Long lValueOf3 = Long.valueOf(t.getDtStart());
                    Long dtEnd2 = t.getDtEnd();
                    pairAllDayLocalRange$app_githubDebug$default2 = TuplesKt.to(lValueOf3, Long.valueOf(dtEnd2 != null ? dtEnd2.longValue() : t.getDtStart()));
                }
                try {
                    data.put("start", formatIso(((Number) pairAllDayLocalRange$app_githubDebug$default2.component1()).longValue())).put(str2, formatIso(((Number) pairAllDayLocalRange$app_githubDebug$default2.component2()).longValue())).put("is_all_day", t.getAllDay());
                } catch (SecurityException e2) {
                    e = e2;
                    return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
                } catch (Throwable th2) {
                    e = th2;
                    return new NativeOffloadResult(1, providerErrorJson(e, args));
                }
            }
            if (alarmMinutes != null && alarmMinutes.intValue() >= 0) {
                data.put("alarm_minutes_before", alarmMinutes.intValue());
            }
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = data.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + str);
        } catch (SecurityException e3) {
            e = e3;
        } catch (Throwable th3) {
            e = th3;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult doDelete(OffloadArgs args) throws NoWhenBranchMatchedException {
        NativeOffloadResult it = ensurePermission(CollectionsKt.listOf("android.permission.WRITE_CALENDAR"), new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$$ExternalSyntheticLambda5
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.hasWrite());
            }
        }, "write", "android.permission.WRITE_CALENDAR", args);
        if (it != null) {
            return it;
        }
        Long l = args.getLong("id");
        if (l == null) {
            return new NativeOffloadResult(2, "android-calendar delete: --id <event_id> is required\n");
        }
        long id = l.longValue();
        try {
            Uri uri = CalendarContract.Events.CONTENT_URI.buildUpon().appendPath(String.valueOf(id)).build();
            Companion.CalRef cal = calendarOfEvent(id);
            int rows = this.context.getContentResolver().delete(uri, null, null);
            if (rows <= 0) {
                String body = new JSONObject().put("error", "not_found").put("id", id).put("message", "No event with id=" + id + " (already deleted, or not visible to this app).").toString();
                Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + "\n");
            }
            AppLogger.INSTANCE.info(TAG, "delete: id=" + id + " rows=" + rows);
            JSONObject jSONObjectPut = new JSONObject().put("id", id).put("deleted", true).put("rows", rows);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            JSONObject data = putCalendar(jSONObjectPut, cal);
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = data.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + "\n");
        } catch (SecurityException e) {
            return new NativeOffloadResult(77, providerBlockedJson("WRITE_CALENDAR", e, args));
        } catch (Throwable e2) {
            return new NativeOffloadResult(1, providerErrorJson(e2, args));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    private final NativeOffloadResult doFreebusy(OffloadArgs args) throws JSONException, NoWhenBranchMatchedException {
        Throwable th;
        JSONArray busy;
        int i;
        NativeOffloadResult it = ensurePermission(CollectionsKt.listOf("android.permission.READ_CALENDAR"), new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.hasRead());
            }
        }, "read", "android.permission.READ_CALENDAR", args);
        if (it != null) {
            return it;
        }
        int i2 = 0;
        String str = args.get("start");
        if (str == null) {
            return new NativeOffloadResult(2, "android-calendar freebusy: --start is required\n");
        }
        String startStr = str;
        String str2 = args.get("end");
        if (str2 == null) {
            return new NativeOffloadResult(2, "android-calendar freebusy: --end is required\n");
        }
        String endStr = str2;
        Long date$app_githubDebug = INSTANCE.parseDate$app_githubDebug(startStr);
        if (date$app_githubDebug == null) {
            return new NativeOffloadResult(2, "android-calendar: invalid --start '" + startStr + "'\n");
        }
        long startMs = date$app_githubDebug.longValue();
        Long date$app_githubDebug2 = INSTANCE.parseDate$app_githubDebug(endStr);
        if (date$app_githubDebug2 == null) {
            return new NativeOffloadResult(2, "android-calendar: invalid --end '" + endStr + "'\n");
        }
        long endMs = date$app_githubDebug2.longValue();
        if (endMs <= startMs) {
            return new NativeOffloadResult(2, "android-calendar freebusy: --end must be after --start\n");
        }
        String str3 = "title";
        int i3 = 3;
        String[] projection = {"title", "dtstart", "dtend", "allDay"};
        String[] selArgs = {String.valueOf(endMs), String.valueOf(startMs)};
        try {
            Cursor cursor = this.context.getContentResolver().query(CalendarContract.Events.CONTENT_URI, projection, "dtstart < ? AND dtend > ?", selArgs, "dtstart ASC");
            if (cursor == null) {
                return new NativeOffloadResult(1, providerErrorJson(null, args));
            }
            JSONArray busy2 = new JSONArray();
            Cursor cursor2 = cursor;
            try {
                Cursor it2 = cursor2;
                while (it2.moveToNext()) {
                    it2 = it2;
                    try {
                        if ((it2.getInt(i3) == 1 ? 1 : i2) == 0) {
                            JSONObject jSONObject = new JSONObject();
                            String string = it2.getString(i2);
                            if (string == null) {
                                string = "";
                            }
                            JSONObject jSONObjectPut = jSONObject.put(str3, string);
                            String endStr2 = endStr;
                            String str4 = str3;
                            try {
                                JSONArray busy3 = busy2;
                                try {
                                    busy3.put(jSONObjectPut.put("start", formatIso(it2.getLong(1))).put("end", formatIso(it2.getLong(2))));
                                    busy2 = busy3;
                                    endStr = endStr2;
                                    str3 = str4;
                                    i3 = 3;
                                    i2 = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(cursor2, th);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            i3 = 3;
                            i2 = 0;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                JSONArray busy4 = busy2;
                try {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, (Throwable) null);
                    JSONArray free = new JSONArray();
                    long cursorMs = startMs;
                    int i4 = 0;
                    int i5 = busy4.length();
                    while (i4 < i5) {
                        JSONObject b = busy4.getJSONObject(i4);
                        int i6 = i5;
                        Companion companion = INSTANCE;
                        String startStr2 = startStr;
                        String startStr3 = b.getString("start");
                        Intrinsics.checkNotNullExpressionValue(startStr3, "getString(...)");
                        Long date$app_githubDebug3 = companion.parseDate$app_githubDebug(startStr3);
                        if (date$app_githubDebug3 != null) {
                            long bStart = date$app_githubDebug3.longValue();
                            Companion companion2 = INSTANCE;
                            String string2 = b.getString("end");
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            Long date$app_githubDebug4 = companion2.parseDate$app_githubDebug(string2);
                            if (date$app_githubDebug4 != null) {
                                long bEnd = date$app_githubDebug4.longValue();
                                busy = busy4;
                                i = i4;
                                long segStart = Math.max(bStart, startMs);
                                long segEnd = Math.min(bEnd, endMs);
                                if (cursorMs < segStart) {
                                    free.put(new JSONObject().put("start", formatIso(cursorMs)).put("end", formatIso(segStart)));
                                }
                                if (segEnd > cursorMs) {
                                    cursorMs = segEnd;
                                }
                            } else {
                                busy = busy4;
                                i = i4;
                            }
                        } else {
                            busy = busy4;
                            i = i4;
                        }
                        i4 = i + 1;
                        i5 = i6;
                        startStr = startStr2;
                        busy4 = busy;
                    }
                    JSONArray busy5 = busy4;
                    if (cursorMs < endMs) {
                        free.put(new JSONObject().put("start", formatIso(cursorMs)).put("end", formatIso(endMs)));
                    }
                    AppLogger.INSTANCE.info(TAG, "freebusy: busy=" + busy5.length() + " free=" + free.length());
                    JSONObject data = new JSONObject().put("busy", busy5).put("free", free);
                    OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                    String string3 = data.toString(2);
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    return new NativeOffloadResult(0, offloadOutput.formatBody(string3, args) + "\n");
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (SecurityException e) {
            return new NativeOffloadResult(77, providerBlockedJson("READ_CALENDAR", e, args));
        } catch (Throwable e2) {
            return new NativeOffloadResult(1, providerErrorJson(e2, args));
        }
    }

    private final void insertReminder(long eventId, int minutesBefore) {
        ContentValues values = new ContentValues();
        values.put("event_id", Long.valueOf(eventId));
        values.put("minutes", Integer.valueOf(minutesBefore));
        values.put("method", (Integer) 1);
        try {
            this.context.getContentResolver().insert(CalendarContract.Reminders.CONTENT_URI, values);
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "insertReminder failed for event=" + eventId + ": " + e.getMessage());
        }
    }

    private final void replaceReminder(long eventId, int minutesBefore) {
        try {
            this.context.getContentResolver().delete(CalendarContract.Reminders.CONTENT_URI, "event_id = ?", new String[]{String.valueOf(eventId)});
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "replaceReminder delete failed for event=" + eventId + ": " + e.getMessage());
        }
        insertReminder(eventId, minutesBefore);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult doListCalendars(OffloadArgs args) throws JSONException, NoWhenBranchMatchedException {
        NativeOffloadResult it = ensurePermission(CollectionsKt.listOf("android.permission.READ_CALENDAR"), new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$$ExternalSyntheticLambda1
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.hasRead());
            }
        }, "read", "android.permission.READ_CALENDAR", args);
        if (it != null) {
            return it;
        }
        JSONArray arr = listWritableCalendars();
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = arr.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + "\n");
    }

    private final Pair<Long, Long> resolveDateRange(OffloadArgs args) {
        long startMs;
        long endMs;
        Long lValueOf;
        Long lValueOf2;
        long now = System.currentTimeMillis();
        if (!args.hasFlag("today")) {
            Integer num = args.getInt("days");
            if (num == null) {
                String startStr = args.get("start");
                String endStr = args.get("end");
                if (startStr != null) {
                    Long date$app_githubDebug = INSTANCE.parseDate$app_githubDebug(startStr);
                    if (date$app_githubDebug == null) {
                        return null;
                    }
                    startMs = date$app_githubDebug.longValue();
                } else {
                    startMs = now - DAY_MS;
                }
                if (endStr != null) {
                    Long date$app_githubDebug2 = INSTANCE.parseDate$app_githubDebug(endStr);
                    if (date$app_githubDebug2 == null) {
                        return null;
                    }
                    endMs = date$app_githubDebug2.longValue();
                } else {
                    endMs = now;
                }
                if (startMs > endMs) {
                    lValueOf = Long.valueOf(endMs);
                    lValueOf2 = Long.valueOf(startMs);
                } else {
                    lValueOf = Long.valueOf(startMs);
                    lValueOf2 = Long.valueOf(endMs);
                }
                return TuplesKt.to(lValueOf, lValueOf2);
            }
            int days = num.intValue();
            int n = days <= 0 ? 7 : days;
            Calendar $this$resolveDateRange_u24lambda_u2432_u24lambda_u2431 = Calendar.getInstance();
            $this$resolveDateRange_u24lambda_u2432_u24lambda_u2431.setTimeInMillis(now - (((long) (((n * 24) * 60) * 60)) * 1000));
            $this$resolveDateRange_u24lambda_u2432_u24lambda_u2431.set(11, 0);
            $this$resolveDateRange_u24lambda_u2432_u24lambda_u2431.set(12, 0);
            $this$resolveDateRange_u24lambda_u2432_u24lambda_u2431.set(13, 0);
            $this$resolveDateRange_u24lambda_u2432_u24lambda_u2431.set(14, 0);
            return TuplesKt.to(Long.valueOf($this$resolveDateRange_u24lambda_u2432_u24lambda_u2431.getTimeInMillis()), Long.valueOf(now));
        }
        Calendar cal = Calendar.getInstance();
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        long s = cal.getTimeInMillis();
        return TuplesKt.to(Long.valueOf(s), Long.valueOf(DAY_MS + s));
    }

    /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target;", "", "<init>", "()V", "NotRequested", "Found", "Failed", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target$Failed;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target$Found;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target$NotRequested;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static abstract class Target {
        public /* synthetic */ Target(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target$NotRequested;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotRequested extends Target {
            public static final int $stable = 0;
            public static final NotRequested INSTANCE = new NotRequested();

            private NotRequested() {
                super(null);
            }
        }

        private Target() {
        }

        /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target$Found;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target;", "cal", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "<init>", "(Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;)V", "getCal", "()Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Found extends Target {
            public static final int $stable = 0;
            private final Companion.CalRef cal;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Found(Companion.CalRef cal) {
                super(null);
                Intrinsics.checkNotNullParameter(cal, "cal");
                this.cal = cal;
            }

            public final Companion.CalRef getCal() {
                return this.cal;
            }
        }

        /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target$Failed;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Target;", "result", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "<init>", "(Lcom/openminis/app/sandbox/NativeOffloadResult;)V", "getResult", "()Lcom/openminis/app/sandbox/NativeOffloadResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed extends Target {
            public static final int $stable = 0;
            private final NativeOffloadResult result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(NativeOffloadResult result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final NativeOffloadResult getResult() {
                return this.result;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Target resolveTarget(OffloadArgs args, String verb) throws JSONException, NoWhenBranchMatchedException {
        Companion.CalPick pick;
        String idArg = args.get("calendar-id");
        String name = args.get("calendar");
        if (idArg == null && name == null) {
            return Target.NotRequested.INSTANCE;
        }
        List<Companion.CalRef> listWritableCalendarRefs = writableCalendarRefs();
        if (idArg != null) {
            Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim(idArg).toString());
            if (longOrNull == null) {
                return new Target.Failed(targetError(args, verb, "invalid --calendar-id '" + idArg + "' (expected a number from `android-calendar calendars`).", listWritableCalendarRefs));
            }
            long id = longOrNull.longValue();
            pick = INSTANCE.pickCalendarById$app_githubDebug(id, listWritableCalendarRefs);
        } else {
            Companion companion = INSTANCE;
            Intrinsics.checkNotNull(name);
            pick = companion.pickCalendarByName$app_githubDebug(name, listWritableCalendarRefs);
        }
        if (pick instanceof Companion.CalPick.Found) {
            return new Target.Found(((Companion.CalPick.Found) pick).getCal());
        }
        if (pick instanceof Companion.CalPick.Missing) {
            return new Target.Failed(targetError(args, verb, ((Companion.CalPick.Missing) pick).getMessage(), listWritableCalendarRefs));
        }
        if (pick instanceof Companion.CalPick.Ambiguous) {
            return new Target.Failed(targetError(args, verb, ((Companion.CalPick.Ambiguous) pick).getMessage(), ((Companion.CalPick.Ambiguous) pick).getMatches()));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final NativeOffloadResult targetError(OffloadArgs args, String verb, String message, List<Companion.CalRef> candidates) throws JSONException {
        JSONArray list = new JSONArray();
        for (Companion.CalRef c : candidates) {
            list.put(c.toJson());
        }
        JSONObject body = new JSONObject().put("error", "invalid_args").put("message", "android-calendar " + verb + ": " + message + " Nothing was written.").put("candidates", list);
        AppLogger.INSTANCE.warning(TAG, verb + ": calendar target refused — " + message);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = body.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(2, offloadOutput.formatBody(string, args) + "\n");
    }

    private final List<Companion.CalRef> writableCalendarRefs() throws JSONException {
        JSONArray arr = listWritableCalendars();
        Iterable $this$map$iv = RangesKt.until(0, arr.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            JSONObject o = arr.getJSONObject(item$iv$iv);
            long jOptLong = o.optLong("id");
            String strOptString = o.optString("display_name");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            JSONArray arr2 = arr;
            String strOptString2 = o.optString("account_name");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            destination$iv$iv.add(new Companion.CalRef(jOptLong, strOptString, strOptString2));
            arr = arr2;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J:\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$EventTiming;", "", "dtStart", "", "dtEnd", "allDay", "", "rrule", "", "<init>", "(JLjava/lang/Long;ZLjava/lang/String;)V", "getDtStart", "()J", "getDtEnd", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAllDay", "()Z", "getRrule", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(JLjava/lang/Long;ZLjava/lang/String;)Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$EventTiming;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class EventTiming {
        private final boolean allDay;
        private final Long dtEnd;
        private final long dtStart;
        private final String rrule;

        public static /* synthetic */ EventTiming copy$default(EventTiming eventTiming, long j, Long l, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = eventTiming.dtStart;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                l = eventTiming.dtEnd;
            }
            Long l2 = l;
            if ((i & 4) != 0) {
                z = eventTiming.allDay;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                str = eventTiming.rrule;
            }
            return eventTiming.copy(j2, l2, z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDtStart() {
            return this.dtStart;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getDtEnd() {
            return this.dtEnd;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getAllDay() {
            return this.allDay;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRrule() {
            return this.rrule;
        }

        public final EventTiming copy(long dtStart, Long dtEnd, boolean allDay, String rrule) {
            return new EventTiming(dtStart, dtEnd, allDay, rrule);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventTiming)) {
                return false;
            }
            EventTiming eventTiming = (EventTiming) other;
            return this.dtStart == eventTiming.dtStart && Intrinsics.areEqual(this.dtEnd, eventTiming.dtEnd) && this.allDay == eventTiming.allDay && Intrinsics.areEqual(this.rrule, eventTiming.rrule);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.dtStart) * 31) + (this.dtEnd == null ? 0 : this.dtEnd.hashCode())) * 31) + Boolean.hashCode(this.allDay)) * 31) + (this.rrule != null ? this.rrule.hashCode() : 0);
        }

        public String toString() {
            return "EventTiming(dtStart=" + this.dtStart + ", dtEnd=" + this.dtEnd + ", allDay=" + this.allDay + ", rrule=" + this.rrule + ")";
        }

        public EventTiming(long dtStart, Long dtEnd, boolean allDay, String rrule) {
            this.dtStart = dtStart;
            this.dtEnd = dtEnd;
            this.allDay = allDay;
            this.rrule = rrule;
        }

        public final boolean getAllDay() {
            return this.allDay;
        }

        public final Long getDtEnd() {
            return this.dtEnd;
        }

        public final long getDtStart() {
            return this.dtStart;
        }

        public final String getRrule() {
            return this.rrule;
        }
    }

    private final EventTiming readTiming(long eventId) {
        EventTiming eventTiming;
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(CalendarContract.Events.CONTENT_URI.buildUpon().appendPath(String.valueOf(eventId)).build(), new String[]{"dtstart", "dtend", "allDay", "rrule"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor c = cursor;
                if (c.moveToFirst()) {
                    long j = c.getLong(0);
                    Long lValueOf = c.isNull(1) ? null : Long.valueOf(c.getLong(1));
                    boolean z = c.getInt(2) == 1;
                    String it = c.getString(3);
                    eventTiming = new EventTiming(j, lValueOf, z, (it == null || StringsKt.isBlank(it)) ? null : it);
                } else {
                    eventTiming = null;
                }
                CloseableKt.closeFinally(cursor, (Throwable) null);
                return eventTiming;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } catch (SecurityException e) {
            return null;
        }
    }

    private final Companion.CalRef calendarOfEvent(long eventId) {
        Long lValueOf;
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(CalendarContract.Events.CONTENT_URI.buildUpon().appendPath(String.valueOf(eventId)).build(), new String[]{"calendar_id"}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    lValueOf = c.moveToFirst() ? Long.valueOf(c.getLong(0)) : null;
                    CloseableKt.closeFinally(cursor, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            } else {
                lValueOf = null;
            }
            Long eventCalId = lValueOf;
            if (eventCalId == null) {
                return null;
            }
            long it = eventCalId.longValue();
            return calendarById(it);
        } catch (Throwable th3) {
            return null;
        }
    }

    private final Companion.CalRef calendarById(long id) {
        Companion.CalRef calRef;
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI.buildUpon().appendPath(String.valueOf(id)).build(), new String[]{"calendar_displayName", "account_name"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor c = cursor;
                if (c.moveToFirst()) {
                    String string = c.getString(0);
                    String str = "";
                    if (string == null) {
                        string = "";
                    }
                    String string2 = c.getString(1);
                    if (string2 != null) {
                        str = string2;
                    }
                    calRef = new Companion.CalRef(id, string, str);
                } else {
                    calRef = null;
                }
                CloseableKt.closeFinally(cursor, (Throwable) null);
                return calRef;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            return null;
        }
    }

    private final JSONObject putCalendar(JSONObject $this$putCalendar, Companion.CalRef cal) throws JSONException {
        if (cal == null) {
            return $this$putCalendar;
        }
        $this$putCalendar.put("calendar_id", cal.getId());
        $this$putCalendar.put("calendar", cal.getName());
        $this$putCalendar.put("calendar_source", cal.getAccount());
        return $this$putCalendar;
    }

    private final NativeOffloadResult missingCalendarError(OffloadArgs args) {
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = new JSONObject().put("error", "calendar_no_account").put("message", "No writable calendar found. Ask the user to add a Google, Exchange, or local calendar account, or pass --calendar <name> / --calendar-id <id>. Run `android-calendar calendars` to list available calendars.").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(1, offloadOutput.formatBody(string, args) + "\n");
    }

    private final String formatIso(long ms) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        String str = sdf.format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final JSONArray listWritableCalendars() {
        JSONArray arr;
        Throwable th;
        String[] projection = {"_id", "calendar_displayName", "account_name", "account_type", "calendar_access_level", "isPrimary"};
        JSONArray arr2 = new JSONArray();
        try {
            arr = null;
            Cursor cursorQuery = this.context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, projection, "calendar_access_level >= ?", new String[]{"500"}, null);
            if (cursorQuery == null) {
                return arr2;
            }
            try {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    while (c.moveToNext()) {
                        JSONArray arr3 = arr2;
                        try {
                            JSONObject jSONObjectPut = new JSONObject().put("id", c.getLong(0));
                            String string = c.getString(1);
                            String str = "";
                            if (string == null) {
                                string = "";
                            }
                            JSONObject jSONObjectPut2 = jSONObjectPut.put("display_name", string);
                            String string2 = c.getString(2);
                            if (string2 == null) {
                                string2 = "";
                            }
                            JSONObject jSONObjectPut3 = jSONObjectPut2.put("account_name", string2);
                            String string3 = c.getString(3);
                            if (string3 != null) {
                                str = string3;
                            }
                            arr = arr3;
                            try {
                                arr.put(jSONObjectPut3.put("account_type", str).put("access_level", c.getInt(4)).put("is_primary", c.getInt(5) == 1));
                                arr2 = arr;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(cursor, th);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            arr = arr3;
                            th = th4;
                            throw th;
                        }
                    }
                    arr = arr2;
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, (Throwable) null);
                    return arr;
                } catch (Throwable th5) {
                    arr = arr2;
                    th = th5;
                }
            } catch (Throwable th6) {
                e = th6;
            }
        } catch (Throwable th7) {
            e = th7;
            arr = arr2;
        }
        AppLogger.INSTANCE.warning(TAG, "listWritableCalendars: " + e.getMessage());
        return arr;
    }

    private final Long pickWritableCalendar() throws JSONException {
        JSONArray cals = listWritableCalendars();
        if (cals.length() == 0) {
            return null;
        }
        int bestIdx = 0;
        int bestScore = Integer.MIN_VALUE;
        int length = cals.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = cals.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            int s = pickWritableCalendar$score(jSONObject);
            if (s > bestScore) {
                bestScore = s;
                bestIdx = i;
            }
        }
        Long lValueOf = Long.valueOf(cals.getJSONObject(bestIdx).optLong("id", -1L));
        long it = lValueOf.longValue();
        if (it > 0) {
            return lValueOf;
        }
        return null;
    }

    private static final int pickWritableCalendar$score(JSONObject obj) {
        int s = Intrinsics.areEqual(obj.optString("account_type"), "com.google") ? 0 + 100 : 0;
        if (obj.optBoolean("is_primary")) {
            s += DEFAULT_LIMIT;
        }
        return obj.optInt("access_level") >= 700 ? s + 10 : s;
    }

    private final String providerBlockedJson(String perm, SecurityException e, OffloadArgs args) throws JSONException {
        String body = new JSONObject().put("error", "provider_blocked").put("message", perm + " is granted but the calendar provider refused the query (likely an OEM privacy layer like MIUI 'Other Permissions'). Ask the user to open app info and allow calendar access there. Underlying: " + e.getMessage()).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return OffloadOutput.INSTANCE.formatBody(body, args) + "\n";
    }

    private final String providerErrorJson(Throwable e, OffloadArgs args) throws JSONException {
        String message;
        JSONObject jSONObjectPut = new JSONObject().put("error", "provider_error");
        if (e == null || (message = e.getMessage()) == null) {
            message = "Calendar provider failed or missing on this device.";
        }
        String body = jSONObjectPut.put("message", message).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return OffloadOutput.INSTANCE.formatBody(body, args) + "\n";
    }

    /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u000256B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\bJ%\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0012J7\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001e\u0010\u001aJ-\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0000¢\u0006\u0002\b-J#\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0000¢\u0006\u0002\b0R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion;", "", "<init>", "()V", "isDateOnly", "", "s", "", "isDateOnly$app_githubDebug", "HOUR_MS", "", "DAY_MS", "putAllDay", "", "values", "Landroid/content/ContentValues;", "localStart", "localEnd", "putAllDay$app_githubDebug", "allDayStoredRange", "Lkotlin/Pair;", "localStartMs", "localEndMs", "local", "Ljava/util/TimeZone;", "allDayStoredRange$app_githubDebug", "(JLjava/lang/Long;Ljava/util/TimeZone;)Lkotlin/Pair;", "allDayLocalRange", "dtStartUtc", "dtEndUtc", "allDayLocalRange$app_githubDebug", "allDayBounds", "startMs", "endMs", "allDayBounds$app_githubDebug", "(JLjava/lang/Long;)Lkotlin/Pair;", "parseDate", "parseDate$app_githubDebug", "(Ljava/lang/String;)Ljava/lang/Long;", "pickCalendarByName", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick;", "name", "cals", "", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "pickCalendarByName$app_githubDebug", "pickCalendarById", "id", "pickCalendarById$app_githubDebug", "TAG", "DEFAULT_LIMIT", "", "HELP", "CalRef", "CalPick", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isDateOnly$app_githubDebug(String s) {
            String t;
            if (s == null || (t = StringsKt.trim(s).toString()) == null || t.length() != 10) {
                return false;
            }
            for (int i = 0; i < 10; i++) {
                char c = t.charAt(i);
                if (i == 4 || i == 7) {
                    if (c != '-') {
                        return false;
                    }
                } else if (!Character.isDigit(c)) {
                    return false;
                }
            }
            return parseDate$app_githubDebug(t) != null;
        }

        public final void putAllDay$app_githubDebug(ContentValues values, long localStart, long localEnd) {
            Intrinsics.checkNotNullParameter(values, "values");
            Pair pairAllDayStoredRange$app_githubDebug$default = allDayStoredRange$app_githubDebug$default(this, localStart, Long.valueOf(localEnd), null, 4, null);
            long s = ((Number) pairAllDayStoredRange$app_githubDebug$default.component1()).longValue();
            long e = ((Number) pairAllDayStoredRange$app_githubDebug$default.component2()).longValue();
            values.put("allDay", (Integer) 1);
            values.put("eventTimezone", "UTC");
            values.put("dtstart", Long.valueOf(s));
            values.put("dtend", Long.valueOf(e));
        }

        public static /* synthetic */ Pair allDayStoredRange$app_githubDebug$default(Companion companion, long j, Long l, TimeZone timeZone, int i, Object obj) {
            if ((i & 4) != 0) {
                timeZone = TimeZone.getDefault();
            }
            return companion.allDayStoredRange$app_githubDebug(j, l, timeZone);
        }

        private static final long allDayStoredRange$utcMidnightOfLocalDay(TimeZone $local, long ms) {
            Calendar l = Calendar.getInstance($local);
            l.setTimeInMillis(ms);
            Calendar $this$allDayStoredRange_u24utcMidnightOfLocalDay_u24lambda_u241 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            $this$allDayStoredRange_u24utcMidnightOfLocalDay_u24lambda_u241.clear();
            $this$allDayStoredRange_u24utcMidnightOfLocalDay_u24lambda_u241.set(l.get(1), l.get(2), l.get(5));
            return $this$allDayStoredRange_u24utcMidnightOfLocalDay_u24lambda_u241.getTimeInMillis();
        }

        public final Pair<Long, Long> allDayStoredRange$app_githubDebug(long localStartMs, Long localEndMs, TimeZone local) {
            Intrinsics.checkNotNullParameter(local, "local");
            long s = allDayStoredRange$utcMidnightOfLocalDay(local, localStartMs);
            long e = allDayStoredRange$utcMidnightOfLocalDay(local, localEndMs != null ? localEndMs.longValue() : localStartMs);
            if (e < s) {
                e = s;
            }
            return TuplesKt.to(Long.valueOf(s), Long.valueOf(CalendarOffloadHandler.DAY_MS + e));
        }

        public static /* synthetic */ Pair allDayLocalRange$app_githubDebug$default(Companion companion, long j, Long l, TimeZone timeZone, int i, Object obj) {
            if ((i & 4) != 0) {
                timeZone = TimeZone.getDefault();
            }
            return companion.allDayLocalRange$app_githubDebug(j, l, timeZone);
        }

        private static final long allDayLocalRange$localMidnightOfUtcDay(TimeZone $local, long ms) {
            Calendar u = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            u.setTimeInMillis(ms);
            Calendar $this$allDayLocalRange_u24localMidnightOfUtcDay_u24lambda_u243 = Calendar.getInstance($local);
            $this$allDayLocalRange_u24localMidnightOfUtcDay_u24lambda_u243.clear();
            $this$allDayLocalRange_u24localMidnightOfUtcDay_u24lambda_u243.set(u.get(1), u.get(2), u.get(5));
            return $this$allDayLocalRange_u24localMidnightOfUtcDay_u24lambda_u243.getTimeInMillis();
        }

        public final Pair<Long, Long> allDayLocalRange$app_githubDebug(long dtStartUtc, Long dtEndUtc, TimeZone local) {
            Intrinsics.checkNotNullParameter(local, "local");
            long start = allDayLocalRange$localMidnightOfUtcDay(local, dtStartUtc);
            long lastDayUtc = Math.max(dtStartUtc, (dtEndUtc != null ? dtEndUtc.longValue() : dtStartUtc + CalendarOffloadHandler.DAY_MS) - CalendarOffloadHandler.DAY_MS);
            Calendar $this$allDayLocalRange_u24lambda_u244 = Calendar.getInstance(local);
            $this$allDayLocalRange_u24lambda_u244.setTimeInMillis(allDayLocalRange$localMidnightOfUtcDay(local, lastDayUtc));
            $this$allDayLocalRange_u24lambda_u244.add(5, 1);
            long nextMidnight = $this$allDayLocalRange_u24lambda_u244.getTimeInMillis();
            return TuplesKt.to(Long.valueOf(start), Long.valueOf(nextMidnight - 1000));
        }

        private static final long allDayBounds$startOfDay(long ms) {
            Calendar $this$allDayBounds_u24startOfDay_u24lambda_u245 = Calendar.getInstance();
            $this$allDayBounds_u24startOfDay_u24lambda_u245.setTimeInMillis(ms);
            $this$allDayBounds_u24startOfDay_u24lambda_u245.set(11, 0);
            $this$allDayBounds_u24startOfDay_u24lambda_u245.set(12, 0);
            $this$allDayBounds_u24startOfDay_u24lambda_u245.set(13, 0);
            $this$allDayBounds_u24startOfDay_u24lambda_u245.set(14, 0);
            return $this$allDayBounds_u24startOfDay_u24lambda_u245.getTimeInMillis();
        }

        public final Pair<Long, Long> allDayBounds$app_githubDebug(long startMs, Long endMs) {
            long startDay = allDayBounds$startOfDay(startMs);
            long endDay = allDayBounds$startOfDay(endMs != null ? endMs.longValue() : startMs);
            if (endDay < startDay) {
                endDay = startDay;
            }
            Calendar $this$allDayBounds_u24lambda_u246 = Calendar.getInstance();
            $this$allDayBounds_u24lambda_u246.setTimeInMillis(endDay);
            $this$allDayBounds_u24lambda_u246.add(5, 1);
            long nextMidnight = $this$allDayBounds_u24lambda_u246.getTimeInMillis();
            return TuplesKt.to(Long.valueOf(startDay), Long.valueOf(nextMidnight - 1000));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final Long parseDate$app_githubDebug(String s) {
            long unitMs;
            Intrinsics.checkNotNullParameter(s, "s");
            MatchResult rel = new Regex("^([+-]?)(\\d+)([dhm])$").matchEntire(StringsKt.trim(s).toString());
            Long l = null;
            if (rel == null) {
                List<String> formats = CollectionsKt.listOf(new String[]{"yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd'T'HH:mm", "yyyy-MM-dd"});
                String trimmed = StringsKt.trim(s).toString();
                for (String f : formats) {
                    SimpleDateFormat sdf = new SimpleDateFormat(f, Locale.US);
                    sdf.setLenient(false);
                    sdf.setTimeZone(StringsKt.endsWith$default(f, "'Z'", false, 2, l) ? TimeZone.getTimeZone("UTC") : TimeZone.getDefault());
                    ParsePosition pos = new ParsePosition(0);
                    Date parsed = sdf.parse(trimmed, pos);
                    if (parsed != null && pos.getIndex() == trimmed.length()) {
                        return Long.valueOf(parsed.getTime());
                    }
                }
                return l;
            }
            long sign = Intrinsics.areEqual(rel.getGroupValues().get(1), "-") ? -1L : 1L;
            long n = Long.parseLong((String) rel.getGroupValues().get(2));
            String str = (String) rel.getGroupValues().get(3);
            switch (str) {
                case "d":
                    unitMs = CalendarOffloadHandler.DAY_MS;
                    return Long.valueOf(System.currentTimeMillis() + (sign * n * unitMs));
                case "h":
                    unitMs = 3600000;
                    return Long.valueOf(System.currentTimeMillis() + (sign * n * unitMs));
                case "m":
                    unitMs = ShellTimeoutPolicy.QUICK_TIMEOUT_MS;
                    return Long.valueOf(System.currentTimeMillis() + (sign * n * unitMs));
                default:
                    if (str.equals("d")) {
                        unitMs = CalendarOffloadHandler.DAY_MS;
                        return Long.valueOf(System.currentTimeMillis() + (sign * n * unitMs));
                    }
                    return null;
            }
        }

        /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "", "id", "", "name", "", "account", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getAccount", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class CalRef {
            public static final int $stable = 0;
            private final String account;
            private final long id;
            private final String name;

            public static /* synthetic */ CalRef copy$default(CalRef calRef, long j, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = calRef.id;
                }
                if ((i & 2) != 0) {
                    str = calRef.name;
                }
                if ((i & 4) != 0) {
                    str2 = calRef.account;
                }
                return calRef.copy(j, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccount() {
                return this.account;
            }

            public final CalRef copy(long id, String name, String account) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(account, "account");
                return new CalRef(id, name, account);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CalRef)) {
                    return false;
                }
                CalRef calRef = (CalRef) other;
                return this.id == calRef.id && Intrinsics.areEqual(this.name, calRef.name) && Intrinsics.areEqual(this.account, calRef.account);
            }

            public int hashCode() {
                return (((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.account.hashCode();
            }

            public String toString() {
                return "CalRef(id=" + this.id + ", name=" + this.name + ", account=" + this.account + ")";
            }

            public CalRef(long id, String name, String account) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(account, "account");
                this.id = id;
                this.name = name;
                this.account = account;
            }

            public final String getAccount() {
                return this.account;
            }

            public final long getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final JSONObject toJson() throws JSONException {
                JSONObject jSONObjectPut = new JSONObject().put("id", this.id).put("name", this.name).put("account", this.account);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return jSONObjectPut;
            }
        }

        /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick;", "", "<init>", "()V", "Found", "Missing", "Ambiguous", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick$Ambiguous;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick$Found;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick$Missing;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class CalPick {
            public static final int $stable = 0;

            public /* synthetic */ CalPick(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick$Found;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick;", "cal", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "<init>", "(Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;)V", "getCal", "()Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Found extends CalPick {
                public static final int $stable = 0;
                private final CalRef cal;

                public static /* synthetic */ Found copy$default(Found found, CalRef calRef, int i, Object obj) {
                    if ((i & 1) != 0) {
                        calRef = found.cal;
                    }
                    return found.copy(calRef);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final CalRef getCal() {
                    return this.cal;
                }

                public final Found copy(CalRef cal) {
                    Intrinsics.checkNotNullParameter(cal, "cal");
                    return new Found(cal);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Found) && Intrinsics.areEqual(this.cal, ((Found) other).cal);
                }

                public int hashCode() {
                    return this.cal.hashCode();
                }

                public String toString() {
                    return "Found(cal=" + this.cal + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Found(CalRef cal) {
                    super(null);
                    Intrinsics.checkNotNullParameter(cal, "cal");
                    this.cal = cal;
                }

                public final CalRef getCal() {
                    return this.cal;
                }
            }

            private CalPick() {
            }

            /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick$Missing;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Missing extends CalPick {
                public static final int $stable = 0;
                private final String message;

                public static /* synthetic */ Missing copy$default(Missing missing, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = missing.message;
                    }
                    return missing.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final Missing copy(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    return new Missing(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Missing) && Intrinsics.areEqual(this.message, ((Missing) other).message);
                }

                public int hashCode() {
                    return this.message.hashCode();
                }

                public String toString() {
                    return "Missing(message=" + this.message + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Missing(String message) {
                    super(null);
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.message = message;
                }

                public final String getMessage() {
                    return this.message;
                }
            }

            /* JADX INFO: compiled from: CalendarOffloadHandler.kt */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick$Ambiguous;", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalPick;", "message", "", "matches", "", "Lcom/openminis/app/sandbox/offload/CalendarOffloadHandler$Companion$CalRef;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getMessage", "()Ljava/lang/String;", "getMatches", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Ambiguous extends CalPick {
                public static final int $stable = 8;
                private final List<CalRef> matches;
                private final String message;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Ambiguous copy$default(Ambiguous ambiguous, String str, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = ambiguous.message;
                    }
                    if ((i & 2) != 0) {
                        list = ambiguous.matches;
                    }
                    return ambiguous.copy(str, list);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final List<CalRef> component2() {
                    return this.matches;
                }

                public final Ambiguous copy(String message, List<CalRef> matches) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(matches, "matches");
                    return new Ambiguous(message, matches);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Ambiguous)) {
                        return false;
                    }
                    Ambiguous ambiguous = (Ambiguous) other;
                    return Intrinsics.areEqual(this.message, ambiguous.message) && Intrinsics.areEqual(this.matches, ambiguous.matches);
                }

                public int hashCode() {
                    return (this.message.hashCode() * 31) + this.matches.hashCode();
                }

                public String toString() {
                    return "Ambiguous(message=" + this.message + ", matches=" + this.matches + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Ambiguous(String message, List<CalRef> list) {
                    super(null);
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(list, "matches");
                    this.message = message;
                    this.matches = list;
                }

                public final List<CalRef> getMatches() {
                    return this.matches;
                }

                public final String getMessage() {
                    return this.message;
                }
            }
        }

        public final CalPick pickCalendarByName$app_githubDebug(String name, List<CalRef> cals) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(cals, "cals");
            String want = StringsKt.trim(name).toString();
            List<CalRef> $this$filter$iv = cals;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                CalRef it = (CalRef) element$iv$iv;
                if (StringsKt.equals(StringsKt.trim(it.getName()).toString(), want, true)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List matches = (List) destination$iv$iv;
            if (matches.size() == 1) {
                return new CalPick.Found((CalRef) CollectionsKt.single(matches));
            }
            if (matches.isEmpty()) {
                return new CalPick.Missing("no writable calendar is named '" + name + "' (exact match, case-insensitive). Pass one of the candidate names, or --calendar-id <id>.");
            }
            return new CalPick.Ambiguous(matches.size() + " writable calendars are named '" + name + "'. Pass --calendar-id <id> with one of the candidates.", matches);
        }

        public final CalPick pickCalendarById$app_githubDebug(long id, List<CalRef> cals) {
            Object element$iv;
            Intrinsics.checkNotNullParameter(cals, "cals");
            List<CalRef> $this$firstOrNull$iv = cals;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!(((CalRef) element$iv).getId() == id));
            CalRef it2 = (CalRef) element$iv;
            return it2 != null ? new CalPick.Found(it2) : new CalPick.Missing("no writable calendar has id " + id + ". Pass one of the candidate ids, or --calendar <name>.");
        }
    }
}

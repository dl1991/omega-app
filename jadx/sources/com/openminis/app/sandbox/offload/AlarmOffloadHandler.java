package com.openminis.app.sandbox.offload;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.RepeatMode;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.ui.chat.ToolDurationWire;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AlarmOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J*\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\u001e\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!H\u0002J(\u0010\"\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J \u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/sandbox/offload/AlarmOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "handleSet", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "scheduleViaSystemClock", "", "label", "hour", "", "minute", "mode", "Lcom/openminis/app/offload/RepeatMode;", "handleTimer", "startSystemTimer", "durationSec", "handleOpen", "parseHHMM", "Lkotlin/Pair;", "s", "parseTimeArg", "parseDuration", "(Ljava/lang/String;)Ljava/lang/Integer;", "formatIso", "date", "Ljava/util/Date;", "buildSetEnvelope", "Lorg/json/JSONObject;", "buildTimerEnvelope", "emitEnvelope", "action", "data", "wrap", "text", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlarmOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "android-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n";
    private static final String TAG = "AlarmOffload";
    private static final String VIEW_URL = "minis://views/alarm";
    private final Context context;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AlarmOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RepeatMode.values().length];
            try {
                iArr[RepeatMode.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RepeatMode.WEEKDAYS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RepeatMode.ONCE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AlarmOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (args.hasFlag("h", "help") || args.getPositional().isEmpty()) {
            return new NativeOffloadResult(args.getPositional().isEmpty() ? 2 : 0, HELP);
        }
        try {
            String sub = args.getPositional().get(0);
            switch (sub.hashCode()) {
                case -1367724422:
                    if (!sub.equals("cancel")) {
                        return new NativeOffloadResult(2, "android-alarm: unknown subcommand '" + sub + "'\nandroid-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n");
                    }
                    return handleOpen(args);
                case -697920873:
                    if (!sub.equals("schedule")) {
                        return new NativeOffloadResult(2, "android-alarm: unknown subcommand '" + sub + "'\nandroid-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n");
                    }
                    return handleSet(args);
                case 113762:
                    if (!sub.equals("set")) {
                        return new NativeOffloadResult(2, "android-alarm: unknown subcommand '" + sub + "'\nandroid-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n");
                    }
                    return handleSet(args);
                case 3322014:
                    if (!sub.equals("list")) {
                        return new NativeOffloadResult(2, "android-alarm: unknown subcommand '" + sub + "'\nandroid-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n");
                    }
                    return handleOpen(args);
                case 3417674:
                    if (!sub.equals(AbstractCircuitBreaker.PROPERTY_NAME)) {
                        return new NativeOffloadResult(2, "android-alarm: unknown subcommand '" + sub + "'\nandroid-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n");
                    }
                    return handleOpen(args);
                case 110364485:
                    if (sub.equals("timer")) {
                        return handleTimer(args);
                    }
                    return new NativeOffloadResult(2, "android-alarm: unknown subcommand '" + sub + "'\nandroid-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n");
                default:
                    return new NativeOffloadResult(2, "android-alarm: unknown subcommand '" + sub + "'\nandroid-alarm — schedule alarms and timers (mirrors apple-alarm)\n\nUsage:\n  android-alarm set --time <HH:MM|ISO> [--label L] [--repeat ONCE|DAILY|WEEKDAYS]\n  android-alarm timer --duration <seconds|5m|1h> [--label L]\n  android-alarm open\n\nT266+T268: alarms and timers are written into the user's Android\nsystem Clock app (single source of truth). The agent cannot\nenumerate or selectively cancel alarms because the system Clock\ndoes not expose a query API — instruct the user to view/edit/cancel\nin the Clock app's Alarms or Timers tab. `android-alarm open`\nlaunches Clock to that screen; `list` and `cancel` remain as aliases\nthat do the same thing.\n\nLegacy aliases:\n  android-alarm schedule <HH:MM> [--label L] [--repeat ...]\n  android-alarm timer <seconds> [--label L]\n  android-alarm list             (alias of open)\n  android-alarm cancel ...       (alias of open)\n\nExamples:\n  android-alarm set --time 07:30 --label \"Wake up\" --repeat DAILY\n  android-alarm set --time 2026-02-25T14:00\n  android-alarm timer --duration 5m --label \"Tea\"\n  android-alarm open\n\nset/timer return JSON with `view_url: minis://views/alarm` and\n`system_alarm: \"ok\"` on success.\n");
            }
        } catch (SecurityException e) {
            AppLogger.INSTANCE.warning(TAG, "SecurityException: " + e.getMessage());
            String body = new JSONObject().put("error", "exact_alarm_denied").put("message", "Exact alarms are blocked. On Android 14+ the user must grant 'Alarms & reminders' in Settings; on Xiaomi/Huawei/Oppo/OnePlus/Vivo, also enable autostart and disable battery optimization for Minis. Underlying: " + e.getMessage()).toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        } catch (Throwable e2) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e2.getMessage());
            JSONObject jSONObjectPut = new JSONObject().put("error", "alarm_failed");
            String message = e2.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String body2 = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    private final NativeOffloadResult handleSet(OffloadArgs args) throws JSONException {
        String repeat;
        Object objM13175constructorimpl;
        String timeStr = args.get("time");
        if (timeStr == null && (timeStr = (String) CollectionsKt.getOrNull(args.getPositional(), 1)) == null) {
            return new NativeOffloadResult(2, "android-alarm set: --time <HH:MM|ISO> is required\n");
        }
        Pair<Integer, Integer> timeArg = parseTimeArg(timeStr);
        if (timeArg != null) {
            int hour = timeArg.component1().intValue();
            int minute = timeArg.component2().intValue();
            String label = args.get("label");
            if (label == null) {
                label = "Alarm";
            }
            String str = args.get("repeat");
            if (str != null) {
                repeat = str.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(repeat, "toUpperCase(...)");
                if (repeat == null) {
                    repeat = "ONCE";
                }
            } else {
                repeat = "ONCE";
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                AlarmOffloadHandler alarmOffloadHandler = this;
                objM13175constructorimpl = Result.m13175constructorimpl(RepeatMode.valueOf(repeat));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            RepeatMode mode = (RepeatMode) objM13175constructorimpl;
            if (mode == null) {
                return new NativeOffloadResult(2, "android-alarm: invalid --repeat '" + repeat + "' (use ONCE, DAILY, WEEKDAYS)\n");
            }
            String systemErr = scheduleViaSystemClock(label, hour, minute, mode);
            if (systemErr != null) {
                String body = new JSONObject().put("error", "system_clock_unavailable").put("message", systemErr).put("hint", "Re-enable or install a Clock app (e.g. Google Clock) and grant the SET_ALARM permission.").toString();
                Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
                AppLogger.INSTANCE.warning(TAG, "set: system Clock dispatch failed — " + systemErr);
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
            }
            JSONObject data = buildSetEnvelope(label, hour, minute, mode).put("system_alarm", "ok");
            AppLogger.INSTANCE.info(TAG, "set: time=" + hour + ":" + minute + " repeat=" + mode + " label='" + label + "' → system Clock");
            Intrinsics.checkNotNull(data);
            return emitEnvelope("set", data, args);
        }
        return new NativeOffloadResult(2, "android-alarm: invalid time '" + timeStr + "' (expected HH:MM or ISO 8601)\n");
    }

    private final String scheduleViaSystemClock(String label, int hour, int minute, RepeatMode mode) {
        Intent $this$scheduleViaSystemClock_u24lambda_u241 = new Intent("android.intent.action.SET_ALARM");
        $this$scheduleViaSystemClock_u24lambda_u241.putExtra("android.intent.extra.alarm.HOUR", hour);
        $this$scheduleViaSystemClock_u24lambda_u241.putExtra("android.intent.extra.alarm.MINUTES", minute);
        $this$scheduleViaSystemClock_u24lambda_u241.putExtra("android.intent.extra.alarm.MESSAGE", label);
        $this$scheduleViaSystemClock_u24lambda_u241.putExtra("android.intent.extra.alarm.SKIP_UI", true);
        switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
            case 1:
                Intrinsics.checkNotNullExpressionValue($this$scheduleViaSystemClock_u24lambda_u241.putExtra("android.intent.extra.alarm.DAYS", CollectionsKt.arrayListOf(1, 2, 3, 4, 5, 6, 7)), "putExtra(...)");
                break;
            case 2:
                Intrinsics.checkNotNullExpressionValue($this$scheduleViaSystemClock_u24lambda_u241.putExtra("android.intent.extra.alarm.DAYS", CollectionsKt.arrayListOf(2, 3, 4, 5, 6)), "putExtra(...)");
                break;
            case 3:
                Unit unit = Unit.INSTANCE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        $this$scheduleViaSystemClock_u24lambda_u241.addFlags(268435456);
        try {
            this.context.startActivity($this$scheduleViaSystemClock_u24lambda_u241);
            return null;
        } catch (ActivityNotFoundException e) {
            return "No system Clock app handles ACTION_SET_ALARM. Install or re-enable a Clock app.";
        } catch (SecurityException e2) {
            return "System Clock refused the alarm — SET_ALARM permission missing or revoked: " + e2.getMessage();
        } catch (Throwable e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = e3.getClass().getSimpleName();
            }
            return "System Clock dispatch failed: " + message;
        }
    }

    private final NativeOffloadResult handleTimer(OffloadArgs args) throws JSONException {
        String durationStr = args.get(ToolDurationWire.KEY);
        if (durationStr == null && (durationStr = (String) CollectionsKt.getOrNull(args.getPositional(), 1)) == null) {
            return new NativeOffloadResult(2, "android-alarm timer: --duration <seconds|5m|1h> is required\n");
        }
        Integer duration = parseDuration(durationStr);
        if (duration == null) {
            return new NativeOffloadResult(2, "android-alarm: invalid duration '" + durationStr + "' (use seconds or shorthand 30s, 5m, 1h, 2d)\n");
        }
        int secs = duration.intValue();
        if (secs <= 0) {
            return new NativeOffloadResult(2, "android-alarm: duration must be positive\n");
        }
        String label = args.get("label");
        if (label == null) {
            label = "Timer";
        }
        String systemErr = startSystemTimer(label, secs);
        if (systemErr != null) {
            String body = new JSONObject().put("error", "system_clock_unavailable").put("message", systemErr).put("hint", "Re-enable or install a Clock app (e.g. Google Clock) and grant the SET_ALARM permission.").toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            AppLogger.INSTANCE.warning(TAG, "timer: system Clock dispatch failed — " + systemErr);
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        }
        JSONObject data = buildTimerEnvelope(label, secs).put("system_alarm", "ok");
        AppLogger.INSTANCE.info(TAG, "timer: duration=" + secs + "s label='" + label + "' → system Clock");
        Intrinsics.checkNotNull(data);
        return emitEnvelope("timer", data, args);
    }

    private final String startSystemTimer(String label, int durationSec) {
        Intent intent = new Intent("android.intent.action.SET_TIMER");
        intent.putExtra("android.intent.extra.alarm.LENGTH", durationSec);
        intent.putExtra("android.intent.extra.alarm.MESSAGE", label);
        intent.putExtra("android.intent.extra.alarm.SKIP_UI", true);
        intent.addFlags(268435456);
        try {
            this.context.startActivity(intent);
            return null;
        } catch (ActivityNotFoundException e) {
            return "No system Clock app handles ACTION_SET_TIMER. Install or re-enable a Clock app.";
        } catch (SecurityException e2) {
            return "System Clock refused the timer — SET_ALARM permission missing or revoked: " + e2.getMessage();
        } catch (Throwable e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = e3.getClass().getSimpleName();
            }
            return "System Clock dispatch failed: " + message;
        }
    }

    private final NativeOffloadResult handleOpen(OffloadArgs args) throws JSONException {
        Intent intent = new Intent("android.intent.action.SHOW_ALARMS").addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        try {
            this.context.startActivity(intent);
            AppLogger.INSTANCE.info(TAG, "open: launched system Clock SHOW_ALARMS");
            JSONObject data = new JSONObject().put("opened", true).put("hint", "System Clock launched. Tell the user to view, edit, or cancel alarms in the Clock app's Alarms tab (or Timers tab for timers). Omega cannot enumerate or cancel alarms programmatically — Android's Clock API is fire-and-forget.");
            Intrinsics.checkNotNull(data);
            return emitEnvelope(AbstractCircuitBreaker.PROPERTY_NAME, data, args);
        } catch (ActivityNotFoundException e) {
            String body = new JSONObject().put("error", "no_clock_app").put("message", "No Clock app handles ACTION_SHOW_ALARMS. Install or re-enable a Clock app to manage alarms.").toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        } catch (Throwable e2) {
            JSONObject jSONObjectPut = new JSONObject().put("error", "open_failed");
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            String body2 = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
        }
    }

    private final Pair<Integer, Integer> parseHHMM(String s) {
        Integer intOrNull;
        List parts = StringsKt.split$default((CharSequence) s, new String[]{":"}, false, 0, 6, (Object) null);
        if (parts.size() != 2 || (intOrNull = StringsKt.toIntOrNull((String) parts.get(0))) == null) {
            return null;
        }
        int h = intOrNull.intValue();
        Integer intOrNull2 = StringsKt.toIntOrNull((String) parts.get(1));
        if (intOrNull2 == null) {
            return null;
        }
        int m = intOrNull2.intValue();
        if (h >= 0 && h < 24) {
            if (m >= 0 && m < 60) {
                return TuplesKt.to(Integer.valueOf(h), Integer.valueOf(m));
            }
        }
        return null;
    }

    private final Pair<Integer, Integer> parseTimeArg(String s) {
        Object objM13175constructorimpl;
        Date date;
        Pair<Integer, Integer> hhmm = parseHHMM(s);
        if (hhmm != null) {
            return hhmm;
        }
        List patterns = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd'T'HH:mm"});
        Iterator it = patterns.iterator();
        do {
            if (!it.hasNext()) {
                return null;
            }
            String pat = (String) it.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                AlarmOffloadHandler alarmOffloadHandler = this;
                SimpleDateFormat sdf = new SimpleDateFormat(pat, Locale.US);
                if (StringsKt.endsWith$default(pat, "'Z'", false, 2, (Object) null)) {
                    sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
                }
                objM13175constructorimpl = Result.m13175constructorimpl(sdf.parse(s));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            date = (Date) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        } while (date == null);
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return TuplesKt.to(Integer.valueOf(cal.get(11)), Integer.valueOf(cal.get(12)));
    }

    private final Integer parseDuration(String s) {
        String trimmed = StringsKt.trim((CharSequence) s).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(trimmed, "toLowerCase(...)");
        if (trimmed.length() == 0) {
            return null;
        }
        Integer intOrNull = StringsKt.toIntOrNull(trimmed);
        if (intOrNull != null) {
            int it = intOrNull.intValue();
            return Integer.valueOf(it);
        }
        int it2 = trimmed.length();
        if (it2 < 2) {
            return null;
        }
        char unit = StringsKt.last(trimmed);
        Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.dropLast(trimmed, 1));
        if (intOrNull2 == null) {
            return null;
        }
        int num = intOrNull2.intValue();
        switch (unit) {
            case 'd':
                return Integer.valueOf(86400 * num);
            case LocationRequestCompat.QUALITY_LOW_POWER /* 104 */:
                return Integer.valueOf(num * 3600);
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                return Integer.valueOf(num * 60);
            case 's':
                return Integer.valueOf(num);
            default:
                return null;
        }
    }

    private final String formatIso(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        String str = sdf.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final JSONObject buildSetEnvelope(String label, int hour, int minute, RepeatMode mode) throws JSONException {
        Calendar cal = Calendar.getInstance();
        cal.set(11, hour);
        cal.set(12, minute);
        cal.set(13, 0);
        cal.set(14, 0);
        if (cal.before(Calendar.getInstance())) {
            cal.add(6, 1);
        }
        JSONObject $this$buildSetEnvelope_u24lambda_u248 = new JSONObject();
        $this$buildSetEnvelope_u24lambda_u248.put("label", label);
        Date time = cal.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        $this$buildSetEnvelope_u24lambda_u248.put("time", formatIso(time));
        $this$buildSetEnvelope_u24lambda_u248.put("hour", hour);
        $this$buildSetEnvelope_u24lambda_u248.put("minute", minute);
        $this$buildSetEnvelope_u24lambda_u248.put("repeat", mode.name());
        $this$buildSetEnvelope_u24lambda_u248.put("view_url", VIEW_URL);
        $this$buildSetEnvelope_u24lambda_u248.put("hint", "Alarm saved to the system Clock app. Open the Clock app, or minis://views/alarm inside Omega, to view or cancel.");
        return $this$buildSetEnvelope_u24lambda_u248;
    }

    private final JSONObject buildTimerEnvelope(String label, int durationSec) throws JSONException {
        Date firesAt = new Date(System.currentTimeMillis() + (((long) durationSec) * 1000));
        JSONObject $this$buildTimerEnvelope_u24lambda_u249 = new JSONObject();
        $this$buildTimerEnvelope_u24lambda_u249.put("label", label);
        $this$buildTimerEnvelope_u24lambda_u249.put("duration_seconds", durationSec);
        $this$buildTimerEnvelope_u24lambda_u249.put("fires_at", formatIso(firesAt));
        $this$buildTimerEnvelope_u24lambda_u249.put("view_url", VIEW_URL);
        $this$buildTimerEnvelope_u24lambda_u249.put("hint", "Timer started in the system Clock app. Open the Clock app's Timer tab, or minis://views/alarm inside Omega, to view or stop.");
        return $this$buildTimerEnvelope_u24lambda_u249;
    }

    private final NativeOffloadResult emitEnvelope(String action, JSONObject data, OffloadArgs args) throws JSONException {
        boolean needsHint = OsCompat.INSTANCE.isXiaomi() || OsCompat.INSTANCE.isHuawei() || StringsKt.equals(Build.MANUFACTURER, "OPPO", true) || StringsKt.equals(Build.MANUFACTURER, "OnePlus", true) || StringsKt.equals(Build.MANUFACTURER, "Vivo", true);
        if (needsHint && (Intrinsics.areEqual(action, "set") || Intrinsics.areEqual(action, "timer"))) {
            data.put("oem_hint", OsCompat.INSTANCE.oemLabel() + " aggressively kills background alarms. Please enable Autostart and disable battery optimization for Omega in system settings to keep this alarm reliable.");
        }
        JSONObject envelope = new JSONObject().put("ok", true).put("tool", "android-alarm").put("action", action).put("data", data);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = envelope.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final NativeOffloadResult wrap(String text, OffloadArgs args) {
        return new NativeOffloadResult(StringsKt.startsWith$default(text, "Error", false, 2, (Object) null) ? 1 : 0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(text, '\n'), args) + StringUtils.LF);
    }
}

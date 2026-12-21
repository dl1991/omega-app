package com.omegabot.core;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.drawable.Icon;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.R;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.ui.chat.SessionEnteringDots;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.ModelSearch;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProactiveEngine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010%\u001a\n '*\u0004\u0018\u00010&0&2\u0006\u0010(\u001a\u00020)H\u0002¢\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020,2\u0006\u0010(\u001a\u00020)J\u0016\u0010-\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010/\u001a\u00020,J\u0016\u00104\u001a\u00020,2\u0006\u0010(\u001a\u00020)2\u0006\u00105\u001a\u00020\u0005J\u001e\u00106\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u00105\u001a\u00020\u00052\u0006\u0010/\u001a\u00020,J\u000e\u00107\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)J\u0016\u00108\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u00109\u001a\u00020\u0011J\u000e\u0010:\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)J\u000e\u0010;\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)J\u001e\u0010<\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0011J\u0010\u0010?\u001a\u00020,2\u0006\u0010(\u001a\u00020)H\u0002J\u000e\u0010@\u001a\u00020.2\u0006\u0010(\u001a\u00020)J\u0016\u0010A\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010=\u001a\u00020\fJ\u0016\u0010E\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010F\u001a\u00020GJ\u000e\u0010H\u001a\u00020.2\u0006\u0010(\u001a\u00020)J\u0010\u0010I\u001a\u00020.2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010J\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J\u0012\u0010K\u001a\u0004\u0018\u00010\u00052\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010L\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010M\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010N\u001a\u00020O2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010P\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010Q\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J \u0010R\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010S\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010TJ\u0010\u0010U\u001a\u00020,2\u0006\u0010(\u001a\u00020)H\u0002J \u0010V\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00192\u0006\u0010W\u001a\u00020,H\u0002J \u0010X\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00192\u0006\u0010W\u001a\u00020,H\u0002J\"\u0010Y\u001a\u0004\u0018\u00010Z2\u0006\u0010(\u001a\u00020)2\u0006\u0010[\u001a\u00020\u00052\b\b\u0002\u0010\\\u001a\u00020\u0011J\u0016\u0010]\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010[\u001a\u00020\u0005J-\u0010^\u001a\b\u0012\u0004\u0012\u00020.0_2\u0006\u0010(\u001a\u00020)2\u0006\u0010`\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u0005H\u0002¢\u0006\u0004\bb\u0010cJ \u0010d\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010[\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\u0005H\u0002J\u0018\u0010f\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010=\u001a\u00020\u0019H\u0002J \u0010g\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010h\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u0005H\u0002J\u0010\u0010i\u001a\u00020.2\u0006\u0010(\u001a\u00020)H\u0002J\u0018\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0002J(\u0010l\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00192\u0006\u0010W\u001a\u00020,2\u0006\u0010m\u001a\u00020,H\u0002J\u000e\u0010n\u001a\u00020.2\u0006\u0010(\u001a\u00020)J\u0006\u0010o\u001a\u00020.J\u0016\u0010p\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010S\u001a\u00020\u0005J\u000e\u0010q\u001a\u00020.2\u0006\u0010(\u001a\u00020)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00180\u001b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR#\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005010\u0018¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006r"}, d2 = {"Lcom/omegabot/core/ProactiveEngine;", "", "<init>", "()V", "CH", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "events", "Lkotlin/collections/ArrayDeque;", "Lcom/omegabot/core/Signal;", "lastDecideAt", "", "lastForeground", "lastBattery", "", "lastNet", "loopJob", "Lkotlinx/coroutines/Job;", "immediateJob", "_suggestions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/omegabot/core/Suggestion;", "suggestions", "Lkotlinx/coroutines/flow/StateFlow;", "getSuggestions", "()Lkotlinx/coroutines/flow/StateFlow;", "_log", "Lcom/omegabot/core/ProactiveLogEntry;", "log", "getLog", "_status", NotificationCompat.CATEGORY_STATUS, "getStatus", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "enabled", "", "setEnabled", "", "on", "SIGNALS", "Lkotlin/Pair;", "getSIGNALS", "()Ljava/util/List;", "signalOn", "k", "setSignal", "intervalMin", "setInterval", "m", "quietStart", "quietEnd", "setQuiet", "s", "e", "inQuiet", "init", "post", "highRx", "Lkotlin/text/Regex;", "payRx", "onNotification", "sbn", "Landroid/service/notification/StatusBarNotification;", "onAppForeground", "sample", "netKind", "foregroundApp", "calendarContext", "tasksContext", "memDir", "Ljava/io/File;", "memoryContext", "systemPrompt", "decide", HelperHandoff.KEY_REASON, "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldTimeTick", "act", "quiet", "suggest", "accept", "Lcom/omegabot/core/SuggestAction;", "id", "actionIndex", "dismiss", "writeOutcome", "Lkotlin/Result;", "what", "text", "writeOutcome-0E7RQCE", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "setStatus", "st", "addSuggestion", "addLog", "kind", "persist", "decodeSugs", "decodeLog", "notify", "acting", "runLoop", "stopLoop", "pause", "resume", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactiveEngine {
    private static final String CH = "omega_proactive";
    private static Job immediateJob;
    private static long lastDecideAt;
    private static String lastForeground;
    private static String lastNet;
    private static Job loopJob;
    public static final ProactiveEngine INSTANCE = new ProactiveEngine();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    private static final ArrayDeque<Signal> events = new ArrayDeque<>();
    private static int lastBattery = -1;
    private static final MutableStateFlow<List<Suggestion>> _suggestions = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<Suggestion>> suggestions = FlowKt.asStateFlow(_suggestions);
    private static final MutableStateFlow<List<ProactiveLogEntry>> _log = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<ProactiveLogEntry>> log = FlowKt.asStateFlow(_log);
    private static final MutableStateFlow<String> _status = StateFlowKt.MutableStateFlow("待机");
    private static final StateFlow<String> status = FlowKt.asStateFlow(_status);
    private static final List<Pair<String, String>> SIGNALS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("notification", "通知"), TuplesKt.to(KnowledgeIndex.APP, "前台应用"), TuplesKt.to("time", "时间与日程"), TuplesKt.to("device", "电量与网络"), TuplesKt.to("clipboard", "剪贴板"), TuplesKt.to("calendar", "日历"), TuplesKt.to("tasks", "定时任务与记忆")});
    private static final Regex highRx = new Regex("验证码|校验码|动态码|code|付款|支付|扣款|转账|到账|账单|还款|快递|取件|航班|值机|登机|会议|面试", RegexOption.IGNORE_CASE);
    private static final Regex payRx = new Regex("付款|支付|扣款|转账|账单|还款|pay", RegexOption.IGNORE_CASE);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.omegabot.core.ProactiveEngine$decide$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.ProactiveEngine", f = "ProactiveEngine.kt", i = {0, 0, 0, 1, 1, 1}, l = {445, 247}, m = "decide", n = {"ctx", HelperHandoff.KEY_REASON, "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", KnowledgeIndex.APP, "quiet"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "Z$0"})
    static final class C13651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C13651(Continuation<? super C13651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProactiveEngine.this.decide(null, null, this);
        }
    }

    private ProactiveEngine() {
    }

    public final StateFlow<List<Suggestion>> getSuggestions() {
        return suggestions;
    }

    public final StateFlow<List<ProactiveLogEntry>> getLog() {
        return log;
    }

    public final StateFlow<String> getStatus() {
        return status;
    }

    private final SharedPreferences p(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("omega_proactive", 0);
    }

    public final boolean enabled(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getBoolean("enabled", true);
    }

    public final void setEnabled(Context ctx, boolean on) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        p(ctx).edit().putBoolean("enabled", on).apply();
        OmegaProactiveService.Companion companion = OmegaProactiveService.INSTANCE;
        if (on) {
            companion.m9035startIoAF18A(ctx);
        } else {
            companion.m9036stopIoAF18A(ctx);
        }
    }

    public final List<Pair<String, String>> getSIGNALS() {
        return SIGNALS;
    }

    public final boolean signalOn(Context ctx, String k) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(k, "k");
        return p(ctx).getBoolean("sig_" + k, true);
    }

    public final void setSignal(Context ctx, String k, boolean on) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(k, "k");
        p(ctx).edit().putBoolean("sig_" + k, on).apply();
    }

    public final int intervalMin(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getInt("interval", 10);
    }

    public final void setInterval(Context ctx, int m) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        p(ctx).edit().putInt("interval", RangesKt.coerceIn(m, 5, 60)).apply();
    }

    public final int quietStart(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getInt("quiet_s", 23);
    }

    public final int quietEnd(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getInt("quiet_e", 7);
    }

    public final void setQuiet(Context ctx, int s, int e) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        p(ctx).edit().putInt("quiet_s", s).putInt("quiet_e", e).apply();
    }

    private final boolean inQuiet(Context ctx) {
        int h = Calendar.getInstance().get(11);
        int s = quietStart(ctx);
        int e = quietEnd(ctx);
        if (s == e) {
            return false;
        }
        if (s < e) {
            if (s > h || h >= e) {
                return false;
            }
        } else if (h < s && h >= e) {
            return false;
        }
        return true;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (_suggestions.getValue().isEmpty()) {
            _suggestions.setValue(decodeSugs(p(ctx).getString("sugs", null)));
        }
        if (_log.getValue().isEmpty()) {
            _log.setValue(decodeLog(p(ctx).getString("log", null)));
        }
    }

    public final void post(Context ctx, Signal s) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        Context app = ctx.getApplicationContext();
        Intrinsics.checkNotNull(app);
        if (!enabled(app) || OmegaControl.INSTANCE.getStopped().getValue().booleanValue()) {
            return;
        }
        synchronized (events) {
            events.addLast(s);
            while (events.size() > 60) {
                events.removeFirst();
            }
            Unit unit = Unit.INSTANCE;
        }
        if (s.getHigh()) {
            Job job = immediateJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            immediateJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C13662(app, s, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.ProactiveEngine$post$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.ProactiveEngine$post$2", f = "ProactiveEngine.kt", i = {}, l = {121, 121}, m = "invokeSuspend", n = {}, s = {})
    static final class C13662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ Signal $s;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13662(Context context, Signal signal, Continuation<? super C13662> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$s = signal;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13662(this.$app, this.$s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0057 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            ProactiveEngine proactiveEngine;
            Context context;
            String kind;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(2500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    proactiveEngine = ProactiveEngine.INSTANCE;
                    context = this.$app;
                    Intrinsics.checkNotNull(context);
                    kind = this.$s.getKind();
                    this.label = 2;
                    if (proactiveEngine.decide(context, "高优先：" + kind, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    proactiveEngine = ProactiveEngine.INSTANCE;
                    context = this.$app;
                    Intrinsics.checkNotNull(context);
                    kind = this.$s.getKind();
                    this.label = 2;
                    if (proactiveEngine.decide(context, "高优先：" + kind, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void onNotification(Context ctx, StatusBarNotification sbn) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Context app = ctx.getApplicationContext();
        Intrinsics.checkNotNull(app);
        if (!signalOn(app, "notification") || Intrinsics.areEqual(sbn.getPackageName(), app.getPackageName()) || sbn.isOngoing()) {
            return;
        }
        Bundle ex = sbn.getNotification().extras;
        CharSequence charSequence = ex.getCharSequence(NotificationCompat.EXTRA_TITLE);
        String string = charSequence != null ? charSequence.toString() : null;
        if (string == null) {
            string = "";
        }
        String title = string;
        CharSequence charSequence2 = ex.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
        if (charSequence2 == null) {
            charSequence2 = ex.getCharSequence(NotificationCompat.EXTRA_TEXT);
        }
        String string2 = charSequence2 != null ? charSequence2.toString() : null;
        String text = string2 != null ? string2 : "";
        if (StringsKt.isBlank(title) && StringsKt.isBlank(text)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine proactiveEngine = this;
            objM13175constructorimpl = Result.m13175constructorimpl(app.getPackageManager().getApplicationLabel(app.getPackageManager().getApplicationInfo(sbn.getPackageName(), 0)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String packageName = sbn.getPackageName();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = packageName;
        }
        String label = (String) objM13175constructorimpl;
        String body = label + "｜" + title + "：" + StringsKt.take(text, 160);
        post(app, new Signal("通知", body, highRx.containsMatchIn(title + StringUtils.SPACE + text), 0L, 8, null));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    public final void onAppForeground(Context ctx) {
        String clip;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        String string;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        Intrinsics.checkNotNull(app);
        if (signalOn(app, "clipboard")) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ProactiveEngine $this$onAppForeground_u24lambda_u243 = this;
                ClipboardManager cm = (ClipboardManager) app.getSystemService(ClipboardManager.class);
                ClipData it = cm.getPrimaryClip();
                boolean z = true;
                if (it == null) {
                    clip = null;
                } else {
                    if (!(it.getItemCount() > 0)) {
                        it = null;
                    }
                    if (it == null || (itemAt = it.getItemAt(0)) == null || (charSequenceCoerceToText = itemAt.coerceToText(app)) == null || (string = charSequenceCoerceToText.toString()) == null) {
                        clip = null;
                    } else {
                        clip = StringsKt.trim((CharSequence) string).toString();
                    }
                }
                if (clip == null) {
                    clip = "";
                }
                int length = clip.length();
                if (4 > length || length >= 2001) {
                    z = false;
                }
                if (z && !Intrinsics.areEqual(clip, $this$onAppForeground_u24lambda_u243.p(app).getString("last_clip", null))) {
                    $this$onAppForeground_u24lambda_u243.p(app).edit().putString("last_clip", clip).apply();
                    $this$onAppForeground_u24lambda_u243.post(app, new Signal("剪贴板", StringsKt.take(clip, 300), false, 0L, 12, null));
                }
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sample(Context ctx) {
        String pkg;
        Object objM13175constructorimpl;
        if (signalOn(ctx, KnowledgeIndex.APP) && (pkg = foregroundApp(ctx)) != null && !Intrinsics.areEqual(pkg, lastForeground) && !Intrinsics.areEqual(pkg, ctx.getPackageName())) {
            lastForeground = pkg;
            ProactiveEngine proactiveEngine = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ctx.getPackageManager().getApplicationLabel(ctx.getPackageManager().getApplicationInfo(pkg, 0)).toString());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = pkg;
            }
            String label = (String) objM13175constructorimpl;
            INSTANCE.post(ctx, new Signal("前台应用", "用户打开了 " + label, false, 0L, 12, null));
        }
        if (signalOn(ctx, "device")) {
            Intent bi = ctx.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int lvl = bi != null ? (bi.getIntExtra("level", -1) * 100) / RangesKt.coerceAtLeast(bi.getIntExtra("scale", 100), 1) : -1;
            boolean charging = (bi != null ? bi.getIntExtra("plugged", 0) : 0) != 0;
            if (lvl >= 0 && lastBattery >= 0 && (((lvl <= 20 && lastBattery > 20) || (lvl <= 10 && lastBattery > 10)) && !charging)) {
                post(ctx, new Signal("电量", "电量 " + lvl + "%，未充电", lvl <= 10, 0L, 8, null));
            }
            lastBattery = lvl;
            String net = netKind(ctx);
            if (lastNet != null && !Intrinsics.areEqual(net, lastNet)) {
                post(ctx, new Signal("网络", "网络从 " + lastNet + " 变为 " + net, false, 0L, 12, null));
            }
            lastNet = net;
        }
    }

    private final String netKind(Context ctx) {
        Object objM13175constructorimpl;
        String str;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine proactiveEngine = this;
            ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(ConnectivityManager.class);
            NetworkCapabilities c = cm.getNetworkCapabilities(cm.getActiveNetwork());
            if (c == null) {
                return "离线";
            }
            if (c.hasTransport(1)) {
                str = "Wi-Fi";
            } else {
                str = c.hasTransport(0) ? "蜂窝" : "其他";
            }
            objM13175constructorimpl = Result.m13175constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "未知";
        }
        return (String) objM13175constructorimpl;
    }

    private final String foregroundApp(Context ctx) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine proactiveEngine = this;
            UsageStatsManager usm = (UsageStatsManager) ctx.getSystemService(UsageStatsManager.class);
            long now = System.currentTimeMillis();
            UsageEvents ev = usm.queryEvents(now - ((long) 90000), now);
            String last = null;
            UsageEvents.Event e = new UsageEvents.Event();
            while (ev.hasNextEvent()) {
                ev.getNextEvent(e);
                if (e.getEventType() == 1) {
                    last = e.getPackageName();
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(last);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (String) objM13175constructorimpl;
    }

    private final String calendarContext(Context ctx) {
        Object objM13175constructorimpl;
        String str;
        if (!signalOn(ctx, "calendar") || ctx.checkSelfPermission("android.permission.READ_CALENDAR") != 0) {
            return "";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine proactiveEngine = this;
            long now = System.currentTimeMillis();
            Uri.Builder it = CalendarContract.Instances.CONTENT_URI.buildUpon();
            ContentUris.appendId(it, now);
            ContentUris.appendId(it, 86400000 + now);
            Uri uri = it.build();
            SimpleDateFormat fmt = new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA);
            Cursor cursorQuery = ctx.getContentResolver().query(uri, new String[]{ChatSearchUnits.TITLE, "begin"}, null, null, "begin ASC");
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder $this$calendarContext_u24lambda_u2412_u24lambda_u2411_u24lambda_u2410 = sb;
                    while (c.moveToNext() && $this$calendarContext_u24lambda_u2412_u24lambda_u2411_u24lambda_u2410.length() < 800) {
                        StringBuilder $this$calendarContext_u24lambda_u2412_u24lambda_u2411_u24lambda_u2411 = $this$calendarContext_u24lambda_u2412_u24lambda_u2411_u24lambda_u2410;
                        $this$calendarContext_u24lambda_u2412_u24lambda_u2411_u24lambda_u2411.append("- " + fmt.format(new Date(c.getLong(1))) + StringUtils.SPACE + c.getString(0) + StringUtils.LF);
                        $this$calendarContext_u24lambda_u2412_u24lambda_u2411_u24lambda_u2410 = $this$calendarContext_u24lambda_u2412_u24lambda_u2411_u24lambda_u2411;
                    }
                    String string = sb.toString();
                    CloseableKt.closeFinally(cursor, null);
                    str = string;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            objM13175constructorimpl = Result.m13175constructorimpl(str);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? "" : objM13175constructorimpl);
    }

    private final String tasksContext(Context ctx) {
        Object objM13175constructorimpl;
        if (!signalOn(ctx, "tasks")) {
            return "";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine proactiveEngine = this;
            Iterable $this$filter$iv = new ScheduledTaskManager(ctx).list();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ScheduledTask it = (ScheduledTask) element$iv$iv;
                if (it.getEnabled()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.joinToString$default(CollectionsKt.take((List) destination$iv$iv, 8), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.omegabot.core.ProactiveEngine$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProactiveEngine.tasksContext$lambda$15$lambda$14((ScheduledTask) obj);
                }
            }, 30, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? "" : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence tasksContext$lambda$15$lambda$14(ScheduledTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(it.getTimeOfDayHour()), Integer.valueOf(it.getTimeOfDayMinute())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return "- " + str + StringUtils.SPACE + it.getLabel();
    }

    private final File memDir(Context ctx) {
        return new File(ctx.getFilesDir(), "minis-global/memory");
    }

    private final String memoryContext(Context ctx) {
        Object objM13175constructorimpl;
        String text$default;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine $this$memoryContext_u24lambda_u2417 = this;
            File it = new File($this$memoryContext_u24lambda_u2417.memDir(ctx), "GLOBAL.md");
            if (!it.exists()) {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl((it == null || (text$default = FilesKt.readText$default(it, null, 1, null)) == null) ? null : StringsKt.take(text$default, KnowledgeIndex.BODY_LIMIT));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        return str == null ? "" : str;
    }

    private final String systemPrompt(Context ctx) {
        return StringsKt.trimIndent("\n你是 Omega，一个运行在用户安卓手机上的主动型 AI。你会收到最近的手机信号（通知、前台应用、时间、电量网络、剪贴板、日历、定时任务）和用户记忆。\n判断现在是否值得主动做点什么，只输出 JSON：\n{\"decision\":\"ignore|suggest|act\",\"text\":\"给用户看的一句话，以「我注意到」开头，具体、带上下文\",\"actions\":[{\"label\":\"≤6字按钮\",\"prompt\":\"点按后交给 Omega 执行的完整指令\"}],\"plan_goal\":\"act 时要完成的目标\",\"payment\":false,\"reason\":\"内部原因\"}\n原则：只在真正有用时打扰（时间敏感、能省一步、必须用户决定）；一次只提一件最重要的事；与用户之前划掉的同类提醒，选 ignore；验证码只在用户正在等时提醒；涉及付款 payment=true；不确定就 ignore。图片/滑块验证码永远交给用户。\n" + StringsKt.take(OmegaTaste.INSTANCE.voiceAndProactive(ctx), 1800) + StringUtils.LF);
    }

    public static /* synthetic */ Object decide$default(ProactiveEngine proactiveEngine, Context context, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "定时";
        }
        return proactiveEngine.decide(context, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0411 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x041b A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x042a A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0452 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0473 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0489 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x04b3 A[Catch: all -> 0x0658, LOOP:1: B:149:0x04ad->B:151:0x04b3, LOOP_END, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0509 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x051d A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0529  */
    /* JADX WARN: Code duplicated, block: B:160:0x052b  */
    /* JADX WARN: Code duplicated, block: B:162:0x052e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0530  */
    /* JADX WARN: Code duplicated, block: B:167:0x053f A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0564  */
    /* JADX WARN: Code duplicated, block: B:171:0x0566  */
    /* JADX WARN: Code duplicated, block: B:173:0x0569  */
    /* JADX WARN: Code duplicated, block: B:174:0x056c  */
    /* JADX WARN: Code duplicated, block: B:177:0x057a A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x057e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0581  */
    /* JADX WARN: Code duplicated, block: B:183:0x058b  */
    /* JADX WARN: Code duplicated, block: B:184:0x058c  */
    /* JADX WARN: Code duplicated, block: B:185:0x058e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0599 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:191:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:193:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:194:0x05aa A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x05b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x05e1 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:209:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:212:0x0602  */
    /* JADX WARN: Code duplicated, block: B:213:0x0604  */
    /* JADX WARN: Code duplicated, block: B:215:0x0609 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x061e  */
    /* JADX WARN: Code duplicated, block: B:218:0x0620  */
    /* JADX WARN: Code duplicated, block: B:220:0x0623  */
    /* JADX WARN: Code duplicated, block: B:223:0x0638 A[Catch: all -> 0x0658, TryCatch #5 {all -> 0x0658, blocks: (B:134:0x040b, B:136:0x0411, B:138:0x041b, B:139:0x042a, B:141:0x0452, B:142:0x046d, B:144:0x0473, B:146:0x0489, B:148:0x0492, B:149:0x04ad, B:151:0x04b3, B:152:0x04ec, B:153:0x0503, B:155:0x0509, B:157:0x051d, B:165:0x0533, B:166:0x0537, B:168:0x0547, B:175:0x056d, B:177:0x057a, B:181:0x0583, B:186:0x058f, B:188:0x0599, B:194:0x05aa, B:197:0x05b4, B:201:0x05c2, B:205:0x05dd, B:206:0x05e1, B:210:0x05ef, B:214:0x0605, B:215:0x0609, B:221:0x0626, B:167:0x053f, B:223:0x0638, B:226:0x064b, B:36:0x00d4, B:37:0x00e6, B:39:0x00ec, B:41:0x00fc, B:42:0x0100, B:46:0x010c, B:48:0x0114, B:50:0x011c, B:59:0x01bb, B:64:0x01d3, B:76:0x024f, B:86:0x0280, B:96:0x02b7, B:100:0x02ee, B:105:0x030b, B:110:0x032c, B:111:0x033a, B:113:0x0340), top: B:259:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0649  */
    /* JADX WARN: Code duplicated, block: B:270:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0533 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0503 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object decide(Context context, String str, Continuation<? super Unit> continuation) throws Throwable {
        C13651 c13651;
        String reason;
        Context ctx;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        int $i$f$withLock;
        Object owner$iv2;
        Context app;
        ProactiveEngine proactiveEngine;
        Object owner$iv3;
        List list;
        int i;
        int $i$f$withLock2;
        int i2;
        boolean quiet;
        Context app2;
        Mutex $this$withLock_u24default$iv2;
        Object objComplete$default;
        Object objM13175constructorimpl;
        Object owner$iv4;
        Throwable it;
        String message;
        JSONObject json;
        String decision;
        String text;
        JSONArray a;
        List actions;
        String string;
        boolean z;
        String str2;
        String goal;
        boolean z2;
        boolean payment;
        String strOptString;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Regex regex;
        String str3;
        int i3;
        Collection destination$iv$iv;
        Iterator<Integer> it2;
        Collection destination$iv$iv2;
        Collection destination$iv$iv3;
        SuggestAction it3;
        int i4;
        boolean z7;
        JSONObject jSONObjectOptJSONObject;
        if (continuation instanceof C13651) {
            c13651 = (C13651) continuation;
            if ((c13651.label & Integer.MIN_VALUE) != 0) {
                c13651.label -= Integer.MIN_VALUE;
            } else {
                c13651 = new C13651(continuation);
            }
        } else {
            c13651 = new C13651(continuation);
        }
        C13651 c13652 = c13651;
        Object $result = c13652.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13652.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                reason = str;
                ctx = context;
                Mutex $this$withLock_u24default$iv3 = mutex;
                c13652.L$0 = ctx;
                c13652.L$1 = reason;
                c13652.L$2 = $this$withLock_u24default$iv3;
                c13652.label = 1;
                if ($this$withLock_u24default$iv3.lock(null, c13652) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                owner$iv = null;
                $i$f$withLock = 0;
                try {
                    app = ctx.getApplicationContext();
                    proactiveEngine = INSTANCE;
                    Intrinsics.checkNotNull(app);
                    try {
                        if (!proactiveEngine.enabled(app) && !OmegaControl.INSTANCE.getStopped().getValue().booleanValue()) {
                            synchronized (events) {
                                try {
                                    list = CollectionsKt.toList(events);
                                    events.clear();
                                } catch (Throwable th) {
                                    Mutex $this$withLock_u24default$iv4 = $this$withLock_u24default$iv;
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        owner$iv2 = owner$iv;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                                    }
                                }
                            }
                            List considered = list;
                            lastDecideAt = System.currentTimeMillis();
                            boolean quiet2 = INSTANCE.inQuiet(app);
                            if (quiet2) {
                                try {
                                    List $this$filterTo$iv$iv = considered;
                                    Collection destination$iv$iv4 = new ArrayList();
                                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                        if (((Signal) element$iv$iv).getHigh()) {
                                            destination$iv$iv4.add(element$iv$iv);
                                        }
                                    }
                                    considered = (List) destination$iv$iv4;
                                } catch (Throwable th3) {
                                    th = th3;
                                    owner$iv2 = owner$iv;
                                }
                            }
                            if (considered.isEmpty() && Intrinsics.areEqual(reason, "定时") && !INSTANCE.shouldTimeTick(app)) {
                                _status.setValue("待机 · 无新信号");
                            } else {
                                _status.setValue("思考中 · " + considered.size() + " 个信号");
                                SimpleDateFormat fmt = new SimpleDateFormat("HH:mm", Locale.CHINA);
                                StringBuilder $this$decide_u24lambda_u2440_u24lambda_u2430 = new StringBuilder();
                                $this$decide_u24lambda_u2440_u24lambda_u2430.append("现在：" + new SimpleDateFormat("yyyy-MM-dd EEE HH:mm", Locale.CHINA).format(new Date()) + "（" + (quiet2 ? "免打扰时段" : "正常时段") + "）\n");
                                $this$decide_u24lambda_u2440_u24lambda_u2430.append("触发：" + reason + "\n\n最近信号：\n");
                                if (considered.isEmpty()) {
                                    $this$decide_u24lambda_u2440_u24lambda_u2430.append("（无，仅时间节点）\n");
                                }
                                Iterable $this$forEach$iv = CollectionsKt.takeLast(considered, 30);
                                int $i$f$forEach = 0;
                                Iterator it4 = $this$forEach$iv.iterator();
                                while (it4.hasNext()) {
                                    Object element$iv = it4.next();
                                    Signal it5 = (Signal) element$iv;
                                    int $i$f$forEach2 = $i$f$forEach;
                                    Iterator it6 = it4;
                                    SimpleDateFormat fmt2 = fmt;
                                    $this$decide_u24lambda_u2440_u24lambda_u2430.append("- " + fmt.format(new Date(it5.getAt())) + " [" + it5.getKind() + "] " + it5.getText() + StringUtils.LF);
                                    $i$f$forEach = $i$f$forEach2;
                                    it4 = it6;
                                    fmt = fmt2;
                                }
                                String it7 = INSTANCE.calendarContext(app);
                                if (!(!StringsKt.isBlank(it7))) {
                                    it7 = null;
                                }
                                if (it7 != null) {
                                    $this$decide_u24lambda_u2440_u24lambda_u2430.append("\n未来 24 小时日程：\n" + it7);
                                }
                                String it8 = INSTANCE.tasksContext(app);
                                if (!(!StringsKt.isBlank(it8))) {
                                    it8 = null;
                                }
                                if (it8 != null) {
                                    $this$decide_u24lambda_u2440_u24lambda_u2430.append("\n定时任务：\n" + it8 + StringUtils.LF);
                                }
                                String it9 = INSTANCE.memoryContext(app);
                                if (!(!StringsKt.isBlank(it9))) {
                                    it9 = null;
                                }
                                if (it9 != null) {
                                    $this$decide_u24lambda_u2440_u24lambda_u2430.append("\n用户记忆(GLOBAL.md)：\n" + it9 + StringUtils.LF);
                                }
                                Iterable $this$filterTo$iv$iv2 = _suggestions.getValue();
                                int $i$f$filter = 0;
                                Collection destination$iv$iv5 = new ArrayList();
                                int $i$f$filterTo = 0;
                                for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                                    int $i$f$filter2 = $i$f$filter;
                                    int $i$f$filterTo2 = $i$f$filterTo;
                                    if (!Intrinsics.areEqual(((Suggestion) element$iv$iv2).getStatus(), "new")) {
                                        destination$iv$iv5.add(element$iv$iv2);
                                    }
                                    $i$f$filter = $i$f$filter2;
                                    $i$f$filterTo = $i$f$filterTo2;
                                }
                                Iterable outcomes = CollectionsKt.take((List) destination$iv$iv5, 8);
                                if (!((Collection) outcomes).isEmpty()) {
                                    $this$decide_u24lambda_u2440_u24lambda_u2430.append("\n最近主动提醒的结果：\n");
                                    Iterable $this$forEach$iv2 = outcomes;
                                    int $i$f$forEach3 = 0;
                                    for (Object element$iv2 : $this$forEach$iv2) {
                                        Suggestion it10 = (Suggestion) element$iv2;
                                        int $i$f$forEach4 = $i$f$forEach3;
                                        $this$decide_u24lambda_u2440_u24lambda_u2430.append("- " + it10.getStatus() + ": " + StringsKt.take(it10.getText(), 60) + StringUtils.LF);
                                        $i$f$forEach3 = $i$f$forEach4;
                                    }
                                }
                                String user = $this$decide_u24lambda_u2440_u24lambda_u2430.toString();
                                ProactiveEngine $this$decide_u24lambda_u2440_u24lambda_u2431 = INSTANCE;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    OmegaLlm omegaLlm = OmegaLlm.INSTANCE;
                                    String strSystemPrompt = $this$decide_u24lambda_u2440_u24lambda_u2431.systemPrompt(app);
                                    c13652.L$0 = $this$withLock_u24default$iv;
                                    c13652.L$1 = app;
                                    c13652.L$2 = null;
                                    c13652.Z$0 = quiet2;
                                    c13652.label = 2;
                                    Mutex $this$withLock_u24default$iv5 = $this$withLock_u24default$iv;
                                    i = 0;
                                    try {
                                        objComplete$default = OmegaLlm.complete$default(omegaLlm, app, strSystemPrompt, user, false, ModelSearch.SUBSTRING, c13652, 8, null);
                                        if (objComplete$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        owner$iv2 = owner$iv;
                                        i2 = 0;
                                        quiet = quiet2;
                                        app2 = app;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                        try {
                                            objM13175constructorimpl = Result.m13175constructorimpl((String) objComplete$default);
                                            owner$iv4 = owner$iv2;
                                            $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            $i$f$withLock2 = $i$f$withLock;
                                            try {
                                                Result.Companion companion2 = Result.INSTANCE;
                                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                owner$iv4 = owner$iv2;
                                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                            }
                                        }
                                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                        if (it == null) {
                                            String reply = (String) objM13175constructorimpl;
                                            json = OmegaLlm.INSTANCE.parseJson(reply);
                                            if (json == null) {
                                                ProactiveEngine $this$decide_u24lambda_u2440_u24lambda_u2433 = INSTANCE;
                                                Intrinsics.checkNotNull(app2);
                                                $this$decide_u24lambda_u2440_u24lambda_u2433.addLog(app2, "错误", "无法解析模型输出");
                                            } else {
                                                decision = json.optString("decision", "ignore");
                                                String strOptString2 = json.optString("text");
                                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                                text = StringsKt.trim((CharSequence) strOptString2).toString();
                                                a = json.optJSONArray("actions");
                                                if (a != null) {
                                                    i3 = 0;
                                                    Iterable $this$forEach$iv$iv$iv = RangesKt.until(i, a.length());
                                                    destination$iv$iv = new ArrayList();
                                                    it2 = $this$forEach$iv$iv$iv.iterator();
                                                    while (it2.hasNext()) {
                                                        jSONObjectOptJSONObject = a.optJSONObject(((IntIterator) it2).nextInt());
                                                        if (jSONObjectOptJSONObject != null) {
                                                            destination$iv$iv.add(jSONObjectOptJSONObject);
                                                        }
                                                    }
                                                    Iterable $this$map$iv = (List) destination$iv$iv;
                                                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                    for (Object item$iv$iv : $this$map$iv) {
                                                        JSONObject it11 = (JSONObject) item$iv$iv;
                                                        String strOptString3 = it11.optString("label");
                                                        int i5 = i3;
                                                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                                        String strTake = StringsKt.take(strOptString3, 8);
                                                        String strOptString4 = it11.optString(PageDialog.PROMPT);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                                        destination$iv$iv2.add(new SuggestAction(strTake, strOptString4));
                                                        i3 = i5;
                                                        i2 = i2;
                                                    }
                                                    Iterable $this$filterTo$iv$iv3 = (List) destination$iv$iv2;
                                                    destination$iv$iv3 = new ArrayList();
                                                    for (Object element$iv$iv3 : $this$filterTo$iv$iv3) {
                                                        it3 = (SuggestAction) element$iv$iv3;
                                                        if (StringsKt.isBlank(it3.getLabel())) {
                                                            i4 = 0;
                                                        } else {
                                                            if (StringsKt.isBlank(it3.getPrompt())) {
                                                                z7 = false;
                                                            } else {
                                                                z7 = true;
                                                            }
                                                            if (z7) {
                                                                i4 = 1;
                                                            } else {
                                                                i4 = 0;
                                                            }
                                                        }
                                                        if (i4 != 0) {
                                                            destination$iv$iv3.add(element$iv$iv3);
                                                        }
                                                    }
                                                    actions = (List) destination$iv$iv3;
                                                } else {
                                                    actions = CollectionsKt.emptyList();
                                                }
                                                String strOptString5 = json.optString("plan_goal");
                                                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                                string = StringsKt.trim((CharSequence) strOptString5).toString();
                                                if (string.length() == 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    str2 = null;
                                                } else {
                                                    str2 = string;
                                                }
                                                goal = str2;
                                                if (json.optBoolean("payment", false)) {
                                                    z2 = true;
                                                } else {
                                                    regex = payRx;
                                                    if (goal == null) {
                                                        str3 = "";
                                                    } else {
                                                        str3 = goal;
                                                    }
                                                    if (regex.containsMatchIn(str3)) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                }
                                                payment = z2;
                                                if (Intrinsics.areEqual(decision, "ignore")) {
                                                    ProactiveEngine proactiveEngine2 = INSTANCE;
                                                    Intrinsics.checkNotNull(app2);
                                                    strOptString = json.optString(HelperHandoff.KEY_REASON);
                                                    if (strOptString.length() == 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    if (z3) {
                                                        strOptString = "无需打扰";
                                                    }
                                                    Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                                    proactiveEngine2.addLog(app2, "忽略", strOptString);
                                                    _status.setValue("待机");
                                                } else {
                                                    if (text.length() == 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        ProactiveEngine proactiveEngine3 = INSTANCE;
                                                        Intrinsics.checkNotNull(app2);
                                                        strOptString = json.optString(HelperHandoff.KEY_REASON);
                                                        if (strOptString.length() == 0) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        if (z3) {
                                                            strOptString = "无需打扰";
                                                        }
                                                        Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                                        proactiveEngine3.addLog(app2, "忽略", strOptString);
                                                        _status.setValue("待机");
                                                    } else if (Intrinsics.areEqual(decision, "act") || goal == null) {
                                                        ProactiveEngine proactiveEngine4 = INSTANCE;
                                                        Intrinsics.checkNotNull(app2);
                                                        if (payment) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        Suggestion suggestion = new Suggestion(null, text, actions, goal, z5, 0L, null, 97, null);
                                                        if (quiet) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        proactiveEngine4.suggest(app2, suggestion, z6);
                                                    } else {
                                                        ProactiveEngine proactiveEngine5 = INSTANCE;
                                                        Intrinsics.checkNotNull(app2);
                                                        proactiveEngine5.act(app2, new Suggestion(null, text, actions, goal, payment, 0L, null, 97, null), quiet);
                                                    }
                                                }
                                            }
                                        } else {
                                            ProactiveEngine proactiveEngine6 = INSTANCE;
                                            Intrinsics.checkNotNull(app2);
                                            message = it.getMessage();
                                            if (message == null) {
                                                message = "模型调用失败";
                                            }
                                            proactiveEngine6.addLog(app2, "错误", message);
                                            _status.setValue("模型不可用");
                                        }
                                        owner$iv3 = owner$iv4;
                                        Unit unit = Unit.INSTANCE;
                                        $this$withLock_u24default$iv.unlock(owner$iv3);
                                        return unit;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        $i$f$withLock2 = $i$f$withLock;
                                        owner$iv2 = owner$iv;
                                        i2 = 0;
                                        quiet = quiet2;
                                        app2 = app;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                        Result.Companion companion3 = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        owner$iv4 = owner$iv2;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                        if (it == null) {
                                            String reply2 = (String) objM13175constructorimpl;
                                            json = OmegaLlm.INSTANCE.parseJson(reply2);
                                            if (json == null) {
                                                ProactiveEngine $this$decide_u24lambda_u2440_u24lambda_u2434 = INSTANCE;
                                                Intrinsics.checkNotNull(app2);
                                                $this$decide_u24lambda_u2440_u24lambda_u2434.addLog(app2, "错误", "无法解析模型输出");
                                            } else {
                                                decision = json.optString("decision", "ignore");
                                                String strOptString6 = json.optString("text");
                                                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                                text = StringsKt.trim((CharSequence) strOptString6).toString();
                                                a = json.optJSONArray("actions");
                                                if (a != null) {
                                                    i3 = 0;
                                                    Iterable $this$forEach$iv$iv$iv2 = RangesKt.until(i, a.length());
                                                    destination$iv$iv = new ArrayList();
                                                    it2 = $this$forEach$iv$iv$iv2.iterator();
                                                    while (it2.hasNext()) {
                                                        jSONObjectOptJSONObject = a.optJSONObject(((IntIterator) it2).nextInt());
                                                        if (jSONObjectOptJSONObject != null) {
                                                            destination$iv$iv.add(jSONObjectOptJSONObject);
                                                        }
                                                    }
                                                    Iterable $this$map$iv2 = (List) destination$iv$iv;
                                                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                                                    while (r11.hasNext()) {
                                                        JSONObject it12 = (JSONObject) item$iv$iv;
                                                        String strOptString7 = it12.optString("label");
                                                        int i6 = i3;
                                                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                                                        String strTake2 = StringsKt.take(strOptString7, 8);
                                                        String strOptString8 = it12.optString(PageDialog.PROMPT);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                                                        destination$iv$iv2.add(new SuggestAction(strTake2, strOptString8));
                                                        i3 = i6;
                                                        i2 = i2;
                                                    }
                                                    Iterable $this$filterTo$iv$iv4 = (List) destination$iv$iv2;
                                                    destination$iv$iv3 = new ArrayList();
                                                    while (r8.hasNext()) {
                                                        it3 = (SuggestAction) element$iv$iv3;
                                                        if (StringsKt.isBlank(it3.getLabel())) {
                                                            i4 = 0;
                                                        } else {
                                                            if (StringsKt.isBlank(it3.getPrompt())) {
                                                                z7 = true;
                                                            } else {
                                                                z7 = false;
                                                            }
                                                            if (z7) {
                                                                i4 = 1;
                                                            } else {
                                                                i4 = 0;
                                                            }
                                                        }
                                                        if (i4 != 0) {
                                                            destination$iv$iv3.add(element$iv$iv3);
                                                        }
                                                    }
                                                    actions = (List) destination$iv$iv3;
                                                } else {
                                                    actions = CollectionsKt.emptyList();
                                                }
                                                String strOptString9 = json.optString("plan_goal");
                                                Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                                                string = StringsKt.trim((CharSequence) strOptString9).toString();
                                                if (string.length() == 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    str2 = null;
                                                } else {
                                                    str2 = string;
                                                }
                                                goal = str2;
                                                if (json.optBoolean("payment", false)) {
                                                    regex = payRx;
                                                    if (goal == null) {
                                                        str3 = "";
                                                    } else {
                                                        str3 = goal;
                                                    }
                                                    if (regex.containsMatchIn(str3)) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                } else {
                                                    z2 = true;
                                                }
                                                payment = z2;
                                                if (Intrinsics.areEqual(decision, "ignore")) {
                                                    ProactiveEngine proactiveEngine7 = INSTANCE;
                                                    Intrinsics.checkNotNull(app2);
                                                    strOptString = json.optString(HelperHandoff.KEY_REASON);
                                                    if (strOptString.length() == 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    if (z3) {
                                                        strOptString = "无需打扰";
                                                    }
                                                    Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                                    proactiveEngine7.addLog(app2, "忽略", strOptString);
                                                    _status.setValue("待机");
                                                } else {
                                                    if (text.length() == 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        ProactiveEngine proactiveEngine8 = INSTANCE;
                                                        Intrinsics.checkNotNull(app2);
                                                        strOptString = json.optString(HelperHandoff.KEY_REASON);
                                                        if (strOptString.length() == 0) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        if (z3) {
                                                            strOptString = "无需打扰";
                                                        }
                                                        Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                                        proactiveEngine8.addLog(app2, "忽略", strOptString);
                                                        _status.setValue("待机");
                                                    } else if (Intrinsics.areEqual(decision, "act")) {
                                                        ProactiveEngine proactiveEngine9 = INSTANCE;
                                                        Intrinsics.checkNotNull(app2);
                                                        if (payment) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        Suggestion suggestion2 = new Suggestion(null, text, actions, goal, z5, 0L, null, 97, null);
                                                        if (quiet) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        proactiveEngine9.suggest(app2, suggestion2, z6);
                                                    } else {
                                                        ProactiveEngine proactiveEngine10 = INSTANCE;
                                                        Intrinsics.checkNotNull(app2);
                                                        if (payment) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        Suggestion suggestion3 = new Suggestion(null, text, actions, goal, z5, 0L, null, 97, null);
                                                        if (quiet) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        proactiveEngine10.suggest(app2, suggestion3, z6);
                                                    }
                                                }
                                            }
                                        } else {
                                            ProactiveEngine proactiveEngine11 = INSTANCE;
                                            Intrinsics.checkNotNull(app2);
                                            message = it.getMessage();
                                            if (message == null) {
                                                message = "模型调用失败";
                                            }
                                            proactiveEngine11.addLog(app2, "错误", message);
                                            _status.setValue("模型不可用");
                                        }
                                        owner$iv3 = owner$iv4;
                                        Unit unit2 = Unit.INSTANCE;
                                        $this$withLock_u24default$iv.unlock(owner$iv3);
                                        return unit2;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    i = 0;
                                    $i$f$withLock2 = $i$f$withLock;
                                    owner$iv2 = owner$iv;
                                    i2 = 0;
                                    quiet = quiet2;
                                    app2 = app;
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                }
                            }
                            $this$withLock_u24default$iv.unlock(owner$iv2);
                            throw th;
                        }
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock(owner$iv3);
                        return unit3;
                    } catch (Throwable th8) {
                        th = th8;
                        owner$iv2 = owner$iv3;
                    }
                    owner$iv3 = owner$iv;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv;
                } catch (Throwable th9) {
                    th = th9;
                    owner$iv2 = owner$iv;
                }
                break;
            case 1:
                Mutex $this$withLock_u24default$iv6 = (Mutex) c13652.L$2;
                reason = (String) c13652.L$1;
                ctx = (Context) c13652.L$0;
                ResultKt.throwOnFailure($result);
                $i$f$withLock = 0;
                owner$iv = null;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv6;
                app = ctx.getApplicationContext();
                proactiveEngine = INSTANCE;
                Intrinsics.checkNotNull(app);
                if (!proactiveEngine.enabled(app)) {
                }
                owner$iv3 = owner$iv;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv;
                Unit unit4 = Unit.INSTANCE;
                $this$withLock_u24default$iv.unlock(owner$iv3);
                return unit4;
            case 2:
                $i$f$withLock2 = 0;
                i2 = 0;
                quiet = c13652.Z$0;
                app2 = (Context) c13652.L$1;
                owner$iv2 = null;
                $this$withLock_u24default$iv2 = (Mutex) c13652.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $i$f$withLock = 0;
                    objComplete$default = $result;
                    i = 0;
                    objM13175constructorimpl = Result.m13175constructorimpl((String) objComplete$default);
                    owner$iv4 = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                } catch (Throwable th10) {
                    th = th10;
                    i = 0;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    owner$iv4 = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it == null) {
                        String reply3 = (String) objM13175constructorimpl;
                        json = OmegaLlm.INSTANCE.parseJson(reply3);
                        if (json == null) {
                            ProactiveEngine $this$decide_u24lambda_u2440_u24lambda_u2435 = INSTANCE;
                            Intrinsics.checkNotNull(app2);
                            $this$decide_u24lambda_u2440_u24lambda_u2435.addLog(app2, "错误", "无法解析模型输出");
                        } else {
                            decision = json.optString("decision", "ignore");
                            String strOptString10 = json.optString("text");
                            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                            text = StringsKt.trim((CharSequence) strOptString10).toString();
                            a = json.optJSONArray("actions");
                            if (a != null) {
                                i3 = 0;
                                Iterable $this$forEach$iv$iv$iv3 = RangesKt.until(i, a.length());
                                destination$iv$iv = new ArrayList();
                                it2 = $this$forEach$iv$iv$iv3.iterator();
                                while (it2.hasNext()) {
                                    jSONObjectOptJSONObject = a.optJSONObject(((IntIterator) it2).nextInt());
                                    if (jSONObjectOptJSONObject != null) {
                                        destination$iv$iv.add(jSONObjectOptJSONObject);
                                    }
                                }
                                Iterable $this$map$iv3 = (List) destination$iv$iv;
                                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                                while (r11.hasNext()) {
                                    JSONObject it13 = (JSONObject) item$iv$iv;
                                    String strOptString11 = it13.optString("label");
                                    int i7 = i3;
                                    Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                                    String strTake3 = StringsKt.take(strOptString11, 8);
                                    String strOptString12 = it13.optString(PageDialog.PROMPT);
                                    Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                                    destination$iv$iv2.add(new SuggestAction(strTake3, strOptString12));
                                    i3 = i7;
                                    i2 = i2;
                                }
                                Iterable $this$filterTo$iv$iv5 = (List) destination$iv$iv2;
                                destination$iv$iv3 = new ArrayList();
                                while (r8.hasNext()) {
                                    it3 = (SuggestAction) element$iv$iv3;
                                    if (StringsKt.isBlank(it3.getLabel())) {
                                        i4 = 0;
                                    } else {
                                        if (StringsKt.isBlank(it3.getPrompt())) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            i4 = 1;
                                        } else {
                                            i4 = 0;
                                        }
                                    }
                                    if (i4 != 0) {
                                        destination$iv$iv3.add(element$iv$iv3);
                                    }
                                }
                                actions = (List) destination$iv$iv3;
                            } else {
                                actions = CollectionsKt.emptyList();
                            }
                            String strOptString13 = json.optString("plan_goal");
                            Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                            string = StringsKt.trim((CharSequence) strOptString13).toString();
                            if (string.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                str2 = null;
                            } else {
                                str2 = string;
                            }
                            goal = str2;
                            if (json.optBoolean("payment", false)) {
                                regex = payRx;
                                if (goal == null) {
                                    str3 = "";
                                } else {
                                    str3 = goal;
                                }
                                if (regex.containsMatchIn(str3)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                z2 = true;
                            }
                            payment = z2;
                            if (Intrinsics.areEqual(decision, "ignore")) {
                                ProactiveEngine proactiveEngine12 = INSTANCE;
                                Intrinsics.checkNotNull(app2);
                                strOptString = json.optString(HelperHandoff.KEY_REASON);
                                if (strOptString.length() == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    strOptString = "无需打扰";
                                }
                                Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                proactiveEngine12.addLog(app2, "忽略", strOptString);
                                _status.setValue("待机");
                            } else {
                                if (text.length() == 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    ProactiveEngine proactiveEngine13 = INSTANCE;
                                    Intrinsics.checkNotNull(app2);
                                    strOptString = json.optString(HelperHandoff.KEY_REASON);
                                    if (strOptString.length() == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        strOptString = "无需打扰";
                                    }
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                    proactiveEngine13.addLog(app2, "忽略", strOptString);
                                    _status.setValue("待机");
                                } else if (Intrinsics.areEqual(decision, "act")) {
                                    ProactiveEngine proactiveEngine14 = INSTANCE;
                                    Intrinsics.checkNotNull(app2);
                                    if (payment) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    Suggestion suggestion4 = new Suggestion(null, text, actions, goal, z5, 0L, null, 97, null);
                                    if (quiet) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    proactiveEngine14.suggest(app2, suggestion4, z6);
                                } else {
                                    ProactiveEngine proactiveEngine15 = INSTANCE;
                                    Intrinsics.checkNotNull(app2);
                                    if (payment) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    Suggestion suggestion5 = new Suggestion(null, text, actions, goal, z5, 0L, null, 97, null);
                                    if (quiet) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    proactiveEngine15.suggest(app2, suggestion5, z6);
                                }
                            }
                        }
                    } else {
                        ProactiveEngine proactiveEngine16 = INSTANCE;
                        Intrinsics.checkNotNull(app2);
                        message = it.getMessage();
                        if (message == null) {
                            message = "模型调用失败";
                        }
                        proactiveEngine16.addLog(app2, "错误", message);
                        _status.setValue("模型不可用");
                    }
                    owner$iv3 = owner$iv4;
                    Unit unit5 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv3);
                    return unit5;
                }
                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it == null) {
                    String reply4 = (String) objM13175constructorimpl;
                    json = OmegaLlm.INSTANCE.parseJson(reply4);
                    if (json == null) {
                        ProactiveEngine $this$decide_u24lambda_u2440_u24lambda_u2436 = INSTANCE;
                        Intrinsics.checkNotNull(app2);
                        $this$decide_u24lambda_u2440_u24lambda_u2436.addLog(app2, "错误", "无法解析模型输出");
                    } else {
                        decision = json.optString("decision", "ignore");
                        String strOptString14 = json.optString("text");
                        Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
                        text = StringsKt.trim((CharSequence) strOptString14).toString();
                        a = json.optJSONArray("actions");
                        if (a != null) {
                            i3 = 0;
                            Iterable $this$forEach$iv$iv$iv4 = RangesKt.until(i, a.length());
                            destination$iv$iv = new ArrayList();
                            it2 = $this$forEach$iv$iv$iv4.iterator();
                            while (it2.hasNext()) {
                                jSONObjectOptJSONObject = a.optJSONObject(((IntIterator) it2).nextInt());
                                if (jSONObjectOptJSONObject != null) {
                                    destination$iv$iv.add(jSONObjectOptJSONObject);
                                }
                            }
                            Iterable $this$map$iv4 = (List) destination$iv$iv;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                            while (r11.hasNext()) {
                                JSONObject it14 = (JSONObject) item$iv$iv;
                                String strOptString15 = it14.optString("label");
                                int i8 = i3;
                                Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
                                String strTake4 = StringsKt.take(strOptString15, 8);
                                String strOptString16 = it14.optString(PageDialog.PROMPT);
                                Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
                                destination$iv$iv2.add(new SuggestAction(strTake4, strOptString16));
                                i3 = i8;
                                i2 = i2;
                            }
                            Iterable $this$filterTo$iv$iv6 = (List) destination$iv$iv2;
                            destination$iv$iv3 = new ArrayList();
                            while (r8.hasNext()) {
                                it3 = (SuggestAction) element$iv$iv3;
                                if (StringsKt.isBlank(it3.getLabel())) {
                                    i4 = 0;
                                } else {
                                    if (StringsKt.isBlank(it3.getPrompt())) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        i4 = 1;
                                    } else {
                                        i4 = 0;
                                    }
                                }
                                if (i4 != 0) {
                                    destination$iv$iv3.add(element$iv$iv3);
                                }
                            }
                            actions = (List) destination$iv$iv3;
                        } else {
                            actions = CollectionsKt.emptyList();
                        }
                        String strOptString17 = json.optString("plan_goal");
                        Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
                        string = StringsKt.trim((CharSequence) strOptString17).toString();
                        if (string.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str2 = null;
                        } else {
                            str2 = string;
                        }
                        goal = str2;
                        if (json.optBoolean("payment", false)) {
                            regex = payRx;
                            if (goal == null) {
                                str3 = "";
                            } else {
                                str3 = goal;
                            }
                            if (regex.containsMatchIn(str3)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = true;
                        }
                        payment = z2;
                        if (Intrinsics.areEqual(decision, "ignore")) {
                            ProactiveEngine proactiveEngine17 = INSTANCE;
                            Intrinsics.checkNotNull(app2);
                            strOptString = json.optString(HelperHandoff.KEY_REASON);
                            if (strOptString.length() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                strOptString = "无需打扰";
                            }
                            Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                            proactiveEngine17.addLog(app2, "忽略", strOptString);
                            _status.setValue("待机");
                        } else {
                            if (text.length() == 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                ProactiveEngine proactiveEngine18 = INSTANCE;
                                Intrinsics.checkNotNull(app2);
                                strOptString = json.optString(HelperHandoff.KEY_REASON);
                                if (strOptString.length() == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    strOptString = "无需打扰";
                                }
                                Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                proactiveEngine18.addLog(app2, "忽略", strOptString);
                                _status.setValue("待机");
                            } else if (Intrinsics.areEqual(decision, "act")) {
                                ProactiveEngine proactiveEngine19 = INSTANCE;
                                Intrinsics.checkNotNull(app2);
                                if (payment) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                Suggestion suggestion6 = new Suggestion(null, text, actions, goal, z5, 0L, null, 97, null);
                                if (quiet) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                proactiveEngine19.suggest(app2, suggestion6, z6);
                            } else {
                                ProactiveEngine proactiveEngine110 = INSTANCE;
                                Intrinsics.checkNotNull(app2);
                                if (payment) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                Suggestion suggestion7 = new Suggestion(null, text, actions, goal, z5, 0L, null, 97, null);
                                if (quiet) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                proactiveEngine110.suggest(app2, suggestion7, z6);
                            }
                        }
                    }
                } else {
                    ProactiveEngine proactiveEngine111 = INSTANCE;
                    Intrinsics.checkNotNull(app2);
                    message = it.getMessage();
                    if (message == null) {
                        message = "模型调用失败";
                    }
                    proactiveEngine111.addLog(app2, "错误", message);
                    _status.setValue("模型不可用");
                }
                owner$iv3 = owner$iv4;
                Unit unit6 = Unit.INSTANCE;
                $this$withLock_u24default$iv.unlock(owner$iv3);
                return unit6;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean shouldTimeTick(Context ctx) {
        if (!signalOn(ctx, "time")) {
            return false;
        }
        long last = p(ctx).getLong("last_tick", 0L);
        if (System.currentTimeMillis() - last < 7200000) {
            return false;
        }
        p(ctx).edit().putLong("last_tick", System.currentTimeMillis()).apply();
        return true;
    }

    private final void act(Context ctx, Suggestion s, boolean quiet) throws JSONException {
        int level = OmegaControl.INSTANCE.autonomy(ctx);
        boolean gated = s.getPayment() && OmegaControl.INSTANCE.confirmPayments(ctx);
        if (level != 2 || gated) {
            Suggestion suggestionCopy = s;
            if (level >= 1 || gated) {
                suggestionCopy = s.copy((63 & 1) != 0 ? s.id : null, (63 & 2) != 0 ? s.text : null, (63 & 4) != 0 ? s.actions : CollectionsKt.plus((Collection) CollectionsKt.listOf(new SuggestAction("执行", "__plan__")), (Iterable) s.getActions()), (63 & 8) != 0 ? s.planGoal : null, (63 & 16) != 0 ? s.payment : false, (63 & 32) != 0 ? s.at : 0L, (63 & 64) != 0 ? s.status : null);
            }
            Suggestion withRun = suggestionCopy;
            suggest(ctx, withRun, quiet);
            return;
        }
        Suggestion sug = s.copy((63 & 1) != 0 ? s.id : null, (63 & 2) != 0 ? s.text : null, (63 & 4) != 0 ? s.actions : null, (63 & 8) != 0 ? s.planGoal : null, (63 & 16) != 0 ? s.payment : false, (63 & 32) != 0 ? s.at : 0L, (63 & 64) != 0 ? s.status : "acted");
        addSuggestion(ctx, sug);
        String planGoal = s.getPlanGoal();
        if (planGoal == null) {
            planGoal = s.getText();
        }
        addLog(ctx, "执行", planGoal);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C13641(ctx, s, null), 3, null);
        notify(ctx, sug, quiet, true);
        _status.setValue("执行中 · " + s.getPlanGoal());
    }

    /* JADX INFO: renamed from: com.omegabot.core.ProactiveEngine$act$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.ProactiveEngine$act$1", f = "ProactiveEngine.kt", i = {}, l = {SessionEnteringDots.EXIT_MS}, m = "invokeSuspend", n = {}, s = {})
    static final class C13641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ Suggestion $s;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13641(Context context, Suggestion suggestion, Continuation<? super C13641> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$s = suggestion;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13641(this.$ctx, this.$s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    OmegaPlanner omegaPlanner = OmegaPlanner.INSTANCE;
                    Context context = this.$ctx;
                    String planGoal = this.$s.getPlanGoal();
                    if (planGoal == null) {
                        planGoal = this.$s.getText();
                    }
                    this.label = 1;
                    Object objDraft = omegaPlanner.draft(context, planGoal, "proactive", this);
                    if (objDraft == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objDraft;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Plan plan = (Plan) $result;
            OmegaPlanner.INSTANCE.start(this.$ctx, plan.getId());
            return Unit.INSTANCE;
        }
    }

    private final void suggest(Context ctx, Suggestion s, boolean quiet) throws JSONException {
        addSuggestion(ctx, s);
        addLog(ctx, "建议", s.getText());
        notify(ctx, s, quiet, false);
        _status.setValue("待机");
    }

    public static /* synthetic */ SuggestAction accept$default(ProactiveEngine proactiveEngine, Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return proactiveEngine.accept(context, str, i);
    }

    public final SuggestAction accept(Context ctx, String id, int actionIndex) throws JSONException {
        Object element$iv;
        Suggestion it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = _suggestions.getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Suggestion) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        Suggestion s = (Suggestion) element$iv;
        if (s == null) {
            return null;
        }
        SuggestAction action = (SuggestAction) CollectionsKt.getOrNull(s.getActions(), actionIndex);
        setStatus(ctx, id, HelperHandoff.KEY_ACCEPTED);
        addLog(ctx, "采纳", s.getText());
        m9041writeOutcome0E7RQCE(ctx, "采纳", s.getText());
        if (Intrinsics.areEqual(action != null ? action.getPrompt() : null, "__plan__") || (action == null && s.getPlanGoal() != null)) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(ctx, s, null), 3, null);
            return null;
        }
        if (action != null) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(ctx, action, null), 3, null);
        }
        return action;
    }

    /* JADX INFO: renamed from: com.omegabot.core.ProactiveEngine$accept$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.ProactiveEngine$accept$1", f = "ProactiveEngine.kt", i = {}, l = {StatusLine.HTTP_PERM_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ Suggestion $s;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Suggestion suggestion, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$s = suggestion;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ctx, this.$s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    OmegaPlanner omegaPlanner = OmegaPlanner.INSTANCE;
                    Context context = this.$ctx;
                    String planGoal = this.$s.getPlanGoal();
                    if (planGoal == null) {
                        planGoal = this.$s.getText();
                    }
                    this.label = 1;
                    Object objDraft = omegaPlanner.draft(context, planGoal, "proactive", this);
                    if (objDraft == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objDraft;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Plan plan = (Plan) $result;
            OmegaPlanner.INSTANCE.start(this.$ctx, plan.getId());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.ProactiveEngine$accept$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.ProactiveEngine$accept$2", f = "ProactiveEngine.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SuggestAction $action;
        final /* synthetic */ Context $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, SuggestAction suggestAction, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$action = suggestAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objDraft = OmegaPlanner.INSTANCE.draft(this.$ctx, this.$action.getPrompt(), "proactive", this);
                    if (objDraft == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objDraft;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Plan plan = (Plan) $result;
            OmegaPlanner.INSTANCE.start(this.$ctx, plan.getId());
            return Unit.INSTANCE;
        }
    }

    public final void dismiss(Context ctx, String id) throws JSONException {
        Object element$iv;
        Suggestion it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = _suggestions.getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (Suggestion) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getId(), id));
        Suggestion s = (Suggestion) element$iv;
        if (s == null) {
            return;
        }
        setStatus(ctx, id, "dismissed");
        addLog(ctx, "划掉", s.getText());
        m9041writeOutcome0E7RQCE(ctx, "划掉", s.getText());
    }

    /* JADX INFO: renamed from: writeOutcome-0E7RQCE, reason: not valid java name */
    private final Object m9041writeOutcome0E7RQCE(Context ctx, String what, String text) {
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine $this$writeOutcome_0E7RQCE_u24lambda_u2443 = this;
            String day = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
            File f = new File($this$writeOutcome_0E7RQCE_u24lambda_u2443.memDir(ctx), day + ".md");
            File parentFile = f.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FilesKt.appendText$default(f, "\n- " + new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date()) + " [Omega 主动] 用户" + what + "：" + StringsKt.take(text, 120) + StringUtils.LF, null, 2, null);
            return Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void setStatus(Context ctx, String id, String st) throws JSONException {
        MutableStateFlow<List<Suggestion>> mutableStateFlow = _suggestions;
        Iterable $this$map$iv = _suggestions.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Suggestion it = (Suggestion) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it.getId(), id) ? it.copy((63 & 1) != 0 ? it.id : null, (63 & 2) != 0 ? it.text : null, (63 & 4) != 0 ? it.actions : null, (63 & 8) != 0 ? it.planGoal : null, (63 & 16) != 0 ? it.payment : false, (63 & 32) != 0 ? it.at : 0L, (63 & 64) != 0 ? it.status : st) : it);
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        persist(ctx);
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine proactiveEngine = this;
            try {
                ((NotificationManager) ctx.getSystemService(NotificationManager.class)).cancel(id.hashCode());
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void addSuggestion(Context ctx, Suggestion s) throws JSONException {
        _suggestions.setValue(CollectionsKt.take(CollectionsKt.plus((Collection) CollectionsKt.listOf(s), (Iterable) _suggestions.getValue()), 30));
        persist(ctx);
    }

    private final void addLog(Context ctx, String kind, String text) {
        _log.setValue(CollectionsKt.take(CollectionsKt.plus((Collection) CollectionsKt.listOf(new ProactiveLogEntry(System.currentTimeMillis(), kind, StringsKt.take(text, 200))), (Iterable) _log.getValue()), 80));
        SharedPreferences.Editor editorEdit = p(ctx).edit();
        JSONArray $this$addLog_u24lambda_u2447 = new JSONArray();
        Iterable $this$forEach$iv = _log.getValue();
        for (Object element$iv : $this$forEach$iv) {
            ProactiveLogEntry it = (ProactiveLogEntry) element$iv;
            $this$addLog_u24lambda_u2447.put(new JSONObject().put(MainScreenWatch.KEY_AT, it.getAt()).put("k", it.getKind()).put("t", it.getText()));
        }
        Unit unit = Unit.INSTANCE;
        editorEdit.putString("log", $this$addLog_u24lambda_u2447.toString()).apply();
    }

    private final void persist(Context ctx) throws JSONException {
        SharedPreferences.Editor editorEdit = p(ctx).edit();
        JSONArray $this$persist_u24lambda_u2451 = new JSONArray();
        int i = 0;
        Iterable $this$forEach$iv = _suggestions.getValue();
        int $i$f$forEach = 0;
        for (Object element$iv : $this$forEach$iv) {
            Suggestion s = (Suggestion) element$iv;
            JSONObject jSONObjectPut = new JSONObject().put("id", s.getId()).put("text", s.getText());
            String planGoal = s.getPlanGoal();
            if (planGoal == null) {
                planGoal = "";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("goal", planGoal).put("pay", s.getPayment()).put(MainScreenWatch.KEY_AT, s.getAt()).put("st", s.getStatus());
            JSONArray $this$persist_u24lambda_u2451_u24lambda_u2450_u24lambda_u2449 = new JSONArray();
            for (Object element$iv2 : s.getActions()) {
                SuggestAction it = (SuggestAction) element$iv2;
                $this$persist_u24lambda_u2451_u24lambda_u2450_u24lambda_u2449.put(new JSONObject().put("l", it.getLabel()).put(PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, it.getPrompt()));
                i = i;
                $this$forEach$iv = $this$forEach$iv;
                $i$f$forEach = $i$f$forEach;
            }
            int i2 = i;
            Unit unit = Unit.INSTANCE;
            $this$persist_u24lambda_u2451.put(jSONObjectPut2.put("actions", $this$persist_u24lambda_u2451_u24lambda_u2450_u24lambda_u2449));
            i = i2;
        }
        Unit unit2 = Unit.INSTANCE;
        editorEdit.putString("sugs", $this$persist_u24lambda_u2451.toString()).apply();
    }

    private final List<Suggestion> decodeSugs(String s) {
        Object objM13175constructorimpl;
        Iterable $this$mapTo$iv$iv;
        List listEmptyList;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine $this$decodeSugs_u24lambda_u2456 = this;
            int i = 0;
            if (s == null) {
                return CollectionsKt.emptyList();
            }
            JSONArray a = new JSONArray(s);
            Iterable $this$map$iv = RangesKt.until(0, a.length());
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv2 = $this$map$iv;
            Iterator<Integer> it = $this$mapTo$iv$iv2.iterator();
            while (it.hasNext()) {
                JSONObject o = a.getJSONObject(((IntIterator) it).nextInt());
                JSONArray acts = o.optJSONArray("actions");
                String string = o.getString("id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ProactiveEngine $this$decodeSugs_u24lambda_u2457 = $this$decodeSugs_u24lambda_u2456;
                String string2 = o.getString("text");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (acts != null) {
                    JSONArray x = acts;
                    Iterable $this$map$iv2 = RangesKt.until(0, x.length());
                    int $i$f$map2 = CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10);
                    Collection destination$iv$iv2 = new ArrayList($i$f$map2);
                    Iterable $this$mapTo$iv$iv3 = $this$map$iv2;
                    Iterator<Integer> it2 = $this$mapTo$iv$iv3.iterator();
                    while (it2.hasNext()) {
                        int item$iv$iv = ((IntIterator) it2).nextInt();
                        Iterable $this$map$iv3 = $this$map$iv2;
                        JSONArray acts2 = acts;
                        JSONArray x2 = x;
                        String string3 = x2.getJSONObject(item$iv$iv).getString("l");
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        String string4 = x2.getJSONObject(item$iv$iv).getString(PhoneGroupKt.PHONE_SNAPSHOT_PREFIX);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        destination$iv$iv2.add(new SuggestAction(string3, string4));
                        $this$mapTo$iv$iv3 = $this$mapTo$iv$iv3;
                        x = x2;
                        $this$map$iv2 = $this$map$iv3;
                        acts = acts2;
                        $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2;
                    }
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                    listEmptyList = (List) destination$iv$iv2;
                } else {
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                    listEmptyList = CollectionsKt.emptyList();
                }
                String strOptString = o.optString("goal");
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                String str = strOptString;
                boolean zOptBoolean = o.optBoolean("pay");
                long jOptLong = o.optLong(MainScreenWatch.KEY_AT);
                String strOptString2 = o.optString("st", "new");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                destination$iv$iv.add(new Suggestion(string, string2, listEmptyList, str, zOptBoolean, jOptLong, strOptString2));
                $i$f$map = $i$f$map;
                $this$decodeSugs_u24lambda_u2456 = $this$decodeSugs_u24lambda_u2457;
                i = i;
                a = a;
                $this$map$iv = $this$map$iv;
                $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            }
            objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
            List listEmptyList2 = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = listEmptyList2;
            }
            return (List) objM13175constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final List<ProactiveLogEntry> decodeLog(String s) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveEngine $this$decodeLog_u24lambda_u2458 = this;
            int i = 0;
            if (s == null) {
                return CollectionsKt.emptyList();
            }
            JSONArray a = new JSONArray(s);
            Iterable $this$map$iv = RangesKt.until(0, a.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                JSONObject o = a.getJSONObject(item$iv$iv);
                long j = o.getLong(MainScreenWatch.KEY_AT);
                int i2 = i;
                String string = o.getString("k");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONArray a2 = a;
                String string2 = o.getString("t");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                destination$iv$iv.add(new ProactiveLogEntry(j, string, string2));
                $this$decodeLog_u24lambda_u2458 = $this$decodeLog_u24lambda_u2458;
                i = i2;
                a = a2;
            }
            objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = listEmptyList;
            }
            return (List) objM13175constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void notify(Context ctx, Suggestion s, boolean quiet, boolean acting) {
        if (Build.VERSION.SDK_INT < 33 || ctx.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            NotificationManager nm = (NotificationManager) ctx.getSystemService(NotificationManager.class);
            nm.createNotificationChannel(new NotificationChannel("omega_proactive", "Omega 主动提醒", quiet ? 2 : 3));
            Intent it = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
            PendingIntent open = it != null ? PendingIntent.getActivity(ctx, 0, it, 67108864) : null;
            Notification.Builder b = new Notification.Builder(ctx, "omega_proactive").setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_omega).setContentTitle(acting ? "Omega 正在处理" : OpenRouterAuth.KEY_LABEL).setContentText(s.getText()).setStyle(new Notification.BigTextStyle().bigText(s.getText())).setAutoCancel(true).setContentIntent(open);
            Intrinsics.checkNotNullExpressionValue(b, "setContentIntent(...)");
            if (!acting) {
                Iterable $this$forEachIndexed$iv = CollectionsKt.take(s.getActions(), 2);
                int $i$f$forEachIndexed = 0;
                int i = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SuggestAction a = (SuggestAction) item$iv;
                    b.addAction(new Notification.Action.Builder((Icon) null, a.getLabel(), ProactiveReceiver.INSTANCE.pi(ctx, s.getId(), "accept", i)).build());
                    i = index$iv;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                    $i$f$forEachIndexed = $i$f$forEachIndexed;
                }
                b.addAction(new Notification.Action.Builder((Icon) null, "划掉", ProactiveReceiver.INSTANCE.pi(ctx, s.getId(), "dismiss", 0)).build());
            }
            if (Build.VERSION.SDK_INT >= 36 && !acting) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ProactiveEngine proactiveEngine = this;
                    Result.m13175constructorimpl(b.setShortCriticalText(OpenRouterAuth.KEY_LABEL));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ProactiveEngine proactiveEngine2 = this;
                nm.notify(s.getId().hashCode(), b.build());
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public final void runLoop(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        Job job = loopJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            return;
        }
        Intrinsics.checkNotNull(app);
        init(app);
        loopJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C13671(app, null), 3, null);
    }

    /* JADX INFO: renamed from: com.omegabot.core.ProactiveEngine$runLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.ProactiveEngine$runLoop$1", f = "ProactiveEngine.kt", i = {0, 1}, l = {400, 401}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    static final class C13671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13671(Context context, Continuation<? super C13671> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13671 c13671 = new C13671(this.$app, continuation);
            c13671.L$0 = obj;
            return c13671;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003f  */
        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        /* JADX WARN: Code duplicated, block: B:23:0x0079  */
        /* JADX WARN: Code duplicated, block: B:25:0x007c  */
        /* JADX WARN: Code duplicated, block: B:43:0x00d3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00d4 -> B:13:0x0039). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.omegabot.core.ProactiveEngine.C13671.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void stopLoop() {
        Job job = loopJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        loopJob = null;
    }

    public final void pause(Context ctx, String reason) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(reason, "reason");
        stopLoop();
        _status.setValue("已暂停（" + reason + "）");
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        addLog(applicationContext, "暂停", reason);
    }

    public final void resume(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (enabled(ctx)) {
            OmegaProactiveService.INSTANCE.m9035startIoAF18A(ctx);
        }
    }
}

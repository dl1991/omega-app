package com.openminis.app.debug;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.sandbox.GlobalShellThrottle;
import com.openminis.app.service.SessionConcurrencyManager;
import com.openminis.app.ui.settings.backup.BackupViewModel;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoadTestDebugMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u0007H\u0002J\u0006\u0010\u000b\u001a\u00020\fJ&\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fJ\u001e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/debug/LoadTestDebugMethods;", "", "<init>", "()V", "trimCounts", "Ljava/util/concurrent/atomic/AtomicIntegerArray;", "noteTrim", "", "level", "", "requireDevTools", "limitsGet", "Lorg/json/JSONObject;", "param", "Lkotlin/Pair;", "", "params", "key", "", "limitsSet", "seedSession", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadTestDebugMethods {
    public static final LoadTestDebugMethods INSTANCE = new LoadTestDebugMethods();
    private static final AtomicIntegerArray trimCounts = new AtomicIntegerArray(81);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.debug.LoadTestDebugMethods$seedSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoadTestDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.LoadTestDebugMethods", f = "LoadTestDebugMethods.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT}, l = {101, 109, 114, 118, 124}, m = "seedSession", n = {"title", "repo", "turns", "chars", "toolEvery", "toolOutputChars", "title", "repo", "session", "esc", "turns", "chars", "toolEvery", "toolOutputChars", "rows", "i", "title", "repo", "session", "esc", "id", "turns", "chars", "toolEvery", "toolOutputChars", "rows", "i", "title", "repo", "session", "esc", "turns", "chars", "toolEvery", "toolOutputChars", "rows", "i", "title", "repo", "session", "esc", "turns", "chars", "toolEvery", "toolOutputChars", "rows", "i"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoadTestDebugMethods.this.seedSession(null, null, (Continuation) this);
        }
    }

    private LoadTestDebugMethods() {
    }

    public final void noteTrim(int level) {
        trimCounts.incrementAndGet(RangesKt.coerceIn(level, 0, 80));
    }

    private final void requireDevTools() {
    }

    public final JSONObject limitsGet() throws JSONException {
        requireDevTools();
        JSONObject jSONObjectPut = new JSONObject().put("sessions", SessionConcurrencyManager.INSTANCE.getMaxConcurrent()).put("sessionsDefault", 6).put("childJobs", AgentJobRegistry.INSTANCE.getMaxConcurrentChildJobsPerParent()).put("childJobsDefault", 3).put("childJobsScope", "per_parent_session").put("queuedDelegationsPerParent", 10).put("shellProcessBudget", GlobalShellThrottle.INSTANCE.getProcessBudget()).put("shellProcessBudgetDefault", 16);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final Pair<Boolean, Integer> param(JSONObject params, String key) {
        if (!params.has(key)) {
            return TuplesKt.to(false, (Object) null);
        }
        if (params.isNull(key)) {
            return TuplesKt.to(true, (Object) null);
        }
        Object raw = params.opt(key);
        return ((raw instanceof String) && StringsKt.equals((String) raw, "default", true)) ? TuplesKt.to(true, (Object) null) : TuplesKt.to(true, Integer.valueOf(params.getInt(key)));
    }

    public final JSONObject limitsSet(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        requireDevTools();
        Pair<Boolean, Integer> pairParam = param(params, "sessions");
        boolean s = ((Boolean) pairParam.component1()).booleanValue();
        Integer sv = (Integer) pairParam.component2();
        if (s) {
            SessionConcurrencyManager.INSTANCE.debugSetMaxConcurrent(sv);
        }
        Pair<Boolean, Integer> pairParam2 = param(params, "childJobsPerParent");
        boolean cp = ((Boolean) pairParam2.component1()).booleanValue();
        Integer cpv = (Integer) pairParam2.component2();
        Pair<Boolean, Integer> pairParam3 = cp ? TuplesKt.to(Boolean.valueOf(cp), cpv) : param(params, "childJobs");
        boolean c = ((Boolean) pairParam3.component1()).booleanValue();
        Integer cv = (Integer) pairParam3.component2();
        if (c) {
            AgentJobRegistry.INSTANCE.debugSetMaxConcurrentChildJobs(cv);
        }
        Pair<Boolean, Integer> pairParam4 = param(params, "shellProcessBudget");
        boolean b = ((Boolean) pairParam4.component1()).booleanValue();
        Integer bv = (Integer) pairParam4.component2();
        if (b) {
            GlobalShellThrottle.INSTANCE.debugSetProcessBudget(bv);
        }
        return limitsGet();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x021d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0270 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0271  */
    /* JADX WARN: Code duplicated, block: B:36:0x0278  */
    /* JADX WARN: Code duplicated, block: B:38:0x0280  */
    /* JADX WARN: Code duplicated, block: B:40:0x032f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0330  */
    /* JADX WARN: Code duplicated, block: B:44:0x03a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x0455 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0456  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0456 -> B:54:0x0466). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object seedSession(android.content.Context r40, org.json.JSONObject r41, kotlin.coroutines.Continuation<? super org.json.JSONObject> r42) {
        /*
            Method dump skipped, instruction units count: 1214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.debug.LoadTestDebugMethods.seedSession(android.content.Context, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final String seedSession$filler(int i, int n) {
        String unit = "loadtest filler " + i + " lorem ipsum dolor sit amet, consectetur adipiscing elit. ";
        return StringsKt.take(StringsKt.repeat(unit, (n / unit.length()) + 1), n);
    }

    public final JSONObject snapshot(Context context) throws JSONException {
        Object obj;
        Object element$iv;
        String strSubstringAfter$default;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        requireDevTools();
        Runtime rt = Runtime.getRuntime();
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager am = (ActivityManager) systemService;
        ActivityManager.MemoryInfo it = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(it);
        Debug.MemoryInfo it2 = new Debug.MemoryInfo();
        Debug.getMemoryInfo(it2);
        try {
            Result.Companion companion = Result.Companion;
            LoadTestDebugMethods $this$snapshot_u24lambda_u244 = this;
            Iterable $this$firstOrNull$iv = FilesKt.readLines$default(new File("/proc/self/status"), (Charset) null, 1, (Object) null);
            Iterator it3 = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it3.next();
                LoadTestDebugMethods $this$snapshot_u24lambda_u245 = $this$snapshot_u24lambda_u244;
                if (StringsKt.startsWith$default((String) element$iv, "Threads:", false, 2, (Object) null)) {
                    break;
                }
                $this$snapshot_u24lambda_u244 = $this$snapshot_u24lambda_u245;
            }
            String str = (String) element$iv;
            obj = Result.constructor-impl((str == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str, ':', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim(strSubstringAfter$default).toString()) == null) ? null : Integer.valueOf(Integer.parseInt(string)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Integer num = (Integer) (Result.isFailure-impl(obj) ? null : obj);
        int threads = num != null ? num.intValue() : -1;
        JSONObject trims = new JSONObject();
        int length = trimCounts.length();
        for (int i = 0; i < length; i++) {
            int n = trimCounts.get(i);
            if (n > 0) {
                trims.put(String.valueOf(i), n);
            }
        }
        long j = 1024;
        JSONObject jSONObjectPut = new JSONObject().put("tMs", System.currentTimeMillis()).put("javaHeapUsedKb", (rt.totalMemory() - rt.freeMemory()) / j).put("javaHeapMaxKb", rt.maxMemory() / j).put("nativeHeapAllocKb", Debug.getNativeHeapAllocatedSize() / j).put("totalPssKb", it2.getTotalPss()).put("dalvikPssKb", it2.dalvikPss).put("nativePssKb", it2.nativePss).put("otherPssKb", it2.otherPss).put("threads", threads).put("availMemKb", it.availMem / j).put("thresholdKb", it.threshold / j).put("lowMemory", it.lowMemory).put("trims", trims).put("runningSessions", new JSONArray((Collection) CollectionsKt.toList((Iterable) SessionConcurrencyManager.INSTANCE.getRunningSessions().getValue()))).put("suspendedSessions", new JSONArray((Collection) SessionConcurrencyManager.INSTANCE.getSuspendedSessions().getValue())).put("childJobsActive", AgentJobRegistry.INSTANCE.getTotalRunningChildJobCount());
        Map mapRunningChildJobCountsByParent = AgentJobRegistry.INSTANCE.runningChildJobCountsByParent();
        Intrinsics.checkNotNull(mapRunningChildJobCountsByParent, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        JSONObject jSONObjectPut2 = jSONObjectPut.put("childJobsActiveByParent", new JSONObject(mapRunningChildJobCountsByParent)).put("limits", limitsGet());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }
}

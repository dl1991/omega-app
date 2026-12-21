package com.openminis.app.diagnostics;

import androidx.autofill.HintConstants;
import com.openminis.app.logging.AppLogger;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PerfLongCtx.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005J\"\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J(\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/diagnostics/PerfLongCtx;", "", "<init>", "()V", "CATEGORY", "", "clickNsBySession", "Ljava/util/concurrent/ConcurrentHashMap;", "", "lastNsBySession", "seq", "Ljava/util/concurrent/atomic/AtomicLong;", "rowComposeCount", "rowComposeStartNs", "rowComposeTypes", "ROW_MILESTONES", "", "click", "", "sessionId", "step", HintConstants.AUTOFILL_HINT_NAME, "extra", "end", "maybeReportRowComposed", "itemClassName", "emit", "elapsedMs", "JANK_OPEN_STAGES", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PerfLongCtx {
    private static final String CATEGORY = "Perf";
    public static final PerfLongCtx INSTANCE = new PerfLongCtx();
    private static final ConcurrentHashMap<String, Long> clickNsBySession = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> lastNsBySession = new ConcurrentHashMap<>();
    private static final AtomicLong seq = new AtomicLong(0);
    private static final ConcurrentHashMap<String, AtomicLong> rowComposeCount = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> rowComposeStartNs = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, ConcurrentHashMap<String, AtomicLong>> rowComposeTypes = new ConcurrentHashMap<>();
    private static final long[] ROW_MILESTONES = {10, 50, 200};
    private static final Set<String> JANK_OPEN_STAGES = SetsKt.setOf((Object[]) new String[]{"chatScreen.mount", "buildFlatChatItems.firstBuild", "lazyColumn.firstLayout", "lazyColumn.firstItem.compose", "lazyColumn.firstItem.placed", "loadSession.exit"});
    public static final int $stable = 8;

    private PerfLongCtx() {
    }

    public final void click(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        JankDiag.INSTANCE.beginOpen(sessionId);
        long now = System.nanoTime();
        clickNsBySession.put(sessionId, Long.valueOf(now));
        lastNsBySession.put(sessionId, Long.valueOf(now));
        emit(sessionId, "click", 0L, "seq=" + seq.incrementAndGet());
    }

    public static /* synthetic */ void step$default(PerfLongCtx perfLongCtx, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        perfLongCtx.step(str, str2, str3);
    }

    public final void step(String sessionId, String name, String extra) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (JANK_OPEN_STAGES.contains(name)) {
            JankDiag.INSTANCE.openStage(sessionId, name);
        }
        long now = System.nanoTime();
        Long l = lastNsBySession.get(sessionId);
        long last = (l == null && (l = clickNsBySession.get(sessionId)) == null) ? now : l.longValue();
        long elapsedMs = (now - last) / ((long) DurationKt.NANOS_IN_MILLIS);
        lastNsBySession.put(sessionId, Long.valueOf(now));
        emit(sessionId, name, elapsedMs, extra);
    }

    public static /* synthetic */ void end$default(PerfLongCtx perfLongCtx, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "end";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        perfLongCtx.end(str, str2, str3);
    }

    public final void end(String sessionId, String name, String extra) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(extra, "extra");
        step(sessionId, name, extra);
        lastNsBySession.remove(sessionId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicLong maybeReportRowComposed$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicLong maybeReportRowComposed$lambda$1(Function1 $tmp0, Object p0) {
        return (AtomicLong) $tmp0.invoke(p0);
    }

    public final void maybeReportRowComposed(String sessionId, String itemClassName) {
        Long l;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(itemClassName, "itemClassName");
        ConcurrentHashMap<String, AtomicLong> concurrentHashMap = rowComposeCount;
        final Function1 function1 = new Function1() { // from class: com.openminis.app.diagnostics.PerfLongCtx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PerfLongCtx.maybeReportRowComposed$lambda$0((String) obj);
            }
        };
        AtomicLong atomicLongComputeIfAbsent = concurrentHashMap.computeIfAbsent(sessionId, new Function() { // from class: com.openminis.app.diagnostics.PerfLongCtx$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PerfLongCtx.maybeReportRowComposed$lambda$1(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(atomicLongComputeIfAbsent, "computeIfAbsent(...)");
        AtomicLong counter = atomicLongComputeIfAbsent;
        ConcurrentHashMap<String, ConcurrentHashMap<String, AtomicLong>> concurrentHashMap2 = rowComposeTypes;
        final Function1 function2 = new Function1() { // from class: com.openminis.app.diagnostics.PerfLongCtx$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PerfLongCtx.maybeReportRowComposed$lambda$2((String) obj);
            }
        };
        ConcurrentHashMap<String, AtomicLong> concurrentHashMapComputeIfAbsent = concurrentHashMap2.computeIfAbsent(sessionId, new Function() { // from class: com.openminis.app.diagnostics.PerfLongCtx$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PerfLongCtx.maybeReportRowComposed$lambda$3(function2, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(concurrentHashMapComputeIfAbsent, "computeIfAbsent(...)");
        ConcurrentHashMap<String, AtomicLong> concurrentHashMap3 = concurrentHashMapComputeIfAbsent;
        final Function1 function3 = new Function1() { // from class: com.openminis.app.diagnostics.PerfLongCtx$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PerfLongCtx.maybeReportRowComposed$lambda$4((String) obj);
            }
        };
        concurrentHashMap3.computeIfAbsent(itemClassName, new Function() { // from class: com.openminis.app.diagnostics.PerfLongCtx$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PerfLongCtx.maybeReportRowComposed$lambda$5(function3, obj);
            }
        }).incrementAndGet();
        long now = counter.incrementAndGet();
        if (now == 1) {
            rowComposeStartNs.put(sessionId, Long.valueOf(System.nanoTime()));
            return;
        }
        boolean isMilestone = false;
        for (long m : ROW_MILESTONES) {
            if (now == m) {
                isMilestone = true;
                break;
            }
        }
        if (isMilestone && (l = rowComposeStartNs.get(sessionId)) != null) {
            long startNs = l.longValue();
            long ms = (System.nanoTime() - startNs) / ((long) DurationKt.NANOS_IN_MILLIS);
            Set<Map.Entry<String, AtomicLong>> setEntrySet = concurrentHashMap3.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            String byType = CollectionsKt.joinToString$default(setEntrySet, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.diagnostics.PerfLongCtx$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PerfLongCtx.maybeReportRowComposed$lambda$6((Map.Entry) obj);
                }
            }, 30, null);
            step(sessionId, "rowsCompose.milestone", "rows=" + now + " sinceFirstRowMs=" + ms + " byType=" + byType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap maybeReportRowComposed$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap maybeReportRowComposed$lambda$3(Function1 $tmp0, Object p0) {
        return (ConcurrentHashMap) $tmp0.invoke(p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicLong maybeReportRowComposed$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicLong maybeReportRowComposed$lambda$5(Function1 $tmp0, Object p0) {
        return (AtomicLong) $tmp0.invoke(p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence maybeReportRowComposed$lambda$6(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + ((AtomicLong) it.getValue()).get();
    }

    private final void emit(String sessionId, String name, long elapsedMs, String extra) {
        long sinceClickMs;
        Long clickNs = clickNsBySession.get(sessionId);
        if (clickNs != null) {
            sinceClickMs = (System.nanoTime() - clickNs.longValue()) / ((long) DurationKt.NANOS_IN_MILLIS);
        } else {
            sinceClickMs = -1;
        }
        MemorySnapshot mem = MemorySnapshot.INSTANCE.capture();
        String extraPart = extra.length() == 0 ? "" : StringUtils.SPACE + extra;
        AppLogger.INSTANCE.info(CATEGORY, "[Perf][LongCtx] step=" + name + " session=" + sessionId + " elapsedMs=" + elapsedMs + " sinceClickMs=" + sinceClickMs + StringUtils.SPACE + mem.toLogString() + extraPart);
    }
}

package com.openminis.app.diagnostics;

import android.os.Debug;
import com.openminis.app.logging.AppLogger;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: StreamPerfMonitor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J&\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010J\u0006\u0010\u001e\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/diagnostics/StreamPerfMonitor;", "", "<init>", "()V", "TAG", "", "active", "", "sessionId", "turnStartNs", "", "tickCount", "flattenTotalNs", "flattenMaxNs", "frozenHitTicks", "lastFrozenRows", "", "lastLiveRows", "gcCountStart", "gcFreedStart", "runtimeStat", "key", "turnStart", "", "sid", "tick", "flattenNanos", "frozenReused", "frozenRows", "liveRows", "turnEnd", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamPerfMonitor {
    private static final String TAG = "StreamPerf";
    private static boolean active;
    private static long flattenMaxNs;
    private static long flattenTotalNs;
    private static long frozenHitTicks;
    private static long gcCountStart;
    private static long gcFreedStart;
    private static int lastFrozenRows;
    private static int lastLiveRows;
    private static long tickCount;
    private static long turnStartNs;
    public static final StreamPerfMonitor INSTANCE = new StreamPerfMonitor();
    private static String sessionId = "";
    public static final int $stable = 8;

    private StreamPerfMonitor() {
    }

    private final long runtimeStat(String key) {
        Long longOrNull;
        String runtimeStat = Debug.getRuntimeStat(key);
        if (runtimeStat == null || (longOrNull = StringsKt.toLongOrNull(runtimeStat)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public final void turnStart(String sid) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        if (active && Intrinsics.areEqual(sid, sessionId)) {
            return;
        }
        if (active) {
            turnEnd();
        }
        active = true;
        sessionId = sid;
        turnStartNs = System.nanoTime();
        tickCount = 0L;
        flattenTotalNs = 0L;
        flattenMaxNs = 0L;
        frozenHitTicks = 0L;
        lastFrozenRows = 0;
        lastLiveRows = 0;
        gcCountStart = runtimeStat("art.gc.gc-count");
        gcFreedStart = runtimeStat("art.gc.bytes-freed");
    }

    public final void tick(long flattenNanos, boolean frozenReused, int frozenRows, int liveRows) {
        if (active) {
            tickCount++;
            flattenTotalNs += flattenNanos;
            if (flattenNanos > flattenMaxNs) {
                flattenMaxNs = flattenNanos;
            }
            if (frozenReused) {
                frozenHitTicks++;
            }
            lastFrozenRows = frozenRows;
            lastLiveRows = liveRows;
        }
    }

    public final void turnEnd() {
        if (active) {
            active = false;
            long jNanoTime = System.nanoTime() - turnStartNs;
            long j = DurationKt.NANOS_IN_MILLIS;
            long turnMs = jNanoTime / j;
            long gcCountDelta = runtimeStat("art.gc.gc-count") - gcCountStart;
            double gcFreedDeltaMb = (runtimeStat("art.gc.bytes-freed") - gcFreedStart) / 1000000.0d;
            long avgUs = tickCount > 0 ? (flattenTotalNs / tickCount) / ((long) 1000) : 0L;
            AppLogger appLogger = AppLogger.INSTANCE;
            String str = sessionId;
            long j2 = tickCount;
            long j3 = flattenMaxNs / j;
            long j4 = frozenHitTicks;
            long gcCountDelta2 = tickCount;
            int i = lastFrozenRows + lastLiveRows;
            int i2 = lastFrozenRows;
            int i3 = lastLiveRows;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(gcFreedDeltaMb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            appLogger.info(TAG, "turn sid=" + str + " ticks=" + j2 + " flattenAvgUs=" + avgUs + " flattenMaxMs=" + j3 + " frozenHits=" + j4 + "/" + gcCountDelta2 + " rowsLast=" + i + "(frozen=" + i2 + ",live=" + i3 + ") gcCount=+" + gcCountDelta + " gcFreedMB=+" + str2 + " turnS=" + (turnMs / ((long) 1000)));
        }
    }
}

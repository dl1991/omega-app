package com.openminis.app.ui.chat;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.system.Os;
import android.system.OsConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SystemResourceMonitor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0019J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\u000f\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020%R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/chat/SystemResourceMonitor;", "", "<init>", "()V", "value", "", "cpuUsage", "getCpuUsage", "()F", "", "memUsedBytes", "getMemUsedBytes", "()J", "memTotalBytes", "getMemTotalBytes", "prevCpuTicks", "Ljava/lang/Long;", "prevSampleNanos", "recentDeltas", "Lkotlin/collections/ArrayDeque;", "Lkotlin/Pair;", "windowSize", "", "clockTicksPerSec", "sampleOnce", "", "context", "Landroid/content/Context;", "reset", "sampleCpu", "readSelfCpuTicks", "()Ljava/lang/Long;", "sampleMemory", "formattedCpu", "", "formattedMem", "compact", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemResourceMonitor {
    private final long clockTicksPerSec;
    private volatile float cpuUsage;
    private volatile long memTotalBytes;
    private volatile long memUsedBytes;
    private Long prevCpuTicks;
    private Long prevSampleNanos;
    private final ArrayDeque<Pair<Long, Long>> recentDeltas = new ArrayDeque<>();
    private final int windowSize = 5;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    public SystemResourceMonitor() {
        Object objM13175constructorimpl;
        long jLongValue;
        try {
            Result.Companion companion = Result.INSTANCE;
            SystemResourceMonitor systemResourceMonitor = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Long.valueOf(Os.sysconf(OsConstants._SC_CLK_TCK)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Long l = (Long) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        if (l != null) {
            long it = l.longValue();
            Long l2 = (it > 0L ? 1 : (it == 0L ? 0 : -1)) > 0 ? l : null;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 100;
            }
        } else {
            jLongValue = 100;
        }
        this.clockTicksPerSec = jLongValue;
    }

    public final float getCpuUsage() {
        return this.cpuUsage;
    }

    public final long getMemUsedBytes() {
        return this.memUsedBytes;
    }

    public final long getMemTotalBytes() {
        return this.memTotalBytes;
    }

    public final synchronized void sampleOnce(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        sampleCpu();
        sampleMemory(context);
    }

    public final synchronized void reset() {
        this.prevCpuTicks = null;
        this.prevSampleNanos = null;
        this.recentDeltas.clear();
        this.cpuUsage = 0.0f;
    }

    private final void sampleCpu() {
        Long selfCpuTicks = readSelfCpuTicks();
        if (selfCpuTicks == null) {
            return;
        }
        long ticks = selfCpuTicks.longValue();
        long nowNanos = System.nanoTime();
        Long prevTicks = this.prevCpuTicks;
        Long prevNanos = this.prevSampleNanos;
        if (prevTicks != null && prevNanos != null) {
            long tickDelta = ticks - prevTicks.longValue();
            long wallNanos = nowNanos - prevNanos.longValue();
            if (tickDelta >= 0 && wallNanos > 0) {
                this.recentDeltas.addLast(TuplesKt.to(Long.valueOf(tickDelta), Long.valueOf(wallNanos)));
                while (this.recentDeltas.size() > this.windowSize) {
                    this.recentDeltas.removeFirst();
                }
                long sumTicks = 0;
                long sumNanos = 0;
                Iterator it = this.recentDeltas.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    long t = ((Number) pair.component1()).longValue();
                    long n = ((Number) pair.component2()).longValue();
                    sumTicks += t;
                    sumNanos += n;
                }
                double sumWallSec = sumNanos / 1.0E9d;
                if (sumWallSec > 0.0d) {
                    double raw = sumTicks / (this.clockTicksPerSec * sumWallSec);
                    this.cpuUsage = (float) (100.0d * raw);
                }
            }
        }
        this.prevCpuTicks = Long.valueOf(ticks);
        this.prevSampleNanos = Long.valueOf(nowNanos);
    }

    private final Long readSelfCpuTicks() {
        try {
            String raw = FilesKt.readText$default(new File("/proc/self/stat"), null, 1, null);
            int rparen = StringsKt.lastIndexOf$default((CharSequence) raw, ')', 0, false, 6, (Object) null);
            if (rparen >= 0 && rparen + 2 < raw.length()) {
                String strSubstring = raw.substring(rparen + 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Iterable $this$filter$iv = StringsKt.split$default((CharSequence) strSubstring, new char[]{' '}, false, 0, 6, (Object) null);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it = (String) element$iv$iv;
                    if (it.length() > 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List tail = (List) destination$iv$iv;
                long utime = Long.parseLong((String) tail.get(11));
                long stime = Long.parseLong((String) tail.get(12));
                return Long.valueOf(utime + stime);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private final void sampleMemory(Context context) {
        Long pssKb;
        try {
            pssKb = INSTANCE.parseTotalPssKb$app_githubDebug(FilesKt.readText$default(new File("/proc/self/smaps_rollup"), null, 1, null));
        } catch (Throwable th) {
            pssKb = null;
        }
        if (pssKb == null) {
            try {
                Debug.MemoryInfo mi = new Debug.MemoryInfo();
                Debug.getMemoryInfo(mi);
                pssKb = Long.valueOf(mi.getTotalPss());
            } catch (Throwable th2) {
                pssKb = null;
            }
        }
        if (pssKb != null) {
            this.memUsedBytes = pssKb.longValue() * 1024;
        }
        if (this.memTotalBytes == 0) {
            try {
                Object systemService = context.getSystemService(MainScreenWatch.KEY_ACTIVITY);
                ActivityManager am = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (am != null) {
                    ActivityManager.MemoryInfo sysMem = new ActivityManager.MemoryInfo();
                    am.getMemoryInfo(sysMem);
                    this.memTotalBytes = sysMem.totalMem;
                }
            } catch (Throwable th3) {
            }
        }
    }

    /* JADX INFO: compiled from: SystemResourceMonitor.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/SystemResourceMonitor$Companion;", "", "<init>", "()V", "parseTotalPssKb", "", "rollup", "", "parseTotalPssKb$app_githubDebug", "(Ljava/lang/String;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Long parseTotalPssKb$app_githubDebug(String rollup) {
            Intrinsics.checkNotNullParameter(rollup, "rollup");
            Long pss = null;
            long swapPss = 0;
            for (String line : StringsKt.lineSequence(rollup)) {
                String t = StringsKt.trim((CharSequence) line).toString();
                Long longOrNull = StringsKt.toLongOrNull(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) StringsKt.substringAfter(t, AbstractJsonLexerKt.COLON, "")).toString(), ' ', (String) null, 2, (Object) null));
                if (longOrNull != null) {
                    long value = longOrNull.longValue();
                    String strSubstringBefore$default = StringsKt.substringBefore$default(t, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null);
                    if (Intrinsics.areEqual(strSubstringBefore$default, "Pss")) {
                        pss = Long.valueOf(value);
                    } else if (Intrinsics.areEqual(strSubstringBefore$default, "SwapPss")) {
                        swapPss = value;
                    }
                }
            }
            if (pss == null) {
                return null;
            }
            long it = pss.longValue();
            return Long.valueOf(it + swapPss);
        }
    }

    public final String formattedCpu() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("CPU %.0f%%", Arrays.copyOf(new Object[]{Float.valueOf(RangesKt.coerceAtLeast(this.cpuUsage, 0.0f))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String formattedMem$default(SystemResourceMonitor systemResourceMonitor, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return systemResourceMonitor.formattedMem(z);
    }

    public final String formattedMem(boolean compact) {
        double usedGB = this.memUsedBytes / 1.073741824E9d;
        if (compact) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("MEM %.1fG", Arrays.copyOf(new Object[]{Double.valueOf(usedGB)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        double totalGB = this.memTotalBytes / 1.073741824E9d;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("MEM %.1f/%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(usedGB), Double.valueOf(totalGB)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}

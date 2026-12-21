package com.openminis.app.diagnostics;

import com.mibot.cap.phone.shell.ShellService;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: JankDiagStats.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0016\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001-B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020!J\u000e\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0006\u0010&\u001a\u00020!J\u0010\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020\u0003J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\u001cR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000e¨\u0006."}, d2 = {"Lcom/openminis/app/diagnostics/JankFrameWindow;", "", "initialCapacity", "", "<init>", "(I)V", "size", "data", "", "", "[[J", "value", "janky", "getJanky", "()I", "over100ms", "getOver100ms", "deadlineMissed", "getDeadlineMissed", "", "firstVsyncNs", "getFirstVsyncNs", "()J", "lastVsyncNs", "getLastVsyncNs", "count", "getCount", "add", "", "stages", "deadlineNs", "intendedVsyncNs", "percentileMs", "", "stage", "Lcom/openminis/app/diagnostics/JankFrameWindow$Stage;", "q", "maxMs", "fps", "worthReporting", "", "minJanky", ShellService.KEY_COPY_SUMMARY, "", "reset", "Stage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JankFrameWindow {
    public static final int $stable = 8;
    private long[][] data;
    private int deadlineMissed;
    private long firstVsyncNs;
    private int janky;
    private long lastVsyncNs;
    private int over100ms;
    private int size;

    public JankFrameWindow() {
        this(0, 1, null);
    }

    /* JADX INFO: compiled from: JankDiagStats.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/diagnostics/JankFrameWindow$Stage;", "", "<init>", "(Ljava/lang/String;I)V", "TOTAL", "INPUT", "ANIMATION", "LAYOUT_MEASURE", "DRAW", "SYNC", "COMMAND_ISSUE", "SWAP", "GPU", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Stage {
        TOTAL,
        INPUT,
        ANIMATION,
        LAYOUT_MEASURE,
        DRAW,
        SYNC,
        COMMAND_ISSUE,
        SWAP,
        GPU;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Stage> getEntries() {
            return $ENTRIES;
        }
    }

    public JankFrameWindow(int initialCapacity) {
        int size = Stage.getEntries().size();
        long[][] jArr = new long[size][];
        for (int i = 0; i < size; i++) {
            jArr[i] = new long[initialCapacity];
        }
        this.data = jArr;
        this.firstVsyncNs = Long.MAX_VALUE;
    }

    public /* synthetic */ JankFrameWindow(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1024 : i);
    }

    public final int getJanky() {
        return this.janky;
    }

    public final int getOver100ms() {
        return this.over100ms;
    }

    public final int getDeadlineMissed() {
        return this.deadlineMissed;
    }

    public final long getFirstVsyncNs() {
        return this.firstVsyncNs;
    }

    public final long getLastVsyncNs() {
        return this.lastVsyncNs;
    }

    /* JADX INFO: renamed from: getCount, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final void add(long[] stages, long deadlineNs, long intendedVsyncNs) {
        Intrinsics.checkNotNullParameter(stages, "stages");
        if (this.size == this.data[0].length) {
            int length = this.data.length;
            long[][] jArr = new long[length][];
            for (int i = 0; i < length; i++) {
                long[] jArrCopyOf = Arrays.copyOf(this.data[i], this.size * 2);
                Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
                jArr[i] = jArrCopyOf;
            }
            this.data = jArr;
        }
        int i2 = 0;
        int length2 = this.data.length;
        while (true) {
            long j = 0;
            if (i2 >= length2) {
                break;
            }
            long[] jArr2 = this.data[i2];
            int i3 = this.size;
            if (i2 >= 0 && i2 < stages.length) {
                j = stages[i2];
            }
            jArr2[i3] = j;
            i2++;
        }
        int i4 = this.size;
        this.size = i4 + 1;
        long total = stages[Stage.TOTAL.ordinal()];
        if (deadlineNs > 0 && total > deadlineNs) {
            this.janky++;
            this.deadlineMissed++;
        }
        if (total > 100000000) {
            this.over100ms++;
        }
        if (intendedVsyncNs > 0) {
            if (intendedVsyncNs < this.firstVsyncNs) {
                this.firstVsyncNs = intendedVsyncNs;
            }
            if (intendedVsyncNs > this.lastVsyncNs) {
                this.lastVsyncNs = intendedVsyncNs;
            }
        }
    }

    public final double percentileMs(Stage stage, double q) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (this.size == 0) {
            return 0.0d;
        }
        long[] sorted = Arrays.copyOf(this.data[stage.ordinal()], this.size);
        Intrinsics.checkNotNullExpressionValue(sorted, "copyOf(...)");
        ArraysKt.sort(sorted);
        int idx = RangesKt.coerceIn((int) (((double) (this.size - 1)) * q), 0, this.size - 1);
        return sorted[idx] / 1000000.0d;
    }

    public final double maxMs(Stage stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        long m = 0;
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            m = Math.max(m, this.data[stage.ordinal()][i2]);
        }
        return m / 1000000.0d;
    }

    public final double fps() {
        if (this.size < 2 || this.lastVsyncNs <= this.firstVsyncNs) {
            return 0.0d;
        }
        return (((double) (this.size - 1)) * 1.0E9d) / (this.lastVsyncNs - this.firstVsyncNs);
    }

    public static /* synthetic */ boolean worthReporting$default(JankFrameWindow jankFrameWindow, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 3;
        }
        return jankFrameWindow.worthReporting(i);
    }

    public final boolean worthReporting(int minJanky) {
        return this.janky >= minJanky || this.over100ms > 0;
    }

    private static final String summary$f(double v) {
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(v)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String summary() {
        Stage s = Stage.TOTAL;
        return "frames=" + this.size + " fps=" + summary$f(fps()) + " janky=" + this.janky + " over100ms=" + this.over100ms + " total p50=" + summary$f(percentileMs(s, 0.5d)) + " p90=" + summary$f(percentileMs(s, 0.9d)) + " p99=" + summary$f(percentileMs(s, 0.99d)) + " max=" + summary$f(maxMs(s)) + " | " + CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new Stage[]{Stage.INPUT, Stage.ANIMATION, Stage.LAYOUT_MEASURE, Stage.DRAW, Stage.SYNC, Stage.COMMAND_ISSUE, Stage.SWAP, Stage.GPU}), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.diagnostics.JankFrameWindow$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JankFrameWindow.summary$lambda$2(this.f$0, (JankFrameWindow.Stage) obj);
            }
        }, 30, null) + " (p90/max ms)";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence summary$lambda$2(JankFrameWindow this$0, Stage st) {
        Intrinsics.checkNotNullParameter(st, "st");
        String lowerCase = st.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase + "=" + summary$f(this$0.percentileMs(st, 0.9d)) + "/" + summary$f(this$0.maxMs(st));
    }

    public final void reset() {
        this.size = 0;
        this.janky = 0;
        this.over100ms = 0;
        this.deadlineMissed = 0;
        this.firstVsyncNs = Long.MAX_VALUE;
        this.lastVsyncNs = 0L;
    }
}

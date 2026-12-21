package com.openminis.app.ui.chat;

import com.openminis.app.diagnostics.JankDiag;
import com.openminis.app.logging.AppLogger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/StreamRenderProfiler;", "", "<init>", "()V", "FLUSH_TICKS", "", "ticks", "parseMsSum", "", "parseMsMax", "lastFragLen", "maxFragLen", "recordParse", "", "fragLen", "ms", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamRenderProfiler {
    private static final int FLUSH_TICKS = 20;
    private static int lastFragLen;
    private static int maxFragLen;
    private static double parseMsMax;
    private static double parseMsSum;
    private static int ticks;
    public static final StreamRenderProfiler INSTANCE = new StreamRenderProfiler();
    public static final int $stable = 8;

    private StreamRenderProfiler() {
    }

    public final synchronized void recordParse(int fragLen, double ms) {
        JankDiag.INSTANCE.onStreamParse(fragLen, ms);
        parseMsSum += ms;
        if (ms > parseMsMax) {
            parseMsMax = ms;
        }
        lastFragLen = fragLen;
        if (fragLen > maxFragLen) {
            maxFragLen = fragLen;
        }
        ticks++;
        if (ticks < 20) {
            return;
        }
        int n = ticks;
        AppLogger appLogger = AppLogger.INSTANCE;
        int i = lastFragLen;
        int i2 = maxFragLen;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(parseMsSum / ((double) n))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(parseMsMax)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        appLogger.info("StreamRender", "[StreamRender] ticks=" + n + " fragLen=" + i + "(max=" + i2 + ") parseMs avg=" + str + " max=" + str2);
        ticks = 0;
        parseMsSum = 0.0d;
        parseMsMax = 0.0d;
        maxFragLen = 0;
    }
}

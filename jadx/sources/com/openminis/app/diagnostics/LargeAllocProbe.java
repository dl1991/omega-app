package com.openminis.app.diagnostics;

import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.logging.AppLogger;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LargeAllocProbe.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\b\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\t0\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0010J8\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/diagnostics/LargeAllocProbe;", "", "<init>", "()V", "TAG", "", "NOTABLE_BYTES", "", "around", ExifInterface.GPS_DIRECTION_TRUE, "label", "sizeBytes", "", "detail", "block", "Lkotlin/Function0;", "(Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "report", "", "before", "Lcom/openminis/app/diagnostics/MemorySnapshot;", "startNs", "failure", "", "stackOf", "t", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LargeAllocProbe {
    public static final int $stable = 0;
    public static final LargeAllocProbe INSTANCE = new LargeAllocProbe();
    public static final int NOTABLE_BYTES = 524288;
    private static final String TAG = "MemProbe";

    private LargeAllocProbe() {
    }

    public static /* synthetic */ Object around$default(LargeAllocProbe $this, String label, long sizeBytes, String detail, Function0 block, int i, Object obj) {
        String detail2;
        if ((i & 4) == 0) {
            detail2 = detail;
        } else {
            detail2 = "";
        }
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(detail2, "detail");
        Intrinsics.checkNotNullParameter(block, "block");
        if (sizeBytes < 524288) {
            return block.invoke();
        }
        MemorySnapshot before = MemorySnapshot.INSTANCE.capture();
        long startNs = System.nanoTime();
        try {
            Object result = block.invoke();
            $this.report(label, sizeBytes, detail2, before, startNs, null);
            return result;
        } catch (Throwable t) {
            $this.report(label, sizeBytes, detail2, before, startNs, t);
            throw t;
        }
    }

    public final <T> T around(String label, long sizeBytes, String detail, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(block, "block");
        if (sizeBytes < 524288) {
            return block.invoke();
        }
        MemorySnapshot before = MemorySnapshot.INSTANCE.capture();
        long startNs = System.nanoTime();
        try {
            T tInvoke = block.invoke();
            report(label, sizeBytes, detail, before, startNs, null);
            return tInvoke;
        } catch (Throwable t) {
            report(label, sizeBytes, detail, before, startNs, t);
            throw t;
        }
    }

    public final void report(String label, long sizeBytes, String detail, MemorySnapshot before, long startNs, Throwable failure) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(before, "before");
        MemorySnapshot after = MemorySnapshot.INSTANCE.capture();
        long ms = (System.nanoTime() - startNs) / ((long) DurationKt.NANOS_IN_MILLIS);
        long deltaJava = after.getJavaHeapMB() - before.getJavaHeapMB();
        long deltaRss = (before.getRssMB() < 0 || after.getRssMB() < 0) ? -1L : after.getRssMB() - before.getRssMB();
        String head = "[MemProbe] " + label + " sizeBytes=" + sizeBytes + " (" + (sizeBytes / ((long) 1024)) + "KB) tookMs=" + ms + " deltaJavaMB=" + deltaJava + " deltaRssMB=" + deltaRss + " before[" + before.toLogString() + "] after[" + after.toLogString() + "]" + (detail.length() == 0 ? "" : StringUtils.SPACE + detail);
        if (failure != null) {
            AppLogger.INSTANCE.error(TAG, head + " FAILED=" + failure.getClass().getName() + ": " + failure.getMessage());
            AppLogger.INSTANCE.error(TAG, "[MemProbe] " + label + " stack:\n" + stackOf(failure));
            return;
        }
        if (after.getJavaHeapUsedFraction() >= 0.8d) {
            AppLogger.INSTANCE.warning(TAG, head + " HEAP_PRESSURE");
        } else {
            AppLogger.INSTANCE.info(TAG, head);
        }
    }

    public final String stackOf(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        StringWriter sw = new StringWriter();
        t.printStackTrace(new PrintWriter(sw));
        String string = sw.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return SequencesKt.joinToString$default(SequencesKt.take(StringsKt.lineSequence(string), 60), StringUtils.LF, null, null, 0, null, null, 62, null);
    }
}

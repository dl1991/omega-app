package com.openminis.app.diagnostics;

import android.os.Debug;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MemorySnapshot.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lcom/openminis/app/diagnostics/MemorySnapshot;", "", "javaHeapMB", "", "javaHeapMaxMB", "rssMB", "rssPeakMB", "vmSizeMB", "nativeHeapRawMB", "<init>", "(JJJJJJ)V", "getJavaHeapMB", "()J", "getJavaHeapMaxMB", "getRssMB", "getRssPeakMB", "getVmSizeMB", "getNativeHeapRawMB", "javaHeapUsedFraction", "", "getJavaHeapUsedFraction", "()D", "toLogString", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemorySnapshot {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final double HEAP_PRESSURE_FRACTION = 0.8d;
    private final long javaHeapMB;
    private final long javaHeapMaxMB;
    private final long nativeHeapRawMB;
    private final long rssMB;
    private final long rssPeakMB;
    private final long vmSizeMB;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getJavaHeapMB() {
        return this.javaHeapMB;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getJavaHeapMaxMB() {
        return this.javaHeapMaxMB;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getRssMB() {
        return this.rssMB;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getRssPeakMB() {
        return this.rssPeakMB;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getVmSizeMB() {
        return this.vmSizeMB;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getNativeHeapRawMB() {
        return this.nativeHeapRawMB;
    }

    public final MemorySnapshot copy(long javaHeapMB, long javaHeapMaxMB, long rssMB, long rssPeakMB, long vmSizeMB, long nativeHeapRawMB) {
        return new MemorySnapshot(javaHeapMB, javaHeapMaxMB, rssMB, rssPeakMB, vmSizeMB, nativeHeapRawMB);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemorySnapshot)) {
            return false;
        }
        MemorySnapshot memorySnapshot = (MemorySnapshot) other;
        return this.javaHeapMB == memorySnapshot.javaHeapMB && this.javaHeapMaxMB == memorySnapshot.javaHeapMaxMB && this.rssMB == memorySnapshot.rssMB && this.rssPeakMB == memorySnapshot.rssPeakMB && this.vmSizeMB == memorySnapshot.vmSizeMB && this.nativeHeapRawMB == memorySnapshot.nativeHeapRawMB;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.javaHeapMB) * 31) + Long.hashCode(this.javaHeapMaxMB)) * 31) + Long.hashCode(this.rssMB)) * 31) + Long.hashCode(this.rssPeakMB)) * 31) + Long.hashCode(this.vmSizeMB)) * 31) + Long.hashCode(this.nativeHeapRawMB);
    }

    public String toString() {
        return "MemorySnapshot(javaHeapMB=" + this.javaHeapMB + ", javaHeapMaxMB=" + this.javaHeapMaxMB + ", rssMB=" + this.rssMB + ", rssPeakMB=" + this.rssPeakMB + ", vmSizeMB=" + this.vmSizeMB + ", nativeHeapRawMB=" + this.nativeHeapRawMB + ")";
    }

    public MemorySnapshot(long javaHeapMB, long javaHeapMaxMB, long rssMB, long rssPeakMB, long vmSizeMB, long nativeHeapRawMB) {
        this.javaHeapMB = javaHeapMB;
        this.javaHeapMaxMB = javaHeapMaxMB;
        this.rssMB = rssMB;
        this.rssPeakMB = rssPeakMB;
        this.vmSizeMB = vmSizeMB;
        this.nativeHeapRawMB = nativeHeapRawMB;
    }

    public final long getJavaHeapMB() {
        return this.javaHeapMB;
    }

    public final long getJavaHeapMaxMB() {
        return this.javaHeapMaxMB;
    }

    public final long getRssMB() {
        return this.rssMB;
    }

    public final long getRssPeakMB() {
        return this.rssPeakMB;
    }

    public final long getVmSizeMB() {
        return this.vmSizeMB;
    }

    public final long getNativeHeapRawMB() {
        return this.nativeHeapRawMB;
    }

    public final double getJavaHeapUsedFraction() {
        if (this.javaHeapMaxMB > 0) {
            return this.javaHeapMB / this.javaHeapMaxMB;
        }
        return 0.0d;
    }

    public final String toLogString() {
        return "javaHeapMB=" + this.javaHeapMB + "/" + this.javaHeapMaxMB + " (" + ((int) (getJavaHeapUsedFraction() * ((double) 100))) + "%) rssMB=" + this.rssMB + " peakRssMB=" + this.rssPeakMB + " vmSizeMB=" + this.vmSizeMB + " nativeRawMB=" + this.nativeHeapRawMB;
    }

    /* JADX INFO: compiled from: MemorySnapshot.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/diagnostics/MemorySnapshot$Companion;", "", "<init>", "()V", "HEAP_PRESSURE_FRACTION", "", "capture", "Lcom/openminis/app/diagnostics/MemorySnapshot;", "parseKb", "", "line", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MemorySnapshot capture() {
            Throwable th;
            Runtime rt = Runtime.getRuntime();
            long rssKb = -1;
            long peakKb = -1;
            long vmKb = -1;
            try {
                File $this$useLines_u24default$iv = new File("/proc/self/status");
                Charset charset$iv = Charsets.UTF_8;
                Reader inputStreamReader = new InputStreamReader(new FileInputStream($this$useLines_u24default$iv), charset$iv);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it$iv = bufferedReader;
                    Iterator<String> it = TextStreamsKt.lineSequence(it$iv).iterator();
                    while (true) {
                        try {
                            BufferedReader it$iv2 = it$iv;
                            if (!it.hasNext()) {
                                break;
                            }
                            String line = it.next();
                            long rssKb2 = rssKb;
                            long peakKb2 = peakKb;
                            try {
                                if (StringsKt.startsWith$default(line, "VmRSS:", false, 2, (Object) null)) {
                                    rssKb = MemorySnapshot.INSTANCE.parseKb(line);
                                } else if (StringsKt.startsWith$default(line, "VmHWM:", false, 2, (Object) null)) {
                                    peakKb2 = MemorySnapshot.INSTANCE.parseKb(line);
                                    rssKb = rssKb2;
                                } else if (StringsKt.startsWith$default(line, "VmSize:", false, 2, (Object) null)) {
                                    vmKb = MemorySnapshot.INSTANCE.parseKb(line);
                                    rssKb = rssKb2;
                                } else {
                                    rssKb = rssKb2;
                                }
                                if (rssKb >= 0 && peakKb2 >= 0 && vmKb >= 0) {
                                    peakKb = peakKb2;
                                    break;
                                }
                                it$iv = it$iv2;
                                peakKb = peakKb2;
                            } catch (Throwable th2) {
                                th = th2;
                                rssKb = rssKb2;
                                peakKb = peakKb2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedReader, null);
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
            }
            return new MemorySnapshot((rt.totalMemory() - rt.freeMemory()) / 1048576, rt.maxMemory() / 1048576, rssKb >= 0 ? rssKb / ((long) 1024) : -1L, peakKb >= 0 ? peakKb / ((long) 1024) : -1L, vmKb >= 0 ? vmKb / ((long) 1024) : -1L, Debug.getNativeHeapAllocatedSize() / 1048576);
        }

        private final long parseKb(String line) throws IOException {
            String $this$filterTo$iv$iv = line;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
            Long longOrNull = StringsKt.toLongOrNull($this$filter$iv);
            if (longOrNull != null) {
                return longOrNull.longValue();
            }
            return -1L;
        }
    }
}

package com.openminis.app.diagnostics;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.shell.HelperHandoff;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ResourceWatermark.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002>?B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0016J\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0018J\u001d\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0012H\u0000¢\u0006\u0002\b J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010$\u001a\u00020\u0012J\u000e\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#J\u001e\u0010)\u001a\u00020#2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010+\u001a\u00020\u0005J\u001a\u0010,\u001a\u00020#2\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010+\u001a\u00020\u0005J\u0015\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020#H\u0000¢\u0006\u0002\b/J\u0016\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0005J\u001e\u00106\u001a\u0002072\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00052\u0006\u00108\u001a\u00020#J$\u00109\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\b\u0018\u00010:2\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0005J \u0010;\u001a\u0002072\u0006\u00104\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u00052\b\b\u0002\u0010=\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020#X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/openminis/app/diagnostics/ResourceWatermark;", "", "<init>", "()V", "THREAD_ALERT", "", "MAPS_ALERT", "ALERT_MIN_INTERVAL_MS", "", "ALERT_GROWTH", "", "ALERT_REARM", "MAPS_COUNT_CAP", "TASK_SCAN_CAP", "TOP_N", "sample", "Lcom/openminis/app/diagnostics/ResourceWatermark$Sample;", "proc", "Ljava/io/File;", "readStatus", "", "file", "readStatus$app_githubDebug", "countMaps", "countMaps$app_githubDebug", "countLines", "input", "Ljava/io/InputStream;", "cap", "countLines$app_githubDebug", "countFds", "dir", "countFds$app_githubDebug", "threadNames", "", "", "taskDir", "nameKey", HintConstants.AUTOFILL_HINT_NAME, "DIGITS", "Lkotlin/text/Regex;", "breakdown", "names", "topN", "mapsBreakdown", "mapName", "line", "mapName$app_githubDebug", "WATERMARK_DIR", "WATERMARK_PREFIX", "WATERMARK_KEEP", "watermarkFile", "filesDir", HelperHandoff.KEY_PID, "writeWatermark", "", "text", "readWatermark", "Lkotlin/Pair;", "pruneWatermarks", "ownPid", "keep", "Sample", "AlertGate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourceWatermark {
    public static final double ALERT_GROWTH = 1.25d;
    public static final long ALERT_MIN_INTERVAL_MS = 300000;
    public static final double ALERT_REARM = 0.8d;
    public static final int MAPS_ALERT = 30000;
    public static final int MAPS_COUNT_CAP = 70000;
    public static final int TASK_SCAN_CAP = 8192;
    public static final int THREAD_ALERT = 400;
    public static final int TOP_N = 15;
    public static final String WATERMARK_DIR = "diag";
    private static final int WATERMARK_KEEP = 8;
    private static final String WATERMARK_PREFIX = "res-";
    public static final ResourceWatermark INSTANCE = new ResourceWatermark();
    private static final Regex DIGITS = new Regex("[0-9]+");
    public static final int $stable = 8;

    private ResourceWatermark() {
    }

    /* JADX INFO: compiled from: ResourceWatermark.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006!"}, d2 = {"Lcom/openminis/app/diagnostics/ResourceWatermark$Sample;", "", "threads", "", "maps", "fds", "vmSizeKb", "", "vmRssKb", "<init>", "(IIIJJ)V", "getThreads", "()I", "getMaps", "getFds", "getVmSizeKb", "()J", "getVmRssKb", "fields", "", "mb", "kb", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Sample {
        public static final int $stable = 0;
        private final int fds;
        private final int maps;
        private final int threads;
        private final long vmRssKb;
        private final long vmSizeKb;

        public static /* synthetic */ Sample copy$default(Sample sample, int i, int i2, int i3, long j, long j2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = sample.threads;
            }
            if ((i4 & 2) != 0) {
                i2 = sample.maps;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                i3 = sample.fds;
            }
            int i6 = i3;
            if ((i4 & 8) != 0) {
                j = sample.vmSizeKb;
            }
            long j3 = j;
            if ((i4 & 16) != 0) {
                j2 = sample.vmRssKb;
            }
            return sample.copy(i, i5, i6, j3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getThreads() {
            return this.threads;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMaps() {
            return this.maps;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFds() {
            return this.fds;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getVmSizeKb() {
            return this.vmSizeKb;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getVmRssKb() {
            return this.vmRssKb;
        }

        public final Sample copy(int threads, int maps, int fds, long vmSizeKb, long vmRssKb) {
            return new Sample(threads, maps, fds, vmSizeKb, vmRssKb);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sample)) {
                return false;
            }
            Sample sample = (Sample) other;
            return this.threads == sample.threads && this.maps == sample.maps && this.fds == sample.fds && this.vmSizeKb == sample.vmSizeKb && this.vmRssKb == sample.vmRssKb;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.threads) * 31) + Integer.hashCode(this.maps)) * 31) + Integer.hashCode(this.fds)) * 31) + Long.hashCode(this.vmSizeKb)) * 31) + Long.hashCode(this.vmRssKb);
        }

        public String toString() {
            return "Sample(threads=" + this.threads + ", maps=" + this.maps + ", fds=" + this.fds + ", vmSizeKb=" + this.vmSizeKb + ", vmRssKb=" + this.vmRssKb + ")";
        }

        public Sample(int threads, int maps, int fds, long vmSizeKb, long vmRssKb) {
            this.threads = threads;
            this.maps = maps;
            this.fds = fds;
            this.vmSizeKb = vmSizeKb;
            this.vmRssKb = vmRssKb;
        }

        public final int getThreads() {
            return this.threads;
        }

        public final int getMaps() {
            return this.maps;
        }

        public final int getFds() {
            return this.fds;
        }

        public final long getVmSizeKb() {
            return this.vmSizeKb;
        }

        public final long getVmRssKb() {
            return this.vmRssKb;
        }

        public final String fields() {
            return "threads=" + this.threads + " maps=" + (this.maps >= 70000 ? ">=70000" : String.valueOf(this.maps)) + " fds=" + this.fds + " vmSizeMB=" + mb(this.vmSizeKb) + " rssMB=" + mb(this.vmRssKb);
        }

        private final String mb(long kb) {
            return kb < 0 ? "-1" : String.valueOf(kb / ((long) 1024));
        }
    }

    public static /* synthetic */ Sample sample$default(ResourceWatermark resourceWatermark, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            file = new File("/proc/self");
        }
        return resourceWatermark.sample(file);
    }

    public final Sample sample(File proc) {
        Intrinsics.checkNotNullParameter(proc, "proc");
        long[] status = readStatus$app_githubDebug(new File(proc, NotificationCompat.CATEGORY_STATUS));
        return new Sample((int) status[0], countMaps$app_githubDebug(new File(proc, "maps")), countFds$app_githubDebug(new File(proc, "fd")), status[1], status[2]);
    }

    public final long[] readStatus$app_githubDebug(File file) {
        Throwable th;
        ResourceWatermark $this$readStatus_u24lambda_u241;
        Intrinsics.checkNotNullParameter(file, "file");
        long[] out = {-1, -1, -1};
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark $this$readStatus_u24lambda_u242 = this;
            Charset charset$iv = Charsets.UTF_8;
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset$iv);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it$iv = bufferedReader;
                for (String line : TextStreamsKt.lineSequence(it$iv)) {
                    it$iv = it$iv;
                    int slot = 0;
                    try {
                        if (!StringsKt.startsWith$default(line, "Threads:", false, 2, (Object) null)) {
                            if (StringsKt.startsWith$default(line, "VmSize:", false, 2, (Object) null)) {
                                slot = 1;
                            } else if (StringsKt.startsWith$default(line, "VmRSS:", false, 2, (Object) null)) {
                                slot = 2;
                            }
                        }
                        Long longOrNull = StringsKt.toLongOrNull(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null)).toString(), ' ', (String) null, 2, (Object) null));
                        out[slot] = longOrNull != null ? longOrNull.longValue() : -1L;
                        $this$readStatus_u24lambda_u242 = $this$readStatus_u24lambda_u241;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th3;
                        }
                    }
                    $this$readStatus_u24lambda_u241 = $this$readStatus_u24lambda_u242;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th5));
        }
        return out;
    }

    public final int countMaps$app_githubDebug(File file) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark $this$countMaps_u24lambda_u243 = this;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileInputStream it = fileInputStream;
                int iCountLines$app_githubDebug = $this$countMaps_u24lambda_u243.countLines$app_githubDebug(it, MAPS_COUNT_CAP);
                CloseableKt.closeFinally(fileInputStream, null);
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(iCountLines$app_githubDebug));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    public final int countLines$app_githubDebug(InputStream input, int cap) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        byte[] buf = new byte[16384];
        int lines = 0;
        while (lines < cap) {
            int n = input.read(buf);
            if (n <= 0) {
                break;
            }
            for (int i = 0; i < n; i++) {
                if (buf[i] == 10) {
                    lines++;
                }
            }
        }
        return Math.min(lines, cap);
    }

    public final int countFds$app_githubDebug(File dir) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(dir, "dir");
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark resourceWatermark = this;
            String[] list = dir.list();
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(list != null ? list.length : -1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    public static /* synthetic */ List threadNames$default(ResourceWatermark resourceWatermark, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            file = new File("/proc/self/task");
        }
        return resourceWatermark.threadNames(file);
    }

    public final List<String> threadNames(File taskDir) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(taskDir, "taskDir");
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark resourceWatermark = this;
            objM13175constructorimpl = Result.m13175constructorimpl(taskDir.list());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String[] tids = (String[]) objM13175constructorimpl;
        if (tids == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList out = new ArrayList(Math.min(tids.length, 8192));
        for (String tid : tids) {
            if (out.size() >= 8192) {
                break;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ResourceWatermark resourceWatermark2 = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl(StringsKt.trim((CharSequence) FilesKt.readText$default(new File(taskDir, tid + "/comm"), null, 1, null)).toString());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            String name = (String) objM13175constructorimpl2;
            if (name != null) {
                out.add(name);
            }
        }
        return out;
    }

    public final String nameKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strReplace = DIGITS.replace(StringsKt.trim((CharSequence) name).toString(), "#");
        if (strReplace.length() == 0) {
            strReplace = "(empty)";
        }
        return strReplace;
    }

    public static /* synthetic */ String breakdown$default(ResourceWatermark resourceWatermark, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 15;
        }
        return resourceWatermark.breakdown(list, i);
    }

    public final String breakdown(List<String> names, int topN) {
        int rest;
        Intrinsics.checkNotNullParameter(names, "names");
        if (names.isEmpty()) {
            return "(unavailable)";
        }
        HashMap counts = new HashMap();
        Iterator<String> it = names.iterator();
        while (true) {
            rest = 0;
            if (!it.hasNext()) {
                break;
            }
            String n = it.next();
            String k = nameKey(n);
            HashMap map = counts;
            Integer num = (Integer) counts.get(k);
            if (num != null) {
                rest = num.intValue();
            }
            map.put(k, Integer.valueOf(rest + 1));
        }
        Set setEntrySet = counts.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.diagnostics.ResourceWatermark$breakdown$$inlined$compareByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it2 = (Map.Entry) t2;
                Comparable comparable = (Comparable) it2.getValue();
                Map.Entry it3 = (Map.Entry) t;
                return ComparisonsKt.compareValues(comparable, (Comparable) it3.getValue());
            }
        };
        List sorted = CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: com.openminis.app.diagnostics.ResourceWatermark$breakdown$$inlined$thenBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Map.Entry it2 = (Map.Entry) t;
                Comparable comparable = (Comparable) it2.getKey();
                Map.Entry it3 = (Map.Entry) t2;
                return ComparisonsKt.compareValues(comparable, (Comparable) it3.getKey());
            }
        });
        String shown = CollectionsKt.joinToString$default(CollectionsKt.take(sorted, topN), ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.diagnostics.ResourceWatermark$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResourceWatermark.breakdown$lambda$10((Map.Entry) obj);
            }
        }, 30, null);
        for (Map.Entry it2 : CollectionsKt.drop(sorted, topN)) {
            Object value = it2.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            rest += ((Number) value).intValue();
        }
        return rest > 0 ? shown + ",other:" + rest : shown;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence breakdown$lambda$10(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + ":" + it.getValue();
    }

    public static /* synthetic */ String mapsBreakdown$default(ResourceWatermark resourceWatermark, File file, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            file = new File("/proc/self/maps");
        }
        if ((i2 & 2) != 0) {
            i = 15;
        }
        return resourceWatermark.mapsBreakdown(file, i);
    }

    public final String mapsBreakdown(File file, int topN) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark $this$mapsBreakdown_u24lambda_u2413 = this;
            ArrayList names = new ArrayList();
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
            Reader $this$useLines$iv = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            BufferedReader bufferedReader = $this$useLines$iv instanceof BufferedReader ? (BufferedReader) $this$useLines$iv : new BufferedReader($this$useLines$iv, 8192);
            try {
                try {
                    BufferedReader it$iv = bufferedReader;
                    for (String line : TextStreamsKt.lineSequence(it$iv)) {
                        if (names.size() >= 70000) {
                            break;
                        }
                        names.add($this$mapsBreakdown_u24lambda_u2413.mapName$app_githubDebug(line));
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedReader, null);
                    objM13175constructorimpl = Result.m13175constructorimpl($this$mapsBreakdown_u24lambda_u2413.breakdown(names, topN));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = "(unavailable)";
                }
                return (String) objM13175constructorimpl;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final String mapName$app_githubDebug(String line) {
        String name;
        String rest;
        Intrinsics.checkNotNullParameter(line, "line");
        int field = 0;
        int i = 0;
        while (i < line.length() && field < 5) {
            while (i < line.length() && line.charAt(i) != ' ') {
                i++;
            }
            while (i < line.length() && line.charAt(i) == ' ') {
                i++;
            }
            field++;
        }
        if (field < 5 || i >= line.length()) {
            name = "[anon]";
        } else {
            String strSubstring = line.substring(i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            name = StringsKt.trim((CharSequence) strSubstring).toString();
        }
        int dataDir = StringsKt.indexOf$default((CharSequence) name, "/com.omegabot.app/", 0, false, 6, (Object) null);
        if (dataDir >= 0 && StringsKt.startsWith$default(name, "/data/", false, 2, (Object) null)) {
            String rest2 = name.substring(dataDir + 16 + 2);
            Intrinsics.checkNotNullExpressionValue(rest2, "substring(...)");
            rest = "<app>/" + StringsKt.substringBefore$default(rest2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        } else {
            rest = name;
        }
        return nameKey(rest);
    }

    /* JADX INFO: compiled from: ResourceWatermark.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/diagnostics/ResourceWatermark$AlertGate;", "", "threadAlert", "", "mapsAlert", "minIntervalMs", "", "<init>", "(IIJ)V", "armed", "", "lastAtMs", "lastThreads", "lastMaps", "shouldReport", "s", "Lcom/openminis/app/diagnostics/ResourceWatermark$Sample;", "nowMs", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AlertGate {
        public static final int $stable = 8;
        private boolean armed;
        private long lastAtMs;
        private int lastMaps;
        private int lastThreads;
        private final int mapsAlert;
        private final long minIntervalMs;
        private final int threadAlert;

        public AlertGate() {
            this(0, 0, 0L, 7, null);
        }

        public AlertGate(int threadAlert, int mapsAlert, long minIntervalMs) {
            this.threadAlert = threadAlert;
            this.mapsAlert = mapsAlert;
            this.minIntervalMs = minIntervalMs;
            this.armed = true;
        }

        public /* synthetic */ AlertGate(int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 400 : i, (i3 & 2) != 0 ? 30000 : i2, (i3 & 4) != 0 ? 300000L : j);
        }

        public final boolean shouldReport(Sample s, long nowMs) {
            Intrinsics.checkNotNullParameter(s, "s");
            boolean z = true;
            boolean over = s.getThreads() > this.threadAlert || s.getMaps() > this.mapsAlert;
            if (!over) {
                if (s.getThreads() < ((double) this.threadAlert) * 0.8d && s.getMaps() < ((double) this.mapsAlert) * 0.8d) {
                    this.armed = true;
                }
                return false;
            }
            if (!this.armed) {
                if (nowMs - this.lastAtMs < this.minIntervalMs) {
                    z = false;
                } else if (s.getThreads() < ((double) this.lastThreads) * 1.25d && s.getMaps() < ((double) this.lastMaps) * 1.25d) {
                    z = false;
                }
            }
            boolean report = z;
            if (report) {
                this.armed = false;
                this.lastAtMs = nowMs;
                this.lastThreads = s.getThreads();
                this.lastMaps = s.getMaps();
            }
            return report;
        }
    }

    public final File watermarkFile(File filesDir, int pid) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        return new File(new File(filesDir, WATERMARK_DIR), WATERMARK_PREFIX + pid + ".txt");
    }

    public final void writeWatermark(File filesDir, int pid, String text) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark $this$writeWatermark_u24lambda_u2414 = this;
            File f = $this$writeWatermark_u24lambda_u2414.watermarkFile(filesDir, pid);
            File parentFile = f.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File tmp = new File(f.getParentFile(), f.getName() + ".tmp");
            FilesKt.writeText$default(tmp, text, null, 2, null);
            if (!tmp.renameTo(f)) {
                f.delete();
                tmp.renameTo(f);
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Pair<String, Long> readWatermark(File filesDir, int pid) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark $this$readWatermark_u24lambda_u2415 = this;
            File f = $this$readWatermark_u24lambda_u2415.watermarkFile(filesDir, pid);
            objM13175constructorimpl = Result.m13175constructorimpl(!f.isFile() ? null : TuplesKt.to(FilesKt.readText$default(f, null, 1, null), Long.valueOf(f.lastModified())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Pair) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public static /* synthetic */ void pruneWatermarks$default(ResourceWatermark resourceWatermark, File file, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 8;
        }
        resourceWatermark.pruneWatermarks(file, i, i2);
    }

    public final void pruneWatermarks(File filesDir, int ownPid, int keep) {
        Unit unit;
        List listSortedWith;
        Iterable iterableDrop;
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        try {
            Result.Companion companion = Result.INSTANCE;
            ResourceWatermark $this$pruneWatermarks_u24lambda_u2419 = this;
            final String own = $this$pruneWatermarks_u24lambda_u2419.watermarkFile(filesDir, ownPid).getName();
            Object[] $this$sortedByDescending$iv = new File(filesDir, WATERMARK_DIR).listFiles(new FileFilter() { // from class: com.openminis.app.diagnostics.ResourceWatermark$$ExternalSyntheticLambda0
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return ResourceWatermark.pruneWatermarks$lambda$19$lambda$16(own, file);
                }
            });
            if ($this$sortedByDescending$iv == null || (listSortedWith = ArraysKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.diagnostics.ResourceWatermark$pruneWatermarks$lambda$19$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    File it = (File) t2;
                    File it2 = (File) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it.lastModified()), Long.valueOf(it2.lastModified()));
                }
            })) == null || (iterableDrop = CollectionsKt.drop(listSortedWith, keep)) == null) {
                unit = null;
            } else {
                Iterable $this$forEach$iv = iterableDrop;
                for (Object element$iv : $this$forEach$iv) {
                    File it = (File) element$iv;
                    it.delete();
                }
                unit = Unit.INSTANCE;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pruneWatermarks$lambda$19$lambda$16(String $own, File f) {
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.startsWith$default(name, WATERMARK_PREFIX, false, 2, (Object) null) && !Intrinsics.areEqual(f.getName(), $own);
    }
}

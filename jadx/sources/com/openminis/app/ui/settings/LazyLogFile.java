package com.openminis.app.ui.settings;

import com.mibot.core.cap.phone.AppAfterTask;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: LogManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/settings/LazyLogFile;", "", "raf", "Ljava/io/RandomAccessFile;", "lineOffsets", "", "<init>", "(Ljava/io/RandomAccessFile;[J)V", "getLineOffsets", "()[J", "lineCount", "", "getLineCount", "()I", "readLine", "", "index", AppAfterTask.CLOSE, "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class LazyLogFile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long[] lineOffsets;
    private final RandomAccessFile raf;

    public /* synthetic */ LazyLogFile(RandomAccessFile randomAccessFile, long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(randomAccessFile, jArr);
    }

    private LazyLogFile(RandomAccessFile raf, long[] lineOffsets) {
        this.raf = raf;
        this.lineOffsets = lineOffsets;
    }

    public final long[] getLineOffsets() {
        return this.lineOffsets;
    }

    public final int getLineCount() {
        return this.lineOffsets.length;
    }

    public final synchronized String readLine(int index) {
        boolean z;
        String string;
        if (index >= 0) {
            try {
                z = index < getLineCount();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        if (!z) {
            return "";
        }
        try {
            this.raf.seek(this.lineOffsets[index]);
            byte[] buf = new byte[8192];
            StringBuilder sb = new StringBuilder();
            while (true) {
                int n = this.raf.read(buf);
                if (n <= 0) {
                    break;
                }
                boolean done = false;
                for (int i = 0; i < n; i++) {
                    if (buf[i] == 10) {
                        sb.append(new String(buf, 0, i, Charsets.UTF_8));
                        done = true;
                        break;
                    }
                }
                if (done) {
                    break;
                }
                sb.append(new String(buf, 0, n, Charsets.UTF_8));
            }
            string = sb.toString();
            Intrinsics.checkNotNull(string);
        } catch (Exception e) {
            string = "";
        }
        return string;
    }

    public final void close() {
        try {
            this.raf.close();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: compiled from: LogManagementScreen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/settings/LazyLogFile$Companion;", "", "<init>", "()V", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/openminis/app/ui/settings/LazyLogFile;", "file", "Ljava/io/File;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LazyLogFile open(File file) throws IOException {
            long[] arr;
            Intrinsics.checkNotNullParameter(file, "file");
            RandomAccessFile raf = new RandomAccessFile(file, "r");
            List offsets = CollectionsKt.mutableListOf(0L);
            byte[] buf = new byte[65536];
            long pos = 0;
            while (true) {
                int n = raf.read(buf);
                if (n <= 0) {
                    break;
                }
                for (int i = 0; i < n; i++) {
                    if (buf[i] == 10) {
                        offsets.add(Long.valueOf(((long) i) + pos + 1));
                    }
                }
                pos += (long) n;
            }
            if (offsets.size() > 1 && ((Number) CollectionsKt.last(offsets)).longValue() >= raf.length()) {
                arr = CollectionsKt.toLongArray(CollectionsKt.dropLast(offsets, 1));
            } else {
                arr = CollectionsKt.toLongArray(offsets);
            }
            raf.seek(0L);
            return new LazyLogFile(raf, arr, null);
        }
    }
}

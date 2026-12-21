package com.openminis.app.backup.remote;

import android.content.Context;
import androidx.autofill.HintConstants;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.logging.AppLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: RcloneChunkedUpload.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 92\u00020\u0001:\u00073456789B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JH\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012JJ\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u0012H\u0002J\u001e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001a2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0018\u0010\u001d\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0016\u0010\u001f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\rJ\u0016\u0010\u001f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"J\u0018\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0002J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\rJ\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0'2\u0006\u0010\n\u001a\u00020\u000bJ@\u0010*\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010-2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012H\u0002J.\u0010.\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010+\u001a\u00020\t2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012H\u0002JB\u0010/\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012J\u0019\u00100\u001a\u0004\u0018\u00010\u001a2\b\u00101\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u00102R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneChunkedUpload;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "upload", "", "packageFile", "Ljava/io/File;", "remote", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "backupId", "", "isCancelled", "Lkotlin/Function0;", "", "onProgress", "Lkotlin/Function1;", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$Progress;", "runCopyJob", "srcFs", "srcRemote", "dstFs", "dstRemote", "onBytes", "", "pauseCancellably", "ms", "sweepAbandonedPartials", "keeping", "deletePackage", "packageName", "pkg", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemotePackage;", "remoteSize", "fs", "path", "listDirectory", "", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemoteEntry;", "listPackages", "downloadWholeFile", "destination", "cancelFlag", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$CancelFlag;", "verifyDownload", "download", "parseTime", "s", "(Ljava/lang/String;)Ljava/lang/Long;", "Progress", "CancelFlag", "UploadException", "CancelledException", "RemotePackage", "RemoteEntry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RcloneChunkedUpload {
    private static final int MAX_STATUS_MISSES = 40;
    public static final String PARTIAL_SUFFIX = "partial";
    public static final String PARTS_DIR = ".minis-parts";
    private static final long POLL_INTERVAL_MS = 250;
    private static final double RATE_ALPHA = 0.3d;
    public static final long RETRY_BACKOFF_MS = 3000;
    private static final String TAG = "Rclone";
    private final Context context;
    public static final int $stable = 8;
    private static final List<String> TIME_PATTERNS = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSSXXX", "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", "yyyy-MM-dd'T'HH:mm:ssXXX"});

    public RcloneChunkedUpload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: RcloneChunkedUpload.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneChunkedUpload$Progress;", "", "bytesSent", "", "totalBytes", "bytesPerSecond", "", "<init>", "(JJD)V", "getBytesSent", "()J", "getTotalBytes", "getBytesPerSecond", "()D", "fraction", "getFraction", "secondsRemaining", "getSecondsRemaining", "()Ljava/lang/Long;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Progress {
        public static final int $stable = 0;
        private final double bytesPerSecond;
        private final long bytesSent;
        private final long totalBytes;

        public static /* synthetic */ Progress copy$default(Progress progress, long j, long j2, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                j = progress.bytesSent;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = progress.totalBytes;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                d = progress.bytesPerSecond;
            }
            return progress.copy(j3, j4, d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getBytesSent() {
            return this.bytesSent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getBytesPerSecond() {
            return this.bytesPerSecond;
        }

        public final Progress copy(long bytesSent, long totalBytes, double bytesPerSecond) {
            return new Progress(bytesSent, totalBytes, bytesPerSecond);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) other;
            return this.bytesSent == progress.bytesSent && this.totalBytes == progress.totalBytes && Double.compare(this.bytesPerSecond, progress.bytesPerSecond) == 0;
        }

        public int hashCode() {
            return (((Long.hashCode(this.bytesSent) * 31) + Long.hashCode(this.totalBytes)) * 31) + Double.hashCode(this.bytesPerSecond);
        }

        public String toString() {
            return "Progress(bytesSent=" + this.bytesSent + ", totalBytes=" + this.totalBytes + ", bytesPerSecond=" + this.bytesPerSecond + ")";
        }

        public Progress(long bytesSent, long totalBytes, double bytesPerSecond) {
            this.bytesSent = bytesSent;
            this.totalBytes = totalBytes;
            this.bytesPerSecond = bytesPerSecond;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Progress(long j, long j2, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            double d2;
            if ((i & 4) == 0) {
                d2 = d;
            } else {
                d2 = 0.0d;
            }
            this(j, j2, d2);
        }

        public final long getBytesSent() {
            return this.bytesSent;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final double getBytesPerSecond() {
            return this.bytesPerSecond;
        }

        public final double getFraction() {
            if (this.totalBytes > 0) {
                return this.bytesSent / this.totalBytes;
            }
            return 0.0d;
        }

        public final Long getSecondsRemaining() {
            if (this.bytesPerSecond <= 0.0d || this.totalBytes <= 0) {
                return null;
            }
            long left = this.totalBytes - this.bytesSent;
            if (left <= 0) {
                return 0L;
            }
            return Long.valueOf((long) (left / this.bytesPerSecond));
        }
    }

    /* JADX INFO: compiled from: RcloneChunkedUpload.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneChunkedUpload$CancelFlag;", "", "<init>", "()V", RemoteStatus.CANCELLED, "", "cancel", "", "isCancelled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CancelFlag {
        public static final int $stable = 8;
        private volatile boolean cancelled;

        public final void cancel() {
            this.cancelled = true;
        }

        /* JADX INFO: renamed from: isCancelled, reason: from getter */
        public final boolean getCancelled() {
            return this.cancelled;
        }
    }

    /* JADX INFO: compiled from: RcloneChunkedUpload.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneChunkedUpload$UploadException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UploadException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UploadException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: RcloneChunkedUpload.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneChunkedUpload$CancelledException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CancelledException extends Exception {
        public static final int $stable = 0;

        public CancelledException() {
            super("Upload cancelled.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean upload$lambda$0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0094  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5 A[Catch: Exception -> 0x0183, TRY_LEAVE, TryCatch #5 {Exception -> 0x0183, blocks: (B:26:0x00bd, B:28:0x00c5), top: B:89:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fd A[Catch: Exception -> 0x0181, TryCatch #7 {Exception -> 0x0181, blocks: (B:30:0x00eb, B:32:0x00fd, B:33:0x0111, B:37:0x012b, B:41:0x0155, B:42:0x0180), top: B:93:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0155 A[SYNTHETIC] */
    public final void upload(File packageFile, RcloneRemoteStore.Remote remote, String backupId, Function0<Boolean> isCancelled, final Function1<? super Progress, Unit> onProgress) {
        String message;
        String str;
        String partial;
        String fs;
        String name;
        String str2;
        int attempt;
        long size;
        String fs2;
        String fs3;
        String absolutePath;
        String str3;
        String partial2;
        String fs4;
        long uploaded;
        Function0<Boolean> isCancelled2 = isCancelled;
        Intrinsics.checkNotNullParameter(packageFile, "packageFile");
        String str4 = "remote";
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(backupId, "backupId");
        Intrinsics.checkNotNullParameter(isCancelled2, "isCancelled");
        if (!packageFile.exists()) {
            throw new UploadException("Couldn't read the backup file.");
        }
        final long size2 = packageFile.length();
        String name2 = packageFile.getName();
        String fs5 = remote.getFsSpec();
        String partial3 = remote.join(name2 + ".partial");
        Intrinsics.checkNotNull(name2);
        String partial4 = remote.join(name2);
        sweepAbandonedPartials(remote, partial3);
        int attempt2 = 1;
        Exception lastError = null;
        while (attempt2 < 3) {
            if (isCancelled.invoke().booleanValue()) {
                throw new CancelledException();
            }
            if (attempt2 > 1) {
                pauseCancellably(3000L, isCancelled2);
            }
            try {
                File parentFile = packageFile.getParentFile();
                if (parentFile != null) {
                    try {
                        absolutePath = parentFile.getAbsolutePath();
                        if (absolutePath == null) {
                            absolutePath = "";
                        }
                        attempt = attempt2;
                        str3 = partial4;
                        partial2 = partial3;
                        fs4 = fs5;
                        name = name2;
                        str2 = str4;
                        size = size2;
                        try {
                            runCopyJob(absolutePath, name2, fs5, partial2, isCancelled, new Function1() { // from class: com.openminis.app.backup.remote.RcloneChunkedUpload$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RcloneChunkedUpload.upload$lambda$1(onProgress, size2, ((Long) obj).longValue());
                                }
                            });
                            partial = partial2;
                            fs = fs4;
                            try {
                                uploaded = remoteSize(fs, partial);
                                if (uploaded == size) {
                                    throw new UploadException("Upload verification failed: the server has " + uploaded + " bytes but the backup is " + size + " bytes.");
                                }
                                RcloneBridge rcloneBridge = RcloneBridge.INSTANCE;
                                Pair[] pairArr = new Pair[4];
                                pairArr[0] = TuplesKt.to("srcFs", fs);
                                pairArr[1] = TuplesKt.to("srcRemote", partial);
                                pairArr[2] = TuplesKt.to("dstFs", fs);
                                str = str3;
                                try {
                                    pairArr[3] = TuplesKt.to("dstRemote", str);
                                    rcloneBridge.rpc("operations/movefile", MapsKt.mapOf(pairArr));
                                    if (onProgress != null) {
                                        onProgress.invoke(new Progress(size, size, 0.0d, 4, null));
                                    }
                                    try {
                                        AppLogger.INSTANCE.info(TAG, "[Rclone] uploaded " + name + " (" + size + " bytes, verified) -> " + remote.getName() + ", attempt " + attempt);
                                        return;
                                    } catch (Exception e) {
                                        e = e;
                                        name = name;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str = str3;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str = str3;
                            partial = partial2;
                            fs = fs4;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str = partial4;
                        partial = partial3;
                        fs = fs5;
                        name = name2;
                        str2 = str4;
                        attempt = attempt2;
                        size = size2;
                    }
                } else {
                    absolutePath = "";
                    attempt = attempt2;
                    str3 = partial4;
                    partial2 = partial3;
                    fs4 = fs5;
                    name = name2;
                    str2 = str4;
                    size = size2;
                    runCopyJob(absolutePath, name2, fs5, partial2, isCancelled, new Function1() { // from class: com.openminis.app.backup.remote.RcloneChunkedUpload$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RcloneChunkedUpload.upload$lambda$1(onProgress, size2, ((Long) obj).longValue());
                        }
                    });
                    partial = partial2;
                    fs = fs4;
                    uploaded = remoteSize(fs, partial);
                    if (uploaded == size) {
                        throw new UploadException("Upload verification failed: the server has " + uploaded + " bytes but the backup is " + size + " bytes.");
                    }
                    RcloneBridge rcloneBridge2 = RcloneBridge.INSTANCE;
                    Pair[] pairArr2 = new Pair[4];
                    pairArr2[0] = TuplesKt.to("srcFs", fs);
                    pairArr2[1] = TuplesKt.to("srcRemote", partial);
                    pairArr2[2] = TuplesKt.to("dstFs", fs);
                    str = str3;
                    pairArr2[3] = TuplesKt.to("dstRemote", str);
                    rcloneBridge2.rpc("operations/movefile", MapsKt.mapOf(pairArr2));
                    if (onProgress != null) {
                        onProgress.invoke(new Progress(size, size, 0.0d, 4, null));
                    }
                    AppLogger.INSTANCE.info(TAG, "[Rclone] uploaded " + name + " (" + size + " bytes, verified) -> " + remote.getName() + ", attempt " + attempt);
                    return;
                }
            } catch (Exception e6) {
                e = e6;
                str = partial4;
                partial = partial3;
                fs = fs5;
                name = name2;
                str2 = str4;
                attempt = attempt2;
                size = size2;
            }
            Exception e7 = e;
            lastError = e7;
            try {
                Result.Companion companion = Result.INSTANCE;
                RcloneBridge rcloneBridge3 = RcloneBridge.INSTANCE;
                Pair[] pairArr3 = new Pair[2];
                pairArr3[0] = TuplesKt.to("fs", fs);
                fs2 = fs;
                fs3 = str2;
                try {
                    pairArr3[1] = TuplesKt.to(fs3, partial);
                    Result.m13175constructorimpl(rcloneBridge3.rpc("operations/deletefile", MapsKt.mapOf(pairArr3)));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                fs2 = fs;
                fs3 = str2;
            }
            if ((e7 instanceof CancelledException) || isCancelled.invoke().booleanValue()) {
                AppLogger.INSTANCE.info(TAG, "[Rclone] upload to '" + remote.getName() + "' stopped on attempt " + attempt);
                throw new CancelledException();
            }
            AppLogger.INSTANCE.warning(TAG, "[Rclone] upload attempt " + attempt + " to '" + remote.getName() + "' failed: " + e7.getMessage());
            int i = attempt + 1;
            isCancelled2 = isCancelled;
            partial3 = partial;
            partial4 = str;
            size2 = size;
            fs5 = fs2;
            name2 = name;
            str4 = fs3;
            attempt2 = i;
        }
        if (lastError == null || (message = lastError.getMessage()) == null) {
            message = "The remote rejected the upload.";
        }
        throw new UploadException(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit upload$lambda$1(Function1 $onProgress, long $size, long moved) {
        if ($onProgress != null) {
            $onProgress.invoke(new Progress(Math.min(moved, $size), $size, 0.0d, 4, null));
        }
        return Unit.INSTANCE;
    }

    private final void runCopyJob(String srcFs, String srcRemote, String dstFs, String dstRemote, Function0<Boolean> isCancelled, Function1<? super Long, Unit> onBytes) throws CancelledException, InterruptedException, UploadException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("srcFs", srcFs), TuplesKt.to("srcRemote", srcRemote), TuplesKt.to("dstFs", dstFs), TuplesKt.to("dstRemote", dstRemote));
        String group = "backup-" + UUID.randomUUID();
        int jobId = RcloneBridge.INSTANCE.rpc("operations/copyfile", MapsKt.plus(mapMapOf, MapsKt.mapOf(TuplesKt.to("_async", true), TuplesKt.to("_group", group)))).optInt("jobid", -1);
        if (jobId < 0) {
            AppLogger.INSTANCE.error(TAG, "[Rclone] copyfile returned no jobid; falling back to a blocking upload");
            RcloneBridge.INSTANCE.rpc("operations/copyfile", mapMapOf);
            return;
        }
        boolean stopSent = false;
        int statusMisses = 0;
        while (true) {
            Thread.sleep(250L);
            if (!stopSent && isCancelled.invoke().booleanValue()) {
                stopSent = true;
                AppLogger.INSTANCE.info(TAG, "[Rclone] stop requested; stopping upload job " + jobId);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    RcloneChunkedUpload rcloneChunkedUpload = this;
                    Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("job/stop", MapsKt.mapOf(TuplesKt.to("jobid", Integer.valueOf(jobId)))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                stopSent = stopSent;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                RcloneChunkedUpload rcloneChunkedUpload2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("job/status", MapsKt.mapOf(TuplesKt.to("jobid", Integer.valueOf(jobId)))));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONObject status = (JSONObject) objM13175constructorimpl;
            if (status == null) {
                statusMisses++;
                if (statusMisses >= 40) {
                    throw new UploadException("Lost track of the upload.");
                }
            } else {
                statusMisses = 0;
                if (status.optBoolean("finished")) {
                    if (stopSent) {
                        throw new CancelledException();
                    }
                    String error = status.optString("error");
                    if (error == null) {
                        error = "";
                    }
                    if (error.length() > 0) {
                        throw new UploadException(error);
                    }
                    return;
                }
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    RcloneChunkedUpload rcloneChunkedUpload3 = this;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("core/stats", MapsKt.mapOf(TuplesKt.to("group", group))));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                JSONObject stats = (JSONObject) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
                onBytes.invoke(Long.valueOf(RangesKt.coerceAtLeast(stats != null ? stats.optLong("bytes") : 0L, 0L)));
                mapMapOf = mapMapOf;
            }
        }
    }

    private final void pauseCancellably(long ms, Function0<Boolean> isCancelled) throws CancelledException, InterruptedException {
        long until = System.currentTimeMillis() + ms;
        while (System.currentTimeMillis() < until) {
            if (isCancelled.invoke().booleanValue()) {
                throw new CancelledException();
            }
            Thread.sleep(RangesKt.coerceAtLeast(Math.min(100L, until - System.currentTimeMillis()), 1L));
        }
        if (isCancelled.invoke().booleanValue()) {
            throw new CancelledException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x011c A[SYNTHETIC] */
    private final void sweepAbandonedPartials(RcloneRemoteStore.Remote remote, String keeping) {
        Object objM13175constructorimpl;
        boolean z;
        int i;
        boolean z2;
        Object objM13175constructorimpl2;
        String fs = remote.getFsSpec();
        boolean z3 = false;
        int i2 = 2;
        boolean z4 = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneChunkedUpload rcloneChunkedUpload = this;
            objM13175constructorimpl = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", fs), TuplesKt.to("remote", remote.getListRoot()))).optJSONArray("list"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Object obj = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONArray jSONArray = (JSONArray) objM13175constructorimpl;
        if (jSONArray == null) {
            return;
        }
        JSONArray list = jSONArray;
        int length = list.length();
        int i3 = 0;
        long bytes = 0;
        int removed = 0;
        while (i3 < length) {
            JSONObject e = list.optJSONObject(i3);
            if (e == null) {
                z = z3;
                i = i2;
                z2 = z4;
                list = list;
            } else if (e.optBoolean("IsDir")) {
                z = z3;
                i = i2;
                z2 = z4;
                list = list;
            } else {
                String name = e.optString("Name");
                Intrinsics.checkNotNull(name);
                if (StringsKt.endsWith$default(name, ".partial", z3, i2, obj)) {
                    String path = remote.join(name);
                    if (Intrinsics.areEqual(path, keeping)) {
                        i = i2;
                        list = list;
                        z2 = true;
                        z = false;
                    } else {
                        bytes += e.optLong("Size");
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            RcloneChunkedUpload rcloneChunkedUpload2 = this;
                            try {
                                RcloneBridge rcloneBridge = RcloneBridge.INSTANCE;
                                list = list;
                                i = 2;
                                try {
                                    Pair[] pairArr = new Pair[2];
                                    z = false;
                                    try {
                                        pairArr[0] = TuplesKt.to("fs", fs);
                                        z2 = true;
                                        try {
                                            pairArr[1] = TuplesKt.to("remote", path);
                                            objM13175constructorimpl2 = Result.m13175constructorimpl(rcloneBridge.rpc("operations/deletefile", MapsKt.mapOf(pairArr)));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z2 = true;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z2 = true;
                                    z = false;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i = 2;
                                z2 = true;
                                z = false;
                                Result.Companion companion5 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                if (Result.m13182isSuccessimpl(objM13175constructorimpl2)) {
                                    removed++;
                                }
                                i3++;
                                i2 = i;
                                z4 = z2;
                                z3 = z;
                                list = list;
                                obj = null;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i = i2;
                        }
                        if (Result.m13182isSuccessimpl(objM13175constructorimpl2)) {
                            removed++;
                        }
                    }
                } else {
                    z = z3;
                    i = i2;
                    z2 = z4;
                    list = list;
                }
            }
            i3++;
            i2 = i;
            z4 = z2;
            z3 = z;
            list = list;
            obj = null;
        }
        if (removed > 0) {
            AppLogger.INSTANCE.info(TAG, "[Rclone] swept " + removed + " abandoned .partial upload(s) from '" + remote.getName() + "', freeing " + bytes + " bytes");
        }
    }

    public final void deletePackage(RcloneRemoteStore.Remote remote, String packageName) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        RcloneBridge.INSTANCE.rpc("operations/deletefile", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", remote.join(packageName))));
        AppLogger.INSTANCE.info(TAG, "[Rclone] deleted " + packageName + " from " + remote.getName());
    }

    public final void deletePackage(RcloneRemoteStore.Remote remote, RemotePackage pkg) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (!pkg.isChunked()) {
            RcloneBridge.INSTANCE.rpc("operations/deletefile", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", pkg.getKey())));
            AppLogger.INSTANCE.info(TAG, "[Rclone] deleted " + pkg.getKey() + " from " + remote.getName());
            return;
        }
        RcloneBridge.INSTANCE.rpc("operations/purge", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", pkg.getKey())));
        AppLogger.INSTANCE.info(TAG, "[Rclone] purged legacy parts dir " + pkg.getKey() + " (" + pkg.getPartCount() + " parts) from " + remote.getName());
    }

    private final long remoteSize(String fs, String path) throws UploadException {
        JSONObject item = RcloneBridge.INSTANCE.rpc("operations/stat", MapsKt.mapOf(TuplesKt.to("fs", fs), TuplesKt.to("remote", path))).optJSONObject("item");
        if (item == null) {
            throw new UploadException("Uploaded file not found on the server.");
        }
        return item.optLong("Size", -1L);
    }

    /* JADX INFO: compiled from: RcloneChunkedUpload.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JB\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\tHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018¨\u0006$"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemotePackage;", "", "key", "", "displayName", "size", "", "modified", "partCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;I)V", "getKey", "()Ljava/lang/String;", "getDisplayName", "getSize", "()J", "getModified", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPartCount", "()I", "isChunked", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;I)Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemotePackage;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RemotePackage {
        public static final int $stable = 0;
        private final String displayName;
        private final String key;
        private final Long modified;
        private final int partCount;
        private final long size;

        public static /* synthetic */ RemotePackage copy$default(RemotePackage remotePackage, String str, String str2, long j, Long l, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = remotePackage.key;
            }
            if ((i2 & 2) != 0) {
                str2 = remotePackage.displayName;
            }
            String str3 = str2;
            if ((i2 & 4) != 0) {
                j = remotePackage.size;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                l = remotePackage.modified;
            }
            Long l2 = l;
            if ((i2 & 16) != 0) {
                i = remotePackage.partCount;
            }
            return remotePackage.copy(str, str3, j2, l2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getModified() {
            return this.modified;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getPartCount() {
            return this.partCount;
        }

        public final RemotePackage copy(String key, String displayName, long size, Long modified, int partCount) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            return new RemotePackage(key, displayName, size, modified, partCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemotePackage)) {
                return false;
            }
            RemotePackage remotePackage = (RemotePackage) other;
            return Intrinsics.areEqual(this.key, remotePackage.key) && Intrinsics.areEqual(this.displayName, remotePackage.displayName) && this.size == remotePackage.size && Intrinsics.areEqual(this.modified, remotePackage.modified) && this.partCount == remotePackage.partCount;
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.displayName.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + (this.modified == null ? 0 : this.modified.hashCode())) * 31) + Integer.hashCode(this.partCount);
        }

        public String toString() {
            return "RemotePackage(key=" + this.key + ", displayName=" + this.displayName + ", size=" + this.size + ", modified=" + this.modified + ", partCount=" + this.partCount + ")";
        }

        public RemotePackage(String key, String displayName, long size, Long modified, int partCount) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.key = key;
            this.displayName = displayName;
            this.size = size;
            this.modified = modified;
            this.partCount = partCount;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final long getSize() {
            return this.size;
        }

        public final Long getModified() {
            return this.modified;
        }

        public final int getPartCount() {
            return this.partCount;
        }

        public final boolean isChunked() {
            return this.partCount > 1;
        }
    }

    /* JADX INFO: compiled from: RcloneChunkedUpload.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013JB\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemoteEntry;", "", "path", "", HintConstants.AUTOFILL_HINT_NAME, "isDirectory", "", "size", "", "modified", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/Long;)V", "getPath", "()Ljava/lang/String;", "getName", "()Z", "getSize", "()J", "getModified", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/Long;)Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemoteEntry;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RemoteEntry {
        public static final int $stable = 0;
        private final boolean isDirectory;
        private final Long modified;
        private final String name;
        private final String path;
        private final long size;

        public static /* synthetic */ RemoteEntry copy$default(RemoteEntry remoteEntry, String str, String str2, boolean z, long j, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = remoteEntry.path;
            }
            if ((i & 2) != 0) {
                str2 = remoteEntry.name;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                z = remoteEntry.isDirectory;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                j = remoteEntry.size;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                l = remoteEntry.modified;
            }
            return remoteEntry.copy(str, str3, z2, j2, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsDirectory() {
            return this.isDirectory;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getModified() {
            return this.modified;
        }

        public final RemoteEntry copy(String path, String name, boolean isDirectory, long size, Long modified) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(name, "name");
            return new RemoteEntry(path, name, isDirectory, size, modified);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoteEntry)) {
                return false;
            }
            RemoteEntry remoteEntry = (RemoteEntry) other;
            return Intrinsics.areEqual(this.path, remoteEntry.path) && Intrinsics.areEqual(this.name, remoteEntry.name) && this.isDirectory == remoteEntry.isDirectory && this.size == remoteEntry.size && Intrinsics.areEqual(this.modified, remoteEntry.modified);
        }

        public int hashCode() {
            return (((((((this.path.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isDirectory)) * 31) + Long.hashCode(this.size)) * 31) + (this.modified == null ? 0 : this.modified.hashCode());
        }

        public String toString() {
            return "RemoteEntry(path=" + this.path + ", name=" + this.name + ", isDirectory=" + this.isDirectory + ", size=" + this.size + ", modified=" + this.modified + ")";
        }

        public RemoteEntry(String path, String name, boolean isDirectory, long size, Long modified) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(name, "name");
            this.path = path;
            this.name = name;
            this.isDirectory = isDirectory;
            this.size = size;
            this.modified = modified;
        }

        public final String getPath() {
            return this.path;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean isDirectory() {
            return this.isDirectory;
        }

        public final long getSize() {
            return this.size;
        }

        public final Long getModified() {
            return this.modified;
        }
    }

    public final List<RemoteEntry> listDirectory(RcloneRemoteStore.Remote remote, String path) {
        JSONObject e;
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(path, "path");
        boolean z = true;
        String cleaned = StringsKt.trim(path, IOUtils.DIR_SEPARATOR_UNIX);
        JSONArray listing = RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", cleaned))).optJSONArray("list");
        List dirs = new ArrayList();
        List files = new ArrayList();
        int i = 0;
        int length = listing != null ? listing.length() : 0;
        while (i < length) {
            if (listing != null && (e = listing.optJSONObject(i)) != null) {
                String name = e.optString("Name");
                Intrinsics.checkNotNull(name);
                if (!(name.length() == 0 ? z : false) && !StringsKt.startsWith$default(name, ".", false, 2, (Object) null)) {
                    boolean isDir = e.optBoolean("IsDir");
                    String str = cleaned.length() == 0 ? z : false ? name : cleaned + "/" + name;
                    Intrinsics.checkNotNull(str);
                    RemoteEntry entry = new RemoteEntry(str, name, isDir, e.optLong("Size"), parseTime(e.optString("ModTime")));
                    if (!isDir) {
                        if (StringsKt.endsWith$default(name, ".minisbak", false, 2, (Object) null)) {
                            files.add(entry);
                        }
                    } else {
                        dirs.add(entry);
                    }
                }
            }
            i++;
            z = true;
        }
        final Comparator<String> case_insensitive_order = StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE);
        List listSortedWith = CollectionsKt.sortedWith(dirs, new Comparator() { // from class: com.openminis.app.backup.remote.RcloneChunkedUpload$listDirectory$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                RcloneChunkedUpload.RemoteEntry it = (RcloneChunkedUpload.RemoteEntry) t;
                RcloneChunkedUpload.RemoteEntry it2 = (RcloneChunkedUpload.RemoteEntry) t2;
                return case_insensitive_order.compare(it.getName(), it2.getName());
            }
        });
        List $this$sortedByDescending$iv = files;
        return CollectionsKt.plus((Collection) listSortedWith, CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.backup.remote.RcloneChunkedUpload$listDirectory$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                RcloneChunkedUpload.RemoteEntry it = (RcloneChunkedUpload.RemoteEntry) t2;
                Long modified = it.getModified();
                Long lValueOf = Long.valueOf(modified != null ? modified.longValue() : 0L);
                RcloneChunkedUpload.RemoteEntry it2 = (RcloneChunkedUpload.RemoteEntry) t;
                Long modified2 = it2.getModified();
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(modified2 != null ? modified2.longValue() : 0L));
            }
        }));
    }

    public final List<RemotePackage> listPackages(RcloneRemoteStore.Remote remote) {
        String str;
        Object objM13175constructorimpl;
        String str2;
        String partsRoot;
        JSONArray dirs;
        String str3;
        Object objM13175constructorimpl2;
        JSONArray root;
        int i;
        String str4 = "remote";
        Intrinsics.checkNotNullParameter(remote, "remote");
        List found = new ArrayList();
        JSONArray root2 = RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", remote.getListRoot()))).optJSONArray("list");
        int i2 = 0;
        int length = root2 != null ? root2.length() : 0;
        while (true) {
            str = "Name";
            if (i2 >= length) {
                break;
            }
            if (root2 != null) {
                JSONObject e = root2.optJSONObject(i2);
                if (e == null) {
                    root = root2;
                    i = length;
                } else {
                    String name = e.optString("Name");
                    if (e.optBoolean("IsDir")) {
                        root = root2;
                        i = length;
                    } else {
                        Intrinsics.checkNotNull(name);
                        root = root2;
                        i = length;
                        if (StringsKt.endsWith$default(name, ".minisbak", false, 2, (Object) null)) {
                            found.add(new RemotePackage(remote.join(name), name, e.optLong("Size"), parseTime(e.optString("ModTime")), 1));
                        }
                    }
                }
            } else {
                root = root2;
                i = length;
            }
            i2++;
            length = i;
            root2 = root;
        }
        String partsRoot2 = remote.join(PARTS_DIR);
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneChunkedUpload rcloneChunkedUpload = this;
            objM13175constructorimpl = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", partsRoot2))).optJSONArray("list"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONArray dirs2 = (JSONArray) objM13175constructorimpl;
        int length2 = dirs2 != null ? dirs2.length() : 0;
        int i3 = 0;
        while (i3 < length2) {
            if (dirs2 != null) {
                JSONObject d = dirs2.optJSONObject(i3);
                if (d == null) {
                    str2 = str4;
                    partsRoot = partsRoot2;
                    dirs = dirs2;
                    str3 = str;
                } else if (d.optBoolean("IsDir")) {
                    dirs = dirs2;
                    String backupId = d.optString(str);
                    String dir = partsRoot2 + "/" + backupId;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        RcloneChunkedUpload rcloneChunkedUpload2 = this;
                        RcloneBridge rcloneBridge = RcloneBridge.INSTANCE;
                        partsRoot = partsRoot2;
                        str3 = str;
                        try {
                            Pair[] pairArr = new Pair[2];
                            pairArr[0] = TuplesKt.to("fs", remote.getFsSpec());
                            try {
                                pairArr[1] = TuplesKt.to(str4, dir);
                                objM13175constructorimpl2 = Result.m13175constructorimpl(rcloneBridge.rpc("operations/list", MapsKt.mapOf(pairArr)).optJSONArray("list"));
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion4 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        partsRoot = partsRoot2;
                        str3 = str;
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = null;
                    }
                    JSONArray parts = (JSONArray) objM13175constructorimpl2;
                    if (parts == null) {
                        str2 = str4;
                    } else if (parts.length() == 0) {
                        str2 = str4;
                    } else {
                        long total = 0;
                        int j = 0;
                        int length3 = parts.length();
                        while (j < length3) {
                            String str5 = str4;
                            JSONObject jSONObjectOptJSONObject = parts.optJSONObject(j);
                            total += jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("Size") : 0L;
                            j++;
                            str4 = str5;
                        }
                        str2 = str4;
                        Intrinsics.checkNotNull(backupId);
                        JSONObject jSONObjectOptJSONObject2 = parts.optJSONObject(0);
                        found.add(new RemotePackage(dir, backupId, total, parseTime(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("ModTime") : null), parts.length()));
                    }
                } else {
                    str2 = str4;
                    partsRoot = partsRoot2;
                    dirs = dirs2;
                    str3 = str;
                }
            } else {
                str2 = str4;
                partsRoot = partsRoot2;
                dirs = dirs2;
                str3 = str;
            }
            i3++;
            str = str3;
            dirs2 = dirs;
            partsRoot2 = partsRoot;
            str4 = str2;
        }
        List $this$sortedByDescending$iv = found;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.backup.remote.RcloneChunkedUpload$listPackages$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                RcloneChunkedUpload.RemotePackage it = (RcloneChunkedUpload.RemotePackage) t2;
                Long modified = it.getModified();
                Long lValueOf = Long.valueOf(modified != null ? modified.longValue() : 0L);
                RcloneChunkedUpload.RemotePackage it2 = (RcloneChunkedUpload.RemotePackage) t;
                Long modified2 = it2.getModified();
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(modified2 != null ? modified2.longValue() : 0L));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:112:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0260 A[EDGE_INSN: B:116:0x0260->B:87:0x0260 BREAK  A[LOOP:0: B:12:0x00de->B:86:0x024d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:31:0x012c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0168  */
    /* JADX WARN: Code duplicated, block: B:43:0x016e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0175  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x0201  */
    /* JADX WARN: Code duplicated, block: B:76:0x021e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0227  */
    /* JADX WARN: Code duplicated, block: B:82:0x0239  */
    /* JADX WARN: Code duplicated, block: B:83:0x0240  */
    /* JADX WARN: Code duplicated, block: B:85:0x024b  */
    private final void downloadWholeFile(RemotePackage pkg, RcloneRemoteStore.Remote remote, File destination, CancelFlag cancelFlag, Function1<? super Progress, Unit> onProgress) throws CancelledException, InterruptedException, UploadException {
        String absolutePath;
        String fs;
        boolean cancelled;
        Object objM13175constructorimpl;
        JSONObject status;
        boolean zOptBoolean;
        boolean finished;
        String dstFs;
        Object objM13175constructorimpl2;
        Object obj;
        JSONObject stats;
        long jOptLong;
        long moved;
        double elapsed;
        double reported;
        double instant;
        Double dValueOf;
        double dDoubleValue;
        boolean z;
        RcloneChunkedUpload rcloneChunkedUpload = this;
        String fs2 = remote.getFsSpec();
        File parentFile = destination.getParentFile();
        if (parentFile == null || (absolutePath = parentFile.getAbsolutePath()) == null) {
            absolutePath = "";
        }
        String dstFs2 = absolutePath;
        String group = "restore-" + UUID.randomUUID();
        JSONObject started = RcloneBridge.INSTANCE.rpc("operations/copyfile", MapsKt.mapOf(TuplesKt.to("srcFs", fs2), TuplesKt.to("srcRemote", pkg.getKey()), TuplesKt.to("dstFs", dstFs2), TuplesKt.to("dstRemote", destination.getName()), TuplesKt.to("_async", true), TuplesKt.to("_group", group)));
        String str = "jobid";
        int jobId = started.optInt("jobid", -1);
        if (jobId < 0) {
            AppLogger.INSTANCE.error(TAG, "[Rclone] copyfile returned no jobid; falling back to blocking copy");
            RcloneBridge.INSTANCE.rpc("operations/copyfile", MapsKt.mapOf(TuplesKt.to("srcFs", fs2), TuplesKt.to("srcRemote", pkg.getKey()), TuplesKt.to("dstFs", dstFs2), TuplesKt.to("dstRemote", destination.getName())));
            rcloneChunkedUpload.verifyDownload(pkg, destination, onProgress);
            return;
        }
        boolean cancelled2 = false;
        long lastBytes = 0;
        long lastTick = System.currentTimeMillis();
        Double smoothed = null;
        while (true) {
            Thread.sleep(250L);
            try {
                if (!cancelled2) {
                    if (cancelFlag != null) {
                        fs = fs2;
                        z = cancelFlag.getCancelled();
                        if (z) {
                            cancelled = true;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                started = started;
                                try {
                                    Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("job/stop", MapsKt.mapOf(TuplesKt.to(str, Integer.valueOf(jobId)))));
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                started = started;
                            }
                        }
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("job/status", MapsKt.mapOf(TuplesKt.to(str, Integer.valueOf(jobId)))));
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        status = (JSONObject) objM13175constructorimpl;
                        if (status != null) {
                            zOptBoolean = status.optBoolean("finished");
                        } else {
                            zOptBoolean = false;
                        }
                        finished = zOptBoolean;
                        if (finished) {
                            break;
                        }
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            dstFs = dstFs2;
                            try {
                                objM13175constructorimpl2 = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("core/stats", MapsKt.mapOf(TuplesKt.to("group", group))));
                            } catch (Throwable th3) {
                                th = th3;
                                Result.Companion companion5 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            dstFs = dstFs2;
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            obj = null;
                        } else {
                            obj = objM13175constructorimpl2;
                        }
                        stats = (JSONObject) obj;
                        if (stats != null) {
                            jOptLong = stats.optLong("bytes");
                        } else {
                            jOptLong = 0;
                        }
                        moved = RangesKt.coerceAtLeast(jOptLong, 0L);
                        long now = System.currentTimeMillis();
                        String str2 = str;
                        boolean cancelled3 = cancelled;
                        elapsed = (now - lastTick) / 1000.0d;
                        if (stats != null) {
                            reported = stats.optDouble("speed", 0.0d);
                        } else {
                            reported = 0.0d;
                        }
                        if (reported > 0.0d) {
                            smoothed = Double.valueOf(reported);
                        } else if (elapsed > 0.0d) {
                            instant = (moved - lastBytes) / elapsed;
                            if (smoothed != null) {
                                double it = smoothed.doubleValue();
                                dValueOf = Double.valueOf((0.7d * it) + (0.3d * instant));
                            } else {
                                dValueOf = Double.valueOf(instant);
                            }
                            smoothed = dValueOf;
                        }
                        lastBytes = moved;
                        lastTick = now;
                        if (onProgress != null) {
                            long jMin = Math.min(moved, pkg.getSize());
                            long size = pkg.getSize();
                            if (smoothed != null) {
                                dDoubleValue = smoothed.doubleValue();
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            onProgress.invoke(new Progress(jMin, size, dDoubleValue));
                        }
                        rcloneChunkedUpload = this;
                        fs2 = fs;
                        str = str2;
                        started = started;
                        cancelled2 = cancelled3;
                        dstFs2 = dstFs;
                        group = group;
                    } else {
                        fs = fs2;
                    }
                    if (z) {
                        cancelled = true;
                        Result.Companion companion6 = Result.INSTANCE;
                        started = started;
                        Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("job/stop", MapsKt.mapOf(TuplesKt.to(str, Integer.valueOf(jobId)))));
                    }
                    Result.Companion companion7 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("job/status", MapsKt.mapOf(TuplesKt.to(str, Integer.valueOf(jobId)))));
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    status = (JSONObject) objM13175constructorimpl;
                    if (status != null) {
                        zOptBoolean = status.optBoolean("finished");
                    } else {
                        zOptBoolean = false;
                    }
                    finished = zOptBoolean;
                    if (finished) {
                        break;
                        break;
                    }
                    Result.Companion companion8 = Result.INSTANCE;
                    dstFs = dstFs2;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("core/stats", MapsKt.mapOf(TuplesKt.to("group", group))));
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        obj = null;
                    } else {
                        obj = objM13175constructorimpl2;
                    }
                    stats = (JSONObject) obj;
                    if (stats != null) {
                        jOptLong = stats.optLong("bytes");
                    } else {
                        jOptLong = 0;
                    }
                    moved = RangesKt.coerceAtLeast(jOptLong, 0L);
                    long now2 = System.currentTimeMillis();
                    String str3 = str;
                    boolean cancelled4 = cancelled;
                    elapsed = (now2 - lastTick) / 1000.0d;
                    if (stats != null) {
                        reported = stats.optDouble("speed", 0.0d);
                    } else {
                        reported = 0.0d;
                    }
                    if (reported > 0.0d) {
                        smoothed = Double.valueOf(reported);
                    } else if (elapsed > 0.0d) {
                        instant = (moved - lastBytes) / elapsed;
                        if (smoothed != null) {
                            double it2 = smoothed.doubleValue();
                            dValueOf = Double.valueOf((0.7d * it2) + (0.3d * instant));
                        } else {
                            dValueOf = Double.valueOf(instant);
                        }
                        smoothed = dValueOf;
                    }
                    lastBytes = moved;
                    lastTick = now2;
                    if (onProgress != null) {
                        long jMin2 = Math.min(moved, pkg.getSize());
                        long size2 = pkg.getSize();
                        if (smoothed != null) {
                            dDoubleValue = smoothed.doubleValue();
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        onProgress.invoke(new Progress(jMin2, size2, dDoubleValue));
                    }
                    rcloneChunkedUpload = this;
                    fs2 = fs;
                    str = str3;
                    started = started;
                    cancelled2 = cancelled4;
                    dstFs2 = dstFs;
                    group = group;
                } else {
                    fs = fs2;
                }
                Result.Companion companion9 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("job/status", MapsKt.mapOf(TuplesKt.to(str, Integer.valueOf(jobId)))));
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th5));
            }
            cancelled = cancelled2;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            status = (JSONObject) objM13175constructorimpl;
            if (status != null) {
                zOptBoolean = status.optBoolean("finished");
            } else {
                zOptBoolean = false;
            }
            finished = zOptBoolean;
            if (finished) {
                break;
                break;
            }
            Result.Companion companion11 = Result.INSTANCE;
            dstFs = dstFs2;
            objM13175constructorimpl2 = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("core/stats", MapsKt.mapOf(TuplesKt.to("group", group))));
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                obj = null;
            } else {
                obj = objM13175constructorimpl2;
            }
            stats = (JSONObject) obj;
            if (stats != null) {
                jOptLong = stats.optLong("bytes");
            } else {
                jOptLong = 0;
            }
            moved = RangesKt.coerceAtLeast(jOptLong, 0L);
            long now3 = System.currentTimeMillis();
            String str4 = str;
            boolean cancelled5 = cancelled;
            elapsed = (now3 - lastTick) / 1000.0d;
            if (stats != null) {
                reported = stats.optDouble("speed", 0.0d);
            } else {
                reported = 0.0d;
            }
            if (reported > 0.0d) {
                smoothed = Double.valueOf(reported);
            } else if (elapsed > 0.0d) {
                instant = (moved - lastBytes) / elapsed;
                if (smoothed != null) {
                    double it3 = smoothed.doubleValue();
                    dValueOf = Double.valueOf((0.7d * it3) + (0.3d * instant));
                } else {
                    dValueOf = Double.valueOf(instant);
                }
                smoothed = dValueOf;
            }
            lastBytes = moved;
            lastTick = now3;
            if (onProgress != null) {
                long jMin3 = Math.min(moved, pkg.getSize());
                long size3 = pkg.getSize();
                if (smoothed != null) {
                    dDoubleValue = smoothed.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                onProgress.invoke(new Progress(jMin3, size3, dDoubleValue));
            }
            rcloneChunkedUpload = this;
            fs2 = fs;
            str = str4;
            started = started;
            cancelled2 = cancelled5;
            dstFs2 = dstFs;
            group = group;
        }
        boolean cancelled6 = cancelled;
        String strOptString = status != null ? status.optString("error") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        String error = strOptString;
        if (cancelled6) {
            destination.delete();
            throw new CancelledException();
        }
        if (error.length() > 0) {
            destination.delete();
            throw new UploadException(error);
        }
        verifyDownload(pkg, destination, onProgress);
    }

    private final void verifyDownload(RemotePackage pkg, File destination, Function1<? super Progress, Unit> onProgress) throws UploadException {
        long local = destination.length();
        if (pkg.getSize() > 0 && local != pkg.getSize()) {
            destination.delete();
            throw new UploadException("Download verification failed: got " + local + " bytes but the backup is " + pkg.getSize() + " bytes.");
        }
        if (onProgress != null) {
            onProgress.invoke(new Progress(pkg.getSize(), pkg.getSize(), 0.0d, 4, null));
        }
        AppLogger.INSTANCE.info(TAG, "[Rclone] downloaded " + pkg.getDisplayName() + " (" + local + " bytes, verified)");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void download$default(RcloneChunkedUpload rcloneChunkedUpload, RemotePackage remotePackage, RcloneRemoteStore.Remote remote, File file, CancelFlag cancelFlag, Function1 function1, int i, Object obj) {
        CancelFlag cancelFlag2;
        Function1 function2;
        if ((i & 8) == 0) {
            cancelFlag2 = cancelFlag;
        } else {
            cancelFlag2 = null;
        }
        if ((i & 16) == 0) {
            function2 = function1;
        } else {
            function2 = null;
        }
        rcloneChunkedUpload.download(remotePackage, remote, file, cancelFlag2, function2);
    }

    public final void download(RemotePackage pkg, RcloneRemoteStore.Remote remote, File destination, CancelFlag cancelFlag, Function1<? super Progress, Unit> onProgress) {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(destination, "destination");
        destination.delete();
        File parentFile = destination.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (!pkg.isChunked()) {
            downloadWholeFile(pkg, remote, destination, cancelFlag, onProgress);
            return;
        }
        JSONArray listing = RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", pkg.getKey()))).optJSONArray("list");
        Iterable $this$mapNotNull$iv = RangesKt.until(0, listing != null ? listing.length() : 0);
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            String strOptString = (listing == null || (jSONObjectOptJSONObject = listing.optJSONObject(element$iv$iv$iv)) == null) ? null : jSONObjectOptJSONObject.optString("Name");
            if (strOptString != null) {
                destination$iv$iv.add(strOptString);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List names = CollectionsKt.sorted((List) destination$iv$iv2);
        if (names.size() != pkg.getPartCount()) {
            throw new UploadException("Expected " + pkg.getPartCount() + " parts but found " + names.size() + " — the upload is incomplete.");
        }
        File $this$download_u24lambda_u2420 = new File(this.context.getCacheDir(), "minis-dl-" + pkg.getDisplayName());
        $this$download_u24lambda_u2420.mkdirs();
        try {
            OutputStream fileOutputStream = new FileOutputStream(destination);
            if (fileOutputStream instanceof BufferedOutputStream) {
                try {
                    bufferedOutputStream = (BufferedOutputStream) fileOutputStream;
                } catch (Throwable th2) {
                    th = th2;
                    FilesKt.deleteRecursively($this$download_u24lambda_u2420);
                    throw th;
                }
            } else {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
            }
            try {
                BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream;
                try {
                    BufferedOutputStream out = bufferedOutputStream2;
                    long written = 0;
                    Iterator it3 = names.iterator();
                    while (it3.hasNext()) {
                        String name = (String) it3.next();
                        RcloneBridge rcloneBridge = RcloneBridge.INSTANCE;
                        Iterator it4 = it3;
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("srcFs", remote.getFsSpec());
                        JSONArray listing2 = listing;
                        try {
                            pairArr[1] = TuplesKt.to("srcRemote", pkg.getKey() + "/" + name);
                            pairArr[2] = TuplesKt.to("dstFs", $this$download_u24lambda_u2420.getAbsolutePath());
                            pairArr[3] = TuplesKt.to("dstRemote", name);
                            rcloneBridge.rpc("operations/copyfile", MapsKt.mapOf(pairArr));
                            File local = new File($this$download_u24lambda_u2420, name);
                            InputStream fileInputStream = new FileInputStream(local);
                            BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
                            try {
                                BufferedInputStream it5 = bufferedInputStream;
                                ByteStreamsKt.copyTo$default(it5, out, 0, 2, null);
                                CloseableKt.closeFinally(bufferedInputStream, null);
                                written += local.length();
                                local.delete();
                                if (onProgress != null) {
                                    onProgress.invoke(new Progress(written, pkg.getSize(), 0.0d, 4, null));
                                }
                                it3 = it4;
                                listing = listing2;
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(bufferedInputStream, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            try {
                                throw th;
                            } catch (Throwable th6) {
                                CloseableKt.closeFinally(bufferedOutputStream2, th);
                                throw th6;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedOutputStream2, null);
                    FilesKt.deleteRecursively($this$download_u24lambda_u2420);
                    AppLogger.INSTANCE.info(TAG, "[Rclone] reassembled " + names.size() + " legacy part(s) -> " + destination.getName());
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
                FilesKt.deleteRecursively($this$download_u24lambda_u2420);
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    private final Long parseTime(String s) {
        String str = s;
        Long lValueOf = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        for (String pattern : TIME_PATTERNS) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RcloneChunkedUpload rcloneChunkedUpload = this;
                SimpleDateFormat f = new SimpleDateFormat(pattern, Locale.US);
                f.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date date = f.parse(s);
                if (date != null) {
                    lValueOf = Long.valueOf(date.getTime());
                }
                return lValueOf;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        return lValueOf;
    }
}

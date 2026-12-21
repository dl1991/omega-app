package com.mibot.core.trace;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.observation.ObservationKt;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTrace.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/trace/TraceStore;", "", "directory", "Ljava/io/File;", "byteLimit", "", "storageLimitBytes", "", "<init>", "(Ljava/io/File;IJ)V", "active", "", "", "Lcom/mibot/core/trace/RunTrace;", "disk", "Lcom/mibot/core/trace/TraceDisk;", "setStorageLimit", "", "bytes", RootControl.KEY_START, "id", RunFacts.LEGACY_FINISH, "trace", "stopAll", "recording", "", "archive", "Lcom/mibot/core/trace/TraceArchive;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceStore {
    public static final int DEFAULT_LIMIT_MIB = 100;
    public static final long MIB = 1048576;
    private final Map<String, RunTrace> active;
    private final int byteLimit;
    private final File directory;
    private final TraceDisk disk;

    public TraceStore(File directory, int byteLimit, long storageLimitBytes) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.byteLimit = byteLimit;
        this.active = new LinkedHashMap();
        this.disk = new TraceDisk(this.directory, storageLimitBytes);
    }

    public /* synthetic */ TraceStore(File file, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 8388608 : i, (i2 & 4) != 0 ? 104857600L : j);
    }

    public final void setStorageLimit(long bytes) {
        this.disk.setLimit(bytes);
    }

    public final synchronized RunTrace start(String id) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        Object obj = null;
        if (TraceDisk.INSTANCE.getRUN_ID().matches(id) && !this.active.containsKey(id)) {
            File dir = new File(this.directory, id);
            try {
                Result.Companion companion = Result.INSTANCE;
                TraceStore $this$start_u24lambda_u241 = this;
                if (!$this$start_u24lambda_u241.disk.open(dir)) {
                    return null;
                }
                try {
                    TraceArchive files = new TraceArchive(dir, $this$start_u24lambda_u241.disk);
                    files.initialize$core();
                    RunTrace it = new RunTrace(files, $this$start_u24lambda_u241.byteLimit);
                    $this$start_u24lambda_u241.active.put(id, it);
                    objM13175constructorimpl = Result.m13175constructorimpl(it);
                } catch (Exception e) {
                    $this$start_u24lambda_u241.disk.close(dir);
                    throw e;
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
                obj = objM13175constructorimpl;
            }
            return (RunTrace) obj;
        }
        return null;
    }

    public final synchronized void finish(RunTrace trace) {
        if (trace != null) {
            if (this.active.remove(trace.getArchive().getRunId(), trace)) {
                try {
                    RunTrace.finish$core$default(trace, null, null, null, 7, null);
                    this.disk.close(trace.getArchive().getDir());
                } catch (Throwable th) {
                    this.disk.close(trace.getArchive().getDir());
                    throw th;
                }
            }
        }
    }

    public final synchronized void stopAll() {
        for (RunTrace trace : this.active.values()) {
            try {
                RunTrace.finish$core$default(trace, "recording_disabled", null, null, 6, null);
                this.disk.close(trace.getArchive().getDir());
            } catch (Throwable th) {
                this.disk.close(trace.getArchive().getDir());
                throw th;
            }
        }
        this.active.clear();
    }

    public final synchronized boolean recording(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.active.containsKey(id);
    }

    public final TraceArchive archive(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!TraceDisk.INSTANCE.getRUN_ID().matches(id)) {
            return null;
        }
        TraceArchive it = new TraceArchive(new File(this.directory, id), this.disk);
        if (it.getRoot().isFile()) {
            return it;
        }
        return null;
    }
}

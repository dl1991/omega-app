package com.mibot.cap.sandbox;

import com.mibot.core.workspace.SandboxError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/sandbox/ShareQuota;", "", "maxFiles", "", "maxBytes", "", "<init>", "(IJ)V", "files", "bytes", "reserve", "", "size", "settle", "reserved", "actual", "release", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareQuota {
    public static final int $stable = 8;
    private long bytes;
    private int files;
    private final long maxBytes;
    private final int maxFiles;

    public ShareQuota() {
        this(0, 0L, 3, null);
    }

    public ShareQuota(int maxFiles, long maxBytes) {
        this.maxFiles = maxFiles;
        this.maxBytes = maxBytes;
    }

    public /* synthetic */ ShareQuota(int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 20 : i, (i2 & 2) != 0 ? 524288000L : j);
    }

    public final synchronized void reserve(long size) {
        if (this.files + 1 > this.maxFiles || this.bytes + size > this.maxBytes) {
            throw new SandboxError("share_limit", "One task can share at most " + this.maxFiles + " files and " + (this.maxBytes >> 20) + " MB in total.", false);
        }
        this.files++;
        this.bytes += size;
    }

    public final synchronized void settle(long reserved, long actual) {
        this.bytes += actual - reserved;
    }

    public final synchronized void release(long reserved) {
        this.files--;
        this.bytes -= reserved;
    }
}

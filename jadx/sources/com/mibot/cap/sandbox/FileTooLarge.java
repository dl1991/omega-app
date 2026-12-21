package com.mibot.cap.sandbox;

import kotlin.Metadata;

/* JADX INFO: compiled from: ShareExporter.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/cap/sandbox/FileTooLarge;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "bytes", "", "<init>", "(J)V", "getBytes", "()J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileTooLarge extends Exception {
    public static final int $stable = 0;
    private final long bytes;

    public FileTooLarge(long bytes) {
        super("file is larger than 100 MB");
        this.bytes = bytes;
    }

    public final long getBytes() {
        return this.bytes;
    }
}

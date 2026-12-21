package com.openminis.app.ui.components;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullscreenImageViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/components/OriginalImage;", "", "bytes", "", "mime", "", "extension", "<init>", "([BLjava/lang/String;Ljava/lang/String;)V", "getBytes", "()[B", "getMime", "()Ljava/lang/String;", "getExtension", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OriginalImage {
    public static final int $stable = 8;
    private final byte[] bytes;
    private final String extension;
    private final String mime;

    public OriginalImage(byte[] bytes, String mime, String extension) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.bytes = bytes;
        this.mime = mime;
        this.extension = extension;
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getMime() {
        return this.mime;
    }
}

package com.openminis.app.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MountedFolderCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/sandbox/ReadOnlyMountException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "linuxPath", "", "<init>", "(Ljava/lang/String;)V", "getLinuxPath", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadOnlyMountException extends Exception {
    public static final int $stable = 0;
    private final String linuxPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadOnlyMountException(String linuxPath) {
        super(linuxPath + " is inside a read-only mounted folder and cannot be modified. Toggle writability in Settings → Mount External Folders if this is a mistake.");
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        this.linuxPath = linuxPath;
    }

    public final String getLinuxPath() {
        return this.linuxPath;
    }
}

package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTaskFiles.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/remote/Upload;", "", HintConstants.AUTOFILL_HINT_NAME, "", "size", "", "path", "Ljava/io/File;", "<init>", "(Ljava/lang/String;JLjava/io/File;)V", "getName", "()Ljava/lang/String;", "getSize", "()J", "getPath", "()Ljava/io/File;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Upload {
    private final String name;
    private final File path;
    private final long size;

    public static /* synthetic */ Upload copy$default(Upload upload, String str, long j, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upload.name;
        }
        if ((i & 2) != 0) {
            j = upload.size;
        }
        if ((i & 4) != 0) {
            file = upload.path;
        }
        return upload.copy(str, j, file);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final File getPath() {
        return this.path;
    }

    public final Upload copy(String name, long size, File path) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        return new Upload(name, size, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Upload)) {
            return false;
        }
        Upload upload = (Upload) other;
        return Intrinsics.areEqual(this.name, upload.name) && this.size == upload.size && Intrinsics.areEqual(this.path, upload.path);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Long.hashCode(this.size)) * 31) + this.path.hashCode();
    }

    public String toString() {
        return "Upload(name=" + this.name + ", size=" + this.size + ", path=" + this.path + ")";
    }

    public Upload(String name, long size, File path) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        this.name = name;
        this.size = size;
        this.path = path;
    }

    public final String getName() {
        return this.name;
    }

    public final File getPath() {
        return this.path;
    }

    public final long getSize() {
        return this.size;
    }
}

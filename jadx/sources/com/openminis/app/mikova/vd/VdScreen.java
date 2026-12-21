package com.openminis.app.mikova.vd;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MikovaDisplayManager.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003Jy\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u00062"}, d2 = {"Lcom/openminis/app/mikova/vd/VdScreen;", "", "displayId", "", "taskName", "", "backend", "Lcom/openminis/app/mikova/vd/VdBackend;", "width", "height", "frames", "Lkotlinx/coroutines/flow/StateFlow;", "Landroid/graphics/Bitmap;", "png", "Lkotlin/Function0;", "", "release", "", "ordinal", "<init>", "(ILjava/lang/String;Lcom/openminis/app/mikova/vd/VdBackend;IILkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V", "getDisplayId", "()I", "getTaskName", "()Ljava/lang/String;", "getBackend", "()Lcom/openminis/app/mikova/vd/VdBackend;", "getWidth", "getHeight", "getFrames", "()Lkotlinx/coroutines/flow/StateFlow;", "getPng", "()Lkotlin/jvm/functions/Function0;", "getRelease", "getOrdinal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VdScreen {
    public static final int $stable = 8;
    private final VdBackend backend;
    private final int displayId;
    private final StateFlow<Bitmap> frames;
    private final int height;
    private final int ordinal;
    private final Function0<byte[]> png;
    private final Function0<Unit> release;
    private final String taskName;
    private final int width;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskName() {
        return this.taskName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VdBackend getBackend() {
        return this.backend;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final StateFlow<Bitmap> component6() {
        return this.frames;
    }

    public final Function0<byte[]> component7() {
        return this.png;
    }

    public final Function0<Unit> component8() {
        return this.release;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getOrdinal() {
        return this.ordinal;
    }

    public final VdScreen copy(int displayId, String taskName, VdBackend backend, int width, int height, StateFlow<Bitmap> frames, Function0<byte[]> png, Function0<Unit> release, int ordinal) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(png, "png");
        Intrinsics.checkNotNullParameter(release, "release");
        return new VdScreen(displayId, taskName, backend, width, height, frames, png, release, ordinal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VdScreen)) {
            return false;
        }
        VdScreen vdScreen = (VdScreen) other;
        return this.displayId == vdScreen.displayId && Intrinsics.areEqual(this.taskName, vdScreen.taskName) && this.backend == vdScreen.backend && this.width == vdScreen.width && this.height == vdScreen.height && Intrinsics.areEqual(this.frames, vdScreen.frames) && Intrinsics.areEqual(this.png, vdScreen.png) && Intrinsics.areEqual(this.release, vdScreen.release) && this.ordinal == vdScreen.ordinal;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.displayId) * 31) + this.taskName.hashCode()) * 31) + this.backend.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + this.frames.hashCode()) * 31) + this.png.hashCode()) * 31) + this.release.hashCode()) * 31) + Integer.hashCode(this.ordinal);
    }

    public String toString() {
        return "VdScreen(displayId=" + this.displayId + ", taskName=" + this.taskName + ", backend=" + this.backend + ", width=" + this.width + ", height=" + this.height + ", frames=" + this.frames + ", png=" + this.png + ", release=" + this.release + ", ordinal=" + this.ordinal + ")";
    }

    public VdScreen(int displayId, String taskName, VdBackend backend, int width, int height, StateFlow<Bitmap> frames, Function0<byte[]> png, Function0<Unit> release, int ordinal) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(png, "png");
        Intrinsics.checkNotNullParameter(release, "release");
        this.displayId = displayId;
        this.taskName = taskName;
        this.backend = backend;
        this.width = width;
        this.height = height;
        this.frames = frames;
        this.png = png;
        this.release = release;
        this.ordinal = ordinal;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final VdBackend getBackend() {
        return this.backend;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final StateFlow<Bitmap> getFrames() {
        return this.frames;
    }

    public final Function0<byte[]> getPng() {
        return this.png;
    }

    public final Function0<Unit> getRelease() {
        return this.release;
    }

    public final int getOrdinal() {
        return this.ordinal;
    }
}

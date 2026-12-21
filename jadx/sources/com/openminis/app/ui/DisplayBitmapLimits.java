package com.openminis.app.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import coil.request.ImageRequest;
import coil.size.Precision;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayBitmapLimits.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0007J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/DisplayBitmapLimits;", "", "<init>", "()V", "MAX_DISPLAY_EDGE_PX", "", "limitDisplaySize", "Lcoil/request/ImageRequest$Builder;", "MAX_THUMBNAIL_EDGE_PX", "sampleSizeFor", "width", "height", "maxEdge", "decodeFileBounded", "Landroid/graphics/Bitmap;", "path", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DisplayBitmapLimits {
    public static final int $stable = 0;
    public static final DisplayBitmapLimits INSTANCE = new DisplayBitmapLimits();
    public static final int MAX_DISPLAY_EDGE_PX = 4096;
    public static final int MAX_THUMBNAIL_EDGE_PX = 512;

    private DisplayBitmapLimits() {
    }

    public final ImageRequest.Builder limitDisplaySize(ImageRequest.Builder $this$limitDisplaySize) {
        Intrinsics.checkNotNullParameter($this$limitDisplaySize, "<this>");
        return $this$limitDisplaySize.size(4096, 4096).precision(Precision.INEXACT);
    }

    public final int sampleSizeFor(int width, int height, int maxEdge) {
        if (width <= 0 || height <= 0 || maxEdge <= 0) {
            return 1;
        }
        int sample = 1;
        while (true) {
            if (width / sample > maxEdge || height / sample > maxEdge) {
                sample *= 2;
            } else {
                return sample;
            }
        }
    }

    public static /* synthetic */ Bitmap decodeFileBounded$default(DisplayBitmapLimits displayBitmapLimits, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4096;
        }
        return displayBitmapLimits.decodeFileBounded(str, i);
    }

    public final Bitmap decodeFileBounded(String path, int maxEdge) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(path, bounds);
            if (bounds.outWidth > 0 && bounds.outHeight > 0) {
                BitmapFactory.Options opts = new BitmapFactory.Options();
                opts.inSampleSize = INSTANCE.sampleSizeFor(bounds.outWidth, bounds.outHeight, maxEdge);
                return BitmapFactory.decodeFile(path, opts);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }
}

package com.mibot.cap.phone.display;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayFrame.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, d2 = {"uprightDisplayFrame", "Landroid/graphics/Bitmap;", "buffer", "geometry", "Lcom/mibot/cap/phone/display/DisplayFrameGeometry;", "maxWidth", "", "paint", "Landroid/graphics/Paint;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DisplayFrameKt {
    public static /* synthetic */ Bitmap uprightDisplayFrame$default(Bitmap bitmap, DisplayFrameGeometry displayFrameGeometry, int i, Paint paint, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = displayFrameGeometry.getWidth();
        }
        if ((i2 & 8) != 0) {
            paint = new Paint(2);
        }
        return uprightDisplayFrame(bitmap, displayFrameGeometry, i, paint);
    }

    public static final Bitmap uprightDisplayFrame(Bitmap buffer, DisplayFrameGeometry geometry, int maxWidth, Paint paint) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(geometry, "geometry");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Pair<Integer, Integer> pairPreviewSize = geometry.previewSize(maxWidth);
        int width = pairPreviewSize.component1().intValue();
        int height = pairPreviewSize.component2().intValue();
        Bitmap result = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(result, "createBitmap(...)");
        Canvas $this$uprightDisplayFrame_u24lambda_u240 = new Canvas(result);
        $this$uprightDisplayFrame_u24lambda_u240.scale(width / geometry.getWidth(), height / geometry.getHeight());
        switch (geometry.getRotation()) {
            case 1:
                $this$uprightDisplayFrame_u24lambda_u240.translate(0.0f, geometry.getBufferWidth());
                $this$uprightDisplayFrame_u24lambda_u240.rotate(-90.0f);
                break;
            case 2:
                $this$uprightDisplayFrame_u24lambda_u240.translate(geometry.getBufferWidth(), geometry.getBufferHeight());
                $this$uprightDisplayFrame_u24lambda_u240.rotate(180.0f);
                break;
            case 3:
                $this$uprightDisplayFrame_u24lambda_u240.translate(geometry.getBufferHeight(), 0.0f);
                $this$uprightDisplayFrame_u24lambda_u240.rotate(90.0f);
                break;
        }
        Rect content = new Rect(0, 0, geometry.getBufferWidth(), geometry.getBufferHeight());
        $this$uprightDisplayFrame_u24lambda_u240.drawBitmap(buffer, content, content, paint);
        return result;
    }
}

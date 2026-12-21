package com.openminis.app.ui.glass;

import android.graphics.Bitmap;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Atmosphere.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002J \u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/glass/AtmosphereBaker;", "", "<init>", "()V", ExifInterface.LONGITUDE_WEST, "", "H", "hash", "", "ix", "iy", "vnoise", "x", "y", "fbm", "x0", "y0", "smooth", "e0", "e1", "bake", "Landroidx/compose/ui/graphics/ImageBitmap;", "a", "Lcom/openminis/app/ui/glass/Atmos;", "hazeOnly", "", "blur", "", "src", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AtmosphereBaker {
    public static final int $stable = 0;
    private static final int H = 128;
    public static final AtmosphereBaker INSTANCE = new AtmosphereBaker();
    private static final int W = 72;

    private AtmosphereBaker() {
    }

    private final float hash(int ix, int iy) {
        int h = (374761393 * ix) + (668265263 * iy);
        int h2 = ((h >>> 13) ^ h) * 1274126177;
        return (((h2 >>> 16) ^ h2) & ViewCompat.MEASURED_SIZE_MASK) / 1.6777215E7f;
    }

    private final float vnoise(float x, float y) {
        int ix = (int) Math.floor(x);
        int iy = (int) Math.floor(y);
        float fx = x - ix;
        float fy = y - iy;
        float f = 3;
        float f2 = 2;
        float ux = fx * fx * (f - (f2 * fx));
        float uy = fy * fy * (f - (f2 * fy));
        float a = hash(ix, iy);
        float b = hash(ix + 1, iy);
        float c = hash(ix, iy + 1);
        float d = hash(ix + 1, iy + 1);
        return ((b - a) * ux) + a + (((((d - c) * ux) + c) - (((b - a) * ux) + a)) * uy);
    }

    private final float fbm(float x0, float y0) {
        float x = x0;
        float y = y0;
        float v = 0.0f;
        float amp = 0.5f;
        for (int i = 0; i < 4; i++) {
            v += INSTANCE.vnoise(x, y) * amp;
            x = (x * 2.03f) + 17.1f;
            y = (2.03f * y) + 9.2f;
            amp *= 0.5f;
        }
        return v;
    }

    private final float smooth(float e0, float e1, float x) {
        float t = RangesKt.coerceIn((x - e0) / (e1 - e0), 0.0f, 1.0f);
        return t * t * (3 - (2 * t));
    }

    public final ImageBitmap bake(Atmos a, boolean hazeOnly) {
        long c0;
        long c1;
        float k;
        Intrinsics.checkNotNullParameter(a, "a");
        float[] r = new float[9216];
        float[] g = new float[9216];
        float[] bl = new float[9216];
        float[] al = new float[9216];
        float aspect = 0.5625f;
        int j = 0;
        while (true) {
            int i = 128;
            if (j >= 128) {
                break;
            }
            int i2 = 0;
            for (int i3 = W; i2 < i3; i3 = W) {
                float u = (i2 + 0.5f) / i3;
                float v = (j + 0.5f) / i;
                if (v < 0.55f) {
                    c0 = a.m11188getTop0d7_KjU();
                    c1 = a.m11187getMid0d7_KjU();
                    k = v / 0.55f;
                } else {
                    c0 = a.m11187getMid0d7_KjU();
                    c1 = a.m11184getBottom0d7_KjU();
                    k = (v - 0.55f) / 0.45f;
                }
                float cr = Color.m5209getRedimpl(c0) + ((Color.m5209getRedimpl(c1) - Color.m5209getRedimpl(c0)) * k);
                float cg = Color.m5208getGreenimpl(c0) + ((Color.m5208getGreenimpl(c1) - Color.m5208getGreenimpl(c0)) * k);
                float cb = Color.m5206getBlueimpl(c0) + ((Color.m5206getBlueimpl(c1) - Color.m5206getBlueimpl(c0)) * k);
                float dx = (u - a.getGlowX()) * aspect;
                float dy = v - a.getGlowY();
                float gk = a.getGlowAmount() * ((float) Math.exp((-((dx * dx) + (dy * dy))) * 2.6f));
                float cr2 = cr + ((Color.m5209getRedimpl(a.m11185getGlow0d7_KjU()) - cr) * gk);
                float cg2 = cg + ((Color.m5208getGreenimpl(a.m11185getGlow0d7_KjU()) - cg) * gk);
                float cb2 = cb + ((Color.m5206getBlueimpl(a.m11185getGlow0d7_KjU()) - cb) * gk);
                float px = u * aspect * 1.5f;
                float py = 1.5f * v;
                float qx = fbm(px, py);
                float qy = fbm(px + 5.2f, py + 1.3f);
                float aspect2 = aspect;
                float aspect3 = px + (qx * 1.7f);
                float n = fbm(aspect3, (1.7f * qy) + py);
                float h = smooth(0.38f, 0.82f, n) * ((smooth(0.1f, 1.0f, v) * 0.45f) + 0.55f);
                int idx = (j * W) + i2;
                if (hazeOnly) {
                    float alpha = RangesKt.coerceIn(a.getHazeAmount() * h * 1.6f, 0.0f, 1.0f);
                    r[idx] = Color.m5209getRedimpl(a.m11186getHaze0d7_KjU());
                    g[idx] = Color.m5208getGreenimpl(a.m11186getHaze0d7_KjU());
                    bl[idx] = Color.m5206getBlueimpl(a.m11186getHaze0d7_KjU());
                    al[idx] = alpha;
                } else {
                    float m = a.getHazeAmount() * h;
                    r[idx] = cr2 + ((Color.m5209getRedimpl(a.m11186getHaze0d7_KjU()) - cr2) * m);
                    g[idx] = cg2 + ((Color.m5208getGreenimpl(a.m11186getHaze0d7_KjU()) - cg2) * m);
                    bl[idx] = cb2 + ((Color.m5206getBlueimpl(a.m11186getHaze0d7_KjU()) - cb2) * m);
                    al[idx] = 1.0f;
                }
                i2++;
                aspect = aspect2;
                i = 128;
            }
            j++;
        }
        float[] rr = blur(blur(r));
        float[] gg = blur(blur(g));
        float[] bb = blur(blur(bl));
        float[] aa = blur(blur(al));
        int i4 = 9216;
        int[] px2 = new int[9216];
        int i5 = 0;
        while (i5 < i4) {
            float f = 255;
            int alpha2 = MathKt.roundToInt(RangesKt.coerceIn(aa[i5], 0.0f, 1.0f) * f);
            int red = MathKt.roundToInt(RangesKt.coerceIn(rr[i5], 0.0f, 1.0f) * f);
            int green = MathKt.roundToInt(RangesKt.coerceIn(gg[i5], 0.0f, 1.0f) * f);
            float[] rr2 = rr;
            int blue = MathKt.roundToInt(RangesKt.coerceIn(bb[i5], 0.0f, 1.0f) * f);
            px2[i5] = (alpha2 << 24) | (red << 16) | (green << 8) | blue;
            i5++;
            i4 = 9216;
            rr = rr2;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(px2, W, 128, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return AndroidImageBitmap_androidKt.asImageBitmap(bitmapCreateBitmap);
    }

    private final float[] blur(float[] src) {
        float[] out = new float[src.length];
        for (int j = 0; j < 128; j++) {
            for (int i = 0; i < W; i++) {
                float s = 0.0f;
                int n = 0;
                for (int dj = -1; dj < 2; dj++) {
                    for (int di = -1; di < 2; di++) {
                        int x = RangesKt.coerceIn(i + di, 0, 71);
                        int y = RangesKt.coerceIn(j + dj, 0, 127);
                        s += src[(y * W) + x];
                        n++;
                    }
                }
                int dj2 = j * W;
                out[dj2 + i] = s / n;
            }
        }
        return out;
    }
}

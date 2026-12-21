package com.openminis.app.ui.glass;

import android.graphics.Bitmap;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.core.view.ViewCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AmbientFog.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/glass/FogTexture;", "", "<init>", "()V", "generate", "Landroidx/compose/ui/graphics/ImageBitmap;", "seed", "", "size", "cells", "hash", "", "ix", "iy", "periodicNoise", "x", "y", "period", "smooth", "e0", "e1", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FogTexture {
    public static final int $stable = 0;
    public static final FogTexture INSTANCE = new FogTexture();

    private FogTexture() {
    }

    public final ImageBitmap generate(int seed, int size, int cells) {
        int[] px = new int[size * size];
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                float v = 0.0f;
                float amp = 0.55f;
                int c = cells;
                for (int o = 0; o < 3; o++) {
                    v += periodicNoise((x * c) / size, (y * c) / size, c, (o * 31) + seed) * amp;
                    amp *= 0.5f;
                    c *= 2;
                }
                float a = smooth(0.3f, 0.8f, v);
                px[(y * size) + x] = (RangesKt.coerceIn(MathKt.roundToInt(255 * a), 0, 255) << 24) | ViewCompat.MEASURED_SIZE_MASK;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(px, size, size, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return AndroidImageBitmap_androidKt.asImageBitmap(bitmapCreateBitmap);
    }

    private final float hash(int ix, int iy, int seed) {
        int h = (374761393 * ix) + (668265263 * iy) + (seed * Integer.MAX_VALUE);
        int h2 = ((h >>> 13) ^ h) * 1274126177;
        return (((h2 >>> 16) ^ h2) & Integer.MAX_VALUE) / 2.14748365E9f;
    }

    private final float periodicNoise(float x, float y, int period, int seed) {
        int x0 = (int) Math.floor(x);
        int y0 = (int) Math.floor(y);
        float fx = x - x0;
        float fy = y - y0;
        float f = 3;
        float f2 = 2;
        float ux = fx * fx * (f - (f2 * fx));
        float uy = fy * fy * (f - (f2 * fy));
        float a = periodicNoise$h(period, seed, x0, y0);
        float b = periodicNoise$h(period, seed, x0 + 1, y0);
        float c = periodicNoise$h(period, seed, x0, y0 + 1);
        float d = periodicNoise$h(period, seed, x0 + 1, y0 + 1);
        return ((b - a) * ux) + a + (((((d - c) * ux) + c) - (a + ((b - a) * ux))) * uy);
    }

    private static final float periodicNoise$h(int $period, int $seed, int ix, int iy) {
        return INSTANCE.hash(Math.floorMod(ix, $period), Math.floorMod(iy, $period), $seed);
    }

    private final float smooth(float e0, float e1, float x) {
        float t = RangesKt.coerceIn((x - e0) / (e1 - e0), 0.0f, 1.0f);
        return t * t * (3 - (2 * t));
    }
}
